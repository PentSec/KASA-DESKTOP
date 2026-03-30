package com.tplink.hellotp.features.setup.smartiotrouter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRConfigProgressFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceType f20967f;

    private void ud() {
        int identifier = getResources().getIdentifier(this.f20967f.toString().toLowerCase() + "_config_progress_title", "string", getActivity().getPackageName());
        int identifier2 = getResources().getIdentifier(this.f20967f.toString().toLowerCase() + "_config_progress_desc", "string", getActivity().getPackageName());
        if (identifier != 0) {
            ((TextView) this.f21518b.findViewById(i.connecting_title)).setText(identifier);
        }
        if (identifier2 != 0) {
            ((TextView) this.f21518b.findViewById(i.connecting_text)).setText(identifier2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_config_progress, viewGroup, false);
        ud();
        return this.f21518b;
    }

    public void td(DeviceType deviceType) {
        this.f20967f = deviceType;
    }
}
