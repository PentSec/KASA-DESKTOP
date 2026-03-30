package com.tplink.hellotp.features.lightingeffects.overview.titlebar;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.lightingeffects.overview.customized.b;
import com.tplink.hellotp.features.lightingeffects.overview.customized.c;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.component.AbstractObservableUIComponent;
import com.tplink.hellotp.ui.mvp.d;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import wh.a;
import wh.b;
import zh.a;
import zh.b;
import zh.c;

/* JADX INFO: compiled from: LightingEffectsTitleBarComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00042\u00020\u00052\u00020\u0006B\u0019\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b'\u0010(J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\rH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\"\u0010\u001f\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/titlebar/LightingEffectsTitleBarComponent;", "Lcom/tplink/hellotp/ui/mvp/component/AbstractObservableUIComponent;", "Lzh/a;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lzh/a$a;", "Lwh/a$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "Lzh/b;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "c", "a", "onEvent", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/c;", "Lwh/b;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStart", "onStop", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "b", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "container", "", "Z", "canEdit", "d", "Lzh/a;", "()Lzh/a;", "setView", "(Lzh/a;)V", "view", "e", "Lcom/tplink/hellotp/ui/mvp/b;", "getPresenter", "()Lcom/tplink/hellotp/ui/mvp/b;", "setPresenter", "(Lcom/tplink/hellotp/ui/mvp/b;)V", "presenter", "<init>", "(Lcom/tplink/hellotp/ui/titlebar/TitleBarView;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectsTitleBarComponent extends AbstractObservableUIComponent<a, b<a>, a.InterfaceC0826a> implements a.InterfaceC0826a, a.InterfaceC0787a, b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TitleBarView container;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean canEdit;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private zh.a view;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.ui.mvp.b<zh.a> presenter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectsTitleBarComponent(TitleBarView container, boolean z11) {
        super(null, 1, null);
        j.h(container, "container");
        this.container = container;
        this.canEdit = z11;
        this.view = a();
        this.presenter = new d();
    }

    private final zh.a a() {
        return new zh.d(this.container, this.canEdit);
    }

    private final void c(zh.b bVar) {
        Iterator<a.InterfaceC0826a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(bVar);
        }
    }

    @Override // qn.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public zh.a getView() {
        return this.view;
    }

    @Override // qn.a
    public com.tplink.hellotp.ui.mvp.b<zh.a> getPresenter() {
        return this.presenter;
    }

    @Override // zh.a.InterfaceC0826a
    public void onEvent(zh.b event) {
        j.h(event, "event");
        if (event instanceof b.C0827b) {
            getView().k7(new c.EditModeState(true));
        } else if (event instanceof b.a) {
            getView().k7(new c.EditModeState(false));
        }
        c(event);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStart(owner);
        getView().Va(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStop(owner);
        getView().Va(this);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.b.a
    public void onEvent(com.tplink.hellotp.features.lightingeffects.overview.customized.c event) {
        j.h(event, "event");
        if (event instanceof c.EffectSelected ? true : j.c(event, c.a.f18247a)) {
            getView().k7(new c.EditModeState(false));
        }
    }

    @Override // wh.a.InterfaceC0787a
    public void onEvent(wh.b event) {
        j.h(event, "event");
        if (event instanceof b.C0788b ? true : j.c(event, b.a.f92112a)) {
            getView().k7(new c.EditModeState(false));
        }
    }
}
