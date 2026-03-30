package com.tplink.hellotp.features.lightingeffects.overview.predefined;

import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.lightingeffects.overview.customized.b;
import com.tplink.hellotp.features.lightingeffects.overview.customized.c;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.a;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.b;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.c;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.d;
import com.tplink.hellotp.ui.mvp.component.AbstractObservableUIComponent;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import wh.a;
import wh.b;
import x7.i;
import zh.a;
import zh.b;

/* JADX INFO: compiled from: PredefinedEffectsSectionComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B-\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010#\u001a\u00020 \u0012\b\b\u0002\u0010&\u001a\u00020$¢\u0006\u0004\b3\u00104J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0017J\b\u0010\u000f\u001a\u00020\u0003H\u0017J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0016H\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0017H\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0018H\u0016R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\"\u0010,\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b!\u0010)\"\u0004\b*\u0010+R\"\u00102\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b\u001b\u0010/\"\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/PredefinedEffectsSectionComponent;", "Lcom/tplink/hellotp/ui/mvp/component/AbstractObservableUIComponent;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b$a;", "Lzh/a$a;", "Lwh/a$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/c;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "e", "Landroid/view/ViewGroup;", "container", "b", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onCreate", "onStart", "onStop", "onEvent", "Lzh/b;", "Lwh/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/c;", "Landroid/view/ViewGroup;", "Lcom/tplinkra/iot/devices/DeviceContext;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "d", "Z", "pickerMode", "Lw8/e;", "Lw8/e;", "filter", "f", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b;", "()Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b;", "setView", "(Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b;)V", "view", "g", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/a;", "()Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/a;", "setPresenter", "(Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/a;)V", "presenter", "<init>", "(Landroid/view/ViewGroup;Lcom/tplinkra/iot/devices/DeviceContext;ZLw8/e;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class PredefinedEffectsSectionComponent extends AbstractObservableUIComponent<b, a, b.a> implements b.a, a.InterfaceC0826a, a.InterfaceC0787a, b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup container;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean pickerMode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final w8.e filter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b view;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a presenter;

    public /* synthetic */ PredefinedEffectsSectionComponent(ViewGroup viewGroup, DeviceContext deviceContext, boolean z11, w8.e eVar, int i11, kotlin.jvm.internal.f fVar) {
        this(viewGroup, deviceContext, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? new w8.d(null, null, 3, null) : eVar);
    }

    private final void e(c cVar) {
        Iterator<b.a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(cVar);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public a a() {
        i iVarU = i.u();
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) iVarU.h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor = (com.tplink.hellotp.domain.lightingeffects.a) iVarU.h().get(com.tplink.hellotp.domain.lightingeffects.a.class);
        k8.b lightingEffectsVersionConfigRepository = (k8.b) iVarU.h().get(k8.b.class);
        zd0.a aVarT = zd0.a.t(iVarU);
        j.g(aVarT, "getAppConfig(app)");
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        j.g(applyLightingEffectInteractor, "applyLightingEffectInteractor");
        j.g(lightingEffectsVersionConfigRepository, "lightingEffectsVersionConfigRepository");
        return new PredefinedEffectsSectionPresenter(aVarT, lightingEffectsRepository, applyLightingEffectInteractor, lightingEffectsVersionConfigRepository);
    }

    @VisibleForTesting(otherwise = 2)
    public b b(ViewGroup container) {
        j.h(container, "container");
        return new f(container);
    }

    @Override // qn.a
    /* JADX INFO: renamed from: c, reason: from getter */
    public a getPresenter() {
        return this.presenter;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: d, reason: from getter */
    public b getView() {
        return this.view;
    }

    @Override // com.tplink.hellotp.ui.mvp.component.AbstractUIComponent, androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onCreate(owner);
        if (this.pickerMode) {
            getView().eb(d.h.f18305a);
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.predefined.b.a
    public void onEvent(c event) {
        j.h(event, "event");
        if (event instanceof c.EffectApplied) {
            c.EffectApplied effectApplied = (c.EffectApplied) event;
            AbstractLightingEffect lightingEffect = effectApplied.getViewModel().getLightingEffect();
            PredefinedEffect predefinedEffect = lightingEffect instanceof PredefinedEffect ? (PredefinedEffect) lightingEffect : null;
            if (predefinedEffect != null) {
                getView().eb(new d.EffectAppliedState(effectApplied.getViewModel(), effectApplied.getPosition()));
                a.C0312a.a(getPresenter(), this.deviceContext, predefinedEffect, false, 4, null);
            }
        } else if (event instanceof c.EffectSelected) {
            c.EffectSelected effectSelected = (c.EffectSelected) event;
            getView().eb(new d.EffectSelectedState(effectSelected.getViewModel(), effectSelected.getPosition(), effectSelected.getSelected()));
        }
        e(event);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStart(owner);
        getView().Va(this);
        getPresenter().e4(getView().w0(), this.deviceContext, this.pickerMode, this.filter);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStop(owner);
        getView().fc(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PredefinedEffectsSectionComponent(ViewGroup container, DeviceContext deviceContext, boolean z11, w8.e filter) {
        super(null, 1, null);
        j.h(container, "container");
        j.h(filter, "filter");
        this.container = container;
        this.deviceContext = deviceContext;
        this.pickerMode = z11;
        this.filter = filter;
        this.view = b(container);
        this.presenter = a();
    }

    @Override // zh.a.InterfaceC0826a
    public void onEvent(zh.b event) {
        j.h(event, "event");
        if (event instanceof b.C0827b) {
            getView().eb(new d.EditModeState(true));
        } else if (event instanceof b.a) {
            getView().eb(new d.EditModeState(false));
        }
    }

    @Override // wh.a.InterfaceC0787a
    public void onEvent(wh.b event) {
        j.h(event, "event");
        if (event instanceof b.C0788b ? true : j.c(event, b.a.f92112a)) {
            getView().eb(new d.EditModeState(false));
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.b.a
    public void onEvent(com.tplink.hellotp.features.lightingeffects.overview.customized.c event) {
        j.h(event, "event");
        if (event instanceof c.EffectSelected ? true : j.c(event, c.a.f18247a)) {
            if (this.pickerMode) {
                getView().eb(d.a.f18295a);
            } else {
                getView().eb(new d.EditModeState(false));
            }
        }
    }
}
