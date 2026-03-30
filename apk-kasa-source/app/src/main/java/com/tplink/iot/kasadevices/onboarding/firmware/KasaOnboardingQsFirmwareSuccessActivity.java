package com.tplink.iot.kasadevices.onboarding.firmware;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.UpdateStatus;
import com.tplink.iot.databinding.ActivityKasaOnboardingQsFirmwareSuccessBinding;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubAddChildDeviceActivity;
import com.tplink.iot.kasadevices.onboarding.common.KasaAutoUpdateHintActivity;
import com.tplink.iot.view.iothub.HubAddChildDeviceActivity;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libutility.enumerate.EnumDeviceType;
import ix.a;

/* JADX INFO: loaded from: classes4.dex */
public class KasaOnboardingQsFirmwareSuccessActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityKasaOnboardingQsFirmwareSuccessBinding f44356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CommonQuickSetupBean f44357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QsFirmwareViewModel f44358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumDeviceType f44359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f44360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f44361f;

    private void eh() {
        KasaAutoUpdateHintActivity.INSTANCE.a(this, this.f44357b);
        finish();
    }

    private void fh() {
        a.d(this, this.f44357b.isFromQuickDiscovery());
    }

    private void gh() {
        if (kh()) {
            eh();
            return;
        }
        if (!this.f44358c.G()) {
            fh();
        } else if (this.f44358c.I()) {
            KasaHubAddChildDeviceActivity.vh(this, this.f44361f, false, true);
        } else {
            HubAddChildDeviceActivity.wh(this, this.f44361f, false, true);
        }
    }

    private boolean hh() {
        CommonQuickSetupBean commonQuickSetupBean = this.f44357b;
        return commonQuickSetupBean != null && commonQuickSetupBean.isKeepInherit();
    }

    public static void ih(Context context, CommonQuickSetupBean commonQuickSetupBean) {
        Intent intent = new Intent(context, (Class<?>) KasaOnboardingQsFirmwareSuccessActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("common_quick_setup_bean", commonQuickSetupBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void initData() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            CommonQuickSetupBean commonQuickSetupBean = (CommonQuickSetupBean) extras.getSerializable("common_quick_setup_bean");
            this.f44357b = commonQuickSetupBean;
            this.f44359d = j.w(commonQuickSetupBean);
            this.f44360e = j.u(this.f44357b);
        }
        this.f44361f = j.s(this.f44357b);
        this.f44358c = (QsFirmwareViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.f44361f)).get(QsFirmwareViewModel.class);
    }

    private void initView() {
        this.f44356a.d(this);
        jh();
    }

    private void jh() {
        this.f44356a.f27540b.setImageAsset("svg/onboarding/background/kh100_background_artwork.svg");
        this.f44356a.f27544f.setAnimation(PostSetupFirmwareUpdateHelper.i(UpdateStatus.SUCCEED));
        this.f44356a.f27544f.setRepeatCount(0);
        this.f44356a.f27544f.q();
        this.f44356a.f27541c.setImageAsset("svg/onboarding/devicegraphics/kh100_device_artwork.svg");
    }

    private boolean kh() {
        return this.f44358c.C(this.f44357b) >= 2 && !hh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.button_primary) {
            return;
        }
        gh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        this.f44356a = (ActivityKasaOnboardingQsFirmwareSuccessBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_onboarding_qs_firmware_success);
        initData();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
