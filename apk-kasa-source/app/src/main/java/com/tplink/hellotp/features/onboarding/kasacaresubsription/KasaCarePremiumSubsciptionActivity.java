package com.tplink.hellotp.features.onboarding.kasacaresubsription;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.kasacare.v3.model.KCPlanType;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: KasaCarePremiumSubsciptionActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016R(\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/KasaCarePremiumSubsciptionActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/a;", "Lcom/tplink/hellotp/features/onboarding/b;", "qh", "Lpf0/j;", "rh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "b4", "onBackPressed", "f", "Lcom/tplink/hellotp/features/onboarding/b;", "getOnboardingContext", "()Lcom/tplink/hellotp/features/onboarding/b;", "setOnboardingContext", "(Lcom/tplink/hellotp/features/onboarding/b;)V", "onboardingContext", "Lcom/tplinkra/iot/devices/DeviceContext;", "g", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lon/c;", "i", "Lon/c;", "activityDelegate", "<init>", "()V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCarePremiumSubsciptionActivity extends TPActivity implements a {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f19130p = pn.a.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19131q = KasaCarePremiumSubsciptionActivity.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.features.onboarding.b<?> onboardingContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private on.c activityDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f19135k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacaresubsription.KasaCarePremiumSubsciptionActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCarePremiumSubsciptionActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/KasaCarePremiumSubsciptionActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "Lpf0/j;", "d", "", "c", "", "REQUEST_CODE", "I", "a", "()I", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "COMMON_PAGE_FRAGMENT_TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a() {
            return KasaCarePremiumSubsciptionActivity.f19130p;
        }

        public final String b() {
            return KasaCarePremiumSubsciptionActivity.f19131q;
        }

        public final boolean c(Activity activity, com.tplink.hellotp.features.onboarding.b<?> onboardingContext) {
            j.h(activity, "activity");
            j.h(onboardingContext, "onboardingContext");
            Object data = onboardingContext.getData();
            if (!(data instanceof DeviceContext)) {
                return false;
            }
            DeviceContext deviceContext = (DeviceContext) data;
            x7.i iVarU = x7.i.u();
            com.tplink.hellotp.features.kasacare.c cVar = (com.tplink.hellotp.features.kasacare.c) iVarU.h().get(com.tplink.hellotp.features.kasacare.c.class);
            r.a(b(), cVar.i());
            if (!t.r("v3", cVar.i(), true)) {
                return false;
            }
            KasaCarePlan kasaCarePlanC = ((com.tplink.hellotp.data.kasacare.d) iVarU.h().get(com.tplink.hellotp.data.kasacare.d.class)).C();
            r.a(b(), JsonUtils.p(kasaCarePlanC));
            if (kasaCarePlanC == null || kasaCarePlanC.isFreeTrial() || !t.p(KCPlanType.account.name(), kasaCarePlanC.getType(), true)) {
                return false;
            }
            HashSet hashSet = new HashSet(kasaCarePlanC.getIncludedDevices());
            r.a(KasaCarePremiumSubsciptionActivity.INSTANCE.b(), JsonUtils.p(hashSet));
            return !hashSet.contains(deviceContext.getDeviceId()) && hashSet.size() < 10;
        }

        public final void d(Activity activity, com.tplink.hellotp.features.onboarding.b<?> onboardingContext) {
            j.h(activity, "activity");
            j.h(onboardingContext, "onboardingContext");
            Intent intent = new Intent(activity, (Class<?>) KasaCarePremiumSubsciptionActivity.class);
            com.tplink.hellotp.features.onboarding.d.c(intent, onboardingContext);
            activity.startActivityForResult(intent, a());
        }

        private Companion() {
        }
    }

    private final com.tplink.hellotp.features.onboarding.b<?> qh() {
        if (getIntent() == null) {
            return null;
        }
        return com.tplink.hellotp.features.onboarding.d.a(getIntent());
    }

    private final void rh() {
        com.tplink.hellotp.data.kasacare.d kasacareRepository = (com.tplink.hellotp.data.kasacare.d) this.f10589a.h().get(com.tplink.hellotp.data.kasacare.d.class);
        DeviceContext deviceContext = this.deviceContext;
        j.g(kasacareRepository, "kasacareRepository");
        KasaCarePremiumSubscriptionFragment kasaCarePremiumSubscriptionFragment = new KasaCarePremiumSubscriptionFragment(deviceContext, kasacareRepository, this);
        on.c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        cVar.o(kasaCarePremiumSubscriptionFragment, KasaCarePremiumSubscriptionFragment.INSTANCE.a());
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacaresubsription.a
    public void b4() {
        com.tplink.hellotp.features.onboarding.b<?> bVar = this.onboardingContext;
        if (bVar != null) {
            Intent intent = new Intent();
            com.tplink.hellotp.features.onboarding.d.c(intent, bVar);
            setResult(-1, intent);
        }
        finish();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tplink.hellotp.features.onboarding.b<?> bVarQh = qh();
        this.onboardingContext = bVarQh;
        Object data = bVarQh != null ? bVarQh.getData() : null;
        this.deviceContext = data instanceof DeviceContext ? (DeviceContext) data : null;
        on.c cVar = new on.c(this, "COMMON_PAGE_FRAGMENT_TAG");
        this.activityDelegate = cVar;
        cVar.i();
        setContentView(u7.j.activity_base_layout);
        rh();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
