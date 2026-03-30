package com.tplink.hellotp.features.appsettings;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libtpmediastatistics.SSLClient;
import ha.d;
import ha.e;
import ha.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LocationTimeMenuFragment extends AbstractMvpFragment<e, d> implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private w7.a f12139i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LocationTimeMenuFragment.this.f12139i.t4();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LocationTimeMenuFragment.this.f12139i.Wf();
        }
    }

    private void Ed() {
        this.f21518b.findViewById(i.location_panel).setOnClickListener(new a());
        this.f21518b.findViewById(i.time_zone_panel).setOnClickListener(new b());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public d i1() {
        return new f(this.f21517a);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.app_settings_location_and_time);
    }

    @Override // ha.e
    public void d0(String str) {
        ((TextView) this.f21518b.findViewById(i.time_zone_text)).setText(str);
    }

    @Override // ha.e
    public void d5(String str) {
        ((TextView) this.f21518b.findViewById(i.location_text)).setText(getString(p.location_and_time_last_sync_time, "") + SSLClient.WHITE_SPACE + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof w7.a)) {
            throw new IllegalArgumentException("Activity must implement HomeActivityListener");
        }
        this.f12139i = (w7.a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_location_time_menu, viewGroup, false);
        Ed();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((d) this.f22611g).i4();
        ((d) this.f22611g).E();
    }
}
