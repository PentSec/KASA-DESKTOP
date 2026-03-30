package com.tplink.iot.kasadevices.onboarding.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.ActivityKasaOnboardingQsSuccessBinding;
import com.tplink.iot.kasadevices.onboarding.firmware.KasaOnboardingQsFirmwareActivity;
import com.tplink.iot.kasadevices.onboarding.firmware.KasaOnboardingQsFirmwareSuccessActivity;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import uo.s;
import uo.u;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class KasaOnboardingQsSuccessActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityKasaOnboardingQsSuccessBinding f44334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ButtonWithProgress f44335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f44336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CommonQuickSetupBean f44337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f44338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private QsFirmwareViewModel f44339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EnumDeviceType f44340g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f44341i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f44342k = 0;

    class a implements Observer<n<ThingFirmware>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<ThingFirmware> nVar) {
            if (nVar == null || nVar.b() != 0) {
                KasaOnboardingQsSuccessActivity.this.kh();
                return;
            }
            if (nVar.a().isNeedToUpgrade()) {
                KasaOnboardingQsSuccessActivity.this.jh();
            } else {
                KasaOnboardingQsSuccessActivity.this.kh();
            }
            KasaOnboardingQsSuccessActivity.this.lh(nVar.a().getFwVer(), nVar.a().isNeedToUpgrade());
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44337d = (CommonQuickSetupBean) extras.getSerializable("common_quick_setup_bean");
        this.f44338e = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
        this.f44342k = extras.getLong("obStartTimeExtra");
    }

    private QuickSetupDeviceInfoBean ih() {
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = this.f44338e;
        if (quickSetupDeviceInfoBean == null) {
            return null;
        }
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean2 = new QuickSetupDeviceInfoBean(quickSetupDeviceInfoBean.getNickname(), this.f44338e.getAvatar());
        if (j.f0(this.f44337d)) {
            return quickSetupDeviceInfoBean2;
        }
        quickSetupDeviceInfoBean2.setLocation(this.f44338e.getLocation());
        return quickSetupDeviceInfoBean2;
    }

    private void initView() {
        this.f44334a.d(this);
        TextView textView = this.f44334a.f27558k;
        this.f44336c = textView;
        textView.setVisibility(8);
        this.f44335b = this.f44334a.f27551b;
        qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        KasaOnboardingQsFirmwareActivity.hh(this, this.f44337d);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        KasaOnboardingQsFirmwareSuccessActivity.ih(this, this.f44337d);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh(String str, boolean z11) {
        CommonQuickSetupBean commonQuickSetupBean = this.f44337d;
        String deviceIdMD5 = commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5();
        EnumDeviceType enumDeviceType = this.f44340g;
        s.l(enumDeviceType != null ? enumDeviceType.getDeviceType() : null, this.f44341i, deviceIdMD5, str, z11);
    }

    private void mh() {
        String strA;
        String strZ;
        String strY;
        CommonQuickSetupBean commonQuickSetupBean = this.f44337d;
        String deviceIdMD5 = commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5();
        if (this.f44337d != null) {
            strA = this.f44339f.A(deviceIdMD5);
            strZ = this.f44339f.z(deviceIdMD5);
            strY = this.f44339f.y(deviceIdMD5);
        } else {
            strA = "";
            strZ = strA;
            strY = strZ;
        }
        u.c(deviceIdMD5, "", strA, strZ, strY);
    }

    private void nh() {
        CommonQuickSetupBean commonQuickSetupBean = this.f44337d;
        String deviceIdMD5 = commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5();
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f44342k) / 1000);
        EnumDeviceType enumDeviceType = this.f44340g;
        s.j(enumDeviceType != null ? enumDeviceType.getDeviceType() : null, this.f44341i, deviceIdMD5, iCurrentTimeMillis);
    }

    public static void oh(Context context, CommonQuickSetupBean commonQuickSetupBean, QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, long j11) {
        Intent intent = new Intent(context, (Class<?>) KasaOnboardingQsSuccessActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("common_quick_setup_bean", commonQuickSetupBean);
        bundle.putSerializable("device_info", quickSetupDeviceInfoBean);
        bundle.putLong("obStartTimeExtra", j11);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void ph() {
        this.f44339f.F().observe(this, new a());
    }

    private void qh() {
        this.f44334a.f27553d.setImageAsset("svg/onboarding/background/kh100_background_artwork.svg");
        this.f44334a.f27554e.setImageAsset("svg/onboarding/devicegraphics/kh100_device_artwork.svg");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.button_with_progress) {
            return;
        }
        this.f44334a.f27551b.c(true);
        this.f44336c.setVisibility(0);
        CommonQuickSetupBean commonQuickSetupBean = this.f44337d;
        this.f44339f.D(ih(), commonQuickSetupBean != null ? j.B(commonQuickSetupBean.getComponentResult()) : 1);
        mh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        this.f44334a = (ActivityKasaOnboardingQsSuccessBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_onboarding_qs_success);
        hh();
        CommonQuickSetupBean commonQuickSetupBean = this.f44337d;
        this.f44339f = (QsFirmwareViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5())).get(QsFirmwareViewModel.class);
        initView();
        ph();
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButtonWithProgress buttonWithProgress = this.f44335b;
        if (buttonWithProgress != null) {
            buttonWithProgress.c(false);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
