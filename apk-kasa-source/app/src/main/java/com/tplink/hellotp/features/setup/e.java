package com.tplink.hellotp.features.setup;

import android.content.Context;
import android.os.Handler;
import cn.p;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.APInfo;
import java.util.List;
import x7.f;
import x7.i;
import x7.l;

/* JADX INFO: compiled from: SoftAPSetupPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.setup.d> implements com.tplink.hellotp.features.setup.c, f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceType f20622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f20623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f20624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private APInfo f20625f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f20629o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f20630p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f20631q = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f20626g = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f20627i = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Runnable f20628k = new b();

    /* JADX INFO: compiled from: SoftAPSetupPresenter.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.C8()) {
                e.this.J8();
                if (e.this.C8()) {
                    r.a("SoftAPSetupPresenter", "showOnboardingError: from mWifiScanTimeoutRunnable");
                    e.this.B8().S2();
                }
            }
        }
    }

    /* JADX INFO: compiled from: SoftAPSetupPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.J8();
            if (e.this.C8()) {
                r.a("SoftAPSetupPresenter", "showOnboardingError: from mWifiScanTimeoutRunnable");
                e.this.B8().S2();
            }
        }
    }

    /* JADX INFO: compiled from: SoftAPSetupPresenter.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f20624e.q().i(TaskEnum.CONNECT_TO_NEW_HOST, SubTaskEnum.DISCOVER_APP_WIFI_HOST, "");
        }
    }

    /* JADX INFO: compiled from: SoftAPSetupPresenter.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20636b;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f20636b = iArr;
            try {
                iArr[DeviceType.SMART_ROUTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[SubTaskEnum.values().length];
            f20635a = iArr2;
            try {
                iArr2[SubTaskEnum.DISCOVER_APP_WIFI_HOST.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public e(DeviceType deviceType, String str, Context context, i iVar) {
        this.f20622c = deviceType;
        this.f20621b = str;
        this.f20623d = context;
        this.f20624e = iVar;
    }

    private void F8(boolean z11) {
        r.a("SoftAPSetupPresenter", "checkWifiConnection - isConnected: " + z11);
        if (z11) {
            H8();
        } else if (d.f20636b[this.f20622c.ordinal()] != 1) {
            I8();
        } else {
            H8();
        }
    }

    private void G8() {
        List<APInfo> listC = this.f20624e.c().C(this.f20622c, this.f20621b);
        if (listC.size() <= 0) {
            r.a("SoftAPSetupPresenter", "chooseANewSP: no SP found");
            J8();
            return;
        }
        if (listC.size() == 1) {
            r.a("SoftAPSetupPresenter", "chooseANewSP: 1 SP found");
            this.f20626g.removeCallbacks(this.f20628k);
            if (C8()) {
                B8().H();
            }
            v2(listC.get(0));
            return;
        }
        r.a("SoftAPSetupPresenter", "chooseANewSP: >1 SP found");
        this.f20626g.removeCallbacks(this.f20628k);
        if (C8()) {
            B8().H();
        }
        if (this.f20629o) {
            return;
        }
        this.f20629o = true;
        if (this.f20622c == DeviceType.SMART_SWITCH && this.f20621b.equalsIgnoreCase(DeviceRegistry.SmartPlug.HS210)) {
            v2(listC.get(0));
        } else if (C8()) {
            B8().Q9();
        }
    }

    private void H8() {
        l.x().S(this);
        if (C8()) {
            B8().G5();
        }
    }

    private void I8() {
        l.x().g(this);
        if (C8()) {
            B8().Ug();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8() {
        this.f20630p = false;
        this.f20631q = false;
    }

    @Override // com.tplink.hellotp.features.setup.c
    public APInfo K2() {
        return this.f20625f;
    }

    @Override // com.tplink.hellotp.features.setup.c
    public void a() {
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.features.setup.c
    public void b() {
        ve0.c.b().s(this);
        this.f20626g.removeCallbacks(this.f20627i);
        this.f20626g.removeCallbacks(this.f20628k);
    }

    @Override // com.tplink.hellotp.features.setup.c
    public void c2() {
        boolean zF = l.x().F(this.f20623d);
        if (!zF) {
            if (C8()) {
                B8().H();
            }
            J8();
            F8(zF);
            return;
        }
        l.x().S(this);
        if (C8() && this.f20631q) {
            B8().H();
            G8();
        } else if (this.f20630p) {
            s5();
        } else {
            if (!C8() || this.f20622c == DeviceType.SMART_ROUTER) {
                return;
            }
            B8().G5();
        }
    }

    @Override // com.tplink.hellotp.features.setup.c
    public void o1() {
        J8();
        this.f20626g.removeCallbacks(this.f20627i);
        if (C8()) {
            B8().G5();
        }
    }

    public void onEventMainThread(p pVar) {
        SubTaskEnum subTaskEnum = pVar.f2164b;
        r.a("SoftAPSetupPresenter", "onEventMainThread: " + subTaskEnum);
        if (d.f20635a[subTaskEnum.ordinal()] != 1) {
            return;
        }
        this.f20631q = true;
        G8();
    }

    @Override // com.tplink.hellotp.features.setup.c
    public void s5() {
        if (C8()) {
            B8().t();
        }
        this.f20629o = false;
        this.f20631q = false;
        this.f20630p = true;
        this.f20626g.postDelayed(this.f20628k, cn.f.f2108s.intValue());
        this.f20626g.postDelayed(new c(), 2000L);
    }

    @Override // com.tplink.hellotp.features.setup.c
    public void v2(APInfo aPInfo) {
        this.f20625f = aPInfo;
        J8();
        this.f20626g.removeCallbacks(this.f20627i);
        this.f20626g.postDelayed(this.f20627i, cn.f.f2103n.intValue());
        this.f20624e.q().l(aPInfo);
        if (C8()) {
            B8().M0(false);
        }
    }

    @Override // x7.f
    public void y3(String str) {
        r.a("SoftAPSetupPresenter", "onWifiStatusChanged: " + str);
        if (str.equals("Connected") || str.equals("Disconnected")) {
            F8(l.x().F(this.f20623d));
        }
    }

    @Override // x7.f
    public void Rf(String str) {
    }
}
