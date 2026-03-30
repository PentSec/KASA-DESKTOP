package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.adapter.camera.WhitelampOnOffDurationAdapter;
import com.tplink.iot.databinding.ActivityWhitelampDurationConfigBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.WhiteLampConfigV3;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class WhiteLampDurationConfigActivity extends IoTMVVMBaseActivity<ActivityWhitelampDurationConfigBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WhitelampConfigV3ViewModel f53791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f53792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WhitelampOnOffDurationAdapter f53793c;

    class a implements Observer<WhiteLampConfigV3> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(WhiteLampConfigV3 whiteLampConfigV3) {
            if (whiteLampConfigV3.getWtlForceTime() != null) {
                WhiteLampDurationConfigActivity.this.f53793c.A(Integer.parseInt(whiteLampConfigV3.getWtlForceTime()) / 60);
            }
        }
    }

    class b implements yf0.q<Integer, Integer, Boolean, pf0.j> {
        b() {
        }

        @Override // yf0.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public pf0.j invoke(Integer num, Integer num2, Boolean bool) {
            WhiteLampDurationConfigActivity.this.f53791a.D(null, Integer.valueOf(WhiteLampDurationConfigActivity.this.ih(num2.intValue())));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ih(int i11) {
        if (i11 != 1) {
            return i11 != 2 ? i11 != 3 ? 300 : 1800 : TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS;
        }
        return 600;
    }

    private void jh() {
        this.f53791a.t().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.uc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54757a.kh((String) obj);
            }
        });
        this.f53791a.v().observe(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_whitelamp_duration_config;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.whitelamp_on_off_duration));
        WhitelampOnOffDurationAdapter whitelampOnOffDurationAdapter = new WhitelampOnOffDurationAdapter(this);
        this.f53793c = whitelampOnOffDurationAdapter;
        ((ActivityWhitelampDurationConfigBinding) this.mBinding).f30636a.setAdapter(whitelampOnOffDurationAdapter);
        this.f53793c.x(new b());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityWhitelampDurationConfigBinding) this.mBinding).d(this);
        if (getIntent() != null) {
            this.f53792b = getIntent().getStringExtra("device_id_md5");
            WhitelampConfigV3ViewModel whitelampConfigV3ViewModel = (WhitelampConfigV3ViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f53792b)).get(WhitelampConfigV3ViewModel.class);
            this.f53791a = whitelampConfigV3ViewModel;
            ((ActivityWhitelampDurationConfigBinding) this.mBinding).e(whitelampConfigV3ViewModel);
            this.f53791a.y();
            jh();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
