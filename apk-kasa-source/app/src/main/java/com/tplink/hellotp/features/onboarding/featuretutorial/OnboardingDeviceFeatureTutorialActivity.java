package com.tplink.hellotp.features.onboarding.featuretutorial;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import wi.a;

/* JADX INFO: loaded from: classes3.dex */
public class OnboardingDeviceFeatureTutorialActivity extends AbstractFeatureTutorialActivity {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f18789y = "OnboardingDeviceFeatureTutorialActivity";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private AddDeviceViewType f18790w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private DeviceContext f18791x;

    private void Eh() {
        b bVarA;
        if (getIntent() == null || (bVarA = d.a(getIntent())) == null) {
            return;
        }
        this.f18790w = bVarA.e0();
        this.f18791x = (DeviceContext) bVarA.getData();
    }

    public static void Fh(Activity activity, b bVar) {
        Intent intent = new Intent(activity, (Class<?>) OnboardingDeviceFeatureTutorialActivity.class);
        d.c(intent, bVar);
        activity.startActivityForResult(intent, AbstractFeatureTutorialActivity.f17693v);
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int iUh = uh();
        if (zh(iUh)) {
            r.a(f18789y, "Page: " + iUh + " is handling back press.");
        }
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Eh();
        Ch();
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity
    @Nullable
    public ih.b vh() {
        return a.a(this.f18790w, this.f18791x);
    }
}
