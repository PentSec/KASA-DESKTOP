package com.tplink.hellotp.features.devicesettings.camera.rotation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCSetRotationActivity extends AbstractMvpActivity<zf.b, zf.a> implements zf.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f16584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f16585q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f16586k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.devicesettings.camera.rotation.view.KCSetRotationChoiceView f16587o;

    static {
        String simpleName = KCSetRotationActivity.class.getSimpleName();
        f16584p = simpleName + "EXTRA_DEVICE_CONTEXT";
        f16585q = simpleName + "EXTRA_ROTATION_DEGREE";
    }

    private void f1(boolean z11) {
        if (z11) {
            ln.b.b(this, ln.b.f82009a);
        } else {
            ln.b.g(this, ln.b.f82009a);
        }
    }

    private void uh() {
        this.f16587o = (com.tplink.hellotp.features.devicesettings.camera.rotation.view.KCSetRotationChoiceView) findViewById(i.kc_rotation_panel);
        if (this.f16586k.intValue() != -1) {
            c0(this.f16586k);
        } else {
            f1(true);
            getPresenter().V7();
        }
    }

    public static void vh(Activity activity, DeviceContext deviceContext, Integer num) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) KCSetRotationActivity.class);
        intent.putExtra(f16584p, Utils.A0(deviceContext));
        intent.putExtra(f16585q, num);
        activity.startActivity(intent);
    }

    @Override // zf.b
    public void c0(Integer num) {
        this.f16586k = num;
        this.f16587o.setRotationDegree(num);
        if (this.f10593e) {
            f1(false);
        }
    }

    @Override // zf.b
    public void lf(Integer num) {
        this.f16586k = num;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        getPresenter().n(this.f16587o.getRotationDegree());
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_rotation_setting);
        uh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] */
    public zf.a i1() {
        if (getIntent() == null) {
            return null;
        }
        Bundle extras = getIntent().getExtras();
        String str = f16584p;
        DeviceContext deviceContext = extras.containsKey(str) ? (DeviceContext) Utils.C(getIntent().getStringExtra(str), DeviceContextImpl.class) : null;
        Bundle extras2 = getIntent().getExtras();
        String str2 = f16585q;
        if (extras2.containsKey(str2)) {
            this.f16586k = Integer.valueOf(getIntent().getIntExtra(str2, -1));
        }
        return new zf.c(deviceContext, td0.c.o(zd0.a.r()));
    }

    @Override // zf.b
    public void z7() {
        if (this.f10593e) {
            f1(false);
        }
        this.f16587o.setRotationDegree(this.f16586k);
        Toast.makeText(this, getString(p.error_try_again_later), 0).show();
    }
}
