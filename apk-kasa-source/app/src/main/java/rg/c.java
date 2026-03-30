package rg;

import android.util.Log;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.RePowerState;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorResponse;
import com.tplinkra.iot.factory.ContextFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartBulbRePowerStatePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0012B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lrg/c;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lrg/b;", "Lrg/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "g0", "Lcom/tplinkra/iot/devices/common/RePowerState;", "rePowerState", "X2", "Lcom/tplinkra/iot/UserContext;", "c", "Lcom/tplinkra/iot/UserContext;", "userContext", "<init>", "(Lcom/tplinkra/iot/UserContext;)V", "d", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends e<rg.b> implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f88255e = c.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private UserContext userContext;

    /* JADX INFO: renamed from: rg.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartBulbRePowerStatePresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lrg/c$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return c.f88255e;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartBulbRePowerStatePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"rg/c$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "p0", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f88257d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, c cVar) {
            super(bVar);
            this.f88257d = cVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            r.a(c.INSTANCE.a(), "onComplete getDefaultBehavior");
            if (td0.c.c(iOTResponse, GetDefaultBehaviorResponse.class)) {
                Object data = iOTResponse != null ? iOTResponse.getData() : null;
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse");
                GetDefaultBehaviorResponse getDefaultBehaviorResponse = (GetDefaultBehaviorResponse) data;
                rg.b bVar = (rg.b) this.f88257d.B8();
                if (bVar != null) {
                    RePowerState rePowerState = getDefaultBehaviorResponse.getRePowerState();
                    j.g(rePowerState, "getDefaultBehaviorResponse.rePowerState");
                    bVar.Nb(rePowerState);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(c.INSTANCE.a(), Log.getStackTraceString(iOTResponse != null ? iOTResponse.getException() : null));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(c.INSTANCE.a(), "onFailed to getDefaultBehavior");
        }
    }

    /* JADX INFO: renamed from: rg.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartBulbRePowerStatePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"rg/c$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "p0", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0709c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f88258d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0709c(com.tplink.hellotp.util.b bVar, c cVar) {
            super(bVar);
            this.f88258d = cVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            rg.b bVar;
            super.d(iOTResponse);
            r.a(c.INSTANCE.a(), "onComplete setDefaultBehavior");
            if (td0.c.c(iOTResponse, SetDefaultBehaviorResponse.class) || (bVar = (rg.b) this.f88258d.B8()) == null) {
                return;
            }
            bVar.i();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(c.INSTANCE.a(), Log.getStackTraceString(iOTResponse != null ? iOTResponse.getException() : null));
            rg.b bVar = (rg.b) this.f88258d.B8();
            if (bVar != null) {
                bVar.i();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(c.INSTANCE.a(), "onFailed to setDefaultBehavior");
            rg.b bVar = (rg.b) this.f88258d.B8();
            if (bVar != null) {
                bVar.i();
            }
        }
    }

    public c(UserContext userContext) {
        j.h(userContext, "userContext");
        this.userContext = userContext;
    }

    @Override // rg.a
    public void X2(DeviceContext deviceContext, RePowerState rePowerState) {
        j.h(rePowerState, "rePowerState");
        IOTContext iOTContextB = ContextFactory.b(this.userContext, deviceContext);
        SetDefaultBehaviorRequest setDefaultBehaviorRequest = new SetDefaultBehaviorRequest();
        setDefaultBehaviorRequest.setRePowerState(rePowerState);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setDefaultBehaviorRequest).withIotContext(iOTContextB).build();
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
            j.g(smartDeviceResolve, "resolve(iotRequest, deviceContext)");
            smartDeviceResolve.invoke(iOTRequestBuild, new C0709c(new b.C0358b().g(deviceContext).j(this.userContext).i(Boolean.FALSE).f(), this));
        } catch (Exception e11) {
            r.b(f88255e, Log.getStackTraceString(e11));
        }
    }

    @Override // rg.a
    public void g0(DeviceContext deviceContext) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetDefaultBehaviorRequest()).withIotContext(ContextFactory.b(this.userContext, deviceContext)).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new b(new b.C0358b().g(deviceContext).j(this.userContext).i(Boolean.FALSE).f(), this));
        } catch (Exception e11) {
            r.b(f88255e, Log.getStackTraceString(e11));
        }
    }
}
