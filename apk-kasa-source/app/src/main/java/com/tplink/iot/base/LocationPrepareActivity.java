package com.tplink.iot.base;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.Utils.g1;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;

/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/tapo/permissionmanage/location")
public class LocationPrepareActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f24836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f24837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f24838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f24839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPMaterialDialogV2 f24840e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationPrepareActivity.this.f24840e != null) {
                LocationPrepareActivity.this.f24840e.dismiss();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationPrepareActivity.this.f24840e != null) {
                LocationPrepareActivity.this.f24840e.dismiss();
            }
            LocationPrepareActivity.this.jh();
        }
    }

    class c implements com.tplink.iot.view.quicksetup.base.ble.a {
        c() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void a(int i11) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(LocationPrepareActivity.this, "android.permission.ACCESS_COARSE_LOCATION") && ActivityCompat.shouldShowRequestPermissionRationale(LocationPrepareActivity.this, "android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            LocationPrepareActivity.this.nh();
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void b(int i11) {
            LocationPrepareActivity.this.kh();
            LocationPrepareActivity.this.ih();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        if (m00.a.a(this)) {
            finish();
        }
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        this.f24836a = (ImageView) findViewById(R.id.img_location_state);
        this.f24837b = (ImageView) findViewById(R.id.img_permission_state);
        this.f24838c = (ViewGroup) findViewById(R.id.location_permission);
        this.f24839d = (TextView) findViewById(R.id.tv_permission_allow);
        this.f24836a.setOnClickListener(this);
        this.f24838c.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        lh();
        mh();
    }

    private void lh() {
        if (m00.a.b(this)) {
            this.f24836a.setEnabled(false);
            g1.b(this.f24836a);
        } else {
            this.f24836a.setEnabled(true);
            this.f24836a.setImageResource(R.mipmap.switch_off);
        }
    }

    private void mh() {
        if (m00.a.c(this)) {
            this.f24838c.setEnabled(false);
            this.f24839d.setVisibility(8);
            this.f24837b.setVisibility(0);
        } else {
            this.f24838c.setEnabled(true);
            this.f24839d.setVisibility(0);
            this.f24837b.setVisibility(8);
        }
    }

    void nh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f24840e;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_location_permission, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new a());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new b());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f24840e = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.img_back) {
            finish();
        } else if (id2 == R.id.img_location_state) {
            startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        } else {
            if (id2 != R.id.location_permission) {
                return;
            }
            com.tplink.iot.view.quicksetup.base.ble.b.d(this);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_location_prepare);
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f24840e;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f24840e = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        com.tplink.iot.view.quicksetup.base.ble.b.a(i11, strArr, iArr, new c());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        kh();
        ih();
    }
}
