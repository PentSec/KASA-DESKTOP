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
public class CameraHubChildConnectedFragment extends TPFragment implements gj.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f18887o = "CameraHubChildConnectedFragment";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f18888p = CameraHubChildConnectedFragment.class.getSimpleName() + ".ADD_DEVICE_VIEW_TYPE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gj.b f18889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AddDeviceViewType f18890g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private OnboardingLoadingUIResourceResolver f18891i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f18892k = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraHubChildConnectedFragment.this.f18889f != null) {
                CameraHubChildConnectedFragment.this.f18889f.Gd();
            }
        }
    }

    public static CameraHubChildConnectedFragment yd(AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        CameraHubChildConnectedFragment cameraHubChildConnectedFragment = new CameraHubChildConnectedFragment();
        bundle.putString(f18888p, addDeviceViewType.getValue());
        cameraHubChildConnectedFragment.setArguments(bundle);
        return cameraHubChildConnectedFragment;
    }

    @Override // gj.c
    public void P6(gj.b bVar) {
        this.f18889f = bVar;
    }

    @Override // gj.c
    public String f() {
        return f18887o;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_multi_layer_full_bleed_button_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xk.a aVar = new xk.a(view);
        ud();
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        this.f18891i = onboardingLoadingUIResourceResolver;
        String strB = onboardingLoadingUIResourceResolver.b(this.f18890g);
        aVar.d(new b.C0802b().f0(getString(p.kc300_connect_title)).c0(getString(p.kc300_connect_msg)).F("lottie/postfirmwareupdate/update_succeed.json").W(strB).X(this.f18891i.c(this.f18890g)).V(getString(p.button_next)).M(false).T(this.f18892k).E());
    }

    public void ud() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f18888p;
            if (arguments.containsKey(str)) {
                this.f18890g = AddDeviceViewType.fromValue(getArguments().getString(str));
                return;
            }
        }
        this.f18890g = AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD;
    }
}
