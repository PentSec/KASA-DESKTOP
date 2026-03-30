package com.tplink.hellotp.features.kasaweb;

import android.annotation.TargetApi;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import java.lang.ref.WeakReference;
import ph.a;
import ph.b;
import ph.e;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractKasaWebActivity<V extends ph.b, P extends ph.a<V>> extends AbstractMvpActivity<V, P> implements ph.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f17914q = "AbstractKasaWebActivity";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f17915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f17916s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WebView f17917k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected e f17918o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f17919p;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            AbstractKasaWebActivity.this.finish();
        }
    }

    private static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<AbstractKasaWebActivity> f17921a;

        b(AbstractKasaWebActivity abstractKasaWebActivity) {
            this.f17921a = new WeakReference<>(abstractKasaWebActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AbstractKasaWebActivity abstractKasaWebActivity;
            super.handleMessage(message);
            String str = (String) message.getData().get("url");
            if (TextUtils.isEmpty(str) || (abstractKasaWebActivity = this.f17921a.get()) == null) {
                return;
            }
            abstractKasaWebActivity.Bh(str);
        }
    }

    private class c extends WebViewClient {
        private c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            r.a(AbstractKasaWebActivity.f17914q, "onPageFinished url = " + str);
            AbstractKasaWebActivity.this.Mf(false);
            AbstractKasaWebActivity.this.Ch(str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            r.a(AbstractKasaWebActivity.f17914q, "onPageStarted url = " + str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            r.b(AbstractKasaWebActivity.f17914q, "onReceivedError -  errorCode = " + i11 + " description = " + str + " failingUrl = " + str2);
            AbstractKasaWebActivity.this.Mf(false);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }

        /* synthetic */ c(AbstractKasaWebActivity abstractKasaWebActivity, a aVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            webView.loadUrl(webResourceRequest.getUrl().toString());
            return true;
        }
    }

    private class d extends WebChromeClient {
        private d() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z11, boolean z12, Message message) {
            r.a(AbstractKasaWebActivity.f17914q, "onCreateWindow");
            AbstractKasaWebActivity.this.f17917k.requestFocusNodeHref(AbstractKasaWebActivity.this.f17919p.obtainMessage());
            return false;
        }

        /* synthetic */ d(AbstractKasaWebActivity abstractKasaWebActivity, a aVar) {
            this();
        }
    }

    static {
        String simpleName = AbstractKasaWebActivity.class.getSimpleName();
        f17915r = simpleName + "_TAG_ERROR_DIALOG";
        f17916s = simpleName + "_TAG_PROGRESS_FRAGMENT";
    }

    private void Ah() {
        a aVar = null;
        this.f17917k.setWebViewClient(new c(this, aVar));
        this.f17917k.setWebChromeClient(new d(this, aVar));
        this.f17917k.getSettings().setDomStorageEnabled(true);
        this.f17917k.getSettings().setJavaScriptEnabled(true);
        this.f17917k.getSettings().setAllowFileAccess(false);
        this.f17917k.getSettings().setAllowContentAccess(false);
        this.f17917k.getSettings().setSavePassword(false);
        this.f17917k.getSettings().setSupportMultipleWindows(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mf(boolean z11) {
        if (z11) {
            ln.b.e(this, f17914q, getString(p.toast_waiting), true);
        } else {
            ln.b.g(this, f17914q);
        }
    }

    protected void Ch(String str) {
        if (this.f17918o.k(str)) {
            getPresenter().K7(str);
        }
    }

    @Override // ph.b
    public void Nf(IOTResponse iOTResponse) {
        Mf(false);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String str = f17915r;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(this);
            builderTc.setPositiveButton(p.button_ok_uppercase, new a());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.alert_setting_creation_fail_title), getString(p.request_failed_dialog_message), builderTc);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(this, str);
        }
    }

    @Override // ph.b
    public void lb(String str) {
        this.f17917k.loadUrl(str);
    }

    @Override // ph.b
    public void n(IOTResponse iOTResponse) {
        Mf(false);
        String msg = iOTResponse.getMsg();
        if (TextUtils.isEmpty(msg)) {
            msg = getString(p.text_something_went_wrong);
        }
        Toast.makeText(this, msg, 0).show();
    }

    @Override // ph.b
    public void o7() {
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f17917k.isFocused() && this.f17917k.canGoBack()) {
            this.f17917k.goBack();
        } else {
            getPresenter().K7(this.f17917k.getUrl());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f17918o = zh();
        super.onCreate(bundle);
        setContentView(j.activity_kasa_web);
        this.f17917k = (WebView) findViewById(i.web_content);
        this.f17919p = new b(this);
        Ah();
        if (getPresenter() != null) {
            Mf(true);
            getPresenter().H1();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: yh, reason: merged with bridge method [inline-methods] */
    public P i1() {
        return new ph.c(zd0.a.s(this), this.f17918o);
    }

    protected abstract e zh();
}
