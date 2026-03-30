package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;

/* JADX INFO: loaded from: classes4.dex */
public class KasaWifiLocationAllowActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f44500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPMaterialDialogV2 f44501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPMaterialDialogV2 f44502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPMaterialDialogV2 f44503d;

    class a extends com.tplink.iot.view.quicksetup.base.b {
        a() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            KasaWifiLocationAllowActivity.this.kh();
        }
    }

    class b extends com.tplink.iot.view.quicksetup.base.b {
        b() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            KasaWifiLocationAllowActivity.this.lh();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaWifiLocationAllowActivity.this.f44501b != null) {
                KasaWifiLocationAllowActivity.this.f44501b.dismiss();
            }
            KasaWifiLocationAllowActivity.this.lh();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaWifiLocationAllowActivity.this.f44501b != null) {
                KasaWifiLocationAllowActivity.this.f44501b.dismiss();
            }
            KasaWifiLocationAllowActivity.this.qh();
        }
    }

    class e implements com.tplink.iot.view.quicksetup.base.wifi.a {
        e() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.wifi.a
        public void a() {
            if (ActivityCompat.shouldShowRequestPermissionRationale(KasaWifiLocationAllowActivity.this, "android.permission.ACCESS_COARSE_LOCATION") && ActivityCompat.shouldShowRequestPermissionRationale(KasaWifiLocationAllowActivity.this, "android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            KasaWifiLocationAllowActivity.this.lh();
        }

        @Override // com.tplink.iot.view.quicksetup.base.wifi.a
        public void b() {
            KasaWifiLocationAllowActivity.this.kh();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaWifiLocationAllowActivity.this.f44503d != null) {
                KasaWifiLocationAllowActivity.this.f44503d.dismiss();
            }
            KasaWifiLocationAllowActivity.this.lh();
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaWifiLocationAllowActivity.this.f44503d != null) {
                KasaWifiLocationAllowActivity.this.f44503d.dismiss();
            }
            KasaWifiLocationAllowActivity.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    private void jh() {
        if (com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            nh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.c(this)) {
            com.tplink.iot.view.quicksetup.base.wifi.b.c(this);
            return;
        }
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.e(this)) {
            sh();
        } else if (com.tplink.iot.view.quicksetup.base.wifi.d.f(this)) {
            nh();
        } else {
            th();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        rh();
        KasaSoftApDeviceSsidEmptyActivity.lh(this, this.f44500a);
        finish();
    }

    private void mh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44500a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private void nh() {
        setResult(-1);
        finish();
    }

    private void oh() {
        ((ImageView) findViewById(R.id.image_nav_back)).setOnClickListener(this);
        ((AppSVGImageView) findViewById(R.id.image_svg_background)).setImageAsset("svg/softap/location_permission.svg");
        findViewById(R.id.btn_bottom).setOnClickListener(new a());
        findViewById(R.id.tv_skip).setOnClickListener(new b());
    }

    public static void ph(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) KasaWifiLocationAllowActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        com.tplink.iot.view.quicksetup.base.wifi.d.g(this);
    }

    private void rh() {
        r10.d.H0().h("has_refused_location_permission", true);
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
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_kasa_location_allow_wifi);
        mh();
        oh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (k.a() == 0) {
            return;
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f44501b;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f44501b = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f44502c;
        if (tPMaterialDialogV22 != null) {
            tPMaterialDialogV22.dismiss();
            this.f44502c = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV23 = this.f44503d;
        if (tPMaterialDialogV23 != null) {
            tPMaterialDialogV23.dismiss();
            this.f44503d = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        com.tplink.iot.view.quicksetup.base.wifi.b.a(i11, strArr, iArr, new e());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        jh();
    }

    void sh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f44503d;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_ble_location_access, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new f());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new g());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f44503d = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }

    void th() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f44501b;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_wifi_location_on, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new c());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new d());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f44501b = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
    }
}
