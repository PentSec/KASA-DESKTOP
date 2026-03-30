package com.tplink.hellotp.features.setup.iotdevice;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.features.setup.iotdevice.IOTDeviceChooseResetTypeFragment;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceTroubleshootingFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.setup.iotdevice.a f20827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f20828g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f20829i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f20830k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f20831o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f20832p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f20833q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f20834r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20835s;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceTroubleshootingFragment.this.f20827f.Ba();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTDeviceTroubleshootingFragment.this.f20827f != null) {
                if (IOTDeviceTroubleshootingFragment.this.f20835s) {
                    IOTDeviceTroubleshootingFragment.this.f20827f.B3(IOTDeviceChooseResetTypeFragment.ResetZDeviceType.TPLINK_Z_DEVICE);
                } else {
                    IOTDeviceTroubleshootingFragment.this.f20827f.ib();
                }
            }
        }
    }

    private void Ad() {
        if (!TextUtils.isEmpty(this.f20828g)) {
            ((TextView) this.f21518b.findViewById(i.tv_tip_title1)).setText(this.f20828g);
        }
        if (!TextUtils.isEmpty(this.f20830k)) {
            ((TextView) this.f21518b.findViewById(i.tv_tip_title2)).setText(this.f20830k);
        }
        if (!TextUtils.isEmpty(this.f20832p)) {
            ((TextView) this.f21518b.findViewById(i.tv_tip_title3)).setText(this.f20832p);
        }
        if (!TextUtils.isEmpty(this.f20829i)) {
            ((TextView) this.f21518b.findViewById(i.tv_tip_message1)).setText(this.f20829i);
        }
        if (!TextUtils.isEmpty(this.f20831o)) {
            ((TextView) this.f21518b.findViewById(i.tv_tip_message2)).setText(this.f20831o);
        }
        if (!TextUtils.isEmpty(this.f20833q)) {
            ((TextView) this.f21518b.findViewById(i.tv_tip_message3)).setText(this.f20833q);
        }
        if (!TextUtils.isEmpty(this.f20834r)) {
            ((TextView) this.f21518b.findViewById(i.reset_device_button)).setText(this.f20834r);
        }
        this.f21518b.findViewById(i.iv_exit_troubleshooting).setOnClickListener(new a());
        this.f21518b.findViewById(i.reset_device_button).setOnClickListener(new b());
    }

    private void yd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20828g = arguments.getString("IOTDeviceTroubleshootingFragment.EXTRA_TITLE_1");
            this.f20830k = arguments.getString("IOTDeviceTroubleshootingFragment.EXTRA_TITLE_2");
            this.f20832p = arguments.getString("IOTDeviceTroubleshootingFragment.EXTRA_TITLE_3");
            this.f20829i = arguments.getString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_1");
            this.f20831o = arguments.getString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_2");
            this.f20833q = arguments.getString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_3");
            this.f20834r = arguments.getString("IOTDeviceTroubleshootingFragment.EXTRA_BUTTON_MESSAGE");
            this.f20835s = arguments.getBoolean("IOTDeviceTroubleshootingFragment.EXTRA_IS_TPLINK_DEVICE");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof com.tplink.hellotp.features.setup.iotdevice.a)) {
            throw new IllegalArgumentException("fragment must implement IOTDeviceSetupInterface");
        }
        this.f20827f = (com.tplink.hellotp.features.setup.iotdevice.a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_iot_device_troubleshooting, viewGroup, false);
        yd();
        Ad();
        return this.f21518b;
    }
}
