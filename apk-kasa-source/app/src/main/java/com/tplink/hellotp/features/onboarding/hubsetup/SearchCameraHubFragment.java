package com.tplink.hellotp.features.onboarding.hubsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver;
import com.tplink.hellotp.fragment.TPFragment;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SearchCameraHubFragment extends TPFragment implements fj.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f18858k = "SearchCameraHubFragment";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f18859o = SearchCameraHubFragment.class.getSimpleName() + "EXTRA_ADD_VIEW_DEVICE_TYPE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private fj.a f18860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnboardingLoadingUIResourceResolver f18861g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View.OnClickListener f18862i = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SearchCameraHubFragment.this.f18860f != null) {
                SearchCameraHubFragment.this.f18860f.rc();
            }
        }
    }

    public static SearchCameraHubFragment yd(Bundle bundle) {
        SearchCameraHubFragment searchCameraHubFragment = new SearchCameraHubFragment();
        searchCameraHubFragment.setArguments(bundle);
        return searchCameraHubFragment;
    }

    @Override // fj.b
    public void Ic(fj.a aVar) {
        this.f18860f = aVar;
    }

    @Override // fj.b
    public String f() {
        return f18858k;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        fj.a aVar = this.f18860f;
        if (aVar == null) {
            return true;
        }
        aVar.rc();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_multi_layer_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xk.a aVar = new xk.a(view);
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        this.f18861g = onboardingLoadingUIResourceResolver;
        String strB = onboardingLoadingUIResourceResolver.b(ud());
        String strA = this.f18861g.a();
        aVar.d(new b.C0802b().f0(getString(p.kh300_search_hub_title)).c0(getString(p.kh300_search_hub_msg)).F(strA).M(true).W(strB).X(this.f18861g.c(ud())).S(h.ic_arrow_back).R(this.f18862i).E());
    }

    public AddDeviceViewType ud() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f18859o;
            if (arguments.containsKey(str)) {
                return AddDeviceViewType.fromValue(getArguments().getString(str));
            }
        }
        return AddDeviceViewType.DEVICE_CAMERA_HUB;
    }
}
