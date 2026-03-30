package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.model.WirelessBand;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class NoWifiDetectedFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WirelessBand f21345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f21346g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoWifiDetectedFragment.this.f21346g != null) {
                NoWifiDetectedFragment.this.f21346g.w();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoWifiDetectedFragment.this.f21346g != null) {
                NoWifiDetectedFragment.this.f21346g.f();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoWifiDetectedFragment.this.f21346g != null) {
                NoWifiDetectedFragment.this.f21346g.j2();
            }
        }
    }

    public interface d {
        void f();

        void j2();

        void w();
    }

    private void yd() {
        TextView textView = (TextView) this.f21518b.findViewById(i.title);
        TextView textView2 = (TextView) this.f21518b.findViewById(i.desc);
        if (this.f21345f == WirelessBand.BAND_2G) {
            textView.setText(p.re_no_2g_detected_title);
            textView2.setText(p.re_no_2g_detected_message);
        } else {
            textView.setText(p.re_no_5g_detected_title);
            textView2.setText(p.re_no_5g_detected_message);
        }
        this.f21518b.findViewById(i.button_rescan).setOnClickListener(new a());
        this.f21518b.findViewById(i.button_troubleshooting).setOnClickListener(new b());
        this.f21518b.findViewById(i.tv_mannual_setup).setOnClickListener(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21346g = (d) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_no_wifi_detected, viewGroup, false);
        yd();
        return this.f21518b;
    }

    public void ud(WirelessBand wirelessBand) {
        this.f21345f = wirelessBand;
    }
}
