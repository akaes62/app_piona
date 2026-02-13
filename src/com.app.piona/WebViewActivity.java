package com.app.piona;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class WebViewActivity extends Activity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Buat WebView
        WebView webView = new WebView(this);
        webView.setWebViewClient(new WebViewClient()); // buka di dalam app
        webView.getSettings().setJavaScriptEnabled(false); // matikan JS jika tidak perlu
        webView.getSettings().setBuiltInZoomControls(true); // bisa pinch-to-zoom
        webView.getSettings().setDisplayZoomControls(false); // sembunyikan tombol zoom
        
        // Load file HTML dari assets
        // Ganti "arabian_mate.html" dengan nama file Anda
        webView.loadUrl("file:///android_asset/arabian_mate.html");
        
        setContentView(webView);
    }
}