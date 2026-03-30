package com.tplink.hellotp.features.setup.smartiotrouter;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRInternetTroubleshootFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f20997f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRInternetTroubleshootFragment.this.f20997f != null) {
                SRInternetTroubleshootFragment.this.f20997f.Ig();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRInternetTroubleshootFragment.this.f20997f != null) {
                SRInternetTroubleshootFragment.this.f20997f.ve();
            }
        }
    }

    public interface c {
        void Ig();

        void ve();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof c) {
            this.f20997f = (c) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_sr_internet_troubleshooting, viewGroup, false);
        this.f21518b = viewInflate;
        viewInflate.findViewById(i.iv_exit_troubleshooting).setOnClickListener(new a());
        this.f21518b.findViewById(i.btn_connect_again).setOnClickListener(new b());
        return this.f21518b;
    }
}
