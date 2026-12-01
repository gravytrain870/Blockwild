# Blockwild — 1.0

Original offline first-person voxel sandbox for Android. No external assets, accounts, servers, or API keys are required. Single player, finite 64 × 32 × 64 block world; a randomized seed changes the terrain, trees, ore and caves. Creative mode and survival mode, health and hunger, enemies at night, fall damage, block inventory, pickaxes, recipes, mining, placing, autosave and respawn. The game uses WebGL where available, with a simpler Canvas 2D software 3D renderer otherwise.

## Build with GitHub Actions
1. Create a repository named `Blockwild` on GitHub.
2. Extract the ZIP. Upload **the contents** of the `Blockwild` folder to the root of the repository, preserving all paths, including the hidden `.github` folder. If using GitHub's web editor, make sure `.github/workflows/build-apk.yml` exists. Alternatively use `git init`, `git add .`, `git commit -m "Initial Blockwild game"`, `git branch -M main`, `git remote add origin YOUR_REPOSITORY_URL`, and `git push -u origin main`.
3. Open the Actions tab, select **Build Blockwild APK**, and run the workflow (or push to main/master to trigger it).
4. When the build completes successfully, open its run and download the `Blockwild-APK` artifact. Extract the downloaded artifact and install `app-debug.apk` on your Android phone. You may need to allow installation from your file manager.

## Desktop preview
Open `app/src/main/assets/index.html` in a browser that supports Canvas, preferably WebGL. To reliably persist saves, serve it from a local HTTP server (e.g. `python -m http.server 8000` from the assets folder, then open `http://localhost:8000`). On Android the app uses a stable local WebView origin.

## Controls
Touch: left joystick, drag the scene to look, Mine (hold), Place, Jump, Eat, Craft, Menu, hotbar. Desktop: WASD, click scene to capture mouse (when supported), left/right mouse, Space, keys 1–8, C to craft, E to eat, F/G to mine/place, Esc for menu. When starting a new world, it replaces the single saved world. Use Creative for unlimited blocks and no enemy damage. Survival progression: gather logs, craft planks, make a wood pickaxe, mine stone, make a stone pickaxe, mine ore. Berries are found by mining leaves or defeating creatures.

## Testing status
JavaScript syntax checked. Browser-tested software renderer and core game logic (terrain, movement, mining, crafting, save/load with a test storage adapter). WebGL hardware rendering and native APK compilation/device installation not verified in the development environment. The included CI is configured for AGP 8.7.3, Gradle 8.9, JDK 17 and Android SDK 35. This is a starter game, not a full Minecraft implementation; multiplayer, infinite terrain, water and advanced crafting are not included.
