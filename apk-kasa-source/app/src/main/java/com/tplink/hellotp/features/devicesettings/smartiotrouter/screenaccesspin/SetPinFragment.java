package com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.PinView;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SetPinFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PinView f17484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ch.a f17485g;

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof SRSetPinActivity) {
            this.f17485g = (SRSetPinActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_set_pin, viewGroup, false);
        this.f21518b = viewInflate;
        PinView pinView = (PinView) viewInflate.findViewById(i.layout_access_pin);
        this.f17484f = pinView;
        pinView.setAccessPinListener(this.f17485g);
        this.f17484f.e();
        return this.f21518b;
    }
}
