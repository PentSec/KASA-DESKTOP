package com.tplink.smarthome;

import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.tplink.common.l;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.schedule.builder.base.DeviceScheduleBuilderActivity;
import com.tplink.hellotp.features.device.schedule.builder.camera.CameraAddScheduleBottomSheet;
import com.tplink.hellotp.features.schedule.SmartREAddScheduleActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.smarthome.model.ScheduleRule;
import com.tplink.smarthome.model.SmartDevice;
import com.tplink.smarthome.model.TimeControlRule;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.k;
import u7.p;

/* JADX INFO: loaded from: classes6.dex */
public class ScheduleActivity extends TPActivity {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f71810z = ScheduleActivity.class.toString();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f71811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SmartDevice f71812g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TimeControlRule f71813i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private le.b f71814k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SwipeRefreshLayout f71815o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private yd0.b f71816p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f71817q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private zd0.c f71818r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f71820v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f71819s = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f71821w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnTouchListener f71822x = new d();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CameraAddScheduleBottomSheet.b f71823y = new e();

    class a implements SwipeRefreshLayout.OnRefreshListener {
        a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public void onRefresh() {
            ScheduleActivity.this.Nh(null);
        }
    }

    class b extends AsyncTask<Void, Void, Integer> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(Void... voidArr) {
            return Integer.valueOf(ScheduleActivity.this.f71814k.f());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            super.onPostExecute(num);
            if (num == null || num.intValue() >= 2 || ScheduleActivity.this.f71821w) {
                return;
            }
            ScheduleActivity.this.f71821w = true;
            Snackbar.make(ScheduleActivity.this.f71817q, ScheduleActivity.this.getString(p.minimum_2_viewpoints_required), 8000).show();
        }
    }

    class c extends AsyncTask<Void, Void, TimeControlRule> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f71826a;

        c(String str) {
            this.f71826a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeControlRule doInBackground(Void... voidArr) {
            TimeControlRule timeControlRuleG = ScheduleActivity.this.f71814k.g();
            if (timeControlRuleG != null && !timeControlRuleG.isEnable()) {
                ScheduleActivity.this.f71814k.k(true);
            }
            return timeControlRuleG;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(TimeControlRule timeControlRule) {
            super.onPostExecute(timeControlRule);
            ScheduleActivity.this.f71819s = true;
            ScheduleActivity.this.Th(timeControlRule);
            if (!TextUtils.isEmpty(this.f71826a)) {
                ScheduleActivity.this.f71816p.n(this.f71826a);
            }
            ScheduleActivity.this.Oh();
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            ScheduleActivity.this.f71819s = false;
        }
    }

    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                ScheduleActivity.this.f71820v = motionEvent.getY();
            } else if (action == 1) {
                ScheduleActivity.this.f71820v = 0.0f;
                ScheduleActivity.this.f71811f.setPadding(0, 0, 0, 0);
            } else if (action == 2) {
                if (ScheduleActivity.this.f71820v == 0.0f) {
                    ScheduleActivity.this.f71820v = motionEvent.getY();
                } else {
                    float y11 = motionEvent.getY() - ScheduleActivity.this.f71820v;
                    if (y11 >= 0.0f) {
                        ScheduleActivity.this.f71811f.setPadding(0, (int) y11, 0, 0);
                    }
                }
            }
            return false;
        }
    }

    class e implements CameraAddScheduleBottomSheet.b {
        e() {
        }

        @Override // com.tplink.hellotp.features.device.schedule.builder.camera.CameraAddScheduleBottomSheet.b
        public void a() {
            DeviceContext deviceContextPh = ScheduleActivity.this.Ph();
            ScheduleActivity scheduleActivity = ScheduleActivity.this;
            DeviceScheduleBuilderActivity.zh(scheduleActivity, deviceContextPh, Action.OFF, scheduleActivity.f71813i.getVersion());
        }

        @Override // com.tplink.hellotp.features.device.schedule.builder.camera.CameraAddScheduleBottomSheet.b
        public void b() {
            DeviceContext deviceContextPh = ScheduleActivity.this.Ph();
            ScheduleActivity scheduleActivity = ScheduleActivity.this;
            DeviceScheduleBuilderActivity.zh(scheduleActivity, deviceContextPh, Action.PATROL_ON, scheduleActivity.f71813i.getVersion());
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f71830a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f71830a = iArr;
            try {
                iArr[DeviceType.SMART_DIMMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71830a[DeviceType.IP_CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void Dh() {
        Intent intentDh;
        DeviceContext deviceContextPh = Ph();
        int count = this.f71816p.getCount();
        if (count >= 31) {
            new o8.a(this.f71817q, this).c(p.error_event_exceed_maximum_number_6_3_6_7_sdp51c);
            return;
        }
        if (Mh()) {
            if (deviceContextPh == null || !Jh(deviceContextPh)) {
                TimeControlRule timeControlRule = this.f71813i;
                DeviceScheduleBuilderActivity.zh(this, deviceContextPh, Action.OFF, Integer.valueOf(timeControlRule != null ? timeControlRule.getVersion().intValue() : 1));
                return;
            } else {
                CameraAddScheduleBottomSheet.Companion companion = CameraAddScheduleBottomSheet.INSTANCE;
                CameraAddScheduleBottomSheet cameraAddScheduleBottomSheetB = companion.b();
                cameraAddScheduleBottomSheetB.Wc(this.f71823y);
                cameraAddScheduleBottomSheetB.show(getSupportFragmentManager(), companion.a());
                return;
            }
        }
        if (this.f71812g.isExtenderSmartPlug()) {
            intentDh = SmartREAddScheduleActivity.Dh(this, true, null, this.f71812g.getDeviceId());
        } else if (!this.f71812g.isSmartBulb()) {
            ScheduleEditActivity.Qh(this, this.f71812g.getDeviceContext(), true, count);
            return;
        } else {
            if (deviceContextPh == null) {
                return;
            }
            Intent intent = new Intent(this, (Class<?>) LBScheduleEditActivity.class);
            intent.putExtra("ScheduleEditActivity.EXTRA_DEVICE_ID", deviceContextPh.getDeviceId());
            intentDh = intent;
        }
        intentDh.putExtra(AppSettingsData.STATUS_NEW, true);
        startActivity(intentDh);
    }

    private void Eh() {
        new b().execute(new Void[0]);
    }

    private boolean Fh() {
        List<ScheduleRule> timeRules = this.f71813i.getTimeRules();
        if (timeRules != null && !timeRules.isEmpty()) {
            for (ScheduleRule scheduleRule : timeRules) {
                if (scheduleRule.getStartAction() == Action.PATROL_ON.getValue() || scheduleRule.getStartAction() == Action.PATROL_OFF.getValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    private DeviceContext Hh() {
        if (getIntent() == null || getIntent().getExtras() == null || !getIntent().getExtras().containsKey("ScheduleActivity.ARG_DEVICE_ID ")) {
            return null;
        }
        String string = getIntent().getExtras().getString("ScheduleActivity.ARG_DEVICE_ID ");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return this.f10589a.c().z(string);
    }

    private void Ih() {
        DeviceContext deviceContextHh = Hh();
        if (deviceContextHh != null) {
            this.f71812g = SmartDevice.getSmartDevice(deviceContextHh);
        } else {
            this.f71812g = this.f71818r.b();
        }
        if (deviceContextHh == null) {
            deviceContextHh = Ph();
        }
        if (this.f71812g != null) {
            this.f71813i = this.f71818r.g();
            this.f71814k = new le.b(this.f71812g, deviceContextHh, this.f71818r.e());
        }
    }

    private boolean Jh(DeviceContext deviceContext) {
        return td0.b.m(deviceContext, "traits.devices.PatrolMode");
    }

    private void Kh() {
        TimeControlRule timeControlRuleG = this.f71818r.g();
        this.f71813i = timeControlRuleG;
        this.f71816p.C(timeControlRuleG);
        TimeControlRule timeControlRule = this.f71813i;
        if (timeControlRule != null && timeControlRule.getTimeRuleCount() > 0) {
            Qh(false);
        } else if (this.f71816p.getCount() <= 0) {
            Qh(true);
        }
    }

    private void Lh() {
        ViewStub viewStub = (ViewStub) findViewById(i.view_stub_empty_schedule);
        if (viewStub == null) {
            return;
        }
        DeviceContext deviceContextPh = Ph();
        if (deviceContextPh == null || !DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(deviceContextPh.getDeviceType())) {
            viewStub.setLayoutResource(j.panel_no_schedule);
        } else {
            viewStub.setLayoutResource(j.view_camera_empty_schedule);
        }
        viewStub.inflate();
    }

    private boolean Mh() {
        int i11;
        return Sh() || (i11 = f.f71830a[DeviceType.getDeviceTypeFrom(Ph()).ordinal()]) == 1 || i11 == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh(String str) {
        Qh(false);
        if (this.f71812g.isOnline()) {
            oh(str);
        } else {
            Oh();
            l.a(this, p.error_device_offline);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oh() {
        if (this.f71819s) {
            this.f71815o.setRefreshing(false);
            TimeControlRule timeControlRule = this.f71813i;
            if (timeControlRule == null || timeControlRule.getTimeRuleCount() <= 0) {
                Qh(true);
            } else {
                Qh(false);
            }
            DeviceContext deviceContextPh = Ph();
            if (deviceContextPh != null && Jh(deviceContextPh) && Fh()) {
                Eh();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public DeviceContext Ph() {
        SmartDevice smartDevice = this.f71812g;
        if (smartDevice == null) {
            return null;
        }
        return this.f10589a.c().z(smartDevice.getDeviceId());
    }

    private void Qh(boolean z11) {
        if (z11) {
            this.f71811f.setVisibility(0);
        } else {
            this.f71811f.setVisibility(8);
        }
    }

    public static void Rh(Activity activity, DeviceContext deviceContext) {
        Intent intent = new Intent(activity, (Class<?>) ScheduleActivity.class);
        intent.putExtra("ScheduleActivity.ARG_DEVICE_ID ", deviceContext.getDeviceId());
        activity.startActivity(intent);
    }

    private boolean Sh() {
        DeviceContext deviceContextPh = Ph();
        if (deviceContextPh == null) {
            return false;
        }
        return td0.b.m(deviceContextPh, "traits.devices.LightStripLightingEffects");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Th(TimeControlRule timeControlRule) {
        this.f71813i = timeControlRule;
        this.f71818r.p(timeControlRule);
        this.f71816p.C(timeControlRule);
    }

    private void oh(String str) {
        new c(str).execute(new Void[0]);
    }

    public void Gh(int i11) {
        Intent intent;
        ScheduleRule scheduleRuleS = this.f71816p.getItem(i11);
        this.f71818r.n(scheduleRuleS);
        DeviceContext deviceContextPh = Ph();
        if (Mh()) {
            Schedule schedule = ScheduleRule.toSchedule(scheduleRuleS);
            DeviceScheduleBuilderActivity.Ah(this, deviceContextPh, schedule, schedule.getAction(), this.f71813i.getVersion());
            return;
        }
        if (this.f71812g.isExtenderSmartPlug()) {
            intent = SmartREAddScheduleActivity.Dh(this, false, ScheduleRule.toSchedule(scheduleRuleS), this.f71812g.getDeviceId());
        } else if (!this.f71812g.isSmartBulb()) {
            ScheduleEditActivity.Qh(this, this.f71812g.getDeviceContext(), false, this.f71816p.getCount());
            return;
        } else {
            if (deviceContextPh == null) {
                return;
            }
            intent = new Intent(this, (Class<?>) LBScheduleEditActivity.class);
            intent.putExtra("ScheduleEditActivity.EXTRA_DEVICE_ID", deviceContextPh.getDeviceId());
        }
        intent.putExtra(AppSettingsData.STATUS_NEW, false);
        startActivity(intent);
    }

    @Override // com.tplink.hellotp.activity.TPActivity
    public void fh(String str) {
        super.fh(str);
    }

    public void initView() {
        getSupportActionBar().setTitle(p.device_detail_schedule);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(getResources().getDrawable(h.icon_back));
        this.f71817q = (TextView) findViewById(i.error_message);
        this.f71811f = findViewById(i.schedule_empty);
        Lh();
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(i.swipe_refresh_layout);
        this.f71815o = swipeRefreshLayout;
        int i11 = u7.f.theme_blue_3;
        swipeRefreshLayout.setColorSchemeResources(i11, u7.f.theme_blue_2, i11);
        this.f71815o.setOnRefreshListener(new a());
        this.f71816p = new yd0.b(this, this.f71818r, this.f71812g);
        ListView listView = (ListView) findViewById(i.listview);
        listView.setAdapter((ListAdapter) this.f71816p);
        listView.setOnTouchListener(this.f71822x);
        listView.setEmptyView(this.f71811f);
        this.f71815o.setRefreshing(true);
    }

    @Override // com.tplink.hellotp.activity.TPActivity
    public void nh(String str, String str2) {
        super.nh(str, str2);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if ((ScheduleEditActivity.f71831p0 == i11 || DeviceScheduleBuilderActivity.f15501r == i11) && -1 == i12 && intent != null && intent.hasExtra("ScheduleActivity.ARG_UPDATED_RULE_ID ")) {
            this.f71816p.A(this);
            Nh(intent.getExtras().getString("ScheduleActivity.ARG_UPDATED_RULE_ID "));
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_schedule);
        this.f71818r = zd0.c.i();
        Ih();
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(k.menu_schedule, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != i.action_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        Dh();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        com.tplink.common.j.d(f71810z, "onPostResume..");
        Nh(null);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        com.tplink.common.j.d(f71810z, "onResume..");
        Kh();
    }
}
