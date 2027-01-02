# Installation

## Linux x86_64
1. Build the Quds compiler (`buraq-3` branch):
   ```bash
   make -C /path/to/quds build
   export QUDS_HOME="/path/to/quds"
   export PATH="$QUDS_HOME/build:$PATH"
   ```
2. For GUI and composited examples, install X11, Cairo, and Pango development packages:
   ```bash
   sudo apt-get install -y libx11-dev libxext-dev libcairo2-dev libpango1.0-dev pkg-config
   ```
3. Verify with `buraq_cli doctor` or `tests/check.sh --headless`.
