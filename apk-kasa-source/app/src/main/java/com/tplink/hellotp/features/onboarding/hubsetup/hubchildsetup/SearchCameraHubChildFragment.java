package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup;

import android.content.res.Resources;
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
public class SearchCameraHubChildFragment extends TPFragment implements gj.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f18920i = "SearchCameraHubChildFragment";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f18921k = SearchCameraHubChildFragment.class.getSimpleName() + ".ADD_DEVICE_VIEW_TYPE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AddDeviceViewType f18922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnboardingLoadingUIResourceResolver f18923g;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18924a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f18924a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18924a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static SearchCameraHubChildFragment ud(AddDeviceViewType addDeviceViewType) {
        SearchCameraHubChildFragment searchCameraHubChildFragment = new SearchCameraHubChildFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f18921k, addDeviceViewType.getValue());
        searchCameraHubChildFragment.setArguments(bundle);
        return searchCameraHubChildFragment;
    }

    @Nullable
    private String yd(AddDeviceViewType addDeviceViewType, Resources resources) {
        int i11 = a.f18924a[addDeviceViewType.ordinal()];
        if (i11 == 1) {
            return resources.getString(p.kc300_searching_for_your_camera_msg);
        }
        if (i11 != 2) {
            return null;
        }
        return resources.getString(p.kc310_searching_for_your_camera_msg);
    }

    @Override // gj.c
    public String f() {
        return f18920i;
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
        td();
        xk.a aVar = new xk.a(view);
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        this.f18923g = onboardingLoadingUIResourceResolver;
        String strB = onboardingLoadingUIResourceResolver.b(this.f18922f);
        String strA = this.f18923g.a();
        aVar.d(new b.C0802b().f0(getString(p.kc300_searching_for_your_camera_title)).c0(yd(this.f18922f, getResources())).F(strA).M(true).W(strB).X(this.f18923g.c(this.f18922f)).E());
    }

    public void td() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f18921k;
            if (arguments.containsKey(str)) {
                this.f18922f = AddDeviceViewType.fromValue(getArguments().getString(str));
                return;
            }
        }
        this.f18922f = AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD;
    }

    @Override // gj.c
    public void P6(gj.b bVar) {
    }
}
