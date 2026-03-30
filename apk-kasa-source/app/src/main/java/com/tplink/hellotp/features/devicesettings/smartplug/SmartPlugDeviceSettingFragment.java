package com.tplink.hellotp.features.devicesettings.smartplug;

import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.customizeicon.CustomizeIconFragment;
import com.tplink.hellotp.features.device.devicedeleter.BoundDeviceRemovePromptActivity;
import com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameFragment;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.base.NoMvpAbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceButton;
import com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.featuretutorial.DeviceFeatureTutorialActivity;
import com.tplink.hellotp.features.devicesettings.common.led.LEDSettingComponentView;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import u7.i;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugDeviceSettingFragment extends NoMvpAbstractDeviceSettingFragment {
    private gh.a A;
    private gh.a B;
    private gh.a H;
    private LEDSettingComponentView I;
    private DeviceSetNameFragment.e L = new e();
    private com.tplink.hellotp.features.onboarding.settingsetup.a M = new f();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceFeatureTutorialActivity.Fh(SmartPlugDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) SmartPlugDeviceSettingFragment.this).f15814i.getDeviceId());
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) SmartPlugDeviceSettingFragment.this).f15819r.jf(DeviceInfoSettingFragment.yd(((AbstractDeviceSettingFragment) SmartPlugDeviceSettingFragment.this).f15814i), DeviceInfoSettingFragment.A);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BoundDeviceRemovePromptActivity.th(SmartPlugDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) SmartPlugDeviceSettingFragment.this).f15814i, q.AppTheme2);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) SmartPlugDeviceSettingFragment.this).f15819r.jf(DeviceSetNameFragment.ce(((AbstractDeviceSettingFragment) SmartPlugDeviceSettingFragment.this).f15814i, SmartPlugDeviceSettingFragment.this.L), DeviceSetNameFragment.f15775z);
        }
    }

    class e implements DeviceSetNameFragment.e {
        e() {
        }

        @Override // com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameFragment.e
        public void a(DeviceContext deviceContext) {
            CustomizeIconFragment customizeIconFragmentVe = CustomizeIconFragment.Ve(deviceContext);
            customizeIconFragmentVe.qf(SmartPlugDeviceSettingFragment.this.M);
            ((AbstractDeviceSettingFragment) SmartPlugDeviceSettingFragment.this).f15819r.jf(customizeIconFragmentVe, CustomizeIconFragment.I);
        }
    }

    class f implements com.tplink.hellotp.features.onboarding.settingsetup.a {
        f() {
        }

        @Override // com.tplink.hellotp.features.onboarding.settingsetup.a
        public void a(DeviceContext deviceContext) {
            if (SmartPlugDeviceSettingFragment.this.getActivity() == null) {
                return;
            }
            SmartPlugDeviceSettingFragment.this.getActivity().onBackPressed();
        }
    }

    private void pe(View view) {
        if (view == null) {
            return;
        }
        this.A = new gh.a(view);
    }

    public static SmartPlugDeviceSettingFragment re(Bundle bundle) {
        SmartPlugDeviceSettingFragment smartPlugDeviceSettingFragment = new SmartPlugDeviceSettingFragment();
        smartPlugDeviceSettingFragment.setArguments(bundle);
        return smartPlugDeviceSettingFragment;
    }

    private void ve() {
        String strTrim = this.f15814i.getDeviceAlias() != null ? this.f15814i.getDeviceAlias().trim() : "";
        StateListDrawable stateListDrawableA = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()).a(this.f15814i);
        this.A.a(new b.C0502b().o(strTrim).p(new d()).n());
        this.A.m(true);
        this.A.o(stateListDrawableA);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return j.fragment_smart_plug_device_setting;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        ve();
        LEDSettingComponentView lEDSettingComponentView = this.I;
        if (lEDSettingComponentView != null) {
            lEDSettingComponentView.p(this.f15814i);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        pe(view.findViewById(i.view_device_name_and_icon));
        ve();
        gh.a aVar = new gh.a(view.findViewById(i.view_feature_tutorial));
        this.H = aVar;
        aVar.a(new b.C0502b().o(getString(p.device_settings_feature_tutorial)).p(new a()).n());
        gh.a aVar2 = new gh.a(view.findViewById(i.view_device_info));
        this.B = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.device_settings_device_info)).p(new b()).n());
        DeleteDeviceButton deleteDeviceButton = (DeleteDeviceButton) view.findViewById(i.button_delete_device);
        this.f15818q = deleteDeviceButton;
        if (deleteDeviceButton != null) {
            deleteDeviceButton.setOnClickListener(new c());
        }
        View viewFindViewById = view.findViewById(i.view_basics);
        this.I = (LEDSettingComponentView) view.findViewById(i.component_view_led);
        new gh.a(view.findViewById(i.view_status_led)).a(new b.C0502b().o(getString(p.device_setting_led_status)).n());
        viewFindViewById.setVisibility(0);
    }
}
