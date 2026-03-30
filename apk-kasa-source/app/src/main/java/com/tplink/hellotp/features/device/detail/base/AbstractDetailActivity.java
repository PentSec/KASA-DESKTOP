package com.tplink.hellotp.features.device.detail.base;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.detail.camera.CameraDetailActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import rb.e;
import rb.f;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDetailActivity<V extends c, P extends b<V>> extends AbstractMvpActivity<V, P> implements on.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    protected DeviceContext f12735k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected DeviceType f12736o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected on.c f12737p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Bundle f12738q;

    @Nullable
    private DeviceContext th() {
        if (getIntent() == null) {
            return null;
        }
        i iVarU = i.u();
        String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        DeviceContext deviceContextZ = iVarU.c().z(stringExtra);
        if (deviceContextZ != null) {
            return deviceContextZ;
        }
        finish();
        return new DeviceContextImpl();
    }

    @Nullable
    private DeviceType uh() {
        if (getIntent() == null) {
            return null;
        }
        String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_TYPE");
        DeviceType deviceTypeFromValue = TextUtils.isEmpty(stringExtra) ? null : DeviceType.fromValue(stringExtra);
        return (deviceTypeFromValue == null || deviceTypeFromValue == DeviceType.UNKNOWN) ? DeviceType.getDeviceTypeFrom(this.f12735k) : deviceTypeFromValue;
    }

    private void wh() {
        DeviceContext deviceContext = this.f12735k;
        if (deviceContext != null && DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType())) {
            CameraDetailActivity.Fh(this, this.f12735k, false, false);
            finish();
        }
    }

    private void xh() {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_detail_begin").g(AnalyticsUtil.a(this.f12735k)).h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("device_detail_end").h());
    }

    private void yh() {
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("device_detail_end").g(AnalyticsUtil.a(this.f12735k)).h());
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        this.f12737p.o(fragment, str);
    }

    @Override // android.app.Activity
    public void finish() {
        on.c cVar = this.f12737p;
        if (cVar != null ? cVar.f() : false) {
            return;
        }
        super.finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f12737p.n();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f12735k = th();
        this.f12736o = uh();
        this.f12737p = new on.c(this, f.f87881k4);
        this.f12738q = bundle;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (this.f12738q == null) {
            xh();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (isChangingConfigurations()) {
            return;
        }
        yh();
    }

    protected void vh() {
        this.f12737p.i();
        wh();
        DeviceContext deviceContext = this.f12735k;
        Fragment fragmentC = deviceContext != null ? e.c(deviceContext) : null;
        if (fragmentC == null) {
            return;
        }
        L2(fragmentC, f.f87881k4);
    }
}
