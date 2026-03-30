package com.tplink.hellotp.ui.expandablelayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import net.cachapa.expandablelayout.ExpandableLayout;

/* JADX INFO: compiled from: AppExpandableLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout;", "Lnet/cachapa/expandablelayout/ExpandableLayout;", "Lnet/cachapa/expandablelayout/ExpandableLayout$c;", "Lpf0/j;", "k", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnExpansionUpdateListener", "", "expansionFraction", "", DefaultStatesBean.KEY_STATE, "c", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout$a;", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout$a;", "getListener", "()Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout$a;", "setListener", "(Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout$a;)V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AppExpandableLayout extends ExpandableLayout implements ExpandableLayout.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f22563o;

    /* JADX INFO: compiled from: AppExpandableLayout.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout$a;", "Lnet/cachapa/expandablelayout/ExpandableLayout$c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a extends ExpandableLayout.c {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppExpandableLayout(Context context) {
        super(context);
        j.h(context, "context");
        this.f22563o = new LinkedHashMap();
        k();
    }

    private final void k() {
        setOnExpansionUpdateListener(this);
    }

    @Override // net.cachapa.expandablelayout.ExpandableLayout.c
    public void c(float f11, int i11) {
        a aVar = this.listener;
        if (aVar != null) {
            aVar.c(f11, i11);
        }
    }

    public final a getListener() {
        return this.listener;
    }

    public final void setListener(a aVar) {
        this.listener = aVar;
    }

    @Override // net.cachapa.expandablelayout.ExpandableLayout
    public void setOnExpansionUpdateListener(ExpandableLayout.c cVar) {
        super.setOnExpansionUpdateListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppExpandableLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        j.h(context, "context");
        j.h(attrs, "attrs");
        this.f22563o = new LinkedHashMap();
        k();
    }
}
