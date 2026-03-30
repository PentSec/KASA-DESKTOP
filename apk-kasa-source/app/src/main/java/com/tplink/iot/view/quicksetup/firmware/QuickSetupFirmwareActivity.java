package com.tplink.iot.view.quicksetup.firmware;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.quicksetup.base.f;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplink.libutility.enumerate.EnumDeviceType;

/* JADX INFO: loaded from: classes5.dex */
public class QuickSetupFirmwareActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CommonQuickSetupBean f56393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QsFirmwareViewModel f56394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPRefreshableButton f56395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ProgressBarButton f56396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EnumDeviceType f56397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f56398f;

    class a implements Observer<FwDownloadStatus> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FwDownloadStatus fwDownloadStatus) {
            QuickSetupFirmwareActivity.this.ih(fwDownloadStatus);
        }
    }

    private void fh() {
        this.f56395c.setVisibility(4);
        this.f56396d.setVisibility(0);
    }

    private void gh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56393a = (CommonQuickSetupBean) extras.getSerializable("common_quick_setup_bean");
    }

    public static void hh(Context context, CommonQuickSetupBean commonQuickSetupBean) {
        Intent intent = new Intent(context, (Class<?>) QuickSetupFirmwareActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("common_quick_setup_bean", commonQuickSetupBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih(FwDownloadStatus fwDownloadStatus) {
        if (fwDownloadStatus == null) {
            kh();
        }
        switch (fwDownloadStatus.getErrorCode()) {
            case 1:
                kh();
                break;
            case 2:
                fh();
                this.f56396d.setProgressModeAndTextParams(0, String.format(getString(R.string.fw_downloading_prefix), String.format("%d%%", 0)));
                break;
            case 3:
                kh();
                break;
            case 4:
                int downloadProgress = fwDownloadStatus.getDownloadProgress();
                this.f56396d.setProgressModeAndTextParams(downloadProgress, String.format(getString(R.string.fw_downloading_prefix), String.format("%d%%", Integer.valueOf(downloadProgress))));
                break;
            case 5:
                this.f56396d.setModeAndTextParams(2, getResources().getString(R.string.fw_installing));
                break;
            case 6:
                lh();
                break;
            default:
                kh();
                break;
        }
    }

    private void initView() {
        TPRefreshableButton tPRefreshableButton = (TPRefreshableButton) findViewById(R.id.btn_update);
        this.f56395c = tPRefreshableButton;
        tPRefreshableButton.setOnClickListener(this);
        this.f56396d = (ProgressBarButton) findViewById(R.id.progress_button);
        ImageView imageView = (ImageView) findViewById(R.id.image_device);
        this.f56397e = j.w(this.f56393a);
        String strU = j.u(this.f56393a);
        this.f56398f = strU;
        imageView.setImageResource(f.c(this.f56397e, strU));
    }

    private void jh() {
        this.f56394b.E().observe(this, new a());
    }

    private void kh() {
        QuickSetupFirmwareFailActivity.lh(this, this.f56393a);
        finish();
    }

    private void lh() {
        QuickSetupFirmwareSuccessActivity.lh(this, this.f56393a);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_update) {
            return;
        }
        this.f56394b.N();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        if (m.i()) {
            setContentView(R.layout.activity_qs_firmware_kasa);
        } else {
            setContentView(R.layout.activity_qs_firmware);
        }
        gh();
        CommonQuickSetupBean commonQuickSetupBean = this.f56393a;
        this.f56394b = (QsFirmwareViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5())).get(QsFirmwareViewModel.class);
        initView();
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        TPRefreshableButton tPRefreshableButton = this.f56395c;
        if (tPRefreshableButton != null) {
            tPRefreshableButton.h();
        }
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
