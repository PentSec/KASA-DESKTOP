package com.tplink.hellotp.features.groups.manage.delete;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import on.a;
import u7.d;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class RemoveGroupActivity extends TPActivity implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f17772f;

    private void oh() {
        if (getIntent() != null) {
            this.f17772f = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        }
    }

    private void ph() {
        oh();
        RemoveGroupPromptFragment removeGroupPromptFragmentLd = RemoveGroupPromptFragment.Ld(this.f17772f);
        removeGroupPromptFragmentLd.Od(true);
        L2(removeGroupPromptFragmentLd, RemoveGroupPromptFragment.f17773v);
    }

    private boolean qh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    public static void rh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) RemoveGroupActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", str);
        activity.startActivity(intent);
        activity.overridePendingTransition(d.slide_in_from_bottom, d.hold);
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (qh()) {
            return;
        }
        super.finish();
        overridePendingTransition(d.hold, d.slide_out_to_bottom);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (qh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
    }
}
