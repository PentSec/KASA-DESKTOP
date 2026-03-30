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
public class IOTDeviceUnexpectedFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.setup.iotdevice.a f20838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private UnexpectedType f20839g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f20840i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f20841k;

    public enum UnexpectedType {
        INCOMPATIBLE,
        UNSUPPORTED,
        UNKNNOWN
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceUnexpectedFragment.this.f20838f.i8();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceUnexpectedFragment.this.f20838f.V5();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceUnexpectedFragment.this.f20838f.sd();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceUnexpectedFragment.this.f20838f.i8();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20846a;

        static {
            int[] iArr = new int[UnexpectedType.values().length];
            f20846a = iArr;
            try {
                iArr[UnexpectedType.INCOMPATIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20846a[UnexpectedType.UNSUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20846a[UnexpectedType.UNKNNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void ud() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20839g = (UnexpectedType) arguments.getSerializable("IOTDeviceUnexpectedFragment.EXTRA_UNEXPECTED_TYPE");
            this.f20840i = arguments.getString("IOTDeviceUnexpectedFragment.EXTRA_BRAND");
            this.f20841k = arguments.getString("IOTDeviceUnexpectedFragment.EXTRA_DEVICE_TYPE");
        }
    }

    private void yd() {
        UnexpectedType unexpectedType = this.f20839g;
        if (unexpectedType == null) {
            return;
        }
        int i11 = e.f20846a[unexpectedType.ordinal()];
        if (i11 == 1) {
            ((ImageView) this.f21518b.findViewById(i.status_image)).setImageDrawable(getResources().getDrawable(h.incompatible_device));
            ((TextView) this.f21518b.findViewById(i.status_title)).setText(getString(p.contact_sensor_device_incompatible_title));
            ((TextView) this.f21518b.findViewById(i.status_text)).setText(String.format(getString(p.contact_sensor_device_incompatible_desc), this.f20840i, this.f20841k));
            View view = this.f21518b;
            int i12 = i.button;
            ((Button) view.findViewById(i12)).setText(p.button_exit_setup);
            this.f21518b.findViewById(i12).setOnClickListener(new a());
            return;
        }
        if (i11 == 2) {
            ((ImageView) this.f21518b.findViewById(i.status_image)).setImageDrawable(getResources().getDrawable(h.unsupported_device));
            ((TextView) this.f21518b.findViewById(i.status_title)).setText(getString(p.contact_sensor_device_unsupported_title));
            ((TextView) this.f21518b.findViewById(i.status_text)).setText(getString(p.contact_sensor_device_unsupported_desc));
            View view2 = this.f21518b;
            int i13 = i.button;
            ((Button) view2.findViewById(i13)).setText(p.button_understand_uppercase);
            this.f21518b.findViewById(i13).setOnClickListener(new b());
            return;
        }
        if (i11 != 3) {
            return;
        }
        ((ImageView) this.f21518b.findViewById(i.status_image)).setImageDrawable(getResources().getDrawable(h.incompatible_device));
        ((TextView) this.f21518b.findViewById(i.status_title)).setText(getString(p.smart_bulb_zigbee_unknown_device));
        ((TextView) this.f21518b.findViewById(i.status_text)).setText(getString(p.smart_bulb_zigbee_unknown_device_detail));
        View view3 = this.f21518b;
        int i14 = i.button;
        ((Button) view3.findViewById(i14)).setText(p.installation_start_over_uppercase);
        this.f21518b.findViewById(i14).setOnClickListener(new c());
        View view4 = this.f21518b;
        int i15 = i.button_exit;
        ((Button) view4.findViewById(i15)).setText(p.button_exit_setup);
        this.f21518b.findViewById(i15).setVisibility(0);
        this.f21518b.findViewById(i15).setOnClickListener(new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof com.tplink.hellotp.features.setup.iotdevice.a)) {
            throw new IllegalArgumentException("fragment must implement IOTDeviceSetupInterface");
        }
        this.f20838f = (com.tplink.hellotp.features.setup.iotdevice.a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.e("IOTDeviceUnexpectedFragment", "onCreateView");
        this.f21518b = layoutInflater.inflate(j.fragment_iot_device_unexpected, viewGroup, false);
        ud();
        yd();
        return this.f21518b;
    }
}
