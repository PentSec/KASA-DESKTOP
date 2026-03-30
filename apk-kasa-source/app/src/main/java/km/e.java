package km;

import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.devicecapability.actions.Action;
import com.tplinkra.devicecapability.actions.ActionConstants;
import com.tplinkra.iot.devices.common.DeviceCondition;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.smartactions.model.Condition;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.RuleCondition;
import com.tplinkra.smartactions.model.actions.BeforeStart;
import com.tplinkra.smartactions.model.conditions.EventCondition;
import com.tplinkra.smartactions.model.execution.Execution;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionsTypeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lkm/e;", "", "Lcom/tplinkra/smartactions/model/Rule;", "rule", "", "c", "b", "d", "a", "Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "e", "Lcom/tplink/hellotp/model/AppManager;", "Lcom/tplink/hellotp/model/AppManager;", "getAppManager", "()Lcom/tplink/hellotp/model/AppManager;", "appManager", "<init>", "(Lcom/tplink/hellotp/model/AppManager;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    public e(AppManager appManager) {
        j.h(appManager, "appManager");
        this.appManager = appManager;
    }

    private final boolean a(Rule rule) {
        List<Execution> execution;
        Execution execution2;
        Action command;
        String id2;
        RuleAction action;
        List<com.tplinkra.smartactions.model.Action> steps;
        DeviceCondition device;
        List<String> deviceIds;
        RuleCondition condition;
        List<Condition> steps2;
        Condition condition2;
        com.tplinkra.smartactions.model.Action action2 = null;
        EventCondition event = (rule == null || (condition = rule.getCondition()) == null || (steps2 = condition.getSteps()) == null || (condition2 = (Condition) CollectionsKt___CollectionsKt.N(steps2)) == null) ? null : condition2.getEvent();
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.appManager.z((event == null || (device = event.getDevice()) == null || (deviceIds = device.getDeviceIds()) == null) ? null : (String) CollectionsKt___CollectionsKt.N(deviceIds)));
        j.g(deviceTypeFrom, "getDeviceTypeFrom(deviceContext)");
        if (!(deviceTypeFrom == DeviceType.SMART_DIMMER || deviceTypeFrom == DeviceType.SMART_SWITCH)) {
            return false;
        }
        List<String> names = event != null ? event.getNames() : null;
        if (!((names != null && names.contains(EventConstants.Device.NAME_ON)) && names.contains(EventConstants.Device.NAME_OFF))) {
            return false;
        }
        if (rule != null && (action = rule.getAction()) != null && (steps = action.getSteps()) != null) {
            action2 = (com.tplinkra.smartactions.model.Action) CollectionsKt___CollectionsKt.N(steps);
        }
        return (action2 == null || (execution = action2.getExecution()) == null || (execution2 = (Execution) CollectionsKt___CollectionsKt.N(execution)) == null || (command = execution2.getCommand()) == null || (id2 = command.getId()) == null) ? false : id2.equals("action.smartactions.Mirror");
    }

    private final boolean b(Rule rule) {
        EventCondition eventConditionI = d.i(rule);
        if (eventConditionI != null) {
            List<String> names = eventConditionI.getNames();
            if (names != null && names.size() == 2) {
                List<String> names2 = eventConditionI.getNames();
                if (names2 != null && names2.contains(EventConstants.Device.NAME_MOTION_TRIGGERED)) {
                    List<String> names3 = eventConditionI.getNames();
                    if (names3 != null && names3.contains(EventConstants.Device.NAME_SOUND_TRIGGERED)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final boolean c(Rule rule) {
        return d.p(d.e(rule));
    }

    private final boolean d(Rule rule) {
        Action command;
        String id2;
        List<Execution> execution;
        BeforeStart beforeStart;
        Long delay;
        List<Execution> execution2;
        Execution execution3;
        RuleAction action;
        List<com.tplinkra.smartactions.model.Action> steps;
        DeviceCondition device;
        List<String> deviceIds;
        RuleCondition condition;
        List<Condition> steps2;
        Condition condition2;
        Execution execution4 = null;
        EventCondition event = (rule == null || (condition = rule.getCondition()) == null || (steps2 = condition.getSteps()) == null || (condition2 = (Condition) CollectionsKt___CollectionsKt.N(steps2)) == null) ? null : condition2.getEvent();
        String str = (event == null || (device = event.getDevice()) == null || (deviceIds = device.getDeviceIds()) == null) ? null : (String) CollectionsKt___CollectionsKt.N(deviceIds);
        com.tplinkra.smartactions.model.Action action2 = (rule == null || (action = rule.getAction()) == null || (steps = action.getSteps()) == null) ? null : (com.tplinkra.smartactions.model.Action) CollectionsKt___CollectionsKt.N(steps);
        if (!d.o(str, (action2 == null || (execution2 = action2.getExecution()) == null || (execution3 = (Execution) CollectionsKt___CollectionsKt.N(execution2)) == null) ? null : execution3.getTarget())) {
            return false;
        }
        if (!((action2 == null || (beforeStart = action2.getBeforeStart()) == null || (delay = beforeStart.getDelay()) == null || delay.longValue() <= 0) ? false : true)) {
            return false;
        }
        if (action2 != null && (execution = action2.getExecution()) != null) {
            execution4 = (Execution) CollectionsKt___CollectionsKt.N(execution);
        }
        return (execution4 == null || (command = execution4.getCommand()) == null || (id2 = command.getId()) == null) ? false : id2.equals(ActionConstants.OFF);
    }

    public final SmartActionType e(Rule rule) {
        if (rule == null) {
            return SmartActionType.UNKNOWN;
        }
        SmartActionType smartActionTypeA = SmartActionType.INSTANCE.a(rule.getTag());
        SmartActionType smartActionType = SmartActionType.UNKNOWN;
        return smartActionTypeA != smartActionType ? smartActionTypeA : c(rule) ? SmartActionType.SCHEDULE_SCENE : b(rule) ? SmartActionType.MOTION_SENSING : d(rule) ? SmartActionType.AUTO_OFF_TIMER : a(rule) ? SmartActionType.CONTROL_WITH_SWITCH : smartActionType;
    }
}
