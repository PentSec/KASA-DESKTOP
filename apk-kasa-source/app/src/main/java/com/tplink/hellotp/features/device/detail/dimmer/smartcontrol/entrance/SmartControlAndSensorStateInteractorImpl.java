package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: SmartControlAndSensorStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0007J\u001d\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0007J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartControlAndSensorStateInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "S0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "R0", "Q0", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartModeState;", "T0", "Ldo/b;", "i0", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartControlAndSensorStateInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartControlAndSensorStateInteractorImpl(zd0.a appConfig) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    public Object Q0(DeviceContext deviceContext, kotlin.coroutines.c<? super Boolean> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SmartControlAndSensorStateInteractorImpl$getLightSensorState$2(this, deviceContext, null), cVar);
    }

    public Object R0(DeviceContext deviceContext, kotlin.coroutines.c<? super Boolean> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SmartControlAndSensorStateInteractorImpl$getMotionSensorState$2(this, deviceContext, null), cVar);
    }

    public Object S0(DeviceContext deviceContext, kotlin.coroutines.c<? super SmartMode> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SmartControlAndSensorStateInteractorImpl$getSmartControl$2(this, deviceContext, null), cVar);
    }

    public Object T0(DeviceContext deviceContext, kotlin.coroutines.c<? super SmartModeState> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionState$2(this, deviceContext, null), cVar);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.a
    public p000do.b<SmartModeState> i0(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        return io.b.b(M0(), null, null, new SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionStateCompact$1(this, deviceContext, null), 3, null);
    }
}
