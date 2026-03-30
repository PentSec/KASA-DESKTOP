package com.tplinkra.smartactions.android;

import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.common.ConnectionResult;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.common.json.JsonPathCondition;
import com.tplinkra.common.tuple.IntegerPair;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.authentication.LocationSupplier;
import com.tplinkra.iot.authentication.TimezoneSupplier;
import com.tplinkra.iot.authentication.exceptions.AccountException;
import com.tplinkra.iot.authentication.impl.RetrieveLocationRequest;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.devices.common.DeviceCondition;
import com.tplinkra.iot.devices.common.DeviceStateCondition;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.exceptions.MandatoryParameterMissingException;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.kasadevicecapability.KasaDeviceRequestSupplier;
import com.tplinkra.smartactions.SmartActionConstants;
import com.tplinkra.smartactions.SmartActionsUtils;
import com.tplinkra.smartactions.model.Action;
import com.tplinkra.smartactions.model.Condition;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.RuleCondition;
import com.tplinkra.smartactions.model.RuleSchedule;
import com.tplinkra.smartactions.model.conditions.EventCondition;
import com.tplinkra.smartactions.model.conditions.RuleConditionType;
import com.tplinkra.smartactions.model.conditions.TimeCondition;
import com.tplinkra.smartactions.model.conditions.TimeConditionRangeDescriptorType;
import com.tplinkra.smartactions.model.conditions.TimeConditionType;
import com.tplinkra.smartactions.model.execution.Execution;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class LocalSmartActionsValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOTRequest f73533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimezoneSupplier f73534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LocationSupplier f73535c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IOTRequest f73536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TimezoneSupplier f73537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LocationSupplier f73538c;

        public LocalSmartActionsValidator a() {
            LocalSmartActionsValidator localSmartActionsValidator = new LocalSmartActionsValidator();
            localSmartActionsValidator.f73533a = this.f73536a;
            localSmartActionsValidator.f73534b = this.f73537b;
            localSmartActionsValidator.f73535c = this.f73538c;
            return localSmartActionsValidator;
        }

        public Builder b(IOTRequest iOTRequest) {
            this.f73536a = iOTRequest;
            return this;
        }

        public Builder c(LocationSupplier locationSupplier) {
            this.f73538c = locationSupplier;
            return this;
        }

        public Builder d(TimezoneSupplier timezoneSupplier) {
            this.f73537b = timezoneSupplier;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder d() {
        return new Builder();
    }

    public static Integer[] e(Location location, k5.a aVar) {
        Integer num = 2300;
        Integer num2 = 200;
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(location.getTimezoneId()));
        calendar.set(2, 5);
        calendar.set(5, 10);
        int i11 = 40;
        int i12 = 40;
        while (i12 > 0) {
            Calendar calendarA = aVar.a(calendar);
            Integer numValueOf = Integer.valueOf((calendarA.get(11) * 100) + calendarA.get(12));
            if (numValueOf.intValue() < num.intValue()) {
                num = numValueOf;
            }
            if (numValueOf.intValue() > num2.intValue()) {
                num2 = numValueOf;
            }
            i12--;
            calendar.add(5, 2);
        }
        calendar.set(2, 11);
        calendar.set(5, 15);
        while (i11 > 0) {
            Calendar calendarA2 = aVar.a(calendar);
            Integer numValueOf2 = Integer.valueOf((calendarA2.get(11) * 100) + calendarA2.get(12));
            if (numValueOf2.intValue() < num.intValue()) {
                num = numValueOf2;
            }
            if (numValueOf2.intValue() > num2.intValue()) {
                num2 = numValueOf2;
            }
            i11--;
            calendar.add(5, 2);
        }
        return new Integer[]{Integer.valueOf(num.intValue() - 5), Integer.valueOf(num2.intValue() + 5)};
    }

    public static Integer[] f(Location location, k5.a aVar) {
        Integer num = 2300;
        Integer num2 = 200;
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(location.getTimezoneId()));
        calendar.set(2, 5);
        calendar.set(5, 10);
        int i11 = 40;
        int i12 = 40;
        while (i12 > 0) {
            Calendar calendarB = aVar.b(calendar);
            Integer numValueOf = Integer.valueOf((calendarB.get(11) * 100) + calendarB.get(12));
            if (numValueOf.intValue() < num.intValue()) {
                num = numValueOf;
            }
            if (numValueOf.intValue() > num2.intValue()) {
                num2 = numValueOf;
            }
            i12--;
            calendar.add(5, 2);
        }
        calendar.set(2, 11);
        calendar.set(5, 15);
        while (i11 > 0) {
            Calendar calendarB2 = aVar.b(calendar);
            Integer numValueOf2 = Integer.valueOf((calendarB2.get(11) * 100) + calendarB2.get(12));
            if (numValueOf2.intValue() < num.intValue()) {
                num = numValueOf2;
            }
            if (numValueOf2.intValue() > num2.intValue()) {
                num2 = numValueOf2;
            }
            i11--;
            calendar.add(5, 2);
        }
        return new Integer[]{Integer.valueOf(num2.intValue() + 5), Integer.valueOf(num.intValue() - 5)};
    }

    public static boolean g(List<DayOfWeek> list) {
        int i11;
        if (list == null || list.size() <= 1) {
            return false;
        }
        int[] iArr = new int[7];
        for (int i12 = 0; i12 < list.size(); i12++) {
            iArr[list.get(i12).getId() - 1] = list.get(i12).getId();
        }
        for (int i13 = 7; i13 < 14; i13++) {
            int i14 = i13 % 7;
            if (iArr[i14] != 0 && (i11 = iArr[(i13 - 1) % 7]) != 0) {
                iArr[i14] = i11;
            }
        }
        int i15 = 0;
        for (int i16 = 0; i16 < 7; i16++) {
            int i17 = iArr[i16];
            if (i17 != 0) {
                if (i15 == 0) {
                    i15 = i17;
                } else if (i15 != i17) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean h(Integer num, Location location, k5.a aVar) {
        Integer[] numArrE = e(location, aVar);
        return num.intValue() < numArrE[1].intValue() && num.intValue() > numArrE[0].intValue();
    }

    private boolean i(Integer num, Location location, k5.a aVar) {
        Integer[] numArrF = f(location, aVar);
        return num.intValue() < numArrF[0].intValue() && num.intValue() > numArrF[1].intValue();
    }

    private List<DayOfWeek> j(List<DayOfWeek> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DayOfWeek dayOfWeek : list) {
            if (dayOfWeek != null && !arrayList.contains(dayOfWeek)) {
                arrayList.add(dayOfWeek);
            }
        }
        return arrayList;
    }

    private List<String> k(List<String> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    private void l(JsonPathCondition jsonPathCondition) {
        if (jsonPathCondition == null) {
            return;
        }
        IOTUtils.b(jsonPathCondition.getPath(), "rule.condition.steps[].event.datas[].path");
        if (jsonPathCondition.type() == null) {
            throw new InvalidRequestException("rule.condition.steps[].event.datas[] is invalid. At least 1 data type is required");
        }
        ?? IsBoolean = jsonPathCondition.isBoolean();
        int i11 = IsBoolean;
        if (jsonPathCondition.isFloat()) {
            i11 = IsBoolean + 1;
        }
        int i12 = i11;
        if (jsonPathCondition.isInteger()) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (jsonPathCondition.isLong()) {
            i13 = i12 + 1;
        }
        int i14 = i13;
        if (jsonPathCondition.isString()) {
            i14 = i13 + 1;
        }
        int i15 = i14;
        if (jsonPathCondition.isDouble()) {
            i15 = i14 + 1;
        }
        if (i15 > 1) {
            throw new InvalidRequestException("rule.condition.steps[].event.datas[] is invalid. Condition cannot have more than 1 data types.");
        }
    }

    private void z(String str, Integer num) {
        IOTUtils.b(num, str);
        if (Utils.n(num, 0, 59) || Utils.n(num, 100, Integer.valueOf(BR.playVM)) || Utils.n(num, 200, 259) || Utils.n(num, 300, 359) || Utils.n(num, 400, 459) || Utils.n(num, 500, 559) || Utils.n(num, 600, 659) || Utils.n(num, 700, 759) || Utils.n(num, 800, 859) || Utils.n(num, Integer.valueOf(TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS), 959) || Utils.n(num, 1000, 1059) || Utils.n(num, 1100, 1159) || Utils.n(num, 1200, 1259) || Utils.n(num, 1300, 1359) || Utils.n(num, 1400, 1459) || Utils.n(num, Integer.valueOf(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED), 1559) || Utils.n(num, 1600, 1659) || Utils.n(num, 1700, 1759) || Utils.n(num, 1800, 1859) || Utils.n(num, 1900, 1959) || Utils.n(num, Integer.valueOf(PlaybackException.ERROR_CODE_IO_UNSPECIFIED), 2059) || Utils.n(num, 2100, 2159) || Utils.n(num, 2200, 2259) || Utils.n(num, 2300, 2359)) {
            return;
        }
        throw new InvalidRequestException("Invalid " + str);
    }

    public void m(IntegerPair integerPair) {
        IOTUtils.b(integerPair.getP1(), "IntegerPair.P1");
        IOTUtils.b(integerPair.getP2(), "IntegerPair.P2");
    }

    public void n(DeviceCondition deviceCondition) {
        if (deviceCondition == null) {
            return;
        }
        deviceCondition.setDeviceIds(k(deviceCondition.getDeviceIds()));
        deviceCondition.setDeviceAliases(k(deviceCondition.getDeviceAliases()));
        deviceCondition.setDeviceCategories(k(deviceCondition.getDeviceCategories()));
        deviceCondition.setDeviceModels(k(deviceCondition.getDeviceModels()));
        deviceCondition.setDeviceTypes(k(deviceCondition.getDeviceTypes()));
        deviceCondition.setFirmwareVersions(k(deviceCondition.getFirmwareVersions()));
        deviceCondition.setHardwareVersions(k(deviceCondition.getHardwareVersions()));
    }

    public void o(DeviceStateCondition deviceStateCondition) {
        if (deviceStateCondition == null) {
            return;
        }
        IOTUtils.b(deviceStateCondition.getDevice(), "Missing deviceStateCondition.deviceContext");
        IOTUtils.b(deviceStateCondition.getStates(), "missing deviceState list");
        IOTUtils.b(deviceStateCondition.getDevice().getDeviceId(), "Missing deviceStateCondition.deviceContext.deviceId");
        Iterator<JsonPathCondition> it = deviceStateCondition.getStates().iterator();
        while (it.hasNext()) {
            y(it.next());
        }
    }

    public void p(Action action) {
        if (Utils.n0(action)) {
            throw new InvalidRequestException("");
        }
        if (action.getExecution() == null && action.getAction() == null && action.getAfterStop() == null && action.getBeforeStart() == null) {
            throw new InvalidRequestException("Specify either execution, beforestart, afterstop or action in rule.action.steps[]");
        }
        if (Utils.m0(action.getAction())) {
            throw new InvalidRequestException("Nested Action is not supported currently");
        }
        if (Utils.m0(action.getBeforeStart())) {
            if (Utils.n0(action.getBeforeStart().getDelay())) {
                throw new InvalidRequestException("Before Start Delay is null");
            }
            if (action.getBeforeStart().getDelay().longValue() <= 0) {
                throw new InvalidRequestException("Before Start Delay should be a positive number");
            }
        }
        if (!Utils.n0(action.getAfterStop())) {
            if (Utils.n0(action.getAfterStop().getDelay())) {
                throw new InvalidRequestException("After Stop Delay is null");
            }
            if (action.getAfterStop().getDelay().longValue() <= 0) {
                throw new InvalidRequestException("After Stop Delay should be a positive number");
            }
        }
        if (Utils.n0(action.getExecution())) {
            throw new InvalidRequestException("action.steps[].execution is null");
        }
        if (action.getExecution().size() == 0) {
            throw new InvalidRequestException("action.steps[].execution[] is empty");
        }
        Iterator<Execution> it = action.getExecution().iterator();
        while (it.hasNext()) {
            x(it.next());
        }
    }

    public void q(Condition condition) {
        if (condition == null) {
            throw new MandatoryParameterMissingException("Invalid Empty Condition in rule.condition.steps[]");
        }
        if (condition.getHomeAway() == null && condition.getDevice() == null && condition.getEvent() == null && condition.getTime() == null && condition.getPlace() == null) {
            throw new MandatoryParameterMissingException("rule.condition.steps[] is empty. Available conditions are: event, device,homeAway or time");
        }
        o(condition.getDevice());
        v(condition.getEvent());
        if (condition.getTime() == null || condition.getTime().size() <= 0) {
            return;
        }
        Iterator<TimeCondition> it = condition.getTime().iterator();
        while (it.hasNext()) {
            w(it.next());
        }
    }

    public void r(Rule rule) {
        if (rule.getAlias() != null && rule.getAlias().length() > 255) {
            throw new InvalidRequestException("Alias should not be more than 255 characters");
        }
        if (rule.getDescription() != null && rule.getDescription().length() > 255) {
            throw new InvalidRequestException("Description should not be more than 255 characters");
        }
        if (rule.getTag() != null && rule.getTag().length() > 32) {
            throw new InvalidRequestException("Tag should not be more than 255 characters");
        }
        s(rule.getAction());
        RuleSchedule schedule = rule.getSchedule();
        RuleCondition condition = rule.getCondition();
        if (Utils.n0(schedule) && Utils.n0(condition)) {
            throw new MandatoryParameterMissingException("Missing Rule Condition and Rule Schedule");
        }
        if (Configuration.getConfig().getSmartActions() == null || Configuration.getConfig().getSmartActions().getSmartActionRuleConfig() == null || Configuration.getConfig().getSmartActions().getSmartActionRuleConfig().getMinScheduleIntervalInSeconds() == null) {
            u(schedule, 60L);
        } else {
            u(schedule, Configuration.getConfig().getSmartActions().getSmartActionRuleConfig().getMinScheduleIntervalInSeconds().intValue());
        }
        t(condition);
    }

    public void s(RuleAction ruleAction) {
        if (Utils.n0(ruleAction)) {
            throw new InvalidRequestException("Missing rule.action");
        }
        if (Utils.n0(ruleAction.getType())) {
            throw new InvalidRequestException("Missing valid rule.action.type. Type has to be 'seq' or 'fork'");
        }
        if (Utils.n0(ruleAction.getSteps())) {
            throw new InvalidRequestException("Missing valid rule.action.steps[] field");
        }
        if (ruleAction.getSteps().size() == 0) {
            throw new InvalidRequestException("Empty rule.action.steps[], at least one execution is required");
        }
        Iterator<Action> it = ruleAction.getSteps().iterator();
        while (it.hasNext()) {
            p(it.next());
        }
    }

    public void t(RuleCondition ruleCondition) {
        if (ruleCondition == null) {
            return;
        }
        RuleConditionType type = ruleCondition.getType();
        if (type == null || !(type.equals(RuleConditionType.all) || type.equals(RuleConditionType.any))) {
            throw new MandatoryParameterMissingException("rule.condition.type. Must be one of " + Utils.A0(SmartActionConstants.f73527a));
        }
        if (ruleCondition.getSteps() == null || ruleCondition.getSteps().size() == 0) {
            throw new MandatoryParameterMissingException("rule.condition.steps is missing");
        }
        Iterator<Condition> it = ruleCondition.getSteps().iterator();
        while (it.hasNext()) {
            q(it.next());
        }
    }

    public void u(RuleSchedule ruleSchedule, long j11) {
        if (Utils.n0(ruleSchedule)) {
            return;
        }
        if (Utils.n0(ruleSchedule.getAtSunrise()) && Utils.n0(ruleSchedule.getAtSunset()) && (Utils.n0(ruleSchedule.getCronExpr()) || ruleSchedule.getCronExpr().size() == 0)) {
            throw new InvalidRequestException("Invalid Rule Schedule. At lease provide one of them: AtSunrise, AtSunset and cron expressions");
        }
        if (Utils.m0(ruleSchedule.getCronExpr()) && ruleSchedule.getCronExpr().size() == 0) {
            throw new InvalidRequestException("An empty list of cron expression string is detected");
        }
        int iIntValue = (Configuration.getConfig().getSmartActions() == null || Configuration.getConfig().getSmartActions().getSmartActionRuleConfig() == null || Configuration.getConfig().getSmartActions().getSmartActionRuleConfig().getMaxCronExprListSize() == null) ? 3 : Configuration.getConfig().getSmartActions().getSmartActionRuleConfig().getMaxCronExprListSize().intValue();
        if (ruleSchedule.getCronExpr().size() > iIntValue) {
            throw new InvalidRequestException("Maximum number of Cron expressions allowed is " + iIntValue);
        }
        if (!Utils.m0(ruleSchedule.getCronExpr()) || ruleSchedule.getCronExpr().size() == 0) {
            return;
        }
        List<String> cronExpr = ruleSchedule.getCronExpr();
        TimezoneSupplier timezoneSupplier = this.f73534b;
        IOTRequest iOTRequest = this.f73533a;
        SmartActionsUtils.g(cronExpr, timezoneSupplier.getTimezone(iOTRequest, IOTUtils.f(iOTRequest)), j11);
    }

    public void v(EventCondition eventCondition) {
        if (eventCondition == null) {
            throw new InvalidRequestException("Missing mandatory rule.condition.steps[*].event");
        }
        eventCondition.setNames(k(eventCondition.getNames()));
        eventCondition.setTypes(k(eventCondition.getTypes()));
        n(eventCondition.getDevice());
        if (eventCondition.getNames() == null || eventCondition.getNames().size() == 0) {
            throw new InvalidRequestException("Missing rule.condition.steps[].event.name");
        }
        if (eventCondition.getTimes() != null && eventCondition.getTimes().size() != 0) {
            Iterator<TimeCondition> it = eventCondition.getTimes().iterator();
            while (it.hasNext()) {
                w(it.next());
            }
        }
        if (eventCondition.getDatas() == null || eventCondition.getDatas().size() <= 0) {
            return;
        }
        Iterator<JsonPathCondition> it2 = eventCondition.getDatas().iterator();
        while (it2.hasNext()) {
            l(it2.next());
        }
    }

    public void w(TimeCondition timeCondition) {
        if (timeCondition == null) {
            return;
        }
        IOTUtils.b(timeCondition.getDayOfWeeks(), "require at least one day of week");
        if (timeCondition.getDayOfWeeks().size() == 0) {
            throw new MandatoryParameterMissingException("empty List<DayOfWeek>");
        }
        timeCondition.setDayOfWeeks(j(timeCondition.getDayOfWeeks()));
        if (timeCondition.getSunsetSunrise() != null) {
            int i11 = timeCondition.getSunsetSunrise().getAfterSunrise() != null ? 1 : 0;
            if (timeCondition.getSunsetSunrise().getAfterSunset() != null) {
                i11++;
            }
            if (timeCondition.getSunsetSunrise().getBeforeSunrise() != null) {
                i11++;
            }
            if (timeCondition.getSunsetSunrise().getBeforeSunset() != null) {
                i11++;
            }
            if (timeCondition.getSunsetSunrise().getDuringDaylight() != null) {
                i11++;
            }
            if (timeCondition.getSunsetSunrise().getDuringNight() != null) {
                i11++;
            }
            if (i11 == 0 && timeCondition.getSunsetSunrise().getSunriseOffset() == null && timeCondition.getSunsetSunrise().getSunsetOffset() == null) {
                throw new MandatoryParameterMissingException("empty sunsetSunrise in TimeCondition");
            }
        }
        IOTUtils.b(timeCondition.getTimeConditionType(), "type in TimeCondition");
        IOTUtils.b(timeCondition.getTimeConditionRangeDescriptor(), "rangeDescriptor");
        IOTUtils.b(timeCondition.getTimeConditionRangeDescriptor().getStart(), "rangeDescriptor.start");
        IOTUtils.b(timeCondition.getTimeConditionRangeDescriptor().getEnd(), "rangeDescriptor.end");
        TimeConditionRangeDescriptorType start = timeCondition.getTimeConditionRangeDescriptor().getStart();
        TimeConditionRangeDescriptorType timeConditionRangeDescriptorType = TimeConditionRangeDescriptorType.Start;
        if (start == timeConditionRangeDescriptorType) {
            IOTUtils.b(timeCondition.getStart(), "missing timeCondition.start");
            z("timeCondition.start value invalid", timeCondition.getStart());
        } else if (timeCondition.getTimeConditionRangeDescriptor().getStart() != TimeConditionRangeDescriptorType.Sunrise && timeCondition.getTimeConditionRangeDescriptor().getStart() != TimeConditionRangeDescriptorType.Sunset) {
            throw new InvalidRequestException("Illegal rangeDescriptorType.start configuration");
        }
        TimeConditionRangeDescriptorType end = timeCondition.getTimeConditionRangeDescriptor().getEnd();
        TimeConditionRangeDescriptorType timeConditionRangeDescriptorType2 = TimeConditionRangeDescriptorType.End;
        if (end == timeConditionRangeDescriptorType2) {
            IOTUtils.b(timeCondition.getEnd(), "missing timeCondition.end");
            z("timeCondition.start value invalid", timeCondition.getEnd());
        } else if (timeCondition.getTimeConditionRangeDescriptor().getEnd() != TimeConditionRangeDescriptorType.Sunrise && timeCondition.getTimeConditionRangeDescriptor().getEnd() != TimeConditionRangeDescriptorType.Sunset) {
            throw new InvalidRequestException("Illegal rangeDescriptorType.end configuration");
        }
        if (!timeCondition.getTimeConditionType().equals(TimeConditionType.daily) && !timeCondition.getTimeConditionType().equals(TimeConditionType.range)) {
            throw new InvalidRequestException("unknown type in TimeCondition");
        }
        if (timeCondition.getTimeConditionType().equals(TimeConditionType.range)) {
            if (!g(timeCondition.getDayOfWeeks())) {
                throw new InvalidRequestException("In range timeCondition, day of week must be contiguous");
            }
            if (timeCondition.getDayOfWeeks().size() == 7) {
                throw new InvalidRequestException("If all 7 days are chosen, please specify TimeCondition type as daily");
            }
        }
        if (timeCondition.getTimeConditionRangeDescriptor().getStart() == timeConditionRangeDescriptorType && timeCondition.getTimeConditionRangeDescriptor().getEnd() == timeConditionRangeDescriptorType2) {
            return;
        }
        if (timeCondition.getTimeConditionRangeDescriptor().getStart() == timeConditionRangeDescriptorType || timeCondition.getTimeConditionRangeDescriptor().getEnd() == timeConditionRangeDescriptorType2) {
            Location location = this.f73535c.getLocation(IOTRequest.builder().withRequest(new RetrieveLocationRequest()).withAccountId(IOTUtils.f(this.f73533a)).build(), IOTUtils.f(this.f73533a));
            Double latitude = location.getLatitude();
            Double longitude = location.getLongitude();
            if (latitude == null || latitude.doubleValue() == 0.0d || longitude == null || longitude.doubleValue() == 0.0d) {
                throw new AccountException((Integer) (-99129), "Missing account Latitude/Longitude ");
            }
            if (Utils.h0(location.getTimezoneId())) {
                throw new AccountException((Integer) (-99120), "Missing account Timezone Id ");
            }
            k5.a aVar = new k5.a(new m5.a(String.valueOf(latitude), String.valueOf(longitude)), location.getTimezoneId());
            Calendar.getInstance(TimeZone.getTimeZone(location.getTimezoneId()));
            if (timeCondition.getTimeConditionRangeDescriptor().getStart() == timeConditionRangeDescriptorType) {
                if (timeCondition.getTimeConditionRangeDescriptor().getEnd() == TimeConditionRangeDescriptorType.Sunrise) {
                    if (h(timeCondition.getStart(), location, aVar)) {
                        throw new InvalidRequestException("Start time conflicts Sunrise time");
                    }
                } else if (i(timeCondition.getStart(), location, aVar)) {
                    throw new InvalidRequestException("Start time conflicts Sunset time");
                }
            }
            if (timeCondition.getTimeConditionRangeDescriptor().getEnd() == timeConditionRangeDescriptorType2) {
                if (timeCondition.getTimeConditionRangeDescriptor().getStart() == TimeConditionRangeDescriptorType.Sunrise) {
                    if (h(timeCondition.getEnd(), location, aVar)) {
                        throw new InvalidRequestException("End time conflicts Sunrise time");
                    }
                } else if (i(timeCondition.getEnd(), location, aVar)) {
                    throw new InvalidRequestException("End time conflicts Sunset time");
                }
            }
        }
    }

    public void x(Execution execution) {
        if (Utils.n0(execution)) {
            throw new InvalidRequestException("execution could not be null");
        }
        if (Utils.n0(execution.getTarget())) {
            throw new InvalidRequestException("execution.target could not be null");
        }
        if (Utils.n0(execution.getType())) {
            throw new InvalidRequestException("execution.type could not be null");
        }
        if (!execution.getType().equals("device") && !execution.getType().equals(MigrationParams.Trait.GROUP)) {
            if (execution.getType().equals("scene") || execution.getType().equals(StreamControlType.NOTIFICATION)) {
                return;
            }
            throw new InvalidRequestException(execution.getType() + " is Not supported. Choose device, scene, group or notification");
        }
        if (Utils.n0(execution.getCommand())) {
            throw new InvalidRequestException("execution.command could not be null for device and group");
        }
        com.tplinkra.devicecapability.actions.Action command = execution.getCommand();
        if (Utils.n0(command.getId())) {
            throw new InvalidRequestException("execution.command.id is missing");
        }
        if ("action.smartactions.Mirror".equals(command.getId())) {
            return;
        }
        command.setRequest(KasaDeviceRequestSupplier.l(command.getId(), command.getRequest()));
    }

    public void y(JsonPathCondition jsonPathCondition) {
        if (jsonPathCondition == null) {
            return;
        }
        IOTUtils.b(jsonPathCondition.getKey(), "Missing condition.steps[].device.states[].key");
        IOTUtils.b(jsonPathCondition.getAttribute(), "Missing condition.steps[].device.states[].attribute");
        jsonPathCondition.getBooleanNe();
        jsonPathCondition.getBooleanEq();
        jsonPathCondition.getIntegerEq();
        jsonPathCondition.getIntegerNe();
        jsonPathCondition.getIntegerLt();
        jsonPathCondition.getIntegerGt();
        jsonPathCondition.getIntegerLte();
        jsonPathCondition.getIntegerGte();
        if (jsonPathCondition.getIntegerBetween() != null) {
            m(jsonPathCondition.getIntegerBetween());
        }
        if (jsonPathCondition.getIntegerNotBetween() != null) {
            m(jsonPathCondition.getIntegerNotBetween());
        }
        if (jsonPathCondition.getIntegerIn() != null) {
            IOTUtils.b(jsonPathCondition.getIntegerIn(), "Missing condition.steps[].device.states[].IntegerIn");
        }
        if (jsonPathCondition.getIntegerNotIn() != null) {
            IOTUtils.b(jsonPathCondition.getIntegerNotIn(), "Missing condition.steps[].device.states[].IntegerNotIn");
        }
    }

    private LocalSmartActionsValidator() {
    }
}
