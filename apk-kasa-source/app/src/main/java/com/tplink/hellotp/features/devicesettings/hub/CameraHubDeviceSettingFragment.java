package com.tplink.hellotp.features.devicesettings.hub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.base.NoMvpAbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.KCSirenConfigFragment;
import com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.led.LEDSettingComponentView;
import com.tplink.hellotp.features.devicesettings.hub.alertsettings.itemview.AlertSoundSettingItemView;
import com.tplink.hellotp.features.devicesettings.hub.deviceinfo.CameraHubDeviceInfoFragment;
import gh.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubDeviceSettingFragment extends NoMvpAbstractDeviceSettingFragment {
    private LEDSettingComponentView A;
    private AlertSoundSettingItemView B;
    private gh.a H;
    private gh.a I;
    private gh.a L;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) CameraHubDeviceSettingFragment.this).f15819r.jf(KCSirenConfigFragment.Sd(((AbstractDeviceSettingFragment) CameraHubDeviceSettingFragment.this).f15814i.getDeviceId(), CameraHubDeviceSettingFragment.this.B.getCameraSirenConfig()), KCSirenConfigFragment.Z);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) CameraHubDeviceSettingFragment.this).f15819r.jf(CameraHubDeviceInfoFragment.Ld(((AbstractDeviceSettingFragment) CameraHubDeviceSettingFragment.this).f15814i), DeviceInfoSettingFragment.A);
        }
    }

    private boolean je() {
        return td0.b.m(this.f15814i, "traits.devices.Siren");
    }

    public static CameraHubDeviceSettingFragment le(Bundle bundle) {
        CameraHubDeviceSettingFragment cameraHubDeviceSettingFragment = new CameraHubDeviceSettingFragment();
        cameraHubDeviceSettingFragment.setArguments(bundle);
        return cameraHubDeviceSettingFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return j.fragment_hub_device_settings;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        this.A.p(this.f15814i);
        this.B.p(this.f15814i);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh.a aVar = new gh.a(view.findViewById(i.view_status_led));
        this.H = aVar;
        aVar.a(new b.C0502b().o(getString(p.kc_LED_setting)).n());
        this.A = (LEDSettingComponentView) view.findViewById(i.component_view_led);
        View viewFindViewById = view.findViewById(i.container_alert_settings);
        this.B = (AlertSoundSettingItemView) view.findViewById(i.component_view_alert_settings);
        if (je()) {
            gh.a aVar2 = new gh.a(view.findViewById(i.view_alert_settings));
            this.I = aVar2;
            aVar2.a(new b.C0502b().o(getString(p.hub_alert_sound_settings_title)).p(new a()).n());
        } else {
            viewFindViewById.setVisibility(8);
        }
        gh.a aVar3 = new gh.a(view.findViewById(i.view_device_info));
        this.L = aVar3;
        aVar3.a(new b.C0502b().o(getString(p.device_settings_device_info)).p(new b()).n());
    }
}
