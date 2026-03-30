package com.tplink.iot.view.quicksetup.ble;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class BlePlugConnectApFailedActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBean f55678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55680c;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            BlePlugConnectApFailedActivity.this.hh();
        }
    }

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BlePlugConnectApFailedActivity.this.f55680c = true;
            j.j0(BlePlugConnectApFailedActivity.this.f55678a, "PairingFailedPage");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        setResult(123);
        finish();
    }

    private void ih() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55678a = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f55679b = extras.getInt("wifi_error_code");
    }

    private void initView() {
        boolean zR = j.R(this.f55678a);
        j.n0(this, (TextView) findViewById(R.id.tv_contact_us), j.t(this.f55678a));
        findViewById(R.id.view_wpa_check).setVisibility(zR ? 8 : 0);
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        w0.h(this, (TextView) findViewById(R.id.failed_to_connect_one), R.string.quicksetup_failed_to_connect_wifi_step_follow, getString(R.string.quicksetup_failed_to_connect_wifi_step_password), new a());
        Button button = (Button) findViewById(R.id.btn_bottom);
        button.setText(getString(R.string.try_again));
        button.setOnClickListener(this);
        if (Objects.equals(this.f55678a.getDeviceType(), EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.getDeviceType()) || Objects.equals(this.f55678a.getDeviceType(), EnumDeviceType.TAPO_SWITCH.getDeviceType())) {
            ((PointTextView) findViewById(R.id.failed_to_connect_top)).setContent(getString(R.string.quicksetup_failed_to_connect_wifi_step_make_switch));
        }
        TextView textView = (TextView) findViewById(R.id.tv_error_code);
        if (this.f55679b == 1) {
            textView.setVisibility(8);
        } else {
            textView.setText(getString(R.string.cloud_connect_error_code, this.f55679b + ""));
            textView.setVisibility(0);
        }
        if (m.i()) {
            textView.setVisibility(8);
        }
    }

    public void jh() {
        j.q0(this, new b());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        jh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            setResult(-1);
            finish();
        } else {
            if (id2 != R.id.img_close) {
                return;
            }
            jh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_plug_wifi_connect_failed);
        ih();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f55680c) {
            j.j(this.f55678a);
        }
    }
}
