package dm;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.discovery.f;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.router.impl.CloseIOTNetworkEnrollmentRequest;
import com.tplinkra.iot.devices.router.impl.ForceIOTDeviceResetRequest;
import com.tplinkra.iot.devices.router.impl.OpenIOTNetworkEnrollmentRequest;
import com.tplinkra.iot.devices.router.impl.RemoveIOTDeviceRequest;
import com.tplinkra.iot.devices.router.impl.StopForceIOTDeviceResetRequest;
import com.tplinkra.iot.discovery.DiscoveryType;
import com.tplinkra.router.iotrouter.discovery.IOTRouterDevicesDiscoveryAgent;
import com.tplinkra.router.iotrouter.xml.NetworkType;
import dm.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: IOTDeviceSetupPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<dm.c> implements dm.b, f.a, a.InterfaceC0455a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f74812p = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f74813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceType f74814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppManager f74815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private zd0.a f74816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private UserContext f74817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f74818g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f74819i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.discovery.f f74820k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private dm.a f74821o;

    /* JADX INFO: compiled from: IOTDeviceSetupPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(d.f74812p, "openIOTNetworkEnrollment success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "openIOTNetworkEnrollment failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "openIOTNetworkEnrollment failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }
    }

    /* JADX INFO: compiled from: IOTDeviceSetupPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(d.f74812p, "closeIOTNetworkEnrollment success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "closeIOTNetworkEnrollment failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "closeIOTNetworkEnrollment failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }
    }

    /* JADX INFO: compiled from: IOTDeviceSetupPresenter.java */
    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(d.f74812p, "removeIOTDevice success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "removeIOTDevice failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "removeIOTDevice failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }
    }

    /* JADX INFO: renamed from: dm.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IOTDeviceSetupPresenter.java */
    class C0457d extends AndroidResponseHandler {
        C0457d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(d.f74812p, "forceIOTDeviceReset success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "forceIOTDeviceReset failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "forceIOTDeviceReset failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }
    }

    /* JADX INFO: compiled from: IOTDeviceSetupPresenter.java */
    class e extends AndroidResponseHandler {
        e() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(d.f74812p, "stopForceIOTDeviceReset success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "stopForceIOTDeviceReset failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(d.f74812p, "stopForceIOTDeviceReset failed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }
    }

    /* JADX INFO: compiled from: IOTDeviceSetupPresenter.java */
    class f extends AndroidResponseHandler {
        f() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(d.f74812p, "set_iot_device_name:  onComplete");
            if (d.this.C8()) {
                if (d.this.f74814c == DeviceType.CONTACT_SENSOR || d.this.f74814c == DeviceType.IOT_ROUTER_SMART_BULB) {
                    d.this.B8().fd();
                } else if (d.this.f74814c == DeviceType.MOTION_SENSOR || d.this.f74814c == DeviceType.DOOR_LOCK) {
                    d.this.B8().Q();
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.a(d.f74812p, "set_iot_device_name: onException");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.a(d.f74812p, "set_iot_device_name: onFailed");
                return;
            }
            r.b(d.f74812p, iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().showMessage(iOTResponse.getMsg());
            }
        }
    }

    public d(Context context, DeviceType deviceType, AppManager appManager, zd0.a aVar) {
        this.f74813b = context;
        this.f74814c = deviceType;
        this.f74815d = appManager;
        this.f74816e = aVar;
        this.f74817f = td0.c.o(aVar);
        this.f74818g = this.f74815d.getRouterDevice();
    }

    private void F8() {
        CloseIOTNetworkEnrollmentRequest closeIOTNetworkEnrollmentRequest = new CloseIOTNetworkEnrollmentRequest();
        closeIOTNetworkEnrollmentRequest.setNetworkType(NetworkType.DEFAULT.id());
        DeviceFactory.resolve(this.f74818g.getDeviceType(), this.f74818g.getModel()).invoke(new IOTRequest(new IOTContextImpl(this.f74817f, this.f74818g), closeIOTNetworkEnrollmentRequest), new b());
    }

    private void G8() {
        ForceIOTDeviceResetRequest forceIOTDeviceResetRequest = new ForceIOTDeviceResetRequest();
        forceIOTDeviceResetRequest.setNetworkType(NetworkType.ZWAVE_IP.id());
        forceIOTDeviceResetRequest.setSeconds(60);
        DeviceFactory.resolve(this.f74818g.getDeviceType(), this.f74818g.getModel()).invoke(new IOTRequest(new IOTContextImpl(this.f74817f, this.f74818g), forceIOTDeviceResetRequest), new C0457d());
    }

    private void H8() {
        OpenIOTNetworkEnrollmentRequest openIOTNetworkEnrollmentRequest = new OpenIOTNetworkEnrollmentRequest();
        openIOTNetworkEnrollmentRequest.setNetworkType(NetworkType.DEFAULT.id());
        openIOTNetworkEnrollmentRequest.setSeconds(60);
        DeviceFactory.resolve(this.f74818g.getDeviceType(), this.f74818g.getModel()).invoke(new IOTRequest(new IOTContextImpl(this.f74817f, this.f74818g), openIOTNetworkEnrollmentRequest), new a());
    }

    private void I8() {
        if (this.f74819i == null) {
            r.b(f74812p, "IOT device DeviceContext is needed to remove IOT device.");
            return;
        }
        RemoveIOTDeviceRequest removeIOTDeviceRequest = new RemoveIOTDeviceRequest();
        if (this.f74819i.getNetworkType() == null) {
            r.b(f74812p, "Network type is needed to remove IOT device.");
            return;
        }
        removeIOTDeviceRequest.setNetworkType(this.f74819i.getNetworkType());
        if (this.f74819i.getDeviceAddress() == null) {
            r.b(f74812p, "Device address is needed to remove IOT device.");
            return;
        }
        removeIOTDeviceRequest.setDeviceAddress(this.f74819i.getDeviceAddress());
        if (this.f74819i.getAddressLength() == null) {
            r.b(f74812p, "Address length is needed to remove IOT device.");
            return;
        }
        removeIOTDeviceRequest.setAddressLength(this.f74819i.getAddressLength());
        if (this.f74819i.getEndPoint() == null) {
            r.b(f74812p, "Endpoint is needed to remove IOT device.");
            return;
        }
        removeIOTDeviceRequest.setEndpoint(this.f74819i.getEndPoint());
        DeviceFactory.resolve(this.f74818g.getDeviceType(), this.f74818g.getModel()).invoke(new IOTRequest(new IOTContextImpl(this.f74817f, this.f74818g), removeIOTDeviceRequest), new c());
    }

    private void J8() {
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setDiscoveryType(DiscoveryType.LOCAL);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f74818g);
        discoveryContext.setParentDeviceContexts(arrayList);
        discoveryContext.setUserContext(this.f74817f);
        discoveryContext.setHub(Boolean.TRUE);
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        IOTRouterDevicesDiscoveryAgent iOTRouterDevicesDiscoveryAgent = new IOTRouterDevicesDiscoveryAgent(discoveryAgentConfig);
        iOTRouterDevicesDiscoveryAgent.setDiscoveryContext(discoveryContext);
        com.tplink.hellotp.discovery.f fVar = new com.tplink.hellotp.discovery.f(iOTRouterDevicesDiscoveryAgent, this.f74815d.getIOTDevices(), this, this.f74814c, 90000);
        this.f74820k = fVar;
        fVar.j();
    }

    private void K8() {
        dm.a aVar = new dm.a(this, 60000, this.f74817f, this.f74818g);
        this.f74821o = aVar;
        aVar.e();
    }

    private void L8() {
        StopForceIOTDeviceResetRequest stopForceIOTDeviceResetRequest = new StopForceIOTDeviceResetRequest();
        stopForceIOTDeviceResetRequest.setNetworkType(NetworkType.ZWAVE_IP.id());
        DeviceFactory.resolve(this.f74818g.getDeviceType(), this.f74818g.getModel()).invoke(new IOTRequest(new IOTContextImpl(this.f74817f, this.f74818g), stopForceIOTDeviceResetRequest), new e());
    }

    private void M8() {
        com.tplink.hellotp.discovery.f fVar = this.f74820k;
        if (fVar != null) {
            fVar.k();
        }
    }

    private void N8() {
        dm.a aVar = this.f74821o;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // dm.b
    public void L7(DeviceType deviceType) {
        this.f74814c = deviceType;
    }

    @Override // dm.b
    public void M7() {
        if (C8()) {
            B8().Ue();
        }
        G8();
        K8();
    }

    @Override // dm.b
    public void O3() {
        if (C8()) {
            B8().Z3();
        }
        J8();
        H8();
    }

    @Override // com.tplink.hellotp.discovery.f.a
    public void P() {
        v3();
        if (C8()) {
            B8().q7();
        }
    }

    @Override // dm.b
    public void Z6() {
        I8();
        if (C8()) {
            B8().R0();
        }
    }

    @Override // dm.b
    public void a3() {
        I8();
    }

    @Override // dm.b
    public void b0(String str) {
        SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
        setDeviceAliasRequest.setAlias(str);
        try {
            DeviceFactory.resolve(this.f74819i.getDeviceType(), this.f74819i.getModel()).invoke(new IOTRequest(new IOTContextImpl(this.f74817f, this.f74819i), setDeviceAliasRequest), new f());
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f74812p, Log.getStackTraceString(e11));
        }
    }

    @Override // dm.a.InterfaceC0455a
    public void c3() {
        if (C8()) {
            B8().z4();
        }
        i5();
    }

    @Override // dm.b
    public DeviceContext getDeviceContext() {
        return this.f74819i;
    }

    @Override // dm.b
    public void i5() {
        L8();
        N8();
    }

    @Override // com.tplink.hellotp.discovery.f.a
    public void q5(DeviceContext deviceContext) {
        r.e(f74812p, "New device found: " + Utils.A0(deviceContext));
        this.f74819i = deviceContext;
        v3();
        if (B8() != null) {
            B8().G4(deviceContext);
        }
    }

    @Override // dm.a.InterfaceC0455a
    public void s8() {
        if (C8()) {
            B8().C6();
        }
        i5();
    }

    @Override // dm.b
    public void v3() {
        M8();
        F8();
    }

    @Override // dm.b
    public void z6() {
        boolean zA = nb.b.b(this.f74819i, this.f74813b).a(this.f74819i, "CERTIFIED_WITH_ROUTER");
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f74819i);
        if (C8()) {
            DeviceContext deviceContext = this.f74819i;
            if (deviceContext == null || TextUtils.isEmpty(deviceContext.getManufacturer()) || TextUtils.isEmpty(this.f74819i.getDeviceModel())) {
                B8().Qf();
                return;
            }
            if (zA && deviceTypeFrom != null && deviceTypeFrom == this.f74814c) {
                B8().Db();
                return;
            }
            if (deviceTypeFrom == null || deviceTypeFrom == DeviceType.UNKNOWN) {
                B8().sf();
            } else if (!zA || deviceTypeFrom == this.f74814c) {
                B8().z6();
            } else {
                B8().qa();
            }
        }
    }
}
