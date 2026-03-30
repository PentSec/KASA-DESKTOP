package com.tplink.hellotp.features.onboarding.softap.connecting;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import java.util.concurrent.ExecutorService;
import sk.k;
import sk.l;
import sk.n;
import tk.b;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectingToDeviceFragment extends AbstractMvpFragment<b, tk.a> implements l, b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f19605v = "ConnectingToDeviceFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19606i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private k f19607k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private xk.a f19608o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AppSVGImageView f19609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AppSVGImageView f19610q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private KasaLottieAnimationView f19611r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private OnboardingLoadingUIResourceResolver f19612s;

    public static ConnectingToDeviceFragment Dd(com.tplink.hellotp.features.onboarding.b bVar) {
        ConnectingToDeviceFragment connectingToDeviceFragment = new ConnectingToDeviceFragment();
        Bundle bundle = new Bundle();
        d.d(bundle, bVar);
        connectingToDeviceFragment.setArguments(bundle);
        return connectingToDeviceFragment;
    }

    private void Ed() {
        this.f19611r.setAnimation(this.f19612s.a());
        this.f19611r.o(true);
        this.f19611r.q();
    }

    private void Gd() {
        String strB = this.f19612s.b(this.f19606i.e0());
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        this.f19609p.setImageAsset(strB);
    }

    private void Ld() {
        Gd();
        Ed();
        Od();
    }

    private void Od() {
        String strC = this.f19612s.c(this.f19606i.e0());
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f19610q.setImageAsset(strC);
    }

    @Override // tk.b
    public void A0(String str) {
        k kVar = this.f19607k;
        if (kVar == null || !this.f21519c) {
            return;
        }
        kVar.j(str);
    }

    @Override // tk.b
    public void C0() {
        k kVar = this.f19607k;
        if (kVar == null || !this.f21519c) {
            return;
        }
        kVar.c();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public tk.a i1() {
        return new a(this.f21517a.q(), this.f21517a.c(), new n(getContext(), new OnboardingNetworkChecker()), new tk.d((ExecutorService) this.f21517a.g(), zd0.a.s(getContext())), new Handler(), OnboardingDiscoveryTimeoutPersistence.INSTANCE.a(getContext()));
    }

    @Override // tk.b
    public void J(com.tplink.hellotp.features.onboarding.b bVar) {
        k kVar = this.f19607k;
        if (kVar != null) {
            kVar.h(bVar);
            if (this.f21519c) {
                this.f19607k.b0();
            }
        }
    }

    @Override // tk.b
    public void b0() {
        k kVar = this.f19607k;
        if (kVar == null || !this.f21519c) {
            return;
        }
        kVar.f();
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return f19605v;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19607k = kVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f19606i = d.b(getArguments());
        return layoutInflater.inflate(j.layout_connecting_progress, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getPresenter().b();
        super.onDestroyView();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().D(this.f19606i);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19608o = new xk.a(view);
        this.f19612s = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        this.f19608o.d(new b.C0802b().f0(getString(p.wifi_setup_connecting_to_device_title, this.f19606i.e0().getDisplayString(getContext()))).c0(getString(p.wifi_setup_connecting_to_device_text)).E());
        this.f19609p = (AppSVGImageView) view.findViewById(i.image_svg_background);
        this.f19611r = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        this.f19610q = (AppSVGImageView) view.findViewById(i.image_svg_foreground);
        Ld();
        getPresenter().a();
        getPresenter().g(this.f19606i);
    }

    @Override // tk.b
    public void t0() {
        k kVar = this.f19607k;
        if (kVar == null || !this.f21519c) {
            return;
        }
        kVar.g();
    }
}
