package com.moeen.openworld;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String TAG = "OpenWorldUI";

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        try {
            applyImmersiveMode();

            FrameLayout root = new FrameLayout(this);
            root.setBackgroundColor(Color.rgb(6, 9, 19));

            WebView webView = new WebView(this);
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setAllowFileAccess(true);
            webView.setBackgroundColor(Color.rgb(6, 9, 19));
            webView.setWebChromeClient(new WebChromeClient());

            FrameLayout.LayoutParams webParams = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT);
            root.addView(webView, webParams);

            LinearLayout splash = new LinearLayout(this);
            splash.setOrientation(LinearLayout.VERTICAL);
            splash.setGravity(Gravity.CENTER);
            splash.setBackgroundColor(Color.rgb(6, 9, 19));
            splash.setPadding(32, 32, 32, 32);

            TextView title = new TextView(this);
            title.setText("OPEN WORLD UI");
            title.setTextColor(Color.WHITE);
            title.setTextSize(26);
            title.setGravity(Gravity.CENTER);
            title.setLetterSpacing(0.08f);
            splash.addView(title);

            ProgressBar progress = new ProgressBar(this);
            LinearLayout.LayoutParams progressParams = new LinearLayout.LayoutParams(
                    160, LinearLayout.LayoutParams.WRAP_CONTENT);
            progressParams.topMargin = 28;
            splash.addView(progress, progressParams);

            TextView status = new TextView(this);
            status.setText("Starting application...");
            status.setTextColor(Color.rgb(0, 229, 255));
            status.setTextSize(13);
            status.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            statusParams.topMargin = 16;
            splash.addView(status, statusParams);

            FrameLayout.LayoutParams splashParams = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT);
            root.addView(splash, splashParams);
            setContentView(root);

            webView.setWebViewClient(new WebViewClient() {
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    if (splash.getParent() == root) {
                        root.removeView(splash);
                    }
                }

                @Override
                public void onReceivedError(WebView view,
                        android.webkit.WebResourceRequest request,
                        android.webkit.WebResourceError error) {
                    super.onReceivedError(view, request, error);
                    if (request.isForMainFrame()) {
                        Log.e(TAG, "WebView failed to load: " + error.getDescription());
                        status.setText("Unable to load the application interface.");
                    }
                }
            });

            webView.loadUrl("file:///android_asset/index.html");
        } catch (RuntimeException | LinkageError error) {
            showStartupError(error);
        }
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            try {
                applyImmersiveMode();
            } catch (RuntimeException error) {
                Log.w(TAG, "Immersive mode unavailable", error);
            }
        }
    }

    private void applyImmersiveMode() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    }

    private void showStartupError(Throwable error) {
        Log.e(TAG, "Unable to start OpenWorld UI", error);
        TextView fallback = new TextView(this);
        fallback.setText("OpenWorld UI could not start. Please update Android System WebView and try again.");
        fallback.setTextSize(16);
        fallback.setTextColor(Color.WHITE);
        fallback.setBackgroundColor(Color.rgb(6, 9, 19));
        fallback.setPadding(32, 32, 32, 32);
        setContentView(fallback);
    }
}
