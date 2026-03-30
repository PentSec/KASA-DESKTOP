package hb;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetPubIPRequest;
import com.tplinkra.iot.devices.camera.impl.GetPubIPResponse;
import com.tplinkra.iot.devices.camera.impl.GetUpnpCommStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetUpnpCommStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetUpnpInfoRequest;
import com.tplinkra.iot.devices.camera.impl.GetUpnpInfoResponse;
import com.tplinkra.iot.devices.camera.impl.GetUpnpStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetUpnpStatusResponse;
import com.tplinkra.iot.devices.camera.impl.SetUpnpCommStatusRequest;
import com.tplinkra.iot.devices.camera.impl.SetUpnpInfoRequest;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.devices.common.UpnpEntry;
import com.tplinkra.iot.devices.common.UpnpStatus;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.HashMap;
import java.util.Map;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: UpnpManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, ib.a> f77155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f77156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zd0.a f77157d;

    /* JADX INFO: compiled from: UpnpManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static o f77159a = new o(null);
    }

    /* synthetic */ o(a aVar) {
        this();
    }

    private UpnpStatus B(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        ib.a aVarQ;
        DeviceContext deviceContextT = t(deviceContext);
        if (deviceContextT == null || deviceContextT.getDeviceId() == null || (aVarQ = q(deviceContextT.getDeviceId())) == null) {
            return null;
        }
        return aVarQ.f(upnpDesc);
    }

    private IOTResponse C(DeviceContext deviceContext) {
        return DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(td0.c.l(td0.c.i(this.f77157d, deviceContext), new GetUpnpStatusRequest()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ UpnpStatus L(DeviceContext deviceContext, UpnpDesc upnpDesc, ib.a aVar) throws Exception {
        UpnpStatus upnpStatusN = n(deviceContext, upnpDesc);
        m0(deviceContext, upnpDesc, upnpStatusN);
        return upnpStatusN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M(Runnable runnable, UpnpStatus upnpStatus) throws Exception {
        if (upnpStatus != UpnpStatus.SUCCESS || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t N(DeviceContext deviceContext) throws Exception {
        IOTResponse iOTResponseW = w(deviceContext);
        if (iOTResponseW == null) {
            return q.L(new Exception("Invalid Respond: null"));
        }
        if (IOTResponseStatus.SUCCESS == iOTResponseW.getStatus()) {
            return q.h0((GetUpnpInfoResponse) iOTResponseW.getData());
        }
        if (iOTResponseW.getException() != null) {
            return q.L(iOTResponseW.getException());
        }
        return q.L(new Exception("errorCode:" + iOTResponseW.getErrorCode() + ", errorMsg:" + iOTResponseW.getMsg()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(DeviceContext deviceContext, GetUpnpInfoResponse getUpnpInfoResponse) throws Exception {
        ib.a aVarQ = q(deviceContext.getDeviceId());
        if (aVarQ == null || aVarQ.h() != getUpnpInfoResponse.isEnabled()) {
            i0(deviceContext, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t P(boolean z11, DeviceContext deviceContext) throws Exception {
        IOTResponse iOTResponseL0 = l0(deviceContext, z11);
        if (iOTResponseL0 == null) {
            return q.L(new Exception("Invalid Respond: null"));
        }
        if (IOTResponseStatus.SUCCESS == iOTResponseL0.getStatus()) {
            return q.h0(Boolean.TRUE);
        }
        if (iOTResponseL0.getException() != null) {
            return q.L(iOTResponseL0.getException());
        }
        return q.L(new Exception("errorCode:" + iOTResponseL0.getErrorCode() + ", errorMsg:" + iOTResponseL0.getMsg()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(DeviceContext deviceContext, boolean z11, Boolean bool) throws Exception {
        ib.a aVarQ = q(deviceContext.getDeviceId());
        if (aVarQ != null && aVarQ.h() && !z11) {
            aVarQ.k(false);
            Z(deviceContext.getDeviceId(), aVarQ);
        }
        i0(deviceContext, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t R(DeviceContext deviceContext) throws Exception {
        IOTResponse iOTResponseU = u(deviceContext);
        if (iOTResponseU == null) {
            return q.L(new Exception("Invalid Respond: null"));
        }
        if (IOTResponseStatus.SUCCESS == iOTResponseU.getStatus()) {
            return q.h0((GetUpnpCommStatusResponse) iOTResponseU.getData());
        }
        if (iOTResponseU.getException() != null) {
            return q.L(iOTResponseU.getException());
        }
        return q.L(new Exception("errorCode:" + iOTResponseU.getErrorCode() + ", errorMsg:" + iOTResponseU.getMsg()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t S(DeviceContext deviceContext) throws Exception {
        IOTResponse iOTResponseV = v(deviceContext);
        if (iOTResponseV == null) {
            return q.L(new Exception("Invalid Respond: null"));
        }
        if (IOTResponseStatus.SUCCESS == iOTResponseV.getStatus()) {
            return q.h0((GetPubIPResponse) iOTResponseV.getData());
        }
        if (iOTResponseV.getException() != null) {
            return q.L(iOTResponseV.getException());
        }
        return q.L(new Exception("errorCode:" + iOTResponseV.getErrorCode() + ", errorMsg:" + iOTResponseV.getMsg()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(DeviceContext deviceContext, Runnable runnable, ib.a aVar) throws Exception {
        Z(deviceContext.getDeviceId(), aVar);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U(Runnable runnable) throws Exception {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t V(DeviceContext deviceContext) throws Exception {
        IOTResponse iOTResponseW = w(deviceContext);
        if (iOTResponseW == null) {
            return q.L(new Exception("Invalid Respond: null"));
        }
        if (IOTResponseStatus.SUCCESS == iOTResponseW.getStatus()) {
            return q.h0((GetUpnpInfoResponse) iOTResponseW.getData());
        }
        if (iOTResponseW.getException() != null) {
            return q.L(iOTResponseW.getException());
        }
        return q.L(new Exception("errorCode:" + iOTResponseW.getErrorCode() + ", errorMsg:" + iOTResponseW.getMsg()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t W(DeviceContext deviceContext) throws Exception {
        IOTResponse iOTResponseC = C(deviceContext);
        if (iOTResponseC == null) {
            return q.L(new Exception("Invalid Respond: null"));
        }
        if (IOTResponseStatus.SUCCESS == iOTResponseC.getStatus()) {
            return q.h0((GetUpnpStatusResponse) iOTResponseC.getData());
        }
        if (iOTResponseC.getException() != null) {
            return q.L(iOTResponseC.getException());
        }
        return q.L(new Exception("errorCode:" + iOTResponseC.getErrorCode() + ", errorMsg:" + iOTResponseC.getMsg()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ib.a Y(GetUpnpInfoResponse getUpnpInfoResponse, GetUpnpStatusResponse getUpnpStatusResponse, GetPubIPResponse getPubIPResponse, GetUpnpCommStatusResponse getUpnpCommStatusResponse) {
        ib.a aVar = new ib.a();
        if (getUpnpInfoResponse != null) {
            aVar.k(getUpnpInfoResponse.isEnabled());
        }
        if (getUpnpCommStatusResponse != null) {
            aVar.j(getUpnpCommStatusResponse.getCommStatusList());
        }
        if (getUpnpStatusResponse != null) {
            aVar.l(getUpnpStatusResponse.getEntryList());
        }
        if (getPubIPResponse != null) {
            aVar.m(getPubIPResponse.getIp());
        }
        return aVar;
    }

    private void Z(String str, ib.a aVar) {
        synchronized (this.f77156c) {
            this.f77155b.put(str, aVar);
        }
    }

    private void a0(String str) {
        synchronized (this.f77156c) {
            this.f77155b.remove(str);
        }
    }

    private q<ib.a> d0(DeviceContext deviceContext) {
        return q.o1(h0(deviceContext), j0(deviceContext), g0(deviceContext), f0(deviceContext), new df0.i() { // from class: hb.i
            @Override // df0.i
            public final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
                return this.f77143a.Y((GetUpnpInfoResponse) obj, (GetUpnpStatusResponse) obj2, (GetPubIPResponse) obj3, (GetUpnpCommStatusResponse) obj4);
            }
        }).R0(jf0.a.c());
    }

    private q<GetUpnpCommStatusResponse> f0(DeviceContext deviceContext) {
        return q.h0(deviceContext).P(new df0.l() { // from class: hb.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f77137a.R((DeviceContext) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    private q<GetPubIPResponse> g0(DeviceContext deviceContext) {
        return q.h0(deviceContext).P(new df0.l() { // from class: hb.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f77136a.S((DeviceContext) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    private void i0(final DeviceContext deviceContext, final Runnable runnable, final Runnable runnable2) {
        d0(deviceContext).G(new df0.g() { // from class: hb.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77149a.T(deviceContext, runnable, (ib.a) obj);
            }
        }).A(new df0.a() { // from class: hb.m
            @Override // df0.a
            public final void run() throws Exception {
                o.U(runnable2);
            }
        }).L0();
    }

    private q<GetUpnpStatusResponse> j0(DeviceContext deviceContext) {
        return q.h0(deviceContext).P(new df0.l() { // from class: hb.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f77138a.W((DeviceContext) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    private void k0(DeviceContext deviceContext, UpnpDesc upnpDesc, UpnpStatus upnpStatus) {
        IOTContext iOTContextI = td0.c.i(this.f77157d, deviceContext);
        SetUpnpCommStatusRequest setUpnpCommStatusRequest = new SetUpnpCommStatusRequest();
        if (upnpStatus == null) {
            upnpStatus = UpnpStatus.UNKNOWN;
        }
        setUpnpCommStatusRequest.setStatus(upnpStatus);
        setUpnpCommStatusRequest.setDesc(upnpDesc);
        setUpnpCommStatusRequest.setTimestamp(System.currentTimeMillis() / 1000);
        DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(td0.c.l(iOTContextI, setUpnpCommStatusRequest), new a());
    }

    private IOTResponse l0(DeviceContext deviceContext, boolean z11) {
        IOTContext iOTContextI = td0.c.i(this.f77157d, deviceContext);
        SetUpnpInfoRequest setUpnpInfoRequest = new SetUpnpInfoRequest();
        setUpnpInfoRequest.setEnabled(z11);
        setUpnpInfoRequest.setMode(CurrentSmartMode.AUTO_MODE);
        return DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(td0.c.l(iOTContextI, setUpnpInfoRequest));
    }

    private UpnpStatus n(DeviceContext deviceContext, UpnpDesc upnpDesc) throws Throwable {
        String strY = y(deviceContext);
        int iA = A(deviceContext, s(upnpDesc));
        com.tplink.common.j.a(this.f77154a, "ip " + strY + " ---------port " + iA);
        if (TextUtils.isEmpty(strY) || iA < 0) {
            return UpnpStatus.UNKNOWN;
        }
        UpnpStatus upnpStatusO0 = o0(SSLClient.HTTP_PREFIX + strY + SSLClient.COLON + iA);
        String str = this.f77154a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("is connection success ");
        sb2.append(upnpStatusO0);
        com.tplink.common.j.a(str, sb2.toString());
        return upnpStatusO0;
    }

    private void n0(DeviceContext deviceContext, UpnpDesc upnpDesc, UpnpStatus upnpStatus) {
        if (deviceContext == null || deviceContext.getDeviceId() == null) {
            return;
        }
        ib.a aVarQ = q(deviceContext.getDeviceId());
        if (aVarQ != null) {
            aVarQ.n(upnpDesc, upnpStatus);
        }
        Z(deviceContext.getDeviceId(), aVarQ);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.tplinkra.iot.devices.common.UpnpStatus o0(java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            java.net.URLConnection r6 = r1.openConnection()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            java.net.HttpURLConnection r6 = (java.net.HttpURLConnection) r6     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            java.lang.String r0 = "POST"
            r6.setRequestMethod(r0)     // Catch: java.lang.Exception -> L24 java.lang.Throwable -> L4f
            r0 = 30000(0x7530, float:4.2039E-41)
            r6.setConnectTimeout(r0)     // Catch: java.lang.Exception -> L24 java.lang.Throwable -> L4f
            r0 = 15000(0x3a98, float:2.102E-41)
            r6.setReadTimeout(r0)     // Catch: java.lang.Exception -> L24 java.lang.Throwable -> L4f
            r6.connect()     // Catch: java.lang.Exception -> L24 java.lang.Throwable -> L4f
            com.tplinkra.iot.devices.common.UpnpStatus r0 = com.tplinkra.iot.devices.common.UpnpStatus.SUCCESS     // Catch: java.lang.Exception -> L24 java.lang.Throwable -> L4f
        L20:
            r6.disconnect()
            goto L4e
        L24:
            r0 = move-exception
            goto L2f
        L26:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L50
        L2b:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
        L2f:
            java.lang.String r1 = r5.f77154a     // Catch: java.lang.Throwable -> L4f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r2.<init>()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = "is connection Exception "
            r2.append(r3)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L4f
            r2.append(r0)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L4f
            com.tplink.common.j.a(r1, r0)     // Catch: java.lang.Throwable -> L4f
            com.tplinkra.iot.devices.common.UpnpStatus r0 = com.tplinkra.iot.devices.common.UpnpStatus.FAILED     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L4e
            goto L20
        L4e:
            return r0
        L4f:
            r0 = move-exception
        L50:
            if (r6 == 0) goto L55
            r6.disconnect()
        L55:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: hb.o.o0(java.lang.String):com.tplinkra.iot.devices.common.UpnpStatus");
    }

    private ib.a q(String str) {
        ib.a aVar;
        synchronized (this.f77156c) {
            aVar = this.f77155b.get(str);
        }
        return aVar;
    }

    public static o r() {
        return b.f77159a;
    }

    private int s(UpnpDesc upnpDesc) {
        if (UpnpDesc.VOD == upnpDesc) {
            return 17443;
        }
        return UpnpDesc.SPEAKER == upnpDesc ? 18443 : 19443;
    }

    private DeviceContext t(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        return DeviceFactory.isClassBChildDevice(deviceContext) ? deviceContext.getParentDeviceContext() : deviceContext;
    }

    private IOTResponse u(DeviceContext deviceContext) {
        return DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(td0.c.l(td0.c.i(this.f77157d, deviceContext), new GetUpnpCommStatusRequest()));
    }

    private IOTResponse v(DeviceContext deviceContext) {
        return DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(td0.c.l(td0.c.i(this.f77157d, deviceContext), new GetPubIPRequest()));
    }

    private IOTResponse w(DeviceContext deviceContext) {
        return DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(td0.c.l(td0.c.i(this.f77157d, deviceContext), new GetUpnpInfoRequest()));
    }

    private q<ib.a> x(DeviceContext deviceContext) {
        ib.a aVarQ = q(deviceContext.getDeviceId());
        return aVarQ != null ? q.h0(aVarQ) : d0(deviceContext);
    }

    public int A(DeviceContext deviceContext, int i11) {
        ib.a aVarQ;
        UpnpEntry upnpEntryE;
        DeviceContext deviceContextT = t(deviceContext);
        if (deviceContextT == null || deviceContextT.getDeviceId() == null || (aVarQ = q(deviceContextT.getDeviceId())) == null || (upnpEntryE = aVarQ.e(i11)) == null) {
            return -1;
        }
        return upnpEntryE.getExtPort();
    }

    public long D(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        ib.a aVarQ;
        DeviceContext deviceContextT = t(deviceContext);
        if (deviceContextT == null || deviceContextT.getDeviceId() == null || (aVarQ = q(deviceContextT.getDeviceId())) == null) {
            return 0L;
        }
        return aVarQ.d(upnpDesc);
    }

    public void E(zd0.a aVar) {
        this.f77157d = aVar;
    }

    public boolean F(DeviceContext deviceContext) {
        ib.a aVarQ;
        DeviceContext deviceContextT = t(deviceContext);
        return deviceContextT != null && deviceContextT.getDeviceId() != null && (aVarQ = q(deviceContextT.getDeviceId())) != null && aVarQ.h() && aVarQ.g() && aVarQ.i();
    }

    public boolean G(DeviceContext deviceContext) {
        ib.a aVarQ;
        DeviceContext deviceContextT = t(deviceContext);
        return (deviceContextT == null || deviceContextT.getDeviceId() == null || (aVarQ = q(deviceContextT.getDeviceId())) == null || aVarQ.c() == null || "null".equalsIgnoreCase(aVarQ.c()) || aVarQ.b().isEmpty() || aVarQ.a().isEmpty()) ? false : true;
    }

    public boolean H(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        return UpnpStatus.FAILED == B(t(deviceContext), upnpDesc);
    }

    public boolean I(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        return UpnpStatus.SUCCESS == B(t(deviceContext), upnpDesc);
    }

    public boolean J(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        return UpnpStatus.UNKNOWN == B(t(deviceContext), upnpDesc);
    }

    public boolean K(DeviceContext deviceContext) {
        return I(deviceContext, UpnpDesc.VOD);
    }

    public boolean X(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        DeviceContext deviceContextT = t(deviceContext);
        if (deviceContextT == null || deviceContextT.getDeviceId() == null || deviceContextT.getDeviceNewFeature() == null || !org.apache.commons.lang.b.d(deviceContextT.getDeviceNewFeature().getSupportUpnp())) {
            return false;
        }
        if (q(deviceContextT.getDeviceId()) == null) {
            return true;
        }
        return F(deviceContextT) || J(deviceContextT, upnpDesc);
    }

    public void b0(String str) {
        a0(str);
    }

    public q<GetUpnpInfoResponse> c0(final DeviceContext deviceContext) {
        return q.h0(deviceContext).P(new df0.l() { // from class: hb.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f77140a.N((DeviceContext) obj);
            }
        }).G(new df0.g() { // from class: hb.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77141a.O(deviceContext, (GetUpnpInfoResponse) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public q<Boolean> e0(final DeviceContext deviceContext, final boolean z11) {
        return q.h0(deviceContext).P(new df0.l() { // from class: hb.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f77144a.P(z11, (DeviceContext) obj);
            }
        }).G(new df0.g() { // from class: hb.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77146a.Q(deviceContext, z11, (Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public q<GetUpnpInfoResponse> h0(DeviceContext deviceContext) {
        return q.h0(deviceContext).P(new df0.l() { // from class: hb.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f77153a.V((DeviceContext) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public void m0(DeviceContext deviceContext, UpnpDesc upnpDesc, UpnpStatus upnpStatus) {
        DeviceContext deviceContextT = t(deviceContext);
        UpnpStatus upnpStatusB = B(deviceContextT, upnpDesc);
        if (UpnpStatus.SUCCESS == upnpStatus) {
            k0(deviceContextT, upnpDesc, upnpStatus);
            n0(deviceContextT, upnpDesc, upnpStatus);
            return;
        }
        UpnpStatus upnpStatus2 = UpnpStatus.UNKNOWN;
        if (upnpStatus2 != upnpStatusB) {
            n0(deviceContextT, upnpDesc, upnpStatus2);
            return;
        }
        UpnpStatus upnpStatus3 = UpnpStatus.FAILED;
        k0(deviceContextT, upnpDesc, upnpStatus3);
        n0(deviceContextT, upnpDesc, upnpStatus3);
    }

    public UpnpStatus o(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        return n(t(deviceContext), upnpDesc);
    }

    public void p(final DeviceContext deviceContext, final UpnpDesc upnpDesc, final Runnable runnable) {
        x(deviceContext).o0(jf0.a.c()).i0(new df0.l() { // from class: hb.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f77133a.L(deviceContext, upnpDesc, (ib.a) obj);
            }
        }).R0(jf0.a.c()).M0(new df0.g() { // from class: hb.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                o.M(runnable, (UpnpStatus) obj);
            }
        });
    }

    public String y(DeviceContext deviceContext) {
        ib.a aVarQ;
        DeviceContext deviceContextT = t(deviceContext);
        return (deviceContextT == null || deviceContextT.getDeviceId() == null || (aVarQ = q(deviceContextT.getDeviceId())) == null || TextUtils.isEmpty(aVarQ.c()) || "null".equals(aVarQ.c())) ? "" : aVarQ.c();
    }

    public void z(DeviceContext deviceContext, Runnable runnable, Runnable runnable2) {
        i0(t(deviceContext), runnable, runnable2);
    }

    private o() {
        this.f77154a = o.class.getSimpleName();
        this.f77155b = new HashMap();
        this.f77156c = new Object();
    }

    /* JADX INFO: compiled from: UpnpManager.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
        }
    }
}
