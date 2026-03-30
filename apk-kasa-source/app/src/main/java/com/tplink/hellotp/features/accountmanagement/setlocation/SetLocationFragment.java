package com.tplink.hellotp.features.accountmanagement.setlocation;

import an.e;
import an.f;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.t;
import u7.j;
import u7.p;
import vm.g;
import vm.h;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SetLocationFragment extends AbstractMvpFragment<g9.b, g9.a> implements g9.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f11484r = pn.a.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ActionDialogFragment f11485i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    h f11486k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f11487o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private g f11488p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    View.OnClickListener f11489q = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetLocationFragment.this.u0();
        }
    }

    class b implements View.OnClickListener {

        class a extends an.c {
            a() {
            }

            @Override // an.c
            public void b(an.b bVar) {
                super.b(bVar);
                if (SetLocationFragment.this.f11486k.l()) {
                    ((g9.a) ((AbstractMvpFragment) SetLocationFragment.this).f22611g).i7();
                } else {
                    SetLocationFragment.this.de();
                }
            }

            @Override // an.c
            public void c(e eVar, an.g gVar) {
                super.c(eVar, gVar);
                gVar.b();
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!SetLocationFragment.this.f11486k.k()) {
                f.c("android.permission.ACCESS_FINE_LOCATION").h(SetLocationFragment.this.getActivity()).g(false).j(SetLocationFragment.this.getResources().getString(p.location_required_text_sunset_sunrise)).k(SetLocationFragment.this.getResources().getString(p.alert_location_allow_permission_title)).i(new a()).f();
            } else if (SetLocationFragment.this.f11486k.l()) {
                ((g9.a) ((AbstractMvpFragment) SetLocationFragment.this).f22611g).i7();
            } else {
                SetLocationFragment.this.de();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((g9.a) ((AbstractMvpFragment) SetLocationFragment.this).f22611g).G3(SetLocationFragment.this.getActivity());
            SetLocationFragment.this.f11485i.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od() {
        ((g9.a) this.f22611g).i7();
    }

    private boolean Wd() {
        if (getContext() == null) {
            return false;
        }
        rh.b bVarF = rh.b.f(getContext());
        return bVarF.c() == null && bVarF.e() == null;
    }

    private void ce(String str, String str2, int i11, View.OnClickListener onClickListener) {
        r.a("SetLocationFragment", "showActionDialog() - title: " + str);
        this.f11485i = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        this.f11485i.setArguments(bundle);
        this.f11485i.setCancelable(false);
        this.f11485i.Pc(i11);
        this.f11485i.Lc(onClickListener);
        this.f11485i.show(getActivity().getSupportFragmentManager(), "SetLocationFragment.TAG_ACTION_DIALOG_FRAGMENT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de() {
        if (t.f(getActivity())) {
            this.f21517a.i().b().n(getActivity(), this.f11488p, f11484r);
        } else {
            Toast.makeText(getContext(), p.location_permission_turn_on_gps, 0).show();
            ce(getString(p.alert_location_service_disabled_title), getString(p.alert_use_location_permission_title), p.nav_settings, this.f11489q);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public g9.a i1() {
        return new g9.c(AccountManager.getInstance(), this.f11486k, zd0.a.s(getActivity()), rh.b.f(getActivity()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == f11484r && i12 == -1) {
            Od();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f11486k = this.f21517a.i().b();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
        this.f21518b = viewInflate;
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new xk.a(view).d(new b.C0802b().f0(getString(p.cloud_set_location_title)).c0(getString(p.cloud_set_location_message)).W("svg/common/kasa_updates.svg").V(getString(p.cloud_set_location_allow)).L(getString(p.cloud_set_location_not_now)).T(this.f11487o).J(new a()).E());
    }

    @Override // g9.b
    public void u0() {
        if (getActivity() == null) {
            return;
        }
        Wd();
    }

    class c implements g {
        c() {
        }

        @Override // vm.g
        public void Z5() {
            SetLocationFragment.this.Od();
        }

        @Override // vm.g
        public void Pc() {
        }
    }
}
