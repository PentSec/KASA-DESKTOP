package com.tplink.hellotp.features.lightingeffects.createedit;

import com.tplink.hellotp.ui.mvp.e;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CreateEditCustomEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0018B\u0017\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditCustomEffectPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "", "Lcom/tplink/hellotp/features/lightingeffects/createedit/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "A5", "K6", "Lcom/tplink/hellotp/domain/device/light/b;", "c", "Lcom/tplink/hellotp/domain/device/light/b;", "getLightStateInteractor", "Lcom/tplink/hellotp/domain/device/light/preset/a;", "d", "Lcom/tplink/hellotp/domain/device/light/preset/a;", "applyLightPresetInteractor", "Lcom/tplinkra/iot/devices/common/LightState;", "e", "Lcom/tplinkra/iot/devices/common/LightState;", "initialLightState", "<init>", "(Lcom/tplink/hellotp/domain/device/light/b;Lcom/tplink/hellotp/domain/device/light/preset/a;)V", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditCustomEffectPresenter extends e<Object> implements b<Object> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f17971g;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.b getLightStateInteractor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.preset.a applyLightPresetInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private LightState initialLightState;

    static {
        String simpleName = CreateEditCustomEffectPresenter.class.getSimpleName();
        j.g(simpleName, "CreateEditCustomEffectPr…er::class.java.simpleName");
        f17971g = simpleName;
    }

    public CreateEditCustomEffectPresenter(com.tplink.hellotp.domain.device.light.b getLightStateInteractor, com.tplink.hellotp.domain.device.light.preset.a applyLightPresetInteractor) {
        j.h(getLightStateInteractor, "getLightStateInteractor");
        j.h(applyLightPresetInteractor, "applyLightPresetInteractor");
        this.getLightStateInteractor = getLightStateInteractor;
        this.applyLightPresetInteractor = applyLightPresetInteractor;
        getLightStateInteractor.c(this);
        applyLightPresetInteractor.c(this);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.b
    public void A5(DeviceContext deviceContext) {
        l.d(this, null, null, new CreateEditCustomEffectPresenter$captureInitialState$1(deviceContext, this, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.b
    public void K6(DeviceContext deviceContext) {
        l.d(this, null, null, new CreateEditCustomEffectPresenter$restoreInitialState$1(deviceContext, this, null), 3, null);
    }
}
