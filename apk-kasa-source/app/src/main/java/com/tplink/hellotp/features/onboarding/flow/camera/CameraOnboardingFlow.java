package com.tplink.hellotp.features.onboarding.flow.camera;

import android.app.Activity;
import com.tplink.hellotp.data.kasacare.d;
import com.tplink.hellotp.features.cvrsetting.CVRSettingActivity;
import com.tplink.hellotp.features.kasacare.c;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.freeoffering.KasaCareFreeOfferingActivity;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.KasaCareFreeTrialActivity;
import com.tplink.hellotp.features.onboarding.kasacaresubsription.KasaCarePremiumSubsciptionActivity;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.LegacyPhysicalInstallationActivity;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraOnboardingFlow extends com.tplink.hellotp.features.onboarding.flow.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<OnboardingStep> f18802b = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.camera.CameraOnboardingFlow.1
        {
            add(OnboardingStep.INSTALL_GUIDE);
            add(OnboardingStep.SOFT_AP_SETUP);
            add(OnboardingStep.WI_FI_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
            add(OnboardingStep.CVR_SETTING_SETUP);
            add(OnboardingStep.PHYSICAL_INSTALLATION);
            add(OnboardingStep.SUCCESSFUL_SETUP);
            add(OnboardingStep.KASA_CARE_FREE_OFFERING_INFO);
            add(OnboardingStep.KASA_CARE_FREE_TRIAL_OPT_IN);
            add(OnboardingStep.KASA_CARE_PREMINUM_OPT_IN);
            add(OnboardingStep.FIRMWARE_UPDATE);
            add(OnboardingStep.FIRST_TIME_TUTORIAL);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18803a;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            f18803a = iArr;
            try {
                iArr[OnboardingStep.PHYSICAL_INSTALLATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18803a[OnboardingStep.KASA_CARE_FREE_TRIAL_OPT_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18803a[OnboardingStep.CVR_SETTING_SETUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18803a[OnboardingStep.KASA_CARE_FREE_OFFERING_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18803a[OnboardingStep.KASA_CARE_PREMINUM_OPT_IN.ordinal()] = 5;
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
        return f18802b;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.a
    protected boolean k(Activity activity, b bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        int i11 = a.f18803a[onboardingStep.ordinal()];
        if (i11 == 1) {
            LegacyPhysicalInstallationActivity.Ah(activity, ((DeviceContext) bVar.getData()).getDeviceId(), true);
            return true;
        }
        if (i11 == 2) {
            if (!o(activity, bVar)) {
                return false;
            }
            KasaCareFreeTrialActivity.INSTANCE.c(activity, bVar);
            return true;
        }
        if (i11 == 3) {
            if (!(bVar.getData() instanceof DeviceContext) || !td0.b.m((DeviceContext) bVar.getData(), "traits.devices.ContinuousVideoRecording")) {
                return false;
            }
            CVRSettingActivity.INSTANCE.d(activity, bVar, onboardingFlowControlState);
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
