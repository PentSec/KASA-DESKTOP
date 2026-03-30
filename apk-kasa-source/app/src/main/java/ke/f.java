package ke;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.SetQuickResponseOffRequest;
import com.tplinkra.iot.devices.camera.impl.SetQuickResponseOffResponse;
import com.tplinkra.iot.devices.camera.impl.SetQuickResponseStateRequest;
import com.tplinkra.iot.devices.camera.impl.SetQuickResponseStateResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: QuickResponsePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0012B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lke/f;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lke/c;", "Lke/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "id", "Lpf0/j;", "h7", "R7", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "c", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f extends com.tplink.hellotp.ui.mvp.a<ke.c> implements ke.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f80783d;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: ke.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: QuickResponsePresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lke/f$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return f.f80783d;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: QuickResponsePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"ke/f$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            if (td0.c.c(iOTResponse, SetQuickResponseOffResponse.class)) {
                ke.c cVarB8 = f.this.B8();
                if (cVarB8 != null) {
                    cVarB8.v(false);
                }
                ke.c cVarB82 = f.this.B8();
                if (cVarB82 != null) {
                    cVarB82.setOffDone();
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.c(f.INSTANCE.a(), "Failed to set Quick Response Off", iOTResponse.getException());
            }
            ke.c cVarB8 = f.this.B8();
            if (cVarB8 != null) {
                cVarB8.v(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            ke.c cVarB8 = f.this.B8();
            if (cVarB8 != null) {
                cVarB8.v(false);
            }
        }
    }

    /* JADX INFO: compiled from: QuickResponsePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"ke/f$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f80787d;

        c(int i11) {
            this.f80787d = i11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            if (td0.c.c(iOTResponse, SetQuickResponseStateResponse.class)) {
                ke.c cVarB8 = f.this.B8();
                if (cVarB8 != null) {
                    cVarB8.v(false);
                }
                ke.c cVarB82 = f.this.B8();
                if (cVarB82 != null) {
                    cVarB82.setStateSuccess(this.f80787d);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.c(f.INSTANCE.a(), "Failed to set Quick Response State", iOTResponse.getException());
            }
            ke.c cVarB8 = f.this.B8();
            if (cVarB8 != null) {
                cVarB8.v(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            ke.c cVarB8 = f.this.B8();
            if (cVarB8 != null) {
                cVarB8.v(false);
            }
        }
    }

    static {
        String simpleName = f.class.getSimpleName();
        j.g(simpleName, "QuickResponsePresenter::class.java.simpleName");
        f80783d = simpleName;
    }

    public f(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    @Override // ke.b
    public void R7(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        ke.c cVarB8 = B8();
        if (cVarB8 != null) {
            cVarB8.v(true);
        }
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(td0.c.i(this.appConfig, deviceContext)).request(new SetQuickResponseOffRequest()).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, new b());
        }
    }

    @Override // ke.b
    public void h7(DeviceContext deviceContext, int i11) {
        j.h(deviceContext, "deviceContext");
        ke.c cVarB8 = B8();
        if (cVarB8 != null) {
            cVarB8.v(true);
        }
        SetQuickResponseStateRequest setQuickResponseStateRequest = new SetQuickResponseStateRequest();
        setQuickResponseStateRequest.setFileId(Integer.valueOf(i11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(td0.c.i(this.appConfig, deviceContext)).request(setQuickResponseStateRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, new c(i11));
        }
    }
}
