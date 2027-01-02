package org.quds.buraq.m3;

import android.app.NativeActivity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import java.nio.charset.StandardCharsets;

public class BuraqMainActivity extends NativeActivity {
    private BuraqImeView imeView;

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
        imeView = new BuraqImeView(this);
        imeView.setAlpha(0f);
        imeView.setClickable(false);
        imeView.setLongClickable(false);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(1, 1);
        ViewGroup root = (ViewGroup) getWindow().getDecorView();
        root.addView(imeView, lp);
    }

    private final class BuraqImeView extends View {
        private String composing = "";

        BuraqImeView(Context ctx) {
            super(ctx);
            setFocusable(true);
            setFocusableInTouchMode(true);
        }

        void resetComposing() {
            composing = "";
        }

        @Override
        public boolean onCheckIsTextEditor() {
            return true;
        }

        @Override
        public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
            composing = "";
            outAttrs.inputType = InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_NORMAL;
            outAttrs.imeOptions = EditorInfo.IME_ACTION_DONE
                    | EditorInfo.IME_FLAG_NO_EXTRACT_UI
                    | EditorInfo.IME_FLAG_NO_FULLSCREEN;
            return new BuraqInputConnection(this);
        }

        private final class BuraqInputConnection extends BaseInputConnection {
            BuraqInputConnection(View targetView) {
                super(targetView, false);
            }

            private void replaceComposing(String newText, boolean finish) {
                if (newText == null) newText = "";
                String oldComp = composing;
                int minLen = Math.min(oldComp.length(), newText.length());
                int prefix = 0;
                while (prefix < minLen) {
                    int cp1 = oldComp.codePointAt(prefix);
                    int cp2 = newText.codePointAt(prefix);
                    if (cp1 != cp2) break;
                    prefix += Character.charCount(cp1);
                }
                int delCps = oldComp.codePointCount(prefix, oldComp.length());
                for (int i = 0; i < delCps; i++) {
                    try { nativeKeyAction(1); } catch (Throwable ignored) {}
                }
                if (prefix < newText.length()) {
                    String ins = newText.substring(prefix);
                    try { nativeCommitUtf8(ins.getBytes(StandardCharsets.UTF_8)); } catch (Throwable ignored) {}
                }
                composing = finish ? "" : newText;
            }

            @Override
            public boolean setComposingText(CharSequence text, int newCursorPosition) {
                replaceComposing(text == null ? "" : text.toString(), false);
                return true;
            }

            @Override
            public boolean finishComposingText() {
                composing = "";
                return true;
            }

            @Override
            public boolean commitText(CharSequence text, int newCursorPosition) {
                String s = text == null ? "" : text.toString();
                if (s.equals("\n")) {
                    composing = "";
                    try { nativeKeyAction(2); } catch (Throwable ignored) {}
                    return true;
                }
                replaceComposing(s, true);
                return true;
            }

            @Override
            public boolean deleteSurroundingText(int beforeLength, int afterLength) {
                if (beforeLength <= 0) return true;
                int delCps = 0;
                if (beforeLength <= composing.length()) {
                    int cutIdx = composing.length() - beforeLength;
                    if (cutIdx > 0 && Character.isLowSurrogate(composing.charAt(cutIdx))) {
                        cutIdx--;
                    }
                    delCps = composing.codePointCount(cutIdx, composing.length());
                    composing = composing.substring(0, cutIdx);
                } else {
                    int compCps = composing.codePointCount(0, composing.length());
                    int extra = beforeLength - composing.length();
                    composing = "";
                    delCps = compCps + extra;
                }
                for (int i = 0; i < delCps; i++) {
                    try { nativeKeyAction(1); } catch (Throwable ignored) {}
                }
                return true;
            }

            @Override
            public boolean deleteSurroundingTextInCodePoints(int beforeLength, int afterLength) {
                if (beforeLength <= 0) return true;
                int compCps = composing.codePointCount(0, composing.length());
                if (beforeLength < compCps) {
                    int cutIdx = composing.offsetByCodePoints(composing.length(), -beforeLength);
                    composing = composing.substring(0, cutIdx);
                } else {
                    composing = "";
                }
                for (int i = 0; i < beforeLength; i++) {
                    try { nativeKeyAction(1); } catch (Throwable ignored) {}
                }
                return true;
            }

            @Override
            public CharSequence getTextBeforeCursor(int n, int flags) {
                if (n <= 0 || composing.isEmpty()) return "";
                if (composing.length() <= n) return composing;
                return composing.substring(composing.length() - n);
            }

            @Override
            public CharSequence getTextAfterCursor(int n, int flags) {
                return "";
            }

            @Override
            public CharSequence getSelectedText(int flags) {
                return null;
            }

            @Override
            public boolean setComposingRegion(int start, int end) {
                return true;
            }

            @Override
            public boolean sendKeyEvent(KeyEvent event) {
                if (event == null) return false;
                int code = event.getKeyCode();
                if (event.getAction() == KeyEvent.ACTION_DOWN) {
                    if (code == KeyEvent.KEYCODE_DEL) {
                        if (!composing.isEmpty()) {
                            int prev = composing.offsetByCodePoints(composing.length(), -1);
                            composing = composing.substring(0, prev);
                        }
                        try { nativeKeyAction(1); } catch (Throwable ignored) {}
                        return true;
                    }
                    if (code == KeyEvent.KEYCODE_ENTER) {
                        composing = "";
                        try { nativeKeyAction(2); } catch (Throwable ignored) {}
                        return true;
                    }
                    if (code == KeyEvent.KEYCODE_BACK) {
                        buraqSetKeyboard(false);
                        return true;
                    }
                    int uc = event.getUnicodeChar();
                    if (uc >= 32 && uc != 127) {
                        composing = "";
                        String ch = new String(Character.toChars(uc));
                        try { nativeCommitUtf8(ch.getBytes(StandardCharsets.UTF_8)); } catch (Throwable ignored) {}
                        return true;
                    }
                }
                if (code == KeyEvent.KEYCODE_DEL || code == KeyEvent.KEYCODE_ENTER) {
                    return true;
                }
                return false;
            }

            @Override
            public boolean performEditorAction(int editorAction) {
                composing = "";
                try { nativeKeyAction(2); } catch (Throwable ignored) {}
                buraqSetKeyboard(false);
                return true;
            }
        }
    }

    public void buraqSetDarkBars(final boolean dark) {
        runOnUiThread(() -> applyEdgeToEdge(dark));
    }

    public void buraqSetKeyboard(final boolean show) {
        runOnUiThread(() -> {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm == null || imeView == null) return;
            if (show) {
                syncClipboardFromAndroid();
                imeView.resetComposing();
                imeView.requestFocus();
                imm.restartInput(imeView);
                imm.showSoftInput(imeView, InputMethodManager.SHOW_IMPLICIT);
            } else {
                imeView.resetComposing();
                imm.hideSoftInputFromWindow(imeView.getWindowToken(), 0);
                imeView.clearFocus();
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
