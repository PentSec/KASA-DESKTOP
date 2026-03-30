package com.tplink.iot.kasadevices.ftt;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity;
import com.tplink.hellotp.util.r;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import ih.b;
import zr.a;

/* JADX INFO: loaded from: classes4.dex */
public class KasaDeviceFeatureTutorialActivity extends AbstractFeatureTutorialActivity {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f42507x = "KasaDeviceFeatureTutorialActivity";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private BaseALIoTDevice f42508w;

    private void Eh() {
        if (getIntent() != null && getIntent().hasExtra("EXTRA_KEY_DEVICE_ID")) {
            this.f42508w = TPIoTClientManager.W0(getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID"));
        }
    }

    public static void Fh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) KasaDeviceFeatureTutorialActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", str);
        activity.startActivityForResult(intent, AbstractFeatureTutorialActivity.f17693v);
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int iUh = uh();
        if (zh(iUh)) {
            r.a(f42507x, "Page: " + iUh + " is handling back press.");
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Eh();
        Ch();
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity
    @Nullable
    public b vh() {
        return a.a(this.f42508w);
    }
}
