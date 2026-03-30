package com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.wireinguide.AbstractWireinGuideFragment;
import ll.a;
import ll.b;
import si.c;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ThreeWaySwitchWireInGuideFragment extends AbstractWireinGuideFragment<a> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f20052s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ViewPager f20053v;

    private boolean ce() {
        a aVar = this.f20052s;
        return aVar != null && (aVar.a() || this.f20052s.b());
    }

    public static ThreeWaySwitchWireInGuideFragment de(AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ADD_DEVICE_TYPE", addDeviceViewType.getValue());
        ThreeWaySwitchWireInGuideFragment threeWaySwitchWireInGuideFragment = new ThreeWaySwitchWireInGuideFragment();
        threeWaySwitchWireInGuideFragment.setArguments(bundle);
        return threeWaySwitchWireInGuideFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    public void Ia() {
        Intent intent = OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.EXIT);
        if (getActivity() != null) {
            getActivity().setResult(-1, intent);
            getActivity().finish();
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    /* JADX INFO: renamed from: Wd, reason: merged with bridge method [inline-methods] */
    public a getData() {
        return this.f20052s;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    public void Y4(View view) {
        if (this.f20053v.getCurrentItem() != 15 || ce()) {
            super.Y4(view);
        } else {
            L4(new c(21, true), view);
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    /* JADX INFO: renamed from: fe, reason: merged with bridge method [inline-methods] */
    public void t2(a aVar) {
        this.f20052s = aVar;
    }

    @Override // qi.e
    public qi.c ga(AddDeviceViewType addDeviceViewType) {
        return new b();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f20053v = (ViewPager) view.findViewById(i.view_pager);
    }
}
