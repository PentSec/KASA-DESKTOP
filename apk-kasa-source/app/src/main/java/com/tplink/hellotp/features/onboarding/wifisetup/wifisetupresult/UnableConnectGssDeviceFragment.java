package com.tplink.hellotp.features.onboarding.wifisetup.wifisetupresult;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.wifisetup.wifisetupresult.UnableConnectGssDeviceFragment;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;
import u7.p;
import xk.b;
import yk.c;
import yk.d;

/* JADX INFO: loaded from: classes3.dex */
public class UnableConnectGssDeviceFragment extends TPFragment implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f19964k = "UnableConnectGssDeviceFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f19965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f19966g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f19967i = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnableConnectGssDeviceFragment.this.f19965f != null) {
                UnableConnectGssDeviceFragment.this.f19965f.k2();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnableConnectGssDeviceFragment.this.f19965f != null) {
                UnableConnectGssDeviceFragment.this.f19965f.P2();
            }
        }
    }

    private void Ad(View view) {
        ((TextView) view.findViewById(i.text_bullet_four_text)).setText(getString(p.wifi_setup_unable_to_connect_bullet_three_text, getString(p.wifi_setup_unable_to_connect_bullet_three_text_placeholder)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean yd(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // yk.d
    public void Xb(c cVar) {
        this.f19965f = cVar;
    }

    @Override // yk.d
    public String f() {
        return f19964k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof c) {
            this.f19965f = (c) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
        viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: el.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return UnableConnectGssDeviceFragment.yd(view, motionEvent);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xk.a aVar = new xk.a(view);
        aVar.d(new b.C0802b().f0(getString(p.unable_add_discoveryed_device)).I(j.unable_connect_gss_device_content).V(getString(p.unable_to_connect_try_again)).L(getString(p.button_exit_setup)).T(this.f19966g).J(this.f19967i).E());
        View viewG = aVar.g();
        if (viewG != null) {
            Ad(viewG);
        }
    }
}
