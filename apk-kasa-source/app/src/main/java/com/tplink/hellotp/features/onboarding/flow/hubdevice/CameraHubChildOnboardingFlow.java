package com.tplink.hellotp.features.onboarding.flow.hubdevice;

import android.app.Activity;
import com.tplink.hellotp.data.kasacare.d;
import com.tplink.hellotp.features.kasacare.c;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.freeoffering.KasaCareFreeOfferingActivity;
import com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.CameraHubChildSetupActivity;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.KasaCareFreeTrialActivity;
import com.tplink.hellotp.features.onboarding.kasacaresubsription.KasaCarePremiumSubsciptionActivity;
import com.tplink.hellotp.features.onboarding.physicalinstallation.PhysicalInstallationActivity;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubChildOnboardingFlow extends com.tplink.hellotp.features.onboarding.flow.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<OnboardingStep> f18812b = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.hubdevice.CameraHubChildOnboardingFlow.1
        {
            add(OnboardingStep.INSTALL_GUIDE);
            add(OnboardingStep.HUB_CHILD_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
            add(OnboardingStep.PHYSICAL_INSTALLATION);
            add(OnboardingStep.SUCCESSFUL_SETUP);
            add(OnboardingStep.KASA_CARE_FREE_OFFERING_INFO);
            add(OnboardingStep.KASA_CARE_FREE_TRIAL_OPT_IN);
            add(OnboardingStep.KASA_CARE_PREMINUM_OPT_IN);
            add(OnboardingStep.FIRST_TIME_TUTORIAL);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18813a;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            f18813a = iArr;
            try {
                iArr[OnboardingStep.HUB_CHILD_SETUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18813a[OnboardingStep.PHYSICAL_INSTALLATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18813a[OnboardingStep.KASA_CARE_FREE_TRIAL_OPT_IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18813a[OnboardingStep.KASA_CARE_FREE_OFFERING_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18813a[OnboardingStep.KASA_CARE_PREMINUM_OPT_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private boolean o(Activity activity, b bVar) {
        Object data = bVar.getData();
        if (!(data instanceof DeviceContext)) {
            return false;
        }
        i iVarU = i.u();
        d dVar = (d) iVarU.h().get(d.class);
        c cVar = (c) iVarU.h().get(c.class);
        return KasaCareFreeTrialActivity.INSTANCE.b((DeviceContext) data, dVar, cVar);
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public List<OnboardingStep> g() {
        return f18812b;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.a
    protected boolean k(Activity activity, b bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        int i11 = a.f18813a[onboardingStep.ordinal()];
        if (i11 == 1) {
            CameraHubChildSetupActivity.Jh(activity, bVar);
            return true;
        }
        if (i11 == 2) {
            PhysicalInstallationActivity.uh(activity, ((DeviceContext) bVar.getData()).getDeviceId(), true);
            return true;
        }
        if (i11 == 3) {
            if (!o(activity, bVar)) {
                return false;
            }
            KasaCareFreeTrialActivity.INSTANCE.c(activity, bVar);
            return true;
        }
        if (i11 == 4) {
            KasaCareFreeOfferingActivity.Companion companion = KasaCareFreeOfferingActivity.INSTANCE;
            if (!companion.c(activity, bVar)) {
                return false;
            }
            companion.d(activity, bVar);
            return true;
        }
        if (i11 != 5) {
            return super.k(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
        KasaCarePremiumSubsciptionActivity.Companion companion2 = KasaCarePremiumSubsciptionActivity.INSTANCE;
        if (!companion2.c(activity, bVar)) {
            return false;
        }
        companion2.d(activity, bVar);
        return true;
    }
}
