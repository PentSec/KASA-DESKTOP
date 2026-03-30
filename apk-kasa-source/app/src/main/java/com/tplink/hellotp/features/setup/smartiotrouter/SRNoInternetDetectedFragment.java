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
public class SRNoInternetDetectedFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f21000f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRNoInternetDetectedFragment.this.f21000f != null) {
                SRNoInternetDetectedFragment.this.f21000f.f();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRNoInternetDetectedFragment.this.f21000f != null) {
                SRNoInternetDetectedFragment.this.f21000f.le();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRNoInternetDetectedFragment.this.f21000f != null) {
                SRNoInternetDetectedFragment.this.f21000f.E();
            }
        }
    }

    public interface d {
        void E();

        void f();

        void le();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof d) {
            this.f21000f = (d) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_no_internet_detected, viewGroup, false);
        this.f21518b = viewInflate;
        viewInflate.findViewById(i.button_toubleshooting).setOnClickListener(new a());
        this.f21518b.findViewById(i.button_manual_setup).setOnClickListener(new b());
        this.f21518b.findViewById(i.tv_exit_setup).setOnClickListener(new c());
        return this.f21518b;
    }
}
