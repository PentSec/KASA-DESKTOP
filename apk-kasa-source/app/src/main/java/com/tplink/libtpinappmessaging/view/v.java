package com.tplink.libtpinappmessaging.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: compiled from: WebDialog.java */
/* JADX INFO: loaded from: classes6.dex */
public class v extends Dialog implements View.OnClickListener, com.tplink.libtpinappmessaging.windowmanager.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f69852f = "v";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f69853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ProgressBar f69854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f69855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WebView f69856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f69857e;

    /* JADX INFO: compiled from: WebDialog.java */
    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            super.onProgressChanged(webView, i11);
            v.this.j(i11);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (str == null || str.contains("error") || str.contains("Error") || str.contains("http")) {
                return;
            }
            v.this.f69853a.setText(str);
        }
    }

    /* JADX INFO: compiled from: WebDialog.java */
    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            l70.j.d(str, webView, v.this.f69857e);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            l70.g.a(v.f69852f + " onReceivedError:" + str);
            v.this.f69855c.setVisibility(0);
            v.this.f69856d.setVisibility(8);
        }
    }

    public v(@NonNull Context context, String str, String str2) {
        this(context, a70.f.CustomDialog, str, str2);
    }

    private void h(String str) {
        this.f69853a = (TextView) findViewById(a70.c.tv_dialog_title);
        findViewById(a70.c.tv_dialog_close).setOnClickListener(this);
        findViewById(a70.c.tv_dialog_back).setOnClickListener(this);
        this.f69854b = (ProgressBar) findViewById(a70.c.f124pb);
        this.f69855c = (LinearLayout) findViewById(a70.c.ll_network_error);
        WebView webView = (WebView) findViewById(a70.c.web_view);
        this.f69856d = webView;
        WebSettings settings = webView.getSettings();
        l70.m.a(this.f69856d.getSettings());
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setJavaScriptEnabled(true);
        settings.setMixedContentMode(2);
        this.f69856d.setWebChromeClient(new a());
        this.f69856d.setWebViewClient(new b());
        l70.j.e(str, this.f69856d, this.f69857e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i11) {
        if (i11 == 100) {
            this.f69854b.setVisibility(8);
        } else {
            this.f69854b.setVisibility(0);
        }
        if (i11 < 10) {
            i11 = 10;
        }
        this.f69854b.setProgress(i11 <= 100 ? i11 : 100);
    }

    private void k() {
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(a70.f.DialogBottomTranslate);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public String Q4() {
        return f69852f;
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public void Y5(final com.tplink.libtpinappmessaging.windowmanager.b bVar) {
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tplink.libtpinappmessaging.view.u
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                bVar.onDismiss();
            }
        });
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public void Z9(Activity activity, FragmentManager fragmentManager) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        show();
    }

    @Override // android.app.Dialog
    public boolean isShowing() {
        return super.isShowing();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == a70.c.tv_dialog_close) {
            dismiss();
            return;
        }
        if (view.getId() == a70.c.tv_dialog_back) {
            WebView webView = this.f69856d;
            if (webView == null || !webView.canGoBack()) {
                dismiss();
            } else {
                this.f69856d.goBack();
            }
        }
    }

    public v(@NonNull Context context, int i11, String str, String str2) {
        super(context, i11);
        this.f69857e = str2;
        setContentView(a70.d.layout_web);
        k();
        h(str);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
    }
}
