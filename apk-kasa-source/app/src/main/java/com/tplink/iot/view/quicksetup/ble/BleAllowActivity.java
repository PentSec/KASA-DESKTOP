package com.tplink.iot.view.quicksetup.ble;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import df0.g;
import java.util.concurrent.TimeUnit;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public class BleAllowActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPMaterialDialogV2 f55608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.reactivex.disposables.b f55609b;

    class a extends com.tplink.iot.view.quicksetup.base.b {
        a() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            if (com.tplink.iot.view.quicksetup.base.ble.d.f(BleAllowActivity.this)) {
                BleAllowActivity.this.lh();
            } else if (com.tplink.iot.view.quicksetup.base.ble.d.e(BleAllowActivity.this)) {
                BleAllowActivity.this.ph();
            } else {
                com.tplink.iot.view.quicksetup.base.ble.b.c(BleAllowActivity.this);
            }
        }
    }

    class b implements com.tplink.iot.view.quicksetup.base.ble.a {
        b() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void a(int i11) {
            if (i11 == 32) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(BleAllowActivity.this, "android.permission.BLUETOOTH_CONNECT") && ActivityCompat.shouldShowRequestPermissionRationale(BleAllowActivity.this, "android.permission.BLUETOOTH_SCAN")) {
                    return;
                }
                BleAllowActivity.this.qh();
            }
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void b(int i11) {
            if (i11 == 32) {
                BleAllowActivity.this.ph();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BleAllowActivity.this.f55608a != null) {
                BleAllowActivity.this.f55608a.dismiss();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BleAllowActivity.this.f55608a != null) {
                BleAllowActivity.this.f55608a.dismiss();
            }
            BleAllowActivity.this.mh();
        }
    }

    private void jh() {
        io.reactivex.disposables.b bVar = this.f55609b;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    private void kh() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.f(this)) {
            lh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh() {
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
    }

    private void nh() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_bottom)).setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(Long l11) throws Exception {
        kh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        com.tplink.iot.view.quicksetup.base.ble.d.i(this);
    }

    private void rh() {
        jh();
        this.f55609b = q.e0(1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).G(new g() { // from class: dx.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74859a.oh((Long) obj);
            }
        }).L0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_back) {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_ble_allow);
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        com.tplink.iot.view.quicksetup.base.ble.b.a(i11, strArr, iArr, new b());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        rh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        jh();
    }

    void qh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55608a;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_ble_permission, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new c());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new d());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f55608a = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }
}
