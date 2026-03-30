package com.tplink.iot.view.quicksetup.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.view.quicksetup.firmware.QuickSetupFirmwareActivity;
import com.tplink.iot.view.quicksetup.firmware.QuickSetupFirmwareSuccessActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import uo.s;
import uo.u;

/* JADX INFO: loaded from: classes5.dex */
public class SetupSuccessActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPRefreshableButton2 f56289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f56290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f56291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CommonQuickSetupBean f56292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f56293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private QsFirmwareViewModel f56294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EnumDeviceType f56295g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f56296i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f56297k = 0;

    class a implements Observer<zy.n<ThingFirmware>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<ThingFirmware> nVar) {
            if (nVar == null || nVar.b() != 0) {
                SetupSuccessActivity.this.kh();
                return;
            }
            if (nVar.a().isNeedToUpgrade()) {
                SetupSuccessActivity.this.jh();
            } else {
                SetupSuccessActivity.this.kh();
            }
            SetupSuccessActivity.this.lh(nVar.a().getFwVer(), nVar.a().isNeedToUpgrade());
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56292d = (CommonQuickSetupBean) extras.getSerializable("common_quick_setup_bean");
        this.f56293e = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
        this.f56297k = extras.getLong("obStartTimeExtra");
    }

    private QuickSetupDeviceInfoBean ih() {
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = this.f56293e;
        if (quickSetupDeviceInfoBean == null) {
            return null;
        }
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean2 = new QuickSetupDeviceInfoBean(quickSetupDeviceInfoBean.getNickname(), this.f56293e.getAvatar());
        if (com.tplink.iot.view.quicksetup.base.j.f0(this.f56292d)) {
            return quickSetupDeviceInfoBean2;
        }
        quickSetupDeviceInfoBean2.setLocation(this.f56293e.getLocation());
        return quickSetupDeviceInfoBean2;
    }

    private void initView() {
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.quicksetup_done);
        this.f56289a = tPRefreshableButton2;
        tPRefreshableButton2.setOnClickListener(this);
        this.f56290b = (ImageView) findViewById(R.id.image_device);
        this.f56295g = com.tplink.iot.view.quicksetup.base.j.w(this.f56292d);
        String strU = com.tplink.iot.view.quicksetup.base.j.u(this.f56292d);
        this.f56296i = strU;
        this.f56290b.setImageResource(com.tplink.iot.view.quicksetup.base.f.e(this.f56295g, strU));
        TextView textView = (TextView) findViewById(R.id.tv_tip_check);
        this.f56291c = textView;
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        QuickSetupFirmwareActivity.hh(this, this.f56292d);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        QuickSetupFirmwareSuccessActivity.lh(this, this.f56292d);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh(String str, boolean z11) {
        CommonQuickSetupBean commonQuickSetupBean = this.f56292d;
        String deviceIdMD5 = commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5();
        EnumDeviceType enumDeviceType = this.f56295g;
        s.l(enumDeviceType != null ? enumDeviceType.getDeviceType() : null, this.f56296i, deviceIdMD5, str, z11);
    }

    private void mh() {
        String strA;
        String strZ;
        String strY;
        CommonQuickSetupBean commonQuickSetupBean = this.f56292d;
        String deviceIdMD5 = commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5();
        if (this.f56292d != null) {
            strA = this.f56294f.A(deviceIdMD5);
            strZ = this.f56294f.z(deviceIdMD5);
            strY = this.f56294f.y(deviceIdMD5);
        } else {
            strA = "";
            strZ = strA;
            strY = strZ;
        }
        u.c(deviceIdMD5, "", strA, strZ, strY);
    }

    private void nh() {
        CommonQuickSetupBean commonQuickSetupBean = this.f56292d;
        String deviceIdMD5 = commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5();
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f56297k) / 1000);
        EnumDeviceType enumDeviceType = this.f56295g;
        s.j(enumDeviceType != null ? enumDeviceType.getDeviceType() : null, this.f56296i, deviceIdMD5, iCurrentTimeMillis);
    }

    public static void oh(Context context, CommonQuickSetupBean commonQuickSetupBean, QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, long j11) {
        Intent intent = new Intent(context, (Class<?>) SetupSuccessActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("common_quick_setup_bean", commonQuickSetupBean);
        bundle.putSerializable("device_info", quickSetupDeviceInfoBean);
        bundle.putLong("obStartTimeExtra", j11);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void ph() {
        this.f56294f.F().observe(this, new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.quicksetup_done) {
            return;
        }
        this.f56291c.setVisibility(0);
        this.f56290b.setImageResource(com.tplink.iot.view.quicksetup.base.f.c(this.f56295g, this.f56296i));
        CommonQuickSetupBean commonQuickSetupBean = this.f56292d;
        this.f56294f.D(ih(), commonQuickSetupBean != null ? com.tplink.iot.view.quicksetup.base.j.B(commonQuickSetupBean.getComponentResult()) : 1);
        mh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_setup_success);
        hh();
        CommonQuickSetupBean commonQuickSetupBean = this.f56292d;
        this.f56294f = (QsFirmwareViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, commonQuickSetupBean == null ? "" : commonQuickSetupBean.getDeviceIdMD5())).get(QsFirmwareViewModel.class);
        initView();
        ph();
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        TPRefreshableButton2 tPRefreshableButton2 = this.f56289a;
        if (tPRefreshableButton2 != null) {
            tPRefreshableButton2.h();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
