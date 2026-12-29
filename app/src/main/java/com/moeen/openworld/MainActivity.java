package com.moeen.openworld;
import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
public class MainActivity extends Activity {
 private static final String TAG="OpenWorldUI";
 @Override protected void onCreate(Bundle state){super.onCreate(state);try{
  applyImmersiveMode(); WebView webView=new WebView(this); WebSettings settings=webView.getSettings();
  settings.setJavaScriptEnabled(true); settings.setDomStorageEnabled(true); settings.setAllowFileAccess(true);
  webView.setWebChromeClient(new WebChromeClient()); webView.setWebViewClient(new WebViewClient());
  setContentView(webView); webView.loadUrl("file:///android_asset/index.html");
 }catch(RuntimeException|LinkageError error){showStartupError(error);}}
 @Override public void onWindowFocusChanged(boolean hasFocus){super.onWindowFocusChanged(hasFocus);if(hasFocus)try{applyImmersiveMode();}catch(RuntimeException error){Log.w(TAG,"Immersive mode unavailable",error);}}
 private void applyImmersiveMode(){getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE|View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);}
 private void showStartupError(Throwable error){Log.e(TAG,"Unable to start OpenWorld UI",error);TextView fallback=new TextView(this);fallback.setText("OpenWorld UI could not start. Please update Android System WebView and try again.");fallback.setTextSize(16);fallback.setPadding(32,32,32,32);setContentView(fallback);}
}