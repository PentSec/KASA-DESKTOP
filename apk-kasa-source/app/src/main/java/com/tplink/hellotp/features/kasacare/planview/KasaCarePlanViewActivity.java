package com.tplink.hellotp.features.kasacare.planview;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.kasacare.i;
import com.tplink.hellotp.features.kasacare.planview.a;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCarePlanViewActivity extends TPActivity {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f17892k = KasaCarePlanViewActivity.class.getSimpleName() + "_EXTRA_DEVICE_ID";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f17893o = KasaCarePlanViewActivity.class.getSimpleName() + "_EXTRA_UTM_CONTENT";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private KasaCarePlanView f17894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f17895g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f17896i = "";

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaCarePlanViewActivity.this.onBackPressed();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaCarePlanViewActivity kasaCarePlanViewActivity = KasaCarePlanViewActivity.this;
            i.c(kasaCarePlanViewActivity, kasaCarePlanViewActivity.f17896i);
        }
    }

    private void ph() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.f17896i = extras.getString(f17893o, "");
        String string = extras.getString(f17892k, "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f17895g = this.f10589a.c().z(string);
    }

    public static Intent qh(Context context, DeviceContext deviceContext, String str) {
        Intent intent = new Intent(context, (Class<?>) KasaCarePlanViewActivity.class);
        intent.putExtra(f17892k, deviceContext.getDeviceId());
        intent.putExtra(f17893o, str);
        return intent;
    }

    private com.tplink.hellotp.features.kasacare.planview.a rh() {
        return new a.b().g(getString(p.kc100_ftt_kasa_care_title)).e(getString(p.loc_kasacare_plan_manual_recording_detail)).f(this.f17895g).d();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_kasa_care_plan);
        ph();
        this.f17894f = (KasaCarePlanView) findViewById(u7.i.kasa_care_plan_view);
        findViewById(u7.i.close_icon).setOnClickListener(new a());
        findViewById(u7.i.learn_more_button).setOnClickListener(new b());
        if (this.f17895g != null) {
            this.f17894f.A(rh());
        }
    }
}
