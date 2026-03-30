package com.tplink.hellotp.features.activitycenterold.setting.builder;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.PointerIconCompat;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.features.rules.builder.schedulepickers.model.RepeatInfo;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.RepetitionBoxView;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleTimePicker;
import com.tplink.hellotp.features.smartactions.SmartActionTimeRangeValidator;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.util.z;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TimeRangePickerFragment extends TPFragment implements tn.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f11998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduleTimePicker f11999g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduleTimePicker f12000i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RepetitionBoxView f12001k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ButtonWithProgressView f12002o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f12003p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private vm.f f12004q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private Integer[] f12005r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private Integer[] f12006s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private Integer f12007v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private Integer f12008w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ScheduleTimePicker.f f12009x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private SyncLocationDialogFragment.n f12010y = new b();

    class a implements ScheduleTimePicker.f {
        a() {
        }

        @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleTimePicker.f
        public void a() {
            TimeRangePickerFragment.this.ce();
        }

        @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleTimePicker.f
        public void b() {
            TimeRangePickerFragment.this.Ye();
        }
    }

    class b implements SyncLocationDialogFragment.n {
        b() {
        }

        @Override // com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment.n
        public void a() {
            TimeRangePickerFragment.this.re();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Schedule[] scheduleArrDe = TimeRangePickerFragment.this.de(new ScheduleTimePicker[]{TimeRangePickerFragment.this.f11999g, TimeRangePickerFragment.this.f12000i});
            SmartActionTimeRangeValidator.SmartActionsTimeRangeError smartActionsTimeRangeErrorG = SmartActionTimeRangeValidator.INSTANCE.g(scheduleArrDe, TimeRangePickerFragment.this.f12005r, TimeRangePickerFragment.this.f12006s);
            TimeRangePickerFragment.this.f11998f.M6(smartActionsTimeRangeErrorG);
            int i11 = e.f12015a[smartActionsTimeRangeErrorG.ordinal()];
            if (i11 == 1) {
                TimeRangePickerFragment timeRangePickerFragment = TimeRangePickerFragment.this;
                timeRangePickerFragment.Ve(timeRangePickerFragment.getString(p.error_event_incorrect_start_end_time_6_4_sdp61), 0);
                return;
            }
            if (i11 == 2) {
                TimeRangePickerFragment timeRangePickerFragment2 = TimeRangePickerFragment.this;
                timeRangePickerFragment2.Ve(timeRangePickerFragment2.getString(p.smart_action_error_start_static_end_sunrise), 8000);
                return;
            }
            if (i11 == 3) {
                TimeRangePickerFragment timeRangePickerFragment3 = TimeRangePickerFragment.this;
                timeRangePickerFragment3.Ve(timeRangePickerFragment3.getString(p.smart_action_error_start_static_end_sunset), 8000);
                return;
            }
            if (i11 == 4) {
                TimeRangePickerFragment timeRangePickerFragment4 = TimeRangePickerFragment.this;
                timeRangePickerFragment4.Ve(timeRangePickerFragment4.getString(p.smart_action_error_start_sunrise_end_static), 8000);
            } else if (i11 == 5) {
                TimeRangePickerFragment timeRangePickerFragment5 = TimeRangePickerFragment.this;
                timeRangePickerFragment5.Ve(timeRangePickerFragment5.getString(p.smart_action_error_start_sunset_end_static), 8000);
            } else {
                if (!TimeRangePickerFragment.this.f12001k.getRepeatInfo().isOneTimeSchedule()) {
                    TimeRangePickerFragment.this.f11998f.Qa(scheduleArrDe);
                    return;
                }
                TimeRangePickerFragment.this.f11998f.I1();
                TimeRangePickerFragment timeRangePickerFragment6 = TimeRangePickerFragment.this;
                timeRangePickerFragment6.Ve(timeRangePickerFragment6.getString(p.smart_action_motion_sensing_time_picker_error_message), 0);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimeRangePickerFragment.this.getActivity() == null || !((TPFragment) TimeRangePickerFragment.this).f21519c) {
                return;
            }
            TimeRangePickerFragment.this.getActivity().finish();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12015a;

        static {
            int[] iArr = new int[SmartActionTimeRangeValidator.SmartActionsTimeRangeError.values().length];
            f12015a = iArr;
            try {
                iArr[SmartActionTimeRangeValidator.SmartActionsTimeRangeError.START_END_TIME_SAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12015a[SmartActionTimeRangeValidator.SmartActionsTimeRangeError.START_TIME_CONFLICTS_SUNRISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12015a[SmartActionTimeRangeValidator.SmartActionsTimeRangeError.START_TIME_CONFLICTS_SUNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12015a[SmartActionTimeRangeValidator.SmartActionsTimeRangeError.END_TIME_CONFLICTS_SUNRISE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12015a[SmartActionTimeRangeValidator.SmartActionsTimeRangeError.END_TIME_CONFLICTS_SUNSET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface f {
        void I1();

        void M6(SmartActionTimeRangeValidator.SmartActionsTimeRangeError smartActionsTimeRangeError);

        void Qa(Schedule[] scheduleArr);
    }

    private void De(Schedule schedule, ScheduleTimePicker scheduleTimePicker) {
        if (getActivity() == null) {
            return;
        }
        if (schedule.getTimeOption() == Schedule.TimeOption.TIME) {
            scheduleTimePicker.i(ScheduleTimePicker.TimeEnum.TIME, TpTime.c(schedule.getMin().intValue(), getContext()));
        } else if (schedule.getTimeOption() == Schedule.TimeOption.SUNRISE) {
            scheduleTimePicker.i(ScheduleTimePicker.TimeEnum.SUNRISE, null);
        } else if (schedule.getTimeOption() == Schedule.TimeOption.SUNSET) {
            scheduleTimePicker.i(ScheduleTimePicker.TimeEnum.SUNSET, null);
        }
    }

    private void Fe() {
        Toolbar toolbar = (Toolbar) this.f21518b.findViewById(i.toolbar);
        if (toolbar != null) {
            toolbar.setTitle(p.notification_add_step_title2_lowercase);
            toolbar.setNavigationIcon(h.close);
            toolbar.setNavigationOnClickListener(new d());
        }
    }

    private void Ke() {
        Schedule scheduleFe = fe("KEY_EXTRA_FROM_SCHEDULE");
        Schedule scheduleFe2 = fe("KEY_EXTRA_TO_SCHEDULE");
        if (scheduleFe == null) {
            scheduleFe = me();
        }
        if (scheduleFe2 == null) {
            scheduleFe2 = je();
        }
        if (scheduleFe != null) {
            De(scheduleFe, this.f11999g);
            xe(scheduleFe);
        }
        if (scheduleFe2 != null) {
            De(scheduleFe2, this.f12000i);
        }
        this.f12002o.setOnClickListener(new c());
    }

    private void Le(boolean z11) {
        if (z11) {
            this.f12003p.setVisibility(0);
        } else {
            this.f12003p.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ve(String str, int i11) {
        Snackbar snackbarMake = Snackbar.make(this.f21518b, str, i11);
        TextView textView = (TextView) snackbarMake.getView().findViewById(R.id.snackbar_text);
        if (textView == null) {
            return;
        }
        textView.setMaxLines(3);
        snackbarMake.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ye() {
        if ((getFragmentManager() != null ? (SyncLocationDialogFragment) getFragmentManager().findFragmentByTag("TAG_SYNC_LOCATION_DIALOG") : null) == null) {
            SyncLocationDialogFragment syncLocationDialogFragmentCd = SyncLocationDialogFragment.cd(getString(p.location_required_title), getString(p.location_required_text_sunset_sunrise));
            syncLocationDialogFragmentCd.gd(this.f12010y);
            syncLocationDialogFragmentCd.jd(getActivity(), "TAG_SYNC_LOCATION_DIALOG");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce() {
        Le(SmartActionTimeRangeValidator.INSTANCE.e(de(new ScheduleTimePicker[]{this.f11999g, this.f12000i}), this.f12007v, this.f12008w));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Schedule[] de(ScheduleTimePicker[] scheduleTimePickerArr) {
        Schedule[] scheduleArr = new Schedule[2];
        for (int i11 = 0; i11 < 2; i11++) {
            Schedule schedule = new Schedule();
            ScheduleTimePicker.TimeEnum timeType = scheduleTimePickerArr[i11].getTimeType();
            if (timeType == ScheduleTimePicker.TimeEnum.SUNSET) {
                schedule.setTimeOption(Schedule.TimeOption.SUNSET);
            } else if (timeType == ScheduleTimePicker.TimeEnum.SUNRISE) {
                schedule.setTimeOption(Schedule.TimeOption.SUNRISE);
            } else if (timeType == ScheduleTimePicker.TimeEnum.TIME) {
                schedule.setTimeOption(Schedule.TimeOption.TIME);
                TpTime time = scheduleTimePickerArr[i11].getTime();
                Calendar calendar = Calendar.getInstance();
                schedule.setYear(Integer.valueOf(calendar.get(1)));
                schedule.setMonth(Integer.valueOf(calendar.get(2) + 1));
                schedule.setDay(Integer.valueOf(calendar.get(5)));
                schedule.setMin(Integer.valueOf((int) time.getMins()));
            }
            schedule.setWday(RepeatInfo.getRepeatInfoAsIntegerList(this.f12001k.getRepeatInfo()));
            scheduleArr[i11] = schedule;
        }
        return scheduleArr;
    }

    private Schedule fe(String str) {
        if (getArguments() == null || !getArguments().containsKey(str)) {
            return null;
        }
        return (Schedule) new Gson().l(getArguments().getString(str), Schedule.class);
    }

    private Schedule je() {
        Schedule scheduleLe = le();
        scheduleLe.setMin(Integer.valueOf(PointerIconCompat.TYPE_GRAB));
        return scheduleLe;
    }

    private Schedule le() {
        Schedule schedule = new Schedule();
        Calendar calendar = Calendar.getInstance();
        calendar.add(12, 2);
        schedule.setYear(Integer.valueOf(calendar.get(1)));
        schedule.setMonth(Integer.valueOf(calendar.get(2) + 1));
        schedule.setDay(Integer.valueOf(calendar.get(5)));
        schedule.setMin(Integer.valueOf((calendar.get(11) * 60) + calendar.get(12)));
        schedule.setWday(ne());
        schedule.setTimeOption(Schedule.TimeOption.TIME);
        return schedule;
    }

    private Schedule me() {
        Schedule scheduleLe = le();
        scheduleLe.setMin(540);
        return scheduleLe;
    }

    private List<Integer> ne() {
        return new ArrayList<Integer>() { // from class: com.tplink.hellotp.features.activitycenterold.setting.builder.TimeRangePickerFragment.5
            {
                add(0);
                add(1);
                add(1);
                add(1);
                add(1);
                add(1);
                add(0);
            }
        };
    }

    @Nullable
    private Integer pe(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        return Integer.valueOf((calendar.get(11) * 60) + calendar.get(12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        Location locationG = this.f12004q.g();
        boolean zC = vm.i.c(locationG);
        this.f11999g.g(zC);
        this.f12000i.g(zC);
        z.Companion companion = z.INSTANCE;
        this.f12005r = companion.d(locationG);
        this.f12006s = companion.h(locationG);
        this.f12007v = pe(companion.a(locationG));
        this.f12008w = pe(companion.e(locationG));
        ce();
    }

    public static TimeRangePickerFragment ve(String str, String str2) {
        TimeRangePickerFragment timeRangePickerFragment = new TimeRangePickerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("KEY_EXTRA_FROM_SCHEDULE", str);
        bundle.putString("KEY_EXTRA_TO_SCHEDULE", str2);
        timeRangePickerFragment.setArguments(bundle);
        return timeRangePickerFragment;
    }

    private void xe(Schedule schedule) {
        this.f12001k.c(RepeatInfo.getRepeatInfoFromRepetitionIntegerList(schedule.getWday()));
    }

    @Override // tn.a
    public int K() {
        return i.save_button;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof f)) {
            throw new IllegalArgumentException("Activity need to implement TimeRangePickerInterface");
        }
        this.f11998f = (f) activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_time_range_picker, viewGroup, false);
        this.f12004q = this.f21517a.i().a();
        this.f11999g = (ScheduleTimePicker) this.f21518b.findViewById(i.from_schedule_time_picker);
        this.f12000i = (ScheduleTimePicker) this.f21518b.findViewById(i.to_schedule_time_picker);
        this.f12001k = (RepetitionBoxView) this.f21518b.findViewById(i.schedule_repetition_box);
        this.f12002o = (ButtonWithProgressView) this.f21518b.findViewById(i.save_button);
        this.f12003p = (TextView) this.f21518b.findViewById(i.cross_day_indicator);
        this.f11999g.setViewPagerId(i.details_view);
        this.f12000i.setViewPagerId(i.device_alias_view);
        this.f11999g.setListener(this.f12009x);
        this.f12000i.setListener(this.f12009x);
        Fe();
        Ke();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        re();
    }
}
