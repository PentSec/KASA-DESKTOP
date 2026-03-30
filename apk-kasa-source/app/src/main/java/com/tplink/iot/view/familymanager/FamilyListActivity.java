package com.tplink.iot.view.familymanager;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.iot.view.familymanager.kasa.KasaFamilyListFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.StatusBarUtils;

/* JADX INFO: loaded from: classes5.dex */
public class FamilyListActivity extends BaseActivity {
    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.home_list_activity);
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.container, m.i() ? (KasaFamilyListFragment) Fragment.instantiate(this, KasaFamilyListFragment.class.getName()) : (FamilyListFragment) Fragment.instantiate(this, FamilyListFragment.class.getName()));
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
