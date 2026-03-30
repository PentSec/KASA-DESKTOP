package com.tplink.iot.robot.setting.view.schedule;

import android.app.Activity;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding;
import com.tplink.iot.databinding.LayoutRobotScheduleCleanConfigBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanAttr;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotScheduleDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 @2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001AB\u0007¢\u0006\u0004\b>\u0010?J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u001a\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u000bH\u0002J\b\u0010\u0015\u001a\u00020\u000bH\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0014J\b\u0010\u0018\u001a\u00020\u000bH\u0014J\b\u0010\u0019\u001a\u00020\u000bH\u0014J\b\u0010\u001a\u001a\u00020\u000bH\u0014J\u0012\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\"\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 H\u0014J\u0010\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0016J\u001a\u0010*\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010(H\u0016R\u0016\u0010-\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010,R\u0016\u00103\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010,R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010,R\u0016\u0010=\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006B"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleDetailActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotScheduleDetailBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "Landroid/view/View$OnClickListener;", "", "daysOfWeek", "", "xh", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "vh", "Lpf0/j;", "yh", "Lcom/tplink/iot/databinding/LayoutRobotScheduleCleanConfigBinding;", "configBinding", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "cleanAttr", "Dh", "alarm", "wh", "Ch", "Eh", "getLayoutId", "initData", "initView", "initDataBinding", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "e", "I", "timeMin", "f", "Ljava/lang/String;", "repeatMode", "g", "i", "alarmMin", "k", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "o", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "schedule", "p", "currentEditMode", "q", "Z", "isSupportMopMode", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleDetailActivity extends RobotBaseSettingsActivity<ActivityRobotScheduleDetailBinding, RobotScheduleViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String[] f48285v = com.tplink.libbaseui.base.utils.q.d(R.array.robot_schedule_suction_levels);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f48286w = com.tplink.libbaseui.base.utils.q.d(R.array.robot_schedule_cistern_levels);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<Integer> f48287x = kotlin.collections.r.l(Integer.valueOf(R.drawable.ic_robot_suction_level_0), Integer.valueOf(R.drawable.ic_robot_suction_level_1), Integer.valueOf(R.drawable.ic_robot_suction_level_2), Integer.valueOf(R.drawable.ic_robot_suction_level_3), Integer.valueOf(R.drawable.ic_robot_suction_level_4));

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List<Integer> f48288y = kotlin.collections.r.l(Integer.valueOf(R.drawable.ic_robot_mop_level_0), Integer.valueOf(R.drawable.ic_robot_mop_level_1), Integer.valueOf(R.drawable.ic_robot_mop_level_2), Integer.valueOf(R.drawable.ic_robot_mop_level_3));

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List<Integer> f48289z = kotlin.collections.r.l(Integer.valueOf(R.drawable.ic_robot_clean_times_1), Integer.valueOf(R.drawable.ic_robot_clean_times_2), Integer.valueOf(R.drawable.ic_robot_clean_times_3));

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int timeMin;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String repeatMode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int daysOfWeek;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int alarmMin;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CleanAttr cleanAttr;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ScheduleRule schedule;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int currentEditMode;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMopMode;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f48298r = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotScheduleDetailActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\rR:\u0010\u0019\u001a(\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00040\u0004 \u0018*\u0014\u0012\u000e\b\u0001\u0012\n \u0018*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR:\u0010\u001b\u001a(\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00040\u0004 \u0018*\u0014\u0012\u000e\b\u0001\u0012\n \u0018*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleDetailActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "schedule", "Lpf0/j;", "a", "", "", "CLEAN_NUMBERS", "Ljava/util/List;", "KEY_SCHEDULE", "Ljava/lang/String;", "MODE_CREATE", "I", "MODE_EDIT", "MODE_ONCE", "MODE_REPEAT", "SUCTION_LEVELS", "WATER_OUTPUT_LEVELS", "", "kotlin.jvm.PlatformType", "cisternLevels", "[Ljava/lang/String;", "suctionLevels", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, Activity activity, String str, ScheduleRule scheduleRule, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                scheduleRule = null;
            }
            companion.a(activity, str, scheduleRule);
        }

        public final void a(Activity context, String deviceIdMD5, ScheduleRule scheduleRule) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotScheduleDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("key_schedule", scheduleRule);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: RobotScheduleDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "resultCode", "Lpf0/j;", "invoke", "(Ljava/lang/Integer;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<Integer, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(RobotScheduleDetailActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.finish();
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
            invoke2(num);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Integer num) {
            RobotScheduleDetailActivity.qh(RobotScheduleDetailActivity.this).H.a();
            if (num != null && num.intValue() == 0) {
                RobotScheduleDetailActivity.this.finish();
                return;
            }
            if (num != null && num.intValue() == 10000) {
                final RobotScheduleDetailActivity robotScheduleDetailActivity = RobotScheduleDetailActivity.this;
                f0.G(robotScheduleDetailActivity, R.string.schedule_event_conflict, new f0.g() { // from class: com.tplink.iot.robot.setting.view.schedule.p
                    @Override // com.tplink.libbaseui.base.utils.f0.g
                    public final void onDismiss() {
                        RobotScheduleDetailActivity.AnonymousClass1.b(robotScheduleDetailActivity);
                    }
                });
                return;
            }
            if (num != null && num.intValue() == -1802) {
                RobotScheduleDetailActivity robotScheduleDetailActivity2 = RobotScheduleDetailActivity.this;
                f0.C(robotScheduleDetailActivity2, robotScheduleDetailActivity2.getResources().getString(R.string.smart_action_add_limit_tip, Integer.valueOf(RobotScheduleDetailActivity.rh(RobotScheduleDetailActivity.this).X1())));
            } else if (num != null && num.intValue() == -1803) {
                f0.A(RobotScheduleDetailActivity.this, R.string.schedule_event_conflict);
            } else if (num != null && num.intValue() == -1) {
                com.tplink.iot.Utils.extension.l.l(RobotScheduleDetailActivity.this, null, 1, null);
            } else {
                com.tplink.iot.Utils.extension.l.F(RobotScheduleDetailActivity.this, null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: RobotScheduleDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "resultCode", "Lpf0/j;", "invoke", "(Ljava/lang/Integer;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass2 extends Lambda implements yf0.l<Integer, pf0.j> {
        AnonymousClass2() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(RobotScheduleDetailActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.finish();
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
            invoke2(num);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Integer num) {
            RobotScheduleDetailActivity.qh(RobotScheduleDetailActivity.this).H.a();
            if (num != null && num.intValue() == 0) {
                RobotScheduleDetailActivity.this.finish();
                return;
            }
            if (num != null && num.intValue() == 10000) {
                final RobotScheduleDetailActivity robotScheduleDetailActivity = RobotScheduleDetailActivity.this;
                f0.G(robotScheduleDetailActivity, R.string.schedule_event_conflict, new f0.g() { // from class: com.tplink.iot.robot.setting.view.schedule.q
                    @Override // com.tplink.libbaseui.base.utils.f0.g
                    public final void onDismiss() {
                        RobotScheduleDetailActivity.AnonymousClass2.b(robotScheduleDetailActivity);
                    }
                });
                return;
            }
            if (num != null && num.intValue() == -1012) {
                n0.f();
                return;
            }
            if (num != null && num.intValue() == -1803) {
                f0.A(RobotScheduleDetailActivity.this, R.string.schedule_event_conflict);
            } else if (num != null && num.intValue() == -1) {
                com.tplink.iot.Utils.extension.l.l(RobotScheduleDetailActivity.this, null, 1, null);
            } else {
                com.tplink.iot.Utils.extension.l.F(RobotScheduleDetailActivity.this, null, 1, null);
            }
        }
    }

    public RobotScheduleDetailActivity() {
        super(RobotScheduleViewModel.class);
        this.timeMin = 600;
        this.repeatMode = "repeat";
        this.daysOfWeek = 62;
        this.currentEditMode = 1;
        this.isSupportMopMode = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(RobotScheduleDetailActivity this$0, WeekdayPickerView this_run, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        int weekDay = this_run.getWeekDay();
        this$0.daysOfWeek = weekDay;
        this$0.repeatMode = weekDay == 0 ? "once" : "repeat";
        this$0.eh().f29422b1.setText(this$0.xh(this$0.daysOfWeek));
        this$0.Eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(RobotScheduleDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.eh().H.b();
        ScheduleRule scheduleRuleVh = this$0.vh();
        if (this$0.currentEditMode == 1) {
            this$0.gh().B1(scheduleRuleVh);
        } else {
            this$0.gh().E1(scheduleRuleVh);
        }
    }

    private final void Ch() {
        if (this.currentEditMode == 2 && eh().B.getRightEnabled()) {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity$setBack$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.finish();
                }
            });
        } else {
            finish();
        }
    }

    private final void Dh(LayoutRobotScheduleCleanConfigBinding layoutRobotScheduleCleanConfigBinding, CleanAttr cleanAttr) {
        Object objM139constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            layoutRobotScheduleCleanConfigBinding.d(Boolean.valueOf(this.isSupportMopMode));
            if (cleanAttr != null) {
                layoutRobotScheduleCleanConfigBinding.f37941b.setBackgroundResource(f48287x.get(cleanAttr.getSuction()).intValue());
                layoutRobotScheduleCleanConfigBinding.f37944e.setText(f48285v[cleanAttr.getSuction()]);
                layoutRobotScheduleCleanConfigBinding.f37942c.setBackgroundResource(f48288y.get(cleanAttr.getCistern()).intValue());
                layoutRobotScheduleCleanConfigBinding.f37945f.setText(f48286w[cleanAttr.getCistern()]);
                List<Integer> list = f48289z;
                int size = list.size();
                int cleanNumber = cleanAttr.getCleanNumber() - 1;
                boolean z11 = false;
                if (cleanNumber >= 0 && cleanNumber < size) {
                    z11 = true;
                }
                if (z11) {
                    layoutRobotScheduleCleanConfigBinding.f37940a.setBackgroundResource(list.get(cleanAttr.getCleanNumber() - 1).intValue());
                }
            }
            objM139constructorimpl = Result.m139constructorimpl(layoutRobotScheduleCleanConfigBinding);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM139constructorimpl = Result.m139constructorimpl(pf0.g.a(th2));
        }
        Throwable thM142exceptionOrNullimpl = Result.m142exceptionOrNullimpl(objM139constructorimpl);
        if (thM142exceptionOrNullimpl != null) {
            thM142exceptionOrNullimpl.printStackTrace();
        }
    }

    private final void Eh() {
        eh().B.setRightEnabled(!kotlin.jvm.internal.j.c(vh(), this.schedule));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityRobotScheduleDetailBinding qh(RobotScheduleDetailActivity robotScheduleDetailActivity) {
        return robotScheduleDetailActivity.eh();
    }

    public static final /* synthetic */ RobotScheduleViewModel rh(RobotScheduleDetailActivity robotScheduleDetailActivity) {
        return robotScheduleDetailActivity.gh();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule vh() {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity.vh():com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule");
    }

    private final String wh(int alarm) {
        String string;
        if (alarm == 0) {
            string = getString(R.string.robot_schedule_alarm_none);
        } else if (alarm == 10) {
            string = getString(R.string.robot_schedule_alarm_10_min_before);
        } else if (alarm == 30) {
            string = getString(R.string.robot_schedule_alarm_30_min_before);
        } else if (alarm != 60) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string2 = getString(R.string.robot_schedule_alarm_x_min_before);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.robot…edule_alarm_x_min_before)");
            string = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(this.alarmMin)}, 1));
            kotlin.jvm.internal.j.g(string, "format(format, *args)");
        } else {
            string = getString(R.string.robot_schedule_alarm_1_hour_before);
        }
        kotlin.jvm.internal.j.g(string, "when (alarm) {\n        0…_before), alarmMin)\n    }");
        return string;
    }

    private final String xh(int daysOfWeek) {
        String strC = zz.a.c(this, daysOfWeek);
        kotlin.jvm.internal.j.g(strC, "getWeekDescription(this, daysOfWeek)");
        return strC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void yh() {
        Integer mapId;
        List<Integer> roomList;
        Integer mapId2;
        Integer customRuleId;
        if (!gh().c2()) {
            LayoutRobotScheduleCleanConfigBinding layoutRobotScheduleCleanConfigBinding = eh().f29433o;
            kotlin.jvm.internal.j.g(layoutRobotScheduleCleanConfigBinding, "binding.layoutCleanConfig");
            Dh(layoutRobotScheduleCleanConfigBinding, this.cleanAttr);
            return;
        }
        CleanAttr cleanAttr = this.cleanAttr;
        pf0.j jVar = null;
        Integer cleanMode = cleanAttr != null ? cleanAttr.getCleanMode() : null;
        if (cleanMode == null || cleanMode.intValue() != 3) {
            if (cleanMode == null || cleanMode.intValue() != 5) {
                eh().d(0);
                eh().f(getString(R.string.robot_everywhere_cleaning));
                eh().l(Boolean.FALSE);
                LayoutRobotScheduleCleanConfigBinding layoutRobotScheduleCleanConfigBinding2 = eh().f29451z;
                kotlin.jvm.internal.j.g(layoutRobotScheduleCleanConfigBinding2, "binding.layoutStandardCleaningConfig");
                Dh(layoutRobotScheduleCleanConfigBinding2, this.cleanAttr);
                return;
            }
            eh().d(3);
            RobotScheduleViewModel robotScheduleViewModelGh = gh();
            CleanAttr cleanAttr2 = this.cleanAttr;
            String strJ1 = robotScheduleViewModelGh.J1((cleanAttr2 == null || (mapId = cleanAttr2.getMapId()) == null) ? null : mapId.toString());
            eh().l(Boolean.valueOf(!(strJ1 == null || strJ1.length() == 0)));
            eh().j(strJ1);
            eh().f(getString(R.string.robot_room_cleaning));
            ActivityRobotScheduleDetailBinding activityRobotScheduleDetailBindingEh = eh();
            RobotScheduleViewModel robotScheduleViewModelGh2 = gh();
            CleanAttr cleanAttr3 = this.cleanAttr;
            activityRobotScheduleDetailBindingEh.e(robotScheduleViewModelGh2.O1(cleanAttr3 != null ? cleanAttr3.getCustomRuleId() : null));
            return;
        }
        CleanAttr cleanAttr4 = this.cleanAttr;
        if (((cleanAttr4 == null || (customRuleId = cleanAttr4.getCustomRuleId()) == null || customRuleId.intValue() != 0) ? false : true) == true) {
            eh().d(1);
            eh().f(getString(R.string.robot_everywhere_cleaning));
            eh().e(getString(R.string.robot_advanced_cleaning));
            eh().l(Boolean.FALSE);
            return;
        }
        eh().d(2);
        RobotScheduleViewModel robotScheduleViewModelGh3 = gh();
        CleanAttr cleanAttr5 = this.cleanAttr;
        String strJ12 = robotScheduleViewModelGh3.J1((cleanAttr5 == null || (mapId2 = cleanAttr5.getMapId()) == null) ? null : mapId2.toString());
        eh().l(Boolean.valueOf(!(strJ12 == null || strJ12.length() == 0)));
        eh().j(strJ12);
        eh().f(getString(R.string.robot_room_cleaning));
        CleanAttr cleanAttr6 = this.cleanAttr;
        int size = (cleanAttr6 == null || (roomList = cleanAttr6.getRoomList()) == null) ? 1 : roomList.size();
        eh().e(getResources().getQuantityString(R.plurals.rooms_num, size, Integer.valueOf(size)));
        try {
            Result.Companion companion = Result.INSTANCE;
            CleanAttr cleanAttr7 = this.cleanAttr;
            if (cleanAttr7 != null) {
                eh().f29428g.setBackgroundResource(f48287x.get(cleanAttr7.getSuction()).intValue());
                eh().f29429i.setBackgroundResource(f48288y.get(cleanAttr7.getCistern()).intValue());
                List<Integer> list = f48289z;
                int size2 = list.size();
                int cleanNumber = cleanAttr7.getCleanNumber() - 1;
                if (cleanNumber >= 0 && cleanNumber < size2) {
                    z = true;
                }
                if (z) {
                    eh().f29424c.setBackgroundResource(list.get(cleanAttr7.getCleanNumber() - 1).intValue());
                }
                jVar = pf0.j.f86523a;
            }
            Result.m139constructorimpl(jVar);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m139constructorimpl(pf0.g.a(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(RobotScheduleDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.timeMin = this$0.eh().f29436p1.getMinutesOfDay();
        this$0.Eh();
        this$0.eh().f29435p0.setText(com.tplink.libbaseui.base.utils.y.a(this$0, this$0.timeMin));
        h0.a(this$0, 100L);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_schedule_detail;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        Intent intent = getIntent();
        ScheduleRule scheduleRule = intent != null ? (ScheduleRule) intent.getParcelableExtra("key_schedule") : null;
        this.schedule = scheduleRule;
        if (scheduleRule != null) {
            this.timeMin = scheduleRule.getSMin();
            this.alarmMin = scheduleRule.getAlarmMin();
            this.daysOfWeek = scheduleRule.getWeekDay();
            String mode = scheduleRule.getMode();
            if (mode == null) {
                mode = "once";
            }
            this.repeatMode = mode;
            this.cleanAttr = scheduleRule.getCleanAttr();
            this.currentEditMode = 2;
        }
        if (this.currentEditMode == 1) {
            this.cleanAttr = new CleanAttr(0, 0, 0, 0, null, null, null, null, null, null, 1023, null);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().o(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6  */
    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void initView() {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity.initView():void");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 52409 && i12 == 52410) {
            int intExtra = intent != null ? intent.getIntExtra("key_week_day", 0) : 0;
            this.daysOfWeek = intExtra;
            this.repeatMode = intExtra == 0 ? "once" : "repeat";
            eh().Y.setText(zz.a.d(this, this.daysOfWeek));
        } else if (i11 == 52515 && i12 == 52516) {
            this.alarmMin = intent != null ? intent.getIntExtra("key_alarm_min", 0) : 0;
            eh().f29421b.setItemRightAnnotation(wh(this.alarmMin));
        } else if (i11 == 52517 && i12 == 52518) {
            this.cleanAttr = intent != null ? (CleanAttr) intent.getParcelableExtra("key_clean_attr") : null;
            yh();
            eh().m(Boolean.TRUE);
        }
        Eh();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r7) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity.onClick(android.view.View):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        Ch();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        Ch();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        if (this.currentEditMode == 1) {
            LiveData<Integer> liveDataH1 = gh().H1();
            final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    RobotScheduleDetailActivity.Gh(anonymousClass1, obj);
                }
            });
        } else {
            LiveData<Integer> liveDataQ1 = gh().Q1();
            final AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            liveDataQ1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.i
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    RobotScheduleDetailActivity.Hh(anonymousClass2, obj);
                }
            });
        }
        LiveData<RobotComponent> liveDataA0 = gh().A0();
        final yf0.l<RobotComponent, pf0.j> lVar = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent) {
                RobotScheduleDetailActivity.qh(RobotScheduleDetailActivity.this).p(Boolean.valueOf(robotComponent.isSupportMapManagement()));
                RobotScheduleDetailActivity.this.isSupportMopMode = robotComponent.isSupportMopMode();
                RobotScheduleDetailActivity.qh(RobotScheduleDetailActivity.this).i(Boolean.valueOf(RobotScheduleDetailActivity.this.isSupportMopMode));
                if (robotComponent.isSupportMapManagement()) {
                    RobotScheduleDetailActivity.rh(RobotScheduleDetailActivity.this).d2();
                    RobotScheduleDetailActivity.rh(RobotScheduleDetailActivity.this).K1();
                }
                FrameLayout frameLayout = RobotScheduleDetailActivity.qh(RobotScheduleDetailActivity.this).f29432k;
                kotlin.jvm.internal.j.g(frameLayout, "binding.layoutAlarmMin");
                frameLayout.setVisibility(robotComponent.isSupportScheduleAlert() ? 0 : 8);
                AppCompatTextView appCompatTextView = RobotScheduleDetailActivity.qh(RobotScheduleDetailActivity.this).L;
                kotlin.jvm.internal.j.g(appCompatTextView, "binding.tvAlarmMinMsg");
                appCompatTextView.setVisibility(robotComponent.isSupportScheduleAlert() ? 0 : 8);
                RobotScheduleDetailActivity.this.yh();
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleDetailActivity.Ih(lVar, obj);
            }
        });
        LiveData<List<cu.e>> liveDataU1 = gh().U1();
        final yf0.l<List<? extends cu.e>, pf0.j> lVar2 = new yf0.l<List<? extends cu.e>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends cu.e> list) {
                invoke2((List<cu.e>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<cu.e> list) {
                RobotScheduleDetailActivity.this.yh();
            }
        };
        liveDataU1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleDetailActivity.Jh(lVar2, obj);
            }
        });
        LiveData<List<CustomCleanRuleInfo>> liveDataN1 = gh().N1();
        final yf0.l<List<? extends CustomCleanRuleInfo>, pf0.j> lVar3 = new yf0.l<List<? extends CustomCleanRuleInfo>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends CustomCleanRuleInfo> list) {
                invoke2((List<CustomCleanRuleInfo>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CustomCleanRuleInfo> list) {
                RobotScheduleDetailActivity.this.yh();
            }
        };
        liveDataN1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleDetailActivity.Fh(lVar3, obj);
            }
        });
    }
}
