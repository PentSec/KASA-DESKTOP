package com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.PinView;
import com.tplink.hellotp.ui.TextViewPlus;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ConfirmPinFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextViewPlus f17470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PinView f17471g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ch.a f17472i;

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof SRSetPinActivity) {
            this.f17472i = (SRSetPinActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_set_pin, viewGroup, false);
        this.f21518b = viewInflate;
        this.f17470f = (TextViewPlus) viewInflate.findViewById(i.tv_instruction);
        this.f17471g = (PinView) this.f21518b.findViewById(i.layout_access_pin);
        this.f17470f.setText(getString(p.smart_router_confirm_screen_access_pin));
        this.f17471g.setAccessPinListener(this.f17472i);
        this.f17471g.e();
        return this.f21518b;
    }

    public void td() {
        PinView pinView = this.f17471g;
        if (pinView != null) {
            pinView.f();
        }
    }
}
