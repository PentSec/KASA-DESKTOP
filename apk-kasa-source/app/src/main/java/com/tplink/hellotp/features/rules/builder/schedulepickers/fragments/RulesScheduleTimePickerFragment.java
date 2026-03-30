package com.tplink.hellotp.features.rules.builder.schedulepickers.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.google.gson.Gson;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.features.rules.builder.schedulepickers.model.RepeatInfo;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.RepetitionBoxView;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleTimePicker;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import u7.h;
import u7.j;
import u7.p;
import vm.f;
import vm.i;

/* JADX INFO: loaded from: classes3.dex */
public class RulesScheduleTimePickerFragment extends TPFragment implements tn.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ScheduleTimePicker f20375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    RepetitionBoxView f20376g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ButtonWithProgressView f20377i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    e f20378k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private f f20379o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ScheduleTimePicker.f f20380p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SyncLocationDialogFragment.n f20381q = new b();

    class b implements SyncLocationDialogFragment.n {
        b() {
        }

        @Override // com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment.n
        public void a() {
            RulesScheduleTimePickerFragment.this.Wd();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RulesScheduleTimePickerFragment.this.getActivity() == null || !((TPFragment) RulesScheduleTimePickerFragment.this).f21519c) {
                return;
            }
            RulesScheduleTimePickerFragment.this.getActivity().finish();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RulesScheduleTimePickerFragment.this.f20376g.getRepeatInfo().isOneTimeSchedule()) {
                Toast.makeText(RulesScheduleTimePickerFragment.this.getActivity(), p.schedule_time_picker_error_message, 0).show();
                RulesScheduleTimePickerFragment.this.f20378k.I1();
            } else {
                RulesScheduleTimePickerFragment.this.f20378k.Y4(RulesScheduleTimePickerFragment.this.Dd());
            }
        }
    }

    public interface e {
        void I1();

        void Y4(Schedule schedule);
    }

    private boolean Cd() {
        return i.c(this.f20379o.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Schedule Dd() {
        Schedule schedule = new Schedule();
        ScheduleTimePicker.TimeEnum timeType = this.f20375f.getTimeType();
        if (timeType == ScheduleTimePicker.TimeEnum.SUNSET) {
            schedule.setTimeOption(Schedule.TimeOption.SUNSET);
        } else if (timeType == ScheduleTimePicker.TimeEnum.SUNRISE) {
            schedule.setTimeOption(Schedule.TimeOption.SUNRISE);
        } else if (timeType == ScheduleTimePicker.TimeEnum.TIME) {
            schedule.setTimeOption(Schedule.TimeOption.TIME);
            TpTime time = this.f20375f.getTime();
            Calendar calendar = Calendar.getInstance();
            schedule.setYear(Integer.valueOf(calendar.get(1)));
            schedule.setMonth(Integer.valueOf(calendar.get(2) + 1));
            schedule.setDay(Integer.valueOf(calendar.get(5)));
            schedule.setMin(Integer.valueOf((int) time.getMins()));
        }
        schedule.setWday(RepeatInfo.getRepeatInfoAsIntegerList(this.f20376g.getRepeatInfo()));
        return schedule;
    }

    private boolean Ed() {
        String string = (getArguments() == null || !getArguments().containsKey("KEY_EXTRA_SCHEDULE")) ? "" : getArguments().getString("KEY_EXTRA_SCHEDULE");
        return (TextUtils.isEmpty(string) || ((Schedule) new Gson().l(string, Schedule.class)) == null) ? false : true;
    }

    private Schedule Gd() {
        Schedule schedule = new Schedule();
        Calendar calendar = Calendar.getInstance();
        calendar.add(12, 2);
        schedule.setYear(Integer.valueOf(calendar.get(1)));
        schedule.setMonth(Integer.valueOf(calendar.get(2) + 1));
        schedule.setDay(Integer.valueOf(calendar.get(5)));
        schedule.setMin(Integer.valueOf((calendar.get(11) * 60) + calendar.get(12)));
        schedule.setWday(Ld());
        schedule.setTimeOption(Schedule.TimeOption.TIME);
        return schedule;
    }

    private List<Integer> Ld() {
        return new ArrayList<Integer>() { // from class: com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesScheduleTimePickerFragment.5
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

    public static RulesScheduleTimePickerFragment Od() {
        return new RulesScheduleTimePickerFragment();
    }

    public static RulesScheduleTimePickerFragment Sd(String str) {
        RulesScheduleTimePickerFragment rulesScheduleTimePickerFragment = new RulesScheduleTimePickerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("KEY_EXTRA_SCHEDULE", str);
        rulesScheduleTimePickerFragment.setArguments(bundle);
        return rulesScheduleTimePickerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        this.f20375f.g(Cd());
    }

    private void ce() {
        fe(Gd());
    }

    private void de() {
        Schedule schedule;
        String string = (getArguments() == null || !getArguments().containsKey("KEY_EXTRA_SCHEDULE")) ? "" : getArguments().getString("KEY_EXTRA_SCHEDULE");
        if (TextUtils.isEmpty(string) || (schedule = (Schedule) new Gson().l(string, Schedule.class)) == null) {
            return;
        }
        fe(schedule);
    }

    private void fe(Schedule schedule) {
        if (getActivity() == null) {
            return;
        }
        if (schedule.getTimeOption() == Schedule.TimeOption.TIME) {
            this.f20375f.i(ScheduleTimePicker.TimeEnum.TIME, TpTime.c(schedule.getMin().intValue(), getContext()));
        } else if (schedule.getTimeOption() == Schedule.TimeOption.SUNRISE) {
            this.f20375f.i(ScheduleTimePicker.TimeEnum.SUNRISE, null);
        } else if (schedule.getTimeOption() == Schedule.TimeOption.SUNSET) {
            this.f20375f.i(ScheduleTimePicker.TimeEnum.SUNSET, null);
        }
        this.f20376g.c(RepeatInfo.getRepeatInfoFromRepetitionIntegerList(schedule.getWday()));
    }

    private void je() {
        Toolbar toolbar = (Toolbar) this.f21518b.findViewById(u7.i.toolbar);
        if (toolbar != null) {
            toolbar.setTitle(p.schedule_time_picker_title);
            toolbar.setNavigationIcon(h.close);
            toolbar.setNavigationOnClickListener(new c());
        }
    }

    private void le() {
        this.f20377i.setOnClickListener(new d());
        if (Ed()) {
            de();
        } else {
            ce();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        if ((getFragmentManager() != null ? (SyncLocationDialogFragment) getFragmentManager().findFragmentByTag("TAG_SYNC_LOCATION_DIALOG") : null) == null) {
            SyncLocationDialogFragment syncLocationDialogFragmentCd = SyncLocationDialogFragment.cd(getString(p.location_required_title), getString(p.location_required_text_sunset_sunrise));
            syncLocationDialogFragmentCd.gd(this.f20381q);
            syncLocationDialogFragmentCd.jd(getActivity(), "TAG_SYNC_LOCATION_DIALOG");
        }
    }

    @Override // tn.a
    public int K() {
        return u7.i.save_button;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof e)) {
            throw new IllegalArgumentException("Activity need to implement IRuleScheduleTimePicker");
        }
        this.f20378k = (e) activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_rule_schedule_time, viewGroup, false);
        this.f20379o = this.f21517a.i().a();
        ScheduleTimePicker scheduleTimePicker = (ScheduleTimePicker) this.f21518b.findViewById(u7.i.schedule_time_picker);
        this.f20375f = scheduleTimePicker;
        scheduleTimePicker.setListener(this.f20380p);
        this.f20376g = (RepetitionBoxView) this.f21518b.findViewById(u7.i.schedule_repetition_box);
        this.f20377i = (ButtonWithProgressView) this.f21518b.findViewById(u7.i.save_button);
        je();
        le();
        Wd();
        return this.f21518b;
    }

    class a implements ScheduleTimePicker.f {
        a() {
        }

        @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleTimePicker.f
        public void b() {
            RulesScheduleTimePickerFragment.this.me();
        }

        @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleTimePicker.f
        public void a() {
        }
    }
}
