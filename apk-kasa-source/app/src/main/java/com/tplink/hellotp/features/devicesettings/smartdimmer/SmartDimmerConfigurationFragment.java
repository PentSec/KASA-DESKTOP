package com.tplink.hellotp.features.devicesettings.smartdimmer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.CustomAction;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.CustomActionSettingsFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.fadeonoff.FadeOnOffSettingsFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.GentleOffSettingsFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsRequest;
import gh.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDimmerConfigurationFragment extends AbstractMvpFragment<com.tplink.hellotp.features.devicesettings.smartdimmer.d, com.tplink.hellotp.features.devicesettings.smartdimmer.c> implements com.tplink.hellotp.features.devicesettings.smartdimmer.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f17191x = "SmartDimmerConfigurationFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f17192i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gh.a f17193k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private gh.a f17194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private gh.a f17195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private gh.a f17196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private gh.a f17197r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f17198s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f17199v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private DeviceContext f17200w;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartDimmerConfigurationFragment.this.Wd(FadeOnOffSettingsFragment.Ld(SmartDimmerConfigurationFragment.this.Gd(), SetFadeTimeSettingsRequest.Mode.FADE_ON), FadeOnOffSettingsFragment.f17279s);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartDimmerConfigurationFragment.this.Wd(FadeOnOffSettingsFragment.Ld(SmartDimmerConfigurationFragment.this.Gd(), SetFadeTimeSettingsRequest.Mode.FADE_OFF), FadeOnOffSettingsFragment.f17279s);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartDimmerConfigurationFragment.this.Wd(CustomActionSettingsFragment.Wd(SmartDimmerConfigurationFragment.this.Gd(), CustomAction.DOUBLE_TAP), CustomActionSettingsFragment.f17236v);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartDimmerConfigurationFragment.this.Wd(CustomActionSettingsFragment.Wd(SmartDimmerConfigurationFragment.this.Gd(), CustomAction.LONG_PRESS), CustomActionSettingsFragment.f17236v);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartDimmerConfigurationFragment.this.Wd(GentleOffSettingsFragment.de(SmartDimmerConfigurationFragment.this.Gd(), true), GentleOffSettingsFragment.f17289y);
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartDimmerConfigurationFragment.this.Wd(GentleOffSettingsFragment.de(SmartDimmerConfigurationFragment.this.Gd(), false), GentleOffSettingsFragment.f17289y);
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
        return (!Od() && LightMode.GENTLE_ON_OFF.equals(aVar.b().getMode())) || LightMode.GENTLE_ON_OFF.equals(aVar.c().getMode());
    }

    private boolean Od() {
        DeviceContext deviceContext = this.f17200w;
        return deviceContext != null && DeviceRegistry.SmartPlug.KS230.equals(deviceContext.getModel());
    }

    public static SmartDimmerConfigurationFragment Sd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        SmartDimmerConfigurationFragment smartDimmerConfigurationFragment = new SmartDimmerConfigurationFragment();
        smartDimmerConfigurationFragment.setArguments(bundle);
        return smartDimmerConfigurationFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartdimmer.c td() {
        return new com.tplink.hellotp.features.devicesettings.smartdimmer.e(zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void W0(boolean z11) {
        this.f17192i.A(z11);
        this.f17193k.A(z11);
        this.f17194o.A(z11);
        this.f17195p.A(z11);
        this.f17197r.A(z11);
        this.f17196q.A(z11);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void f0(com.tplink.hellotp.features.devicesettings.smartdimmer.b bVar) {
        this.f17196q.x(DimmerSettingsHelper.e(getResources(), bVar.e()));
        this.f17196q.A(false);
        this.f17197r.x(DimmerSettingsHelper.e(getResources(), bVar.d()));
        this.f17197r.A(false);
        this.f17192i.x(DimmerSettingsHelper.d(getResources(), bVar.c()));
        this.f17192i.A(false);
        this.f17193k.x(DimmerSettingsHelper.d(getResources(), bVar.b()));
        this.f17193k.A(false);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_layout_smart_dimmer_configuration, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getPresenter() != null) {
            W0(true);
            getPresenter().F(Gd());
            getPresenter().u(Gd());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f17200w = Gd();
        gh.a aVar = new gh.a(view.findViewById(i.view_row_fade_on));
        this.f17192i = aVar;
        aVar.a(new b.C0502b().o(getString(p.device_settings_fade_on_speed)).p(new a()).n());
        gh.a aVar2 = new gh.a(view.findViewById(i.view_row_fade_off));
        this.f17193k = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.device_settings_fade_off_speed)).p(new b()).n());
        View viewFindViewById = view.findViewById(i.view_row_double_tap);
        gh.a aVar3 = new gh.a(viewFindViewById);
        this.f17194o = aVar3;
        aVar3.a(new b.C0502b().o(getString(p.device_settings_double_tap)).p(new c()).n());
        this.f17199v = (TextView) view.findViewById(i.double_tap_long_press_title);
        if (Od()) {
            viewFindViewById.setVisibility(8);
            this.f17199v.setText(p.device_settings_long_press);
        }
        gh.a aVar4 = new gh.a(view.findViewById(i.view_row_long_press));
        this.f17195p = aVar4;
        aVar4.a(new b.C0502b().o(getString(p.device_settings_long_press)).p(new d()).n());
        gh.a aVar5 = new gh.a(view.findViewById(i.view_row_gentle_on));
        this.f17196q = aVar5;
        aVar5.a(new b.C0502b().o(getString(p.smart_dimmer_configuration_gentle_on)).p(new e()).n());
        gh.a aVar6 = new gh.a(view.findViewById(i.view_row_gentle_off));
        this.f17197r = aVar6;
        aVar6.a(new b.C0502b().o(getString(p.button_gentle_off)).p(new f()).n());
        this.f17198s = view.findViewById(i.layout_gentle_settings);
        View viewFindViewById2 = view.findViewById(i.image_nav_icon);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setFocusable(true);
            viewFindViewById2.setFocusableInTouchMode(true);
            viewFindViewById2.requestFocus();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void u1(com.tplink.hellotp.features.devicesettings.smartdimmer.a aVar) {
        this.f17194o.x(DimmerSettingsHelper.c(getResources(), aVar.b()));
        this.f17194o.A(false);
        this.f17195p.x(DimmerSettingsHelper.c(getResources(), aVar.c()));
        this.f17195p.A(false);
        this.f17198s.setVisibility(Ld(aVar) ? 0 : 8);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void P7(Integer num) {
    }
}
