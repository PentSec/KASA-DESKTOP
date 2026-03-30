package com.tplink.smarthome;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.tplink.common.l;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.ScheduleTimePickerFragment;
import com.tplink.smarthome.model.ScheduleRule;
import com.tplink.smarthome.model.SmartDevice;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.events.EventConstants;
import java.util.Calendar;
import u7.j;
import u7.p;
import vm.i;

/* JADX INFO: loaded from: classes6.dex */
public class ScheduleEditActivity extends TPActivity implements ScheduleTimePickerFragment.g {
    private static final String Z = "com.tplink.smarthome.ScheduleEditActivity";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f71831p0 = pn.a.a();
    private LinearLayout B;
    private int H;
    private int I;
    private int L;
    private int M;
    private int P;
    private TpTime Q;
    private TextView W;
    private int X;
    private boolean Y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SmartDevice f71832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f71833g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduleRule f71834i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ScheduleRule f71835k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private zd0.c f71836o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Button f71837p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Button f71838q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f71839r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f71840s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ViewPager f71841v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private h f71842w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f71843x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ImageView f71844y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f71845z = "ON_TIME_PICKER_TAG";
    private String A = "OFF_TIME_PICKER_TAG";

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScheduleEditActivity.this.onBackPressed();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScheduleEditActivity.this.Kh();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ScheduleEditActivity.this.f71839r.getTag().toString().equals(EventConstants.Device.NAME_ON)) {
                ScheduleEditActivity.this.Mh();
            } else {
                ScheduleEditActivity.this.Nh();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScheduleEditActivity.this.f71841v.setCurrentItem(ScheduleEditActivity.this.f71841v.getCurrentItem() + 1, true);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScheduleEditActivity.this.f71841v.setCurrentItem(ScheduleEditActivity.this.f71841v.getCurrentItem() - 1, true);
        }
    }

    class g extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f71852d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f71852d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            ScheduleEditActivity.this.Hh(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            ScheduleEditActivity.this.Hh(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            ScheduleEditActivity.this.Hh(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            ScheduleEditActivity scheduleEditActivity = ScheduleEditActivity.this;
            scheduleEditActivity.Rh(this.f71852d, scheduleEditActivity.Y ? "createScheduledEvent" : "updateScheduledEvent", iOTResponse, ScheduleRule.toSchedule(ScheduleEditActivity.this.f71835k));
        }
    }

    private class h extends FragmentStatePagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TpTime f71854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f71855b;

        public h(FragmentManager fragmentManager, TpTime tpTime, String str) {
            super(fragmentManager);
            this.f71854a = tpTime;
            this.f71855b = str;
        }

        public void a(TpTime tpTime) {
            ScheduleTimePickerFragment scheduleTimePickerFragment;
            this.f71854a = tpTime;
            if (tpTime == null || getItem(1) == null || (scheduleTimePickerFragment = (ScheduleTimePickerFragment) getItem(1)) == null) {
                return;
            }
            scheduleTimePickerFragment.le(this.f71854a);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 3;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i11) {
            if (i11 == 0) {
                return new ScheduleSunriseFragment();
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    return null;
                }
                return new ScheduleSunsetFragment();
            }
            ScheduleTimePickerFragment scheduleTimePickerFragment = new ScheduleTimePickerFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("ScheduleTimePickerFragment.ARGS_TIME", this.f71854a.getMins());
            bundle.putString("ScheduleTimePickerFragment.ARGS_TAG", this.f71855b);
            scheduleTimePickerFragment.setArguments(bundle);
            return scheduleTimePickerFragment;
        }
    }

    private void Ah() {
        Request request;
        nh(getString(p.toast_waiting), "ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        try {
            DeviceContext deviceContext = this.f71833g;
            if (deviceContext == null) {
                deviceContext = this.f71832f.getDeviceContext();
            }
            com.tplinkra.iot.devices.SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
            if (this.Y) {
                CreateScheduledEventRequest createScheduledEventRequest = new CreateScheduledEventRequest();
                createScheduledEventRequest.setSchedule(ScheduleRule.toSchedule(this.f71835k));
                request = createScheduledEventRequest;
            } else {
                UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
                updateScheduledEventRequest.setSchedule(ScheduleRule.toSchedule(this.f71835k));
                request = updateScheduledEventRequest;
            }
            IOTContext iOTContextI = td0.c.i(zd0.a.s(getApplicationContext()), deviceContext);
            smartDeviceResolve.invoke(new IOTRequest(iOTContextI, request), new g(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(Z, Log.getStackTraceString(e11));
            if (this.f10593e) {
                fh("ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            }
        }
    }

    private void Bh(String str) {
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ScheduleActivity.ARG_UPDATED_RULE_ID ", str);
        }
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ch() {
        if (i.c(this.f10589a.i().a().g())) {
            return true;
        }
        mh(getString(p.location_required_title), getString(p.location_required_text_sunset_sunrise), "ScheduleEditActivity.TAG_INFO_DIALOG_FRAGMENT");
        this.f71841v.setCurrentItem(1);
        return false;
    }

    private boolean Dh() {
        String str = Z;
        r.e(str, "checkValidty...");
        this.f71835k = Gh();
        r.e(str, "mNewRule enable: " + this.f71835k.enable());
        if (this.Y) {
            return true;
        }
        this.f71835k.setId(this.f71834i.getId());
        return true;
    }

    private int Eh() {
        if (getIntent() == null || getIntent().getExtras() == null || !getIntent().getExtras().containsKey("ScheduleActivity.ARG_RULE_COUNT")) {
            return 0;
        }
        return getIntent().getExtras().getInt("ScheduleActivity.ARG_RULE_COUNT");
    }

    private DeviceContext Fh() {
        if (getIntent() == null || getIntent().getExtras() == null || !getIntent().getExtras().containsKey("ScheduleActivity.ARG_DEVICE_ID ")) {
            return null;
        }
        String string = getIntent().getExtras().getString("ScheduleActivity.ARG_DEVICE_ID ");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return this.f10589a.c().z(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ScheduleRule Gh() {
        byte b11;
        int i11;
        int i12;
        int i13;
        int iC;
        int i14;
        r.e(Z, "getNewRule...");
        ScheduleRule scheduleRule = new ScheduleRule();
        int childCount = this.B.getChildCount();
        int[] iArr = new int[7];
        int i15 = this.H;
        int i16 = this.I;
        int i17 = this.L;
        int i18 = this.M;
        int i19 = 0;
        if (Ih()) {
            int i21 = 0;
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt = this.B.getChildAt(i22);
                if ((childAt instanceof CheckBox) && i21 < 7) {
                    if (((CheckBox) childAt).isChecked()) {
                        i14 = i21 + 1;
                        iArr[i21] = 1;
                    } else {
                        i14 = i21 + 1;
                        iArr[i21] = 0;
                    }
                    i21 = i14;
                }
            }
            b11 = true;
        } else {
            b11 = false;
        }
        Calendar calendar = Calendar.getInstance();
        long j11 = (calendar.get(11) * 60) + calendar.get(12);
        boolean zEquals = this.f71839r.getTag().toString().equals(EventConstants.Device.NAME_ON);
        if (this.f71841v.getCurrentItem() == 0) {
            i19 = 1;
        } else if (this.f71841v.getCurrentItem() != 1) {
            i19 = 2;
            if (this.f71841v.getCurrentItem() != 2) {
                i19 = -1;
            }
        }
        int mins = (int) this.Q.getMins();
        if (b11 != true) {
            if (mins < j11) {
                Calendar calendarE = com.tplink.common.c.e(1);
                int iF = com.tplink.common.c.f(calendarE);
                int iD = com.tplink.common.c.d(calendarE);
                int iA = com.tplink.common.c.a(calendarE);
                iC = com.tplink.common.c.c(calendarE);
                i13 = iA;
                i12 = iD;
                i11 = iF;
            } else {
                i11 = i15;
                i12 = i16;
                i13 = i17;
                iC = i18;
            }
            scheduleRule.setOneShortPointTime(i11, i12, i13, iC, mins, zEquals ? 1 : 0, i19);
        } else {
            if (true != b11) {
                r.b(Z, "invalid repeatType.");
                return null;
            }
            scheduleRule.setRepeatPointTime(iArr, mins, zEquals ? 1 : 0, i19);
        }
        scheduleRule.enable(true);
        return scheduleRule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh(IOTResponse iOTResponse) {
        String id2;
        if (!isFinishing()) {
            fh("ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
        if (iOTResponse == null) {
            l.b(this, getString(p.event_update_fail_message));
            return;
        }
        if (iOTResponse.getStatus() == IOTResponseStatus.SUCCESS && iOTResponse.getData() != null) {
            if (this.Y && (iOTResponse.getData() instanceof CreateScheduledEventResponse)) {
                id2 = ((CreateScheduledEventResponse) iOTResponse.getData()).getId();
                this.f71835k.setId(id2);
                this.f71836o.a(this.f71835k);
                this.f71836o.g().setEnable(true);
            } else {
                this.f71836o.q(this.f71835k);
                id2 = null;
            }
            Bh(id2);
            return;
        }
        if (iOTResponse.getErrorCode() != null) {
            if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == -12) {
                new o8.a(this.W, this).d(getString(p.error_event_conflict_with_another_one_6_2_sdp52));
                return;
            }
            if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == -10) {
                new o8.a(this.W, this).d(this.X > 16 ? getString(p.error_event_exceed_maximum_number_6_3_6_7_sdp51c) : getString(p.error_event_exceed_maximum_number_16));
                return;
            }
            l.b(this, getString(p.event_update_fail_sub) + iOTResponse.getMsg());
        }
    }

    private boolean Ih() {
        int childCount = this.B.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.B.getChildAt(i11);
            if ((childAt instanceof CheckBox) && ((CheckBox) childAt).isChecked()) {
                return true;
            }
        }
        return false;
    }

    private void Jh(Bundle bundle) {
        if (bundle != null && this.f71836o.d() == null && bundle.containsKey("ScheduleEditActivity.TAG_ACTIVE_TIME_RULE_")) {
            this.f71836o.n((ScheduleRule) bundle.getSerializable("ScheduleEditActivity.TAG_ACTIVE_TIME_RULE_"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh() {
        if (Dh()) {
            r.a(Z, "saveRule");
            if (this.f71835k != null) {
                Ah();
            }
        }
    }

    private void Lh(Bundle bundle) {
        ScheduleRule scheduleRule = this.f71834i;
        if (scheduleRule != null) {
            bundle.putSerializable("ScheduleEditActivity.TAG_ACTIVE_TIME_RULE_", scheduleRule);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh() {
        this.f71839r.setImageResource(u7.h.schedule_off_big);
        this.f71840s.setText(p.device_off_uppercase);
        this.f71840s.setTextColor(getResources().getColor(u7.f.apple_green_90));
        this.f71839r.setTag(EventConstants.Device.NAME_OFF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh() {
        this.f71839r.setImageResource(u7.h.schedule_on_big);
        this.f71840s.setText(p.device_on_uppercase);
        this.f71840s.setTextColor(getResources().getColor(u7.f.white));
        this.f71839r.setTag(EventConstants.Device.NAME_ON);
    }

    private void Oh() {
        ((TextView) findViewById(u7.i.turn_my_sp_text)).setText(getResources().getString(p.event_turn_my, DeviceType.getDeviceTypeFrom(this.f71833g).getDisplayString(this)));
    }

    private void Ph() {
        if (this.Y) {
            Nh();
            return;
        }
        int startMins = this.f71834i.getStartMins();
        int startAction = this.f71834i.getStartAction();
        int startOpt = this.f71834i.getStartOpt();
        TpTime tpTimeC = TpTime.c(startMins, x7.i.e());
        if (1 == startAction) {
            Nh();
        } else {
            Mh();
        }
        this.Q = tpTimeC;
        this.P = startOpt;
        int repeatType = this.f71834i.getRepeatType();
        if (1 == repeatType) {
            boolean[] wdays = this.f71834i.getWdays();
            int childCount = this.B.getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = this.B.getChildAt(i12);
                if ((childAt instanceof CheckBox) && i11 < wdays.length) {
                    ((CheckBox) childAt).setChecked(wdays[i11]);
                    i11++;
                }
            }
        } else if (repeatType != 0) {
            r.b(Z, "repeatType: " + repeatType + " is not support now!");
        }
        int i13 = this.P;
        if (i13 == 0) {
            this.f71841v.setCurrentItem(1, false);
            this.f71842w.a(this.Q);
        } else if (i13 == 1) {
            this.f71841v.setCurrentItem(0, false);
        } else if (i13 == 2) {
            this.f71841v.setCurrentItem(2, false);
        }
    }

    public static void Qh(Activity activity, DeviceContext deviceContext, boolean z11, int i11) {
        Intent intent = new Intent(activity, (Class<?>) ScheduleEditActivity.class);
        intent.putExtra(AppSettingsData.STATUS_NEW, z11);
        intent.putExtra("ScheduleActivity.ARG_DEVICE_ID ", deviceContext.getDeviceId());
        intent.putExtra("ScheduleActivity.ARG_RULE_COUNT", i11);
        activity.startActivityForResult(intent, f71831p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rh(DeviceContext deviceContext, String str, IOTResponse iOTResponse, Schedule schedule) {
        com.tplink.hellotp.tpanalytics.b bVarH = com.tplink.hellotp.tpanalytics.b.c().e(FirebaseAnalytics.Param.METHOD, str).e("value", Action.ON == schedule.getAction() ? "on" : "off").h();
        com.tplink.hellotp.tpanalytics.b bVarC = AnalyticsUtil.c(deviceContext, schedule, iOTResponse);
        bVarC.b(bVarH);
        com.tplink.hellotp.tpanalytics.a.c(bVarC);
    }

    private void initData() {
        this.Y = getIntent().getBooleanExtra(AppSettingsData.STATUS_NEW, true);
        this.f71833g = Fh();
        this.X = Eh();
        this.f71832f = this.f71836o.b();
        if (!this.Y) {
            this.f71834i = this.f71836o.d();
        }
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(getApplicationContext());
        this.H = timeZoneInfo.getYear();
        this.I = timeZoneInfo.getMonth();
        this.L = timeZoneInfo.getDay();
        this.M = timeZoneInfo.getDayOfWeek();
        int hour = (timeZoneInfo.getHour() * 60) + timeZoneInfo.getMin();
        this.P = 0;
        this.Q = TpTime.c(hour + 2, x7.i.e());
    }

    @Override // com.tplink.smarthome.ScheduleTimePickerFragment.g
    public void b2(String str, long j11) {
        if (str.equals(this.f71845z)) {
            this.Q = TpTime.c(j11, x7.i.e());
        }
    }

    public void initView() {
        r.e(Z, "initView...");
        if (this.Y) {
            getSupportActionBar().setTitle(p.schedule_create_event_title);
        } else {
            getSupportActionBar().setTitle(p.schedule_edit_event_title);
        }
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(getResources().getDrawable(u7.h.icon_back));
        Button button = (Button) findViewById(u7.i.cancel_button);
        this.f71837p = button;
        button.setOnClickListener(new a());
        Button button2 = (Button) findViewById(u7.i.save_button);
        this.f71838q = button2;
        button2.setOnClickListener(new b());
        this.f71840s = (TextView) findViewById(u7.i.switch_text);
        ImageView imageView = (ImageView) findViewById(u7.i.switch_image);
        this.f71839r = imageView;
        imageView.setOnClickListener(new c());
        this.B = (LinearLayout) findViewById(u7.i.schedule_edit_repeat_date);
        ImageView imageView2 = (ImageView) findViewById(u7.i.on_right_arrow);
        this.f71843x = imageView2;
        imageView2.setOnClickListener(new d());
        ImageView imageView3 = (ImageView) findViewById(u7.i.on_left_arrow);
        this.f71844y = imageView3;
        imageView3.setOnClickListener(new e());
        this.f71842w = new h(getSupportFragmentManager(), this.Q, this.f71845z);
        ViewPager viewPager = (ViewPager) findViewById(u7.i.on_time_pager);
        this.f71841v = viewPager;
        viewPager.setAdapter(this.f71842w);
        this.f71841v.setOnPageChangeListener(new f());
        this.f71841v.setCurrentItem(1, false);
        this.W = (TextView) findViewById(u7.i.error_message);
        Oh();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        Bh(null);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_edit_schedule);
        this.f71836o = zd0.c.i();
        Jh(bundle);
        initData();
        initView();
        Ph();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fh("ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Lh(bundle);
    }

    class f implements ViewPager.OnPageChangeListener {
        f() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            int currentItem = ScheduleEditActivity.this.f71841v.getCurrentItem();
            if (currentItem > 0) {
                ScheduleEditActivity.this.f71844y.setVisibility(0);
            } else {
                ScheduleEditActivity.this.f71844y.setVisibility(4);
            }
            if (currentItem < 2) {
                ScheduleEditActivity.this.f71843x.setVisibility(0);
            } else {
                ScheduleEditActivity.this.f71843x.setVisibility(4);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (i11 == 0 || i11 == 2) {
                ScheduleEditActivity.this.Ch();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
