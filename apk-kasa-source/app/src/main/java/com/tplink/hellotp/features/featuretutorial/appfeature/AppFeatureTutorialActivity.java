package com.tplink.hellotp.features.featuretutorial.appfeature;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.tpanalytics.a;
import com.tplink.hellotp.tpanalytics.b;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes3.dex */
public class AppFeatureTutorialActivity extends AbstractFeatureTutorialActivity {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private DeviceContext f17709w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f17710x;

    private void Eh() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        if (extras.containsKey("EXTRA_DEVICE_CONTEXT")) {
            this.f17709w = (DeviceContext) Utils.C(extras.getString("EXTRA_DEVICE_CONTEXT"), DeviceContextImpl.class);
        }
        this.f17710x = extras.getString("EXTRA_ADD_FEATURE_TYPE");
    }

    private static Intent Fh(Context context, @Nullable DeviceContext deviceContext, String str) {
        Intent intent = new Intent(context, (Class<?>) AppFeatureTutorialActivity.class);
        if (deviceContext != null) {
            intent.putExtra("EXTRA_DEVICE_CONTEXT", Utils.A0(deviceContext));
        }
        intent.putExtra("EXTRA_ADD_FEATURE_TYPE", str);
        return intent;
    }

    public static Intent Gh(Context context, String str) {
        return Fh(context, null, str);
    }

    public static void Hh(Activity activity, @Nullable DeviceContext deviceContext, String str) {
        activity.startActivity(Fh(activity, deviceContext, str));
    }

    public static void Ih(Activity activity, @Nullable DeviceContext deviceContext, String str, int i11) {
        activity.startActivityForResult(Fh(activity, deviceContext, str), i11);
    }

    private void Jh() {
        String str = "LIGHT_PRESETS".equalsIgnoreCase(this.f17710x) ? "presets" : "";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a.c(b.c().i("device_feature_tutorial_begin").e("feature", str).g(AnalyticsUtil.a(this.f17709w)).h());
        a.e(b.c().i("device_feature_tutorial_end").e("feature", str).g(AnalyticsUtil.a(this.f17709w)).h());
    }

    private void Kh() {
        String str = "LIGHT_PRESETS".equalsIgnoreCase(this.f17710x) ? "presets" : "";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a.a(b.c().i("device_feature_tutorial_end").e("feature", str).c("exit_page", uh()).h());
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Eh();
        Jh();
        Ch();
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity
    protected void th() {
        Kh();
        super.th();
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity
    @Nullable
    public ih.b vh() {
        return jh.b.a(this.f17709w, this.f17710x);
    }
}
