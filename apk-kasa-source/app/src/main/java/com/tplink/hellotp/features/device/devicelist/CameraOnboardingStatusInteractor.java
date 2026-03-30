package com.tplink.hellotp.features.device.devicelist;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: CameraOnboardingStatusInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelist/CameraOnboardingStatusInteractor;", "Lv8/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lkotlinx/coroutines/o1;", "Q0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "R0", "Lzd0/a;", "l", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "m", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraOnboardingStatusInteractor extends v8.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    public CameraOnboardingStatusInteractor(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Q0(DeviceContext deviceContext, kotlin.coroutines.c<? super o1> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2(deviceContext, this, null), cVar);
    }

    public final void R0(DeviceContext deviceContext) {
        l.b(M0(), null, null, new CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatusCompact$1(this, deviceContext, null), 3, null);
    }
}
