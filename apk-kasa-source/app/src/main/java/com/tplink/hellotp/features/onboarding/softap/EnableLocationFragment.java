package com.tplink.hellotp.features.onboarding.softap;

import an.f;
import an.i;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.softap.EnableLocationLearnMoreFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.t;
import sk.k;
import sk.l;
import u7.j;
import u7.p;
import u7.q;
import vm.g;
import vm.h;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class EnableLocationFragment extends TPFragment implements l {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f19535w = "EnableLocationFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    h f19536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f19537g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private xk.a f19538i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19539k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19540o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19541p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f19542q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f19543r = new d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f19544s = new View.OnClickListener() { // from class: sk.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f89094a.Ld(view);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f19545v = new e();

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.softap.EnableLocationFragment$a$a, reason: collision with other inner class name */
        class C0323a extends an.c {
            C0323a() {
            }

            @Override // an.c
            public void a(an.a aVar) {
                if (EnableLocationFragment.this.f19537g != null) {
                    EnableLocationFragment.this.f19537g.g();
                }
            }

            @Override // an.c
            public void b(an.b bVar) {
                super.b(bVar);
                EnableLocationFragment.this.Dd();
            }

            @Override // an.c
            public void c(an.e eVar, an.g gVar) {
                if (EnableLocationFragment.this.Gd()) {
                    gVar.a();
                } else {
                    gVar.b();
                }
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EnableLocationFragment.this.f19536f.k()) {
                EnableLocationFragment.this.Dd();
            } else {
                f.c("android.permission.ACCESS_FINE_LOCATION").h(EnableLocationFragment.this.getActivity()).j(EnableLocationFragment.this.getString(p.alert_location_allow_permission_configure_message, "")).k(EnableLocationFragment.this.getResources().getString(p.alert_location_allow_permission_title)).g(false).i(new C0323a()).f();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EnableLocationFragment.this.f19537g != null) {
                EnableLocationLearnMoreFragment.Companion companion = EnableLocationLearnMoreFragment.INSTANCE;
                companion.b().show(EnableLocationFragment.this.getChildFragmentManager(), companion.a());
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EnableLocationFragment.this.f19537g != null) {
                EnableLocationFragment.this.f19537g.c0();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EnableLocationFragment.this.getActivity() != null) {
                f.b(EnableLocationFragment.this.getActivity());
            }
        }
    }

    class e implements g {
        e() {
        }

        @Override // vm.g
        public void Pc() {
            EnableLocationFragment.this.f19539k = true;
        }

        @Override // vm.g
        public void Z5() {
            if (EnableLocationFragment.this.f19537g != null) {
                EnableLocationFragment.this.f19537g.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dd() {
        if (t.f(getActivity())) {
            this.f19536f.n(getActivity(), this.f19545v, SoftAPSetupActivity.f19579q);
        } else {
            Sd();
        }
    }

    private AlertStyleDialogFragment Ed() {
        if (getFragmentManager() == null) {
            return null;
        }
        return (AlertStyleDialogFragment) getFragmentManager().findFragmentByTag("TAG_REQUEST_LOCATION_SETTINGS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Gd() {
        return i.q(getActivity(), "android.permission.ACCESS_FINE_LOCATION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld(View view) {
        zd0.a.r().J0(true);
        k kVar = this.f19537g;
        if (kVar != null) {
            kVar.g();
        }
    }

    public static EnableLocationFragment Od() {
        return new EnableLocationFragment();
    }

    private void Sd() {
        if (getActivity() == null) {
            return;
        }
        AlertStyleDialogFragment alertStyleDialogFragmentEd = Ed();
        if (alertStyleDialogFragmentEd == null) {
            alertStyleDialogFragmentEd = this.f19536f.j(getActivity(), q.AppAlertDialog);
        }
        if (alertStyleDialogFragmentEd.isVisible()) {
            return;
        }
        if (alertStyleDialogFragmentEd.isAdded()) {
            try {
                getActivity().getSupportFragmentManager().beginTransaction().remove(alertStyleDialogFragmentEd).commitNow();
            } catch (IllegalStateException e11) {
                r.b(f19535w, r.d(e11));
                return;
            }
        }
        alertStyleDialogFragmentEd.sd(getActivity(), "TAG_REQUEST_LOCATION_SETTINGS");
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return f19535w;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19537g = kVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == SoftAPSetupActivity.f19579q) {
            this.f19539k = false;
            if (i12 != -1) {
                if (i12 != 0) {
                    return;
                }
                r.a(f19535w, "onActivityResult: Location Settings were not changed by the user");
            } else {
                r.a(f19535w, "onActivityResult: Location Settings are now satisfied");
                k kVar = this.f19537g;
                if (kVar != null) {
                    kVar.b();
                }
            }
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        k kVar = this.f19537g;
        if (kVar == null) {
            return false;
        }
        kVar.c0();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_svg_template_menu, viewGroup, false);
        this.f19536f = this.f21517a.i().b();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f19536f.k() && this.f19536f.g()) {
            k kVar = this.f19537g;
            if (kVar != null) {
                kVar.b();
                return;
            }
            return;
        }
        if (!this.f19536f.k() || this.f19539k) {
            return;
        }
        Dd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19538i = new xk.a(view);
        this.f19538i.d(new b.C0802b().f0(getString(p.wifi_setup_enable_location_title)).c0(getString(p.ob_enable_location_message)).W("svg/softap/enable_location.svg").V(getString(p.button_allow)).T(this.f19540o).L(getString(p.button_learn_more)).J(this.f19541p).S(u7.h.ic_arrow_back).R(this.f19542q).P(getString(p.button_skip)).Q(this.f19544s).E());
    }
}
