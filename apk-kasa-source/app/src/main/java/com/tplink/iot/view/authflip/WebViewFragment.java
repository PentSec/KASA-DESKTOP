package com.tplink.iot.view.authflip;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.g0;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class WebViewFragment extends BaseAppFlipFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WebView f49396d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ProgressBar f49397e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f49398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f49399g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FragmentActivity activity = WebViewFragment.this.getActivity();
            Objects.requireNonNull(activity);
            activity.onBackPressed();
        }
    }

    private class b extends WebViewClient {
        private b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewFragment.this.f49399g || WebViewFragment.this.f49398f == null || WebViewFragment.this.f49396d == null) {
                return;
            }
            WebViewFragment.this.f49398f.setVisibility(8);
            WebViewFragment.this.f49396d.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return false;
        }

        /* synthetic */ b(WebViewFragment webViewFragment, a aVar) {
            this();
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
                WebViewFragment.this.f49397e.setVisibility(8);
            } else {
                WebViewFragment.this.f49397e.setProgress(i11);
            }
        }

        /* synthetic */ c(WebViewFragment webViewFragment, a aVar) {
            this();
        }
    }

    private void Vc() {
        setHasOptionsMenu(true);
        ((Toolbar) this.f49359a.findViewById(R.id.toolbar)).setNavigationOnClickListener(new a());
        ProgressBar progressBar = (ProgressBar) this.f49359a.findViewById(R.id.web_progressbar);
        this.f49397e = progressBar;
        progressBar.setMax(100);
        this.f49397e.setVisibility(0);
        View viewFindViewById = this.f49359a.findViewById(R.id.web_refresh_layout);
        this.f49398f = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.authflip.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f49423a.Wc(view);
            }
        });
        this.f49397e.setProgress(0);
        WebView webView = (WebView) this.f49359a.findViewById(R.id.lwa_webview);
        this.f49396d = webView;
        Zc(webView.getSettings());
        a aVar = null;
        this.f49396d.setWebViewClient(new b(this, aVar));
        this.f49396d.setWebChromeClient(new c(this, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wc(View view) {
        Yc();
    }

    private void Yc() {
        if (!g0.g(getActivity())) {
            this.f49399g = true;
            this.f49398f.setVisibility(0);
            this.f49396d.setVisibility(8);
            this.f49397e.setVisibility(8);
            return;
        }
        this.f49399g = false;
        this.f49397e.setProgress(0);
        this.f49397e.setVisibility(0);
        this.f49398f.setVisibility(8);
        this.f49396d.loadUrl(this.f49361c.e0());
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void Zc(WebSettings webSettings) {
        webSettings.setJavaScriptEnabled(true);
        webSettings.setAllowFileAccess(false);
        webSettings.setAllowContentAccess(false);
        webSettings.setSavePassword(false);
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment
    public int getLayoutId() {
        return R.layout.fragment_webview;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Vc();
        Yc();
    }
}
