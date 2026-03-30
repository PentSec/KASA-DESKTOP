package com.tplink.hellotp.features.setup.smartre;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import cn.g;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.discovery.DeviceListType;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.HostAP;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.DeviceListEvent;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.SetDeviceServerRequest;
import com.tplinkra.iot.devices.rangeextender.impl.ApplyChangesRequest;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import com.tplinkra.iot.devices.rangeextender.impl.SetDownlinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.SetUplinkWiFiInfoRequest;
import com.tplinkra.rangeextender.linkie.LinkieRE;
import com.tplinkra.smartplug.linkie.LinkieSmartPlug;
import java.util.List;
import u7.p;
import x7.i;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREQuickSetupPresenter extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.setup.smartre.b> implements com.tplink.hellotp.features.setup.smartre.a {
    private SuccessType A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f21061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f21062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zd0.a f21063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f21064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HostAP f21066g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AccessPoint f21067i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AccessPoint f21068k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AccessPoint f21069o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessPoint f21070p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21071q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f21072r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<HostAP> f21073s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f21074v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f21075w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f21076x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private WirelessBand f21077y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f21078z = false;
    private Runnable H = new e();
    private Handler B = new Handler();

    public enum SuccessType {
        TWO_BANDS_SAME_SSID,
        TWO_BANDS_DIFF_SSID,
        ONE_BAND_2G,
        ONE_BAND_5G,
        FAILED_2G_SETUP,
        FAILED_5G_SETUP
    }

    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null) {
                r.b("SmartREQuickSetupPresenter", "RE270: get cloud info is null");
                return;
            }
            if (iOTResponse.getData() instanceof GetCloudInfoResponse) {
                GetCloudInfoResponse getCloudInfoResponse = (GetCloudInfoResponse) iOTResponse.getData();
                ((DeviceContextImpl) SmartREQuickSetupPresenter.this.f21064e).setIsBoundToCloud(getCloudInfoResponse.getIsBinded());
                ((DeviceContextImpl) SmartREQuickSetupPresenter.this.f21064e).setBoundEmail(getCloudInfoResponse.getUsername() != null ? getCloudInfoResponse.getUsername() : "");
                if (SmartREQuickSetupPresenter.this.C8()) {
                    SmartREQuickSetupPresenter.this.B8().R9();
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("SmartREQuickSetupPresenter", "RE270: get cloud info : onException");
            if (SmartREQuickSetupPresenter.this.C8()) {
                SmartREQuickSetupPresenter.this.B8().R9();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("SmartREQuickSetupPresenter", "RE270: get cloud info : onFailed");
            if (SmartREQuickSetupPresenter.this.C8()) {
                SmartREQuickSetupPresenter.this.B8().R9();
            }
        }
    }

    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupPresenter", "RE270: Set device url to " + qd0.a.a().c());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupPresenter", "RE270: Set device url exception " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupPresenter", "RE270: Set device url failed " + iOTResponse.getMsg());
        }
    }

    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            SmartREQuickSetupPresenter.this.f21075w = false;
            if (iOTResponse != null && iOTResponse.getData() != null) {
                List<AccessPoint> accessPoints = ((ScanWiFiResponse) iOTResponse.getData()).getAccessPoints();
                SmartREQuickSetupPresenter.this.f21073s = HostAP.getHostAPList(accessPoints);
                SmartREQuickSetupPresenter smartREQuickSetupPresenter = SmartREQuickSetupPresenter.this;
                smartREQuickSetupPresenter.f21066g = HostAP.findNetwork(smartREQuickSetupPresenter.f21073s, SmartREQuickSetupPresenter.this.f21065f);
                if (SmartREQuickSetupPresenter.this.C8() && SmartREQuickSetupPresenter.this.f21076x != null) {
                    if (SmartREQuickSetupPresenter.this.f21076x.equals("SmartREQuickSetupActivity.TAG_NETWORK_LIST")) {
                        SmartREQuickSetupPresenter smartREQuickSetupPresenter2 = SmartREQuickSetupPresenter.this;
                        smartREQuickSetupPresenter2.k(smartREQuickSetupPresenter2.f21077y);
                    } else if (SmartREQuickSetupPresenter.this.f21076x.equals("SmartREQuickSetupActivity.TAG_SETUP_WIFI_INFO_FRAGMENT")) {
                        SmartREQuickSetupPresenter.this.N2(false);
                    }
                }
            }
            if (SmartREQuickSetupPresenter.this.C8()) {
                SmartREQuickSetupPresenter.this.B8().H();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (SmartREQuickSetupPresenter.this.C8() && iOTResponse != null) {
                SmartREQuickSetupPresenter.this.B8().H();
            }
            SmartREQuickSetupPresenter.this.f21075w = false;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (SmartREQuickSetupPresenter.this.C8() && iOTResponse != null) {
                SmartREQuickSetupPresenter.this.B8().H();
            }
            SmartREQuickSetupPresenter.this.f21075w = false;
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartREQuickSetupPresenter.this.b9();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartREQuickSetupPresenter.this.b9();
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f21086c;

        static {
            int[] iArr = new int[SuccessType.values().length];
            f21086c = iArr;
            try {
                iArr[SuccessType.TWO_BANDS_SAME_SSID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21086c[SuccessType.TWO_BANDS_DIFF_SSID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21086c[SuccessType.ONE_BAND_2G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21086c[SuccessType.ONE_BAND_5G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[DeviceListEvent.values().length];
            f21085b = iArr2;
            try {
                iArr2[DeviceListEvent.DEVICE_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21085b[DeviceListEvent.DEVICE_UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[SubTaskEnum.values().length];
            f21084a = iArr3;
            try {
                iArr3[SubTaskEnum.SLEEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public SmartREQuickSetupPresenter(i iVar, Context context, DeviceContext deviceContext, String str) {
        this.f21061b = iVar;
        this.f21062c = context;
        this.f21063d = zd0.a.s(context);
        this.f21064e = deviceContext;
        this.f21065f = str;
    }

    private IOTResponse D8() {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f21064e.getDeviceType(), this.f21064e.getModel());
        ApplyChangesRequest applyChangesRequest = new ApplyChangesRequest();
        applyChangesRequest.setDelay(3000);
        return linkieRE.invoke(td0.c.l(td0.c.i(this.f21063d, this.f21064e), applyChangesRequest));
    }

    private void E8() {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f21064e.getDeviceType(), this.f21064e.getModel());
        if (linkieRE == null) {
            return;
        }
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f21063d, this.f21064e), new ScanWiFiRequest());
        this.f21075w = true;
        linkieRE.invoke(iOTRequestL, new c());
    }

    private IOTResponse F8(AccessPoint accessPoint) {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f21064e.getDeviceType(), this.f21064e.getModel());
        SetDownlinkWiFiInfoRequest setDownlinkWiFiInfoRequest = new SetDownlinkWiFiInfoRequest();
        accessPoint.setEnabled(Boolean.TRUE);
        setDownlinkWiFiInfoRequest.setBand(com.tplinkra.iot.devices.common.WirelessBand.fromValue(accessPoint.getWirelessBand()));
        setDownlinkWiFiInfoRequest.setAccessPoint(accessPoint);
        setDownlinkWiFiInfoRequest.setApply(Boolean.FALSE);
        return linkieRE.invoke(td0.c.l(td0.c.i(this.f21063d, this.f21064e), setDownlinkWiFiInfoRequest));
    }

    private IOTResponse G8(AccessPoint accessPoint) {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f21064e.getDeviceType(), this.f21064e.getModel());
        SetUplinkWiFiInfoRequest setUplinkWiFiInfoRequest = new SetUplinkWiFiInfoRequest();
        setUplinkWiFiInfoRequest.setAccessPoint(accessPoint);
        setUplinkWiFiInfoRequest.setBand(com.tplinkra.iot.devices.common.WirelessBand.fromValue(accessPoint.getWirelessBand()));
        setUplinkWiFiInfoRequest.setApply(Boolean.FALSE);
        return linkieRE.invoke(td0.c.l(td0.c.i(this.f21063d, this.f21064e), setUplinkWiFiInfoRequest));
    }

    private boolean Q8(String str) {
        this.f21076x = str;
        if (this.f21075w) {
            if (C8()) {
                B8().U(this.f21062c.getString(p.scanning_for_networks));
            }
            return false;
        }
        List<HostAP> list = this.f21073s;
        if (list != null && list.size() > 0) {
            return true;
        }
        if (C8()) {
            B8().c1(str);
        }
        return false;
    }

    private boolean R8(IOTResponse iOTResponse) {
        return iOTResponse != null && iOTResponse.getStatus() == IOTResponseStatus.SUCCESS;
    }

    private void S8() {
        if (this.f21067i != null) {
            if (!ve0.c.b().g(this)) {
                ve0.c.b().n(this);
            }
            this.f21061b.q().l(APInfo.getAPInfo(this.f21067i));
        } else if (this.f21068k != null) {
            if (!ve0.c.b().g(this)) {
                ve0.c.b().n(this);
            }
            this.f21061b.q().l(APInfo.getAPInfo(this.f21068k));
        }
    }

    @Nullable
    private RangeExtenderDeviceState X8(DeviceContext deviceContext) {
        return (RangeExtenderDeviceState) td0.b.k(deviceContext, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
    }

    private boolean Z8() {
        AccessPoint accessPoint;
        AccessPoint accessPoint2;
        String strW = l.x().w(this.f21062c);
        return l.x().F(this.f21062c) && !TextUtils.isEmpty(strW) && (((accessPoint = this.f21067i) != null && strW.equals(accessPoint.getSsid())) || ((accessPoint2 = this.f21068k) != null && strW.equals(accessPoint2.getSsid())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b9() {
        e9();
        if (this.f21078z) {
            return;
        }
        if (Z8() && C8()) {
            B8().z();
            return;
        }
        if (C8()) {
            AccessPoint accessPoint = this.f21067i;
            if (accessPoint != null && !TextUtils.isEmpty(accessPoint.getSsid())) {
                B8().i7(this.f21067i.getSsid());
                return;
            }
            AccessPoint accessPoint2 = this.f21068k;
            if (accessPoint2 == null || TextUtils.isEmpty(accessPoint2.getSsid())) {
                B8().z();
            } else {
                B8().i7(this.f21068k.getSsid());
            }
        }
    }

    private void c9() {
        e9();
        if (C8()) {
            B8().V4(this.A, this.f21069o.getSsid(), this.f21070p.getSsid());
            if (X8(this.f21064e) != null) {
                this.f21061b.c().getDiscoveryManager().z(this.f21064e);
            }
        }
    }

    private void d9() {
        this.f21078z = false;
        com.tplink.hellotp.discovery.e eVar = new com.tplink.hellotp.discovery.e();
        eVar.c(true);
        r.a("SmartREQuickSetupPresenter", "onboarding: REConfigProgress start discovery");
        this.f21061b.c().getDiscoveryManager().C(eVar);
        this.B.postDelayed(new d(), 90000L);
    }

    private void e9() {
        if (ve0.c.b().g(this)) {
            ve0.c.b().s(this);
        }
        this.f21061b.c().getDiscoveryManager().D();
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public boolean B0() {
        return this.f21071q;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public AccessPoint E1() {
        return this.f21067i;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public boolean H5() {
        String deviceAlias = this.f21064e.getDeviceAlias();
        r.e("SmartREQuickSetupPresenter", "deviceAlias: " + deviceAlias);
        if (org.apache.commons.lang.b.d(this.f21064e.isBoundToCloud())) {
            return true;
        }
        return (deviceAlias.length() == 0 || deviceAlias.equals("My Wi-Fi Extender+")) ? false : true;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void N2(boolean z11) {
        AccessPoint accessPoint;
        AccessPoint wireless5;
        List<HostAP> list;
        if (Q8("SmartREQuickSetupActivity.TAG_SETUP_WIFI_INFO_FRAGMENT")) {
            AccessPoint wireless24 = this.f21067i;
            if (wireless24 == null) {
                HostAP hostAP = this.f21066g;
                wireless24 = (hostAP == null || !hostAP.hasWireless24()) ? null : this.f21066g.getWireless24();
            }
            AccessPoint wireless52 = this.f21068k;
            if (wireless52 == null) {
                HostAP hostAP2 = this.f21066g;
                wireless52 = (hostAP2 == null || !hostAP2.hasWireless5()) ? null : this.f21066g.getWireless5();
            }
            if (wireless24 != null || wireless52 != null || (list = this.f21073s) == null || list.size() <= 0) {
                accessPoint = wireless24;
                wireless5 = wireless52;
            } else {
                HostAP hostAPW8 = W8(this.f21063d.x(), this.f21063d.y());
                if (hostAPW8 != null) {
                    AccessPoint wireless242 = hostAPW8.getWireless24();
                    wireless5 = hostAPW8.getWireless5();
                    accessPoint = wireless242;
                } else {
                    wireless24 = this.f21073s.get(0).getWireless24();
                    wireless52 = this.f21073s.get(0).getWireless5();
                    accessPoint = wireless24;
                    wireless5 = wireless52;
                }
            }
            if (z11) {
                this.f21072r = false;
            } else {
                this.f21071q = false;
            }
            if (C8()) {
                B8().V3(accessPoint, wireless5, this.f21071q, this.f21072r, z11);
            }
            this.f21076x = null;
        }
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void Q1(boolean z11) {
        this.f21072r = z11;
    }

    public boolean T8(DeviceContext deviceContext) {
        RangeExtenderDeviceState rangeExtenderDeviceStateX8 = X8(deviceContext);
        if (deviceContext.getIPAddress().equals("192.168.0.254")) {
            return false;
        }
        AccessPoint accessPoint = this.f21069o;
        if (accessPoint != null && accessPoint.getBssid() != null && rangeExtenderDeviceStateX8 != null && td0.c.s(rangeExtenderDeviceStateX8.getMac2g()).equals(td0.c.s(this.f21069o.getBssid()))) {
            r.a("SmartREQuickSetupPresenter", "2g mac address matches: " + rangeExtenderDeviceStateX8.getMac2g());
            return true;
        }
        AccessPoint accessPoint2 = this.f21070p;
        if (accessPoint2 == null || accessPoint2.getBssid() == null || rangeExtenderDeviceStateX8 == null || !td0.c.s(rangeExtenderDeviceStateX8.getMac5g()).equals(td0.c.s(this.f21070p.getBssid()))) {
            return false;
        }
        r.a("SmartREQuickSetupPresenter", "5g mac address matches: " + rangeExtenderDeviceStateX8.getMac5g());
        return true;
    }

    public boolean U8(DeviceContext deviceContext) {
        DeviceType deviceTypeFrom;
        if (deviceContext == null || !Utils.O(deviceContext.isLocal(), false) || (deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext)) == null) {
            return false;
        }
        r.a("SmartREQuickSetupPresenter", "found device: " + this.f21078z);
        if (deviceTypeFrom == DeviceType.EXTENDER_SMART_PLUG) {
            r.a("SmartREQuickSetupPresenter", "discovered RE270: ip address " + deviceContext.getIPAddress());
            if (T8(deviceContext)) {
                this.B.removeCallbacks(this.H);
                return true;
            }
        }
        return false;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public boolean V2() {
        return this.f21075w;
    }

    public void V8() {
        LinkieSmartPlug linkieSmartPlug = (LinkieSmartPlug) td0.c.n("IOT.SMARTPLUGSWITCH", this.f21064e.getModel());
        if (linkieSmartPlug == null) {
            return;
        }
        linkieSmartPlug.invoke(td0.c.l(td0.c.i(this.f21063d, this.f21064e), new GetCloudInfoRequest()), new a());
    }

    public HostAP W8(String str, String str2) {
        for (HostAP hostAP : this.f21073s) {
            if (!TextUtils.isEmpty(str) && hostAP.hasWireless24() && str.equals(hostAP.getWireless24().getSsid())) {
                return hostAP;
            }
            if (!TextUtils.isEmpty(str2) && hostAP.hasWireless5() && str2.equals(hostAP.getWireless5().getSsid())) {
                return hostAP;
            }
        }
        return null;
    }

    public void Y8(DeviceContext deviceContext) {
        X8(deviceContext);
        ((DeviceContextImpl) this.f21064e).setIPAddress(deviceContext.getIPAddress());
        RangeExtenderDeviceState rangeExtenderDeviceStateX8 = X8(this.f21064e);
        int i11 = f.f21086c[this.A.ordinal()];
        if (i11 == 1 || i11 == 2) {
            rangeExtenderDeviceStateX8.setSsid2g(this.f21067i.getSsid());
            rangeExtenderDeviceStateX8.setDownlinkSsid2g(this.f21069o.getSsid());
            rangeExtenderDeviceStateX8.setSsid5g(this.f21068k.getSsid());
            rangeExtenderDeviceStateX8.setDownlinkSsid5g(this.f21070p.getSsid());
        } else if (i11 == 3) {
            rangeExtenderDeviceStateX8.setSsid2g(this.f21067i.getSsid());
            rangeExtenderDeviceStateX8.setDownlinkSsid2g(this.f21069o.getSsid());
        } else if (i11 == 4) {
            rangeExtenderDeviceStateX8.setSsid5g(this.f21068k.getSsid());
            rangeExtenderDeviceStateX8.setDownlinkSsid5g(this.f21070p.getSsid());
        }
        c9();
    }

    public void a9() {
        LinkieSmartPlug linkieSmartPlug = (LinkieSmartPlug) td0.c.n("IOT.SMARTPLUGSWITCH", this.f21064e.getModel());
        if (linkieSmartPlug == null) {
            return;
        }
        SetDeviceServerRequest setDeviceServerRequest = new SetDeviceServerRequest();
        setDeviceServerRequest.setDeviceServer(qd0.a.a().c());
        linkieSmartPlug.invoke(td0.c.l(td0.c.i(this.f21063d, this.f21064e), setDeviceServerRequest), new b());
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void d5(boolean z11) {
        this.f21071q = z11;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void f0(AccessPoint accessPoint) {
        this.f21068k = accessPoint;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public DeviceContextImpl getDeviceContext() {
        return (DeviceContextImpl) this.f21064e;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public boolean i6() {
        return this.f21072r;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void j1(Boolean bool) {
        V8();
        if (Utils.O(bool, false)) {
            a9();
        }
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void j7(AccessPoint accessPoint) {
        this.f21067i = accessPoint;
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void k(WirelessBand wirelessBand) {
        this.f21077y = wirelessBand;
        if (Q8("SmartREQuickSetupActivity.TAG_NETWORK_LIST")) {
            if (C8()) {
                B8().M1(HostAP.getNetworksByBand(this.f21073s, wirelessBand), wirelessBand);
            }
            this.f21076x = null;
        }
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void l8(boolean z11) {
        long j11 = this.f21074v + 60000;
        if (z11 || (!z11 && System.currentTimeMillis() > j11)) {
            E8();
            this.f21074v = System.currentTimeMillis();
        }
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public void n3() {
        if (this.f21075w && C8()) {
            B8().U(((TPActivity) B8()).getString(p.scanning_for_networks));
            this.f21076x = "SmartREQuickSetupActivity.TAG_SETUP_WIFI_INFO_FRAGMENT";
        }
    }

    @Override // com.tplink.hellotp.features.setup.smartre.a
    public AccessPoint n8() {
        return this.f21068k;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x020d  */
    @Override // com.tplink.hellotp.features.setup.smartre.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o0(com.tplinkra.iot.devices.common.AccessPoint r8, com.tplinkra.iot.devices.common.AccessPoint r9) {
        /*
            Method dump skipped, instruction units count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupPresenter.o0(com.tplinkra.iot.devices.common.AccessPoint, com.tplinkra.iot.devices.common.AccessPoint):void");
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("SmartREQuickSetupPresenter", "on event: " + pVar.f2164b);
        if (f.f21084a[pVar.f2164b.ordinal()] != 1) {
            return;
        }
        d9();
    }

    public void onEventMainThread(g gVar) {
        r.e("SmartREQuickSetupPresenter", "deviceListChangedEvent: " + gVar.b() + ", " + gVar.a().getDeviceAddress());
        DeviceContext deviceContextA = gVar.a();
        DeviceListEvent deviceListEventB = gVar.b();
        if (gVar.c() == DeviceListType.DISCOVERED) {
            int i11 = f.f21085b[deviceListEventB.ordinal()];
            if ((i11 == 1 || i11 == 2) && U8(deviceContextA)) {
                this.f21078z = true;
                Y8(deviceContextA);
            }
        }
    }
}
