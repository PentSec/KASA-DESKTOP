package km;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.CronUtil;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.iot.devices.common.DeviceCondition;
import com.tplinkra.smartactions.model.Action;
import com.tplinkra.smartactions.model.Condition;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.RuleCondition;
import com.tplinkra.smartactions.model.RuleSchedule;
import com.tplinkra.smartactions.model.actions.BeforeStart;
import com.tplinkra.smartactions.model.conditions.EventCondition;
import com.tplinkra.smartactions.model.conditions.TimeCondition;
import com.tplinkra.smartactions.model.execution.Execution;
import java.util.List;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: SmartActionsRuleHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f81107a = "d";

    @Nullable
    private static String a(Execution execution) {
        if (execution == null) {
            return null;
        }
        return execution.getTarget();
    }

    @Nullable
    public static Action b(Rule rule, int i11) {
        RuleAction action;
        List<Action> steps;
        if (rule == null || (action = rule.getAction()) == null || (steps = action.getSteps()) == null || steps.isEmpty() || i11 < 0 || i11 >= steps.size()) {
            return null;
        }
        try {
            return steps.get(i11);
        } catch (IndexOutOfBoundsException e11) {
            r.b(f81107a, r.d(e11));
            return null;
        }
    }

    @Nullable
    public static Long c(Rule rule, int i11) {
        BeforeStart beforeStart;
        Action actionB = b(rule, i11);
        if (actionB == null || (beforeStart = actionB.getBeforeStart()) == null) {
            return null;
        }
        return beforeStart.getDelay();
    }

    @Nullable
    private static Condition d(Rule rule, int i11) {
        RuleCondition condition;
        List<Condition> steps;
        if (rule != null && (condition = rule.getCondition()) != null && (steps = condition.getSteps()) != null && !steps.isEmpty()) {
            try {
                return steps.get(i11);
            } catch (IndexOutOfBoundsException e11) {
                r.b(f81107a, r.d(e11));
            }
        }
        return null;
    }

    @Nullable
    public static Execution e(Rule rule) {
        List<Execution> execution;
        Action actionB = b(rule, 0);
        if (actionB == null || (execution = actionB.getExecution()) == null || execution.isEmpty()) {
            return null;
        }
        return execution.get(0);
    }

    @Nullable
    public static String f(Rule rule) {
        return a(e(rule));
    }

    @Nullable
    public static String g(Rule rule) {
        Execution executionE = e(rule);
        if (executionE == null) {
            return null;
        }
        return executionE.getType();
    }

    @Nullable
    private static String h(RuleSchedule ruleSchedule) {
        List<String> cronExpr;
        if (ruleSchedule == null || (cronExpr = ruleSchedule.getCronExpr()) == null || cronExpr.isEmpty()) {
            return null;
        }
        return cronExpr.get(0);
    }

    @Nullable
    public static EventCondition i(Rule rule) {
        Condition conditionD = d(rule, 0);
        if (conditionD == null) {
            return null;
        }
        return conditionD.getEvent();
    }

    @Nullable
    public static String j(Rule rule) {
        EventCondition eventConditionI = i(rule);
        if (eventConditionI == null) {
            return null;
        }
        return k(eventConditionI);
    }

    @Nullable
    private static String k(EventCondition eventCondition) {
        DeviceCondition device;
        List<String> deviceIds;
        if (eventCondition == null || (device = eventCondition.getDevice()) == null || (deviceIds = device.getDeviceIds()) == null || deviceIds.isEmpty()) {
            return null;
        }
        return deviceIds.get(0);
    }

    @Nullable
    private static TimeCondition l(EventCondition eventCondition) {
        List<TimeCondition> times;
        if (eventCondition == null || (times = eventCondition.getTimes()) == null || times.isEmpty()) {
            return null;
        }
        return times.get(0);
    }

    @Nullable
    public static TimeCondition m(Rule rule) {
        EventCondition eventConditionI;
        if (rule == null || (eventConditionI = i(rule)) == null) {
            return null;
        }
        return l(eventConditionI);
    }

    public static boolean n(Rule rule, int i11) {
        Action actionB = b(rule, i11);
        if (actionB == null) {
            return false;
        }
        return actionB.getEnabled();
    }

    public static boolean o(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str.equals(str2)) ? false : true;
    }

    public static boolean p(Execution execution) {
        return (execution == null || TextUtils.isEmpty(execution.getType()) || !"scene".equalsIgnoreCase(execution.getType())) ? false : true;
    }

    @Nullable
    public static List<DayOfWeek> q(RuleSchedule ruleSchedule) {
        String strH = h(ruleSchedule);
        if (TextUtils.isEmpty(strH)) {
            return null;
        }
        return CronUtil.e(strH);
    }

    @Nullable
    public static LocalTime r(RuleSchedule ruleSchedule) {
        String strH = h(ruleSchedule);
        if (TextUtils.isEmpty(strH)) {
            return null;
        }
        return CronUtil.f(strH);
    }
}
