package com.blockwild.game;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.view.View;
public class MainActivity extends Activity {
    private WebView game;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state); immersive();
        game = new WebView(this);
        game.setBackgroundColor(0xff162b35);
        game.getSettings().setJavaScriptEnabled(true);
        game.getSettings().setDomStorageEnabled(true);
        game.getSettings().setAllowFileAccess(false);
        game.getSettings().setAllowContentAccess(false);
        game.setWebViewClient(new WebViewClient());
        game.setWebChromeClient(new android.webkit.WebChromeClient());
        setContentView(game);
        try (java.io.InputStream in = getAssets().open("index.html")) {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            byte[] buffer = new byte[8192]; int count;
            while ((count = in.read(buffer)) != -1) out.write(buffer, 0, count);
            game.loadDataWithBaseURL("https://blockwild.local/", out.toString("UTF-8"), "text/html", "UTF-8", null);
        } catch (java.io.IOException e) {
            game.loadData("Unable to load Blockwild assets.", "text/plain", "UTF-8");
        }
    }
    private void immersive() { getWindow().getDecorView().setSystemUiVisibility(5894); }
    @Override public void onWindowFocusChanged(boolean focus) { super.onWindowFocusChanged(focus); if(focus) immersive(); }
    @Override protected void onPause() { if(game!=null){game.evaluateJavascript("window.saveWorld && window.saveWorld()",null);game.onPause();} super.onPause(); }
    @Override protected void onResume(){super.onResume();if(game!=null) game.onResume();immersive();}
    @Override protected void onDestroy(){if(game!=null)game.destroy();super.onDestroy();}
}
