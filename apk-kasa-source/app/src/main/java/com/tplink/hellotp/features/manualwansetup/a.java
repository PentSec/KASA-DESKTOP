package com.tplink.hellotp.features.manualwansetup;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.manualwansetup.clonemac.ManualWanSetupCloneMacFragment;
import com.tplink.hellotp.features.manualwansetup.pppoe.ManualWanSetupPPPoE;
import com.tplink.hellotp.features.manualwansetup.pptpandl2dp.ManualWanSetupPPTPAndL2DP;
import com.tplink.hellotp.features.manualwansetup.staticip.StaticIPInputFragment;
import com.tplink.hellotp.model.WanConnectionType;

/* JADX INFO: compiled from: ManualSetupPageNavigator.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.tplink.hellotp.features.manualwansetup.b f18373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FragmentManager f18374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f18376d;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.manualwansetup.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ManualSetupPageNavigator.java */
    static /* synthetic */ class C0315a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18377a;

        static {
            int[] iArr = new int[WanConnectionType.values().length];
            f18377a = iArr;
            try {
                iArr[WanConnectionType.DHCP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18377a[WanConnectionType.STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18377a[WanConnectionType.PPPOE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18377a[WanConnectionType.L2TP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18377a[WanConnectionType.PPTP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18377a[WanConnectionType.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18377a[WanConnectionType.UNPLUGGED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: ManualSetupPageNavigator.java */
    public interface b {
        void T1();

        void j();
    }

    public a(com.tplink.hellotp.features.manualwansetup.b bVar, FragmentManager fragmentManager, int i11, b bVar2) {
        this.f18373a = bVar;
        this.f18374b = fragmentManager;
        this.f18375c = i11;
        this.f18376d = bVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private Pair<Fragment, String> a(Fragment fragment) {
        if (fragment == 0 || !(fragment instanceof ci.a)) {
            return null;
        }
        ci.a aVar = (ci.a) fragment;
        aVar.oa(new ci.c(this.f18373a, this.f18376d));
        return new Pair<>(fragment, aVar.f());
    }

    @Nullable
    private Fragment b() {
        if (h()) {
            return null;
        }
        return new ManualWanSetupCloneMacFragment();
    }

    @Nullable
    private Fragment c() {
        if (!this.f18373a.r()) {
            return new ManualWanSetupPPTPAndL2DP();
        }
        if (!m()) {
            return new StaticIPInputFragment();
        }
        if (h()) {
            return null;
        }
        return new ManualWanSetupCloneMacFragment();
    }

    @Nullable
    private Fragment d() {
        if (!this.f18373a.u()) {
            return new ManualWanSetupPPPoE();
        }
        if (!m()) {
            return new StaticIPInputFragment();
        }
        if (h()) {
            return null;
        }
        return new ManualWanSetupCloneMacFragment();
    }

    @Nullable
    private Pair<Fragment, String> e() {
        int i11 = C0315a.f18377a[this.f18373a.p().ordinal()];
        return a(i11 != 1 ? i11 != 2 ? i11 != 3 ? (i11 == 4 || i11 == 5) ? c() : null : d() : f() : b());
    }

    @Nullable
    private Fragment f() {
        if (!m()) {
            return new StaticIPInputFragment();
        }
        if (h()) {
            return null;
        }
        return new ManualWanSetupCloneMacFragment();
    }

    private boolean g(WanConnectionType wanConnectionType) {
        int i11 = C0315a.f18377a[wanConnectionType.ordinal()];
        if (i11 == 1) {
            return !i();
        }
        if (i11 == 2) {
            return !n();
        }
        if (i11 == 3) {
            return !l();
        }
        if (i11 == 4) {
            return !k();
        }
        if (i11 != 5) {
            return false;
        }
        return !k();
    }

    private boolean h() {
        return (this.f18373a.q() && TextUtils.isEmpty(this.f18373a.g())) ? false : true;
    }

    private boolean i() {
        return h();
    }

    private boolean j() {
        return this.f18374b.getBackStackEntryCount() > 0;
    }

    private boolean k() {
        return this.f18373a.r() && m() && h();
    }

    private boolean l() {
        return this.f18373a.u() && h();
    }

    private boolean m() {
        return this.f18373a.t() || this.f18373a.s();
    }

    private boolean n() {
        return m() && h();
    }

    public boolean o() {
        if (!j()) {
            return true;
        }
        this.f18374b.popBackStackImmediate();
        return this.f18374b.getBackStackEntryCount() < 1;
    }

    public boolean p() {
        Fragment fragment;
        if (this.f18374b.findFragmentById(this.f18375c) != null) {
            if (!g(this.f18373a.p())) {
                return true;
            }
            Pair<Fragment, String> pairE = e();
            if (pairE != null && (fragment = pairE.first) != null) {
                if (fragment.isAdded()) {
                    this.f18374b.beginTransaction().show(pairE.first).commit();
                } else {
                    this.f18374b.beginTransaction().add(this.f18375c, pairE.first, pairE.second).addToBackStack(pairE.second).commit();
                }
            }
        }
        return false;
    }
}
