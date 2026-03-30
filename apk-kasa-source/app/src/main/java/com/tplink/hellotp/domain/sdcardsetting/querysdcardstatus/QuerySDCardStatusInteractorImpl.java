package com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: QuerySDCardStatusInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/QuerySDCardStatusInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetSdCardStateResponse;", "I0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lzd0/a;", "m", "Lzd0/a;", "P0", "()Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class QuerySDCardStatusInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuerySDCardStatusInteractorImpl(zd0.a appConfig) {
        super(null, 1, null);
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    @Override // com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a
    public Object I0(DeviceContext deviceContext, c<? super IOTResponse<GetSdCardStateResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new QuerySDCardStatusInteractorImpl$querySDCardStatus$2(deviceContext, this, null), cVar);
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final zd0.a getAppConfig() {
        return this.appConfig;
    }
}
