package com.tplink.hellotp.features.onboarding.freeoffering;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.data.kasacare.model.KasaCareFreeStorageInfo;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.KasaCareFreeOfferingFragment;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pn.a;
import x7.i;

/* JADX INFO: compiled from: KasaCareFreeOfferingActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0006\u0010\t\u001a\u00020\u0007J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R(\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/freeoffering/KasaCareFreeOfferingActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment$b;", "Lcom/tplink/hellotp/features/onboarding/b;", "ph", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "qh", "w4", "onBackPressed", "f", "Lcom/tplink/hellotp/features/onboarding/b;", "getOnboardingContext", "()Lcom/tplink/hellotp/features/onboarding/b;", "setOnboardingContext", "(Lcom/tplink/hellotp/features/onboarding/b;)V", "onboardingContext", "Lcom/tplinkra/iot/devices/DeviceContext;", "g", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "()V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeOfferingActivity extends TPActivity implements KasaCareFreeOfferingFragment.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f18833o = a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b<?> onboardingContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f18836i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.freeoffering.KasaCareFreeOfferingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareFreeOfferingActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004J\u001a\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/freeoffering/KasaCareFreeOfferingActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "", "b", "Lpf0/j;", "d", "c", "", "REQUEST_CODE", "I", "a", "()I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final boolean b(Activity activity, b<?> onboardingContext) {
            Object data = onboardingContext.getData();
            if (!(data instanceof DeviceContext)) {
                return false;
            }
            com.tplink.hellotp.data.kasacare.b bVar = (com.tplink.hellotp.data.kasacare.b) i.u().h().get(com.tplink.hellotp.data.kasacare.b.class);
            String deviceId = ((DeviceContext) data).getDeviceId();
            j.g(deviceId, "deviceContext.deviceId");
            KasaCareFreeStorageInfo kasaCareFreeStorageInfoConvert = KasaCareFreeStorageInfo.INSTANCE.convert(bVar.x0(deviceId));
            if (kasaCareFreeStorageInfoConvert != null) {
                return Utils.O(kasaCareFreeStorageInfoConvert.isSupported(), false);
            }
            return false;
        }

        public final int a() {
            return KasaCareFreeOfferingActivity.f18833o;
        }

        public final boolean c(Activity activity, b<?> onboardingContext) {
            j.h(activity, "activity");
            j.h(onboardingContext, "onboardingContext");
            return b(activity, onboardingContext);
        }

        public final void d(Activity activity, b<?> onboardingContext) {
            j.h(activity, "activity");
            j.h(onboardingContext, "onboardingContext");
            Intent intent = new Intent(activity, (Class<?>) KasaCareFreeOfferingActivity.class);
            d.c(intent, onboardingContext);
            activity.startActivityForResult(intent, a());
        }

        private Companion() {
        }
    }

    private final b<?> ph() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        b<?> bVarPh = ph();
        this.onboardingContext = bVarPh;
        Object data = bVarPh != null ? bVarPh.getData() : null;
        this.deviceContext = data instanceof DeviceContext ? (DeviceContext) data : null;
        qh();
    }

    public final void qh() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            KasaCareFreeOfferingFragment.Companion companion = KasaCareFreeOfferingFragment.INSTANCE;
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(companion.c());
            if (fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = KasaCareFreeOfferingFragment.Companion.e(companion, deviceContext, this, false, 4, null);
            }
            if (fragmentFindFragmentByTag.isAdded()) {
                getSupportFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commit();
            } else {
                getSupportFragmentManager().beginTransaction().add(u7.i.content, fragmentFindFragmentByTag).commit();
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.KasaCareFreeOfferingFragment.b
    public void w4() {
        b<?> bVar = this.onboardingContext;
        if (bVar != null) {
            Intent intent = new Intent();
            d.c(intent, bVar);
            setResult(-1, intent);
        }
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
