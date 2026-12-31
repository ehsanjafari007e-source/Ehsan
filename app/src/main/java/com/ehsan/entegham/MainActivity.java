package com.ehsan.entegham;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.view.View;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().getDecorView().setSystemUiVisibility(5894|1024|512|4096);WebView w=new WebView(this);w.setBackgroundColor(0xff101018);WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);w.loadUrl("file:///android_asset/game.html");setContentView(w);}
 @Override public void onBackPressed(){setContentView(new WebView(this)); super.onBackPressed();}
}
