package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.v2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSensitivityChoiceView;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSnapshotChoiceView;
import com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar;
import com.tplinkra.iot.devices.DeviceContext;
import td0.b;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class MultiLevelMotionSensitivitySettingFragmentV2 extends AbstractKCSensitivitySettingFragment {
    private CameraSnapshotChoiceView.c A = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TPBubbleSeekBar f16683x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TPBubbleSeekBar f16684y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TPBubbleSeekBar f16685z;

    class a implements CameraSnapshotChoiceView.c {
        a() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSnapshotChoiceView.c
        public void a(CameraSnapshotChoiceView.PrivacyMode privacyMode) {
            if (privacyMode == CameraSnapshotChoiceView.PrivacyMode.RECORD) {
                ((AbstractKCSensitivitySettingFragment) MultiLevelMotionSensitivitySettingFragmentV2.this).f16608k.setVisibility(0);
            } else {
                ((AbstractKCSensitivitySettingFragment) MultiLevelMotionSensitivitySettingFragmentV2.this).f16608k.setVisibility(8);
            }
        }
    }

    private void Ld(View view) {
        this.f16683x = (TPBubbleSeekBar) view.findViewById(i.sensitivity_level_seekbar);
        this.f16684y = (TPBubbleSeekBar) view.findViewById(i.min_duration_seekbar);
        this.f16685z = (TPBubbleSeekBar) view.findViewById(i.person_sensitivity_level_seekbar);
        if (re(this.f16612r)) {
            this.f16684y.setMin(0.5f);
        }
    }

    private Float pe(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        float fIntValue = aVar.h().intValue() / 1000.0f;
        if (re(this.f16612r) && fIntValue < 0.5f) {
            fIntValue = 0.5f;
        }
        return Float.valueOf(fIntValue);
    }

    private boolean re(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return b.m(deviceContext, "traits.devices.PowerSavingMode");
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
    protected void Gd(View view) {
        CameraSensitivityChoiceView cameraSensitivityChoiceView = (CameraSensitivityChoiceView) view.findViewById(i.sound_sensitivity_choice_box);
        this.f16606g = cameraSensitivityChoiceView;
        cameraSensitivityChoiceView.setToSeekBarMode(true);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void Wd(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        if (aVar.i() != null) {
            this.f16683x.setProgress(aVar.i().intValue());
        }
        if (aVar.h() != null) {
            this.f16684y.setProgress(pe(aVar).floatValue());
        }
        if (aVar.k() != null) {
            this.f16685z.setProgress(aVar.k().intValue());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void je(a.C0289a c0289a) {
        c0289a.k(Integer.valueOf(this.f16683x.getProgress()));
        c0289a.j(Integer.valueOf(Math.round(this.f16684y.getProgressFloat() * 1000.0f)));
        c0289a.l(Integer.valueOf(Math.round(this.f16685z.getProgress())));
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld(view);
    }
}
