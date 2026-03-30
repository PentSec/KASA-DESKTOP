package ec;

import cn.n;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.PanTiltZoomMoveControl;
import com.tplinkra.iot.devices.camera.impl.PanTiltZoomMoveDirection;
import com.tplinkra.iot.devices.camera.impl.StartMovingDeviceRequest;
import com.tplinkra.iot.devices.camera.impl.StartMovingDeviceResponse;
import com.tplinkra.iot.devices.camera.impl.StopMovingDeviceRequest;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PanTiltControlPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002/\u001fB\u000f\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b,\u0010-J\"\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J$\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\"\u0010\u001d\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0016R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00060"}, d2 = {"Lec/f;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lec/d;", "Lec/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "angle", "speed", "Lpf0/j;", "K8", "L8", "Lcom/tplinkra/iot/devices/camera/impl/PanTiltZoomMoveControl;", "G8", "Lcom/tplinkra/iot/devices/camera/impl/PanTiltZoomMoveDirection;", "F8", "control", "E8", "strength", "H8", "Lcom/tplinkra/iot/devices/SmartDevice;", "smartDevice", "Lcom/tplinkra/iot/IOTRequest;", "iotRequest", "", "isStopCommand", "M8", "I8", "J8", "W5", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "Lcn/n;", "c", "Lcn/n;", "cloudRateLimiter", "d", "localRateLimiter", "Ljava/util/concurrent/ExecutorService;", "e", "Ljava/util/concurrent/ExecutorService;", "localCommandThreadPool", "<init>", "(Lzd0/a;)V", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f extends com.tplink.hellotp.ui.mvp.a<d> implements c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f75088g = f.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final n cloudRateLimiter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final n localRateLimiter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ExecutorService localCommandThreadPool;

    /* JADX INFO: compiled from: PanTiltControlPresenter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u001b\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u000f\u0010\u0010J\f\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lec/f$b;", "Ljava/util/concurrent/Callable;", "Lcom/tplinkra/iot/IOTResponse;", "a", "Lcom/tplinkra/iot/devices/SmartDevice;", "Lcom/tplinkra/iot/devices/SmartDevice;", "getSmartDevice", "()Lcom/tplinkra/iot/devices/SmartDevice;", "smartDevice", "Lcom/tplinkra/iot/IOTRequest;", "b", "Lcom/tplinkra/iot/IOTRequest;", "getIotRequest", "()Lcom/tplinkra/iot/IOTRequest;", "iotRequest", "<init>", "(Lcom/tplinkra/iot/devices/SmartDevice;Lcom/tplinkra/iot/IOTRequest;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class b implements Callable<IOTResponse<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SmartDevice smartDevice;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final IOTRequest<?> iotRequest;

        public b(SmartDevice smartDevice, IOTRequest<?> iotRequest) {
            j.h(smartDevice, "smartDevice");
            j.h(iotRequest, "iotRequest");
            this.smartDevice = smartDevice;
            this.iotRequest = iotRequest;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IOTResponse<?> call() {
            IOTResponse<?> iOTResponseInvoke = this.smartDevice.invoke(this.iotRequest);
            j.g(iOTResponseInvoke, "smartDevice.invoke(iotRequest)");
            return iOTResponseInvoke;
        }
    }

    public f(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
        this.cloudRateLimiter = new n(1.0d, 250.0d);
        this.localRateLimiter = new n(1.0d, 600.0d);
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
        j.g(executorServiceNewFixedThreadPool, "newFixedThreadPool(1)");
        this.localCommandThreadPool = executorServiceNewFixedThreadPool;
    }

    private final void E8(PanTiltZoomMoveControl panTiltZoomMoveControl, DeviceContext deviceContext) {
        UserContext userContextO = td0.c.o(this.appConfig);
        StartMovingDeviceRequest startMovingDeviceRequest = new StartMovingDeviceRequest();
        startMovingDeviceRequest.setControl(panTiltZoomMoveControl);
        IOTRequest<?> iotRequest = IOTRequest.builder().withRequest(startMovingDeviceRequest).withUserContext(userContextO).withDeviceContext(deviceContext).build();
        try {
            SmartDevice smartDevice = DeviceFactory.resolve(iotRequest, deviceContext);
            j.g(smartDevice, "smartDevice");
            j.g(iotRequest, "iotRequest");
            M8(smartDevice, iotRequest, false);
        } catch (Exception e11) {
            r.b(f75088g, r.d(e11));
        }
    }

    private final PanTiltZoomMoveDirection F8(int angle) {
        if (angle >= 0 && angle < 23) {
            return PanTiltZoomMoveDirection.RIGHT;
        }
        if (22 <= angle && angle < 68) {
            return PanTiltZoomMoveDirection.TOP_RIGHT;
        }
        if (67 <= angle && angle < 113) {
            return PanTiltZoomMoveDirection.TOP;
        }
        if (112 <= angle && angle < 158) {
            return PanTiltZoomMoveDirection.TOP_LEFT;
        }
        if (158 <= angle && angle < 204) {
            return PanTiltZoomMoveDirection.LEFT;
        }
        if (203 <= angle && angle < 249) {
            return PanTiltZoomMoveDirection.BOTTOM_LEFT;
        }
        if (248 <= angle && angle < 294) {
            return PanTiltZoomMoveDirection.BOTTOM;
        }
        if (294 <= angle && angle < 340) {
            return PanTiltZoomMoveDirection.BOTTOM_RIGHT;
        }
        if (340 <= angle && angle < 361) {
            return PanTiltZoomMoveDirection.RIGHT;
        }
        return null;
    }

    private final PanTiltZoomMoveControl G8(int angle, int speed) {
        PanTiltZoomMoveControl panTiltZoomMoveControl = new PanTiltZoomMoveControl();
        panTiltZoomMoveControl.setSpeed(Integer.valueOf(speed));
        PanTiltZoomMoveDirection panTiltZoomMoveDirectionF8 = F8(angle);
        if (panTiltZoomMoveDirectionF8 == null) {
            return null;
        }
        panTiltZoomMoveControl.setDirection(panTiltZoomMoveDirectionF8);
        return panTiltZoomMoveControl;
    }

    private final int H8(int strength) {
        int i11;
        boolean z11 = false;
        if (strength >= 0 && strength < 101) {
            z11 = true;
        }
        if (!z11 || strength - 30 <= 0) {
            return 1;
        }
        return 1 + (i11 / 10);
    }

    private final boolean I8(DeviceContext deviceContext) {
        return j.c(deviceContext.isLocal(), Boolean.TRUE) && j.c(deviceContext.isRemote(), Boolean.FALSE);
    }

    private final boolean J8(DeviceContext deviceContext) {
        return I8(deviceContext) ? this.localRateLimiter.c() : this.cloudRateLimiter.c();
    }

    private final void K8(DeviceContext deviceContext, int i11, int i12) {
        PanTiltZoomMoveControl panTiltZoomMoveControlG8;
        if (deviceContext == null || J8(deviceContext) || (panTiltZoomMoveControlG8 = G8(i11, i12)) == null) {
            return;
        }
        E8(panTiltZoomMoveControlG8, deviceContext);
    }

    private final void L8(DeviceContext deviceContext) {
        zd0.a aVar;
        if (deviceContext == null || (aVar = this.appConfig) == null) {
            return;
        }
        IOTRequest<?> iotRequest = IOTRequest.builder().withRequest(new StopMovingDeviceRequest()).withUserContext(td0.c.o(aVar)).withDeviceContext(deviceContext).build();
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(iotRequest, deviceContext);
        j.g(smartDeviceResolve, "resolve(iotRequest, deviceContext)");
        j.g(iotRequest, "iotRequest");
        M8(smartDeviceResolve, iotRequest, true);
    }

    private final void M8(SmartDevice smartDevice, IOTRequest<?> iOTRequest, boolean z11) {
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        DeviceContextImpl deviceContext = iotContext != null ? iotContext.getDeviceContext() : null;
        DeviceContextImpl deviceContextCopy = new DeviceContextImpl().mergeFrom(deviceContext);
        j.g(deviceContextCopy, "deviceContextCopy");
        if (!I8(deviceContextCopy)) {
            deviceContextCopy.setIsLocal(Boolean.FALSE);
            deviceContextCopy.setIsRemote(Boolean.TRUE);
            IOTContextImpl iotContext2 = iOTRequest.getIotContext();
            if (iotContext2 != null) {
                iotContext2.setDeviceContext(deviceContextCopy);
            }
        }
        p000do.f fVar = new p000do.f() { // from class: ec.e
            @Override // p000do.f
            public final void onSuccess(Object obj) {
                f.N8(this.f75086a, (IOTResponse) obj);
            }
        };
        if (deviceContext != null) {
            if (!I8(deviceContext)) {
                p000do.a.c(new b(smartDevice, iOTRequest)).f(fVar);
                return;
            }
            if (z11) {
                this.localCommandThreadPool.shutdownNow();
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
                j.g(executorServiceNewFixedThreadPool, "newFixedThreadPool(1)");
                this.localCommandThreadPool = executorServiceNewFixedThreadPool;
            }
            p000do.a.d(new b(smartDevice, iOTRequest), this.localCommandThreadPool).f(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N8(f this$0, IOTResponse result) {
        d dVarB8;
        Integer errorCode;
        j.h(this$0, "this$0");
        if ((result != null ? result.getStatus() : null) == IOTResponseStatus.FAILED && (errorCode = result.getErrorCode()) != null && errorCode.intValue() == -41205) {
            d dVarB82 = this$0.B8();
            if (dVarB82 != null) {
                dVarB82.x6();
                return;
            }
            return;
        }
        if (td0.c.c(result, StartMovingDeviceResponse.class) || (dVarB8 = this$0.B8()) == null) {
            return;
        }
        j.g(result, "result");
        dVarB8.n(result);
    }

    @Override // ec.c
    public void W5(DeviceContext deviceContext, int i11, int i12) {
        if (deviceContext != null) {
            int iH8 = H8(i12);
            if (i12 > 15) {
                K8(deviceContext, i11, iH8);
            } else {
                L8(deviceContext);
            }
        }
    }
}
