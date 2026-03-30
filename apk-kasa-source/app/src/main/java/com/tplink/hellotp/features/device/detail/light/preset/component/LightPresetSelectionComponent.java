package com.tplink.hellotp.features.device.detail.light.preset.component;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView;
import com.tplink.hellotp.features.device.detail.light.preset.b;
import com.tplink.hellotp.features.device.detail.light.preset.c;
import com.tplink.hellotp.features.device.detail.light.preset.d;
import com.tplink.hellotp.features.device.detail.light.preset.e;
import com.tplink.hellotp.ui.mvp.component.AbstractObservableUIComponent;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightPresetSelectionComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0004B\u0019\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b$\u0010%J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0006\u0010\u0010\u001a\u00020\u0007R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0012\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/component/LightPresetSelectionComponent;", "Lcom/tplink/hellotp/ui/mvp/component/AbstractObservableUIComponent;", "Lcom/tplink/hellotp/features/device/detail/light/preset/c;", "Lcom/tplink/hellotp/features/device/detail/light/preset/b;", "Lcom/tplink/hellotp/features/device/detail/light/preset/e;", "Lcom/tplink/hellotp/features/device/detail/light/preset/d;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "d", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStart", "onStop", "onResume", "onPause", "onEvent", "a", "Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;", "b", "Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;", "presetsView", "Lcom/tplinkra/iot/devices/DeviceContext;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/detail/light/preset/c;", "()Lcom/tplink/hellotp/features/device/detail/light/preset/c;", "setView", "(Lcom/tplink/hellotp/features/device/detail/light/preset/c;)V", "view", "e", "Lcom/tplink/hellotp/features/device/detail/light/preset/b;", "()Lcom/tplink/hellotp/features/device/detail/light/preset/b;", "setPresenter", "(Lcom/tplink/hellotp/features/device/detail/light/preset/b;)V", "presenter", "<init>", "(Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightPresetSelectionComponent extends AbstractObservableUIComponent<c, b<c>, e> implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LightPresetSelectionView presetsView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private c view;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b<c> presenter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetSelectionComponent(LightPresetSelectionView presetsView, DeviceContext deviceContext) {
        super(null, 1, null);
        j.h(presetsView, "presetsView");
        this.presetsView = presetsView;
        this.deviceContext = deviceContext;
        presetsView.setDeviceContext(deviceContext);
        if (presetsView.getPresenter() == 0) {
            presetsView.setPresenter(presetsView.td());
        }
        this.view = presetsView;
        P presenter = presetsView.getPresenter();
        j.g(presenter, "presetsView.presenter");
        this.presenter = (b) presenter;
    }

    private final void d(d dVar) {
        Iterator<e> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(dVar);
        }
    }

    public final void a() {
        this.presetsView.M();
    }

    @Override // qn.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b<c> getPresenter() {
        return this.presenter;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: c, reason: from getter */
    public c getView() {
        return this.view;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.e
    public void onEvent(d event) {
        LightState lightState;
        j.h(event, "event");
        if ((event instanceof d.ApplyPreset) && (lightState = ((d.ApplyPreset) event).getViewModel().getLightState()) != null) {
            b.a.a(getPresenter(), this.deviceContext, lightState, null, false, 12, null);
        }
        d(event);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onPause(owner);
        a();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onResume(owner);
        getPresenter().l(this.deviceContext);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStart(owner);
        this.presetsView.Va(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        j.h(owner, "owner");
        super.onStart(owner);
        this.presetsView.fc(this);
    }
}
