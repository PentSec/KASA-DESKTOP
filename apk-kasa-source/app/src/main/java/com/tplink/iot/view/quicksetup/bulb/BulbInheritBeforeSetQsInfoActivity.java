package com.tplink.iot.view.quicksetup.bulb;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.view.quicksetup.base.k;
import com.tplink.iot.view.quicksetup.bulb.kasa.SoftAPBulbConnectAPKasaActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class BulbInheritBeforeSetQsInfoActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f55856a = new QuickSetupInfoBundle();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WirelessInfoParams f55857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f55858c;

    class a extends com.tplink.iot.view.quicksetup.base.b {
        a() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            s.V(BulbInheritBeforeSetQsInfoActivity.this.f55856a);
            BulbInheritBeforeSetQsInfoActivity.this.kh(true);
        }
    }

    class b extends com.tplink.iot.view.quicksetup.base.b {
        b() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            s.T(BulbInheritBeforeSetQsInfoActivity.this.f55856a);
            BulbInheritBeforeSetQsInfoActivity.this.kh(false);
        }
    }

    private void gh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55856a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f55857b = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void hh() {
        this.f55858c = new k(this);
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_follow)).setOnClickListener(new a());
        ((TextView) findViewById(R.id.tv_skip)).setOnClickListener(new b());
    }

    public static void ih(Context context, QuickSetupInfoBundle quickSetupInfoBundle, WirelessInfoParams wirelessInfoParams) {
        Intent intent = new Intent(context, (Class<?>) BulbInheritBeforeSetQsInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void jh(boolean z11) {
        this.f55856a.setSelectFollowInherit(z11);
        if (m.i()) {
            SoftAPBulbConnectAPKasaActivity.yh(this, this.f55856a, this.f55857b);
        } else {
            SoftAPBulbConnectAPActivity.Eh(this, this.f55856a, this.f55857b);
        }
        s.O(this.f55856a.getDeviceType(), this.f55856a.getDeviceModel(), this.f55856a.getDeviceIdMD5());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh(boolean z11) {
        if (ix.a.f(this, this.f55856a)) {
            jh(z11);
        } else {
            this.f55858c.d(this.f55856a.getBulbSSID());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_back) {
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
        setContentView(R.layout.activity_bulb_inherit_before_set_qs_info);
        gh();
        hh();
        s.R(this.f55856a);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k kVar = this.f55858c;
        if (kVar != null) {
            kVar.b();
        }
    }
}
