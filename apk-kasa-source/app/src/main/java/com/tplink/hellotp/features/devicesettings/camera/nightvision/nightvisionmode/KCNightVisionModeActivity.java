package com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode;

import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.devicesettings.camera.nightvision.view.KCNightVisionModeChoiceView;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCNightVisionModeActivity extends AbstractMvpActivity<b, a> implements b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f16420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f16421r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private NightVisionMode f16422k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f16423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private KCNightVisionModeChoiceView f16424p;

    static {
        String simpleName = KCNightVisionModeActivity.class.getSimpleName();
        f16420q = simpleName + "EXTRA_DEVICE_CONTEXT";
        f16421r = simpleName + "EXTRA_MODE";
    }

    private void f1(boolean z11) {
        if (z11) {
            ln.b.d(this, ln.b.f82009a, true);
        } else {
            ln.b.g(this, ln.b.f82009a);
        }
    }

    private void th() {
        NightVisionMode nightVisionMode = this.f16422k;
        if (nightVisionMode != null) {
            J4(nightVisionMode);
        } else {
            f1(true);
            getPresenter().getMode();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode.b
    public void Dc(NightVisionMode nightVisionMode) {
        this.f16422k = nightVisionMode;
        this.f16424p.setMode(nightVisionMode);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode.b
    public void J4(NightVisionMode nightVisionMode) {
        if (this.f10593e) {
            f1(false);
            this.f16422k = nightVisionMode;
            this.f16424p.setMode(nightVisionMode);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode.b
    public void m1() {
        if (this.f10593e) {
            f1(false);
            this.f16424p.setMode(this.f16422k);
            Toast.makeText(this, getString(p.error_try_again_later), 0).show();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getPresenter() != null) {
            getPresenter().r(this.f16424p.getMode());
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_night_vision_mode_setting);
        this.f16424p = (KCNightVisionModeChoiceView) findViewById(i.kc_night_vision_mode_panel);
        th();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: uh, reason: merged with bridge method [inline-methods] */
    public a i1() {
        if (getIntent() == null) {
            return null;
        }
        Bundle extras = getIntent().getExtras();
        String str = f16420q;
        if (extras.containsKey(str)) {
            this.f16423o = (DeviceContext) Utils.C(getIntent().getStringExtra(str), DeviceContextImpl.class);
        }
        Bundle extras2 = getIntent().getExtras();
        String str2 = f16421r;
        if (extras2.containsKey(str2)) {
            this.f16422k = (NightVisionMode) getIntent().getSerializableExtra(str2);
        }
        return new c(this.f16423o, td0.c.o(zd0.a.t(this.f10589a)));
    }
}
