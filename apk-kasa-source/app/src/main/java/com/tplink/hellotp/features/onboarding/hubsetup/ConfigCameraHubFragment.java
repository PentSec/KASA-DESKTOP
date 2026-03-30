package com.tplink.hellotp.features.onboarding.hubsetup;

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
public class ConfigCameraHubFragment extends TPFragment implements fj.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f18849g = "ConfigCameraHubFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f18850i = ConfigCameraHubFragment.class.getSimpleName() + "EXTRA_ADD_VIEW_DEVICE_TYPE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OnboardingLoadingUIResourceResolver f18851f;

    public static ConfigCameraHubFragment ud(Bundle bundle) {
        ConfigCameraHubFragment configCameraHubFragment = new ConfigCameraHubFragment();
        configCameraHubFragment.setArguments(bundle);
        return configCameraHubFragment;
    }

    @Override // fj.b
    public String f() {
        return f18849g;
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
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        this.f18851f = onboardingLoadingUIResourceResolver;
        String strB = onboardingLoadingUIResourceResolver.b(td());
        String strA = this.f18851f.a();
        aVar.d(new b.C0802b().f0(getString(p.kh300_config_hub_title)).c0(getString(p.kh300_config_hub_msg)).F(strA).M(true).W(strB).X(this.f18851f.c(td())).E());
    }

    public AddDeviceViewType td() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f18850i;
            if (arguments.containsKey(str)) {
                return AddDeviceViewType.fromValue(getArguments().getString(str));
            }
        }
        return AddDeviceViewType.DEVICE_CAMERA_HUB;
    }

    @Override // fj.b
    public void Ic(fj.a aVar) {
    }
}
