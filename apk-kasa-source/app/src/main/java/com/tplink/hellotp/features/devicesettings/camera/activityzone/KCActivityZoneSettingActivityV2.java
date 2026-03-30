package com.tplink.hellotp.features.devicesettings.camera.activityzone;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.devicesettings.DetectionTypeView;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingFragmentV2;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.dialog.DetectionBottomSheetDialog;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCActivityZoneSettingActivityV2 extends TPActivity implements KCActivityZoneSettingFragmentV2.i, DetectionBottomSheetDialog.c {
    private static final String L = "KCActivityZoneSettingActivityV2";
    private static boolean M = false;
    private boolean A;
    private KCActivityZoneSettingFragmentV2 B;
    private KCActivityZoneSettingFragmentV2 H;
    private List<DetectArea> I;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TitleBarView f15923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f15924g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f15925i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f15926k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DetectionTypeView f15927o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f15928p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DetectionTypeView f15929q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f15930r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeviceContext f15932v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f15934x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f15935y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f15936z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15931s = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Integer f15933w = -1;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingActivityV2.this.Nh();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingActivityV2.this.Fh();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DetectionBottomSheetDialog.kd(KCActivityZoneSettingActivityV2.this.f15932v.getDeviceId(), KCActivityZoneSettingActivityV2.this.f15934x).show(KCActivityZoneSettingActivityV2.this.getSupportFragmentManager(), "DetectionBottomSheetDialog");
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KCActivityZoneSettingActivityV2.this.f15931s) {
                return;
            }
            KCActivityZoneSettingActivityV2.this.Rh(true);
            KCActivityZoneSettingActivityV2.this.Ih();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KCActivityZoneSettingActivityV2.this.f15931s) {
                KCActivityZoneSettingActivityV2.this.Rh(false);
                KCActivityZoneSettingActivityV2.this.Ih();
            }
        }
    }

    class f implements TPMaterialDialogV2.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            KCActivityZoneSettingActivityV2.this.finish();
        }
    }

    private void Ah() {
        View viewFindViewById = findViewById(i.detection_tag_container);
        this.f15924g = viewFindViewById;
        viewFindViewById.setVisibility((this.f15935y || Bh()) ? 8 : 0);
        View viewFindViewById2 = findViewById(i.ll_detection_disable_info);
        this.f15925i = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new c());
        this.f15926k = (TextView) findViewById(i.tv_detection_disable);
        if (this.f15935y) {
            return;
        }
        DetectionTypeView detectionTypeView = (DetectionTypeView) findViewById(i.motion_detection_tag);
        this.f15927o = detectionTypeView;
        detectionTypeView.setImageView(h.detection_list_motion_detection_selected);
        DetectionTypeView detectionTypeView2 = this.f15927o;
        int i11 = i.iv_detection_tag_view_container;
        this.f15928p = detectionTypeView2.findViewById(i11);
        this.f15927o.setOnClickListener(new d());
        DetectionTypeView detectionTypeView3 = (DetectionTypeView) findViewById(i.person_detection_tag);
        this.f15929q = detectionTypeView3;
        detectionTypeView3.setImageView(h.detection_list_person_detection_selected);
        this.f15930r = this.f15929q.findViewById(i11);
        this.f15929q.setOnClickListener(new e());
        Rh(!Ch());
    }

    private boolean Ch() {
        return this.f15934x == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(View view) {
        Gh();
    }

    private void Eh(Bundle bundle) {
        if (bundle.containsKey("EXTRA_KEY_DEVICE_ID")) {
            String string = bundle.getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.a(string)) {
                this.f15932v = this.f10589a.c().z(string);
            }
        }
        if (bundle.containsKey("EXTRA_KEY_PRESET_INDEX")) {
            this.f15933w = Integer.valueOf(bundle.getInt("EXTRA_KEY_PRESET_INDEX", -1));
        }
        if (bundle.containsKey("EXTRA_DETECTION_TYPE")) {
            this.f15934x = bundle.getInt("EXTRA_DETECTION_TYPE", 0);
        }
        if (bundle.containsKey("EXTRA_IS_FROM_DETECTION_LIST")) {
            this.f15935y = bundle.getBoolean("EXTRA_IS_FROM_DETECTION_LIST", false);
        }
        if (bundle.containsKey("EXTRA_KEY_MOTION_ENABLE_STATUS")) {
            this.f15936z = bundle.getBoolean("EXTRA_KEY_MOTION_ENABLE_STATUS", true);
        }
        if (bundle.containsKey("EXTRA_KEY_PERSON_ENABLE_STATUS")) {
            this.A = bundle.getBoolean("EXTRA_KEY_PERSON_ENABLE_STATUS", true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2 = this.B;
        if (kCActivityZoneSettingFragmentV2 != null && this.H != null) {
            if (!kCActivityZoneSettingFragmentV2.je() && !this.H.je()) {
                Kh(getString(p.no_zones_alert));
                return;
            }
            if (!this.B.je()) {
                Kh(getString(p.activity_zone_not_added, getString(p.activity_center_filter_motion_detection)));
                return;
            } else if (this.H.je()) {
                Gh();
                return;
            } else {
                Kh(getString(p.activity_zone_not_added, getString(p.person_detection_ftt_person_detection_title)));
                return;
            }
        }
        if (kCActivityZoneSettingFragmentV2 != null) {
            if (kCActivityZoneSettingFragmentV2.je()) {
                Gh();
                return;
            } else {
                Kh(getString(p.activity_zone_not_added, getString(p.activity_center_filter_motion_detection)));
                return;
            }
        }
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV22 = this.H;
        if (kCActivityZoneSettingFragmentV22 == null) {
            finish();
        } else if (kCActivityZoneSettingFragmentV22.je()) {
            Gh();
        } else {
            Kh(getString(p.activity_zone_not_added, getString(p.person_detection_ftt_person_detection_title)));
        }
    }

    private void Gh() {
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2 = this.B;
        if (kCActivityZoneSettingFragmentV2 != null) {
            kCActivityZoneSettingFragmentV2.Ke();
        }
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV22 = this.H;
        if (kCActivityZoneSettingFragmentV22 != null) {
            kCActivityZoneSettingFragmentV22.Ke();
        }
    }

    public static void Hh(boolean z11) {
        M = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih() {
        if (Ch()) {
            Lh();
        } else {
            Jh();
        }
    }

    private void Jh() {
        if (this.B != null) {
            Qh(true);
            return;
        }
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2De = KCActivityZoneSettingFragmentV2.De(this.f15932v, this.f15933w.intValue(), this.f15934x);
        this.B = kCActivityZoneSettingFragmentV2De;
        L2(kCActivityZoneSettingFragmentV2De, "FRAGMENT_MOTION_TAG");
    }

    private void Kh(String str) {
        new TPMaterialDialogV2.Builder(this).k(str, u7.f.common_tplink_light_gray).o(p.common_save, u7.f.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: xe.a
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f92730a.Dh(view);
            }
        }).l(p.common_cancel, u7.f.common_iot_light_black, null).g(8, 8).setCancelable(false).create().show();
    }

    private void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(i.container, fragment, str).addToBackStack(L).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(L, r.d(e11));
        }
    }

    private void Lh() {
        if (this.H != null) {
            Qh(false);
            return;
        }
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2De = KCActivityZoneSettingFragmentV2.De(this.f15932v, this.f15933w.intValue(), this.f15934x);
        this.H = kCActivityZoneSettingFragmentV2De;
        L2(kCActivityZoneSettingFragmentV2De, "FRAGMENT_PERSON_TAG");
    }

    private void Mh(boolean z11) {
        if (z11) {
            new TPMaterialDialogV2.Builder(this).i(p.discard_changes_tip, u7.f.common_tplink_light_gray).o(p.common_discard, u7.f.common_iot_main_blue, new f()).l(p.keep_editing, u7.f.common_iot_light_black, null).g(8, 8).setCancelable(false).create().show();
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh() {
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2 = this.B;
        if (kCActivityZoneSettingFragmentV2 != null && this.H != null) {
            Mh(kCActivityZoneSettingFragmentV2.me() || this.H.me());
            return;
        }
        if (kCActivityZoneSettingFragmentV2 != null) {
            Mh(kCActivityZoneSettingFragmentV2.me());
            return;
        }
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV22 = this.H;
        if (kCActivityZoneSettingFragmentV22 != null) {
            Mh(kCActivityZoneSettingFragmentV22.me());
        } else {
            finish();
        }
    }

    public static void Oh(Activity activity, DeviceContext deviceContext, int i11, int i12, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent(activity, (Class<?>) KCActivityZoneSettingActivityV2.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        if (i11 != -1) {
            intent.putExtra("EXTRA_KEY_PRESET_INDEX", i11);
        }
        intent.putExtra("EXTRA_DETECTION_TYPE", i12);
        intent.putExtra("EXTRA_IS_FROM_DETECTION_LIST", z11);
        intent.putExtra("EXTRA_KEY_MOTION_ENABLE_STATUS", z12);
        intent.putExtra("EXTRA_KEY_PERSON_ENABLE_STATUS", z13);
        activity.startActivity(intent);
    }

    public static void Ph(Activity activity, DeviceContext deviceContext, int i11, boolean z11, boolean z12, boolean z13) {
        Oh(activity, deviceContext, -1, i11, z11, z12, z13);
    }

    private void Qh(boolean z11) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            if (z11) {
                KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2 = this.H;
                if (kCActivityZoneSettingFragmentV2 != null) {
                    fragmentTransactionBeginTransaction.hide(kCActivityZoneSettingFragmentV2);
                }
                KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV22 = this.B;
                if (kCActivityZoneSettingFragmentV22 != null) {
                    fragmentTransactionBeginTransaction.show(kCActivityZoneSettingFragmentV22);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    return;
                }
                return;
            }
            KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV23 = this.B;
            if (kCActivityZoneSettingFragmentV23 != null) {
                fragmentTransactionBeginTransaction.hide(kCActivityZoneSettingFragmentV23);
            }
            KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV24 = this.H;
            if (kCActivityZoneSettingFragmentV24 != null) {
                fragmentTransactionBeginTransaction.show(kCActivityZoneSettingFragmentV24);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } catch (IllegalStateException e11) {
            r.b(L, r.d(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rh(boolean z11) {
        if (z11) {
            this.f15931s = true;
            this.f15934x = 0;
            KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2 = this.B;
            if (kCActivityZoneSettingFragmentV2 != null) {
                Sh(kCActivityZoneSettingFragmentV2.je());
            }
            this.f15928p.setBackground(ContextCompat.getDrawable(this, h.bg_motion_detection_selected));
            this.f15927o.setTitleTextAlpha(1.0f);
            this.f15930r.setBackground(ContextCompat.getDrawable(this, h.bg_detection_unselected));
            this.f15929q.setTitleTextAlpha(0.5f);
            this.f15929q.w(!this.A);
            return;
        }
        this.f15931s = false;
        this.f15934x = 1;
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV22 = this.H;
        if (kCActivityZoneSettingFragmentV22 != null) {
            Sh(kCActivityZoneSettingFragmentV22.je());
        }
        this.f15928p.setBackground(ContextCompat.getDrawable(this, h.bg_detection_unselected));
        this.f15927o.setTitleTextAlpha(0.5f);
        this.f15927o.w(!this.f15936z);
        this.f15930r.setBackground(ContextCompat.getDrawable(this, h.bg_person_detection_selected));
        this.f15929q.setTitleTextAlpha(1.0f);
    }

    private void Sh(boolean z11) {
        if (Ch()) {
            if (this.A) {
                this.f15929q.w(false);
                this.f15925i.setVisibility(8);
                return;
            }
            this.f15929q.w(true);
            this.f15925i.setVisibility(0);
            if (z11) {
                this.f15926k.setText(getString(p.detection_disabled_has_areas, getString(p.person_detection_ftt_person_detection_title)));
                return;
            } else {
                this.f15926k.setText(getString(p.detection_disabled_no_areas, getString(p.person_detection_ftt_person_detection_title)));
                return;
            }
        }
        if (this.f15936z) {
            this.f15927o.w(false);
            this.f15925i.setVisibility(8);
            return;
        }
        this.f15927o.w(true);
        this.f15925i.setVisibility(0);
        if (z11) {
            this.f15926k.setText(getString(p.detection_disabled_has_areas, getString(p.activity_center_filter_motion_detection)));
        } else {
            this.f15926k.setText(getString(p.detection_disabled_no_areas, getString(p.activity_center_filter_motion_detection)));
        }
    }

    private void initView() {
        TitleBarView titleBarView = (TitleBarView) findViewById(i.toolbar);
        this.f15923f = titleBarView;
        titleBarView.setVisibility(Bh() ? 8 : 0);
        View viewFindViewById = this.f15923f.findViewById(i.image_nav_icon);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a());
        }
        View viewFindViewById2 = this.f15923f.findViewById(i.text_nav_action);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new b());
        }
        Ah();
    }

    private void wh() {
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.a(stringExtra)) {
                this.f15932v = this.f10589a.c().z(stringExtra);
            }
            if (getIntent().hasExtra("EXTRA_KEY_PRESET_INDEX")) {
                this.f15933w = Integer.valueOf(getIntent().getIntExtra("EXTRA_KEY_PRESET_INDEX", -1));
            }
            if (getIntent().hasExtra("EXTRA_DETECTION_TYPE")) {
                this.f15934x = getIntent().getIntExtra("EXTRA_DETECTION_TYPE", 0);
            }
            if (getIntent().hasExtra("EXTRA_IS_FROM_DETECTION_LIST")) {
                this.f15935y = getIntent().getBooleanExtra("EXTRA_IS_FROM_DETECTION_LIST", false);
            }
            if (getIntent().hasExtra("EXTRA_KEY_MOTION_ENABLE_STATUS")) {
                this.f15936z = getIntent().getBooleanExtra("EXTRA_KEY_MOTION_ENABLE_STATUS", true);
            }
            if (getIntent().hasExtra("EXTRA_KEY_PERSON_ENABLE_STATUS")) {
                this.A = getIntent().getBooleanExtra("EXTRA_KEY_PERSON_ENABLE_STATUS", true);
            }
        }
    }

    private void xh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentByTag("FRAGMENT_MOTION_TAG") != null) {
            this.B = (KCActivityZoneSettingFragmentV2) supportFragmentManager.findFragmentByTag("FRAGMENT_MOTION_TAG");
        }
        if (supportFragmentManager.findFragmentByTag("FRAGMENT_PERSON_TAG") != null) {
            this.H = (KCActivityZoneSettingFragmentV2) supportFragmentManager.findFragmentByTag("FRAGMENT_PERSON_TAG");
        }
        if (Ch()) {
            KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2 = this.B;
            if (kCActivityZoneSettingFragmentV2 != null && kCActivityZoneSettingFragmentV2.fe() != null) {
                this.I = this.B.fe();
            }
            this.B = null;
            return;
        }
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV22 = this.H;
        if (kCActivityZoneSettingFragmentV22 != null && kCActivityZoneSettingFragmentV22.fe() != null) {
            this.I = this.H.fe();
        }
        this.H = null;
    }

    public static boolean zh() {
        return M;
    }

    protected boolean Bh() {
        return getResources().getConfiguration().orientation == 2;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (Bh()) {
            setRequestedOrientation(1);
        } else {
            Nh();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_setting_activity_zone_v2);
        if (bundle == null) {
            wh();
        } else {
            Eh(bundle);
        }
        initView();
        if (bundle == null) {
            Ih();
        } else {
            xh();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("EXTRA_KEY_DEVICE_ID", this.f15932v.getDeviceId());
        bundle.putInt("EXTRA_KEY_PRESET_INDEX", this.f15933w.intValue());
        bundle.putInt("EXTRA_DETECTION_TYPE", this.f15934x);
        bundle.putBoolean("EXTRA_IS_FROM_DETECTION_LIST", this.f15935y);
        bundle.putBoolean("EXTRA_KEY_MOTION_ENABLE_STATUS", this.f15936z);
        bundle.putBoolean("EXTRA_KEY_PERSON_ENABLE_STATUS", this.A);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingFragmentV2.i
    public void p4(boolean z11) {
        if (this.f15935y) {
            return;
        }
        Sh(z11);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.dialog.DetectionBottomSheetDialog.c
    public void q4() {
        if (Ch()) {
            this.A = true;
        } else {
            this.f15936z = true;
        }
        Ah();
    }

    public List<DetectArea> yh() {
        return this.I;
    }
}
