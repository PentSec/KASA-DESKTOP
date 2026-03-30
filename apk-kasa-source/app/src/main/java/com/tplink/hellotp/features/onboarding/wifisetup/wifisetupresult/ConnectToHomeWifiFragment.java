package com.tplink.hellotp.features.onboarding.wifisetup.wifisetupresult;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.devices.common.AccessPoint;
import u7.i;
import u7.j;
import x7.l;
import yk.c;
import yk.d;
import yk.e;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectToHomeWifiFragment extends TPFragment implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f19957k = "ConnectToHomeWifiFragment";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f19958o = f19957k + ".EXTRA_KEY_SSID";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AccessPoint f19959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f19960g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f19961i;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ConnectToHomeWifiFragment.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(View view) {
        this.f19961i.G7(this.f19959f);
    }

    public static ConnectToHomeWifiFragment Cd(Bundle bundle) {
        ConnectToHomeWifiFragment connectToHomeWifiFragment = new ConnectToHomeWifiFragment();
        connectToHomeWifiFragment.setArguments(bundle);
        return connectToHomeWifiFragment;
    }

    private void ud() {
        if (getArguments() == null || !getArguments().containsKey(f19958o)) {
            return;
        }
        this.f19959f = (AccessPoint) getArguments().getSerializable(f19958o);
    }

    private boolean yd() {
        if (this.f21517a == null) {
            return false;
        }
        String strW = l.x().w(getActivity());
        return !TextUtils.isEmpty(strW) && strW.equals(this.f19959f.getSsid());
    }

    @Override // yk.d
    public void Xb(c cVar) {
        this.f19961i = cVar;
    }

    @Override // yk.d
    public String f() {
        return f19957k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof e) {
            this.f19960g = (e) activity;
        }
        if (activity instanceof c) {
            this.f19961i = (c) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_connect_to_home_wifi, viewGroup, false);
        ud();
        this.f21518b.setOnTouchListener(new a());
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f21517a.x() && this.f19961i != null && yd()) {
            this.f19961i.G7(this.f19959f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(i.tv_ssid)).setText(this.f19959f.getSsid());
        view.findViewById(i.button_primary).setOnClickListener(new b());
        view.findViewById(i.button_link_text).setOnClickListener(new View.OnClickListener() { // from class: el.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f75266a.Ad(view2);
            }
        });
    }
}
