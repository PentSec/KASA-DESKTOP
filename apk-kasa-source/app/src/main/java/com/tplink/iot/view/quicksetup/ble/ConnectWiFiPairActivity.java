package com.tplink.iot.view.quicksetup.ble;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.common.SetupSuccessActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectWiFiPairActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBean f55701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f55702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupViewModel f55703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f55704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f55706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f55707g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f55708i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Animation f55709k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f55710o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TPMaterialDialogV2 f55711p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f55712q = 0;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            ConnectWiFiPairActivity.this.jh();
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                ConnectWiFiPairActivity.this.mh();
            } else {
                ConnectWiFiPairActivity.this.nh();
            }
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            if (ConnectWiFiPairActivity.this.f55704d) {
                ConnectWiFiPairActivity.this.f55706f = true;
            }
        }
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.tv_ssid);
        QuickSetupInfoBean quickSetupInfoBean = this.f55701a;
        String ssid = quickSetupInfoBean != null ? quickSetupInfoBean.getSsid() : null;
        if (ssid == null) {
            ssid = "";
        }
        w0.d(textView, getString(R.string.quicksetup_settings_and_connect, ssid), ssid, ContextCompat.getColor(this, R.color.common_iot_purple));
        this.f55710o = (ImageView) findViewById(R.id.iv_device_loading);
        TextView textView2 = (TextView) findViewById(R.id.tv_bottom_tip);
        this.f55708i = textView2;
        w0.o(textView2, getString(R.string.quicksetup_already_connected), ContextCompat.getColor(this, R.color.common_iot_purple), new a());
        ImageView imageView = (ImageView) findViewById(R.id.iv_wifi_ssid);
        if (!m.i() || imageView == null) {
            return;
        }
        imageView.setImageResource(R.drawable.wifi_ssid_kasaui);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        this.f55710o.setVisibility(0);
        this.f55710o.startAnimation(this.f55709k);
        this.f55708i.setText(getString(R.string.quicksetup_pairing_device));
        this.f55708i.setTextColor(getResources().getColor(R.color.common_gray_black_color_transparent_80));
        kh();
    }

    private void kh() {
        this.f55712q = System.currentTimeMillis();
        this.f55703c.o0(this.f55701a.getResultDeviceIdMD5(), this.f55704d, this.f55705e);
    }

    private void lh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55701a = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f55702b = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh() {
        FindDeviceFailedActivity.oh(this, this.f55701a, this.f55702b);
        oh();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        if (this.f55704d) {
            this.f55706f = true;
        }
        rh();
    }

    private void oh() {
        if (this.f55701a != null) {
            s.a0(this.f55701a.getDeviceType(), this.f55701a.getDeviceModel(), this.f55701a.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f55712q) / 1000));
        }
    }

    private void ph() {
        if (this.f55701a != null) {
            s.Z(this.f55701a.getDeviceType(), this.f55701a.getDeviceModel(), this.f55701a.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f55712q) / 1000));
        }
    }

    public static void qh(Context context, QuickSetupInfoBean quickSetupInfoBean, QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        Intent intent = new Intent(context, (Class<?>) ConnectWiFiPairActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", quickSetupInfoBean);
        bundle.putSerializable("device_info", quickSetupDeviceInfoBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void rh() {
        CommonQuickSetupBean commonQuickSetupBean;
        QuickSetupInfoBean quickSetupInfoBean = this.f55701a;
        if (quickSetupInfoBean != null) {
            if (this.f55704d) {
                quickSetupInfoBean.setDeviceIdMD5(quickSetupInfoBean.getResultDeviceIdMD5());
            }
            commonQuickSetupBean = new CommonQuickSetupBean(this.f55701a.getDeviceIdMD5(), this.f55701a.getComponentResult());
        } else {
            commonQuickSetupBean = null;
        }
        SetupSuccessActivity.oh(this, commonQuickSetupBean, this.f55702b, 0L);
        ph();
        finish();
    }

    private void sh() {
        this.f55703c.C0().observe(this, new b());
    }

    private void th() {
        this.f55711p = j.t0(this, new c());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        th();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_back) {
            return;
        }
        th();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_connect_wifi_pair);
        this.f55709k = AnimationUtils.loadAnimation(this, R.anim.anim_common_roate);
        lh();
        QuickSetupInfoBean quickSetupInfoBean = this.f55701a;
        if (quickSetupInfoBean != null) {
            this.f55707g = quickSetupInfoBean.getDeviceIdMD5();
        }
        this.f55704d = j.R(this.f55701a);
        this.f55705e = j.d0(this.f55701a);
        if (this.f55704d) {
            QuickSetupInfoBean quickSetupInfoBean2 = this.f55701a;
            this.f55703c = (QuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBean2 == null ? "" : quickSetupInfoBean2.getDeviceIdMD5())).get(QuickSetupViewModel.class);
        } else {
            this.f55703c = (QuickSetupViewModel) ViewModelProviders.of(this).get(QuickSetupViewModel.class);
        }
        initView();
        sh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        QuickSetupViewModel quickSetupViewModel = this.f55703c;
        if (quickSetupViewModel != null) {
            quickSetupViewModel.e0();
            if (this.f55706f) {
                this.f55703c.o1(this.f55707g);
            }
        }
        super.onDestroy();
        if (k.a() == 0) {
            return;
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55711p;
        if (tPMaterialDialogV2 != null && tPMaterialDialogV2.isShowing()) {
            this.f55711p.dismiss();
        }
        ImageView imageView = this.f55710o;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }
}
