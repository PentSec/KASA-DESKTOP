package com.tplink.smarthome;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.dialogfragment.CheckYourRouterDialogFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import gm.g;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes6.dex */
public class QuickSetupNoNetworkFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f71807f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (QuickSetupNoNetworkFragment.this.f71807f != null) {
                QuickSetupNoNetworkFragment.this.f71807f.e(true);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            new CheckYourRouterDialogFragment().show(QuickSetupNoNetworkFragment.this.getChildFragmentManager(), "SPSetupNoNetworkFragment.TAG_CHECK_ROUTER_DIALOG_FRAGMENT");
        }
    }

    private void ud() {
        DeviceType deviceType;
        g gVar = this.f71807f;
        if (gVar != null && (deviceType = gVar.getDeviceType()) != null) {
            ((TextView) this.f21518b.findViewById(i.tv_suitable_network)).setText(getResources().getString(p.wifi_no_network_message, deviceType.getDisplayString(getContext())));
        }
        this.f21518b.findViewById(i.rescan_button).setOnClickListener(new a());
        this.f21518b.findViewById(i.troubleshooting_button).setOnClickListener(new b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof g) {
            this.f71807f = (g) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_sp_setup_scan_no_network, viewGroup, false);
        ud();
        return this.f21518b;
    }
}
