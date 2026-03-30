package com.tplink.hellotp.features.onboarding.softble.connecting;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.libbaseui.base.core.AppContext;
import java.util.concurrent.ExecutorService;
import sk.k;
import sk.l;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectingToBLEDeviceFragment extends AbstractMvpFragment<wk.b, wk.a> implements wk.b, l {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f19682v = "ConnectingToBLEDeviceFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19683i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private k f19684k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private xk.a f19685o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AppSVGImageView f19686p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AppSVGImageView f19687q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private KasaLottieAnimationView f19688r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private OnboardingLoadingUIResourceResolver f19689s;

    public static ConnectingToBLEDeviceFragment Dd(com.tplink.hellotp.features.onboarding.b bVar) {
        ConnectingToBLEDeviceFragment connectingToBLEDeviceFragment = new ConnectingToBLEDeviceFragment();
        Bundle bundle = new Bundle();
        d.d(bundle, bVar);
        connectingToBLEDeviceFragment.setArguments(bundle);
        return connectingToBLEDeviceFragment;
    }

    private void Ed() {
        this.f19688r.setAnimation(this.f19689s.a());
        this.f19688r.o(true);
        this.f19688r.q();
    }

    private void Gd() {
        String strB = this.f19689s.b(this.f19683i.e0());
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        this.f19686p.setImageAsset(strB);
    }

    private void Ld() {
        Gd();
        Ed();
        Od();
    }

    private void Od() {
        String strC = this.f19689s.c(this.f19683i.e0());
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f19687q.setImageAsset(strC);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public wk.a i1() {
        return new a(AppContext.f64084c, this.f21517a.c(), new tk.d((ExecutorService) this.f21517a.g(), zd0.a.s(getContext())));
    }

    @Override // wk.b
    public void J(com.tplink.hellotp.features.onboarding.b bVar) {
        k kVar = this.f19684k;
        if (kVar != null) {
            kVar.h(bVar);
            if (this.f21519c) {
                this.f19684k.b0();
            }
        }
    }

    @Override // wk.b
    public void L5() {
        k kVar = this.f19684k;
        if (kVar == null || !this.f21519c) {
            return;
        }
        kVar.f();
    }

    @Override // wk.b
    public void b0() {
        k kVar = this.f19684k;
        if (kVar == null || !this.f21519c) {
            return;
        }
        kVar.f();
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return f19682v;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19684k = kVar;
    }

    @Override // wk.b
    public void o4() {
        k kVar = this.f19684k;
        if (kVar == null || !this.f21519c) {
            return;
        }
        kVar.f();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f19683i = d.b(getArguments());
        return layoutInflater.inflate(j.layout_connecting_progress, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getPresenter().b();
        super.onDestroyView();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19685o = new xk.a(view);
        this.f19689s = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        this.f19685o.d(new b.C0802b().f0(getString(p.connecting_to_ble_device_title, this.f19683i.e0().getDisplayString(getContext()))).c0(getString(p.wifi_setup_connecting_to_device_text)).E());
        this.f19686p = (AppSVGImageView) view.findViewById(i.image_svg_background);
        this.f19688r = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        this.f19687q = (AppSVGImageView) view.findViewById(i.image_svg_foreground);
        Ld();
        getPresenter().a();
        ni.d.e(getActivity());
        getPresenter().g(this.f19683i);
    }
}
