package com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Checkable;
import android.widget.TextView;
import bo.c;
import com.tplink.common.k;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.features.device.schedule.builder.ui.a;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleEditActivity;
import com.tplink.hellotp.ui.datetime.picker.day.DayPickerView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplinkra.iot.devices.common.Schedule;
import java.io.Serializable;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: DoNotDisturbScheduleEditActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 52\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b3\u00104J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\u0012\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010(\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010!R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010!R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101¨\u00067"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleEditActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lpf0/j;", "wh", "xh", "initView", "Hh", "Gh", "", "min", "", "isStartTime", "Eh", "vh", "Dh", "Fh", "onDeleteClick", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "f", "Z", "isCreateSchedule", "Lcom/tplinkra/iot/devices/common/Schedule;", "g", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "i", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "titleBarView", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "tvStartTime", "o", "tvEndTime", "p", "tvEndTimeNextDay", "q", "tvRepeatInfo", "Lcom/tplink/hellotp/ui/datetime/picker/day/DayPickerView;", "r", "Lcom/tplink/hellotp/ui/datetime/picker/day/DayPickerView;", "dayPickerView", "s", "btnDelete", "Lbo/c;", "v", "Lbo/c;", "timePicker", "<init>", "()V", "x", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoNotDisturbScheduleEditActivity extends TPActivity {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f16980y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f16981z;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isCreateSchedule;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Schedule schedule;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TitleBarView titleBarView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextView tvStartTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TextView tvEndTime;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private TextView tvEndTimeNextDay;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TextView tvRepeatInfo;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DayPickerView dayPickerView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private TextView btnDelete;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private c timePicker;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f16992w = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleEditActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DoNotDisturbScheduleEditActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleEditActivity$a;", "", "Landroid/app/Activity;", "activity", "Lpf0/j;", "a", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "b", "", "EXTRA_KEY_ADD_SCHEDULE", "Ljava/lang/String;", "EXTRA_KEY_DELETE_SCHEDULE", "EXTRA_KEY_EDIT_SCHEDULE", "EXTRA_KEY_SCHEDULE", "", "REQUEST_ID_ADD", "I", "REQUEST_ID_EDIT", "TAG", "TAG_MSG_DIALOG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity) {
            j.h(activity, "activity");
            activity.startActivityForResult(new Intent(activity, (Class<?>) DoNotDisturbScheduleEditActivity.class), 16);
        }

        public final void b(Activity activity, Schedule schedule) {
            j.h(activity, "activity");
            j.h(schedule, "schedule");
            Intent intent = new Intent(activity, (Class<?>) DoNotDisturbScheduleEditActivity.class);
            intent.putExtra("EXTRA_KEY_SCHEDULE", schedule);
            activity.startActivityForResult(intent, 32);
        }

        private Companion() {
        }
    }

    static {
        String simpleName = DoNotDisturbScheduleEditActivity.class.getSimpleName();
        j.g(simpleName, "DoNotDisturbScheduleEdit…ty::class.java.simpleName");
        f16980y = simpleName;
        f16981z = simpleName + ".TAG_MSG_DIALOG";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(DoNotDisturbScheduleEditActivity this$0, View view) {
        j.h(this$0, "this$0");
        Schedule schedule = this$0.schedule;
        if (schedule == null) {
            j.y("schedule");
            schedule = null;
        }
        Integer endMin = schedule.getEndMin();
        j.g(endMin, "schedule.endMin");
        this$0.Eh(endMin.intValue(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(DoNotDisturbScheduleEditActivity this$0, Checkable checkable, boolean z11) {
        j.h(this$0, "this$0");
        Schedule schedule = this$0.schedule;
        Schedule schedule2 = null;
        if (schedule == null) {
            j.y("schedule");
            schedule = null;
        }
        a.Companion companion = a.INSTANCE;
        DayPickerView dayPickerView = this$0.dayPickerView;
        if (dayPickerView == null) {
            j.y("dayPickerView");
            dayPickerView = null;
        }
        schedule.setWday(companion.g(dayPickerView.getSelectedDays()));
        Schedule schedule3 = this$0.schedule;
        if (schedule3 == null) {
            j.y("schedule");
            schedule3 = null;
        }
        Schedule schedule4 = this$0.schedule;
        if (schedule4 == null) {
            j.y("schedule");
        } else {
            schedule2 = schedule4;
        }
        schedule3.setRepeating(Boolean.valueOf(schedule2.getWday().contains(1)));
        this$0.Gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(DoNotDisturbScheduleEditActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.onDeleteClick();
    }

    private final void Dh() {
        vh();
        Schedule schedule = this.schedule;
        Schedule schedule2 = null;
        if (schedule == null) {
            j.y("schedule");
            schedule = null;
        }
        Integer min = schedule.getMin();
        Schedule schedule3 = this.schedule;
        if (schedule3 == null) {
            j.y("schedule");
            schedule3 = null;
        }
        if (j.c(min, schedule3.getEndMin())) {
            Fh();
            return;
        }
        Schedule schedule4 = this.schedule;
        if (schedule4 == null) {
            j.y("schedule");
            schedule4 = null;
        }
        a.Companion companion = a.INSTANCE;
        DayPickerView dayPickerView = this.dayPickerView;
        if (dayPickerView == null) {
            j.y("dayPickerView");
            dayPickerView = null;
        }
        schedule4.setWday(companion.g(dayPickerView.getSelectedDays()));
        Schedule schedule5 = this.schedule;
        if (schedule5 == null) {
            j.y("schedule");
            schedule5 = null;
        }
        DayPickerView dayPickerView2 = this.dayPickerView;
        if (dayPickerView2 == null) {
            j.y("dayPickerView");
            dayPickerView2 = null;
        }
        j.g(dayPickerView2.getSelectedDays(), "dayPickerView.selectedDays");
        schedule5.setRepeating(Boolean.valueOf(!r4.isEmpty()));
        Schedule schedule6 = this.schedule;
        if (schedule6 == null) {
            j.y("schedule");
            schedule6 = null;
        }
        this.schedule = companion.n(schedule6, this).getFirst();
        Intent intent = new Intent();
        String str = this.isCreateSchedule ? "EXTRA_KEY_ADD_SCHEDULE" : "EXTRA_KEY_EDIT_SCHEDULE";
        Schedule schedule7 = this.schedule;
        if (schedule7 == null) {
            j.y("schedule");
        } else {
            schedule2 = schedule7;
        }
        setResult(-1, intent.putExtra(str, schedule2));
        finish();
    }

    private final void Eh(int i11, boolean z11) {
        Schedule schedule = new Schedule();
        schedule.setMin(Integer.valueOf(i11 % 1440));
        c cVarA = new c.a(this).e(true).g(schedule).f(new b(z11, this)).a();
        this.timePicker = cVarA;
        if (cVarA == null) {
            j.y("timePicker");
            cVarA = null;
        }
        cVarA.show();
    }

    private final void Fh() {
        InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.dnd_start_end_time_same_error));
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.show(getSupportFragmentManager(), f16981z);
    }

    private final void Gh() {
        Schedule schedule = this.schedule;
        TextView textView = null;
        if (schedule == null) {
            j.y("schedule");
            schedule = null;
        }
        if (schedule.getRepeating().booleanValue()) {
            Schedule schedule2 = this.schedule;
            if (schedule2 == null) {
                j.y("schedule");
                schedule2 = null;
            }
            if (schedule2.getWday().contains(1)) {
                Schedule schedule3 = this.schedule;
                if (schedule3 == null) {
                    j.y("schedule");
                    schedule3 = null;
                }
                if (!schedule3.getWday().contains(0)) {
                    TextView textView2 = this.tvRepeatInfo;
                    if (textView2 == null) {
                        j.y("tvRepeatInfo");
                    } else {
                        textView = textView2;
                    }
                    textView.setText(p.smart_action_every_day);
                    return;
                }
                Schedule schedule4 = this.schedule;
                if (schedule4 == null) {
                    j.y("schedule");
                    schedule4 = null;
                }
                if (j.c(schedule4.getWday(), r.l(1, 0, 0, 0, 0, 0, 1))) {
                    TextView textView3 = this.tvRepeatInfo;
                    if (textView3 == null) {
                        j.y("tvRepeatInfo");
                    } else {
                        textView = textView3;
                    }
                    textView.setText(p.smart_action_every_weekends);
                    return;
                }
                Schedule schedule5 = this.schedule;
                if (schedule5 == null) {
                    j.y("schedule");
                    schedule5 = null;
                }
                if (j.c(schedule5.getWday(), r.l(0, 1, 1, 1, 1, 1, 0))) {
                    TextView textView4 = this.tvRepeatInfo;
                    if (textView4 == null) {
                        j.y("tvRepeatInfo");
                    } else {
                        textView = textView4;
                    }
                    textView.setText(p.smart_action_every_weekdays);
                    return;
                }
                Schedule schedule6 = this.schedule;
                if (schedule6 == null) {
                    j.y("schedule");
                    schedule6 = null;
                }
                int iIntValue = 0;
                for (Integer day : schedule6.getWday()) {
                    j.g(day, "day");
                    iIntValue += day.intValue();
                }
                TextView textView5 = this.tvRepeatInfo;
                if (textView5 == null) {
                    j.y("tvRepeatInfo");
                } else {
                    textView = textView5;
                }
                textView.setText(iIntValue == 1 ? getString(p.dnd_schedule_day_count_singular) : getString(p.dnd_schedule_day_count_plural, Integer.valueOf(iIntValue)));
                return;
            }
        }
        TextView textView6 = this.tvRepeatInfo;
        if (textView6 == null) {
            j.y("tvRepeatInfo");
        } else {
            textView = textView6;
        }
        textView.setText(p.guest_network_update_period_never);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hh() {
        vh();
        TextView textView = this.tvStartTime;
        Schedule schedule = null;
        if (textView == null) {
            j.y("tvStartTime");
            textView = null;
        }
        k kVar = k.f10552a;
        Schedule schedule2 = this.schedule;
        if (schedule2 == null) {
            j.y("schedule");
            schedule2 = null;
        }
        Integer min = schedule2.getMin();
        j.g(min, "schedule.min");
        textView.setText(kVar.a(this, min.intValue()));
        TextView textView2 = this.tvEndTime;
        if (textView2 == null) {
            j.y("tvEndTime");
            textView2 = null;
        }
        Schedule schedule3 = this.schedule;
        if (schedule3 == null) {
            j.y("schedule");
            schedule3 = null;
        }
        Integer endMin = schedule3.getEndMin();
        j.g(endMin, "schedule.endMin");
        textView2.setText(kVar.a(this, endMin.intValue()));
        TextView textView3 = this.tvEndTimeNextDay;
        if (textView3 == null) {
            j.y("tvEndTimeNextDay");
            textView3 = null;
        }
        Schedule schedule4 = this.schedule;
        if (schedule4 == null) {
            j.y("schedule");
        } else {
            schedule = schedule4;
        }
        Integer endMin2 = schedule.getEndMin();
        j.g(endMin2, "schedule.endMin");
        textView3.setVisibility(endMin2.intValue() >= 1440 ? 0 : 4);
    }

    private final void initView() {
        View viewFindViewById = findViewById(i.title_bar);
        j.g(viewFindViewById, "findViewById(R.id.title_bar)");
        TitleBarView titleBarView = (TitleBarView) viewFindViewById;
        this.titleBarView = titleBarView;
        TextView textView = null;
        if (titleBarView == null) {
            j.y("titleBarView");
            titleBarView = null;
        }
        titleBarView.setTitleText(getString(this.isCreateSchedule ? p.schedule_new_schedule : p.schedule_edit_schedule));
        findViewById(i.text_nav_action).setOnClickListener(new View.OnClickListener() { // from class: ng.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoNotDisturbScheduleEditActivity.yh(this.f83475a, view);
            }
        });
        View viewFindViewById2 = findViewById(i.tv_start_time);
        j.g(viewFindViewById2, "findViewById(R.id.tv_start_time)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.tvStartTime = textView2;
        if (textView2 == null) {
            j.y("tvStartTime");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: ng.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoNotDisturbScheduleEditActivity.zh(this.f83476a, view);
            }
        });
        View viewFindViewById3 = findViewById(i.tv_end_time);
        j.g(viewFindViewById3, "findViewById(R.id.tv_end_time)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.tvEndTime = textView3;
        if (textView3 == null) {
            j.y("tvEndTime");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: ng.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoNotDisturbScheduleEditActivity.Ah(this.f83477a, view);
            }
        });
        View viewFindViewById4 = findViewById(i.tv_end_time_next_day);
        j.g(viewFindViewById4, "findViewById(R.id.tv_end_time_next_day)");
        this.tvEndTimeNextDay = (TextView) viewFindViewById4;
        Hh();
        View viewFindViewById5 = findViewById(i.tv_repeat_info);
        j.g(viewFindViewById5, "findViewById(R.id.tv_repeat_info)");
        this.tvRepeatInfo = (TextView) viewFindViewById5;
        Gh();
        View viewFindViewById6 = findViewById(i.view_day_picker);
        j.g(viewFindViewById6, "findViewById(R.id.view_day_picker)");
        DayPickerView dayPickerView = (DayPickerView) viewFindViewById6;
        this.dayPickerView = dayPickerView;
        if (dayPickerView == null) {
            j.y("dayPickerView");
            dayPickerView = null;
        }
        a.Companion companion = a.INSTANCE;
        Schedule schedule = this.schedule;
        if (schedule == null) {
            j.y("schedule");
            schedule = null;
        }
        dayPickerView.setSelectedDays(companion.c(schedule));
        DayPickerView dayPickerView2 = this.dayPickerView;
        if (dayPickerView2 == null) {
            j.y("dayPickerView");
            dayPickerView2 = null;
        }
        dayPickerView2.setOnCheckedChangeListener(new com.tplink.hellotp.ui.i() { // from class: ng.g
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                DoNotDisturbScheduleEditActivity.Bh(this.f83478a, checkable, z11);
            }
        });
        View viewFindViewById7 = findViewById(i.btn_delete);
        j.g(viewFindViewById7, "findViewById(R.id.btn_delete)");
        TextView textView4 = (TextView) viewFindViewById7;
        this.btnDelete = textView4;
        if (textView4 == null) {
            j.y("btnDelete");
            textView4 = null;
        }
        textView4.setVisibility(this.isCreateSchedule ? 8 : 0);
        TextView textView5 = this.btnDelete;
        if (textView5 == null) {
            j.y("btnDelete");
        } else {
            textView = textView5;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: ng.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoNotDisturbScheduleEditActivity.Ch(this.f83479a, view);
            }
        });
    }

    private final void onDeleteClick() {
        Intent intent = new Intent();
        Schedule schedule = this.schedule;
        if (schedule == null) {
            j.y("schedule");
            schedule = null;
        }
        setResult(-1, intent.putExtra("EXTRA_KEY_DELETE_SCHEDULE", schedule));
        finish();
    }

    private final void vh() {
        Schedule schedule = this.schedule;
        Schedule schedule2 = null;
        if (schedule == null) {
            j.y("schedule");
            schedule = null;
        }
        Integer endMin = schedule.getEndMin();
        j.g(endMin, "schedule.endMin");
        int iIntValue = endMin.intValue();
        Schedule schedule3 = this.schedule;
        if (schedule3 == null) {
            j.y("schedule");
            schedule3 = null;
        }
        Integer min = schedule3.getMin();
        j.g(min, "schedule.min");
        if (iIntValue < min.intValue()) {
            Schedule schedule4 = this.schedule;
            if (schedule4 == null) {
                j.y("schedule");
            } else {
                schedule2 = schedule4;
            }
            schedule2.setEndMin(Integer.valueOf(schedule2.getEndMin().intValue() + 1440));
            return;
        }
        Schedule schedule5 = this.schedule;
        if (schedule5 == null) {
            j.y("schedule");
            schedule5 = null;
        }
        int iIntValue2 = schedule5.getEndMin().intValue() - 1440;
        Schedule schedule6 = this.schedule;
        if (schedule6 == null) {
            j.y("schedule");
            schedule6 = null;
        }
        Integer min2 = schedule6.getMin();
        j.g(min2, "schedule.min");
        if (iIntValue2 >= min2.intValue()) {
            Schedule schedule7 = this.schedule;
            if (schedule7 == null) {
                j.y("schedule");
            } else {
                schedule2 = schedule7;
            }
            schedule2.setEndMin(Integer.valueOf(schedule2.getEndMin().intValue() - 1440));
        }
    }

    private final void wh() {
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_KEY_SCHEDULE")) {
            this.isCreateSchedule = true;
            xh();
        } else {
            this.isCreateSchedule = false;
            Serializable serializableExtra = getIntent().getSerializableExtra("EXTRA_KEY_SCHEDULE");
            j.f(serializableExtra, "null cannot be cast to non-null type com.tplinkra.iot.devices.common.Schedule");
            this.schedule = (Schedule) serializableExtra;
        }
    }

    private final void xh() {
        Calendar calendar = Calendar.getInstance();
        Schedule schedule = new Schedule();
        this.schedule = schedule;
        Boolean bool = Boolean.TRUE;
        schedule.setEnabled(bool);
        Schedule schedule2 = this.schedule;
        Schedule schedule3 = null;
        if (schedule2 == null) {
            j.y("schedule");
            schedule2 = null;
        }
        schedule2.setMin(Integer.valueOf((calendar.get(11) * 60) + calendar.get(12) + 2));
        Schedule schedule4 = this.schedule;
        if (schedule4 == null) {
            j.y("schedule");
            schedule4 = null;
        }
        Schedule schedule5 = this.schedule;
        if (schedule5 == null) {
            j.y("schedule");
            schedule5 = null;
        }
        schedule4.setEndMin(Integer.valueOf(schedule5.getMin().intValue() + 1));
        Schedule schedule6 = this.schedule;
        if (schedule6 == null) {
            j.y("schedule");
            schedule6 = null;
        }
        schedule6.setRepeating(bool);
        Schedule schedule7 = this.schedule;
        if (schedule7 == null) {
            j.y("schedule");
            schedule7 = null;
        }
        schedule7.setWday(r.l(1, 1, 1, 1, 1, 1, 1));
        Schedule schedule8 = this.schedule;
        if (schedule8 == null) {
            j.y("schedule");
            schedule8 = null;
        }
        schedule8.setYear(Integer.valueOf(calendar.get(1)));
        Schedule schedule9 = this.schedule;
        if (schedule9 == null) {
            j.y("schedule");
            schedule9 = null;
        }
        schedule9.setMonth(Integer.valueOf(calendar.get(2) + 1));
        Schedule schedule10 = this.schedule;
        if (schedule10 == null) {
            j.y("schedule");
        } else {
            schedule3 = schedule10;
        }
        schedule3.setDay(Integer.valueOf(calendar.get(5)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(DoNotDisturbScheduleEditActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(DoNotDisturbScheduleEditActivity this$0, View view) {
        j.h(this$0, "this$0");
        Schedule schedule = this$0.schedule;
        if (schedule == null) {
            j.y("schedule");
            schedule = null;
        }
        Integer min = schedule.getMin();
        j.g(min, "schedule.min");
        this$0.Eh(min.intValue(), true);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        wh();
        super.onCreate(bundle);
        setContentView(u7.j.activity_dnd_schedule_edit);
        initView();
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleEditActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleEditActivity$b", "Lbo/c$b;", "Lpf0/j;", "onCancel", "", "timeInMin", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f16993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DoNotDisturbScheduleEditActivity f16994b;

        b(boolean z11, DoNotDisturbScheduleEditActivity doNotDisturbScheduleEditActivity) {
            this.f16993a = z11;
            this.f16994b = doNotDisturbScheduleEditActivity;
        }

        @Override // bo.c.b
        public void a(int i11) {
            Schedule schedule = null;
            if (this.f16993a) {
                Schedule schedule2 = this.f16994b.schedule;
                if (schedule2 == null) {
                    j.y("schedule");
                } else {
                    schedule = schedule2;
                }
                schedule.setMin(Integer.valueOf(i11));
            } else {
                Schedule schedule3 = this.f16994b.schedule;
                if (schedule3 == null) {
                    j.y("schedule");
                } else {
                    schedule = schedule3;
                }
                schedule.setEndMin(Integer.valueOf(i11));
            }
            this.f16994b.Hh();
        }

        @Override // bo.c.b
        public void onCancel() {
        }
    }
}
