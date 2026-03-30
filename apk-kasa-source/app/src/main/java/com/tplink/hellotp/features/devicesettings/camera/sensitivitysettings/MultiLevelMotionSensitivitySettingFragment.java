package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSnapshotChoiceView;
import com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class MultiLevelMotionSensitivitySettingFragment extends AbstractKCSensitivitySettingFragment {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TPBubbleSeekBar f16636x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TPBubbleSeekBar f16637y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CameraSnapshotChoiceView.c f16638z = new a();

    class a implements CameraSnapshotChoiceView.c {
        a() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSnapshotChoiceView.c
        public void a(CameraSnapshotChoiceView.PrivacyMode privacyMode) {
            if (privacyMode == CameraSnapshotChoiceView.PrivacyMode.RECORD) {
                MultiLevelMotionSensitivitySettingFragment.this.f16608k.setVisibility(0);
            } else {
                MultiLevelMotionSensitivitySettingFragment.this.f16608k.setVisibility(8);
            }
        }
    }

    private void Ld(View view) {
        this.f16636x = (TPBubbleSeekBar) view.findViewById(i.sensitivity_level_seekbar);
        this.f16637y = (TPBubbleSeekBar) view.findViewById(i.min_duration_seekbar);
        if (pe(this.f16612r)) {
            this.f16637y.setMin(0.5f);
        }
    }

    public static MultiLevelMotionSensitivitySettingFragment me(DeviceContext deviceContext, com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        bundle.putString("EXTRA_KEY_SENSITIVITY_SETTINGS", Utils.A0(aVar));
        MultiLevelMotionSensitivitySettingFragment multiLevelMotionSensitivitySettingFragment = new MultiLevelMotionSensitivitySettingFragment();
        multiLevelMotionSensitivitySettingFragment.setArguments(bundle);
        return multiLevelMotionSensitivitySettingFragment;
    }

    private Float ne(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        float fIntValue = aVar.h().intValue() / 1000.0f;
        if (pe(this.f16612r) && fIntValue < 0.5f) {
            fIntValue = 0.5f;
        }
        return Float.valueOf(fIntValue);
    }

    private boolean pe(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return td0.b.m(deviceContext, "traits.devices.PowerSavingMode");
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected int Dd() {
        return j.fragment_kc_sensitivity_setting;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void G3(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        super.G3(aVar);
        Sd(aVar);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void Wd(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        if (aVar.i() != null) {
            this.f16636x.setProgress(aVar.i().intValue());
        }
        if (aVar.h() != null) {
            this.f16637y.setProgress(ne(aVar).floatValue());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void je(a.C0289a c0289a) {
        c0289a.k(Integer.valueOf(this.f16636x.getProgress()));
        c0289a.j(Integer.valueOf(Math.round(this.f16637y.getProgressFloat() * 1000.0f)));
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld(view);
    }
}
