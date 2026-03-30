package com.tplink.hellotp.features.device.detail.smartiotrouter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.fragment.TPFragment;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRTroubleShootFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f14484f = "SRTroubleShootFragment";

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRTroubleShootFragment.this.getActivity() != null) {
                SRTroubleShootFragment.this.getActivity().onBackPressed();
            }
        }
    }

    private void td() {
        Toolbar toolbar = (Toolbar) this.f21518b.findViewById(i.toolbar);
        if (toolbar != null) {
            toolbar.setNavigationIcon(h.close);
            toolbar.setTitle(p.smart_router_device_detail_troubleshoot_title);
            toolbar.setNavigationOnClickListener(new a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_sr_toubleshoot, viewGroup, false);
        td();
        return this.f21518b;
    }
}
