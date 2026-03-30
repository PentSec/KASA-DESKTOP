package com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.SkipFreeTrialBottomSheet;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.freetrialfeaturepage.FreeTrialFeaturesFragment;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.web.FreeTrialWebActivity;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.welcomepage.KasaCareFreeTrialWelcomeFragment;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import on.c;
import sj.a;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: KasaCareFreeTrialActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001.B\u0007¢\u0006\u0004\b+\u0010,J\u000e\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\"\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014R(\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/KasaCareFreeTrialActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lsj/a$a;", "Lcom/tplink/hellotp/features/onboarding/b;", "ph", "Lpf0/j;", "rh", "oh", "th", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onBackPressed", "Ad", "vg", "F4", "O", "J1", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "f", "Lcom/tplink/hellotp/features/onboarding/b;", "getOnboardingContext", "()Lcom/tplink/hellotp/features/onboarding/b;", "setOnboardingContext", "(Lcom/tplink/hellotp/features/onboarding/b;)V", "onboardingContext", "Lon/c;", "g", "Lon/c;", "activityDelegate", "Lsj/a;", "i", "Lsj/a;", "qh", "()Lsj/a;", "sh", "(Lsj/a;)V", "flowController", "<init>", "()V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeTrialActivity extends TPActivity implements a.InterfaceC0726a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f19094p = pn.a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b<?> onboardingContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private c activityDelegate;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public a flowController;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f19098k = new LinkedHashMap();

    private final void oh() {
        KasaCareFreeTrialWelcomeFragment.Companion companion = KasaCareFreeTrialWelcomeFragment.INSTANCE;
        KasaCareFreeTrialWelcomeFragment kasaCareFreeTrialWelcomeFragmentB = companion.b(qh());
        c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        cVar.o(kasaCareFreeTrialWelcomeFragmentB, companion.a());
    }

    private final b<?> ph() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    private final void rh() {
        oh();
    }

    private final void th() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        SkipFreeTrialBottomSheet.Companion companion = SkipFreeTrialBottomSheet.INSTANCE;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(companion.a());
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = companion.b(qh());
        }
        BottomSheetDialogFragment bottomSheetDialogFragment = fragmentFindFragmentByTag instanceof BottomSheetDialogFragment ? (BottomSheetDialogFragment) fragmentFindFragmentByTag : null;
        boolean z11 = false;
        if (bottomSheetDialogFragment != null && !bottomSheetDialogFragment.isAdded()) {
            z11 = true;
        }
        if (z11) {
            bottomSheetDialogFragment.show(getSupportFragmentManager(), companion.a());
        }
    }

    @Override // sj.a.InterfaceC0726a
    public void Ad() {
        String string = getString(p.kasa_care_exclusive_features);
        j.g(string, "getString(R.string.kasa_care_exclusive_features)");
        String string2 = getString(p.button_sign_up);
        j.g(string2, "getString(R.string.button_sign_up)");
        String string3 = getString(p.text_no_thanks);
        j.g(string3, "getString(R.string.text_no_thanks)");
        FreeTrialFeaturesFragment freeTrialFeaturesFragmentA = FreeTrialFeaturesFragment.INSTANCE.a(qh(), new FreeTrialFeaturesFragment.ViewModel(string, string2, string3));
        c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        cVar.o(freeTrialFeaturesFragmentA, "TRY_FOR_FREE_FRAGMENT_TAG");
    }

    @Override // sj.a.InterfaceC0726a
    public void F4() {
        b<?> bVar = this.onboardingContext;
        Object data = bVar != null ? bVar.getData() : null;
        if ((data instanceof DeviceContext ? (DeviceContext) data : null) != null) {
            FreeTrialWebActivity.INSTANCE.b(this);
        }
    }

    @Override // sj.a.InterfaceC0726a
    public void J1() {
        b<?> bVar = this.onboardingContext;
        if (bVar != null) {
            Intent intent = new Intent();
            d.c(intent, bVar);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // sj.a.InterfaceC0726a
    public void O() {
        th();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1) {
            J1();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        c cVar = this.activityDelegate;
        c cVar2 = null;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        if (cVar.j(i.content)) {
            return;
        }
        c cVar3 = this.activityDelegate;
        if (cVar3 == null) {
            j.y("activityDelegate");
        } else {
            cVar2 = cVar3;
        }
        cVar2.n();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        sh(new a(this));
        this.onboardingContext = ph();
        c cVar = new c(this, "COMMON_PAGE_FRAGMENT_TAG");
        this.activityDelegate = cVar;
        cVar.i();
        setContentView(u7.j.activity_base_layout);
        rh();
    }

    public final a qh() {
        a aVar = this.flowController;
        if (aVar != null) {
            return aVar;
        }
        j.y("flowController");
        return null;
    }

    public final void sh(a aVar) {
        j.h(aVar, "<set-?>");
        this.flowController = aVar;
    }

    @Override // sj.a.InterfaceC0726a
    public void vg() {
        String string = getString(p.kasa_care_missing_a_lot);
        j.g(string, "getString(R.string.kasa_care_missing_a_lot)");
        String string2 = getString(p.button_try_for_free);
        j.g(string2, "getString(R.string.button_try_for_free)");
        String string3 = getString(p.text_no_thanks);
        j.g(string3, "getString(R.string.text_no_thanks)");
        FreeTrialFeaturesFragment freeTrialFeaturesFragmentA = FreeTrialFeaturesFragment.INSTANCE.a(qh(), new FreeTrialFeaturesFragment.ViewModel(string, string2, string3));
        c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        cVar.o(freeTrialFeaturesFragmentA, "NOT_NOW_FRAGMENT_TAG");
    }
}
