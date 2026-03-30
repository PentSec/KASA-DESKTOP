package com.tplink.iot.view.main;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tplink.hellotp.features.activitycenterold.ActivityCenterFragment;
import com.tplink.hellotp.features.home.startup.HomeStartupModalPromptExecutor;
import com.tplink.hellotp.features.legalconsent.returninguser.LegalUpdatesActivity;
import com.tplink.iot.debug.floatingwindow.DebugFloatingWindow;
import com.tplink.iot.kasahome.KasaHomeFragment;
import com.tplink.iot.kasahome.viewmodel.KasaHomeInteractViewModel;
import com.tplink.iot.kasame.KasaMeFragment;
import com.tplink.iot.robot.tab.RobotFragment;
import com.tplink.iot.view.home.HomeFragment;
import com.tplink.iot.view.home.base.HomeBaseFragment;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewFragment;
import com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment;
import com.tplink.iot.view.me.MeFragment;
import com.tplink.iot.view.smart.SmartFragment;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.core.l;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.core.o;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libbaseui.main.TabNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import j70.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import rh.a;
import uo.n;
import uo.q;
import x7.i;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/main/main", priority = 100)
public class MainActivity extends BaseActivity {
    private boolean A;
    private boolean B;
    private boolean H;
    private String I;
    private String L;
    private String M;
    private String W;
    private String X;
    MenuItem Y;
    private KasaHomeInteractViewModel Z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55448b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BottomNavigationView f55450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f55451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f55453g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f55454i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f55455k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f55456o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f55457p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f55459q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f55460r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f55461s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f55462v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f55463w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f55464x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f55465y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f55466z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55447a = MainActivity.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, BaseFragment> f55449c = new HashMap();
    private boolean P = false;
    private boolean Q = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private a.g f55458p0 = new d();

    class a implements j {
        a() {
        }

        @Override // j70.j
        public void a(String str) {
            Activity activityC;
            if (TextUtils.isEmpty(str) || (activityC = l.c()) == null || !TextUtils.equals(str, "tapo_pageid_tapocare_ads")) {
                return;
            }
            if (yz.b.e()) {
                BillingActivity.fh(MainActivity.this, v.D());
                return;
            }
            Intent intent = new Intent(activityC, (Class<?>) BillingActivity.class);
            intent.putExtra("url", v.j());
            activityC.startActivity(intent);
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            MainActivity.this.kh();
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            MainActivity.this.kh();
        }
    }

    class e implements BottomNavigationView.OnNavigationItemSelectedListener {
        e() {
        }

        @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
        public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
            switch (menuItem.getItemId()) {
                case R.id.tab_activity /* 2131368413 */:
                    MainActivity.this.hi("main_activity");
                    break;
                case R.id.tab_camera /* 2131368414 */:
                    MainActivity.this.hi("main_camera");
                    break;
                case R.id.tab_home /* 2131368415 */:
                    MainActivity.this.Lh();
                    MainActivity.this.hi("main_home");
                    break;
                case R.id.tab_me /* 2131368418 */:
                    if (m.i()) {
                        q.r();
                    }
                    MainActivity.this.hi("main_me");
                    break;
                case R.id.tab_preview /* 2131368421 */:
                    MainActivity.this.hi("main_preview");
                    break;
                case R.id.tab_robot /* 2131368423 */:
                    MainActivity.this.hi("main_robot");
                    break;
                case R.id.tab_smart /* 2131368428 */:
                    MainActivity.this.hi("main_smart");
                    zo.a.g();
                    break;
            }
            return true;
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55472a;

        static {
            int[] iArr = new int[TabNotification.values().length];
            f55472a = iArr;
            try {
                iArr[TabNotification.SELECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55472a[TabNotification.UNSELECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh() {
        LegalUpdatesActivity.uh(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lh() {
        String str = this.f55448b;
        if (str == null || !str.equals("main_home")) {
            return;
        }
        this.Z.T(!Boolean.TRUE.equals(this.Z.q().getValue()) ? 1 : 0);
    }

    private void Mh() {
        if (TextUtils.isEmpty(this.f55455k)) {
            return;
        }
        e70.e.t().e(this.f55455k);
        this.f55455k = null;
    }

    private void Nh(@Nullable Intent intent) {
        ArrayList<String> stringArrayListExtra;
        if (intent == null || !intent.hasExtra("com.tplink.tapo.EXTRA_FAILED_DEVICES") || (stringArrayListExtra = intent.getStringArrayListExtra("com.tplink.tapo.EXTRA_FAILED_DEVICES")) == null || stringArrayListExtra.isEmpty()) {
            return;
        }
        String stringExtra = intent.getStringExtra("com.tplink.tapo.EXTRA_SHORTCUT_NAME");
        String string = getString(R.string.smart_action_execute_fail_summary);
        if (!TextUtils.isEmpty(stringExtra)) {
            string = getString(R.string.smart_action_execute_shortcut, stringExtra) + "\n" + string;
        }
        h.C(this, stringArrayListExtra, getString(R.string.smart_action_execute_fail_title), string);
    }

    private void Oh() {
        hi("main_home");
    }

    private void Ph(Bundle bundle) {
        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bv_bottomNavigation);
        this.f55450d = bottomNavigationView;
        bottomNavigationView.setLabelVisibilityMode(1);
        this.f55450d.setItemIconTintList(null);
        if (m.i()) {
            this.f55450d.setItemIconSize(com.tplink.iot.Utils.j.a(this, 30.0f));
            this.f55450d.setItemTextAppearanceActive(R.style.kasa_bottom_selected_text);
            this.f55450d.setItemTextAppearanceInactive(R.style.kasa_bottom_normal_text);
            this.f55450d.inflateMenu(R.menu.kasa_main_tab_iot_cloud);
            this.f55450d.setBackgroundColor(getResources().getColor(R.color.color_F7F7F7));
        } else {
            this.f55450d.setItemTextAppearanceActive(R.style.bottom_selected_text);
            this.f55450d.setItemTextAppearanceInactive(R.style.bottom_normal_text);
            this.f55450d.inflateMenu(R.menu.main_tab_iot_cloud);
        }
        this.f55450d.setOnNavigationItemSelectedListener(new e());
        if (bundle == null) {
            Oh();
        } else {
            Yh(bundle.getString("current_tag", "main_home"));
        }
        this.Y = this.f55450d.getMenu().findItem(R.id.tab_home);
    }

    @NonNull
    private BaseFragment Qh(String str) {
        if (str == null) {
            return m.i() ? new KasaHomeFragment() : new HomeFragment();
        }
        switch (str) {
            case "main_camera":
                return new TapoCameraPreviewFragment();
            case "main_home":
                return m.i() ? new KasaHomeFragment() : new HomeFragment();
            case "main_preview":
                return new CameraPreviewFragment();
            case "main_activity":
                return ActivityCenterFragment.de();
            case "main_robot":
                return new RobotFragment();
            case "main_smart":
                return new SmartFragment();
            case "main_me":
                return m.i() ? new KasaMeFragment() : new MeFragment();
            default:
                return m.i() ? new KasaHomeFragment() : new HomeFragment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Uh(Intent intent) {
        this.f55455k = intent.getStringExtra("task_id");
        Mh();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Vh(BaseFragment baseFragment, TabNotification tabNotification) {
        if (baseFragment == 0) {
            return;
        }
        try {
            g10.a aVar = (g10.a) baseFragment;
            if (f.f55472a[tabNotification.ordinal()] != 2) {
                return;
            }
            aVar.u3();
        } catch (ClassCastException unused) {
            qb0.a.d("MainActivity", "Fragment cannot be cast to TabPage");
        }
    }

    private void Yh(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "main_home";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        for (Fragment fragment : supportFragmentManager.getFragments()) {
            if ((fragment instanceof HomeFragment) || (fragment instanceof KasaHomeFragment)) {
                this.f55449c.put("main_home", (BaseFragment) fragment);
            } else if (fragment instanceof TapoCameraPreviewFragment) {
                this.f55449c.put("main_camera", (BaseFragment) fragment);
            } else if (fragment instanceof SmartFragment) {
                this.f55449c.put("main_smart", (BaseFragment) fragment);
            } else if ((fragment instanceof MeFragment) || (fragment instanceof KasaMeFragment)) {
                this.f55449c.put("main_me", (BaseFragment) fragment);
            } else if (fragment instanceof RobotFragment) {
                this.f55449c.put("main_robot", (BaseFragment) fragment);
            } else if (fragment instanceof CameraPreviewFragment) {
                this.f55449c.put("main_preview", (BaseFragment) fragment);
            } else if (fragment instanceof ActivityCenterFragment) {
                this.f55449c.put("main_activity", (BaseFragment) fragment);
            }
            fragmentTransactionBeginTransaction.hide(fragment);
        }
        this.f55448b = str;
        BaseFragment baseFragmentQh = this.f55449c.get(str);
        if (baseFragmentQh == null) {
            baseFragmentQh = Qh(this.f55448b);
            this.f55449c.put(this.f55448b, baseFragmentQh);
        }
        if (baseFragmentQh.isAdded()) {
            fragmentTransactionBeginTransaction.show(baseFragmentQh);
        } else {
            fragmentTransactionBeginTransaction.add(R.id.container_layout, baseFragmentQh, this.f55448b);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private boolean ci() {
        Boolean bool = Boolean.TRUE;
        return bool.equals(this.Z.q().getValue()) || bool.equals(this.Z.r().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ei() {
        new HomeStartupModalPromptExecutor(io.b.d(io.b.c())).N0(this);
    }

    private void gi() {
        this.Z.r().observe(this, new b());
        this.Z.q().observe(this, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hi(String str) {
        BaseFragment baseFragment;
        String str2 = this.f55448b;
        if (str2 == null || !str2.equals(str)) {
            if (m.i() && this.Y != null) {
                if (TextUtils.equals(str, "main_home") && ci()) {
                    this.Y.setTitle(R.string.common_top);
                    this.Y.setIcon(R.drawable.kasa_home_go_top);
                } else {
                    this.Y.setIcon(R.drawable.kasa_home_tab_selector);
                    this.Y.setTitle(R.string.main_home);
                }
            }
            BaseFragment baseFragmentQh = this.f55449c.get(str);
            if (baseFragmentQh == null) {
                baseFragmentQh = Qh(str);
                this.f55449c.put(str, baseFragmentQh);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            String str3 = this.f55448b;
            if (str3 != null && (baseFragment = this.f55449c.get(str3)) != null) {
                fragmentTransactionBeginTransaction.hide(baseFragment);
                Vh(baseFragment, TabNotification.UNSELECTED);
            }
            if ((baseFragmentQh instanceof RobotFragment) && !TextUtils.isEmpty(this.f55462v)) {
                Bundle bundle = new Bundle();
                bundle.putString("device_id_md5", this.f55462v);
                baseFragmentQh.setArguments(bundle);
                this.f55462v = null;
            }
            if (baseFragmentQh.isAdded()) {
                fragmentTransactionBeginTransaction.show(baseFragmentQh);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.container_layout, baseFragmentQh, str);
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            Vh(baseFragmentQh, TabNotification.SELECTED);
            this.f55448b = str;
            invalidateOptionsMenu();
        }
    }

    private void ji() {
        new rh.a(td0.c.o(zd0.a.r()), this.f55458p0, e9.c.d(this), rh.b.f(this)).r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        if (this.Y != null) {
            if (ci()) {
                this.Y.setIcon(R.drawable.kasa_home_go_top);
                this.Y.setTitle(R.string.common_top);
            } else {
                this.Y.setIcon(R.drawable.kasa_home_tab_selector);
                this.Y.setTitle(R.string.main_home);
            }
        }
    }

    private void ki(MotionEvent motionEvent) {
        TapoCameraPreviewFragment tapoCameraPreviewFragment = (TapoCameraPreviewFragment) this.f55449c.get("main_camera");
        if (tapoCameraPreviewFragment == null || !tapoCameraPreviewFragment.isAdded() || tapoCameraPreviewFragment.isHidden()) {
            return;
        }
        tapoCameraPreviewFragment.mh(motionEvent);
    }

    private void lh() {
        if (w10.c.U()) {
            return;
        }
        w10.c.r0();
        n.s(hy.a.a(this), hy.a.b(this));
    }

    private void li() {
        TapoCameraPreviewFragment tapoCameraPreviewFragment = (TapoCameraPreviewFragment) this.f55449c.get("main_camera");
        if (tapoCameraPreviewFragment == null || !tapoCameraPreviewFragment.isAdded()) {
            return;
        }
        tapoCameraPreviewFragment.nh();
    }

    public static Intent mh(Context context) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.putExtra("EXTRA_TARGET_TAG", "main_activity");
        return intent;
    }

    public boolean Ah() {
        return this.B;
    }

    public boolean Bh() {
        return this.A;
    }

    public String Ch() {
        return this.f55464x;
    }

    public boolean Dh() {
        return this.H;
    }

    public String Eh() {
        return this.f55465y;
    }

    public String Fh() {
        String str = this.W;
        this.W = null;
        return str;
    }

    public String Gh() {
        String str = this.I;
        this.I = null;
        return str;
    }

    public String Hh() {
        String str = this.X;
        this.X = null;
        return str;
    }

    public String Ih() {
        String str = this.M;
        this.M = null;
        return str;
    }

    public String Jh() {
        String str = this.L;
        this.L = null;
        return str;
    }

    public boolean Rh() {
        return "main_home".equals(this.f55448b);
    }

    public boolean Sh() {
        boolean z11 = this.P;
        this.P = false;
        return z11;
    }

    public boolean Th() {
        boolean z11 = this.Q;
        this.Q = false;
        return z11;
    }

    public void Wh(int i11) {
        RobotFragment robotFragment = (RobotFragment) this.f55449c.get("main_robot");
        if (robotFragment == null || !robotFragment.isAdded()) {
            return;
        }
        robotFragment.Gd(i11);
    }

    public void Xh() {
        HomeFragment homeFragment = (HomeFragment) this.f55449c.get("main_home");
        if (homeFragment != null) {
            homeFragment.Gl();
        }
    }

    public void Zh(boolean z11) {
        BottomNavigationView bottomNavigationView = this.f55450d;
        if (bottomNavigationView != null) {
            MenuItem menuItemFindItem = bottomNavigationView.getMenu().findItem(R.id.tab_me);
            if (m.i()) {
                menuItemFindItem.setIcon(getResources().getDrawable(z11 ? R.drawable.kasa_me_red_point_selector : R.drawable.kasa_me_tab_selector));
            } else {
                menuItemFindItem.setIcon(getResources().getDrawable(z11 ? R.drawable.main_me_red_point_selector : R.drawable.main_me_tab_selector));
            }
        }
    }

    public void ai(boolean z11) {
        BottomNavigationView bottomNavigationView = this.f55450d;
        if (bottomNavigationView != null) {
            bottomNavigationView.getMenu().findItem(R.id.tab_robot).setIcon(getResources().getDrawable(z11 ? R.drawable.main_robot_tab_red_point_selector : R.drawable.main_robot_tab_selector));
        }
    }

    public void bi(boolean z11) {
        this.f55450d.setVisibility(z11 ? 0 : 8);
    }

    public void di(String str) {
        if ((this.f55449c.get(this.f55448b) instanceof HomeFragment) || (this.f55449c.get(this.f55448b) instanceof KasaHomeFragment)) {
            ((HomeBaseFragment) this.f55449c.get(this.f55448b)).re(str);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ki(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void fi() {
        HomeFragment homeFragment = (HomeFragment) this.f55449c.get("main_home");
        if (homeFragment != null) {
            homeFragment.im();
        }
    }

    public void ii() {
        r10.d.H0().j1(0);
        hi("main_smart");
        BottomNavigationView bottomNavigationView = this.f55450d;
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.tab_smart);
        }
    }

    public String nh() {
        return this.f55448b;
    }

    public String oh() {
        String str = this.f55460r;
        this.f55460r = null;
        return str;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        Fragment fragmentFindFragmentByTag;
        super.onActivityResult(i11, i12, intent);
        if (i11 != 1345 || (fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("main_me")) == null) {
            return;
        }
        fragmentFindFragmentByTag.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (o.a.b(this)) {
            return;
        }
        moveTaskToBack(true);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xc0.c.C();
        setContentView(R.layout.activity_main);
        this.Z = (KasaHomeInteractViewModel) new ViewModelProvider(this).get(KasaHomeInteractViewModel.class);
        if (bundle == null) {
            String stringExtra = getIntent().getStringExtra("fcm_device_id");
            this.f55452f = getIntent().getStringExtra("fcm_event_time");
            this.f55453g = getIntent().getStringExtra("notification_msg_type");
            this.f55454i = getIntent().getStringExtra("fcm_uuid");
            this.f55455k = getIntent().getStringExtra("task_id");
            this.f55456o = getIntent().getStringExtra("msg_id");
            if (stringExtra != null) {
                this.f55451e = ac0.a.h(stringExtra);
            }
            this.f55457p = getIntent().getStringExtra("deviceId");
            this.f55459q = getIntent().getStringExtra("summaryDate");
            this.f55460r = getIntent().getStringExtra("weekly_report_notification_intent");
            this.f55461s = getIntent().getStringExtra("fcm_verification_code");
            this.f55463w = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            this.f55464x = getIntent().getStringExtra("cloud_video_m3u8");
            this.f55465y = getIntent().getStringExtra("cloud_video_uuid");
            this.f55466z = getIntent().getLongExtra("cloud_video_duration", -1L);
            this.A = getIntent().getBooleanExtra("EXTRA_IS_WATCH_LIVE", true);
            this.B = getIntent().getBooleanExtra("EXTRA_FORCE_LANDSCAPE", true);
            this.H = getIntent().getBooleanExtra("EXTRA_SHOW_CLIP_STILL_PROCESSING", true);
            this.I = getIntent().getStringExtra("troubleshooting_device_id_md5");
            this.L = getIntent().getStringExtra("device_id_md5");
            this.M = getIntent().getStringExtra("cloud_video_device_id");
            this.P = getIntent().getBooleanExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_GO_LIVE", false);
            this.Q = getIntent().getBooleanExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_VIEW_CLIPS", false);
            this.W = getIntent().getStringExtra("EXTRA_CLIP_DATA");
            this.X = getIntent().getStringExtra("EXTRA_FILTER");
        }
        Ph(bundle);
        Mh();
        lh();
        kt.c.b();
        kt.c.c();
        if (!m.i()) {
            e70.e.t().b(new a());
        }
        com.tplink.libbaseui.base.utils.j.f();
        Nh(getIntent());
        DebugFloatingWindow.B(this);
        if (m.i()) {
            ji();
            i.u().f().d();
        }
        gi();
        NotificationManager notificationManager = (NotificationManager) getSystemService(StreamControlType.NOTIFICATION);
        if (Build.VERSION.SDK_INT < 33 || notificationManager.areNotificationsEnabled()) {
            return;
        }
        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025f  */
    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onNewIntent(final android.content.Intent r12) {
        /*
            Method dump skipped, instruction units count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.main.MainActivity.onNewIntent(android.content.Intent):void");
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        li();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        bb.j.d().f();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("current_tag", this.f55448b);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        bb.j.d().g();
        fb.h.k().v();
    }

    public String ph() {
        String str = this.f55457p;
        this.f55457p = null;
        return str;
    }

    public String qh() {
        String str = this.f55451e;
        this.f55451e = null;
        return str;
    }

    public String rh() {
        String str = this.f55459q;
        this.f55459q = null;
        return str;
    }

    public String sh() {
        return this.f55452f;
    }

    public String th() {
        return this.f55454i;
    }

    public String uh() {
        return this.f55456o;
    }

    public String vh() {
        return this.f55453g;
    }

    public RobotFragment wh() {
        RobotFragment robotFragment = (RobotFragment) this.f55449c.get("main_robot");
        if (robotFragment == null || !robotFragment.isAdded()) {
            return null;
        }
        return robotFragment;
    }

    public String xh() {
        String str = this.f55461s;
        this.f55461s = null;
        return str;
    }

    public String yh() {
        String str = this.f55463w;
        this.f55463w = null;
        return str;
    }

    public long zh() {
        return this.f55466z;
    }

    class d implements a.g {
        d() {
        }

        @Override // rh.a.g
        public void a() {
            MainActivity.this.Kh();
            MainActivity.this.finish();
        }

        @Override // rh.a.g
        public void onSuccess() {
            MainActivity.this.ei();
        }

        @Override // rh.a.g
        public void P() {
        }

        @Override // rh.a.g
        public void b() {
        }
    }
}
