package com.example.scorecounting;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

// Class ka naam aur File ka naam (WebViewActivity) same hona chahiye
public class WebViewActivity extends AppCompatActivity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview);

        webView = findViewById(R.id.webView);

        // Section 7.3: JavaScript Enable karna
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);

        // App ke andar page kholne ke liye
        webView.setWebViewClient(new WebViewClient());

        // Section 7.2: URL Load karna
        webView.loadUrl("https://www.google.com");
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}