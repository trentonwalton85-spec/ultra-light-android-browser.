package com.example.lightbrowser;

import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {
    private WebView webView;
    private EditText urlInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        urlInput = findViewById(R.id.urlInput);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnForward = findViewById(R.id.btnForward);
        Button btnGo = findViewById(R.id.btnGo);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                urlInput.setText(url);
            }
        });

        btnBack.setOnClickListener(v -> {
            if (webView.canGoBack()) webView.goBack();
        });
        btnForward.setOnClickListener(v -> {
            if (webView.canGoForward()) webView.goForward();
        });
        btnGo.setOnClickListener(v -> loadInput());

        urlInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_GO) {
                loadInput();
                return true;
            }
            return false;
        });

        webView.loadUrl("https://lite.duckduckgo.com/lite/");
    }

    private void loadInput() {
        String raw = urlInput.getText().toString().trim();
        if (raw.isEmpty()) return;
        if (raw.contains(".") && !raw.contains(" ")) {
            String target = (raw.startsWith("http://") || raw.startsWith("https://"))
                ? raw : "https://" + raw;
            webView.loadUrl(target);
        } else {
            String query = URLEncoder.encode(raw, StandardCharsets.UTF_8);
            webView.loadUrl("https://duckduckgo.com/?q=" + query);
        }
    }
}
