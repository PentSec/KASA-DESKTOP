package com.tplink.libtpinappmessaging.view;

import android.widget.FrameLayout;
import com.tplink.libtpinappmessaging.databinding.LayoutDiscoverNewBinding;
import kotlin.Metadata;

/* JADX INFO: compiled from: DiscoverView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 !2\u00020\u0001:\u0001\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006J\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015¨\u0006\""}, d2 = {"Lcom/tplink/libtpinappmessaging/view/DiscoverView;", "Landroid/widget/FrameLayout;", "", "newProgress", "Lpf0/j;", "setProgress", "", "getInterfaceStyleData", "url", "appType", "setUrl", "Lj70/b;", "discoveryListener", "Lj70/j;", "modalMessageListener", "setDiscoveryListener", "Lcom/tplink/libtpinappmessaging/databinding/LayoutDiscoverNewBinding;", "a", "Lcom/tplink/libtpinappmessaging/databinding/LayoutDiscoverNewBinding;", "binding", "b", "Ljava/lang/String;", "c", "Lcom/tplink/libtpinappmessaging/view/TPWebView;", "d", "Lcom/tplink/libtpinappmessaging/view/TPWebView;", "webView", "e", "Lj70/j;", "f", "INTERFACE_STYLE_LIGHT", "g", "INTERFACE_STYLE_DARK", "i", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class DiscoverView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private LayoutDiscoverNewBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String appType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TPWebView webView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private j70.j modalMessageListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String INTERFACE_STYLE_LIGHT;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String INTERFACE_STYLE_DARK;

    private final String getInterfaceStyleData() {
        return (getContext().getResources().getConfiguration().uiMode & 48) == 32 ? this.INTERFACE_STYLE_DARK : this.INTERFACE_STYLE_LIGHT;
    }

    private final void setProgress(int i11) {
        LayoutDiscoverNewBinding layoutDiscoverNewBinding = null;
        if (i11 == 100) {
            LayoutDiscoverNewBinding layoutDiscoverNewBinding2 = this.binding;
            if (layoutDiscoverNewBinding2 == null) {
                kotlin.jvm.internal.j.y("binding");
                layoutDiscoverNewBinding2 = null;
            }
            layoutDiscoverNewBinding2.f69687b.setVisibility(8);
        } else {
            LayoutDiscoverNewBinding layoutDiscoverNewBinding3 = this.binding;
            if (layoutDiscoverNewBinding3 == null) {
                kotlin.jvm.internal.j.y("binding");
                layoutDiscoverNewBinding3 = null;
            }
            layoutDiscoverNewBinding3.f69687b.setVisibility(0);
        }
        int i12 = i11 <= 100 ? i11 >= 10 ? i11 : 10 : 100;
        LayoutDiscoverNewBinding layoutDiscoverNewBinding4 = this.binding;
        if (layoutDiscoverNewBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            layoutDiscoverNewBinding = layoutDiscoverNewBinding4;
        }
        layoutDiscoverNewBinding.f69687b.setProgress(i12);
    }

    public final void setDiscoveryListener(j70.b bVar, j70.j jVar) {
        this.modalMessageListener = jVar;
    }

    public final void setUrl(String url, String appType) {
        kotlin.jvm.internal.j.h(url, "url");
        kotlin.jvm.internal.j.h(appType, "appType");
        this.url = url;
        this.appType = appType;
        l70.j.d(url, this.webView, appType);
    }
}
