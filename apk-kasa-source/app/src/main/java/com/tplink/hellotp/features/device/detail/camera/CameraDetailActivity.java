package com.tplink.hellotp.features.device.detail.camera;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.features.device.detail.base.NoMvpDetailActivity;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import eb.e;
import fb.h;
import pn.a;
import rb.f;
import u7.j;
import vb.q;

/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasacamera/play/videoPlay")
public class CameraDetailActivity extends NoMvpDetailActivity {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f12764x = a.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceContext f12765r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f12766s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12767v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f12768w;

    private void Ah() {
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(stringExtra)) {
                DeviceContext deviceContextZ = this.f10589a.c().z(stringExtra);
                this.f12765r = deviceContextZ;
                if (deviceContextZ == null) {
                    String stringExtra2 = getIntent().getStringExtra("EXTRA_KEY_DEVICE_CONTEXT");
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        this.f12765r = (DeviceContext) JsonUtils.c(stringExtra2, DeviceContextImpl.class);
                    }
                }
            }
            this.f12766s = getIntent().getBooleanExtra("EXTRA_IS_WATCH_LIVE", false);
            this.f12767v = getIntent().getBooleanExtra("EXTRA_FORCE_LANDSCAPE", false);
            this.f12768w = getIntent().getBooleanExtra("EXTRA_SHOW_CLIP_STILL_PROCESSING", false);
        }
    }

    public static Intent Bh(Context context, DeviceContext deviceContext, boolean z11, boolean z12) {
        return Ch(context, deviceContext, z11, z12, false);
    }

    public static Intent Ch(Context context, DeviceContext deviceContext, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent(context, (Class<?>) CameraDetailActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        intent.putExtra("EXTRA_KEY_DEVICE_CONTEXT", JsonUtils.p(deviceContext));
        intent.putExtra("EXTRA_IS_WATCH_LIVE", z11);
        intent.putExtra("EXTRA_FORCE_LANDSCAPE", z12);
        intent.putExtra("EXTRA_SHOW_CLIP_STILL_PROCESSING", z13);
        return intent;
    }

    private void Dh(Bundle bundle) {
        Ah();
        if (bundle == null) {
            Bundle bundle2 = new Bundle();
            if (this.f12765r != null && bundle == null) {
                zh();
                this.f12737p.i();
                bundle2.putBoolean("EXTRA_IS_WATCH_LIVE", this.f12766s);
                bundle2.putBoolean("EXTRA_IN_CLIP_NOT_READY_STATE", this.f12768w);
                bundle2.putSerializable("EXTRA_KEY_DEVICE_CONTEXT", (DeviceContextImpl) this.f12765r);
                Fragment fragmentB = q.b(this.f12765r, bundle2);
                if (fragmentB == null) {
                    return;
                } else {
                    L2(fragmentB, f.f87881k4);
                }
            }
            if (this.f12767v && Eh()) {
                setRequestedOrientation(0);
            }
        }
    }

    private boolean Eh() {
        return getResources().getConfiguration().orientation == 1;
    }

    public static void Fh(Activity activity, DeviceContext deviceContext, boolean z11, boolean z12) {
        activity.startActivity(Bh(activity, deviceContext, z11, z12));
    }

    private void zh() {
        for (int i11 = 0; i11 < getSupportFragmentManager().getBackStackEntryCount(); i11++) {
            getSupportFragmentManager().popBackStack();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity, android.app.Activity
    public void finish() {
        super.finish();
        setRequestedOrientation(1);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity, com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        setContentView(j.activity_base_layout);
        Dh(bundle);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(false);
        super.onDestroy();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity, com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (isChangingConfigurations()) {
            return;
        }
        h.k().h();
        e.d().c();
    }
}
