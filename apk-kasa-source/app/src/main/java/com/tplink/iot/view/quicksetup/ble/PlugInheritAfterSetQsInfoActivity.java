package com.tplink.iot.view.quicksetup.ble;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.common.PlugNickNameInputActivity;
import com.tplink.iot.view.quicksetup.common.SetupSuccessActivity;
import com.tplink.iot.view.quicksetup.plug.powerstrip.PowerStripQuickSetupBleActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.InheritInfoParams;
import uo.s;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class PlugInheritAfterSetQsInfoActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBean f55742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupViewModel f55744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f55746e = 0;

    class a implements Observer<n<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Boolean> nVar) {
            if (nVar == null || !nVar.a().booleanValue()) {
                qb0.a.p("set inherit false gotoQuickSetupPage");
                f0.j();
                PlugInheritAfterSetQsInfoActivity.this.th();
            } else {
                qb0.a.p("set inherit true findDeviceByTDPAndCloud");
                PlugInheritAfterSetQsInfoActivity.this.f55744c.o1(PlugInheritAfterSetQsInfoActivity.this.f55745d);
                PlugInheritAfterSetQsInfoActivity.this.nh();
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool == null || !bool.booleanValue()) {
                PlugInheritAfterSetQsInfoActivity.this.ph();
            } else {
                PlugInheritAfterSetQsInfoActivity.this.qh();
            }
        }
    }

    class c implements Observer<n<Boolean>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<Boolean> nVar) {
            if (nVar != null) {
                f0.j();
                if (nVar.a().booleanValue()) {
                    PlugInheritAfterSetQsInfoActivity.this.sh();
                } else {
                    qb0.a.p("fail to get child device list");
                    PlugInheritAfterSetQsInfoActivity.this.uh();
                }
            }
        }
    }

    private void Ah() {
        this.f55744c.I0().observe(this, new a());
        this.f55744c.C0().observe(this, new b());
        this.f55744c.L0().observe(this, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        this.f55746e = System.currentTimeMillis();
        this.f55744c.o0(this.f55742a.getResultDeviceIdMD5(), this.f55743b, true);
    }

    private void oh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55742a = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        ConnectWiFiPairActivity.qh(this, this.f55742a, null);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        CommonQuickSetupBean commonQuickSetupBean;
        QuickSetupInfoBean quickSetupInfoBean = this.f55742a;
        if (quickSetupInfoBean != null) {
            if (this.f55743b) {
                quickSetupInfoBean.setDeviceIdMD5(quickSetupInfoBean.getResultDeviceIdMD5());
            }
            commonQuickSetupBean = new CommonQuickSetupBean(this.f55742a.getDeviceIdMD5(), this.f55742a.getComponentResult(), this.f55742a.isKeepInherit());
        } else {
            commonQuickSetupBean = null;
        }
        SetupSuccessActivity.oh(this, commonQuickSetupBean, null, 0L);
        xh();
        finish();
    }

    private void rh() {
        PlugNickNameInputActivity.oh(this, this.f55742a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh() {
        this.f55744c.b0();
        PowerStripQuickSetupBleActivity.vh(this, this.f55742a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        QuickSetupInfoBean quickSetupInfoBean = this.f55742a;
        String deviceModel = quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceModel() : null;
        if (z.n(deviceModel)) {
            f0.w(this);
            this.f55744c.F0();
        } else if (!yc0.c.z(deviceModel)) {
            rh();
        } else {
            f0.w(this);
            this.f55744c.M0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        new TPMaterialDialogV2.Builder(this).j("Get power strip child device list failed.").o(R.string.common_ok, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: dx.h
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f74865a.wh(view);
            }
        }).show();
    }

    private void vh() {
        ((Button) findViewById(R.id.btn_follow)).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_skip)).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(View view) {
        qh();
    }

    private void xh() {
        if (this.f55742a != null) {
            s.Z(this.f55742a.getDeviceType(), this.f55742a.getDeviceModel(), this.f55742a.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f55746e) / 1000));
        }
    }

    public static void yh(Context context, QuickSetupInfoBean quickSetupInfoBean) {
        Intent intent = new Intent(context, (Class<?>) PlugInheritAfterSetQsInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", quickSetupInfoBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void zh(boolean z11) {
        f0.w(this);
        this.f55744c.t1(new InheritInfoParams(z11));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_follow) {
            if (id2 != R.id.tv_skip) {
                return;
            }
            zh(false);
        } else {
            QuickSetupInfoBean quickSetupInfoBean = this.f55742a;
            if (quickSetupInfoBean != null) {
                quickSetupInfoBean.setKeepInherit(true);
            }
            zh(true);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_plug_inherit_after_set_qs_info);
        oh();
        QuickSetupInfoBean quickSetupInfoBean = this.f55742a;
        if (quickSetupInfoBean != null) {
            this.f55745d = quickSetupInfoBean.getDeviceIdMD5();
        }
        boolean zR = j.R(this.f55742a);
        this.f55743b = zR;
        if (zR) {
            QuickSetupInfoBean quickSetupInfoBean2 = this.f55742a;
            this.f55744c = (QuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBean2 == null ? "" : quickSetupInfoBean2.getDeviceIdMD5())).get(QuickSetupViewModel.class);
        }
        vh();
        Ah();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
        if (this.f55743b) {
            this.f55744c.o1(this.f55745d);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
