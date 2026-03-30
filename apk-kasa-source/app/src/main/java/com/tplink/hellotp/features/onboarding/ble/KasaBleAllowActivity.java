package com.tplink.hellotp.features.onboarding.ble;

import an.h;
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
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import df0.g;
import io.reactivex.disposables.b;
import java.util.concurrent.TimeUnit;
import ni.d;
import u7.i;
import u7.j;
import ze0.q;

/* JADX INFO: loaded from: classes3.dex */
public class KasaBleAllowActivity extends TPActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f18624i = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialogV2 f18625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f18626g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaBleAllowActivity.this.f18625f != null) {
                KasaBleAllowActivity.this.f18625f.dismiss();
            }
        }
    }

    private void Ah() {
        d.e(this);
    }

    private void Ch() {
        sh();
        this.f18626g = q.e0(1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).G(new g() { // from class: ni.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83506a.zh((Long) obj);
            }
        }).L0();
    }

    private void sh() {
        b bVar = this.f18626g;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    private void th() {
        if (d.d(this)) {
            uh();
        }
    }

    private void uh() {
        setResult(-1);
        finish();
    }

    private void vh() {
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
    }

    private void wh() {
        ((ImageView) findViewById(i.img_back)).setOnClickListener(this);
        ((Button) findViewById(i.btn_bottom)).setOnClickListener(new View.OnClickListener() { // from class: ni.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f83508a.xh(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(View view) {
        if (d.d(this)) {
            uh();
        } else if (d.c(this)) {
            Ah();
        } else {
            ActivityCompat.requestPermissions(this, f18624i, 32);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(View view) {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f18625f;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
        }
        vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(Long l11) throws Exception {
        th();
    }

    void Bh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f18625f;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(j.layout_ble_permission, (ViewGroup) null, false);
            viewInflate.findViewById(i.tv_permission_cancel).setOnClickListener(new a());
            viewInflate.findViewById(i.tv_permission_allow).setOnClickListener(new View.OnClickListener() { // from class: ni.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f83507a.yh(view);
                }
            });
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f18625f = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.img_back) {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(j.kasa_ble_allow_activity);
        wh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i11 == 32) {
            if (h.d(iArr, f18624i)) {
                Ah();
            } else {
                if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.BLUETOOTH_CONNECT") && ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.BLUETOOTH_SCAN")) {
                    return;
                }
                Bh();
            }
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Ch();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        sh();
    }
}
