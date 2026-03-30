package com.tplink.iot.kasadevices.onboarding.softap.view.kasahub;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.iot.kasadevices.onboarding.softap.view.common.KasaSoftApStartGuideBaseActivity;
import com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import ts.a;

/* JADX INFO: compiled from: KasaHubSoftApStartGuideActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/KasaHubSoftApStartGuideActivity;", "Lcom/tplink/iot/kasadevices/onboarding/softap/view/common/KasaSoftApStartGuideBaseActivity;", "Lpf0/j;", "Rh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "mh", "Ph", "", "w", "J", "mOnboardingStartTime", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHubSoftApStartGuideActivity extends KasaSoftApStartGuideBaseActivity {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private long mOnboardingStartTime;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f44524x = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.KasaHubSoftApStartGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaHubSoftApStartGuideActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/KasaHubSoftApStartGuideActivity$a;", "", "Landroid/content/Context;", "activity", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context activity, String str) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) KasaHubSoftApStartGuideActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("device_model", str);
            intent.putExtras(bundle);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void Rh() {
        FragmentPagerBaseActivity.hh(this, KasaHubPowerUpFragment.class, null, 2, null);
    }

    public static final void Sh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.softap.view.common.KasaSoftApStartGuideBaseActivity
    protected void Ph() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(a.a(KasaHubCheckLedLightFragment.class));
        if (fragmentFindFragmentByTag instanceof KasaHubCheckLedLightFragment) {
            ((KasaHubCheckLedLightFragment) fragmentFindFragmentByTag).gd();
        }
    }

    @Override // com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity
    protected void mh() {
        lh(KasaHubPowerUpFragment.class);
        lh(KasaHubCheckLedLightFragment.class);
        lh(KasaHubResetDeviceFragment.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.softap.view.common.KasaSoftApStartGuideBaseActivity, com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mOnboardingStartTime = System.currentTimeMillis();
        Rh();
    }
}
