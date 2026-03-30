package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.c;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.d;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e;
import com.tplink.hellotp.features.lightingeffects.overview.customized.b;
import com.tplink.hellotp.features.lightingeffects.overview.customized.c;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.mvp.component.AbstractObservableUIComponent;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import x7.i;
import zh.a;
import zh.b;

/* JADX INFO: compiled from: ColorPresetSectionComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0016\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u00042\u00020\u0006B%\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b,\u0010-J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0014H\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0015H\u0016R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010%\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b\u001e\u0010\"\"\u0004\b#\u0010$R\"\u0010+\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(\"\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionComponent;", "Lcom/tplink/hellotp/ui/mvp/component/AbstractObservableUIComponent;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/c;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/c$a;", "Lzh/a$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/d;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "e", "Landroid/view/ViewGroup;", "container", "b", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStart", "onStop", "onEvent", "Lzh/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/c;", "Landroid/view/ViewGroup;", "Lcom/tplinkra/iot/devices/DeviceContext;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "d", "Ljava/lang/String;", "groupId", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/c;", "()Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/c;", "setView", "(Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/c;)V", "view", "f", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/b;", "()Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/b;", "setPresenter", "(Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/b;)V", "presenter", "<init>", "(Landroid/view/ViewGroup;Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class ColorPresetSectionComponent extends AbstractObservableUIComponent<c, b, c.a> implements a.InterfaceC0826a, c.a, b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup container;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String groupId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private c view;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b presenter;

    public /* synthetic */ ColorPresetSectionComponent(ViewGroup viewGroup, DeviceContext deviceContext, String str, int i11, kotlin.jvm.internal.f fVar) {
        this(viewGroup, deviceContext, (i11 & 4) != 0 ? null : str);
    }

    private final void e(d dVar) {
        Iterator<c.a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(dVar);
        }
    }

    public b a() {
        i iVarU = i.u();
        com.tplink.hellotp.data.colorpreset.a colorPresetRepo = (com.tplink.hellotp.data.colorpreset.a) iVarU.h().get(com.tplink.hellotp.data.colorpreset.a.class);
        com.tplink.hellotp.domain.device.light.a applyLightStateInteractor = (com.tplink.hellotp.domain.device.light.a) iVarU.h().get(com.tplink.hellotp.domain.device.light.a.class);
        j.g(colorPresetRepo, "colorPresetRepo");
        j.g(applyLightStateInteractor, "applyLightStateInteractor");
        AppManager appManagerC = iVarU.c();
        j.g(appManagerC, "app.appManager");
        return new ColorPresetSectionPresenter(colorPresetRepo, applyLightStateInteractor, appManagerC);
    }

    public c b(ViewGroup container) {
        j.h(container, "container");
        return new g(container, this.deviceContext);
    }

    @Override // qn.a
    /* JADX INFO: renamed from: c, reason: from getter */
    public b getPresenter() {
        return this.presenter;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: d, reason: from getter */
    public c getView() {
        return this.view;
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.colorpreset.c.a
    public void onEvent(d event) {
        j.h(event, "event");
        if (event instanceof d.ColorPresetApplied) {
            d.ColorPresetApplied colorPresetApplied = (d.ColorPresetApplied) event;
            getView().I6(new e.ColorPresetAppliedState(colorPresetApplied.getViewModel(), colorPresetApplied.getPosition()));
            if (this.groupId == null) {
                getPresenter().L4(this.deviceContext, colorPresetApplied.getViewModel().getColorPreset());
            }
        }
        e(event);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStart(owner);
        getView().Va(this);
        getPresenter().p8(this.deviceContext);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStop(owner);
        getView().fc(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPresetSectionComponent(ViewGroup container, DeviceContext deviceContext, String str) {
        super(null, 1, null);
        j.h(container, "container");
        this.container = container;
        this.deviceContext = deviceContext;
        this.groupId = str;
        this.view = b(container);
        this.presenter = a();
    }

    @Override // zh.a.InterfaceC0826a
    public void onEvent(zh.b event) {
        j.h(event, "event");
        if (event instanceof b.C0827b) {
            getView().I6(new e.EditModeState(true));
        } else if (event instanceof b.a) {
            getView().I6(new e.EditModeState(false));
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.b.a
    public void onEvent(com.tplink.hellotp.features.lightingeffects.overview.customized.c event) {
        j.h(event, "event");
        if (event instanceof c.EffectSelected ? true : j.c(event, c.a.f18247a)) {
            getView().I6(new e.EditModeState(false));
        }
    }
}
