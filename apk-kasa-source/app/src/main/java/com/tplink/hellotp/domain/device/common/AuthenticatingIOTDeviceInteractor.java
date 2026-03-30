package com.tplink.hellotp.domain.device.common;

import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.common.DeviceCipherHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import pf0.f;

/* JADX INFO: compiled from: AuthenticatingIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001'B\u0019\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b$\u0010%J8\u0010\f\u001a\u00020\u000b\"\b\b\u0000\u0010\u0004*\u00020\u0003\"\b\b\u0001\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016JE\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\b\b\u0000\u0010\u0004*\u00020\u0003\"\b\b\u0001\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0016\u001a\u00020\u000f\"\b\b\u0000\u0010\u0004*\u00020\u0003\"\b\b\u0001\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006("}, d2 = {"Lcom/tplink/hellotp/domain/device/common/AuthenticatingIOTDeviceInteractor;", "Lv8/a;", "Lcom/tplink/hellotp/domain/device/common/c;", "Lcom/tplinkra/iot/common/Request;", "REQ", "Lcom/tplinkra/iot/common/Response;", "RES", "Lcom/tplinkra/iot/IOTRequest;", "iotRequest", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "", "U0", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplinkra/android/AndroidResponseHandler;", "responseHandlerToForward", "p", "(Lcom/tplinkra/iot/IOTRequest;Lcom/tplinkra/android/AndroidResponseHandler;Lkotlin/coroutines/c;)Ljava/lang/Object;", "responseHandler", "K0", "l", "Lcom/tplink/hellotp/domain/device/common/c;", "core", "Lcom/tplink/hellotp/domain/device/authentication/a;", "m", "Lcom/tplink/hellotp/domain/device/authentication/a;", "setDeviceLocalPasswordInteractor", "Lcom/tplinkra/iot/devices/common/DeviceCipherHelper;", "n", "Lpf0/f;", "T0", "()Lcom/tplinkra/iot/devices/common/DeviceCipherHelper;", "deviceCipherHelper", "<init>", "(Lcom/tplink/hellotp/domain/device/common/c;Lcom/tplink/hellotp/domain/device/authentication/a;)V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AuthenticatingIOTDeviceInteractor extends v8.a implements c {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f11304p = AuthenticatingIOTDeviceInteractor.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final c core;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.authentication.a setDeviceLocalPasswordInteractor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final f deviceCipherHelper;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AuthenticatingIOTDeviceInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/AuthenticatingIOTDeviceInteractor$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return AuthenticatingIOTDeviceInteractor.f11304p;
        }

        private Companion() {
        }
    }

    public AuthenticatingIOTDeviceInteractor(c core, com.tplink.hellotp.domain.device.authentication.a setDeviceLocalPasswordInteractor) {
        j.h(core, "core");
        j.h(setDeviceLocalPasswordInteractor, "setDeviceLocalPasswordInteractor");
        this.core = core;
        this.setDeviceLocalPasswordInteractor = setDeviceLocalPasswordInteractor;
        this.deviceCipherHelper = kotlin.b.b(new yf0.a<DeviceCipherHelper>() { // from class: com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor$deviceCipherHelper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final DeviceCipherHelper invoke() {
                return new DeviceCipherHelper();
            }
        });
    }

    private final DeviceCipherHelper T0() {
        return (DeviceCipherHelper) this.deviceCipherHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <REQ extends Request, RES extends Response> boolean U0(IOTRequest<REQ> iotRequest, IOTResponse<RES> iotResponse) {
        DeviceContextImpl deviceContext;
        boolean zA = wa.a.a(iotResponse);
        DeviceCipherHelper deviceCipherHelperT0 = T0();
        IOTContextImpl iotContext = iotRequest.getIotContext();
        return zA && deviceCipherHelperT0.isDeviceCipherTypeDefined((iotContext == null || (deviceContext = iotContext.getDeviceContext()) == null) ? null : deviceContext.getDeviceCipher());
    }

    @Override // com.tplink.hellotp.domain.device.common.c
    public <REQ extends Request, RES extends Response> void K0(final IOTRequest<REQ> iotRequest, final AndroidResponseHandler responseHandler) {
        j.h(iotRequest, "iotRequest");
        j.h(responseHandler, "responseHandler");
        final com.tplink.hellotp.util.b bVarF = com.tplink.hellotp.util.b.a().j(iotRequest.getIotContext().getUserContext()).g(iotRequest.getIotContext().getDeviceContext()).i(Boolean.FALSE).f();
        this.core.K0(iotRequest, new com.tplink.hellotp.util.c(bVarF) { // from class: com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor$invokeByDeviceCompat$1
            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void h(IOTResponse<?> iOTResponse) {
                super.h(iOTResponse);
                l.d(this.M0(), null, null, new AuthenticatingIOTDeviceInteractor$invokeByDeviceCompat$1$onFinish$1(this, iotRequest, iOTResponse, responseHandler, null), 3, null);
            }
        });
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.core.c(scope);
        this.setDeviceLocalPasswordInteractor.c(scope);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tplink.hellotp.domain.device.common.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <REQ extends com.tplinkra.iot.common.Request, RES extends com.tplinkra.iot.common.Response> java.lang.Object p(com.tplinkra.iot.IOTRequest<REQ> r11, com.tplinkra.android.AndroidResponseHandler r12, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<RES>> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor.p(com.tplinkra.iot.IOTRequest, com.tplinkra.android.AndroidResponseHandler, kotlin.coroutines.c):java.lang.Object");
    }
}
