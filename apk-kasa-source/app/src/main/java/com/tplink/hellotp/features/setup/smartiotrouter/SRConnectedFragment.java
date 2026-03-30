package com.tplink.hellotp.features.setup.smartiotrouter;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.devices.router.impl.OnboardingStatus;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRConnectedFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    SRQuickSetupActivity f20983f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRConnectedFragment.this.f20983f.Dh();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof SRQuickSetupActivity) {
            this.f20983f = (SRQuickSetupActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_sr_connected, viewGroup, false);
        this.f21518b = viewInflate;
        viewInflate.findViewById(i.btn_detect_internet).setOnClickListener(new a());
        this.f20983f.Ch(OnboardingStatus.CONNECTING_MOBILE);
        return this.f21518b;
    }
}
