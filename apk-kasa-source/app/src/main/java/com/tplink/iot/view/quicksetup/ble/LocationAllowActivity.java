package com.tplink.iot.view.quicksetup.ble;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.util.concurrent.TimeUnit;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public class LocationAllowActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPMaterialDialogV2 f55731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPMaterialDialogV2 f55732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPMaterialDialogV2 f55733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.b f55734e;

    class a extends com.tplink.iot.view.quicksetup.base.b {
        a() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            LocationAllowActivity.this.mh();
        }
    }

    class b extends com.tplink.iot.view.quicksetup.base.b {
        b() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            LocationAllowActivity.this.nh();
        }
    }

    class c implements com.tplink.iot.view.quicksetup.base.ble.a {
        c() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void a(int i11) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(LocationAllowActivity.this, "android.permission.ACCESS_COARSE_LOCATION") && ActivityCompat.shouldShowRequestPermissionRationale(LocationAllowActivity.this, "android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            if (z70.b.d()) {
                LocationAllowActivity.this.nh();
            } else {
                LocationAllowActivity.this.vh();
            }
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void b(int i11) {
            LocationAllowActivity.this.mh();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationAllowActivity.this.f55732c != null) {
                LocationAllowActivity.this.f55732c.dismiss();
            }
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationAllowActivity.this.f55732c != null) {
                LocationAllowActivity.this.f55732c.dismiss();
            }
            LocationAllowActivity.this.qh();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationAllowActivity.this.f55733d != null) {
                LocationAllowActivity.this.f55733d.dismiss();
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationAllowActivity.this.f55733d != null) {
                LocationAllowActivity.this.f55733d.dismiss();
            }
            LocationAllowActivity.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    private void kh() {
        io.reactivex.disposables.b bVar = this.f55734e;
        if (bVar != null) {
            bVar.dispose();
            this.f55734e = null;
        }
    }

    private void lh() {
        boolean zSh = sh();
        if ((z70.b.d() && zSh) || (com.tplink.iot.view.quicksetup.base.ble.d.c(this) && com.tplink.iot.view.quicksetup.base.ble.d.h(this))) {
            ph();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh() {
        boolean zC = r10.d.H0().c("has_refused_location_permission", false);
        if (z70.b.d() && zC) {
            ph();
            return;
        }
        if (!com.tplink.iot.view.quicksetup.base.ble.d.h(this)) {
            com.tplink.iot.view.quicksetup.base.ble.b.d(this);
        } else if (com.tplink.iot.view.quicksetup.base.ble.d.c(this)) {
            ph();
        } else {
            uh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        r10.d.H0().h("has_refused_location_permission", true);
    }

    private void oh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55730a = extras.getString("device");
    }

    private void ph() {
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
    }

    private void rh() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        findViewById(R.id.tv_skip).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_bottom)).setOnClickListener(new a());
        TextView textView = (TextView) findViewById(R.id.tv_skip);
        textView.setVisibility(z70.b.d() ? 0 : 8);
        textView.setOnClickListener(new b());
    }

    private boolean sh() {
        return r10.d.H0().c("has_refused_location_permission", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th(Long l11) throws Exception {
        lh();
    }

    private void wh() {
        kh();
        this.f55734e = q.e0(1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: dx.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74864a.th((Long) obj);
            }
        }).L0();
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
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_location_allow_ble);
        oh();
        rh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (k.a() == 0) {
            return;
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55731b;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f55731b = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f55732c;
        if (tPMaterialDialogV22 != null) {
            tPMaterialDialogV22.dismiss();
            this.f55732c = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV23 = this.f55733d;
        if (tPMaterialDialogV23 != null) {
            tPMaterialDialogV23.dismiss();
            this.f55733d = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        com.tplink.iot.view.quicksetup.base.ble.b.a(i11, strArr, iArr, new c());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        wh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        kh();
    }

    void uh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55733d;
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
            this.f55733d = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }

    void vh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55732c;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_ble_location_permission, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new d());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new e());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f55732c = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
    }
}
