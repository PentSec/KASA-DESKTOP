package com.tplink.iot.view.wss;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.annotation.RequiresApi;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.g0;

/* JADX INFO: loaded from: classes5.dex */
public class WssAmazonInstrWebActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f57862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f57863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f57864e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f57860a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ProgressBar f57861b = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f57865f = false;

    private class b extends WebViewClient {
        private b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WssAmazonInstrWebActivity.this.f57863d || WssAmazonInstrWebActivity.this.f57862c == null || WssAmazonInstrWebActivity.this.f57860a == null) {
                return;
            }
            WssAmazonInstrWebActivity.this.f57862c.setVisibility(8);
            WssAmazonInstrWebActivity.this.f57860a.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
        }
    }

    private class c extends WebChromeClient {
        private c() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (i11 == 100) {
                WssAmazonInstrWebActivity.this.f57861b.setVisibility(8);
            } else {
                WssAmazonInstrWebActivity.this.f57861b.setProgress(i11);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            if (WssAmazonInstrWebActivity.this.f57865f) {
                WssAmazonInstrWebActivity.this.setToolbarTitle(str);
            }
        }
    }

    public static void jh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) WssAmazonInstrWebActivity.class);
        intent.putExtra("UrlExtra", str);
        activity.startActivity(intent);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void kh() {
        setToolbarTitle("");
        View viewFindViewById = findViewById(R.id.web_refresh_layout);
        this.f57862c = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.web_progressbar);
        this.f57861b = progressBar;
        progressBar.setMax(100);
        WebView webView = (WebView) findViewById(R.id.webview);
        this.f57860a = webView;
        oh(webView.getSettings());
        this.f57860a.getSettings().setAllowFileAccess(false);
        this.f57860a.getSettings().setAllowContentAccess(false);
        this.f57860a.getSettings().setSavePassword(false);
        this.f57860a.setWebViewClient(new b());
        this.f57860a.setWebChromeClient(new c());
    }

    public static void lh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) WssAmazonInstrWebActivity.class);
        intent.putExtra("UrlExtra", str);
        context.startActivity(intent);
    }

    public static void mh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) WssAmazonInstrWebActivity.class);
        intent.putExtra("UrlExtra", str);
        intent.putExtra("ShowTitleExtra", true);
        context.startActivity(intent);
    }

    private void nh() {
        if (!g0.g(this)) {
            this.f57863d = true;
            this.f57862c.setVisibility(0);
            this.f57860a.setVisibility(8);
            this.f57861b.setVisibility(8);
            return;
        }
        this.f57863d = false;
        this.f57861b.setProgress(0);
        this.f57861b.setVisibility(0);
        this.f57862c.setVisibility(8);
        this.f57860a.loadUrl(this.f57864e);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void oh(WebSettings webSettings) {
        webSettings.setJavaScriptEnabled(true);
        webSettings.setAllowFileAccess(false);
        webSettings.setAllowContentAccess(false);
        webSettings.setSavePassword(false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f57860a.canGoBack()) {
            this.f57860a.goBack();
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.web_refresh_layout) {
            nh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_wss_amazon_instr_web);
        this.f57864e = getIntent().getStringExtra("UrlExtra");
        this.f57865f = getIntent().getBooleanExtra("ShowTitleExtra", false);
        kh();
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        WebView webView = this.f57860a;
        if (webView != null) {
            webView.stopLoading();
            this.f57860a.getSettings().setJavaScriptEnabled(false);
            this.f57860a.clearHistory();
            this.f57860a.removeAllViews();
            this.f57860a.destroy();
            this.f57860a = null;
        }
        super.onDestroy();
    }
}
