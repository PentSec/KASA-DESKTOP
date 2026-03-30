package com.tplink.iot.view.about;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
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
public abstract class AbsCommonWebActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f49275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f49276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressBar f49277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPMaterialDialogV2 f49278d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f49279e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MenuItem f49280f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Toolbar f49281g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f49282i;

    private class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (i11 == 100) {
                AbsCommonWebActivity.this.f49277c.setVisibility(8);
            } else {
                AbsCommonWebActivity.this.f49277c.setProgress(i11);
            }
        }
    }

    private void mh() {
        if (this.f49275a.canGoBack()) {
            this.f49275a.goBack();
        } else {
            finish();
        }
    }

    @SuppressLint({"JavascriptInterface"})
    private void ph() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f49279e = intent.getStringExtra("url");
        }
        View viewFindViewById = findViewById(R.id.webview_load_failed_layout);
        this.f49276b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f49276b.setOnClickListener(this);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressbar);
        this.f49277c = progressBar;
        progressBar.setMax(100);
        this.f49277c.setVisibility(0);
        WebView webView = (WebView) findViewById(R.id.webview);
        this.f49275a = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setSavePassword(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        this.f49275a.setWebViewClient(new c());
        this.f49275a.setWebChromeClient(new b());
        this.f49275a.addJavascriptInterface(nh(), oh());
    }

    private void qh() {
        if (!g0.g(this)) {
            this.f49282i = true;
            this.f49276b.setVisibility(0);
            this.f49275a.setVisibility(8);
            this.f49277c.setVisibility(8);
            return;
        }
        this.f49282i = false;
        this.f49277c.setProgress(0);
        this.f49277c.setVisibility(0);
        this.f49276b.setVisibility(8);
        this.f49275a.setVisibility(8);
        this.f49275a.loadUrl(this.f49279e);
    }

    public abstract Object nh();

    public abstract String oh();

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        mh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.webview_load_failed_layout) {
            return;
        }
        qh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_common_web);
        if (k.a() == 0) {
            return;
        }
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f49281g = toolbar;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            String stringExtra = getIntent().getStringExtra("toolbar_title");
            if (!TextUtils.isEmpty(stringExtra)) {
                setToolbarTitle(stringExtra);
            }
        }
        ph();
        qh();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_close, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_close);
        this.f49280f = menuItemFindItem;
        menuItemFindItem.setVisible(false);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.common_close) {
            finish();
            return true;
        }
        if (itemId != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        mh();
        return false;
    }

    private class c extends WebViewClient {

        class a implements TPMaterialDialogV2.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f49285a;

            a(String str) {
                this.f49285a = str;
            }

            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public void onClick(View view) {
                AbsCommonWebActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(this.f49285a)));
            }
        }

        private c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (AbsCommonWebActivity.this.f49280f != null) {
                AbsCommonWebActivity.this.f49280f.setVisible(AbsCommonWebActivity.this.f49275a != null && AbsCommonWebActivity.this.f49275a.canGoBack());
            }
            if (AbsCommonWebActivity.this.f49282i || AbsCommonWebActivity.this.f49276b == null || AbsCommonWebActivity.this.f49275a == null) {
                return;
            }
            AbsCommonWebActivity.this.f49276b.setVisibility(8);
            AbsCommonWebActivity.this.f49275a.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            AbsCommonWebActivity.this.f49282i = true;
            if (AbsCommonWebActivity.this.f49276b != null && AbsCommonWebActivity.this.f49275a != null) {
                AbsCommonWebActivity.this.f49276b.setVisibility(0);
                AbsCommonWebActivity.this.f49275a.setVisibility(8);
            }
            super.onReceivedError(webView, i11, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith("tel:")) {
                webView.loadUrl(str);
                return true;
            }
            if (AbsCommonWebActivity.this.f49278d == null) {
                TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(AbsCommonWebActivity.this);
                AbsCommonWebActivity.this.f49278d = builder.k(str.substring(4), R.color.feedback_call_title_color).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.feed_back_hotline_call, R.color.common_iot_main_blue, new a(str)).g(8, 8).create();
            }
            AbsCommonWebActivity.this.f49278d.show();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            AbsCommonWebActivity.this.f49282i = true;
            if (AbsCommonWebActivity.this.f49276b != null && AbsCommonWebActivity.this.f49275a != null) {
                AbsCommonWebActivity.this.f49276b.setVisibility(0);
                AbsCommonWebActivity.this.f49275a.setVisibility(8);
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }
}
