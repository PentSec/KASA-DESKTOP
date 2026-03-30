package jm;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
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
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.rangeextender.impl.ApplyChangesRequest;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import com.tplinkra.iot.devices.rangeextender.impl.SetDownlinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.SetUplinkWiFiInfoRequest;
import com.tplinkra.rangeextender.linkie.LinkieRE;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: SmartREReconfigPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends com.tplink.hellotp.ui.mvp.a<f> implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f80226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f80227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zd0.a f80228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f80229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AccessPoint f80230f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AccessPoint f80231g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<AccessPoint> f80232i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<HostAP> f80233k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AccessPoint f80234o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f80235p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f80236q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Handler f80237r = new Handler();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private WirelessBand f80238s;

    /* JADX INFO: compiled from: SmartREReconfigPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f80239c;

        a(String str) {
            this.f80239c = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            String str;
            g.this.f80235p = false;
            if (iOTResponse != null && iOTResponse.getData() != null) {
                g.this.f80232i = ((ScanWiFiResponse) iOTResponse.getData()).getAccessPoints();
                g gVar = g.this;
                gVar.f80233k = HostAP.getHostAPList(gVar.f80232i);
                g.this.X8();
                if (g.this.f80234o == null && g.this.f80232i != null && g.this.f80232i.size() > 0) {
                    g gVar2 = g.this;
                    gVar2.f80234o = (AccessPoint) gVar2.f80232i.get(0);
                }
                if (g.this.C8() && (str = this.f80239c) != null) {
                    if (str.equals("SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT")) {
                        g.this.B8().he(g.this.f80234o);
                    } else if (this.f80239c.equals("SmartREReconfigActivity.TAG_NETWORK_LIST_FRAGMENT")) {
                        g.this.B8().uf(g.this.f80233k);
                    }
                }
            }
            if (g.this.C8()) {
                g.this.B8().H();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (g.this.C8() && iOTResponse != null) {
                g.this.B8().he(null);
            }
            if (g.this.C8()) {
                g.this.B8().H();
            }
            g.this.f80235p = false;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (g.this.C8() && iOTResponse != null) {
                g.this.B8().he(null);
            }
            if (g.this.C8()) {
                g.this.B8().H();
            }
            g.this.f80235p = false;
        }
    }

    /* JADX INFO: compiled from: SmartREReconfigPresenter.java */
    class b implements Comparator<AccessPoint> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AccessPoint accessPoint, AccessPoint accessPoint2) {
            if (accessPoint == null || accessPoint2 == null) {
                return -1;
            }
            return accessPoint2.getRssi().compareTo(accessPoint.getRssi());
        }
    }

    /* JADX INFO: compiled from: SmartREReconfigPresenter.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.f80236q) {
                return;
            }
            g.this.V8();
        }
    }

    /* JADX INFO: compiled from: SmartREReconfigPresenter.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f80243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f80244b;

        static {
            int[] iArr = new int[DeviceListEvent.values().length];
            f80244b = iArr;
            try {
                iArr[DeviceListEvent.DEVICE_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f80244b[DeviceListEvent.DEVICE_UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[SubTaskEnum.values().length];
            f80243a = iArr2;
            try {
                iArr2[SubTaskEnum.SLEEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public g(i iVar, Context context, DeviceContext deviceContext) {
        this.f80226b = iVar;
        this.f80227c = context;
        this.f80228d = zd0.a.s(context);
        this.f80229e = deviceContext;
    }

    private IOTResponse D8() {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f80229e.getDeviceType(), this.f80229e.getModel());
        ApplyChangesRequest applyChangesRequest = new ApplyChangesRequest();
        applyChangesRequest.setDelay(3000);
        return linkieRE.invoke(td0.c.l(td0.c.i(this.f80228d, this.f80229e), applyChangesRequest));
    }

    private IOTResponse E8(AccessPoint accessPoint) {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f80229e.getDeviceType(), this.f80229e.getModel());
        SetDownlinkWiFiInfoRequest setDownlinkWiFiInfoRequest = new SetDownlinkWiFiInfoRequest();
        accessPoint.setEnabled(Boolean.TRUE);
        setDownlinkWiFiInfoRequest.setBand(com.tplinkra.iot.devices.common.WirelessBand.fromValue(accessPoint.getWirelessBand()));
        setDownlinkWiFiInfoRequest.setAccessPoint(accessPoint);
        setDownlinkWiFiInfoRequest.setApply(Boolean.FALSE);
        return linkieRE.invoke(td0.c.l(td0.c.i(this.f80228d, this.f80229e), setDownlinkWiFiInfoRequest));
    }

    private IOTResponse F8(AccessPoint accessPoint) {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f80229e.getDeviceType(), this.f80229e.getModel());
        SetUplinkWiFiInfoRequest setUplinkWiFiInfoRequest = new SetUplinkWiFiInfoRequest();
        accessPoint.setEnabled(Boolean.TRUE);
        setUplinkWiFiInfoRequest.setAccessPoint(accessPoint);
        setUplinkWiFiInfoRequest.setBand(com.tplinkra.iot.devices.common.WirelessBand.fromValue(accessPoint.getWirelessBand()));
        setUplinkWiFiInfoRequest.setApply(Boolean.FALSE);
        return linkieRE.invoke(td0.c.l(td0.c.i(this.f80228d, this.f80229e), setUplinkWiFiInfoRequest));
    }

    private boolean Q8(String str) {
        if (this.f80235p) {
            if (C8()) {
                B8().U(this.f80227c.getString(p.scanning_for_networks));
            }
            return false;
        }
        List<HostAP> list = this.f80233k;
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
        if (this.f80230f != null) {
            ve0.c.b().n(this);
            this.f80226b.q().l(APInfo.getAPInfo(this.f80230f));
        }
    }

    private boolean T8(DeviceContext deviceContext) {
        WirelessBand wirelessBand;
        RangeExtenderDeviceState rangeExtenderDeviceStateU8 = U8(deviceContext);
        AccessPoint accessPoint = this.f80231g;
        if (accessPoint == null || TextUtils.isEmpty(accessPoint.getBssid()) || rangeExtenderDeviceStateU8 == null || (wirelessBand = this.f80238s) == null) {
            return false;
        }
        if (wirelessBand == WirelessBand.BAND_2G) {
            if (!td0.c.s(rangeExtenderDeviceStateU8.getMac2g()).equals(td0.c.s(this.f80231g.getBssid())) || !org.apache.commons.lang.b.d(deviceContext.isLocal())) {
                return false;
            }
            r.a("SmartREReconfigPresenter", "2g mac address matches: " + rangeExtenderDeviceStateU8.getMac2g());
            return true;
        }
        if (!td0.c.s(rangeExtenderDeviceStateU8.getMac5g()).equals(td0.c.s(this.f80231g.getBssid())) || !org.apache.commons.lang.b.d(deviceContext.isLocal())) {
            return false;
        }
        r.a("SmartREReconfigPresenter", "5g mac address matches: " + rangeExtenderDeviceStateU8.getMac5g());
        return true;
    }

    @Nullable
    private RangeExtenderDeviceState U8(DeviceContext deviceContext) {
        return (RangeExtenderDeviceState) td0.b.k(deviceContext, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V8() {
        r.a("SmartREReconfigPresenter", "RE270 Reconfig: failure");
        this.f80226b.c().getDiscoveryManager().D();
        ve0.c.b().s(this);
        if (C8()) {
            B8().f2();
        }
    }

    private void W8() {
        r.a("SmartREReconfigPresenter", "RE270 Reconfig: success");
        this.f80226b.c().getDiscoveryManager().D();
        ve0.c.b().s(this);
        if (C8()) {
            B8().yb(this.f80231g.getSsid());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X8() {
        Collections.sort(this.f80232i, new b());
    }

    private void Y8() {
        com.tplink.hellotp.discovery.e eVar = new com.tplink.hellotp.discovery.e();
        eVar.c(true);
        this.f80226b.c().getDiscoveryManager().C(eVar);
        this.f80237r.postDelayed(new c(), 90000L);
    }

    @Override // jm.e
    public void E3(AccessPoint accessPoint) {
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(this.f80229e, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        this.f80230f = accessPoint;
        if (accessPoint == null || rangeExtenderDeviceState == null) {
            return;
        }
        this.f80231g = accessPoint.copy();
        WirelessBand wirelessBand = this.f80238s;
        WirelessBand wirelessBand2 = WirelessBand.BAND_2G;
        if (wirelessBand == wirelessBand2) {
            if (rangeExtenderDeviceState.getDownlinkSsid5g().equals(accessPoint.getSsid() + "_EXT")) {
                this.f80231g.setSsid(accessPoint.getSsid() + "_2GEXT");
            } else {
                this.f80231g.setSsid(accessPoint.getSsid() + "_EXT");
            }
        } else {
            if (rangeExtenderDeviceState.getDownlinkSsid2g().equals(accessPoint.getSsid() + "_EXT")) {
                this.f80231g.setSsid(accessPoint.getSsid() + "_5GEXT");
            } else {
                this.f80231g.setSsid(accessPoint.getSsid() + "_EXT");
            }
        }
        if (this.f80238s == wirelessBand2) {
            this.f80231g.setBssid(rangeExtenderDeviceState.getMac2g());
        } else {
            this.f80231g.setBssid(rangeExtenderDeviceState.getMac5g());
        }
        IOTResponse iOTResponseF8 = F8(accessPoint);
        r.a("SmartREReconfigPresenter", "RE270 Reconfig: manual setup wifi set uplink response: " + iOTResponseF8.getMsg());
        boolean zR8 = R8(iOTResponseF8);
        IOTResponse iOTResponseE8 = E8(this.f80231g);
        r.a("SmartREReconfigPresenter", "RE270 Reconfig: manual setup wifi set downlink response: " + iOTResponseE8.getMsg());
        if (!R8(iOTResponseE8)) {
            zR8 = false;
        }
        if (!zR8) {
            V8();
        } else if (R8(D8())) {
            S8();
        } else {
            V8();
        }
    }

    @Override // jm.e
    public void G2(WirelessBand wirelessBand, String str) {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f80229e.getDeviceType(), this.f80229e.getModel());
        if (linkieRE == null) {
            return;
        }
        this.f80238s = wirelessBand;
        ScanWiFiRequest scanWiFiRequest = new ScanWiFiRequest();
        if (this.f80238s == WirelessBand.BAND_2G) {
            scanWiFiRequest.setBand(com.tplinkra.iot.devices.common.WirelessBand.BAND_2G);
        } else {
            scanWiFiRequest.setBand(com.tplinkra.iot.devices.common.WirelessBand.BAND_5G);
        }
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f80228d, this.f80229e), scanWiFiRequest);
        this.f80235p = true;
        linkieRE.invoke(iOTRequestL, new a(str));
    }

    @Override // jm.e
    public DeviceContextImpl getDeviceContext() {
        return (DeviceContextImpl) this.f80229e;
    }

    @Override // jm.e
    public void k(WirelessBand wirelessBand) {
        if (Q8("SmartREQuickSetupActivity.TAG_NETWORK_LIST") && C8()) {
            B8().M1(this.f80233k, wirelessBand);
        }
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("SmartREReconfigPresenter", "on event: " + pVar.f2164b);
        if (d.f80243a[pVar.f2164b.ordinal()] != 1) {
            return;
        }
        Y8();
    }

    public void onEventMainThread(cn.g gVar) {
        r.e("SmartREReconfigPresenter", "deviceListChangedEvent: " + gVar.b() + ", " + gVar.a().getDeviceAddress());
        DeviceContext deviceContextA = gVar.a();
        DeviceListEvent deviceListEventB = gVar.b();
        if (gVar.c() == DeviceListType.DISCOVERED) {
            int i11 = d.f80244b[deviceListEventB.ordinal()];
            if (i11 == 1 || i11 == 2) {
                DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContextA);
                if (Utils.O(deviceContextA.isLocal(), false) && deviceTypeFrom != null && deviceTypeFrom == DeviceType.EXTENDER_SMART_PLUG) {
                    r.a("SmartREReconfigPresenter", "discovered RE270: ip address " + deviceContextA.getIPAddress());
                    if (!T8(deviceContextA) || this.f80236q || U8(deviceContextA) == null) {
                        return;
                    }
                    WirelessBand wirelessBand = this.f80238s;
                    if (wirelessBand == WirelessBand.BAND_2G) {
                        this.f80236q = true;
                        RangeExtenderDeviceState rangeExtenderDeviceStateU8 = U8(this.f80229e);
                        rangeExtenderDeviceStateU8.setSsid2g(this.f80230f.getSsid());
                        rangeExtenderDeviceStateU8.setDownlinkSsid2g(this.f80231g.getSsid());
                        ((DeviceContextImpl) this.f80229e).setIPAddress(deviceContextA.getIPAddress());
                        W8();
                        return;
                    }
                    if (wirelessBand == WirelessBand.BAND_5G) {
                        this.f80236q = true;
                        RangeExtenderDeviceState rangeExtenderDeviceStateU82 = U8(this.f80229e);
                        rangeExtenderDeviceStateU82.setSsid5g(this.f80230f.getSsid());
                        rangeExtenderDeviceStateU82.setDownlinkSsid5g(this.f80231g.getSsid());
                        ((DeviceContextImpl) this.f80229e).setIPAddress(deviceContextA.getIPAddress());
                        W8();
                    }
                }
            }
        }
    }
}
