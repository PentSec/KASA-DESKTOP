package com.tplink.hellotp.features.devicesettings.smartdimmer.customaction;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartdimmer.DimmerSettingsHelper;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.GentleOffSettingsFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import gh.b;
import sg.e;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CustomActionEntranceFragment extends AbstractMvpFragment<sg.d, sg.c> implements sg.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f17227i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gh.a f17228k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private gh.a f17229o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private gh.a f17230p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f17231q;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomActionEntranceFragment.this.Od(CustomActionSettingsFragment.Wd(CustomActionEntranceFragment.this.Gd(), CustomAction.DOUBLE_TAP), CustomActionSettingsFragment.f17236v);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomActionEntranceFragment.this.Od(CustomActionSettingsFragment.Wd(CustomActionEntranceFragment.this.Gd(), CustomAction.LONG_PRESS), CustomActionSettingsFragment.f17236v);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomActionEntranceFragment.this.Od(GentleOffSettingsFragment.de(CustomActionEntranceFragment.this.Gd(), true), GentleOffSettingsFragment.f17289y);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomActionEntranceFragment.this.Od(GentleOffSettingsFragment.de(CustomActionEntranceFragment.this.Gd(), false), GentleOffSettingsFragment.f17289y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public DeviceContext Gd() {
        if (getArguments() == null || !getArguments().containsKey("KEY_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("KEY_DEVICE_ID"));
    }

    private boolean Ld(com.tplink.hellotp.features.devicesettings.smartdimmer.a aVar) {
        LightMode lightMode = LightMode.GENTLE_ON_OFF;
        return lightMode.equals(aVar.b().getMode()) || lightMode.equals(aVar.c().getMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public sg.c i1() {
        return new e(zd0.a.s(getContext()), Gd());
    }

    @Override // sg.d
    public void K0(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        W0(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // sg.d
    public void W0(boolean z11) {
        this.f17227i.A(z11);
        this.f17228k.A(z11);
        this.f17229o.A(z11);
        this.f17230p.A(z11);
    }

    @Override // sg.d
    public void f0(com.tplink.hellotp.features.devicesettings.smartdimmer.b bVar) {
        this.f17229o.x(DimmerSettingsHelper.e(getResources(), bVar.e()));
        this.f17229o.A(false);
        this.f17230p.x(DimmerSettingsHelper.e(getResources(), bVar.d()));
        this.f17230p.A(false);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_custom_action_entrance, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getPresenter() != null) {
            W0(true);
            getPresenter().u(Gd());
            getPresenter().F(Gd());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh.a aVar = new gh.a(view.findViewById(i.view_row_double_tap));
        this.f17227i = aVar;
        aVar.a(new b.C0502b().o(getString(p.device_settings_double_tap)).p(new a()).n());
        gh.a aVar2 = new gh.a(view.findViewById(i.view_row_long_press));
        this.f17228k = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.device_settings_long_press)).p(new b()).n());
        gh.a aVar3 = new gh.a(view.findViewById(i.view_row_gentle_on));
        this.f17229o = aVar3;
        aVar3.a(new b.C0502b().o(getString(p.smart_dimmer_configuration_gentle_on)).p(new c()).n());
        gh.a aVar4 = new gh.a(view.findViewById(i.view_row_gentle_off));
        this.f17230p = aVar4;
        aVar4.a(new b.C0502b().o(getString(p.button_gentle_off)).p(new d()).n());
        this.f17231q = view.findViewById(i.layout_gentle_settings);
    }

    @Override // sg.d
    public void u1(com.tplink.hellotp.features.devicesettings.smartdimmer.a aVar) {
        this.f17227i.x(DimmerSettingsHelper.c(getResources(), aVar.b()));
        this.f17227i.A(false);
        this.f17228k.x(DimmerSettingsHelper.c(getResources(), aVar.c()));
        this.f17228k.A(false);
        this.f17231q.setVisibility(Ld(aVar) ? 0 : 8);
    }
}
