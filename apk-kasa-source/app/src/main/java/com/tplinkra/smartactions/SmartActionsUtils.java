package com.tplinkra.smartactions;

import com.google.gson.e;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.actions.Action;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.JsonIotRequestBuilder;
import com.tplinkra.notifications.model.ChannelSettings;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.RuleBehavior;
import com.tplinkra.smartactions.model.RuleCondition;
import com.tplinkra.smartactions.model.RuleSchedule;
import com.tplinkra.smartactions.model.actions.AfterStop;
import com.tplinkra.smartactions.model.actions.BeforeStart;
import com.tplinkra.smartactions.model.actions.RuleActionType;
import com.tplinkra.smartactions.model.execution.Execution;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class SmartActionsUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f73531a = SDKLogger.v(SmartActionsUtils.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static CronProvider f73532b = null;

    private static Date a(Date date, TimeZone timeZone, List<String> list) {
        Date date2 = new Date(4708790112000L);
        if (list == null || date == null || timeZone == null) {
            return null;
        }
        if (f73532b == null) {
            f73531a.z("CronProvider not configured. Skip.");
            return null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Date dateA = f73532b.a(it.next(), date, timeZone);
            if (dateA.compareTo(date2) < 0) {
                date2 = dateA;
            }
        }
        return date2;
    }

    private static boolean b(List<Date> list, long j11) {
        if (list == null || list.size() <= 1) {
            return false;
        }
        int i11 = 0;
        while (i11 < list.size() - 1) {
            int i12 = i11 + 1;
            if (list.get(i12).getTime() - list.get(i11).getTime() < j11) {
                return false;
            }
            i11 = i12;
        }
        return true;
    }

    public static RuleAction c(j jVar) {
        RuleAction ruleAction = new RuleAction();
        String strW = Utils.W(jVar, "type");
        if (strW != null) {
            ruleAction.setType(RuleActionType.valueOf(strW));
        }
        if (jVar.v("steps")) {
            e eVarT = jVar.t("steps");
            ArrayList arrayList = new ArrayList();
            ruleAction.setSteps(arrayList);
            for (int i11 = 0; i11 < eVarT.size(); i11++) {
                arrayList.add(e(eVarT.s(i11).f()));
            }
        }
        return ruleAction;
    }

    public static Execution d(j jVar) {
        if (jVar == null) {
            return null;
        }
        Execution execution = new Execution();
        execution.setType(Utils.W(jVar, "type"));
        execution.setTarget(Utils.W(jVar, "target"));
        if (jVar.v("command")) {
            execution.setCommand((Action) Utils.C(jVar.s("command").toString(), Action.class));
        } else if (jVar.v("uncheckedCommand")) {
            execution.setUncheckedCommand(JsonIotRequestBuilder.c().e(jVar.u("command")).d().build());
        }
        return execution;
    }

    public static com.tplinkra.smartactions.model.Action e(j jVar) {
        com.tplinkra.smartactions.model.Action action = new com.tplinkra.smartactions.model.Action();
        if (jVar.v("afterStop")) {
            action.setAfterStop((AfterStop) Utils.B(jVar.u("afterStop"), AfterStop.class));
        }
        if (jVar.v("beforeStart")) {
            action.setBeforeStart((BeforeStart) Utils.B(jVar.u("beforeStart"), BeforeStart.class));
        }
        if (jVar.v("execution")) {
            e eVarT = jVar.t("execution");
            ArrayList arrayList = new ArrayList();
            action.setExecution(arrayList);
            for (int i11 = 0; i11 < eVarT.size(); i11++) {
                arrayList.add(d(eVarT.s(i11).f()));
            }
        }
        if (jVar.v("action")) {
            action.setAction(c(jVar.u("action")));
        }
        if (jVar.v(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)) {
            action.setEnabled(Utils.R(jVar, EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED).booleanValue());
        }
        return action;
    }

    public static Rule f(j jVar) {
        Rule rule = new Rule();
        rule.setId(Utils.W(jVar, "id"));
        rule.setAccountId(Utils.V(jVar, "accountId"));
        rule.setAccountUid(Utils.W(jVar, "accountUid"));
        rule.setAlias(Utils.W(jVar, "alias"));
        rule.setDescription(Utils.W(jVar, "description"));
        rule.setTag(Utils.W(jVar, "tag"));
        if (jVar.v("schedule")) {
            rule.setSchedule((RuleSchedule) Utils.B(jVar.s("schedule").f(), RuleSchedule.class));
        }
        if (jVar.v("condition")) {
            rule.setCondition((RuleCondition) Utils.B(jVar.s("condition").f(), RuleCondition.class));
        }
        if (jVar.v("action")) {
            rule.setAction(c(jVar.u("action")));
        }
        if (jVar.v("behavior")) {
            rule.setBehavior((RuleBehavior) Utils.B(jVar.u("behavior"), RuleBehavior.class));
        }
        rule.setEnabled(Utils.R(jVar, EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED));
        if (jVar.v("notify")) {
            rule.setNotify((ChannelSettings) Utils.B(jVar.u("notify"), ChannelSettings.class));
        }
        rule.setCreatedOn(Utils.S(jVar, "createdOn"));
        rule.setUpdatedOn(Utils.S(jVar, "updatedOn"));
        return rule;
    }

    public static void g(List<String> list, TimeZone timeZone, long j11) {
        LinkedList linkedList = new LinkedList();
        Date date = new Date();
        long j12 = 1000 * j11;
        int size = j11 < 60 ? list.size() * 60 : list.size() * 30;
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            h(it.next(), timeZone, j11);
        }
        if (list.size() > 1) {
            while (true) {
                int i11 = size - 1;
                if (size <= 0) {
                    break;
                }
                date = a(date, timeZone, list);
                linkedList.add(date);
                size = i11;
            }
            if (b(linkedList, j12)) {
                return;
            }
            throw new InvalidRequestException("Gap time between successive schedule is less than " + j11 + " seconds among these Cron Expressions");
        }
    }

    public static Integer getDefaultCooldownPeriodInSeconds() {
        return Integer.valueOf(Utils.J(Configuration.getConfig().getSmartActions().getDefaultCoolDownPeriodInSecs(), SmartActionConstants.f73530d.intValue()));
    }

    public static void h(String str, TimeZone timeZone, long j11) {
        if (f73532b == null) {
            f73531a.z("CronProvider not configured. Skip.");
            return;
        }
        long j12 = 1000 * j11;
        Date date = new Date();
        LinkedList linkedList = new LinkedList();
        int i11 = 5;
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                break;
            }
            date = f73532b.a(str, date, timeZone);
            linkedList.add(date);
            i11 = i12;
        }
        if (b(linkedList, j12)) {
            return;
        }
        throw new InvalidRequestException("CronExpression " + str + ": gap time between successive schedule is less than " + j11 + " seconds");
    }

    public static void setCronProvider(CronProvider cronProvider) {
        f73532b = cronProvider;
    }
}
