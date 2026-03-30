package com.tplink.hellotp.features.onboarding.softble.connecting;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTRequestSendHelper;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.smartplug.hsall.api.TPDimmableSmartSwitchUtils;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils;
import oe0.t;
import oe0.w;

/* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<wk.b> implements wk.a, x7.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f19690g = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Application f19691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f19692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final tk.d f19693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.softble.connecting.b f19695f = new com.tplink.hellotp.features.onboarding.softble.connecting.b();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.softble.connecting.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
    class C0327a implements df0.g<Throwable> {
        C0327a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            r.a(a.f19690g, "scan ble failed");
            a.this.U8(false);
        }
    }

    /* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
    class b implements df0.g<String> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            w.c().h();
            if (TextUtils.isEmpty(str)) {
                a.this.U8(false);
                return;
            }
            a aVar = a.this;
            aVar.f19694e = new c.b(aVar.f19694e).p(a.this.f19694e).n(str).k();
            a.this.U8(true);
        }
    }

    /* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            r.a(a.f19690g, "failed");
            th2.printStackTrace();
            a.this.R8(false);
        }
    }

    /* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
    class d implements df0.g<ne0.b> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ne0.b bVar) throws Exception {
            r.a(a.f19690g, JsonUtils.p(bVar));
            if (bVar == null || bVar.a() != 0) {
                a.this.R8(false);
            } else {
                a.this.R8(true);
            }
        }
    }

    /* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
    class e implements df0.g<je0.e> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(je0.e eVar) throws Exception {
            r.a(a.f19690g, JsonUtils.p(eVar));
            if (eVar.a() != 0) {
                a.this.T8();
                x7.b.i().g();
                return;
            }
            String str = new String(eVar.c());
            DeviceContext deviceContextImpl = new DeviceContextImpl();
            if (a.this.f19694e.e0() == AddDeviceViewType.DEViCE_SMART_SWITCH_KS200) {
                deviceContextImpl = TPSmartPlugUtils.convert(TPSmartPlugUtils.getTPSmartPlugResponse(str).system.get_sysinfo, TPSmartPlugUtils.NOT_SUPPORT_FLOATING).getDeviceContext();
            } else if (a.this.f19694e.e0() == AddDeviceViewType.DEViCE_SMART_DIMMER_KS220) {
                deviceContextImpl = TPDimmableSmartSwitchUtils.convert(TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(str).system.get_sysinfo).getDeviceContext();
            } else if (a.this.f19694e.e0() == AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A) {
                deviceContextImpl = TPSmartPlugUtils.convertWithChildren(TPSmartPlugUtils.getTPSmartPlugResponse(str).system.get_sysinfo).getDeviceContext();
                if (deviceContextImpl.getChildDevices() != null && !deviceContextImpl.getChildDevices().isEmpty()) {
                    ((DeviceContextImpl) deviceContextImpl).setIsParent(Boolean.TRUE);
                }
            }
            a.this.S8(deviceContextImpl);
            r.a(a.f19690g, str);
        }
    }

    /* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            r.a(a.f19690g, "failed");
            th2.printStackTrace();
            a.this.T8();
            x7.b.i().g();
        }
    }

    /* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
    class g extends IOTRequestSendHelper {
        g() {
        }

        @Override // com.tplinkra.iot.IOTRequestSendHelper
        public Object send(Object obj) {
            return x7.b.i().j(obj).b();
        }
    }

    /* JADX INFO: compiled from: ConnectingToBLEDevicePresenter.java */
    class h extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f19703d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f19703d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(a.f19690g, "Completed performing post connection tasks");
            com.tplink.hellotp.features.onboarding.b bVar = (com.tplink.hellotp.features.onboarding.b) iOTResponse.getData();
            a.this.f19694e = new c.b(bVar).k();
            a.this.f19695f.d(a.this.f19694e);
            a.this.N8(this.f19703d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f19690g, "Failed to perform post connection tasks");
            r.b(a.f19690g, r.d(iOTResponse.getException()));
            a.this.Q8();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f19690g, "Failed to perform post connection tasks");
            a.this.Q8();
        }
    }

    a(Application application, AppManager appManager, tk.d dVar) {
        this.f19691b = application;
        this.f19692c = appManager;
        this.f19693d = dVar;
        x7.b.i().l(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8(DeviceContext deviceContext) {
        r.a(f19690g, "completedSetup() - " + deviceContext.getDeviceAddress());
        if (C8()) {
            B8().J(this.f19694e);
        }
    }

    private void O8(String str) {
        le0.b bVar = new le0.b(str, "00008926-0000-1000-8000-00805f9b34fb", "00008882-0000-1000-8000-00805f9b34fb", "00008883-0000-1000-8000-00805f9b34fb", 200);
        bVar.i((byte) 1);
        bVar.j((byte) 1);
        bVar.g((byte) 3);
        x7.b.i().f(this.f19691b, bVar).G(new d()).E(new c()).L0();
    }

    private boolean P8(DeviceContext deviceContext) {
        return DeviceType.getDeviceTypeFrom(deviceContext).equals(this.f19694e.e0().getDeviceType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q8() {
        this.f19695f.c();
        x7.b.i().g();
        if (C8()) {
            B8().b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R8(boolean z11) {
        if (z11) {
            Y8();
        } else if (C8()) {
            B8().b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S8(DeviceContext deviceContext) {
        String deviceAddress = deviceContext.getDeviceAddress();
        boolean zEquals = this.f19694e.g0().equals(deviceAddress);
        boolean zP8 = P8(deviceContext);
        String str = f19690g;
        r.a(str, "handleDiscovering() -  device = " + deviceContext.getDeviceId() + " deviceAddress = " + deviceContext.getDeviceAddress() + " isMatchingMacAddress = " + zEquals + " isCorrectDeviceType = " + zP8);
        if ((!zEquals && (TextUtils.isEmpty(deviceAddress) || !this.f19692c.L())) || !zP8) {
            T8();
            x7.b.i().g();
            r.g(str, "mac address not match: found device = " + deviceContext.getDeviceAddress());
            return;
        }
        r.a(str, "Device Discovered = " + deviceContext.getDeviceAddress());
        b();
        td0.b.n0(deviceContext);
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
        deviceContextImpl.setProtocol(Protocol.BLE);
        deviceContextImpl.setIOTRequestSendHelper(new g());
        W8(deviceContext);
        com.tplink.hellotp.features.onboarding.c cVarK = new c.b(this.f19694e).p(deviceContext).k();
        this.f19694e = cVarK;
        this.f19695f.d(cVarK);
        V8(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T8() {
        if (C8()) {
            B8().o4();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U8(boolean z11) {
        if (z11) {
            O8(this.f19694e.g0());
            return;
        }
        w.c().h();
        if (C8()) {
            B8().L5();
        }
    }

    private void V8(DeviceContext deviceContext) {
        this.f19693d.o(this.f19694e, deviceContext, new h(new b.C0358b().i(Boolean.FALSE).g(deviceContext).f(), deviceContext));
    }

    private void W8(DeviceContext deviceContext) {
        if (td0.b.y(deviceContext) && td0.b.B(deviceContext)) {
            ((DeviceContextImpl) deviceContext).setDeviceAlias(com.tplink.hellotp.features.device.setdevicename.a.b(deviceContext));
        }
    }

    private void X8() {
        w.c().f(this.f19691b, new t("00008926-0000-1000-8000-00805f9b34fb")).o0(bf0.a.a()).G(new b()).E(new C0327a()).L0();
    }

    @SuppressLint({"CheckResult"})
    private void Y8() {
        x7.b.i().k("{\"context\":{\"source\":\"68a99672-30ba-4c06-b457-4aa1935bf113\"},\"system\":{\"get_sysinfo\":{}}}", GetSystemInfoResponse.class).N0(new e(), new f());
    }

    @Override // x7.c
    public void E7() {
        if (C8()) {
            B8().b0();
        }
    }

    @Override // wk.a
    public void g(com.tplink.hellotp.features.onboarding.b bVar) {
        this.f19694e = bVar;
        this.f19695f.d(bVar);
        if (this.f19695f.b()) {
            X8();
        } else if (!this.f19695f.a()) {
            O8(bVar.g0());
        } else {
            if (this.f19695f.a()) {
                return;
            }
            Y8();
        }
    }

    @Override // wk.a
    public void a() {
    }

    @Override // wk.a
    public void b() {
    }
}
