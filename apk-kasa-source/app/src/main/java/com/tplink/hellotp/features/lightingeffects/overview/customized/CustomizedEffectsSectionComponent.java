package com.tplink.hellotp.features.lightingeffects.overview.customized;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectActivity;
import com.tplink.hellotp.features.lightingeffects.overview.customized.a;
import com.tplink.hellotp.features.lightingeffects.overview.customized.b;
import com.tplink.hellotp.features.lightingeffects.overview.customized.c;
import com.tplink.hellotp.features.lightingeffects.overview.customized.d;
import com.tplink.hellotp.ui.mvp.component.AbstractObservableUIComponent;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import x7.i;
import zh.a;
import zh.b;

/* JADX INFO: compiled from: CustomizedEffectsSectionComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 62\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00042\u00020\u0005:\u0001\u000eB9\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\"\u001a\u00020\u001f\u0012\b\b\u0002\u0010&\u001a\u00020#\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b4\u00105J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0017J\b\u0010\u000e\u001a\u00020\u0003H\u0017J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0014\u0010\u0018\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010'R\"\u0010.\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+\"\u0004\b,\u0010-R\"\u00103\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010/\u001a\u0004\b \u00100\"\u0004\b1\u00102¨\u00067"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/customized/CustomizedEffectsSectionComponent;", "Lcom/tplink/hellotp/ui/mvp/component/AbstractObservableUIComponent;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "Lzh/a$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/c;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "h", "i", "Landroid/view/ViewGroup;", "container", "b", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onCreate", "onStart", "onStop", "Lzh/b;", "onEvent", "", "effectId", "f", "Landroid/view/ViewGroup;", "Lcom/tplinkra/iot/devices/DeviceContext;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "d", "Z", "pickerMode", "Lw8/e;", "e", "Lw8/e;", "filter", "Ljava/lang/String;", "groupId", "g", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b;", "()Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b;", "setView", "(Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b;)V", "view", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/a;", "()Lcom/tplink/hellotp/features/lightingeffects/overview/customized/a;", "setPresenter", "(Lcom/tplink/hellotp/features/lightingeffects/overview/customized/a;)V", "presenter", "<init>", "(Landroid/view/ViewGroup;Lcom/tplinkra/iot/devices/DeviceContext;ZLw8/e;Ljava/lang/String;)V", "k", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class CustomizedEffectsSectionComponent extends AbstractObservableUIComponent<b, a, b.a> implements b.a, a.InterfaceC0826a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f18233o;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup container;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean pickerMode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final w8.e filter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String groupId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b view;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private a presenter;

    static {
        String simpleName = CustomizedEffectsSectionComponent.class.getSimpleName();
        j.g(simpleName, "CustomizedEffectsSection…nt::class.java.simpleName");
        f18233o = simpleName;
    }

    public /* synthetic */ CustomizedEffectsSectionComponent(ViewGroup viewGroup, DeviceContext deviceContext, boolean z11, w8.e eVar, String str, int i11, kotlin.jvm.internal.f fVar) {
        this(viewGroup, deviceContext, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? new w8.c(null, null, 3, null) : eVar, (i11 & 16) != 0 ? null : str);
    }

    public static /* synthetic */ void g(CustomizedEffectsSectionComponent customizedEffectsSectionComponent, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchCreateEditEffectFlow");
        }
        if ((i11 & 1) != 0) {
            str = null;
        }
        customizedEffectsSectionComponent.f(str);
    }

    private final void h(c cVar) {
        Iterator<b.a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(cVar);
        }
    }

    private final void i() {
        ViewGroup viewGroup = this.container;
        Snackbar.make(viewGroup, viewGroup.getContext().getString(p.lighting_effects_error_maximum_storage, "50"), 0).show();
    }

    @VisibleForTesting(otherwise = 2)
    public a a() {
        i iVarU = i.u();
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) iVarU.h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor = (com.tplink.hellotp.domain.lightingeffects.a) iVarU.h().get(com.tplink.hellotp.domain.lightingeffects.a.class);
        k8.b lightingEffectsVersionConfigRepository = (k8.b) iVarU.h().get(k8.b.class);
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        j.g(applyLightingEffectInteractor, "applyLightingEffectInteractor");
        j.g(lightingEffectsVersionConfigRepository, "lightingEffectsVersionConfigRepository");
        return new CustomizedEffectsSectionPresenter(lightingEffectsRepository, applyLightingEffectInteractor, lightingEffectsVersionConfigRepository);
    }

    @VisibleForTesting(otherwise = 2)
    public b b(ViewGroup container) {
        j.h(container, "container");
        return new f(container);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: d, reason: from getter */
    public a getPresenter() {
        return this.presenter;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public b getView() {
        return this.view;
    }

    protected void f(String str) {
        Activity activityG = a0.g(this.container.getContext());
        DeviceContext deviceContext = this.deviceContext;
        if (activityG == null || deviceContext == null) {
            return;
        }
        CreateEditCustomPredefinedEffectActivity.INSTANCE.a(activityG, deviceContext, str, this.groupId);
    }

    @Override // com.tplink.hellotp.ui.mvp.component.AbstractUIComponent, androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onCreate(owner);
        if (this.pickerMode) {
            getView().rf(d.h.f18262a);
        }
    }

    @Override // zh.a.InterfaceC0826a
    public void onEvent(zh.b event) {
        j.h(event, "event");
        if (event instanceof b.C0827b) {
            getView().rf(new d.EditModeState(true));
        } else if (event instanceof b.a) {
            getView().rf(new d.EditModeState(false));
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStart(owner);
        getView().Va(this);
        getPresenter().H3(getView().w0(), this.deviceContext, this.pickerMode, this.filter);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStop(owner);
        getView().fc(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomizedEffectsSectionComponent(ViewGroup container, DeviceContext deviceContext, boolean z11, w8.e filter, String str) {
        super(null, 1, null);
        j.h(container, "container");
        j.h(filter, "filter");
        this.container = container;
        this.deviceContext = deviceContext;
        this.pickerMode = z11;
        this.filter = filter;
        this.groupId = str;
        this.view = b(container);
        this.presenter = a();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.b.a
    public void onEvent(c event) {
        j.h(event, "event");
        if (event instanceof c.EffectSelected) {
            String str = f18233o;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Starting edit flow for --> ");
            c.EffectSelected effectSelected = (c.EffectSelected) event;
            sb2.append(effectSelected.getViewModel().name);
            r.a(str, sb2.toString());
            if (this.pickerMode) {
                getView().rf(new d.EffectSelectedState(effectSelected.getViewModel(), effectSelected.getPosition()));
            } else {
                getView().rf(new d.EditModeState(false));
                f(effectSelected.getViewModel().id);
            }
        } else {
            if (event instanceof c.EffectApplied) {
                if (this.groupId != null) {
                    String str2 = f18233o;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Playing group Custom Lighting Effect --> ");
                    c.EffectApplied effectApplied = (c.EffectApplied) event;
                    sb3.append(effectApplied.getViewModel().name);
                    r.a(str2, sb3.toString());
                    getView().rf(new d.EffectAppliedState(effectApplied.getViewModel(), effectApplied.getPosition()));
                } else {
                    String str3 = f18233o;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Playing Custom Lighting Effect --> ");
                    c.EffectApplied effectApplied2 = (c.EffectApplied) event;
                    sb4.append(effectApplied2.getViewModel().name);
                    r.a(str3, sb4.toString());
                    AbstractLightingEffect lightingEffect = effectApplied2.getViewModel().getLightingEffect();
                    CustomizedEffect customizedEffect = lightingEffect instanceof CustomizedEffect ? (CustomizedEffect) lightingEffect : null;
                    if (customizedEffect != null) {
                        getView().rf(new d.EffectAppliedState(effectApplied2.getViewModel(), effectApplied2.getPosition()));
                        a.C0309a.a(getPresenter(), this.deviceContext, customizedEffect, false, 4, null);
                    }
                }
            } else if (event instanceof c.a) {
                r.a(f18233o, "Starting Create New Customized Effect Flow");
                getView().rf(new d.EditModeState(false));
                g(this, null, 1, null);
            } else if (event instanceof c.d) {
                r.a(f18233o, "Max Custom Lighting Effects limit reached");
                i();
            }
        }
        h(event);
    }
}
