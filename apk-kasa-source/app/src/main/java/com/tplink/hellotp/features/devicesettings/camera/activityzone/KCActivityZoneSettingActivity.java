package com.tplink.hellotp.features.devicesettings.camera.activityzone;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.a0;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.Iterator;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCActivityZoneSettingActivity extends AbstractMvpActivity<com.tplink.hellotp.features.devicesettings.camera.activityzone.b, com.tplink.hellotp.features.devicesettings.camera.activityzone.a> implements com.tplink.hellotp.features.devicesettings.camera.activityzone.b {
    private static final String X = KCActivityZoneSettingActivity.class.getSimpleName() + "_ERROR_DIALOG";
    private DeviceContext A;
    private Integer I;
    private int L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewPortLayout f15905k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f15906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f15907p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f15908q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f15909r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f15910s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f15911v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f15912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private LiveStreamComponentView f15913x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f15914y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextureView f15915z;
    private boolean B = true;
    private boolean H = false;
    private ViewPortLayout.b M = new c();
    private View.OnClickListener P = new d();
    private View.OnClickListener Q = new e();
    private View.OnClickListener W = new f();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingActivity.this.onBackPressed();
        }
    }

    class b implements ViewTreeObserver.OnPreDrawListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            KCActivityZoneSettingActivity.this.f15913x.getViewTreeObserver().removeOnPreDrawListener(this);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) KCActivityZoneSettingActivity.this.f15905k.getLayoutParams();
            if (KCActivityZoneSettingActivity.this.f15915z.getLayoutParams() == null) {
                return true;
            }
            layoutParams.height = KCActivityZoneSettingActivity.this.f15915z.getLayoutParams().height;
            layoutParams.width = KCActivityZoneSettingActivity.this.f15915z.getLayoutParams().width;
            layoutParams.gravity = 17;
            KCActivityZoneSettingActivity.this.f15905k.setLayoutParams(layoutParams);
            return true;
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingActivity.this.f15905k.R();
            KCActivityZoneSettingActivity.this.f15905k.V();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingActivity.this.f15905k.a();
            KCActivityZoneSettingActivity.this.f15905k.V();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingActivity kCActivityZoneSettingActivity = KCActivityZoneSettingActivity.this;
            kCActivityZoneSettingActivity.Lh(kCActivityZoneSettingActivity.f15905k.getViewPorts());
        }
    }

    class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            KCActivityZoneSettingActivity.this.finish();
            dialogInterface.dismiss();
        }
    }

    private void Ah() {
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.a(stringExtra)) {
                this.A = this.f10589a.c().z(stringExtra);
            }
            if (getIntent().hasExtra("EXTRA_KEY_PRESET_INDEX")) {
                this.I = Integer.valueOf(getIntent().getIntExtra("EXTRA_KEY_PRESET_INDEX", -1));
            }
            if (getIntent().hasExtra("EXTRA_DETECTION_TYPE")) {
                this.L = getIntent().getIntExtra("EXTRA_DETECTION_TYPE", -1);
            }
        }
    }

    private boolean Bh() {
        return this.f15905k.getViewPortCount() < 4;
    }

    private boolean Ch() {
        View view = this.f15911v;
        return view != null && view.getVisibility() == 0;
    }

    private void Dh(boolean z11) {
        this.f15907p.setEnabled(z11);
    }

    private void Eh(boolean z11) {
        this.f15912w.setVisibility(z11 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh(boolean z11) {
        float translationY = this.f15912w.getTranslationY();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f15912w.getLayoutParams();
        float height = z11 ? 0.0f : this.f15912w.getHeight() + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
        if (translationY == 0.0f || height == 0.0f) {
            ViewCompat.animate(this.f15912w).setDuration(this.f15912w.getResources().getInteger(R.integer.config_shortAnimTime)).setInterpolator(new DecelerateInterpolator()).translationY(height).start();
        }
    }

    private void Gh(boolean z11) {
        this.f15911v.setVisibility(z11 ? 0 : 8);
        this.f15910s.setVisibility(z11 ? 0 : 8);
    }

    public static void Hh(Activity activity, DeviceContext deviceContext, int i11) {
        Ih(activity, deviceContext, -1, i11);
    }

    public static void Ih(Activity activity, DeviceContext deviceContext, int i11, int i12) {
        Intent intent = new Intent(activity, (Class<?>) KCActivityZoneSettingActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        if (i11 != -1) {
            intent.putExtra("EXTRA_KEY_PRESET_INDEX", i11);
        }
        intent.putExtra("EXTRA_DETECTION_TYPE", i12);
        activity.startActivity(intent);
    }

    public static void Jh(Activity activity, DeviceContext deviceContext, int i11, Boolean bool) {
        Intent intent = new Intent(activity, (Class<?>) KCActivityZoneSettingActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        intent.putExtra("EXTRA_IS_IN_HOME_AWAY_MODE", bool);
        if (i11 != -1) {
            intent.putExtra("EXTRA_KEY_PRESET_INDEX", i11);
        }
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh() {
        this.f15906o.setEnabled(this.f15905k.getSelectedViewPort() != null);
        Gh(this.f15905k.getViewPortCount() <= 0);
        Eh(this.f15905k.getViewPortCount() > 0);
        Dh(Bh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lh(List<hf.c> list) {
        List<DetectArea> listC = xe.c.c(this.f15905k.getContentRect(), list);
        if (1 == this.L) {
            getPresenter().T4(this.A, listC, this.I);
        } else {
            getPresenter().h5(this.A, listC, this.I);
        }
        this.H = true;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.b
    public void H0(boolean z11) {
        this.f15914y.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.b
    public void l(IOTResponse iOTResponse) {
        this.H = false;
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(this);
        builderTc.setPositiveButton(p.button_ok_uppercase, new g());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getResources().getString(p.alert_something_wrong_error_title), getResources().getString(p.alert_something_wrong_error_message), builderTc);
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(this, X);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.B) {
            super.onBackPressed();
        } else {
            if (!Ch() || this.H) {
                return;
            }
            Lh(this.f15905k.getViewPorts());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a0.j(getWindow().getDecorView());
        setContentView(j.activity_zone_setting);
        Ah();
        this.f15913x = (LiveStreamComponentView) findViewById(i.live_stream_component_view);
        this.f15915z = (TextureView) findViewById(i.live_view);
        ViewPortLayout viewPortLayout = (ViewPortLayout) findViewById(i.view_port_layout);
        this.f15905k = viewPortLayout;
        viewPortLayout.setViewPortLayoutListener(this.M);
        View viewFindViewById = findViewById(i.image_nav_back);
        this.f15910s = viewFindViewById;
        viewFindViewById.setOnClickListener(new a());
        View viewFindViewById2 = findViewById(i.view_empty);
        this.f15911v = viewFindViewById2;
        View viewFindViewById3 = viewFindViewById2.findViewById(i.button_add_zone);
        this.f15908q = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.Q);
        View viewFindViewById4 = findViewById(i.adding_mode_controls_view);
        this.f15912w = viewFindViewById4;
        View viewFindViewById5 = viewFindViewById4.findViewById(i.delete_button);
        this.f15906o = viewFindViewById5;
        viewFindViewById5.setOnClickListener(this.P);
        View viewFindViewById6 = this.f15912w.findViewById(i.add_button);
        this.f15907p = viewFindViewById6;
        viewFindViewById6.setOnClickListener(this.Q);
        View viewFindViewById7 = this.f15912w.findViewById(i.save_button);
        this.f15909r = viewFindViewById7;
        viewFindViewById7.setOnClickListener(this.W);
        this.f15914y = findViewById(i.updating_zone_progress_indicator);
        this.f15913x.getViewTreeObserver().addOnPreDrawListener(new b());
        Eh(false);
        Gh(false);
        if (1 == this.L) {
            getPresenter().A1(this.A, this.I);
        } else {
            getPresenter().d(this.A, this.I);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f15913x.E();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f15913x.c5(true);
        this.f15913x.M(this.A);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        if (z11) {
            a0.j(getWindow().getDecorView());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.b
    public void r(List<DetectArea> list) {
        if (xe.c.h(list)) {
            this.f15905k.Q();
            Gh(true);
            Eh(false);
        } else {
            RectF contentRect = this.f15905k.getContentRect();
            this.f15905k.Q();
            Iterator<DetectArea> it = list.iterator();
            while (it.hasNext()) {
                this.f15905k.b(xe.c.b(contentRect, it.next()));
            }
            Gh(this.f15905k.getViewPortCount() <= 0);
            Eh(true);
        }
        this.f15905k.V();
        Dh(Bh());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.b
    public void u() {
        this.H = false;
        this.B = false;
        onBackPressed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: zh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.camera.activityzone.a i1() {
        return new com.tplink.hellotp.features.devicesettings.camera.activityzone.c(zd0.a.s(this));
    }

    class c implements ViewPortLayout.b {
        c() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void a(hf.c cVar) {
            KCActivityZoneSettingActivity.this.Kh();
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void b(hf.c cVar, boolean z11) {
            KCActivityZoneSettingActivity.this.Fh(!z11);
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void c(hf.c cVar) {
            KCActivityZoneSettingActivity.this.Kh();
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void e(hf.c cVar) {
            KCActivityZoneSettingActivity.this.Kh();
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void d() {
        }
    }
}
