package com.tplink.hellotp.features.schedule;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.ScheduleActivity;
import com.tplink.smarthome.ScheduleSunriseFragment;
import com.tplink.smarthome.ScheduleSunsetFragment;
import com.tplink.smarthome.ScheduleTimePickerFragment;
import com.tplink.smarthome.model.ScheduleRule;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Calendar;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREAddScheduleActivity extends AbstractMvpActivity<com.tplink.hellotp.features.schedule.b, com.tplink.hellotp.features.schedule.a> implements com.tplink.hellotp.features.schedule.b, ScheduleTimePickerFragment.g {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f20540p0 = "com.tplink.hellotp.features.schedule.SmartREAddScheduleActivity";
    private ImageView A;
    private String B = "ON_TIME_PICKER_TAG";
    private String H = "OFF_TIME_PICKER_TAG";
    private LinearLayout I;
    private int L;
    private int M;
    private int P;
    private int Q;
    private int W;
    private TpTime X;
    private TextView Y;
    private boolean Z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f20541k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Schedule f20542o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Schedule f20543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private zd0.c f20544q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Button f20545r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Button f20546s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f20547v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f20548w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ViewPager f20549x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private g f20550y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f20551z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREAddScheduleActivity.this.onBackPressed();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREAddScheduleActivity.this.Hh();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmartREAddScheduleActivity.this.f20547v.getTag().toString().equals(EventConstants.Device.NAME_ON)) {
                SmartREAddScheduleActivity.this.Jh();
            } else {
                SmartREAddScheduleActivity.this.Kh();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREAddScheduleActivity.this.f20549x.setCurrentItem(SmartREAddScheduleActivity.this.f20549x.getCurrentItem() + 1, true);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREAddScheduleActivity.this.f20549x.setCurrentItem(SmartREAddScheduleActivity.this.f20549x.getCurrentItem() - 1, true);
        }
    }

    private class g extends FragmentStatePagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TpTime f20558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20559b;

        public g(FragmentManager fragmentManager, TpTime tpTime, String str) {
            super(fragmentManager);
            this.f20558a = tpTime;
            this.f20559b = str;
        }

        public void a(TpTime tpTime) {
            ScheduleTimePickerFragment scheduleTimePickerFragment;
            this.f20558a = tpTime;
            if (tpTime == null || getItem(1) == null || (scheduleTimePickerFragment = (ScheduleTimePickerFragment) getItem(1)) == null) {
                return;
            }
            scheduleTimePickerFragment.le(this.f20558a);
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
            bundle.putLong("ScheduleTimePickerFragment.ARGS_TIME", this.f20558a.getMins());
            bundle.putString("ScheduleTimePickerFragment.ARGS_TAG", this.f20559b);
            scheduleTimePickerFragment.setArguments(bundle);
            return scheduleTimePickerFragment;
        }
    }

    private void Ah() {
        Intent intent = new Intent(this, (Class<?>) ScheduleActivity.class);
        intent.addFlags(603979776);
        startActivity(intent);
        finish();
    }

    private boolean Bh() {
        String str = f20540p0;
        r.e(str, "checkValidty...");
        this.f20543p = Eh();
        r.e(str, "mNewRule enable: " + this.f20543p.getEnabled());
        if (this.Z) {
            return true;
        }
        this.f20543p.setId(this.f20542o.getId());
        return true;
    }

    public static Intent Dh(Context context, boolean z11, Schedule schedule, String str) {
        Intent intent = new Intent(context, (Class<?>) SmartREAddScheduleActivity.class);
        intent.putExtra(AppSettingsData.STATUS_NEW, z11);
        if (schedule != null) {
            intent.putExtra("SmartREAddScheduleActivity.TAG_ACTIVE_TIME_RULE_", schedule);
        }
        intent.putExtra("ScheduleActivity.ARG_DEVICE_ID ", str);
        return intent;
    }

    private Schedule Eh() {
        r.e(f20540p0, "getNewRule...");
        Schedule schedule = new Schedule();
        int childCount = this.I.getChildCount();
        ArrayList arrayList = new ArrayList();
        int iF = this.L;
        int iD = this.M;
        int iA = this.P;
        int iC = this.Q;
        Calendar calendar = Calendar.getInstance();
        long j11 = (calendar.get(11) * 60) + calendar.get(12);
        int mins = (int) this.X.getMins();
        if (Fh()) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.I.getChildAt(i11);
                if (childAt instanceof CheckBox) {
                    arrayList.add(Integer.valueOf(((CheckBox) childAt).isChecked() ? 1 : 0));
                }
            }
        } else {
            if (mins < j11) {
                Calendar calendarE = com.tplink.common.c.e(1);
                iF = com.tplink.common.c.f(calendarE);
                iD = com.tplink.common.c.d(calendarE);
                iA = com.tplink.common.c.a(calendarE);
                iC = com.tplink.common.c.c(calendarE);
            }
            int i12 = 0;
            while (i12 < 7) {
                arrayList.add(i12, Integer.valueOf(i12 == iC ? 1 : 0));
                i12++;
            }
        }
        schedule.setRepeating(Boolean.valueOf(Fh()));
        schedule.setWday(arrayList);
        schedule.setYear(Integer.valueOf(iF));
        schedule.setMonth(Integer.valueOf(iD));
        schedule.setDay(Integer.valueOf(iA));
        schedule.setMin(Integer.valueOf(mins));
        if (this.f20547v.getTag().toString().equals(EventConstants.Device.NAME_ON)) {
            schedule.setAction(Action.ON);
        } else {
            schedule.setAction(Action.OFF);
        }
        if (this.f20549x.getCurrentItem() == 0) {
            schedule.setTimeOption(Schedule.TimeOption.SUNRISE);
        } else if (this.f20549x.getCurrentItem() == 1) {
            schedule.setTimeOption(Schedule.TimeOption.TIME);
        } else if (this.f20549x.getCurrentItem() == 2) {
            schedule.setTimeOption(Schedule.TimeOption.SUNSET);
        } else {
            schedule.setTimeOption(Schedule.TimeOption.NONE);
        }
        schedule.setName("Schedule Rule");
        schedule.setEnabled(true);
        return schedule;
    }

    private boolean Fh() {
        int childCount = this.I.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.I.getChildAt(i11);
            if ((childAt instanceof CheckBox) && ((CheckBox) childAt).isChecked()) {
                return true;
            }
        }
        return false;
    }

    private void Gh(Bundle bundle) {
        if (bundle != null && this.f20544q.d() == null && bundle.containsKey("SmartREAddScheduleActivity.TAG_ACTIVE_TIME_RULE_")) {
            this.f20544q.n((ScheduleRule) bundle.getSerializable("SmartREAddScheduleActivity.TAG_ACTIVE_TIME_RULE_"));
        }
    }

    private void H() {
        if (isFinishing()) {
            return;
        }
        fh("SmartREAddScheduleActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh() {
        if (Bh()) {
            r.a(f20540p0, "saveRule");
            if (this.f20543p != null) {
                t();
                if (this.Z) {
                    getPresenter().b8(this.f20543p);
                } else {
                    getPresenter().b6(this.f20543p);
                }
            }
        }
    }

    private void Ih(Bundle bundle) {
        Schedule schedule = this.f20542o;
        if (schedule != null) {
            bundle.putSerializable("SmartREAddScheduleActivity.TAG_ACTIVE_TIME_RULE_", schedule);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh() {
        this.f20547v.setImageResource(h.schedule_off_big);
        this.f20548w.setText(p.device_off_uppercase);
        this.f20548w.setTextColor(getResources().getColor(u7.f.apple_green_90));
        this.f20547v.setTag(EventConstants.Device.NAME_OFF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh() {
        this.f20547v.setImageResource(h.schedule_on_big);
        this.f20548w.setText(p.device_on_uppercase);
        this.f20548w.setTextColor(getResources().getColor(u7.f.white));
        this.f20547v.setTag(EventConstants.Device.NAME_ON);
    }

    private void Lh() {
        ((TextView) findViewById(i.turn_my_sp_text)).setText(getResources().getString(p.event_turn_my, DeviceType.EXTENDER_SMART_PLUG.getDisplayString(this)));
    }

    private void Mh() {
        if (this.Z) {
            Kh();
            return;
        }
        int iIntValue = this.f20542o.getMin().intValue();
        int value = this.f20542o.getAction().getValue();
        int value2 = this.f20542o.getTimeOption().getValue();
        TpTime tpTimeC = TpTime.c(iIntValue, x7.i.e());
        if (1 == value) {
            Kh();
        } else {
            Jh();
        }
        this.X = tpTimeC;
        this.W = value2;
        if (this.f20542o.getRepeating().booleanValue() && this.f20542o.getWday() != null && this.f20542o.getWday().size() == 7) {
            boolean[] zArr = new boolean[7];
            for (int i11 = 0; i11 < this.f20542o.getWday().size(); i11++) {
                zArr[i11] = this.f20542o.getWday().get(i11).intValue() == 1;
            }
            int childCount = this.I.getChildCount();
            int i12 = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = this.I.getChildAt(i13);
                if ((childAt instanceof CheckBox) && i12 < 7) {
                    ((CheckBox) childAt).setChecked(zArr[i12]);
                    i12++;
                }
            }
        }
        int i14 = this.W;
        if (i14 == 0) {
            this.f20549x.setCurrentItem(1, false);
            this.f20550y.a(this.X);
        } else if (i14 == 1) {
            this.f20549x.setCurrentItem(0, false);
        } else if (i14 == 2) {
            this.f20549x.setCurrentItem(2, false);
        }
    }

    private void initData() {
        Intent intent = getIntent();
        this.Z = intent.getBooleanExtra(AppSettingsData.STATUS_NEW, true);
        this.f20544q = zd0.c.i();
        String stringExtra = intent.getStringExtra("ScheduleActivity.ARG_DEVICE_ID ");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f20541k = this.f10589a.c().z(stringExtra);
        }
        if (!this.Z) {
            this.f20542o = (Schedule) intent.getSerializableExtra("SmartREAddScheduleActivity.TAG_ACTIVE_TIME_RULE_");
        }
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(getApplicationContext());
        this.L = timeZoneInfo.getYear();
        this.M = timeZoneInfo.getMonth();
        this.P = timeZoneInfo.getDay();
        this.Q = timeZoneInfo.getDayOfWeek();
        int hour = (timeZoneInfo.getHour() * 60) + timeZoneInfo.getMin();
        this.W = 0;
        this.X = TpTime.c(hour + 2, x7.i.e());
    }

    private void t() {
        nh(getString(p.toast_waiting), "SmartREAddScheduleActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: Ch, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.schedule.a i1() {
        initData();
        return new com.tplink.hellotp.features.schedule.c(getApplicationContext(), this.f20541k, td0.c.o(zd0.a.s(getApplicationContext())));
    }

    @Override // com.tplink.smarthome.ScheduleTimePickerFragment.g
    public void b2(String str, long j11) {
        if (str.equals(this.B)) {
            this.X = TpTime.c(j11, x7.i.e());
        }
    }

    @Override // com.tplink.hellotp.features.schedule.b
    public void f4(String str) {
        H();
        new o8.a(this.Y, this).d(str);
    }

    public void initView() {
        r.e(f20540p0, "initView...");
        if (this.Z) {
            getSupportActionBar().setTitle(p.schedule_create_event_title);
        } else {
            getSupportActionBar().setTitle(p.schedule_edit_event_title);
        }
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(getResources().getDrawable(h.icon_back));
        Button button = (Button) findViewById(i.cancel_button);
        this.f20545r = button;
        button.setOnClickListener(new a());
        Button button2 = (Button) findViewById(i.save_button);
        this.f20546s = button2;
        button2.setOnClickListener(new b());
        this.f20548w = (TextView) findViewById(i.switch_text);
        ImageView imageView = (ImageView) findViewById(i.switch_image);
        this.f20547v = imageView;
        imageView.setOnClickListener(new c());
        this.I = (LinearLayout) findViewById(i.schedule_edit_repeat_date);
        ImageView imageView2 = (ImageView) findViewById(i.on_right_arrow);
        this.f20551z = imageView2;
        imageView2.setOnClickListener(new d());
        ImageView imageView3 = (ImageView) findViewById(i.on_left_arrow);
        this.A = imageView3;
        imageView3.setOnClickListener(new e());
        this.f20550y = new g(getSupportFragmentManager(), this.X, this.B);
        ViewPager viewPager = (ViewPager) findViewById(i.on_time_pager);
        this.f20549x = viewPager;
        viewPager.setAdapter(this.f20550y);
        this.f20549x.setOnPageChangeListener(new f());
        this.f20549x.setCurrentItem(1, false);
        this.Y = (TextView) findViewById(i.error_message);
        Lh();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        Ah();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_edit_schedule);
        Gh(bundle);
        initView();
        Mh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fh("SmartREAddScheduleActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Ih(bundle);
    }

    @Override // com.tplink.hellotp.features.schedule.b
    public void y5() {
        H();
        Ah();
    }

    class f implements ViewPager.OnPageChangeListener {
        f() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            int currentItem = SmartREAddScheduleActivity.this.f20549x.getCurrentItem();
            if (currentItem > 0) {
                SmartREAddScheduleActivity.this.A.setVisibility(0);
            } else {
                SmartREAddScheduleActivity.this.A.setVisibility(4);
            }
            if (currentItem < 2) {
                SmartREAddScheduleActivity.this.f20551z.setVisibility(0);
            } else {
                SmartREAddScheduleActivity.this.f20551z.setVisibility(4);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
