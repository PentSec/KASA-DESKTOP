package com.tplink.hellotp.domain.device.common;

import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: GetDeviceContextInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/GetDeviceContextInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/common/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTRequest;", "Lcom/tplinkra/iot/devices/common/GetDeviceContextRequest;", "S0", "", "updateValueInStorage", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/common/GetDeviceContextResponse;", "e", "(Lcom/tplinkra/iot/devices/DeviceContext;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "b", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "n", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/model/AppManager;)V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GetDeviceContextInteractorImpl extends a implements b {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f11314p = b.class.getSimpleName();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.device.common.GetDeviceContextInteractorImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GetDeviceContextInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/GetDeviceContextInteractorImpl$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return GetDeviceContextInteractorImpl.f11314p;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetDeviceContextInteractorImpl(zd0.a appConfig, AppManager appManager) {
        super(null, 1, null);
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        this.appConfig = appConfig;
        this.appManager = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOTRequest<GetDeviceContextRequest> S0(DeviceContext deviceContext) {
        IOTRequest<GetDeviceContextRequest> iOTRequestBuild = IOTRequest.builder().iotContext(td0.c.i(this.appConfig, deviceContext)).request(new GetDeviceContextRequest()).build();
        j.g(iOTRequestBuild, "builder<GetDeviceContext…\n                .build()");
        return iOTRequestBuild;
    }

    @Override // com.tplink.hellotp.domain.device.common.b
    public p000do.b<IOTResponse<GetDeviceContextResponse>> b(DeviceContext deviceContext, boolean updateValueInStorage) {
        j.h(deviceContext, "deviceContext");
        return io.b.b(M0(), null, null, new GetDeviceContextInteractorImpl$executeCompat$1(this, deviceContext, updateValueInStorage, null), 3, null);
    }

    public Object e(DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super IOTResponse<GetDeviceContextResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetDeviceContextInteractorImpl$execute$2(this, deviceContext, z11, null), cVar);
    }
}
