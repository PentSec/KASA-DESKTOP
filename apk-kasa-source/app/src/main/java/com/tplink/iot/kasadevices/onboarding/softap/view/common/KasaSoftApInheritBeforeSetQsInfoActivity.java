package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.view.quicksetup.base.k;
import com.tplink.iot.view.quicksetup.bulb.kasa.SoftAPBulbConnectAPKasaActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import uo.s;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApInheritBeforeSetQsInfoActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f44433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WirelessInfoParams f44434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f44435c;

    class a extends com.tplink.iot.view.quicksetup.base.b {
        a() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            KasaSoftApInheritBeforeSetQsInfoActivity.this.jh(true);
        }
    }

    class b extends com.tplink.iot.view.quicksetup.base.b {
        b() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            KasaSoftApInheritBeforeSetQsInfoActivity.this.jh(false);
        }
    }

    private void fh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44433a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f44434b = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void gh() {
        this.f44435c = new k(this);
        ImageView imageView = (ImageView) findViewById(R.id.image_nav_back);
        imageView.setVisibility(0);
        imageView.setOnClickListener(this);
        ((TextViewPlus) findViewById(R.id.btn_follow)).setOnClickListener(new a());
        ((TextViewPlus) findViewById(R.id.tv_skip)).setOnClickListener(new b());
    }

    public static void hh(Context context, QuickSetupInfoBundle quickSetupInfoBundle, WirelessInfoParams wirelessInfoParams) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApInheritBeforeSetQsInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void ih(boolean z11) {
        this.f44433a.setSelectFollowInherit(z11);
        if (yc0.c.D(this.f44433a.getDeviceModel())) {
            SoftAPBulbConnectAPKasaActivity.yh(this, this.f44433a, this.f44434b);
        } else {
            KasaSoftApPairDeviceActivity.rh(this, this.f44433a, this.f44434b);
        }
        s.O(this.f44433a.getDeviceType(), this.f44433a.getDeviceModel(), this.f44433a.getDeviceIdMD5());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh(boolean z11) {
        if (ix.a.f(this, this.f44433a)) {
            ih(z11);
        } else {
            this.f44435c.d(this.f44433a.getBulbSSID());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.image_nav_back) {
            return;
        }
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.layout_kasa_onboarding_select_inherit_info);
        fh();
        gh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k kVar = this.f44435c;
        if (kVar != null) {
            kVar.b();
        }
    }
}
