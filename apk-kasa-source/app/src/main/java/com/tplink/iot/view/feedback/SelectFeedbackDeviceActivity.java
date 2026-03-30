package com.tplink.iot.view.feedback;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;

/* JADX INFO: loaded from: classes5.dex */
public class SelectFeedbackDeviceActivity extends BaseActivity {
    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.select_feedback_device_activity);
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        SelectFeedbackDeviceFragment selectFeedbackDeviceFragment = (SelectFeedbackDeviceFragment) Fragment.instantiate(this, SelectFeedbackDeviceFragment.class.getName());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            selectFeedbackDeviceFragment.setArguments(extras);
        }
        fragmentTransactionBeginTransaction.add(R.id.container, selectFeedbackDeviceFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
