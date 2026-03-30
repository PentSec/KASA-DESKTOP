package com.tplink.iot.view.about;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.g0;

/* JADX INFO: loaded from: classes5.dex */
public class AboutWebActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected WebView f49264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ProgressBar f49265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49266c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPMaterialDialogV2 f49267d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f49268e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialogV2 f49269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f49270g;

    private class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (i11 == 100) {
                AboutWebActivity.this.f49265b.setVisibility(8);
            } else {
                AboutWebActivity.this.f49265b.setProgress(i11);
            }
        }
    }

    private void kh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f49268e = intent.getStringExtra("url");
        }
        setSupportActionBar((Toolbar) findViewById(R.id.toolbar));
        String stringExtra = getIntent().getStringExtra("toolbar_title");
        if (!TextUtils.isEmpty(stringExtra)) {
            setToolbarTitle(stringExtra);
        }
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressbar);
        this.f49265b = progressBar;
        progressBar.setMax(100);
        View viewFindViewById = findViewById(R.id.reflash_layout);
        this.f49266c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f49266c.setOnClickListener(this);
        WebView webView = (WebView) findViewById(R.id.webview);
        this.f49264a = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setSavePassword(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        this.f49264a.setWebViewClient(new c());
        this.f49264a.setWebChromeClient(new b());
        mh();
    }

    public static void lh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", context.getString(R.string.common_user_manual));
        intent.putExtra("url", str);
        context.startActivity(intent);
    }

    private void mh() {
        if (!g0.g(this)) {
            this.f49270g = true;
            this.f49266c.setVisibility(0);
            this.f49264a.setVisibility(8);
            this.f49265b.setVisibility(8);
            return;
        }
        this.f49270g = false;
        this.f49265b.setProgress(0);
        this.f49265b.setVisibility(0);
        this.f49266c.setVisibility(8);
        this.f49264a.loadUrl(this.f49268e);
        this.f49264a.setVisibility(4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.reflash_layout) {
            return;
        }
        mh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_web);
        if (k.a() == 0) {
            return;
        }
        kh();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f49267d;
        if (tPMaterialDialogV2 != null && tPMaterialDialogV2.isShowing()) {
            this.f49267d.dismiss();
            this.f49267d = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f49269f;
        if (tPMaterialDialogV22 != null && tPMaterialDialogV22.isShowing()) {
            this.f49269f.dismiss();
            this.f49269f = null;
        }
        super.onDestroy();
        WebView webView = this.f49264a;
        if (webView != null) {
            webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            this.f49264a.clearHistory();
            ((ViewGroup) this.f49264a.getParent()).removeView(this.f49264a);
            this.f49264a.destroy();
            this.f49264a = null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 == 4) {
            TPMaterialDialogV2 tPMaterialDialogV2 = this.f49267d;
            if (tPMaterialDialogV2 != null && tPMaterialDialogV2.isShowing()) {
                this.f49267d.dismiss();
                this.f49267d = null;
                return true;
            }
            TPMaterialDialogV2 tPMaterialDialogV22 = this.f49269f;
            if (tPMaterialDialogV22 != null && tPMaterialDialogV22.isShowing()) {
                this.f49269f.dismiss();
                this.f49269f = null;
                return true;
            }
        }
        finish();
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    private class c extends WebViewClient {

        class a implements TPMaterialDialogV2.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f49273a;

            a(String str) {
                this.f49273a = str;
            }

            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public void onClick(View view) {
                AboutWebActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(this.f49273a)));
            }
        }

        private c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (AboutWebActivity.this.f49270g) {
                return;
            }
            if (AboutWebActivity.this.f49266c != null) {
                AboutWebActivity.this.f49266c.setVisibility(8);
            }
            WebView webView2 = AboutWebActivity.this.f49264a;
            if (webView2 != null) {
                webView2.setVisibility(0);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            AboutWebActivity.this.f49270g = true;
            if (AboutWebActivity.this.f49266c != null) {
                AboutWebActivity.this.f49266c.setVisibility(0);
            }
            WebView webView2 = AboutWebActivity.this.f49264a;
            if (webView2 != null) {
                webView2.setVisibility(8);
            }
            super.onReceivedError(webView, i11, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith("tel:")) {
                webView.loadUrl(str);
                return true;
            }
            if (AboutWebActivity.this.f49267d == null) {
                TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(AboutWebActivity.this);
                AboutWebActivity.this.f49267d = builder.k(str.substring(4), R.color.feedback_call_title_color).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.feed_back_hotline_call, R.color.common_iot_main_blue, new a(str)).g(8, 8).create();
            }
            AboutWebActivity.this.f49267d.show();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            AboutWebActivity.this.f49270g = true;
            if (AboutWebActivity.this.f49266c != null) {
                AboutWebActivity.this.f49266c.setVisibility(0);
            }
            WebView webView2 = AboutWebActivity.this.f49264a;
            if (webView2 != null) {
                webView2.setVisibility(8);
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }
}
