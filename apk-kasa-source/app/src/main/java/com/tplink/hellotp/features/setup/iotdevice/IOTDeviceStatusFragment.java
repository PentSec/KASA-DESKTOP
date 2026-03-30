package com.tplink.hellotp.features.setup.iotdevice;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceStatusFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.setup.iotdevice.a f20819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceStatusType f20820g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f20821i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f20822k;

    public enum DeviceStatusType {
        FOUND,
        FOUND_UNEXPECTED_DEVICE_TYPE,
        RESET_SUCCESSFUL,
        RESET_UNSUCCESSFUL
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTDeviceStatusFragment.this.f20819f != null) {
                IOTDeviceStatusFragment.this.f20819f.Ba();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTDeviceStatusFragment.this.f20819f != null) {
                IOTDeviceStatusFragment.this.f20819f.u9();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTDeviceStatusFragment.this.f20819f != null) {
                IOTDeviceStatusFragment.this.f20819f.E();
            }
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20826a;

        static {
            int[] iArr = new int[DeviceStatusType.values().length];
            f20826a = iArr;
            try {
                iArr[DeviceStatusType.FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20826a[DeviceStatusType.FOUND_UNEXPECTED_DEVICE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20826a[DeviceStatusType.RESET_SUCCESSFUL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20826a[DeviceStatusType.RESET_UNSUCCESSFUL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void ud() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20820g = (DeviceStatusType) arguments.getSerializable("IOTDeviceStatusFragment.EXTRA_DEVICE_STATUS_TYPE");
            this.f20821i = arguments.getString("IOTDeviceStatusFragment.EXTRA_BRAND");
            this.f20822k = arguments.getString("IOTDeviceStatusFragment.EXTRA_DEVICE_TYPE");
        }
    }

    private void yd() {
        DeviceStatusType deviceStatusType = this.f20820g;
        if (deviceStatusType == null) {
            return;
        }
        int i11 = d.f20826a[deviceStatusType.ordinal()];
        if (i11 == 1) {
            ((ImageView) this.f21518b.findViewById(i.status_image)).setImageDrawable(getResources().getDrawable(h.circle_success));
            ((TextView) this.f21518b.findViewById(i.status_title)).setText(getString(p.contact_sensor_device_found_title));
            ((TextView) this.f21518b.findViewById(i.status_text)).setText(String.format(getString(p.contact_sensor_device_found_desc), this.f20821i, this.f20822k));
            this.f21518b.findViewById(i.try_again_button).setVisibility(8);
            this.f21518b.findViewById(i.button_exit).setVisibility(8);
            return;
        }
        if (i11 == 2) {
            ((ImageView) this.f21518b.findViewById(i.status_image)).setImageDrawable(getResources().getDrawable(h.circle_alert));
            ((TextView) this.f21518b.findViewById(i.status_title)).setText(getString(p.contact_sensor_device_unexpected_title));
            ((TextView) this.f21518b.findViewById(i.status_text)).setText(String.format(getString(p.contact_sensor_device_unexpected_desc), this.f20821i, this.f20822k));
            this.f21518b.findViewById(i.try_again_button).setVisibility(8);
            this.f21518b.findViewById(i.button_exit).setVisibility(8);
            return;
        }
        if (i11 == 3) {
            ((ImageView) this.f21518b.findViewById(i.status_image)).setImageDrawable(getResources().getDrawable(h.circle_success));
            ((TextView) this.f21518b.findViewById(i.status_title)).setText(getString(p.contact_sensor_reset_device_successful_title));
            ((TextView) this.f21518b.findViewById(i.status_text)).setText(p.contact_sensor_reset_device_successful_desc);
            View view = this.f21518b;
            int i12 = i.try_again_button;
            ((Button) view.findViewById(i12)).setText(p.button_try_add_again_uppercase);
            this.f21518b.findViewById(i.button_exit).setVisibility(4);
            this.f21518b.findViewById(i12).setOnClickListener(new a());
            return;
        }
        if (i11 != 4) {
            return;
        }
        ((ImageView) this.f21518b.findViewById(i.status_image)).setImageDrawable(getResources().getDrawable(h.circle_failure));
        ((TextView) this.f21518b.findViewById(i.status_title)).setText(getString(p.contact_sensor_reset_device_unsuccessful_title));
        ((TextView) this.f21518b.findViewById(i.status_text)).setText(p.contact_sensor_reset_device_unsuccessful_desc);
        View view2 = this.f21518b;
        int i13 = i.try_again_button;
        ((Button) view2.findViewById(i13)).setText(p.button_try_again);
        this.f21518b.findViewById(i13).setOnClickListener(new b());
        this.f21518b.findViewById(i.button_exit).setOnClickListener(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof com.tplink.hellotp.features.setup.iotdevice.a)) {
            throw new IllegalArgumentException("fragment must implement IOTDeviceSetupInterface");
        }
        this.f20819f = (com.tplink.hellotp.features.setup.iotdevice.a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.e("IOTDeviceStatusFragment", "onCreateView");
        this.f21518b = layoutInflater.inflate(j.fragment_iot_device_status, viewGroup, false);
        ud();
        yd();
        return this.f21518b;
    }
}
