package com.tplink.hellotp.features.setup.quicksetup;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupActivity;
import com.tplink.hellotp.fragment.TPFragment;
import gm.g;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class NoWifiDetectedFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f20883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Activity f20884g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoWifiDetectedFragment.this.f20883f != null) {
                NoWifiDetectedFragment.this.f20883f.l6(NoWifiDetectedFragment.this.Ad());
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoWifiDetectedFragment.this.f20883f != null) {
                NoWifiDetectedFragment.this.f20883f.f();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoWifiDetectedFragment.this.f20883f instanceof SmartREQuickSetupActivity) {
                ((SmartREQuickSetupActivity) NoWifiDetectedFragment.this.f20884g).V3(((SmartREQuickSetupActivity) NoWifiDetectedFragment.this.getActivity()).Gh(), ((SmartREQuickSetupActivity) NoWifiDetectedFragment.this.getActivity()).Ih(), true, false, false);
            } else if (NoWifiDetectedFragment.this.f20883f instanceof g) {
                ((g) NoWifiDetectedFragment.this.f20884g).f();
            }
        }
    }

    public interface d {
        void f();

        void l6(String str);
    }

    private void Cd() {
        ((TextView) this.f21518b.findViewById(i.tv_desc)).setText(yd());
        this.f21518b.findViewById(i.button_rescan).setOnClickListener(new a());
        this.f21518b.findViewById(i.button_troubleshooting).setOnClickListener(new b());
        this.f21518b.findViewById(i.tv_mannual_setup).setOnClickListener(new c());
    }

    public String Ad() {
        if (getArguments() != null) {
            return getArguments().getString("NoWifiDetectedFragment.TAG_FRAGMENT_SRC");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof d)) {
            throw new IllegalArgumentException("Fragment must implement INoWifiDetectedListener");
        }
        this.f20883f = (d) activity;
        this.f20884g = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_no_wifi, viewGroup, false);
        Cd();
        return this.f21518b;
    }

    public String yd() {
        if (getArguments() != null) {
            return getArguments().getString("NoWifiDetectedFragment.EXTRA_TEXT");
        }
        return null;
    }
}
