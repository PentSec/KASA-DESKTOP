package lm;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.hellotp.util.CronUtil;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.common.json.JsonPathCondition;
import com.tplinkra.devicecapability.actions.ActionConstants;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.DeviceCondition;
import com.tplinkra.iot.devices.common.DeviceStateCondition;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.smartactions.model.Action;
import com.tplinkra.smartactions.model.Condition;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.RuleBehavior;
import com.tplinkra.smartactions.model.RuleCondition;
import com.tplinkra.smartactions.model.RuleSchedule;
import com.tplinkra.smartactions.model.actions.BeforeStart;
import com.tplinkra.smartactions.model.actions.RuleActionType;
import com.tplinkra.smartactions.model.behavior.ConcurrentExecutionBehavior;
import com.tplinkra.smartactions.model.conditions.EventCondition;
import com.tplinkra.smartactions.model.conditions.RuleConditionType;
import com.tplinkra.smartactions.model.conditions.TimeCondition;
import com.tplinkra.smartactions.model.conditions.TimeConditionRangeDescriptor;
import com.tplinkra.smartactions.model.conditions.TimeConditionRangeDescriptorType;
import com.tplinkra.smartactions.model.conditions.TimeConditionType;
import com.tplinkra.smartactions.model.execution.Execution;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import km.d;
import mm.c;
import org.apache.commons.lang.b;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: SmartActionsRuleBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f81995j = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f81996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RuleSchedule f81997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f81998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f81999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f82000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f82001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f82002g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TimeCondition f82003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private Rule f82004i;

    /* JADX INFO: renamed from: lm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartActionsRuleBuilder.java */
    static /* synthetic */ class C0600a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82005a;

        static {
            int[] iArr = new int[Schedule.TimeOption.values().length];
            f82005a = iArr;
            try {
                iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82005a[Schedule.TimeOption.SUNSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private a() {
    }

    private static TimeConditionRangeDescriptor B(@Nullable Schedule schedule, @Nullable Schedule schedule2) {
        TimeConditionRangeDescriptorType timeConditionRangeDescriptorTypeC = C(schedule, true);
        return TimeConditionRangeDescriptor.builder().start(timeConditionRangeDescriptorTypeC).end(C(schedule2, false)).build();
    }

    private static TimeConditionRangeDescriptorType C(@Nullable Schedule schedule, boolean z11) {
        return F(schedule) ? TimeConditionRangeDescriptorType.Sunrise : G(schedule) ? TimeConditionRangeDescriptorType.Sunset : z11 ? TimeConditionRangeDescriptorType.Start : TimeConditionRangeDescriptorType.End;
    }

    private static List<DayOfWeek> D() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DayOfWeek.fromId(2));
        arrayList.add(DayOfWeek.fromId(3));
        arrayList.add(DayOfWeek.fromId(4));
        arrayList.add(DayOfWeek.fromId(5));
        arrayList.add(DayOfWeek.fromId(6));
        return arrayList;
    }

    private static boolean F(@Nullable Schedule schedule) {
        return schedule != null && schedule.getTimeOption() == Schedule.TimeOption.SUNRISE;
    }

    private static boolean G(@Nullable Schedule schedule) {
        return schedule != null && schedule.getTimeOption() == Schedule.TimeOption.SUNSET;
    }

    public static a a() {
        return new a();
    }

    @Nullable
    public static Schedule b(RuleSchedule ruleSchedule) {
        if (ruleSchedule == null) {
            return null;
        }
        Schedule schedule = new Schedule();
        schedule.setTimeOption(b.d(ruleSchedule.getAtSunset()) ? Schedule.TimeOption.SUNSET : b.d(ruleSchedule.getAtSunrise()) ? Schedule.TimeOption.SUNRISE : Schedule.TimeOption.TIME);
        schedule.setMin(e(d.r(ruleSchedule)));
        schedule.setWday(d(d.q(ruleSchedule)));
        return schedule;
    }

    @Nullable
    public static RuleSchedule c(Schedule schedule) {
        if (schedule == null) {
            return null;
        }
        Schedule.TimeOption timeOption = schedule.getTimeOption();
        if (timeOption == null) {
            timeOption = Schedule.TimeOption.TIME;
        }
        int i11 = C0600a.f82005a[timeOption.ordinal()];
        boolean z11 = false;
        boolean z12 = true;
        if (i11 == 1) {
            z12 = false;
            z11 = true;
        } else if (i11 != 2) {
            z12 = false;
        }
        return RuleSchedule.builder().cronExpr(Collections.singletonList(CronUtil.a(f(schedule.getMin()), g(schedule.getWday())))).atSunrise(Boolean.valueOf(z11)).atSunset(Boolean.valueOf(z12)).build();
    }

    @NonNull
    private static List<Integer> d(List<DayOfWeek> list) {
        Integer[] numArr = new Integer[7];
        Arrays.fill((Object[]) numArr, (Object) 0);
        if (list == null || list.isEmpty()) {
            return Arrays.asList(numArr);
        }
        Iterator<DayOfWeek> it = list.iterator();
        while (it.hasNext()) {
            try {
                numArr[it.next().getId() - 1] = 1;
            } catch (IndexOutOfBoundsException e11) {
                r.b(f81995j, r.d(e11));
            }
        }
        return Arrays.asList(numArr);
    }

    @NonNull
    private static Integer e(LocalTime localTime) {
        LocalTime localTimeNow = LocalTime.now();
        return localTime == null ? Integer.valueOf(localTimeNow.getMinuteOfHour() + (localTimeNow.getHourOfDay() * 60)) : Integer.valueOf(localTime.getMinuteOfHour() + (localTime.getHourOfDay() * 60));
    }

    @NonNull
    private static LocalTime f(Integer num) {
        return num == null ? LocalTime.now() : new LocalTime(num.intValue() / 60, num.intValue() % 60, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.tplinkra.common.date.DayOfWeek> g(java.util.List<java.lang.Integer> r5) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r5 == 0) goto L40
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto Le
            goto L40
        Le:
            r1 = 0
            r2 = r1
        L10:
            int r3 = r5.size()
            if (r2 >= r3) goto L40
            java.lang.Object r3 = r5.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L26
            int r3 = r3.intValue()
            r4 = 1
            if (r3 != r4) goto L26
            goto L27
        L26:
            r4 = r1
        L27:
            if (r4 == 0) goto L3d
            int r3 = r2 + 1
            com.tplinkra.common.date.DayOfWeek r3 = com.tplinkra.common.date.DayOfWeek.fromId(r3)     // Catch: java.lang.IllegalArgumentException -> L33
            r0.add(r3)     // Catch: java.lang.IllegalArgumentException -> L33
            goto L3d
        L33:
            r3 = move-exception
            java.lang.String r4 = lm.a.f81995j
            java.lang.String r3 = com.tplink.hellotp.util.r.d(r3)
            com.tplink.hellotp.util.r.b(r4, r3)
        L3d:
            int r2 = r2 + 1
            goto L10
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: lm.a.g(java.util.List):java.util.List");
    }

    public static TimeCondition h(@Nullable Schedule schedule, @Nullable Schedule schedule2) {
        boolean z11 = (schedule == null || schedule2 == null) ? false : true;
        Integer numI = i(schedule);
        if (numI == null) {
            numI = Integer.valueOf(TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS);
        }
        int i11 = i(schedule2);
        if (i11 == null) {
            i11 = 1700;
        }
        return TimeCondition.builder().start(numI).end(i11).dayOfWeeks(schedule == null ? D() : g(schedule.getWday())).timeConditionType(TimeConditionType.daily).timeConditionRangeDescriptor(B(schedule, schedule2)).enabled(Boolean.valueOf(z11)).build();
    }

    @Nullable
    private static Integer i(Schedule schedule) {
        Integer min;
        if (schedule == null || (min = schedule.getMin()) == null) {
            return null;
        }
        LocalTime localTimeF = f(min);
        return Integer.valueOf((localTimeF.getHourOfDay() * 100) + localTimeF.getMinuteOfHour());
    }

    @NonNull
    public static Action j(Execution execution) {
        return Action.ActionBuilder.anAction().execution(Collections.singletonList(execution)).enabled(true).build();
    }

    @NonNull
    public static Action k(String str, Long l11) {
        return l(str, l11, true);
    }

    @NonNull
    public static Action l(String str, Long l11, boolean z11) {
        return Action.ActionBuilder.anAction().beforeStart(l11 != null ? BeforeStart.builder().delay(l11).build() : null).enabled(z11).execution(Collections.singletonList(u(str, false))).build();
    }

    @NonNull
    public static EventCondition n(String str, List<String> list, @Nullable TimeCondition timeCondition) {
        return EventCondition.builder().names(list).device(DeviceCondition.builder().deviceIds(Collections.singletonList(str)).build()).times(timeCondition != null ? Collections.singletonList(timeCondition) : null).build();
    }

    @NonNull
    public static DeviceStateCondition o(String str, boolean z11) {
        JsonPathCondition jsonPathConditionC = JsonPathCondition.builder().d("device.state.OnOff").a("onOff").b(Boolean.valueOf(z11)).c();
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setDeviceId(str);
        return DeviceStateCondition.builder().device(deviceContextImpl).states(Collections.singletonList(jsonPathConditionC)).build();
    }

    @NonNull
    public static RuleAction q(Action action) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(action);
        return r(arrayList);
    }

    @NonNull
    public static RuleAction r(List<Action> list) {
        return RuleAction.builder().steps(list).type(RuleActionType.seq).build();
    }

    @NonNull
    public static RuleBehavior s(ConcurrentExecutionBehavior concurrentExecutionBehavior) {
        return RuleBehavior.builder().concExecBehavior(concurrentExecutionBehavior).build();
    }

    @Nullable
    public static RuleCondition t(String str, List<String> list, @Nullable TimeCondition timeCondition) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Condition conditionBuild = Condition.builder().event(n(str, list, timeCondition)).enabled(true).build();
        RuleCondition.RuleConditionBuilder ruleConditionBuilderBuilder = RuleCondition.builder();
        ruleConditionBuilderBuilder.type(RuleConditionType.all).steps(Collections.singletonList(conditionBuild));
        return ruleConditionBuilderBuilder.build();
    }

    @NonNull
    public static Execution u(String str, boolean z11) {
        return Execution.ExecutionBuilder.anExecution().type("device").target(str).command(com.tplinkra.devicecapability.actions.Action.builder().id(z11 ? ActionConstants.ON : ActionConstants.OFF).build()).build();
    }

    public TimeCondition A() {
        return this.f82003h;
    }

    public boolean E() {
        return this.f82002g;
    }

    public a H(boolean z11) {
        this.f82002g = z11;
        return this;
    }

    public a I(String str) {
        this.f81996a = str;
        return this;
    }

    public a J(String str) {
        this.f82000e = str;
        return this;
    }

    public a K(Long l11) {
        this.f82001f = l11;
        return this;
    }

    public a L(String str) {
        this.f81999d = str;
        return this;
    }

    public a M(String str) {
        this.f81998c = str;
        return this;
    }

    public a N(Rule rule) {
        this.f82004i = rule;
        return this;
    }

    public a O(RuleSchedule ruleSchedule) {
        this.f81997b = ruleSchedule;
        return this;
    }

    public a P(TimeCondition timeCondition) {
        this.f82003h = timeCondition;
        return this;
    }

    @NonNull
    public Rule.RuleBuilder m() {
        Rule rule = this.f82004i;
        String id2 = rule != null ? rule.getId() : null;
        Rule rule2 = this.f82004i;
        return Rule.builder().alias(this.f81996a).id(id2).enabled(Boolean.valueOf(rule2 != null && rule2.getEnabled().booleanValue()));
    }

    public Rule p(@NonNull SmartActionType smartActionType) {
        Rule ruleA = c.INSTANCE.a(smartActionType, this).a();
        if (smartActionType != SmartActionType.UNKNOWN) {
            ruleA.setTag(smartActionType.getValue());
        }
        return ruleA;
    }

    public String v() {
        return this.f82000e;
    }

    public Long w() {
        return this.f82001f;
    }

    public String x() {
        return this.f81999d;
    }

    public String y() {
        return this.f81998c;
    }

    public RuleSchedule z() {
        return this.f81997b;
    }
}
