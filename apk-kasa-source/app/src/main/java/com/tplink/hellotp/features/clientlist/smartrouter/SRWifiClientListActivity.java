package com.tplink.hellotp.features.clientlist.smartrouter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.clientlist.smartrouter.SRClientListFragment;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemViewModel;
import com.tplink.hellotp.features.clientlist.smartrouter.setnickname.SetNicknameFragment;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRWifiClientListActivity extends TPActivity implements SRClientListFragment.f {
    private String oh() {
        return getIntent() != null ? getIntent().getStringExtra("SRWifiClientListActivity.EXTRA_KEY_DEVICEID") : "";
    }

    public static Intent ph(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SRWifiClientListActivity.class);
        intent.putExtra("SRWifiClientListActivity.EXTRA_KEY_DEVICEID", str);
        return intent;
    }

    private void qh() {
        if (TextUtils.isEmpty(oh())) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, SRClientListFragment.Sd(oh(), this), "ClientListActivity.TAG_CLIENT_LIST_FRAGMENT").commit();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0) {
            supportFragmentManager.popBackStack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.e("ClientListActivity", "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        qh();
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.SRClientListFragment.f
    public void re(SRClientItemViewModel sRClientItemViewModel) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ClientListActivity.TAG_SET_NICKNAME_FRAGMENT");
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = SetNicknameFragment.Sd(oh(), sRClientItemViewModel);
        }
        supportFragmentManager.beginTransaction().replace(i.content, fragmentFindFragmentByTag, "ClientListActivity.TAG_SET_NICKNAME_FRAGMENT").addToBackStack("ClientListActivity.TAG_SET_NICKNAME_FRAGMENT").commit();
    }
}
