package com.handmark.pulltorefresh.library;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tplink.libtpcontrols.i;

/* JADX INFO: loaded from: classes2.dex */
public class PullToRefreshWebView extends PullToRefreshBase<WebView> {
    private static final PullToRefreshBase.e<WebView> Q = new PullToRefreshBase.e() { // from class: com.handmark.pulltorefresh.library.f
        @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.e
        public final void a(PullToRefreshBase pullToRefreshBase) {
            PullToRefreshWebView.L(pullToRefreshBase);
        }
    };
    private final WebChromeClient P;

    class a extends WebChromeClient {
        a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (i11 == 100) {
                PullToRefreshWebView.this.w();
            }
        }
    }

    @TargetApi(9)
    final class b extends WebView {
        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        private int a() {
            return (int) Math.max(0.0d, Math.floor(((WebView) PullToRefreshWebView.this.f9468q).getContentHeight() * ((WebView) PullToRefreshWebView.this.f9468q).getScale()) - ((double) ((getHeight() - getPaddingBottom()) - getPaddingTop())));
        }

        @Override // android.view.View
        protected boolean overScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
            boolean zOverScrollBy = super.overScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
            c.b(PullToRefreshWebView.this, i11, i13, i12, i14, a(), 2, 1.5f, z11);
            return zOverScrollBy;
        }
    }

    public PullToRefreshWebView(Context context) {
        super(context);
        a aVar = new a();
        this.P = aVar;
        setOnRefreshListener(Q);
        ((WebView) this.f9468q).setWebChromeClient(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(PullToRefreshBase pullToRefreshBase) {
        ((WebView) pullToRefreshBase.getRefreshableView()).reload();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public WebView i(Context context, AttributeSet attributeSet) {
        b bVar = new b(context, attributeSet);
        bVar.setId(i.webview);
        return bVar;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean q() {
        return ((float) ((WebView) this.f9468q).getScrollY()) >= ((float) Math.floor((double) (((float) ((WebView) this.f9468q).getContentHeight()) * ((WebView) this.f9468q).getScale()))) - ((float) ((WebView) this.f9468q).getHeight());
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean r() {
        return ((WebView) this.f9468q).getScrollY() == 0;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void t(Bundle bundle) {
        super.t(bundle);
        ((WebView) this.f9468q).restoreState(bundle);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void u(Bundle bundle) {
        super.u(bundle);
        ((WebView) this.f9468q).saveState(bundle);
    }

    public PullToRefreshWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        this.P = aVar;
        setOnRefreshListener(Q);
        ((WebView) this.f9468q).setWebChromeClient(aVar);
    }
}
