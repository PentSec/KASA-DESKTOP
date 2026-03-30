package com.tplink.hellotp.features.onboarding.flow;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.featuretutorial.OnboardingDeviceFeatureTutorialActivity;
import com.tplink.hellotp.features.onboarding.installguide.InstallGuideActivity;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareActivity;
import com.tplink.hellotp.features.onboarding.roomsetting.RoomSettingActivity;
import com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupActivity;
import com.tplink.hellotp.features.onboarding.softap.SoftAPSetupActivity;
import com.tplink.hellotp.features.onboarding.softble.SoftBleSetupActivity;
import com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupActivity;
import com.tplink.hellotp.features.onboarding.wifisetup.WifiSetupActivity;
import com.tplink.hellotp.features.onboarding.wss.WifiSimpleSetupActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import x7.i;

/* JADX INFO: compiled from: AbstractOnboardingFlow.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18799a = "a";

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.flow.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractOnboardingFlow.java */
    static /* synthetic */ class C0318a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18800a;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            f18800a = iArr;
            try {
                iArr[OnboardingStep.WSS_SETUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18800a[OnboardingStep.INSTALL_GUIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18800a[OnboardingStep.SETTING_SETUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18800a[OnboardingStep.ROOM_SETUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18800a[OnboardingStep.SOFT_AP_SETUP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18800a[OnboardingStep.WI_FI_SETUP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18800a[OnboardingStep.SUCCESSFUL_SETUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18800a[OnboardingStep.FIRMWARE_UPDATE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18800a[OnboardingStep.FIRST_TIME_TUTORIAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18800a[OnboardingStep.SOFT_BLE_SETUP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private boolean h(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        Object data = bVar.getData();
        if (data != null && (data instanceof DeviceContext)) {
            DeviceContext deviceContext = (DeviceContext) data;
            if (deviceContext.getModel() != null && !TextUtils.a(deviceContext.getModel())) {
                List<DeviceContext> listD = i.u().c().D(deviceContext.getModel());
                if (listD != null && listD.size() > 1) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean l(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState, int i11) {
        if (C0318a.f18800a[onboardingStep.ordinal()] != 2) {
            return k(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
        InstallGuideActivity.vh(activity, bVar, onboardingFlowControlState, i11);
        return true;
    }

    private com.tplink.hellotp.features.onboarding.b n(com.tplink.hellotp.features.onboarding.b bVar, OnboardingStep onboardingStep) {
        return new c.b((com.tplink.hellotp.features.onboarding.c) bVar).o(onboardingStep).k();
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public com.tplink.hellotp.features.onboarding.b a(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingFlowControlState onboardingFlowControlState) {
        OnboardingStep onboardingStepK0 = bVar.k0();
        if (onboardingStepK0 == null) {
            return bVar;
        }
        boolean zK = k(activity, bVar, onboardingStepK0, onboardingFlowControlState);
        while (!zK) {
            r.g(f18799a, "Could not launch Activity corresponding to step: " + onboardingStepK0.getValue() + ", try next step");
            OnboardingStep onboardingStepI = i(bVar);
            bVar = n(bVar, onboardingStepI);
            if (onboardingStepI == null) {
                return bVar;
            }
            zK = k(activity, bVar, onboardingStepI, onboardingFlowControlState);
        }
        return bVar;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public com.tplink.hellotp.features.onboarding.b b(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingFlowControlState onboardingFlowControlState) {
        return a(activity, n(bVar, j(bVar)), onboardingFlowControlState);
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public boolean c(com.tplink.hellotp.features.onboarding.b bVar) {
        OnboardingStep onboardingStep = OnboardingStep.SUCCESSFUL_SETUP;
        boolean zEquals = onboardingStep.equals(bVar.k0());
        List<OnboardingStep> listG = g();
        if (listG == null || listG.isEmpty()) {
            return false;
        }
        int iIndexOf = listG.indexOf(onboardingStep);
        return (iIndexOf == -1 || iIndexOf == listG.size() - 1 || !zEquals) ? false : true;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public com.tplink.hellotp.features.onboarding.b d(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingFlowControlState onboardingFlowControlState) {
        return a(activity, n(bVar, i(bVar)), onboardingFlowControlState);
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public OnboardingStep e() {
        return g().get(0);
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public com.tplink.hellotp.features.onboarding.b f(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, @Nullable OnboardingFlowControlState onboardingFlowControlState, int i11) {
        return m(activity, n(bVar, j(bVar)), onboardingFlowControlState, i11);
    }

    @Nullable
    protected OnboardingStep i(com.tplink.hellotp.features.onboarding.b bVar) {
        int i11;
        List<OnboardingStep> listG = g();
        int iIndexOf = listG.indexOf(bVar.k0());
        if (iIndexOf >= 0 && (i11 = iIndexOf + 1) < listG.size()) {
            return listG.get(i11);
        }
        return null;
    }

    @Nullable
    protected OnboardingStep j(com.tplink.hellotp.features.onboarding.b bVar) {
        int i11;
        List<OnboardingStep> listG = g();
        int iIndexOf = listG.indexOf(bVar.k0());
        if (iIndexOf >= 0 && iIndexOf - 1 < listG.size() && i11 >= 0) {
            return listG.get(i11);
        }
        return null;
    }

    protected boolean k(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        switch (C0318a.f18800a[onboardingStep.ordinal()]) {
            case 1:
                WifiSimpleSetupActivity.INSTANCE.b(activity, bVar);
                return true;
            case 2:
                InstallGuideActivity.uh(activity, bVar, onboardingFlowControlState);
                return true;
            case 3:
                SettingSetupActivity.Mh(activity, bVar, onboardingFlowControlState);
                return true;
            case 4:
                RoomSettingActivity.vh(activity, bVar);
                return true;
            case 5:
                SoftAPSetupActivity.Jh(activity, bVar);
                return true;
            case 6:
                WifiSetupActivity.Hh(activity, bVar);
                return true;
            case 7:
                SuccessfulSetupActivity.rh(activity, bVar);
                return true;
            case 8:
                if (Utils.O(bVar.h0(), false)) {
                    return PostSetupFirmwareActivity.sh(activity, bVar);
                }
                return false;
            case 9:
                if (h(activity, bVar)) {
                    return false;
                }
                OnboardingDeviceFeatureTutorialActivity.Fh(activity, bVar);
                return true;
            case 10:
                SoftBleSetupActivity.Dh(activity, bVar);
                return true;
            default:
                r.g(f18799a, "Could not handle onboarding step - " + onboardingStep.getValue());
                return false;
        }
    }

    public com.tplink.hellotp.features.onboarding.b m(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingFlowControlState onboardingFlowControlState, int i11) {
        OnboardingStep onboardingStepK0 = bVar.k0();
        if (onboardingStepK0 == null) {
            return bVar;
        }
        boolean zL = l(activity, bVar, onboardingStepK0, onboardingFlowControlState, i11);
        while (!zL) {
            r.g(f18799a, "Could not launch Activity corresponding to step: " + onboardingStepK0.getValue() + ", try next step");
            OnboardingStep onboardingStepI = i(bVar);
            bVar = n(bVar, onboardingStepI);
            if (onboardingStepI == null) {
                return bVar;
            }
            zL = k(activity, bVar, onboardingStepI, onboardingFlowControlState);
        }
        return bVar;
    }
}
