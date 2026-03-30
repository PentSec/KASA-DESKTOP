package com.tplink.hellotp.domain.device.common;

import com.tplink.hellotp.domain.device.common.c;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: AbstractIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016JE\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f\"\b\b\u0000\u0010\b*\u00020\u0007\"\b\b\u0001\u0010\n*\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0013\u001a\u00020\u0005\"\b\b\u0000\u0010\b*\u00020\u0007\"\b\b\u0001\u0010\n*\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0016R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/a;", "Lv8/a;", "Lcom/tplink/hellotp/domain/device/common/c;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplinkra/iot/common/Request;", "REQ", "Lcom/tplinkra/iot/common/Response;", "RES", "Lcom/tplinkra/iot/IOTRequest;", "iotRequest", "Lcom/tplinkra/android/AndroidResponseHandler;", "responseHandlerToForward", "Lcom/tplinkra/iot/IOTResponse;", "p", "(Lcom/tplinkra/iot/IOTRequest;Lcom/tplinkra/android/AndroidResponseHandler;Lkotlin/coroutines/c;)Ljava/lang/Object;", "responseHandler", "K0", "l", "Lcom/tplink/hellotp/domain/device/common/c;", "core", "<init>", "(Lcom/tplink/hellotp/domain/device/common/c;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a extends v8.a implements c {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final c core;

    public a(c core) {
        j.h(core, "core");
        this.core = core;
    }

    static /* synthetic */ <REQ extends Request, RES extends Response> Object O0(a aVar, IOTRequest<REQ> iOTRequest, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c<? super IOTResponse<RES>> cVar) {
        return c.a.a(aVar.core, iOTRequest, null, cVar, 2, null);
    }

    @Override // com.tplink.hellotp.domain.device.common.c
    public <REQ extends Request, RES extends Response> void K0(IOTRequest<REQ> iotRequest, AndroidResponseHandler responseHandler) {
        j.h(iotRequest, "iotRequest");
        j.h(responseHandler, "responseHandler");
        this.core.K0(iotRequest, responseHandler);
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.core.c(scope);
    }

    @Override // com.tplink.hellotp.domain.device.common.c
    public <REQ extends Request, RES extends Response> Object p(IOTRequest<REQ> iOTRequest, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c<? super IOTResponse<RES>> cVar) {
        return O0(this, iOTRequest, androidResponseHandler, cVar);
    }

    public /* synthetic */ a(c cVar, int i11, f fVar) {
        this((i11 & 1) != 0 ? new CoreIOTDeviceInteractor() : cVar);
    }
}
