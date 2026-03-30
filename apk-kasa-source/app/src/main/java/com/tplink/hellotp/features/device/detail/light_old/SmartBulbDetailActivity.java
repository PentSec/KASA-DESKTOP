package com.tplink.hellotp.features.device.detail.light_old;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.device.b;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import dd.k;
import dd.l;
import dd.m;
import u7.i;
import u7.j;
import w00.a;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbDetailActivity extends AbstractMvpActivity<l, k> implements l {
    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).commit();
        }
    }

    private String uh() {
        return getIntent() != null ? getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID") : "";
    }

    private void vh() {
        ((k) this.f22603g).s7(uh());
    }

    public static void wh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) SmartBulbDetailActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", str);
        activity.startActivity(intent);
    }

    @Override // dd.l
    public void N3(b.C0246b c0246b) {
        Fragment fragmentFe;
        String str;
        String strUh = uh();
        if (c0246b instanceof b.d) {
            fragmentFe = SmartBulbColorDetailFragment.Lf(strUh);
            str = SmartBulbColorDetailFragment.f14425i2;
        } else if (c0246b instanceof b.f) {
            fragmentFe = SmartBulbTunableWhiteDetailFragment.Bf(strUh);
            str = SmartBulbTunableWhiteDetailFragment.M1;
        } else if (c0246b instanceof b.e) {
            fragmentFe = SmartBulbDimmableDetailFragment.Fe(strUh);
            str = SmartBulbDimmableDetailFragment.W;
        } else {
            fragmentFe = SmartBulbDimmableDetailFragment.Fe(strUh);
            str = SmartBulbDimmableDetailFragment.W;
        }
        L2(fragmentFe, str);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        a.i(this);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        vh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] */
    public k i1() {
        return new m(this.f10589a.f().b());
    }
}
