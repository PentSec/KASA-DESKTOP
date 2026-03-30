package ej;

import android.app.Activity;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.physicalinstallation.PhysicalInstallationActivity;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartLightStripOnboardingFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J4\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\u0012"}, d2 = {"Lej/b;", "Lcom/tplink/hellotp/features/onboarding/flow/a;", "", "Lcom/tplink/hellotp/features/onboarding/OnboardingStep;", "g", "Landroid/app/Activity;", "activity", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "onboardingStep", "Lcom/tplink/hellotp/features/onboarding/flow/OnboardingFlowControlState;", "flowControlState", "", "k", "<init>", "()V", "b", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends com.tplink.hellotp.features.onboarding.flow.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List<? extends OnboardingStep> f75261c = r.l(OnboardingStep.INSTALL_GUIDE, OnboardingStep.SOFT_AP_SETUP, OnboardingStep.WI_FI_SETUP, OnboardingStep.SETTING_SETUP, OnboardingStep.ROOM_SETUP, OnboardingStep.PHYSICAL_INSTALLATION, OnboardingStep.SUCCESSFUL_SETUP, OnboardingStep.FIRMWARE_UPDATE, OnboardingStep.FIRST_TIME_TUTORIAL);

    /* JADX INFO: renamed from: ej.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartLightStripOnboardingFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0469b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75262a;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            try {
                iArr[OnboardingStep.PHYSICAL_INSTALLATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f75262a = iArr;
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public List<OnboardingStep> g() {
        return f75261c;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.a
    protected boolean k(Activity activity, com.tplink.hellotp.features.onboarding.b<?> onboardingContext, OnboardingStep onboardingStep, OnboardingFlowControlState flowControlState) {
        if ((onboardingStep == null ? -1 : C0469b.f75262a[onboardingStep.ordinal()]) != 1) {
            return super.k(activity, onboardingContext, onboardingStep, flowControlState);
        }
        if (onboardingContext != null) {
            Object data = onboardingContext.getData();
            j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.DeviceContext");
            PhysicalInstallationActivity.uh(activity, ((DeviceContext) data).getDeviceId(), true);
        }
        return true;
    }
}
