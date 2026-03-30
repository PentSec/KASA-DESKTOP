package com.tplink.hellotp.features.onboarding.softble;

import an.e;
import an.f;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import com.tplink.hellotp.features.onboarding.softap.SoftAPSetupActivity;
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
public class EnableBLELocationFragment extends TPFragment implements l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    h f19648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f19649g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private xk.a f19650i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19651k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19652o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private g f19653p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f19654q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f19655r = new d();

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.softble.EnableBLELocationFragment$a$a, reason: collision with other inner class name */
        class C0326a extends an.c {
            C0326a() {
            }

            @Override // an.c
            public void a(an.a aVar) {
                f.b(EnableBLELocationFragment.this.getContext());
            }

            @Override // an.c
            public void b(an.b bVar) {
                super.b(bVar);
                EnableBLELocationFragment.this.Cd();
            }

            @Override // an.c
            public void c(e eVar, an.g gVar) {
                if (EnableBLELocationFragment.this.Ed()) {
                    gVar.a();
                } else {
                    gVar.b();
                }
                gVar.b();
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EnableBLELocationFragment.this.f19648f.k()) {
                EnableBLELocationFragment.this.Cd();
            } else {
                f.c("android.permission.ACCESS_FINE_LOCATION").h(EnableBLELocationFragment.this.getActivity()).j(EnableBLELocationFragment.this.getString(p.alert_location_allow_permission_configure_message, "")).k(EnableBLELocationFragment.this.getResources().getString(p.alert_location_allow_permission_title)).g(false).i(new C0326a()).f();
            }
        }
    }

    class b implements g {
        b() {
        }

        @Override // vm.g
        public void Pc() {
            EnableBLELocationFragment.this.f19651k = true;
        }

        @Override // vm.g
        public void Z5() {
            if (EnableBLELocationFragment.this.f19649g != null) {
                EnableBLELocationFragment.this.f19649g.b();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EnableBLELocationFragment.this.f19649g != null) {
                EnableBLELocationFragment.this.f19649g.c0();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f.b(EnableBLELocationFragment.this.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
        if (t.f(getActivity())) {
            this.f19648f.n(getActivity(), this.f19653p, SoftAPSetupActivity.f19579q);
        } else {
            Ld();
        }
    }

    private AlertStyleDialogFragment Dd() {
        if (getFragmentManager() == null) {
            return null;
        }
        return (AlertStyleDialogFragment) getFragmentManager().findFragmentByTag("TAG_REQUEST_LOCATION_SETTINGS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ed() {
        if (getActivity() != null) {
            return !this.f19648f.k() && ActivityCompat.shouldShowRequestPermissionRationale(getActivity(), "android.permission.ACCESS_FINE_LOCATION");
        }
        return true;
    }

    public static EnableBLELocationFragment Gd() {
        return new EnableBLELocationFragment();
    }

    private void Ld() {
        if (getActivity() == null) {
            return;
        }
        AlertStyleDialogFragment alertStyleDialogFragmentDd = Dd();
        if (alertStyleDialogFragmentDd == null) {
            alertStyleDialogFragmentDd = this.f19648f.j(getActivity(), q.AppAlertDialog);
        }
        if (alertStyleDialogFragmentDd.isVisible()) {
            return;
        }
        if (alertStyleDialogFragmentDd.isAdded()) {
            try {
                getActivity().getSupportFragmentManager().beginTransaction().remove(alertStyleDialogFragmentDd).commitNow();
            } catch (IllegalStateException e11) {
                r.b("EnableBLELocationFragment", r.d(e11));
                return;
            }
        }
        alertStyleDialogFragmentDd.sd(getActivity(), "TAG_REQUEST_LOCATION_SETTINGS");
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return "EnableBLELocationFragment";
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19649g = kVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        if (i11 == SoftAPSetupActivity.f19579q) {
            this.f19651k = false;
            if (i12 != -1) {
                if (i12 != 0) {
                    return;
                }
                r.a("EnableBLELocationFragment", "onActivityResult: Location Settings were not changed by the user");
            } else {
                r.a("EnableBLELocationFragment", "onActivityResult: Location Settings are now satisfied");
                k kVar = this.f19649g;
                if (kVar != null) {
                    kVar.b();
                }
            }
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        k kVar = this.f19649g;
        if (kVar == null) {
            return false;
        }
        kVar.c0();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
        this.f19648f = this.f21517a.i().b();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f19648f.k() && this.f19648f.g()) {
            k kVar = this.f19649g;
            if (kVar != null) {
                kVar.b();
                return;
            }
            return;
        }
        if (!this.f19648f.k() || this.f19651k) {
            return;
        }
        Cd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19650i = new xk.a(view);
        this.f19650i = new xk.a(view);
        this.f19650i.d(new b.C0802b().f0(getString(p.wifi_setup_enable_location_title)).c0(getString(p.wifi_setup_enable_location_text_new)).W("svg/softap/enable_location.svg").V(getString(p.button_enable_location)).T(this.f19652o).S(u7.h.ic_arrow_back).R(this.f19654q).E());
    }
}
