package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSensitivityChoiceView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class KCSensitivitySettingFragment extends AbstractKCSensitivitySettingFragment {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CameraSensitivityChoiceView f16635x;

    private void Ld(View view) {
        this.f16635x = (CameraSensitivityChoiceView) view.findViewById(i.motion_sensitivity_choice_box);
    }

    public static KCSensitivitySettingFragment me(DeviceContext deviceContext, a aVar) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        bundle.putString("EXTRA_KEY_SENSITIVITY_SETTINGS", Utils.A0(aVar));
        KCSensitivitySettingFragment kCSensitivitySettingFragment = new KCSensitivitySettingFragment();
        kCSensitivitySettingFragment.setArguments(bundle);
        return kCSensitivitySettingFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected int Dd() {
        return j.fragment_kc_120_sensitivity_setting;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void Wd(a aVar) {
        this.f16635x.setSensitivityMode(aVar.g());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void je(a.C0289a c0289a) {
        c0289a.i(this.f16635x.getSensitivityMode());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld(view);
    }
}
