package com.tplink.iot.view.kasaDataMigration;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import androidx.core.view.PointerIconCompat;
import com.google.gson.Gson;
import com.tplink.iot.model.kasaDataMigration.MigrationParamBean;
import com.tplink.iot.view.about.AbsCommonWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.h;
import w10.c;

/* JADX INFO: loaded from: classes5.dex */
public class KasaDataMigrationWebActivity extends AbsCommonWebActivity {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f55278k;

    public class a {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            KasaDataMigrationWebActivity.this.finish();
        }

        @JavascriptInterface
        public String getAppParameters() {
            return KasaDataMigrationWebActivity.this.th();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void postMessage(java.lang.String r5) {
            /*
                r4 = this;
                if (r5 == 0) goto L73
                org.json.b r0 = new org.json.b     // Catch: org.json.JSONException -> L6f
                r0.<init>(r5)     // Catch: org.json.JSONException -> L6f
                java.lang.String r5 = "message"
                java.lang.String r5 = r0.getString(r5)     // Catch: org.json.JSONException -> L6f
                int r0 = r5.hashCode()     // Catch: org.json.JSONException -> L6f
                r1 = -1867169789(0xffffffff90b54003, float:-7.149054E-29)
                r2 = 2
                r3 = 1
                if (r0 == r1) goto L37
                r1 = 3135262(0x2fd71e, float:4.393438E-39)
                if (r0 == r1) goto L2d
                r1 = 102744716(0x61fc28c, float:3.0047507E-35)
                if (r0 == r1) goto L23
                goto L41
            L23:
                java.lang.String r0 = "later"
                boolean r5 = r5.equals(r0)     // Catch: org.json.JSONException -> L6f
                if (r5 == 0) goto L41
                r5 = 0
                goto L42
            L2d:
                java.lang.String r0 = "fail"
                boolean r5 = r5.equals(r0)     // Catch: org.json.JSONException -> L6f
                if (r5 == 0) goto L41
                r5 = r2
                goto L42
            L37:
                java.lang.String r0 = "success"
                boolean r5 = r5.equals(r0)     // Catch: org.json.JSONException -> L6f
                if (r5 == 0) goto L41
                r5 = r3
                goto L42
            L41:
                r5 = -1
            L42:
                java.lang.String r0 = "TAPO_KASA_CLOUD_MERGE_dFrS6"
                if (r5 == 0) goto L55
                if (r5 == r3) goto L4b
                if (r5 == r2) goto L4b
                goto L5e
            L4b:
                j70.i r5 = e70.e.t()     // Catch: org.json.JSONException -> L6f
                java.lang.String r1 = "action_click"
                r5.g(r0, r1)     // Catch: org.json.JSONException -> L6f
                goto L5e
            L55:
                j70.i r5 = e70.e.t()     // Catch: org.json.JSONException -> L6f
                java.lang.String r1 = "action_deny"
                r5.g(r0, r1)     // Catch: org.json.JSONException -> L6f
            L5e:
                com.tplink.iot.view.kasaDataMigration.KasaDataMigrationWebActivity r5 = com.tplink.iot.view.kasaDataMigration.KasaDataMigrationWebActivity.this     // Catch: org.json.JSONException -> L6f
                com.tplink.libbaseui.base.core.r r5 = com.tplink.iot.view.kasaDataMigration.KasaDataMigrationWebActivity.rh(r5)     // Catch: org.json.JSONException -> L6f
                ww.a r0 = new ww.a     // Catch: org.json.JSONException -> L6f
                r0.<init>()     // Catch: org.json.JSONException -> L6f
                r1 = 500(0x1f4, double:2.47E-321)
                r5.postDelayed(r0, r1)     // Catch: org.json.JSONException -> L6f
                goto L73
            L6f:
                r5 = move-exception
                r5.printStackTrace()
            L73:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.kasaDataMigration.KasaDataMigrationWebActivity.a.postMessage(java.lang.String):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String th() {
        MigrationParamBean migrationParamBean = new MigrationParamBean();
        migrationParamBean.setAuthorization(String.format("ut|%s", u10.a.l()));
        migrationParamBean.setAppCid(String.format("app:%1$s:%2$s", h.f64139a, h.f64140b));
        return new Gson().u(migrationParamBean);
    }

    public static void uh(Activity activity, String str, String str2, boolean z11) {
        wb0.a.g(activity);
        Intent intent = new Intent(activity, (Class<?>) KasaDataMigrationWebActivity.class);
        intent.putExtra("toolbar_title", str);
        intent.putExtra("url", str2);
        intent.putExtra("is_need_back", z11);
        activity.startActivityForResult(intent, PointerIconCompat.TYPE_COPY);
        if (z11) {
            activity.overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
        } else {
            activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
        }
    }

    @Override // com.tplink.iot.view.about.AbsCommonWebActivity
    public Object nh() {
        return new a();
    }

    @Override // com.tplink.iot.view.about.AbsCommonWebActivity
    public String oh() {
        return "migrateKasaToTapo";
    }

    @Override // com.tplink.iot.view.about.AbsCommonWebActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f55278k) {
            finish();
        }
    }

    @Override // com.tplink.iot.view.about.AbsCommonWebActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() != null) {
            this.f55278k = getIntent().getBooleanExtra("is_need_back", true);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(this.f55278k);
            }
        }
        c.Y0(false);
    }
}
