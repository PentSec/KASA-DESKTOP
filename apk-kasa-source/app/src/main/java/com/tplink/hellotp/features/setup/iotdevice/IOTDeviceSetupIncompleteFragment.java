package com.tplink.hellotp.features.setup.iotdevice;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceSetupIncompleteFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.setup.iotdevice.a f20810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IncompleteSetupType f20811g;

    public enum IncompleteSetupType {
        NOT_FOUND,
        UNEXPECTED_TYPE
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceSetupIncompleteFragment.this.f20810f.f();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceSetupIncompleteFragment.this.f20810f.Ba();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceSetupIncompleteFragment.this.f20810f.E();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceSetupIncompleteFragment.this.f20810f.Za();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceSetupIncompleteFragment.this.f20810f.Ba();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceSetupIncompleteFragment.this.f20810f.E();
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20818a;

        static {
            int[] iArr = new int[IncompleteSetupType.values().length];
            f20818a = iArr;
            try {
                iArr[IncompleteSetupType.NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20818a[IncompleteSetupType.UNEXPECTED_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void ud() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20811g = (IncompleteSetupType) arguments.getSerializable("IOTDeviceSetupIncompleteFragment.EXTRA_INCOMPLETE_SETUP_STATUS_TYPE");
        }
    }

    private void yd() {
        IncompleteSetupType incompleteSetupType = this.f20811g;
        if (incompleteSetupType == null) {
            return;
        }
        int i11 = g.f20818a[incompleteSetupType.ordinal()];
        if (i11 == 1) {
            this.f21518b.findViewById(i.troubleshooting_button).setOnClickListener(new a());
            this.f21518b.findViewById(i.revisit_instructions_button).setOnClickListener(new b());
            this.f21518b.findViewById(i.button_exit).setOnClickListener(new c());
            this.f21518b.findViewById(i.setup_not_complete_note).setVisibility(8);
            return;
        }
        if (i11 != 2) {
            return;
        }
        ((TextView) this.f21518b.findViewById(i.setup_not_complete_desc)).setText(getString(p.contact_sensor_setup_failed_desc));
        View view = this.f21518b;
        int i12 = i.troubleshooting_button;
        ((Button) view.findViewById(i12)).setText(getString(p.button_continue_anyway_uppercase));
        View view2 = this.f21518b;
        int i13 = i.revisit_instructions_button;
        ((Button) view2.findViewById(i13)).setText(getString(p.button_cancel_and_retry_uppercase));
        this.f21518b.findViewById(i12).setOnClickListener(new d());
        this.f21518b.findViewById(i13).setOnClickListener(new e());
        this.f21518b.findViewById(i.button_exit).setOnClickListener(new f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof com.tplink.hellotp.features.setup.iotdevice.a)) {
            throw new IllegalArgumentException("fragment must implement IOTDeviceSetupInterface");
        }
        this.f20810f = (com.tplink.hellotp.features.setup.iotdevice.a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_iot_device_setup_incomplete, viewGroup, false);
        ud();
        yd();
        return this.f21518b;
    }
}
