package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver;
import com.tplink.hellotp.fragment.TPFragment;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class RefreshHubsStatusFragment extends TPFragment implements gj.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f18916i = "RefreshHubsStatusFragment";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f18917k = RefreshHubsStatusFragment.class.getSimpleName() + "_ADD_DEVICE_VIEW_TYPE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AddDeviceViewType f18918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnboardingLoadingUIResourceResolver f18919g;

    public static RefreshHubsStatusFragment ud(AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString(f18917k, addDeviceViewType.getValue());
        RefreshHubsStatusFragment refreshHubsStatusFragment = new RefreshHubsStatusFragment();
        refreshHubsStatusFragment.setArguments(bundle);
        return refreshHubsStatusFragment;
    }

    @Override // gj.c
    public String f() {
        return f18916i;
    }

    @Override // pn.d
    public boolean onBackPressed() {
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
        this.f18919g = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        td();
        String strB = this.f18919g.b(this.f18918f);
        String strA = this.f18919g.a();
        AddDeviceViewType parentAddDevceTypeFrom = AddDeviceViewType.getParentAddDevceTypeFrom(this.f18918f);
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = this.f18919g;
        if (parentAddDevceTypeFrom == null) {
            parentAddDevceTypeFrom = this.f18918f;
        }
        aVar.d(new b.C0802b().f0(getString(p.kc300_searching_available_hubs_title)).F(strA).M(true).W(strB).X(onboardingLoadingUIResourceResolver.c(parentAddDevceTypeFrom)).E());
    }

    public void td() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f18917k;
            if (arguments.containsKey(str)) {
                this.f18918f = AddDeviceViewType.fromValue(getArguments().getString(str));
                return;
            }
        }
        this.f18918f = AddDeviceViewType.DEVICE_CAMERA_HUB;
    }

    @Override // gj.c
    public void P6(gj.b bVar) {
    }
}
