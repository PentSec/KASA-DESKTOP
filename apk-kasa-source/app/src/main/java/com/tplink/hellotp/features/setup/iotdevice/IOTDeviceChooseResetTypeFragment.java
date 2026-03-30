package com.tplink.hellotp.features.setup.iotdevice;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceChooseResetTypeFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.setup.iotdevice.a f20776f;

    public enum ResetZDeviceType {
        THIRD_PARTY_ZWAVE,
        THIRD_PARTY_ZIGBEE,
        TPLINK_Z_DEVICE
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTDeviceChooseResetTypeFragment.this.f20776f != null) {
                IOTDeviceChooseResetTypeFragment.this.f20776f.B3(ResetZDeviceType.THIRD_PARTY_ZWAVE);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IOTDeviceChooseResetTypeFragment.this.f20776f.B3(ResetZDeviceType.THIRD_PARTY_ZIGBEE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof com.tplink.hellotp.features.setup.iotdevice.a)) {
            throw new IllegalArgumentException("fragment must implement IOTDeviceSetupInterface");
        }
        this.f20776f = (com.tplink.hellotp.features.setup.iotdevice.a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_iot_device_choose_reset_type, viewGroup, false);
        this.f21518b = viewInflate;
        viewInflate.findViewById(i.layout_reset_zwave).setOnClickListener(new a());
        this.f21518b.findViewById(i.layout_reset_zigbee).setOnClickListener(new b());
        return this.f21518b;
    }
}
