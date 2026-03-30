package com.tplink.iot.view.cloudvideo;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.i;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapocamera/cloudVideo/cameraCloudVideo")
public class CloudVideoListActivity extends BaseActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        CloudVideoListFragment cloudVideoListFragment;
        super.onActivityResult(i11, i12, intent);
        if (1345 != i11 || (cloudVideoListFragment = (CloudVideoListFragment) getSupportFragmentManager().findFragmentByTag(CloudVideoListFragment.class.getName())) == null) {
            return;
        }
        cloudVideoListFragment.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.cloud_video_activity);
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        i.a(this, R.id.cloud_video_container, CloudVideoListFragment.class.getName());
    }
}
