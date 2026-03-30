package com.tplink.hellotp.features.devicesettings.zdevice.motion;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.zdevice.ZDeviceSettingFragment;
import com.tplinkra.iot.devices.sensor.impl.SensorDeviceState;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TPMSMotionSensorDeviceSettingFragment extends ZDeviceSettingFragment {
    private View I;
    private TextView L;
    private View.OnClickListener M = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((AbstractDeviceSettingFragment) TPMSMotionSensorDeviceSettingFragment.this).f15839k != null) {
                ((AbstractDeviceSettingFragment) TPMSMotionSensorDeviceSettingFragment.this).f15839k.jf(MotionSensitivitySettingFragment.Sd(((AbstractDeviceSettingFragment) TPMSMotionSensorDeviceSettingFragment.this).f15838i), MotionSensitivitySettingFragment.A);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17685a;

        static {
            int[] iArr = new int[MotionSensitivity.values().length];
            f17685a = iArr;
            try {
                iArr[MotionSensitivity.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17685a[MotionSensitivity.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17685a[MotionSensitivity.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void pe() {
        SensorDeviceState sensorDeviceState = (SensorDeviceState) td0.b.e(this.f15838i, SensorDeviceState.class);
        if (sensorDeviceState == null) {
            return;
        }
        int i11 = b.f17685a[MotionSensitivity.fromValue(sensorDeviceState.getSensitivity()).ordinal()];
        if (i11 == 1) {
            this.L.setText(p.tp_ms_more_sensitive);
            return;
        }
        if (i11 == 2) {
            this.L.setText(p.tp_ms_normal_sensitive);
        } else if (i11 != 3) {
            this.L.setText(p.tp_ms_normal_sensitive);
        } else {
            this.L.setText(p.tp_ms_less_sensitive);
        }
    }

    public static TPMSMotionSensorDeviceSettingFragment re(Bundle bundle) {
        TPMSMotionSensorDeviceSettingFragment tPMSMotionSensorDeviceSettingFragment = new TPMSMotionSensorDeviceSettingFragment();
        tPMSMotionSensorDeviceSettingFragment.setArguments(bundle);
        return tPMSMotionSensorDeviceSettingFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.zdevice.ZDeviceSettingFragment, on.b
    public void X() {
        super.X();
        pe();
    }

    @Override // com.tplink.hellotp.features.devicesettings.zdevice.ZDeviceSettingFragment, com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.device_setting_motion_sensitivity_panel);
        this.I = viewFindViewById;
        viewFindViewById.setOnClickListener(this.M);
        this.L = (TextView) this.I.findViewById(i.motion_sensitivity_text);
    }

    @Override // com.tplink.hellotp.features.devicesettings.zdevice.ZDeviceSettingFragment, com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment
    protected int ud() {
        return j.fragment_tp_ms_motion_sensor_device_settings;
    }
}
