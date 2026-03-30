package com.tplink.hellotp.features.devicesettings.camera.resolution;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.devicesettings.camera.powersavemode.overlay.PowerSaveModeEnabledOverlayView;
import com.tplink.hellotp.features.devicesettings.camera.resolution.view.KCResolutionChoiceView;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import u7.i;
import u7.j;
import u7.p;
import yf.c;

/* JADX INFO: loaded from: classes3.dex */
public class KCSetResolutionActivity extends AbstractMvpActivity<yf.b, yf.a> implements yf.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f16559v = KCSetResolutionActivity.class.getSimpleName() + "EXTRA_DEVICE_ID";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private VideoResolution f16560k = VideoResolution.RESOLUTION_720P;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f16561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContext f16562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private KCResolutionChoiceView f16563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private PowerSaveModeEnabledOverlayView f16564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f16565s;

    class a implements PowerSaveModeEnabledOverlayView.b {
        a() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.powersavemode.overlay.PowerSaveModeEnabledOverlayView.b
        public void D() {
            KCSetResolutionActivity.this.f16564r.setVisibility(8);
            KCSetResolutionActivity.this.f16565s.setVisibility(8);
        }
    }

    class b implements xf.a {
        b() {
        }

        @Override // xf.a
        public void D() {
            if (KCSetResolutionActivity.this.gh()) {
                KCSetResolutionActivity.this.f1(false);
                KCSetResolutionActivity.this.Eh();
            }
        }

        @Override // xf.a
        public void a() {
            if (KCSetResolutionActivity.this.gh()) {
                KCSetResolutionActivity.this.f1(false);
                KCSetResolutionActivity.this.Fh();
                KCSetResolutionActivity.this.Eh();
            }
        }
    }

    private void Ah() {
        if (!xf.b.e(this.f16562p)) {
            Eh();
        } else {
            f1(true);
            new xf.b(zd0.a.t(this.f10589a), this.f16562p).b(new b());
        }
    }

    private void Dh() {
        this.f16563q = (KCResolutionChoiceView) findViewById(i.resolution_selection_panel);
        this.f16565s = findViewById(i.disable_overlay);
        PowerSaveModeEnabledOverlayView powerSaveModeEnabledOverlayView = (PowerSaveModeEnabledOverlayView) findViewById(i.disable_power_save_mode_control);
        this.f16564r = powerSaveModeEnabledOverlayView;
        if (this.f16565s == null || powerSaveModeEnabledOverlayView == null) {
            return;
        }
        powerSaveModeEnabledOverlayView.setDeviceContext(this.f16562p);
        this.f16564r.setDisablePowerSaveModeListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f16562p, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            this.f16560k = cameraDeviceState.getVideoResolution();
        }
        DeviceContext deviceContext = this.f16562p;
        if (deviceContext != null) {
            Ch(this.f16560k, 1, deviceContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        PowerSaveModeEnabledOverlayView powerSaveModeEnabledOverlayView;
        if (!gh() || this.f16565s == null || (powerSaveModeEnabledOverlayView = this.f16564r) == null) {
            return;
        }
        powerSaveModeEnabledOverlayView.setVisibility(0);
        this.f16565s.setVisibility(0);
    }

    public static void Gh(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) KCSetResolutionActivity.class);
        intent.putExtra(f16559v, str);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(boolean z11) {
        if (gh()) {
            if (z11) {
                ln.b.d(this, ln.b.f82009a, true);
            } else {
                ln.b.g(this, ln.b.f82009a);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: Bh, reason: merged with bridge method [inline-methods] */
    public yf.a i1() {
        if (getIntent().getExtras() != null) {
            Bundle extras = getIntent().getExtras();
            String str = f16559v;
            if (extras.containsKey(str)) {
                this.f16562p = this.f10589a.c().z(getIntent().getStringExtra(str));
            }
        }
        return new c(this.f16562p, td0.c.o(zd0.a.r()));
    }

    @Override // yf.b
    public void Cg(VideoResolution videoResolution) {
        this.f16560k = videoResolution;
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f16562p, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            cameraDeviceState.setVideoResolution(this.f16560k);
        }
        this.f10589a.c().i0(this.f16562p);
    }

    public void Ch(VideoResolution videoResolution, int i11, DeviceContext deviceContext) {
        this.f16560k = videoResolution;
        this.f16561o = i11;
        this.f16563q.setResolution(videoResolution, deviceContext);
    }

    @Override // yf.b
    public void X4() {
        Toast.makeText(this, getString(p.error_try_again_later), 0).show();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getPresenter() != null) {
            getPresenter().u5(this.f16563q.getResolution(), this.f16561o);
            CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f16562p, CameraDeviceState.class);
            if (cameraDeviceState != null) {
                cameraDeviceState.setVideoResolution(this.f16563q.getResolution());
            }
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_resolution_setting);
        Dh();
        Ah();
    }
}
