package qc;

import android.util.Log;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.smartplug.impl.DeleteWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.DeleteWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import oc.SmartModeViewModel;

/* JADX INFO: compiled from: SmartModeListPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J(\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0005\u001a\u00020\u0004J\u001c\u0010\u0015\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lqc/g;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lqc/c;", "Lqc/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "y7", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Loc/d;", "vm", "", "position", "p6", "", "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "smartModes", "E8", "", "smartModeId", "m", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "d", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g extends com.tplink.hellotp.ui.mvp.e<qc.c> implements qc.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f87088e;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: qc.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartModeListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lqc/g$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return g.f87088e;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartModeListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"qc/g$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            qc.c cVar;
            if (td0.c.c(iOTResponse, DeleteWeekdayRoutineResponse.class) && g.this.C8() && (cVar = (qc.c) g.this.B8()) != null) {
                cVar.Q0(true);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Log.e(g.INSTANCE.a(), "onException: " + iotResponse.getException().getMessage());
            qc.c cVar = (qc.c) g.this.B8();
            if (cVar != null) {
                cVar.a1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Log.e(g.INSTANCE.a(), "onFailed: " + iotResponse.getMsg());
            qc.c cVar = (qc.c) g.this.B8();
            if (cVar != null) {
                cVar.a1();
            }
        }
    }

    /* JADX INFO: compiled from: SmartModeListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"qc/g$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f87092d;

        c(DeviceContext deviceContext) {
            this.f87092d = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, GetWeekdayRoutineResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineResponse");
                GetWeekdayRoutineResponse getWeekdayRoutineResponse = (GetWeekdayRoutineResponse) data;
                if (g.this.C8()) {
                    List<SmartMode> smartModeList = getWeekdayRoutineResponse.getSmartModeList();
                    qc.c cVar = (qc.c) g.this.B8();
                    if (cVar != null) {
                        g gVar = g.this;
                        j.g(smartModeList, "smartModeList");
                        cVar.O6(gVar.E8(smartModeList, this.f87092d));
                    }
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Log.e(g.INSTANCE.a(), "onException: " + iotResponse.getException().getMessage());
            if (g.this.C8()) {
                qc.c cVar = (qc.c) g.this.B8();
                if (cVar != null) {
                    cVar.i();
                }
                qc.c cVar2 = (qc.c) g.this.B8();
                if (cVar2 != null) {
                    cVar2.O6(new ArrayList());
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Log.e(g.INSTANCE.a(), "onFailed: " + iotResponse.getMsg());
            if (g.this.C8()) {
                qc.c cVar = (qc.c) g.this.B8();
                if (cVar != null) {
                    cVar.i();
                }
                qc.c cVar2 = (qc.c) g.this.B8();
                if (cVar2 != null) {
                    cVar2.O6(new ArrayList());
                }
            }
        }
    }

    /* JADX INFO: compiled from: SmartModeListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"qc/g$d", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f87094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f87095e;

        d(int i11, boolean z11) {
            this.f87094d = i11;
            this.f87095e = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            qc.c cVar;
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, EditWeekdayRoutineResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineResponse");
                if (!g.this.C8() || (cVar = (qc.c) g.this.B8()) == null) {
                    return;
                }
                cVar.fg(this.f87094d, this.f87095e);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Log.e(g.INSTANCE.a(), "onException: " + iotResponse.getException().getMessage());
            if (g.this.C8()) {
                qc.c cVar = (qc.c) g.this.B8();
                if (cVar != null) {
                    cVar.i();
                }
                qc.c cVar2 = (qc.c) g.this.B8();
                if (cVar2 != null) {
                    cVar2.fg(this.f87094d, !this.f87095e);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Log.e(g.INSTANCE.a(), "onFailed: " + iotResponse.getMsg());
            if (g.this.C8()) {
                qc.c cVar = (qc.c) g.this.B8();
                if (cVar != null) {
                    cVar.i();
                }
                qc.c cVar2 = (qc.c) g.this.B8();
                if (cVar2 != null) {
                    cVar2.fg(this.f87094d, !this.f87095e);
                }
            }
        }
    }

    static {
        String simpleName = g.class.getSimpleName();
        j.g(simpleName, "SmartModeListPresenter::class.java.simpleName");
        f87088e = simpleName;
    }

    public g(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    public final List<SmartModeViewModel> E8(List<SmartMode> smartModes, DeviceContext deviceContext) {
        j.h(smartModes, "smartModes");
        j.h(deviceContext, "deviceContext");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = smartModes.iterator();
        while (it.hasNext()) {
            arrayList.add(new SmartModeViewModel((SmartMode) it.next(), deviceContext, 0));
        }
        return arrayList;
    }

    @Override // qc.b
    public void m(DeviceContext deviceContext, String str) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        DeleteWeekdayRoutineRequest deleteWeekdayRoutineRequest = new DeleteWeekdayRoutineRequest();
        deleteWeekdayRoutineRequest.setId(str);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(deleteWeekdayRoutineRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e(f87088e, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new b());
        }
    }

    @Override // qc.b
    public void p6(DeviceContext deviceContext, boolean z11, SmartModeViewModel vm2, int i11) {
        SmartDevice smartDeviceResolve;
        j.h(deviceContext, "deviceContext");
        j.h(vm2, "vm");
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        EditWeekdayRoutineRequest editWeekdayRoutineRequest = new EditWeekdayRoutineRequest();
        editWeekdayRoutineRequest.setSmartMode(vm2.getSmartMode());
        if (z11) {
            editWeekdayRoutineRequest.getSmartMode().setEnable(1);
        } else {
            editWeekdayRoutineRequest.getSmartMode().setEnable(0);
        }
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(editWeekdayRoutineRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e(f87088e, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new d(i11, z11));
        }
    }

    @Override // qc.b
    public void y7(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        j.h(deviceContext, "deviceContext");
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(new GetWeekdayRoutineRequest()).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e(f87088e, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new c(deviceContext));
        }
    }
}
