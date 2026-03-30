package com.tplink.iot.view.about;

import android.app.Activity;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import androidx.core.view.PointerIconCompat;
import com.tplink.kasa_android.R;
import kt.d;

/* JADX INFO: loaded from: classes5.dex */
public class CommonWebActivity extends AbsCommonWebActivity {

    public class a {

        /* JADX INFO: renamed from: com.tplink.iot.view.about.CommonWebActivity$a$a, reason: collision with other inner class name */
        class RunnableC0385a implements Runnable {
            RunnableC0385a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                CommonWebActivity.this.finish();
            }
        }

        public a() {
        }

        @JavascriptInterface
        public void backToApp() {
            CommonWebActivity.this.finish();
        }

        @JavascriptInterface
        public String getAppParameters() {
            return d.d(CommonWebActivity.this);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void postMessage(java.lang.String r4) {
            /*
                r3 = this;
                if (r4 == 0) goto L4c
                org.json.b r0 = new org.json.b     // Catch: org.json.JSONException -> L48
                r0.<init>(r4)     // Catch: org.json.JSONException -> L48
                java.lang.String r4 = "message"
                java.lang.String r4 = r0.getString(r4)     // Catch: org.json.JSONException -> L48
                if (r4 == 0) goto L4c
                int r0 = r4.hashCode()     // Catch: org.json.JSONException -> L48
                r1 = -1357520532(0xffffffffaf15e16c, float:-1.3631557E-10)
                r2 = 1
                if (r0 == r1) goto L29
                r1 = 348678395(0x14c868fb, float:2.0236247E-26)
                if (r0 == r1) goto L1f
                goto L33
            L1f:
                java.lang.String r0 = "submitted"
                boolean r4 = r4.equals(r0)     // Catch: org.json.JSONException -> L48
                if (r4 == 0) goto L33
                r4 = 0
                goto L34
            L29:
                java.lang.String r0 = "closed"
                boolean r4 = r4.equals(r0)     // Catch: org.json.JSONException -> L48
                if (r4 == 0) goto L33
                r4 = r2
                goto L34
            L33:
                r4 = -1
            L34:
                if (r4 == r2) goto L37
                goto L4c
            L37:
                com.tplink.iot.view.about.CommonWebActivity r4 = com.tplink.iot.view.about.CommonWebActivity.this     // Catch: org.json.JSONException -> L48
                com.tplink.libbaseui.base.core.r r4 = com.tplink.iot.view.about.CommonWebActivity.rh(r4)     // Catch: org.json.JSONException -> L48
                com.tplink.iot.view.about.CommonWebActivity$a$a r0 = new com.tplink.iot.view.about.CommonWebActivity$a$a     // Catch: org.json.JSONException -> L48
                r0.<init>()     // Catch: org.json.JSONException -> L48
                r1 = 500(0x1f4, double:2.47E-321)
                r4.postDelayed(r0, r1)     // Catch: org.json.JSONException -> L48
                goto L4c
            L48:
                r4 = move-exception
                r4.printStackTrace()
            L4c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.about.CommonWebActivity.a.postMessage(java.lang.String):void");
        }
    }

    public static void sh(Activity activity, String str, String str2) {
        wb0.a.g(activity);
        Intent intent = new Intent(activity, (Class<?>) CommonWebActivity.class);
        intent.putExtra("toolbar_title", str);
        intent.putExtra("url", str2);
        activity.startActivityForResult(intent, PointerIconCompat.TYPE_COPY);
        activity.overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    @Override // com.tplink.iot.view.about.AbsCommonWebActivity
    public Object nh() {
        return new a();
    }

    @Override // com.tplink.iot.view.about.AbsCommonWebActivity
    public String oh() {
        return "uploadDeviceInfo";
    }
}
