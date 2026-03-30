package com.tplink.hellotp.ui.web;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import u7.i;
import u7.j;
import xm.a;

/* JADX INFO: loaded from: classes3.dex */
public class WebViewerActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f22952f;

    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).commit();
        }
    }

    private void oh() {
        if (getIntent() != null) {
            this.f22952f = getIntent().getStringExtra("EXTRA_WEB_URL");
        }
    }

    private void ph() {
        oh();
        L2(WebViewerFragment.ud(this.f22952f), WebViewerFragment.f22953i);
    }

    public static void qh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) WebViewerActivity.class);
        intent.putExtra("EXTRA_WEB_URL", str);
        AnalyticsUtil.o(str, a.a());
        activity.startActivity(intent);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
    }
}
