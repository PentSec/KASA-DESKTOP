package com.tplink.hellotp.features.onboarding.installguide.common;

import android.animation.Animator;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.airbnb.lottie.e;
import com.airbnb.lottie.o;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.ble.KasaBleAllowActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import qi.g;
import u7.i;
import u7.j;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CustomAnimationModalPagerFragment extends TPFragment implements pn.d, g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f19006s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f19007v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f19008w;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19010g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private xk.b f19011i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private xk.a f19012k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private KasaLottieAnimationView f19013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    d f19014p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private qi.d f19015q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AddDeviceViewType f19016r;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CustomAnimationModalPagerFragment.this.getActivity() == null) {
                return;
            }
            CustomAnimationModalPagerFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements View.OnClickListener {

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                ni.d.e(CustomAnimationModalPagerFragment.this.getActivity());
                CustomAnimationModalPagerFragment.this.j();
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A != CustomAnimationModalPagerFragment.this.f19016r) {
                CustomAnimationModalPagerFragment.this.j();
                return;
            }
            if (ni.d.d(CustomAnimationModalPagerFragment.this.getActivity())) {
                CustomAnimationModalPagerFragment.this.j();
            } else if (z70.b.d()) {
                CustomAnimationModalPagerFragment.this.startActivityForResult(new Intent(CustomAnimationModalPagerFragment.this.getActivity(), (Class<?>) KasaBleAllowActivity.class), 101);
            } else {
                ni.d.f(CustomAnimationModalPagerFragment.this.getActivity(), new a());
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomAnimationModalPagerFragment.this.f19013o.q();
            CustomAnimationModalPagerFragment.this.f19013o.setVisibility(0);
        }
    }

    private class d implements Animator.AnimatorListener {

        class a implements o {
            a() {
            }

            @Override // com.airbnb.lottie.o
            public void a(@Nullable e eVar) {
                if (eVar == null) {
                    return;
                }
                CustomAnimationModalPagerFragment.this.f19013o.setComposition(eVar);
                CustomAnimationModalPagerFragment.this.f19013o.o(true);
                CustomAnimationModalPagerFragment.this.f19013o.q();
            }
        }

        private d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (CustomAnimationModalPagerFragment.this.getActivity() == null) {
                return;
            }
            e.b.a(CustomAnimationModalPagerFragment.this.getActivity(), CustomAnimationModalPagerFragment.this.f19010g, new a());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (CustomAnimationModalPagerFragment.this.getUserVisibleHint()) {
                return;
            }
            CustomAnimationModalPagerFragment.this.f19013o.h();
            CustomAnimationModalPagerFragment.this.f19013o.clearAnimation();
            CustomAnimationModalPagerFragment.this.f19013o.s(CustomAnimationModalPagerFragment.this.f19014p);
        }

        /* synthetic */ d(CustomAnimationModalPagerFragment customAnimationModalPagerFragment, a aVar) {
            this();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    static {
        String simpleName = CustomAnimationModalPagerFragment.class.getSimpleName();
        f19006s = simpleName + ".EXTRA_PAGE_VIEW_MODEL";
        f19007v = simpleName + ".EXTRA_FIRST_ANIMATION_FILE";
        f19008w = simpleName + ".EXTRA_SECOND_LOOP_ANIMATION_FILE";
    }

    private void Cd() {
        if (getArguments() != null) {
            this.f19011i = (xk.b) com.tplink.hellotp.util.o.c(getArguments(), f19006s, xk.b.class);
            Bundle arguments = getArguments();
            String str = f19007v;
            if (arguments.containsKey(str)) {
                this.f19009f = getArguments().getString(str);
            }
            Bundle arguments2 = getArguments();
            String str2 = f19008w;
            if (arguments2.containsKey(str2)) {
                this.f19010g = getArguments().getString(str2);
            }
            if (getArguments().containsKey("EXTRA_ADD_DEVICE_VIEW_TYPE")) {
                this.f19016r = AddDeviceViewType.fromValue(getArguments().getString("EXTRA_ADD_DEVICE_VIEW_TYPE"));
            }
        }
    }

    public static CustomAnimationModalPagerFragment Dd(xk.b bVar, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f19007v, str);
        bundle.putString(f19008w, str2);
        com.tplink.hellotp.util.o.g(bundle, f19006s, bVar);
        CustomAnimationModalPagerFragment customAnimationModalPagerFragment = new CustomAnimationModalPagerFragment();
        customAnimationModalPagerFragment.setArguments(bundle);
        return customAnimationModalPagerFragment;
    }

    public static CustomAnimationModalPagerFragment Ed(xk.b bVar, String str, String str2, AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString(f19007v, str);
        bundle.putString(f19008w, str2);
        com.tplink.hellotp.util.o.g(bundle, f19006s, bVar);
        CustomAnimationModalPagerFragment customAnimationModalPagerFragment = new CustomAnimationModalPagerFragment();
        customAnimationModalPagerFragment.setArguments(bundle);
        return customAnimationModalPagerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        qi.d dVar = this.f19015q;
        if (dVar != null) {
            dVar.A6();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 101 && i12 == -1) {
            j();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Cd();
        return layoutInflater.inflate(j.fragment_common_page_with_animation_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19013o = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        this.f19014p = new d(this, null);
        if (this.f19011i == null) {
            return;
        }
        this.f19012k = new xk.a(view);
        xk.b bVarE = new b.C0802b(this.f19011i).T(new b()).R(new a()).E();
        this.f19011i = bVarE;
        this.f19012k.d(bVarE);
        if (this.f19013o == null || TextUtils.isEmpty(this.f19009f) || TextUtils.isEmpty(this.f19010g)) {
            return;
        }
        this.f19013o.setAnimation(this.f19009f);
        this.f19013o.o(false);
        this.f19013o.d(this.f19014p);
        new Handler().postDelayed(new c(), 100L);
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f19015q = dVar;
    }
}
