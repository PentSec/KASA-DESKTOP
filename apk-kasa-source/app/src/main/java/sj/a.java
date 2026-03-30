package sj;

import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.SkipFreeTrialBottomSheet;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.freetrialfeaturepage.FreeTrialFeaturesFragment;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.welcomepage.KasaCareFreeTrialWelcomeFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaCareFreeTrialFlowController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\u0010"}, d2 = {"Lsj/a;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/welcomepage/KasaCareFreeTrialWelcomeFragment$b;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$b;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/SkipFreeTrialBottomSheet$b;", "Lpf0/j;", "e", "a", "b", "O", "c", "d", "Lsj/a$a;", "Lsj/a$a;", "flowControllerDelegate", "<init>", "(Lsj/a$a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements KasaCareFreeTrialWelcomeFragment.b, FreeTrialFeaturesFragment.b, SkipFreeTrialBottomSheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0726a flowControllerDelegate;

    /* JADX INFO: renamed from: sj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KasaCareFreeTrialFlowController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Lsj/a$a;", "", "Lpf0/j;", "Ad", "vg", "F4", "O", "J1", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface InterfaceC0726a {
        void Ad();

        void F4();

        void J1();

        void O();

        void vg();
    }

    public a(InterfaceC0726a flowControllerDelegate) {
        j.h(flowControllerDelegate, "flowControllerDelegate");
        this.flowControllerDelegate = flowControllerDelegate;
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.freetrialfeaturepage.FreeTrialFeaturesFragment.b
    public void O() {
        this.flowControllerDelegate.O();
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.welcomepage.KasaCareFreeTrialWelcomeFragment.b
    public void a() {
        this.flowControllerDelegate.vg();
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.freetrialfeaturepage.FreeTrialFeaturesFragment.b
    public void b() {
        this.flowControllerDelegate.F4();
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.SkipFreeTrialBottomSheet.b
    public void c() {
        this.flowControllerDelegate.J1();
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.SkipFreeTrialBottomSheet.b
    public void d() {
        this.flowControllerDelegate.F4();
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.welcomepage.KasaCareFreeTrialWelcomeFragment.b
    public void e() {
        this.flowControllerDelegate.Ad();
    }
}
