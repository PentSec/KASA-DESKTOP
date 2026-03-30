package com.tplink.iot.kasadevices.onboarding.firmware;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.UpdateStatus;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.iot.databinding.ActivityKasaOnboardingQsFirmwareBinding;
import com.tplink.iot.kasadevicescommon.widget.KasaSquareProgressBarButton;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;

/* JADX INFO: loaded from: classes4.dex */
public class KasaOnboardingQsFirmwareActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CommonQuickSetupBean f44344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QsFirmwareViewModel f44345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityKasaOnboardingQsFirmwareBinding f44346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ButtonWithProgress f44347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private KasaSquareProgressBarButton f44348e;

    class a implements Observer<FwDownloadStatus> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FwDownloadStatus fwDownloadStatus) {
            KasaOnboardingQsFirmwareActivity.this.ih(fwDownloadStatus);
        }
    }

    private void fh() {
        this.f44347d.c(false);
        this.f44347d.setEnabled(true);
        this.f44347d.setClickable(false);
    }

    private void gh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44344a = (CommonQuickSetupBean) extras.getSerializable("common_quick_setup_bean");
    }

    public static void hh(Context context, CommonQuickSetupBean commonQuickSetupBean) {
        Intent intent = new Intent(context, (Class<?>) KasaOnboardingQsFirmwareActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("common_quick_setup_bean", commonQuickSetupBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih(FwDownloadStatus fwDownloadStatus) {
        if (fwDownloadStatus == null) {
            oh();
        }
        switch (fwDownloadStatus.getErrorCode()) {
            case 1:
                oh();
                break;
            case 2:
                fh();
                jh();
                xd();
                ph(0);
                break;
            case 3:
                oh();
                break;
            case 4:
                ph(fwDownloadStatus.getDownloadProgress());
                break;
            case 5:
                this.f44348e.setModeAndTextParams(2, getString(R.string.fw_installing));
                break;
            case 6:
                qh();
                break;
            default:
                oh();
                break;
        }
    }

    private void initView() {
        this.f44346c.d(this);
        ActivityKasaOnboardingQsFirmwareBinding activityKasaOnboardingQsFirmwareBinding = this.f44346c;
        this.f44347d = activityKasaOnboardingQsFirmwareBinding.f27516c;
        this.f44348e = activityKasaOnboardingQsFirmwareBinding.f27514a;
        lh();
        mh();
    }

    private void jh() {
        this.f44346c.f27522k.q();
    }

    private void kh() {
        this.f44345b.E().observe(this, new a());
    }

    private void lh() {
        this.f44346c.f27517d.setImageAsset("svg/onboarding/background/kh100_background_artwork.svg");
        this.f44346c.f27522k.setAnimation(PostSetupFirmwareUpdateHelper.i(UpdateStatus.UPDATING));
        this.f44346c.f27522k.setRepeatCount(-1);
        this.f44346c.f27518e.setImageAsset("svg/onboarding/devicegraphics/kh100_device_artwork.svg");
    }

    private void mh() {
        this.f44347d.setVisibility(0);
        this.f44348e.setVisibility(8);
    }

    private void nh() {
        this.f44346c.f27522k.h();
    }

    private void oh() {
        KasaOnboardingQsFirmwareFailActivity.ih(this, this.f44344a);
        finish();
    }

    private void ph(int i11) {
        this.f44348e.setProgressModeAndTextParams(i11, String.format(getString(R.string.fw_downloading_prefix), i11 + "%"));
    }

    private void qh() {
        KasaOnboardingQsFirmwareSuccessActivity.ih(this, this.f44344a);
        finish();
    }

    private void xd() {
        this.f44347d.setVisibility(8);
        this.f44348e.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.button_with_progress) {
            return;
        }
        this.f44347d.c(true);
        this.f44347d.setEnabled(false);
        this.f44345b.N();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        this.f44346c = (ActivityKasaOnboardingQsFirmwareBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_onboarding_qs_firmware);
        gh();
        CommonQuickSetupBean commonQuickSetupBean = this.f44344a;
        this.f44345b = (QsFirmwareViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5())).get(QsFirmwareViewModel.class);
        initView();
        kh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ButtonWithProgress buttonWithProgress = this.f44347d;
        if (buttonWithProgress != null) {
            buttonWithProgress.c(false);
        }
        nh();
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
