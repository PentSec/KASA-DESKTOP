package com.tplink.hellotp.features.devicesettings.smartdimmer;

import android.os.Bundle;
import android.view.View;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectionActivity;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.fadeonoff.DimmerFadeOnOffEntranceFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.holdon.SwitchHoldOnFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.lightsensor.LightSensorFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.manualoffbuffer.ManualOffBufferFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.motionsensor.MotionSensorFragment;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDimmerWithSensorSettingFragment extends AbstractSmartDimmerSettingFragment {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private gh.a f17209b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private gh.a f17210i1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private gh.a f17211p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private gh.a f17212v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private gh.a f17213x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private gh.a f17214y1;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15819r.jf(DimmerFadeOnOffEntranceFragment.Ld(((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15814i), DimmerFadeOnOffEntranceFragment.f17266o);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15819r.jf(ManualOffBufferFragment.Ed(((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15814i), ManualOffBufferFragment.f17384o);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PresetSelectionActivity.ph(SmartDimmerWithSensorSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15814i);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15819r.jf(MotionSensorFragment.Sd(((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15814i), MotionSensorFragment.f17395q);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15819r.jf(LightSensorFragment.Sd(((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15814i), LightSensorFragment.f17334q);
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15819r.jf(SwitchHoldOnFragment.Ld(((AbstractDeviceSettingFragment) SmartDimmerWithSensorSettingFragment.this).f15814i), SwitchHoldOnFragment.f17310r);
        }
    }

    public static SmartDimmerWithSensorSettingFragment Wf(Bundle bundle) {
        SmartDimmerWithSensorSettingFragment smartDimmerWithSensorSettingFragment = new SmartDimmerWithSensorSettingFragment();
        smartDimmerWithSensorSettingFragment.setArguments(bundle);
        return smartDimmerWithSensorSettingFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return j.fragment_layout_smart_dimmer_with_sensor;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.AbstractSmartDimmerSettingFragment, com.tplink.hellotp.features.devicesettings.smartdimmer.d
    public void P7(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            this.f17214y1.x(getString(p.common_off));
        } else if (iIntValue != 1) {
            this.f17214y1.E(false);
        } else {
            this.f17214y1.x(getString(p.common_on));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.AbstractSmartDimmerSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        if (this.f17214y1 != null) {
            ((com.tplink.hellotp.features.devicesettings.smartdimmer.c) getPresenter()).H7(this.f15814i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ff  */
    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.AbstractSmartDimmerSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewCreated(android.view.View r3, @androidx.annotation.Nullable android.os.Bundle r4) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.smartdimmer.SmartDimmerWithSensorSettingFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
