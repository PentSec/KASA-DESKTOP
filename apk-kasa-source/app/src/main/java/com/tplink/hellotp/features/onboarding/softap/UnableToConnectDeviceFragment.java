package com.tplink.hellotp.features.onboarding.softap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.s;
import sk.k;
import sk.l;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class UnableToConnectDeviceFragment extends TPFragment implements l {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f19588y = "UnableToConnectDeviceFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f19589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f19590g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19591i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f19592k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f19593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f19594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f19595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f19596r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f19597s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f19598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f19599w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f19600x = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnableToConnectDeviceFragment.this.f19589f != null) {
                UnableToConnectDeviceFragment.this.f19589f.a0();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnableToConnectDeviceFragment.this.f19589f != null) {
                UnableToConnectDeviceFragment.this.f19589f.p();
            }
        }
    }

    public static UnableToConnectDeviceFragment Ad(com.tplink.hellotp.features.onboarding.b bVar) {
        UnableToConnectDeviceFragment unableToConnectDeviceFragment = new UnableToConnectDeviceFragment();
        Bundle bundle = new Bundle();
        d.d(bundle, bVar);
        unableToConnectDeviceFragment.setArguments(bundle);
        return unableToConnectDeviceFragment;
    }

    private void Cd() {
        this.f19592k.setText(getString(p.wifi_setup_unable_to_connect_bullet_one_text, this.f19591i.e0().getDisplayString(getContext())));
        this.f19593o.setText(com.tplink.hellotp.features.onboarding.softap.a.a(getContext(), this.f19591i.e0()));
        this.f19594p.setText(getString(p.wifi_setup_unable_to_connect_bullet_three_text, getString(p.wifi_setup_unable_to_connect_bullet_three_text_placeholder)));
    }

    private void Dd() {
        boolean zF = s.f(this.f19591i);
        ImageView imageView = this.f19598v;
        int i11 = h.ic_step_four_icon;
        imageView.setImageResource(i11);
        ImageView imageView2 = this.f19597s;
        if (zF) {
            i11 = h.ic_step_five_icon;
        }
        imageView2.setImageResource(i11);
        View view = this.f19595q;
        if (view != null) {
            view.setVisibility(zF ? 0 : 8);
        }
        View view2 = this.f19596r;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: sk.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    this.f89099a.yd(view3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(View view) {
        w00.a.e(getContext(), s.b(this.f19591i));
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return f19588y;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19589f = kVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f19591i = d.b(getArguments());
        return layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19590g = new xk.a(view);
        this.f19590g.d(new b.C0802b().f0(getString(p.wifi_setup_unable_to_connect_title, this.f19591i.e0().getDisplayString(getContext()))).I(j.view_bullet_points_content).V(getString(p.button_try_again)).L(getString(p.button_exit_setup)).T(this.f19599w).J(this.f19600x).E());
        View viewG = this.f19590g.g();
        if (viewG != null) {
            this.f19592k = (TextView) viewG.findViewById(i.text_bullet_one_text);
            this.f19593o = (TextView) viewG.findViewById(i.text_bullet_two_text);
            this.f19594p = (TextView) viewG.findViewById(i.text_bullet_four_text);
            this.f19597s = (ImageView) viewG.findViewById(i.image_bullet_four_icon);
            this.f19598v = (ImageView) viewG.findViewById(i.image_bullet_five_icon);
            this.f19595q = viewG.findViewById(i.cl_ob_opt);
            this.f19596r = viewG.findViewById(i.text_switch_setup_mode);
        }
        Cd();
        Dd();
    }
}
