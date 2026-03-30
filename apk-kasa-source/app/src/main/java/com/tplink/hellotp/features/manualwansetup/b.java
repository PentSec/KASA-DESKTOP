package com.tplink.hellotp.features.manualwansetup;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.WanConnectionType;
import com.tplinkra.iot.devices.router.impl.CloneWanMacRequest;
import com.tplinkra.iot.devices.router.impl.SetWANConfigRequest;
import com.tplinkra.iot.devices.router.impl.WanCloneMacType;

/* JADX INFO: compiled from: ManualSetupWanRequestBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WanConnectionType f18378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f18381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f18382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f18383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f18384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f18385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f18386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f18387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18388k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f18390m;

    /* JADX INFO: compiled from: ManualSetupWanRequestBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18391a;

        static {
            int[] iArr = new int[WanConnectionType.values().length];
            f18391a = iArr;
            try {
                iArr[WanConnectionType.DHCP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18391a[WanConnectionType.STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18391a[WanConnectionType.PPPOE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18391a[WanConnectionType.L2TP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18391a[WanConnectionType.PPTP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18391a[WanConnectionType.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18391a[WanConnectionType.UNPLUGGED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void F(SetWANConfigRequest setWANConfigRequest) {
        setWANConfigRequest.setIpMode(WanConnectionType.STATIC.getValue());
        setWANConfigRequest.setIpAddress(e());
        setWANConfigRequest.setSubnetMask(n());
        setWANConfigRequest.setGateway(d());
        setWANConfigRequest.setPrimaryDNS(j());
        if (TextUtils.isEmpty(l())) {
            return;
        }
        setWANConfigRequest.setSecondaryDNS(l());
    }

    @Nullable
    private SetWANConfigRequest c() {
        if (p() == null) {
            return null;
        }
        SetWANConfigRequest setWANConfigRequest = new SetWANConfigRequest();
        setWANConfigRequest.setWanType(p().getValue());
        setWANConfigRequest.setIpMode(WanConnectionType.DHCP.getValue());
        return setWANConfigRequest;
    }

    private String d() {
        return this.f18381d;
    }

    @Nullable
    private SetWANConfigRequest f(WanConnectionType wanConnectionType) {
        if (!r()) {
            return null;
        }
        SetWANConfigRequest setWANConfigRequest = new SetWANConfigRequest();
        setWANConfigRequest.setWanType(wanConnectionType.getValue());
        setWANConfigRequest.setServerIP(m());
        setWANConfigRequest.setUsername(o());
        setWANConfigRequest.setPassword(i());
        if (t()) {
            setWANConfigRequest.setIpMode(WanConnectionType.DHCP.getValue());
            return setWANConfigRequest;
        }
        if (!s()) {
            return null;
        }
        F(setWANConfigRequest);
        return setWANConfigRequest;
    }

    @Nullable
    private SetWANConfigRequest h() {
        if (!u()) {
            return null;
        }
        SetWANConfigRequest setWANConfigRequest = new SetWANConfigRequest();
        setWANConfigRequest.setWanType(WanConnectionType.PPPOE.getValue());
        setWANConfigRequest.setUsername(o());
        setWANConfigRequest.setPassword(i());
        if (t()) {
            setWANConfigRequest.setIpMode(WanConnectionType.DHCP.getValue());
            return setWANConfigRequest;
        }
        if (!s()) {
            return null;
        }
        F(setWANConfigRequest);
        return setWANConfigRequest;
    }

    private String j() {
        return this.f18382e;
    }

    @Nullable
    private SetWANConfigRequest k() {
        if (!s()) {
            return null;
        }
        SetWANConfigRequest setWANConfigRequest = new SetWANConfigRequest();
        setWANConfigRequest.setWanType(WanConnectionType.STATIC.getValue());
        F(setWANConfigRequest);
        return setWANConfigRequest;
    }

    private String l() {
        return this.f18383f;
    }

    private String m() {
        return this.f18387j;
    }

    private String n() {
        return this.f18380c;
    }

    private b z(String str) {
        this.f18386i = str;
        return this;
    }

    public b A(String str) {
        this.f18390m = str;
        return this;
    }

    public b B(String str) {
        this.f18385h = str;
        return this;
    }

    public b C(String str) {
        this.f18382e = str;
        return this;
    }

    public b D(String str) {
        this.f18383f = str;
        return this;
    }

    public b E(String str) {
        this.f18387j = str;
        return this;
    }

    public b G(String str) {
        this.f18380c = str;
        return this;
    }

    public b H(boolean z11) {
        this.f18388k = z11;
        return this;
    }

    public b I(String str) {
        this.f18384g = str;
        return this;
    }

    b J(WanConnectionType wanConnectionType) {
        this.f18378a = wanConnectionType;
        if (wanConnectionType == WanConnectionType.STATIC) {
            H(false);
        }
        return this;
    }

    CloneWanMacRequest a() {
        CloneWanMacRequest cloneWanMacRequest = new CloneWanMacRequest();
        if (!q() || TextUtils.isEmpty(this.f18390m)) {
            cloneWanMacRequest.setWanCloneMacType(WanCloneMacType.DEFAULT);
        } else {
            cloneWanMacRequest.setWanCloneMacType(WanCloneMacType.CUSTOM);
            cloneWanMacRequest.setMacToBeCloned(this.f18390m);
        }
        return cloneWanMacRequest;
    }

    @Nullable
    SetWANConfigRequest b() {
        int i11 = a.f18391a[p().ordinal()];
        if (i11 == 1) {
            return c();
        }
        if (i11 == 2) {
            return k();
        }
        if (i11 == 3) {
            return h();
        }
        if (i11 == 4) {
            return f(p());
        }
        if (i11 != 5) {
            return null;
        }
        return f(p());
    }

    public String e() {
        return this.f18379b;
    }

    public String g() {
        return this.f18390m;
    }

    public String i() {
        return this.f18385h;
    }

    public String o() {
        return this.f18384g;
    }

    public WanConnectionType p() {
        return this.f18378a;
    }

    public boolean q() {
        return this.f18389l;
    }

    boolean r() {
        return !TextUtils.isEmpty(m()) && u();
    }

    boolean s() {
        return (TextUtils.isEmpty(e()) || TextUtils.isEmpty(n()) || TextUtils.isEmpty(d()) || TextUtils.isEmpty(j())) ? false : true;
    }

    public boolean t() {
        return this.f18388k;
    }

    boolean u() {
        return (TextUtils.isEmpty(o()) || TextUtils.isEmpty(i())) ? false : true;
    }

    public void v() {
        J(null);
        y(null);
        G(null);
        w(null);
        C(null);
        D(null);
        z(null);
        E(null);
        H(true);
        B(null);
        I(null);
    }

    public b w(String str) {
        this.f18381d = str;
        return this;
    }

    public b x(boolean z11) {
        this.f18389l = z11;
        return this;
    }

    public b y(String str) {
        this.f18379b = str;
        return this;
    }
}
