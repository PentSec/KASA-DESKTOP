package com.tplink.hellotp.features.setup.iotdevice;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceResetInstructionsFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.setup.iotdevice.a f20779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceType f20780g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTDeviceResetInstructionsFragment.this.f20779f != null) {
                IOTDeviceResetInstructionsFragment.this.f20779f.Wc();
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20782a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f20782a = iArr;
            try {
                iArr[DeviceType.MOTION_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20782a[DeviceType.DOOR_LOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20782a[DeviceType.IOT_ROUTER_SMART_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void Ad() {
        this.f21518b.findViewById(i.reset_button).setOnClickListener(new a());
        DeviceType deviceType = this.f20780g;
        if (deviceType != null) {
            int i11 = b.f20782a[deviceType.ordinal()];
            if (i11 == 1) {
                ((ImageView) this.f21518b.findViewById(i.reset_img)).setImageResource(h.motion_sensor_reset_instructions);
                return;
            }
            if (i11 == 2) {
                ((ImageView) this.f21518b.findViewById(i.reset_img)).setImageResource(h.lock_reset_instructions);
                ((TextView) this.f21518b.findViewById(i.reset_desc)).setText(p.door_lock_reset_device_desc);
                ((TextView) this.f21518b.findViewById(i.reset_tips)).setText(p.door_lock_reset_device_tips_text);
            } else {
                if (i11 != 3) {
                    return;
                }
                ((ImageView) this.f21518b.findViewById(i.reset_img)).setImageResource(h.zbulb_reset_instructions);
                ((TextView) this.f21518b.findViewById(i.reset_desc)).setText(p.smart_bulb_zigbee_reset_devices_detail);
                ((TextView) this.f21518b.findViewById(i.reset_tips)).setText(p.smart_bulb_zigbee_reset_devices_tips);
            }
        }
    }

    private void ud() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20780g = (DeviceType) arguments.getSerializable("IOTDeviceResetInstructionsFragmentEXTRA_DEVICE_TYPE");
        }
    }

    public static IOTDeviceResetInstructionsFragment yd(DeviceType deviceType) {
        IOTDeviceResetInstructionsFragment iOTDeviceResetInstructionsFragment = new IOTDeviceResetInstructionsFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("IOTDeviceResetInstructionsFragmentEXTRA_DEVICE_TYPE", deviceType);
        iOTDeviceResetInstructionsFragment.setArguments(bundle);
        return iOTDeviceResetInstructionsFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof com.tplink.hellotp.features.setup.iotdevice.a)) {
            throw new IllegalArgumentException("fragment must implement IOTDeviceSetupInterface");
        }
        this.f20779f = (com.tplink.hellotp.features.setup.iotdevice.a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_iot_device_reset_instructions, viewGroup, false);
        ud();
        Ad();
        return this.f21518b;
    }
}
