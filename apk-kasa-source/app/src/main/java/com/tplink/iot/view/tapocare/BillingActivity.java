package com.tplink.iot.view.tapocare;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.v;
import e70.e;
import gy.a;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapocare/billing")
public class BillingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f57775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57776b = v.D();

    public static void fh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) BillingActivity.class);
        intent.putExtra("url", str);
        activity.startActivityForResult(intent, 1345);
    }

    private void gh() {
        getWindow().setSoftInputMode(35);
        setContentView(R.layout.activity_billing_fragment);
    }

    private void hh() {
        String stringExtra = getIntent().getStringExtra("url");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f57776b = stringExtra;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        LifecycleOwner lifecycleOwner = this.f57775a;
        if ((lifecycleOwner instanceof a) && ((a) lifecycleOwner).onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hh();
        gh();
        eh();
        setResult(-1);
        e.t().d("tapo_pageid_tapocare_ads");
        e.t().i("tapo_pageid_tapocare_ads");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    private void eh() {
    }
}
