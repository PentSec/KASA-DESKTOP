package com.tplink.iot.view.quicksetup.firmware;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.devices.dimmerplug.view.DimmerPlugConnectLampsActivity;
import com.tplink.iot.devices.lightstrip.view.LightStripPlacementGuideActivity;
import com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubAddChildDeviceActivity;
import com.tplink.iot.view.iothub.HubAddChildDeviceActivity;
import com.tplink.iot.view.quicksetup.base.f;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libutility.enumerate.EnumDeviceType;
import ix.a;
import jr.b;
import wq.c;

/* JADX INFO: loaded from: classes5.dex */
public class QuickSetupFirmwareFailActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CommonQuickSetupBean f56400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QsFirmwareViewModel f56401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EnumDeviceType f56402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f56403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f56404e;

    private void eh() {
        AutoUpdateHintActivity.INSTANCE.a(this, this.f56400a);
        finish();
    }

    private void fh() {
        startActivity(c.e(this.f56403d) ? DimmerPlugConnectLampsActivity.kh(this, this.f56404e, true, this.f56400a) : yc0.c.z(this.f56403d) ? WiFiSwitchDimmingTestActivity.yh(this, this.f56401b.B(), true, this.f56400a) : WiFiSwitchDimmingTestActivity.yh(this, this.f56404e, true, this.f56400a));
    }

    private void gh() {
        a.d(this, this.f56400a.isFromQuickDiscovery());
    }

    private void hh() {
        if (mh()) {
            eh();
            return;
        }
        if (this.f56401b.H()) {
            fh();
            return;
        }
        if (!this.f56401b.G()) {
            gh();
        } else if (this.f56401b.I()) {
            KasaHubAddChildDeviceActivity.vh(this, this.f56404e, false, true);
        } else {
            HubAddChildDeviceActivity.wh(this, this.f56404e, false, true);
        }
    }

    private void ih() {
        LightStripPlacementGuideActivity.jh(this, this.f56403d, true, this.f56400a.isFromQuickDiscovery());
    }

    private void jh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            CommonQuickSetupBean commonQuickSetupBean = (CommonQuickSetupBean) extras.getSerializable("common_quick_setup_bean");
            this.f56400a = commonQuickSetupBean;
            this.f56402c = j.w(commonQuickSetupBean);
            this.f56403d = j.u(this.f56400a);
        }
        this.f56404e = j.s(this.f56400a);
        this.f56401b = (QsFirmwareViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.f56404e)).get(QsFirmwareViewModel.class);
        Button button = (Button) findViewById(R.id.btn_done);
        Button button2 = (Button) findViewById(R.id.btn_precaution_use);
        TextView textView = (TextView) findViewById(R.id.tv_skip);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        textView.setOnClickListener(this);
        button.setVisibility(0);
        button2.setVisibility(8);
        textView.setVisibility(8);
        ((ImageView) findViewById(R.id.image_device)).setImageResource(f.b(this.f56402c, this.f56403d));
    }

    private boolean kh() {
        CommonQuickSetupBean commonQuickSetupBean = this.f56400a;
        return commonQuickSetupBean != null && commonQuickSetupBean.isKeepInherit();
    }

    public static void lh(Context context, CommonQuickSetupBean commonQuickSetupBean) {
        Intent intent = new Intent(context, (Class<?>) QuickSetupFirmwareFailActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("common_quick_setup_bean", commonQuickSetupBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private boolean mh() {
        return this.f56401b.C(this.f56400a) >= 2 && !kh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_done) {
            if (id2 == R.id.btn_precaution_use) {
                if (b.i(this.f56403d)) {
                    ih();
                    return;
                } else {
                    if (this.f56401b.H()) {
                        fh();
                        return;
                    }
                    return;
                }
            }
            if (id2 != R.id.tv_skip) {
                return;
            }
        }
        hh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_firmware_fail);
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
