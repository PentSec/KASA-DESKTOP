package com.tplink.hellotp.domain.device.authentication;

import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCipherHelper;
import com.tplinkra.iot.devices.common.DeviceCipherType;
import com.tplinkra.iot.devices.common.SetLocalPasswordResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;
import pf0.f;

/* JADX INFO: compiled from: SetDeviceLocalPasswordInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b&\u0010'J)\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\nJ\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u00152\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J$\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00152\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006("}, d2 = {"Lcom/tplink/hellotp/domain/device/authentication/SetDeviceLocalPasswordInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/authentication/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "rawPassword", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/common/SetLocalPasswordResponse;", "V0", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/common/DeviceCipherType;", "W0", "deviceCipherType", "X0", "", "S0", "Lvd0/c;", "L", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "w0", "Ldo/b;", "s0", "q", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "n", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lcom/tplinkra/iot/devices/common/DeviceCipherHelper;", "o", "Lpf0/f;", "U0", "()Lcom/tplinkra/iot/devices/common/DeviceCipherHelper;", "deviceCipherHelper", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/model/AppManager;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SetDeviceLocalPasswordInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements com.tplink.hellotp.domain.device.authentication.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f deviceCipherHelper;

    /* JADX INFO: compiled from: SetDeviceLocalPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/authentication/SetDeviceLocalPasswordInteractorImpl$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends c {
        a(b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetDeviceLocalPasswordInteractorImpl(zd0.a appConfig, AppManager appManager) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        this.appConfig = appConfig;
        this.appManager = appManager;
        this.deviceCipherHelper = kotlin.b.b(new yf0.a<DeviceCipherHelper>() { // from class: com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$deviceCipherHelper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final DeviceCipherHelper invoke() {
                return new DeviceCipherHelper();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeviceContext> S0(DeviceContext deviceContext) {
        Collection collectionI;
        if (deviceContext != null) {
            return (!td0.b.z(deviceContext) || td0.b.Q(deviceContext)) ? q.d(deviceContext) : q.d(deviceContext.getParentDeviceContext());
        }
        List<DeviceContext> savedDevices = this.appManager.getSavedDevices();
        if (savedDevices != null) {
            j.g(savedDevices, "savedDevices");
            collectionI = new ArrayList();
            for (Object obj : savedDevices) {
                DeviceContext deviceContext2 = (DeviceContext) obj;
                if (td0.b.c(deviceContext2) && !j.c(deviceContext2.getDeviceType(), "IOT.RANGEEXTENDER.SMARTPLUG")) {
                    collectionI.add(obj);
                }
            }
        } else {
            collectionI = r.i();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectionI) {
            if (!(!td0.b.Q(deviceContext) && td0.b.z(deviceContext))) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    static /* synthetic */ List T0(SetDeviceLocalPasswordInteractorImpl setDeviceLocalPasswordInteractorImpl, DeviceContext deviceContext, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            deviceContext = null;
        }
        return setDeviceLocalPasswordInteractorImpl.S0(deviceContext);
    }

    private final DeviceCipherHelper U0() {
        return (DeviceCipherHelper) this.deviceCipherHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object V0(com.tplinkra.iot.devices.DeviceContext r7, java.lang.String r8, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.common.SetLocalPasswordResponse>> r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$invokeSetDeviceLocalPassword$1
            if (r0 == 0) goto L13
            r0 = r9
            com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$invokeSetDeviceLocalPassword$1 r0 = (com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$invokeSetDeviceLocalPassword$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$invokeSetDeviceLocalPassword$1 r0 = new com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$invokeSetDeviceLocalPassword$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r7 = r0.L$0
            com.tplinkra.iot.IOTRequest r7 = (com.tplinkra.iot.IOTRequest) r7
            pf0.g.b(r9)     // Catch: java.lang.Exception -> L2d
            goto La0
        L2d:
            r8 = move-exception
            goto La7
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            pf0.g.b(r9)
            zd0.a r9 = r6.appConfig
            com.tplinkra.iot.IOTContext r9 = td0.c.i(r9, r7)
            com.tplinkra.iot.devices.common.SetLocalPasswordRequest r2 = new com.tplinkra.iot.devices.common.SetLocalPasswordRequest
            r2.<init>()
            com.tplinkra.iot.devices.common.DeviceCipherType r4 = r6.W0(r7)
            java.lang.String r8 = r6.X0(r4, r8)
            r2.setSecuredPassword(r8)
            int r8 = r4.getValue()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.a.b(r8)
            r2.setCipherType(r8)
            com.tplinkra.iot.IOTRequest$RequestBuilder r8 = com.tplinkra.iot.IOTRequest.builder()
            com.tplinkra.iot.IOTRequest$RequestBuilder r8 = r8.iotContext(r9)
            com.tplinkra.iot.IOTRequest$RequestBuilder r8 = r8.request(r2)
            com.tplinkra.iot.IOTRequest r8 = r8.build()
            com.tplink.hellotp.util.b$b r2 = new com.tplink.hellotp.util.b$b     // Catch: java.lang.Exception -> La3
            r2.<init>()     // Catch: java.lang.Exception -> La3
            com.tplink.hellotp.util.b$b r7 = r2.g(r7)     // Catch: java.lang.Exception -> La3
            com.tplinkra.iot.UserContext r9 = r9.getUserContext()     // Catch: java.lang.Exception -> La3
            com.tplink.hellotp.util.b$b r7 = r7.j(r9)     // Catch: java.lang.Exception -> La3
            r9 = 0
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.a.a(r9)     // Catch: java.lang.Exception -> La3
            com.tplink.hellotp.util.b$b r7 = r7.i(r9)     // Catch: java.lang.Exception -> La3
            com.tplink.hellotp.util.b r7 = r7.f()     // Catch: java.lang.Exception -> La3
            com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$a r9 = new com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$a     // Catch: java.lang.Exception -> La3
            r9.<init>(r7)     // Catch: java.lang.Exception -> La3
            java.lang.String r7 = "iotRequest"
            kotlin.jvm.internal.j.g(r8, r7)     // Catch: java.lang.Exception -> La3
            r0.L$0 = r8     // Catch: java.lang.Exception -> La3
            r0.label = r3     // Catch: java.lang.Exception -> La3
            java.lang.Object r9 = r6.p(r8, r9, r0)     // Catch: java.lang.Exception -> La3
            if (r9 != r1) goto L9f
            return r1
        L9f:
            r7 = r8
        La0:
            com.tplinkra.iot.IOTResponse r9 = (com.tplinkra.iot.IOTResponse) r9     // Catch: java.lang.Exception -> L2d
            goto Lc1
        La3:
            r7 = move-exception
            r5 = r8
            r8 = r7
            r7 = r5
        La7:
            com.tplink.hellotp.domain.device.authentication.a$a r9 = com.tplink.hellotp.domain.device.authentication.a.INSTANCE
            java.lang.String r9 = r9.a()
            java.lang.String r0 = android.util.Log.getStackTraceString(r8)
            com.tplink.hellotp.util.r.b(r9, r0)
            com.tplinkra.iot.IOTResponse r9 = com.tplinkra.iot.util.IOTUtils.I(r7, r8)
            r9.setRequest(r7)
            java.lang.String r7 = "{\n            Log.e(TAG,…    iotResponse\n        }"
            kotlin.jvm.internal.j.g(r9, r7)
        Lc1:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl.V0(com.tplinkra.iot.devices.DeviceContext, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    private final DeviceCipherType W0(DeviceContext deviceContext) {
        DeviceCipherType deviceCipherTypeResolveCipherType = U0().resolveCipherType(deviceContext.getDeviceCipher());
        j.g(deviceCipherTypeResolveCipherType, "deviceCipherHelper.resol…viceContext.deviceCipher)");
        return deviceCipherTypeResolveCipherType;
    }

    private final String X0(DeviceCipherType deviceCipherType, String rawPassword) {
        String strSecureContent = U0().secureContent(rawPassword, deviceCipherType);
        j.g(strSecureContent, "deviceCipherHelper.secur…ssword, deviceCipherType)");
        return strSecureContent;
    }

    public Object L(String str, kotlin.coroutines.c<? super IOTResponse<vd0.c>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SetDeviceLocalPasswordInteractorImpl$execute$2(str, this, null), cVar);
    }

    @Override // com.tplink.hellotp.domain.device.authentication.a
    public p000do.b<IOTResponse<SetLocalPasswordResponse>> q(DeviceContext deviceContext, String rawPassword) {
        j.h(deviceContext, "deviceContext");
        j.h(rawPassword, "rawPassword");
        return io.b.b(M0(), null, null, new SetDeviceLocalPasswordInteractorImpl$executeCompat$2(this, deviceContext, rawPassword, null), 3, null);
    }

    @Override // com.tplink.hellotp.domain.device.authentication.a
    public p000do.b<IOTResponse<vd0.c>> s0(String rawPassword) {
        j.h(rawPassword, "rawPassword");
        return io.b.b(M0(), null, null, new SetDeviceLocalPasswordInteractorImpl$executeCompat$1(this, rawPassword, null), 3, null);
    }

    @Override // com.tplink.hellotp.domain.device.authentication.a
    public Object w0(DeviceContext deviceContext, String str, kotlin.coroutines.c<? super IOTResponse<SetLocalPasswordResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SetDeviceLocalPasswordInteractorImpl$execute$4(this, deviceContext, str, null), cVar);
    }
}
