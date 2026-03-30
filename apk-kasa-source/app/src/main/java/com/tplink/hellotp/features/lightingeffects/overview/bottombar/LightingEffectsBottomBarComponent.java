package com.tplink.hellotp.features.lightingeffects.overview.bottombar;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.b;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.c;
import com.tplink.hellotp.ui.bottomsheet.PersistentBottomSheetView;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.component.AbstractObservableUIComponent;
import com.tplink.hellotp.ui.mvp.d;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import wh.a;
import wh.b;
import wh.c;
import zh.a;
import zh.b;

/* JADX INFO: compiled from: LightingEffectsBottomBarComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00042\u00020\u00052\u00020\u0006B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b#\u0010$J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0012H\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u001b\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/bottombar/LightingEffectsBottomBarComponent;", "Lcom/tplink/hellotp/ui/mvp/component/AbstractObservableUIComponent;", "Lwh/a;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lwh/a$a;", "Lzh/a$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b$a;", "a", "Lwh/b;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "c", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStart", "onStop", "Lzh/b;", "onEvent", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/c;", "Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView;", "b", "Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView;", "container", "Lwh/a;", "()Lwh/a;", "setView", "(Lwh/a;)V", "view", "d", "Lcom/tplink/hellotp/ui/mvp/b;", "getPresenter", "()Lcom/tplink/hellotp/ui/mvp/b;", "setPresenter", "(Lcom/tplink/hellotp/ui/mvp/b;)V", "presenter", "<init>", "(Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectsBottomBarComponent extends AbstractObservableUIComponent<a, b<a>, a.InterfaceC0787a> implements a.InterfaceC0787a, a.InterfaceC0826a, b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PersistentBottomSheetView container;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private wh.a view;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.ui.mvp.b<wh.a> presenter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectsBottomBarComponent(PersistentBottomSheetView container) {
        super(null, 1, null);
        j.h(container, "container");
        this.container = container;
        this.view = a();
        this.presenter = new d();
    }

    private final wh.a a() {
        return new wh.d(this.container);
    }

    private final void c(wh.b bVar) {
        Iterator<a.InterfaceC0787a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(bVar);
        }
    }

    @Override // qn.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public wh.a getView() {
        return this.view;
    }

    @Override // qn.a
    public com.tplink.hellotp.ui.mvp.b<wh.a> getPresenter() {
        return this.presenter;
    }

    @Override // zh.a.InterfaceC0826a
    public void onEvent(zh.b event) {
        j.h(event, "event");
        if (event instanceof b.C0827b) {
            getView().oc(new c.ExpandedState(true));
        } else if (event instanceof b.a) {
            getView().oc(new c.ExpandedState(false));
        }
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
        getView().fc(this);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.predefined.b.a
    public void onEvent(com.tplink.hellotp.features.lightingeffects.overview.predefined.c event) {
        j.h(event, "event");
        if (event instanceof c.EffectSelected) {
            getView().oc(new c.ActionsEnabledState(((c.EffectSelected) event).getSelected(), false));
        } else if (event instanceof c.C0313c) {
            getView().oc(new c.ActionsEnabledState(false, false));
        }
    }

    @Override // wh.a.InterfaceC0787a
    public void onEvent(wh.b event) {
        j.h(event, "event");
        if (event instanceof b.C0788b ? true : j.c(event, b.a.f92112a)) {
            getView().oc(new c.ExpandedState(false));
        }
        c(event);
    }
}
