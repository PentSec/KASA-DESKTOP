package com.tplink.hellotp.features.onboarding.installguide;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.wireinguide.a;
import jj.b;
import lj.e;
import qi.c;
import qi.g;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractInstallGuideFragment extends AbstractPagerContainerFragment implements b, a.InterfaceC0330a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private ViewPager f18975r;

    @Nullable
    private OnboardingFlowControlState Wd() {
        return OnboardingFlowControlState.extractFrom(getActivity().getIntent());
    }

    private void ce() {
        OnboardingFlowControlState onboardingFlowControlStateWd = Wd();
        if (onboardingFlowControlStateWd == null) {
            return;
        }
        if (OnboardingFlowControlState.NAVIGATE_END_OF_STEP.equals(onboardingFlowControlStateWd)) {
            this.f18975r.setCurrentItem(this.f18671g.b().size() - 1);
        } else if (OnboardingFlowControlState.NAVIGATE_CERTAIN_OF_PREV_STEP.equals(onboardingFlowControlStateWd)) {
            int iExtractStepFrom = OnboardingFlowControlState.extractStepFrom(getActivity().getIntent());
            if (iExtractStepFrom >= this.f18671g.b().size()) {
                iExtractStepFrom = 0;
            }
            this.f18975r.setCurrentItem(iExtractStepFrom);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void de(AddDeviceViewType addDeviceViewType) {
        Fragment fragmentB = fl.a.b(addDeviceViewType);
        if (fragmentB == 0) {
            return;
        }
        ((g) fragmentB).q8(this.f18672i);
        if (fragmentB instanceof a) {
            ((a) fragmentB).I4(this);
        }
        Sd(fragmentB, a.K2);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f18975r = (ViewPager) view.findViewById(i.view_pager);
        ce();
    }

    @Override // com.tplink.hellotp.features.onboarding.wireinguide.a.InterfaceC0330a
    public void ta() {
        c cVar;
        ViewPager viewPager = this.f18975r;
        if (viewPager == null || (cVar = this.f18671g) == null) {
            return;
        }
        if (cVar instanceof e) {
            viewPager.setCurrentItem(0);
            if (lj.a.c()) {
                this.f18975r.setCurrentItem(3, false);
                return;
            } else {
                this.f18975r.setCurrentItem(6, false);
                return;
            }
        }
        if ((cVar instanceof rj.a) || (cVar instanceof lj.b)) {
            xb("MODAL_SCREEN_CHECK_LED_BLINK");
        } else {
            this.f18975r.setCurrentItem(cVar.b().size(), false);
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    public boolean xb(String str) {
        if ("MODAL_SCREEN_WIRE_IN_GUIDE".equalsIgnoreCase(str)) {
            de(this.f18670f);
            return true;
        }
        Fragment fragmentF = this.f18671g.f(getContext(), str);
        if (fragmentF == null) {
            return super.xb(str);
        }
        Sd(fragmentF, str);
        return true;
    }
}
