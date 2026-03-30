package com.handmark.pulltorefresh.library.extras;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import com.handmark.pulltorefresh.library.PullToRefreshWebView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class PullToRefreshWebView2 extends PullToRefreshWebView {
    private a W;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final AtomicBoolean f9510b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final AtomicBoolean f9511p0;

    final class a {
        a() {
        }
    }

    public PullToRefreshWebView2(Context context) {
        super(context);
        this.f9511p0 = new AtomicBoolean(false);
        this.f9510b1 = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshWebView, com.handmark.pulltorefresh.library.PullToRefreshBase
    @SuppressLint({"JavascriptInterface"})
    /* JADX INFO: renamed from: K */
    public WebView i(Context context, AttributeSet attributeSet) {
        WebView webViewI = super.i(context, attributeSet);
        a aVar = new a();
        this.W = aVar;
        webViewI.addJavascriptInterface(aVar, "ptr");
        return webViewI;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshWebView, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean q() {
        getRefreshableView().loadUrl("javascript:isReadyForPullUp();");
        return this.f9510b1.get();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshWebView, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean r() {
        getRefreshableView().loadUrl("javascript:isReadyForPullDown();");
        return this.f9511p0.get();
    }

    public PullToRefreshWebView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9511p0 = new AtomicBoolean(false);
        this.f9510b1 = new AtomicBoolean(false);
    }
}
