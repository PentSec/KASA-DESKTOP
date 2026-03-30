package com.tplink.hellotp.features.devicesettings.camera.nightvision;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.nightvision.view.KCNightVisionChoiceView;
import com.tplink.hellotp.features.devicesettings.camera.powersavemode.overlay.PowerSaveModeEnabledOverlayView;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.KCSensitivitySettingActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.DayNightMode;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import nf.g;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCNightVisionActivity extends AbstractMvpActivity<nf.b, nf.a> implements nf.b, g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f16405s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f16406v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f16407w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DayNightMode f16408k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f16409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private KCNightVisionChoiceView f16410p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PowerSaveModeEnabledOverlayView f16411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f16412r;

    class a implements PowerSaveModeEnabledOverlayView.b {
        a() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.powersavemode.overlay.PowerSaveModeEnabledOverlayView.b
        public void D() {
            KCNightVisionActivity.this.f16411q.setVisibility(8);
            KCNightVisionActivity.this.f16412r.setVisibility(8);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCNightVisionActivity kCNightVisionActivity = KCNightVisionActivity.this;
            KCNightVisionActivity.this.startActivityForResult(KCSensitivitySettingActivity.xh(kCNightVisionActivity, kCNightVisionActivity.f16409o), 16);
        }
    }

    class c implements xf.a {
        c() {
        }

        @Override // xf.a
        public void D() {
            if (KCNightVisionActivity.this.gh()) {
                if (KCNightVisionActivity.this.f16408k == null) {
                    KCNightVisionActivity.this.getPresenter().getMode();
                    return;
                }
                KCNightVisionActivity.this.f1(false);
                KCNightVisionActivity kCNightVisionActivity = KCNightVisionActivity.this;
                kCNightVisionActivity.j0(kCNightVisionActivity.f16408k);
            }
        }

        @Override // xf.a
        public void a() {
            if (KCNightVisionActivity.this.gh()) {
                KCNightVisionActivity.this.Fh();
                if (KCNightVisionActivity.this.f16408k == null) {
                    KCNightVisionActivity.this.getPresenter().getMode();
                    return;
                }
                KCNightVisionActivity.this.f1(false);
                KCNightVisionActivity kCNightVisionActivity = KCNightVisionActivity.this;
                kCNightVisionActivity.j0(kCNightVisionActivity.f16408k);
            }
        }
    }

    static {
        String simpleName = KCNightVisionActivity.class.getSimpleName();
        f16405s = simpleName + "EXTRA_DEVICE_CONTEXT";
        f16406v = simpleName + "EXTRA_MODE";
        f16407w = simpleName + "TAG_LOADING_DIALOG";
    }

    private void Bh() {
        if (xf.b.e(this.f16409o)) {
            f1(true);
            new xf.b(zd0.a.t(this.f10589a), this.f16409o).b(new c());
            return;
        }
        DayNightMode dayNightMode = this.f16408k;
        if (dayNightMode != null) {
            j0(dayNightMode);
        } else {
            f1(true);
            getPresenter().getMode();
        }
    }

    private void Dh() {
        if (getPresenter() != null) {
            L6(true);
            getPresenter().T7();
        }
    }

    private void Eh() {
        KCNightVisionChoiceView kCNightVisionChoiceView = (KCNightVisionChoiceView) findViewById(i.kc_night_vision_panel);
        this.f16410p = kCNightVisionChoiceView;
        kCNightVisionChoiceView.i(td0.b.Z(this.f16409o));
        this.f16410p.setNightVisionModeClickedListener(this);
        TextView textView = (TextView) findViewById(i.text_title);
        if (td0.b.Z(this.f16409o)) {
            this.f16410p.setSupportNightVisionMode(true);
            textView.setText(p.day_night_mode);
        } else {
            this.f16410p.setSupportNightVisionMode(false);
            textView.setText(p.kc_night_vision_setting);
        }
        this.f16412r = findViewById(i.disable_overlay);
        PowerSaveModeEnabledOverlayView powerSaveModeEnabledOverlayView = (PowerSaveModeEnabledOverlayView) findViewById(i.disable_power_save_mode_control);
        this.f16411q = powerSaveModeEnabledOverlayView;
        if (this.f16412r == null || powerSaveModeEnabledOverlayView == null) {
            return;
        }
        powerSaveModeEnabledOverlayView.setDeviceContext(this.f16409o);
        this.f16411q.setDisablePowerSaveModeListener(new a());
        ((TextView) findViewById(i.motion_detection_off_indicator)).setOnClickListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        PowerSaveModeEnabledOverlayView powerSaveModeEnabledOverlayView;
        if (!gh() || this.f16412r == null || (powerSaveModeEnabledOverlayView = this.f16411q) == null) {
            return;
        }
        powerSaveModeEnabledOverlayView.setVisibility(0);
        this.f16412r.setVisibility(0);
    }

    public static void Gh(Activity activity, DeviceContext deviceContext, DayNightMode dayNightMode) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) KCNightVisionActivity.class);
        intent.putExtra(f16405s, Utils.A0(deviceContext));
        intent.putExtra(f16406v, dayNightMode);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(boolean z11) {
        if (z11) {
            ln.b.d(this, ln.b.f82009a, true);
        } else {
            ln.b.g(this, ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: Ch, reason: merged with bridge method [inline-methods] */
    public nf.a i1() {
        if (getIntent() == null) {
            return null;
        }
        Bundle extras = getIntent().getExtras();
        String str = f16405s;
        if (extras.containsKey(str)) {
            this.f16409o = (DeviceContext) Utils.C(getIntent().getStringExtra(str), DeviceContextImpl.class);
        }
        Bundle extras2 = getIntent().getExtras();
        String str2 = f16406v;
        if (extras2.containsKey(str2)) {
            this.f16408k = (DayNightMode) getIntent().getSerializableExtra(str2);
        }
        return new nf.c(this.f16409o, td0.c.o(zd0.a.r()));
    }

    protected void L6(boolean z11) {
        if (z11) {
            ln.b.d(this, f16407w, true);
        } else {
            ln.b.g(this, f16407w);
        }
    }

    @Override // nf.b
    public void Qc(DayNightMode dayNightMode) {
        this.f16408k = dayNightMode;
        this.f16410p.setMode(dayNightMode);
    }

    @Override // nf.b
    public void T2(NightVisionMode nightVisionMode, boolean z11) {
        this.f16410p.setNightVisionMode(nightVisionMode, z11);
        L6(false);
    }

    @Override // nf.b
    public void j0(DayNightMode dayNightMode) {
        if (this.f10593e) {
            this.f16408k = dayNightMode;
            this.f16410p.setMode(dayNightMode);
        }
    }

    @Override // nf.b
    public void m1() {
        if (this.f10593e) {
            f1(false);
            this.f16410p.setMode(this.f16408k);
            Toast.makeText(this, getString(p.error_try_again_later), 0).show();
            L6(false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 16 && i12 == -1 && intent != null && intent.hasExtra("EXTRA_MOTION_ENABLED")) {
            this.f16410p.setMotionEnabled(intent.getBooleanExtra("EXTRA_MOTION_ENABLED", true));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getPresenter() != null) {
            getPresenter().F6(this.f16410p.getMode());
            getPresenter().j2(this.f16410p.getNightVisionMode());
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_night_vision_setting);
        Eh();
        Bh();
        if (td0.b.Z(this.f16409o)) {
            Dh();
        }
    }
}
