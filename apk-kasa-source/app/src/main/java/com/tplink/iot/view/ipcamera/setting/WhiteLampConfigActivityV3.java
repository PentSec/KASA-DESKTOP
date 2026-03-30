package com.tplink.iot.view.ipcamera.setting;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityWhitelampConfigV3Binding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class WhiteLampConfigActivityV3 extends IoTMVVMBaseActivity<ActivityWhitelampConfigV3Binding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WhitelampConfigV3ViewModel f53789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f53790b;

    private void fh() {
        this.f53789a.t().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.tc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54742a.gh((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_whitelamp_config_v3;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.whitelamp_spotlight_settings));
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.whitelamp_brightness_setting) {
            gotoActivityByDeviceIdMD5(WhiteLampBrightnessConfigActivity.class, this.f53790b);
        } else {
            if (id2 != R.id.whitelamp_duration_setting) {
                return;
            }
            gotoActivityByDeviceIdMD5(WhiteLampDurationConfigActivity.class, this.f53790b);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityWhitelampConfigV3Binding) this.mBinding).d(this);
        if (getIntent() != null) {
            this.f53790b = getIntent().getStringExtra("device_id_md5");
            WhitelampConfigV3ViewModel whitelampConfigV3ViewModel = (WhitelampConfigV3ViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f53790b)).get(WhitelampConfigV3ViewModel.class);
            this.f53789a = whitelampConfigV3ViewModel;
            ((ActivityWhitelampConfigV3Binding) this.mBinding).e(whitelampConfigV3ViewModel);
            this.f53789a.y();
            fh();
        }
    }
}
