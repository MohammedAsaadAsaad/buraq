package org.quds.buraq.m3;

import android.app.NativeActivity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.nio.charset.StandardCharsets;

public class BuraqMainActivity extends NativeActivity {
    private EditText imeBridge;
    private boolean updatingIme = false;

    public native void nativeCommitUtf8(byte[] utf8);
    public native void nativeKeyAction(int action);
    public native void nativeSyncClipboardIn(byte[] utf8);
    public native void nativeBackPressed();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyEdgeToEdge(false);
        setupImeBridge();
    }

    private void applyEdgeToEdge(boolean dark) {
        Window w = getWindow();
        w.clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        w.setStatusBarColor(Color.TRANSPARENT);
        w.setNavigationBarColor(Color.TRANSPARENT);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams lp = w.getAttributes();
            lp.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            w.setAttributes(lp);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            w.setDecorFitsSystemWindows(false);
            WindowInsetsController ctrl = w.getInsetsController();
            if (ctrl != null) {
                int mask = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                         | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                ctrl.setSystemBarsAppearance(dark ? 0 : mask, mask);
            }
        } else {
            int flags = View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                      | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                      | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION;
            if (!dark && Build.VERSION.SDK_INT >= 23) {
                flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
            }
            if (!dark && Build.VERSION.SDK_INT >= 26) {
                flags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            }
            w.getDecorView().setSystemUiVisibility(flags);
        }
    }

    private void setupImeBridge() {
        imeBridge = new EditText(this);
        imeBridge.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        imeBridge.setImeOptions(EditorInfo.IME_ACTION_DONE | EditorInfo.IME_FLAG_NO_EXTRACT_UI);
        imeBridge.setAlpha(0f);
        imeBridge.setBackgroundColor(Color.TRANSPARENT);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(1, 1);
        ViewGroup root = (ViewGroup) getWindow().getDecorView();
        root.addView(imeBridge, lp);

        imeBridge.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                if (updatingIme) return;
                String txt = s.toString();
                if (txt.isEmpty()) {
                    try { nativeKeyAction(1); } catch (Throwable ignored) {}
                } else {
                    String payload = txt.startsWith(" ") ? txt.substring(1) : txt;
                    if (!payload.isEmpty()) {
                        try { nativeCommitUtf8(payload.getBytes(StandardCharsets.UTF_8)); } catch (Throwable ignored) {}
                    }
                }
                updatingIme = true;
                s.replace(0, s.length(), " ");
                imeBridge.setSelection(1);
                updatingIme = false;
            }
        });

        imeBridge.setOnEditorActionListener((v, actionId, event) -> {
            try { nativeKeyAction(2); } catch (Throwable ignored) {}
            buraqSetKeyboard(false);
            return true;
        });

        imeBridge.setOnKeyListener((v, keyCode, event) -> {
            if (event.getAction() == KeyEvent.ACTION_DOWN) {
                if (keyCode == KeyEvent.KEYCODE_DEL) {
                    try { nativeKeyAction(1); } catch (Throwable ignored) {}
                    return true;
                } else if (keyCode == KeyEvent.KEYCODE_ENTER) {
                    try { nativeKeyAction(2); } catch (Throwable ignored) {}
                    return true;
                }
            }
            return false;
        });
    }

    public void buraqSetDarkBars(final boolean dark) {
        runOnUiThread(() -> applyEdgeToEdge(dark));
    }

    public void buraqSetKeyboard(final boolean show) {
        runOnUiThread(() -> {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm == null || imeBridge == null) return;
            if (show) {
                syncClipboardFromAndroid();
                updatingIme = true;
                imeBridge.setText(" ");
                imeBridge.setSelection(1);
                updatingIme = false;
                imeBridge.requestFocus();
                imm.showSoftInput(imeBridge, InputMethodManager.SHOW_IMPLICIT);
            } else {
                imm.hideSoftInputFromWindow(imeBridge.getWindowToken(), 0);
                imeBridge.clearFocus();
            }
        });
    }

    private void syncClipboardFromAndroid() {
        try {
            ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm != null && cm.hasPrimaryClip()) {
                ClipData cd = cm.getPrimaryClip();
                if (cd != null && cd.getItemCount() > 0) {
                    CharSequence cs = cd.getItemAt(0).coerceToText(this);
                    if (cs != null) {
                        nativeSyncClipboardIn(cs.toString().getBytes(StandardCharsets.UTF_8));
                    }
                }
            }
        } catch (Throwable ignored) {}
    }

    public void buraqSetClipboard(final String text) {
        runOnUiThread(() -> {
            try {
                ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                if (cm != null) {
                    cm.setPrimaryClip(ClipData.newPlainText("Buraq", text == null ? "" : text));
                }
            } catch (Throwable ignored) {}
        });
    }

    @Override
    public void onBackPressed() {
        try {
            nativeBackPressed();
        } catch (Throwable t) {
            super.onBackPressed();
        }
    }
}
