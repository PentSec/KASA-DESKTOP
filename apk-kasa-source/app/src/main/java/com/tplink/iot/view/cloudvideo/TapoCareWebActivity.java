package com.tplink.iot.view.cloudvideo;

import android.webkit.JavascriptInterface;
import com.tplink.iot.view.about.AbsCommonWebActivity;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class TapoCareWebActivity extends AbsCommonWebActivity {

    public class a {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            TapoCareWebActivity.this.finish();
        }

        @JavascriptInterface
        public void postMessage(String str) {
            if (str != null) {
                try {
                    String string = new org.json.b(str).getString(HitTask.PushType.MESSAGE);
                    if (string == null || !"done".equals(string)) {
                        return;
                    }
                    ((BaseActivity) TapoCareWebActivity.this).mHandler.postDelayed(new Runnable() { // from class: yu.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f93481a.b();
                        }
                    }, 500L);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    @Override // com.tplink.iot.view.about.AbsCommonWebActivity
    public Object nh() {
        return new a();
    }

    @Override // com.tplink.iot.view.about.AbsCommonWebActivity
    public String oh() {
        return "backToApp";
    }
}
