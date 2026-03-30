package com.tplink.hellotp.features.onboarding.kasacarefreetrial;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.data.kasacare.e;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.AddDeviceToFreeTrialFragment;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.web.FreeTrialWebActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import u7.i;

/* JADX INFO: compiled from: KasaCareFreeTrialActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0001\u001cB\u0007¢\u0006\u0004\b-\u0010.J\u000e\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\u000b\u001a\u00020\tH\u0014J\b\u0010\f\u001a\u00020\u0003H\u0017J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\"\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0018\u001a\u00020\tH\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\tH\u0016R(\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/KasaCareFreeTrialActivity;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpActivity;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/d;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/c;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment$a;", "Lcom/tplink/hellotp/features/onboarding/b;", "vh", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "onStart", "uh", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "freeTrialPlan", "O2", "R6", "J1", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "onBackPressed", "j3", "", NotificationCompat.CATEGORY_MESSAGE, "a", "O", "k", "Lcom/tplink/hellotp/features/onboarding/b;", "getOnboardingContext", "()Lcom/tplink/hellotp/features/onboarding/b;", "setOnboardingContext", "(Lcom/tplink/hellotp/features/onboarding/b;)V", "onboardingContext", "Lon/c;", "o", "Lon/c;", "activityDelegate", "Lcom/tplinkra/iot/devices/DeviceContext;", "p", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "()V", "r", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeTrialActivity extends AbstractMvpActivity<d, c> implements d, AddDeviceToFreeTrialFragment.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f19069s = pn.a.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.features.onboarding.b<?> onboardingContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private on.c activityDelegate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f19073q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacarefreetrial.KasaCareFreeTrialActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareFreeTrialActivity.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004J\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/KasaCareFreeTrialActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "Lpf0/j;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareRepository", "Lcom/tplink/hellotp/features/kasacare/c;", "kasaCareInfoPersistence", "", "b", "", "REQUEST_CODE", "I", "a", "()I", "", "ALERT_DIALOG_TAG", "Ljava/lang/String;", "COMMON_PAGE_FRAGMENT_TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final int a() {
            return KasaCareFreeTrialActivity.f19069s;
        }

        public final boolean b(DeviceContext deviceContext, com.tplink.hellotp.data.kasacare.d kasaCareRepository, com.tplink.hellotp.features.kasacare.c kasaCareInfoPersistence) {
            j.h(deviceContext, "deviceContext");
            j.h(kasaCareRepository, "kasaCareRepository");
            j.h(kasaCareInfoPersistence, "kasaCareInfoPersistence");
            boolean zA = e.a(kasaCareRepository);
            KasaCarePlan kasaCarePlanC = kasaCareRepository.C();
            if (!zA || !t.r("v3", kasaCareInfoPersistence.i(), true)) {
                return false;
            }
            if (kasaCarePlanC == null) {
                return true;
            }
            return !new HashSet(kasaCarePlanC.getIncludedDevices()).contains(deviceContext.getDeviceId());
        }

        public final void c(Activity activity, com.tplink.hellotp.features.onboarding.b<?> onboardingContext) {
            j.h(activity, "activity");
            j.h(onboardingContext, "onboardingContext");
            Intent intent = new Intent(activity, (Class<?>) KasaCareFreeTrialActivity.class);
            com.tplink.hellotp.features.onboarding.d.c(intent, onboardingContext);
            activity.startActivityForResult(intent, a());
        }

        private Companion() {
        }
    }

    private final com.tplink.hellotp.features.onboarding.b<?> vh() {
        if (getIntent() == null) {
            return null;
        }
        return com.tplink.hellotp.features.onboarding.d.a(getIntent());
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.d
    public void J1() {
        com.tplink.hellotp.features.onboarding.b<?> bVar = this.onboardingContext;
        if (bVar != null) {
            Intent intent = new Intent();
            com.tplink.hellotp.features.onboarding.d.c(intent, bVar);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.AddDeviceToFreeTrialFragment.a
    public void O() {
        J1();
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.d
    public void O2(KasaCarePlan freeTrialPlan) {
        j.h(freeTrialPlan, "freeTrialPlan");
        if (gh()) {
            AddDeviceToFreeTrialFragment.Companion bVar = AddDeviceToFreeTrialFragment.INSTANCE;
            AddDeviceToFreeTrialFragment addDeviceToFreeTrialFragmentB = bVar.b(this, freeTrialPlan);
            on.c cVar = this.activityDelegate;
            if (cVar == null) {
                j.y("activityDelegate");
                cVar = null;
            }
            cVar.o(addDeviceToFreeTrialFragmentB, bVar.a());
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.d
    public void R6() {
        FreeTrialWebActivity.INSTANCE.b(this);
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f19073q;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.d
    public void a(String msg) {
        j.h(msg, "msg");
        if (gh()) {
            Snackbar.make((FrameLayout) _$_findCachedViewById(i.content), msg, -1).show();
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.AddDeviceToFreeTrialFragment.a
    public void j3() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ((c) this.f22603g).h0(deviceContext);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 || i12 == 0) {
            J1();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tplink.hellotp.features.onboarding.b<?> bVarVh = vh();
        this.onboardingContext = bVarVh;
        Object data = bVarVh != null ? bVarVh.getData() : null;
        this.deviceContext = data instanceof DeviceContext ? (DeviceContext) data : null;
        on.c cVar = new on.c(this, "COMMON_PAGE_FRAGMENT_TAG");
        this.activityDelegate = cVar;
        cVar.i();
        setContentView(u7.j.activity_base_layout);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        c cVar;
        super.onStart();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null || (cVar = (c) this.f22603g) == null) {
            return;
        }
        cVar.d2(deviceContext);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: uh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c i1() {
        com.tplink.hellotp.data.kasacare.d kasaCareRepository = (com.tplink.hellotp.data.kasacare.d) this.f10589a.h().get(com.tplink.hellotp.data.kasacare.d.class);
        CloudClient cloudClient = ClientFactory.getKasaCareV3Client();
        zd0.a appConfig = zd0.a.t(this.f10589a);
        j.g(kasaCareRepository, "kasaCareRepository");
        j.g(cloudClient, "cloudClient");
        j.g(appConfig, "appConfig");
        return new KasaCareFreeTrialPresenter(kasaCareRepository, cloudClient, appConfig);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
