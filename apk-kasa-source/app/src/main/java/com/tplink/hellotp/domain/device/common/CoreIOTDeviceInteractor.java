package com.tplink.hellotp.domain.device.common;

import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: CoreIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\f\u001a\u00020\u000b\"\b\b\u0000\u0010\u0004*\u00020\u0003\"\b\b\u0001\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJE\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f\"\b\b\u0000\u0010\u0004*\u00020\u0003\"\b\b\u0001\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\rJ2\u0010\u0011\u001a\u00020\u000b\"\b\b\u0000\u0010\u0004*\u00020\u0003\"\b\b\u0001\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/CoreIOTDeviceInteractor;", "Lv8/a;", "Lcom/tplink/hellotp/domain/device/common/c;", "Lcom/tplinkra/iot/common/Request;", "REQ", "Lcom/tplinkra/iot/common/Response;", "RES", "Lcom/tplinkra/iot/IOTRequest;", "iotRequest", "Lcom/tplinkra/android/AndroidResponseHandler;", "responseHandler", "Lpf0/j;", "P0", "(Lcom/tplinkra/iot/IOTRequest;Lcom/tplinkra/android/AndroidResponseHandler;Lkotlin/coroutines/c;)Ljava/lang/Object;", "responseHandlerToForward", "Lcom/tplinkra/iot/IOTResponse;", "p", "K0", "<init>", "()V", "l", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CoreIOTDeviceInteractor extends v8.a implements c {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f11312m;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoreIOTDeviceInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/CoreIOTDeviceInteractor$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return CoreIOTDeviceInteractor.f11312m;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = CoreIOTDeviceInteractor.class.getSimpleName();
        j.g(simpleName, "CoreIOTDeviceInteractor::class.java.simpleName");
        f11312m = simpleName;
    }

    @Override // com.tplink.hellotp.domain.device.common.c
    public <REQ extends Request, RES extends Response> void K0(IOTRequest<REQ> iotRequest, AndroidResponseHandler responseHandler) {
        j.h(iotRequest, "iotRequest");
        j.h(responseHandler, "responseHandler");
        io.b.b(M0(), null, null, new CoreIOTDeviceInteractor$invokeByDeviceCompat$1(this, iotRequest, responseHandler, null), 3, null);
    }

    public <REQ extends Request, RES extends Response> Object P0(IOTRequest<REQ> iOTRequest, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new CoreIOTDeviceInteractor$invokeByDevice$2(iOTRequest, androidResponseHandler, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tplink.hellotp.domain.device.common.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <REQ extends com.tplinkra.iot.common.Request, RES extends com.tplinkra.iot.common.Response> java.lang.Object p(com.tplinkra.iot.IOTRequest<REQ> r6, com.tplinkra.android.AndroidResponseHandler r7, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<RES>> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceSynchronously$1
            if (r0 == 0) goto L13
            r0 = r8
            com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceSynchronously$1 r0 = (com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceSynchronously$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceSynchronously$1 r0 = new com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceSynchronously$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            pf0.g.b(r8)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            pf0.g.b(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.v0.b()
            com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceSynchronously$2 r2 = new com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceSynchronously$2
            r4 = 0
            r2.<init>(r5, r6, r7, r4)
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.j.g(r8, r2, r0)
            if (r8 != r1) goto L47
            return r1
        L47:
            java.lang.String r6 = "override suspend fun <RE…Context iotResponse\n    }"
            kotlin.jvm.internal.j.g(r8, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor.p(com.tplinkra.iot.IOTRequest, com.tplinkra.android.AndroidResponseHandler, kotlin.coroutines.c):java.lang.Object");
    }
}
