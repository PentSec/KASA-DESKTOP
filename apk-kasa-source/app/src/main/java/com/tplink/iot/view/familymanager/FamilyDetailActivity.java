package com.tplink.iot.view.familymanager;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;

/* JADX INFO: loaded from: classes5.dex */
public class FamilyDetailActivity extends BaseActivity {
    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.home_detail_activity);
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        FamilyDetailFragment familyDetailFragment = (FamilyDetailFragment) Fragment.instantiate(this, FamilyDetailFragment.class.getName());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            familyDetailFragment.setArguments(extras);
        }
        fragmentTransactionBeginTransaction.add(R.id.container, familyDetailFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
