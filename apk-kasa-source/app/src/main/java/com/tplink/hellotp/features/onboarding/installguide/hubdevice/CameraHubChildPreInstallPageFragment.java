package com.tplink.hellotp.features.onboarding.installguide.hubdevice;

import android.os.Bundle;
import android.view.View;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import mj.c;
import qi.f;
import ti.b;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubChildPreInstallPageFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f19049p = CameraHubChildPreInstallPageFragment.class.getSimpleName() + "_ADD_DEVICE_VIEW_TYPE";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AddDeviceViewType f19050o;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19051a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f19051a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private void Od() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f19049p;
            if (arguments.containsKey(str)) {
                this.f19050o = AddDeviceViewType.fromValue(getArguments().getString(str));
            }
        }
    }

    public static CameraHubChildPreInstallPageFragment Sd(b bVar, AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        f.b(bundle, bVar);
        bundle.putString(f19049p, addDeviceViewType.getValue());
        CameraHubChildPreInstallPageFragment cameraHubChildPreInstallPageFragment = new CameraHubChildPreInstallPageFragment();
        cameraHubChildPreInstallPageFragment.setArguments(bundle);
        return cameraHubChildPreInstallPageFragment;
    }

    private AddDeviceViewType Wd() {
        return a.f19051a[this.f19050o.ordinal()] != 1 ? AddDeviceViewType.DEVICE_CAMERA_HUB : AddDeviceViewType.DEVICE_CAMERA_HUB_LITE;
    }

    private void ce() {
        if (a.f19051a[this.f19050o.ordinal()] == 1) {
            com.tplink.hellotp.features.onboarding.installguide.hubdevice.a.INSTANCE.a(true);
        }
        c.k(Boolean.TRUE);
    }

    private void de() {
        String strI = AnalyticsUtil.i(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD);
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("onboarding_begin").e("category", strI).h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("onboarding_end").e("category", strI).h());
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Od();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment
    protected void ud(View view) {
        super.ud(view);
        int id2 = view.getId();
        if (id2 != i.button_link_text) {
            if (id2 == i.button_primary) {
                de();
            }
        } else {
            getActivity().finish();
            AddDeviceViewType addDeviceViewTypeWd = Wd();
            ce();
            OnboardingDeviceActivity.zh(getActivity(), new OnboardingCriteria(addDeviceViewTypeWd.getValue(), false, false, null, null));
        }
    }
}
