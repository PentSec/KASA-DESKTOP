package com.tplink.iot.view.quicksetup.ble;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.tplink.iot.view.quicksetup.base.broadcast.ble.BLEStateOnReceiver;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class BlePrepareActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f55683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPCircleProgressBar f55684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f55685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f55686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearLayout f55687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LinearLayout f55688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RelativeLayout f55689g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RelativeLayout f55690i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TPMaterialDialogV2 f55691k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f55692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f55693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f55694q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private BLEStateOnReceiver f55695r;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BlePrepareActivity.this.f55691k != null) {
                BlePrepareActivity.this.f55691k.dismiss();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BlePrepareActivity.this.f55691k != null) {
                BlePrepareActivity.this.f55691k.dismiss();
            }
            BlePrepareActivity.this.qh();
        }
    }

    class c implements com.tplink.iot.view.quicksetup.base.ble.a {
        c() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void a(int i11) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(BlePrepareActivity.this, "android.permission.ACCESS_COARSE_LOCATION") && ActivityCompat.shouldShowRequestPermissionRationale(BlePrepareActivity.this, "android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            BlePrepareActivity.this.yh();
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void b(int i11) {
            BlePrepareActivity.this.th();
            BlePrepareActivity.this.mh();
        }
    }

    class d implements cx.a {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BlePrepareActivity.this.isDestroyed() || BlePrepareActivity.this.isFinishing()) {
                    return;
                }
                BlePrepareActivity.this.mh();
            }
        }

        d() {
        }

        @Override // cx.a
        public void a() {
            BlePrepareActivity.this.f55683a.setVisibility(8);
            BlePrepareActivity.this.f55684b.setVisibility(0);
            BlePrepareActivity.this.f55684b.h();
        }

        @Override // cx.a
        public void b() {
            BlePrepareActivity.this.uh(true);
            BlePrepareActivity.this.f55693p.postDelayed(new a(), 200L);
        }

        @Override // cx.a
        public void c() {
            BlePrepareActivity.this.uh(false);
        }
    }

    private void initView() {
        this.f55693p = new Handler();
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_android_6);
        this.f55688f = linearLayout;
        this.f55692o = true;
        linearLayout.setVisibility(0);
        this.f55683a = (ImageView) findViewById(R.id.img_ble_state);
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) findViewById(R.id.progress);
        this.f55684b = tPCircleProgressBar;
        tPCircleProgressBar.setProgressBarColor(ContextCompat.getColor(this, R.color.common_iot_main_blue));
        this.f55685c = (ImageView) findViewById(R.id.img_location_state);
        this.f55686d = (ImageView) findViewById(R.id.img_permission_state);
        this.f55689g = (RelativeLayout) findViewById(R.id.rl_location_access);
        this.f55690i = (RelativeLayout) findViewById(R.id.location_permission);
        this.f55685c.setOnClickListener(this);
        this.f55686d.setOnClickListener(this);
        this.f55683a.setOnClickListener(this);
        this.f55687e = (LinearLayout) findViewById(R.id.ll_ble);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.b(this)) {
            finish();
        }
    }

    private void nh() {
        boolean zC = com.tplink.iot.view.quicksetup.base.ble.d.c(this);
        boolean zH = com.tplink.iot.view.quicksetup.base.ble.d.h(this);
        if (zC && zH) {
            this.f55688f.setVisibility(8);
        } else {
            this.f55688f.setVisibility(0);
        }
        if (zC) {
            this.f55689g.setVisibility(8);
        } else {
            this.f55689g.setVisibility(0);
            this.f55685c.setEnabled(true);
            this.f55685c.setImageResource(R.mipmap.switch_off);
        }
        if (zH) {
            this.f55690i.setVisibility(8);
            return;
        }
        this.f55690i.setVisibility(0);
        this.f55686d.setEnabled(true);
        this.f55686d.setImageResource(R.mipmap.switch_off);
    }

    private void oh() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.d(this)) {
            this.f55687e.setVisibility(8);
            return;
        }
        this.f55683a.setEnabled(true);
        this.f55683a.setImageResource(R.mipmap.switch_off);
        this.f55687e.setVisibility(0);
    }

    private void ph() {
        oh();
        if (this.f55692o) {
            nh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
    }

    private void rh() {
        if (this.f55695r == null) {
            BLEStateOnReceiver bLEStateOnReceiver = new BLEStateOnReceiver();
            this.f55695r = bLEStateOnReceiver;
            bLEStateOnReceiver.b(new d());
            k10.a.a(this, this.f55695r, BLEStateOnReceiver.a());
        }
    }

    private void sh() {
        com.tplink.iot.view.quicksetup.base.ble.d.i(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        xh();
        if (this.f55692o) {
            vh();
            wh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh(boolean z11) {
        if (this.f55684b.e()) {
            this.f55684b.i();
            this.f55684b.setVisibility(4);
            this.f55683a.setVisibility(0);
        }
        if (z11) {
            this.f55683a.setEnabled(false);
            this.f55683a.setImageResource(R.mipmap.permission_ok);
        } else {
            this.f55683a.setEnabled(true);
            this.f55683a.setImageResource(R.mipmap.switch_off);
        }
    }

    private void vh() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.c(this)) {
            this.f55685c.setEnabled(false);
            this.f55685c.setImageResource(R.mipmap.permission_ok);
        } else {
            this.f55685c.setEnabled(true);
            this.f55685c.setImageResource(R.mipmap.switch_off);
        }
    }

    private void wh() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.h(this)) {
            this.f55686d.setEnabled(false);
            this.f55686d.setImageResource(R.mipmap.permission_ok);
        } else {
            this.f55686d.setEnabled(true);
            this.f55686d.setImageResource(R.mipmap.switch_off);
        }
    }

    private void xh() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.d(this)) {
            this.f55683a.setEnabled(false);
            this.f55683a.setImageResource(R.mipmap.permission_ok);
        } else {
            if (this.f55684b.e()) {
                return;
            }
            this.f55683a.setEnabled(true);
            this.f55683a.setImageResource(R.mipmap.switch_off);
        }
    }

    private void zh() {
        BLEStateOnReceiver bLEStateOnReceiver = this.f55695r;
        if (bLEStateOnReceiver != null) {
            unregisterReceiver(bLEStateOnReceiver);
            this.f55695r = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.img_back /* 2131364544 */:
                finish();
                break;
            case R.id.img_ble_state /* 2131364545 */:
                sh();
                break;
            case R.id.img_location_state /* 2131364564 */:
                startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                break;
            case R.id.img_permission_state /* 2131364570 */:
                com.tplink.iot.view.quicksetup.base.ble.b.d(this);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_ble_prepare);
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Handler handler = this.f55693p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55691k;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f55691k = null;
        }
        zh();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (this.f55692o) {
            com.tplink.iot.view.quicksetup.base.ble.b.a(i11, strArr, iArr, new c());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.f55694q) {
            th();
            mh();
        } else {
            this.f55694q = false;
            ph();
            rh();
        }
    }

    void yh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55691k;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_ble_location_permission, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new a());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new b());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f55691k = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }
}
