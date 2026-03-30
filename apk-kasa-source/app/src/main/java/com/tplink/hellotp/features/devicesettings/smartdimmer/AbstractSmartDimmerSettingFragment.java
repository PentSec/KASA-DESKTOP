package com.tplink.hellotp.features.devicesettings.smartdimmer;

import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.customizeicon.CustomizeIconFragment;
import com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameFragment;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.featuretutorial.DeviceFeatureTutorialActivity;
import com.tplink.hellotp.features.devicesettings.common.led.LEDSettingComponentView;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.CustomAction;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.CustomActionSettingsFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.fadeonoff.FadeOnOffSettingsFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.GentleOffSettingsFragment;
import com.tplink.hellotp.features.onboarding.dimmercalibration.DimmerCalibrationActivity;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsRequest;
import gh.b;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSmartDimmerSettingFragment extends AbstractDeviceSettingFragment<com.tplink.hellotp.features.devicesettings.smartdimmer.d, com.tplink.hellotp.features.devicesettings.smartdimmer.c> implements com.tplink.hellotp.features.devicesettings.smartdimmer.d {
    private gh.a A;
    private gh.a B;
    private gh.a H;
    private gh.a I;
    private gh.a L;
    private gh.a M;
    private gh.a P;
    private gh.a Q;
    private gh.a W;
    private gh.a X;
    public LEDSettingComponentView Y;
    private DeviceSetNameFragment.e Z = new a();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f17177p0 = new b();

    class a implements DeviceSetNameFragment.e {
        a() {
        }

        @Override // com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameFragment.e
        public void a(DeviceContext deviceContext) {
            CustomizeIconFragment customizeIconFragmentVe = CustomizeIconFragment.Ve(deviceContext);
            customizeIconFragmentVe.qf(AbstractSmartDimmerSettingFragment.this.f17177p0);
            ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15819r.jf(customizeIconFragmentVe, CustomizeIconFragment.I);
        }
    }

    class b implements com.tplink.hellotp.features.onboarding.settingsetup.a {
        b() {
        }

        @Override // com.tplink.hellotp.features.onboarding.settingsetup.a
        public void a(DeviceContext deviceContext) {
            if (AbstractSmartDimmerSettingFragment.this.getActivity() == null) {
                return;
            }
            AbstractSmartDimmerSettingFragment.this.getActivity().onBackPressed();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15819r.jf(GentleOffSettingsFragment.ce(((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i), GentleOffSettingsFragment.f17289y);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15819r.jf(CustomActionSettingsFragment.Wd(((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i, CustomAction.DOUBLE_TAP), CustomActionSettingsFragment.f17236v);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15819r.jf(CustomActionSettingsFragment.Wd(((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i, CustomAction.LONG_PRESS), CustomActionSettingsFragment.f17236v);
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15819r.jf(FadeOnOffSettingsFragment.Ld(((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i, SetFadeTimeSettingsRequest.Mode.FADE_ON), FadeOnOffSettingsFragment.f17279s);
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15819r.jf(FadeOnOffSettingsFragment.Ld(((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i, SetFadeTimeSettingsRequest.Mode.FADE_OFF), FadeOnOffSettingsFragment.f17279s);
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceFeatureTutorialActivity.Fh(AbstractSmartDimmerSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i.getDeviceId());
        }
    }

    class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15819r.jf(DeviceInfoSettingFragment.yd(((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i), DeviceInfoSettingFragment.A);
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DimmerCalibrationActivity.sh(AbstractSmartDimmerSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i, false);
        }
    }

    class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15819r.jf(DeviceSetNameFragment.ce(((AbstractDeviceSettingFragment) AbstractSmartDimmerSettingFragment.this).f15814i, AbstractSmartDimmerSettingFragment.this.Z), DeviceSetNameFragment.f15775z);
        }
    }

    private void ff(gh.a aVar, boolean z11) {
        if (aVar != null) {
            aVar.A(z11);
        }
    }

    private void jf() {
        String strTrim = this.f15814i.getDeviceAlias().trim();
        StateListDrawable stateListDrawableA = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()).a(this.f15814i);
        this.W.a(new b.C0502b().o(strTrim).p(new k()).n());
        this.W.m(true);
        this.W.o(stateListDrawableA);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void W0(boolean z11) {
        ff(this.A, z11);
        ff(this.B, z11);
        ff(this.H, z11);
        ff(this.I, z11);
        ff(this.L, z11);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        LEDSettingComponentView lEDSettingComponentView = this.Y;
        if (lEDSettingComponentView != null) {
            lEDSettingComponentView.p(this.f15814i);
        }
        jf();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ze, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartdimmer.c i1() {
        return new com.tplink.hellotp.features.devicesettings.smartdimmer.e(zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void f0(com.tplink.hellotp.features.devicesettings.smartdimmer.b bVar) {
        gh.a aVar = this.A;
        if (aVar != null) {
            aVar.x(DimmerSettingsHelper.e(getResources(), bVar.d()));
            this.A.A(false);
        }
        gh.a aVar2 = this.I;
        if (aVar2 != null) {
            aVar2.x(DimmerSettingsHelper.d(getResources(), bVar.c()));
            this.I.A(false);
        }
        gh.a aVar3 = this.L;
        if (aVar3 != null) {
            aVar3.x(DimmerSettingsHelper.d(getResources(), bVar.b()));
            this.L.A(false);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(u7.i.view_device_name_and_icon);
        if (viewFindViewById != null) {
            this.W = new gh.a(viewFindViewById);
            jf();
        }
        View viewFindViewById2 = view.findViewById(u7.i.view_row_gentle_off);
        if (viewFindViewById2 != null) {
            gh.a aVar = new gh.a(viewFindViewById2);
            this.A = aVar;
            aVar.a(new b.C0502b().o(getString(p.dimmer_settings_gentle_off_title)).p(new c()).n());
            this.A.A(true);
        }
        View viewFindViewById3 = view.findViewById(u7.i.view_row_double_tap);
        if (viewFindViewById3 != null) {
            gh.a aVar2 = new gh.a(viewFindViewById3);
            this.B = aVar2;
            aVar2.a(new b.C0502b().o(getString(p.device_settings_double_tap)).p(new d()).n());
            this.B.A(true);
        }
        View viewFindViewById4 = view.findViewById(u7.i.view_row_long_press);
        if (viewFindViewById4 != null) {
            gh.a aVar3 = new gh.a(viewFindViewById4);
            this.H = aVar3;
            aVar3.a(new b.C0502b().o(getString(p.device_settings_long_press)).p(new e()).n());
            this.H.A(true);
        }
        View viewFindViewById5 = view.findViewById(u7.i.view_row_fade_on);
        if (viewFindViewById5 != null) {
            gh.a aVar4 = new gh.a(viewFindViewById5);
            this.I = aVar4;
            aVar4.a(new b.C0502b().o(getString(p.device_settings_fade_on_speed)).p(new f()).n());
            this.I.A(true);
        }
        View viewFindViewById6 = view.findViewById(u7.i.view_row_fade_off);
        if (viewFindViewById6 != null) {
            gh.a aVar5 = new gh.a(viewFindViewById6);
            this.L = aVar5;
            aVar5.a(new b.C0502b().o(getString(p.device_settings_fade_off_speed)).p(new g()).n());
            this.L.A(true);
        }
        View viewFindViewById7 = view.findViewById(u7.i.view_feature_tutorial);
        if (viewFindViewById7 != null) {
            gh.a aVar6 = new gh.a(viewFindViewById7);
            this.Q = aVar6;
            aVar6.a(new b.C0502b().o(getString(p.device_settings_feature_tutorial)).p(new h()).n());
        }
        View viewFindViewById8 = view.findViewById(u7.i.view_device_info);
        if (viewFindViewById8 != null) {
            gh.a aVar7 = new gh.a(viewFindViewById8);
            this.M = aVar7;
            aVar7.a(new b.C0502b().o(getString(p.device_settings_device_info)).p(new i()).n());
        }
        View viewFindViewById9 = view.findViewById(u7.i.view_dimming_calibration);
        if (viewFindViewById9 != null) {
            gh.a aVar8 = new gh.a(viewFindViewById9);
            this.P = aVar8;
            aVar8.a(new b.C0502b().o(getString(p.device_settings_dimming_calibration)).p(new j()).n());
        }
        View viewFindViewById10 = view.findViewById(u7.i.view_status_led);
        if (viewFindViewById10 != null) {
            gh.a aVar9 = new gh.a(viewFindViewById10);
            this.X = aVar9;
            aVar9.a(new b.C0502b().o(getString(p.device_setting_led_status)).n());
            this.Y = (LEDSettingComponentView) view.findViewById(u7.i.component_view_led);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void u1(com.tplink.hellotp.features.devicesettings.smartdimmer.a aVar) {
        gh.a aVar2 = this.B;
        if (aVar2 != null) {
            aVar2.x(DimmerSettingsHelper.c(getResources(), aVar.b()));
            this.B.A(false);
        }
        gh.a aVar3 = this.H;
        if (aVar3 != null) {
            aVar3.x(DimmerSettingsHelper.c(getResources(), aVar.c()));
            this.H.A(false);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void P7(Integer num) {
    }
}
