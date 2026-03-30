package es;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.Rule;
import com.tplink.iot.cloud.bean.thing.result.Schedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.libbaseui.base.utils.z;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.collections.v;

/* JADX INFO: compiled from: SmartControlUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0016\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b*\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\t\u001a\u001a\u0010\f\u001a\u0004\u0018\u00010\b*\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\t\u001a\u001a\u0010\u000e\u001a\u0004\u0018\u00010\b*\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\r\u001a\u00020\b\u001a \u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0000H\u0002\u001a\u0016\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t\u001a\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u001a&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00072\u0006\u0010\u001c\u001a\u00020\u0000H\u0002\u001a \u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u0018H\u0002\u001a \u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u0018H\u0002\u001a \u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u0018H\u0002\u001a\u0012\u0010#\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002\u001a\u0012\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\tH\u0002\u001a\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010%\u001a\u00020\t\u001a\u001c\u0010)\u001a\u00020(2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010%\u001a\u00020\t¨\u0006*"}, d2 = {"", "startMin", "Ljava/util/Calendar;", "calendar", "", "b", "a", "", "Les/j;", "", "deviceRegion", "d", "f", "currentRule", "e", "rule", "", "currentState", "currentTargetTemp", "l", "timeInMinutes", "g", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "smartControlScheduleRules", "", "i", "Lcom/tplink/iot/cloud/bean/thing/result/Rule;", "rules", "dayIndex", "c", "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "scheduleList", "j", "k", "h", "n", "o", "deviceIdMD5", "m", "ruleList", "Lpf0/j;", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class k {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            Integer startMin;
            Integer startMin2;
            Rule rule = (Rule) t11;
            int iIntValue = 0;
            Integer numValueOf = Integer.valueOf((rule == null || (startMin2 = rule.getStartMin()) == null) ? 0 : startMin2.intValue());
            Rule rule2 = (Rule) t12;
            if (rule2 != null && (startMin = rule2.getStartMin()) != null) {
                iIntValue = startMin.intValue();
            }
            return rf0.b.a(numValueOf, Integer.valueOf(iIntValue));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(Integer.valueOf(((ScheduleRule) t11).getTime()), Integer.valueOf(((ScheduleRule) t12).getTime()));
        }
    }

    public static final int a(int i11, Calendar calendar) {
        kotlin.jvm.internal.j.h(calendar, "calendar");
        return (int) Math.abs(b(i11, calendar) - (calendar.getTimeInMillis() / ((long) 1000)));
    }

    public static final long b(int i11, Calendar calendar) {
        kotlin.jvm.internal.j.h(calendar, "calendar");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (i11 == 0) {
            i11 = 1440;
        }
        return (timeInMillis + (((long) (i11 * 60)) * 1000)) / ((long) 1000);
    }

    private static final List<ScheduleRule> c(List<Rule> list, int i11) {
        DesiredStates desiredStates;
        Integer targetTemp;
        DesiredStates desiredStates2;
        Integer endMin;
        Integer startMin;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        for (Rule rule : CollectionsKt___CollectionsKt.i0(list, new a())) {
            int iIntValue = (rule == null || (startMin = rule.getStartMin()) == null) ? 0 : startMin.intValue();
            int iIntValue2 = (rule == null || (endMin = rule.getEndMin()) == null) ? 0 : endMin.intValue();
            if (i12 < iIntValue) {
                arrayList.add(new ScheduleRule(i12, iIntValue - 1, true, 20, (i11 * 24 * 60) + i12));
            }
            arrayList.add(new ScheduleRule(iIntValue, iIntValue2, (rule == null || (desiredStates2 = rule.getDesiredStates()) == null) ? false : kotlin.jvm.internal.j.c(desiredStates2.getFrostProtectionOn(), Boolean.TRUE), (rule == null || (desiredStates = rule.getDesiredStates()) == null || (targetTemp = desiredStates.getTargetTemp()) == null) ? 20 : targetTemp.intValue(), (i11 * 24 * 60) + iIntValue));
            i12 = iIntValue2 + 1;
        }
        if (i12 <= 1439) {
            arrayList.add(new ScheduleRule(i12, 1439, true, 20, (i11 * 24 * 60) + i12));
        }
        return arrayList;
    }

    public static final ScheduleRule d(List<ScheduleRule> list, String deviceRegion) {
        kotlin.jvm.internal.j.h(list, "<this>");
        kotlin.jvm.internal.j.h(deviceRegion, "deviceRegion");
        Calendar calendar = Calendar.getInstance(z.d(deviceRegion));
        int i11 = calendar.get(7) - 1;
        Object obj = null;
        if (i11 < 0) {
            return null;
        }
        int i12 = (i11 * 24 * 60) + (calendar.get(11) * 60) + calendar.get(12);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ScheduleRule scheduleRule = (ScheduleRule) next;
            int time = scheduleRule.getTime();
            int endMin = (scheduleRule.getEndMin() + time) - scheduleRule.getStartMin();
            boolean z11 = false;
            if (time <= i12 && i12 <= endMin) {
                z11 = true;
            }
            if (z11) {
                obj = next;
                break;
            }
        }
        return (ScheduleRule) obj;
    }

    public static final ScheduleRule e(List<ScheduleRule> list, ScheduleRule currentRule) {
        kotlin.jvm.internal.j.h(list, "<this>");
        kotlin.jvm.internal.j.h(currentRule, "currentRule");
        if (!list.isEmpty() && list.contains(currentRule)) {
            boolean frostProtectionOn = currentRule.getFrostProtectionOn();
            int targetTemp = currentRule.getTargetTemp();
            int iIndexOf = list.indexOf(currentRule);
            int size = list.size();
            for (int i11 = iIndexOf + 1; i11 < size; i11++) {
                ScheduleRule scheduleRule = list.get(i11);
                if (l(scheduleRule, frostProtectionOn, targetTemp)) {
                    return scheduleRule;
                }
            }
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                ScheduleRule scheduleRule2 = list.get(i12);
                if (l(scheduleRule2, frostProtectionOn, targetTemp)) {
                    return scheduleRule2;
                }
            }
        }
        return null;
    }

    public static final ScheduleRule f(List<ScheduleRule> list, String deviceRegion) {
        kotlin.jvm.internal.j.h(list, "<this>");
        kotlin.jvm.internal.j.h(deviceRegion, "deviceRegion");
        Calendar calendar = Calendar.getInstance(z.d(deviceRegion));
        int i11 = calendar.get(7) - 1;
        Object obj = null;
        if (i11 < 0) {
            return null;
        }
        int i12 = (i11 * 24 * 60) + (calendar.get(11) * 60) + calendar.get(12);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ScheduleRule) next).getTime() > i12) {
                obj = next;
                break;
            }
        }
        ScheduleRule scheduleRule = (ScheduleRule) obj;
        return scheduleRule == null ? (ScheduleRule) CollectionsKt___CollectionsKt.N(list) : scheduleRule;
    }

    public static final String g(int i11, String deviceRegion) {
        kotlin.jvm.internal.j.h(deviceRegion, "deviceRegion");
        Calendar calendar = Calendar.getInstance(z.d(deviceRegion));
        calendar.set(7, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.add(12, i11);
        String str = new SimpleDateFormat("EEE HH:mm", Locale.getDefault()).format(calendar.getTime());
        kotlin.jvm.internal.j.g(str, "dateFormat.format(calendar.time)");
        return str;
    }

    private static final List<ScheduleRule> h(List<Schedule> list) {
        ArrayList arrayList = new ArrayList();
        List<Schedule> list2 = list;
        int i11 = 0;
        boolean z11 = true;
        if (list2 == null || list2.isEmpty()) {
            arrayList.add(new ScheduleRule(0, 1439, true, 20, 0));
            return arrayList;
        }
        Schedule schedule = (Schedule) CollectionsKt___CollectionsKt.N(list);
        List<Rule> ruleList = schedule != null ? schedule.getRuleList() : null;
        List<Rule> list3 = ruleList;
        if (list3 != null && !list3.isEmpty()) {
            z11 = false;
        }
        if (z11) {
            while (i11 < 7) {
                arrayList.add(new ScheduleRule(0, 1439, true, 20, i11 * 24 * 60));
                i11++;
            }
        } else {
            while (i11 < 7) {
                arrayList.addAll(c(ruleList, i11));
                i11++;
            }
        }
        return arrayList;
    }

    public static final List<ScheduleRule> i(SmartControlScheduleRules smartControlScheduleRules) {
        ArrayList arrayList = new ArrayList();
        if (smartControlScheduleRules == null) {
            return arrayList;
        }
        String scheduleMode = smartControlScheduleRules.getScheduleMode();
        if (scheduleMode != null) {
            int iHashCode = scheduleMode.hashCode();
            if (iHashCode != -66800548) {
                if (iHashCode != 281966241) {
                    if (iHashCode == 913953573 && scheduleMode.equals(SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
                        arrayList.addAll(j(smartControlScheduleRules.getScheduleList()));
                    }
                } else if (scheduleMode.equals(SmartControlScheduleInfo.MODE_EVERYDAY)) {
                    arrayList.addAll(h(smartControlScheduleRules.getScheduleList()));
                }
            } else if (scheduleMode.equals(SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
                arrayList.addAll(k(smartControlScheduleRules.getScheduleList()));
            }
        }
        if (arrayList.size() > 1) {
            v.w(arrayList, new b());
        }
        return arrayList;
    }

    private static final List<ScheduleRule> j(List<Schedule> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.r();
                }
                Schedule schedule = (Schedule) obj;
                List<Rule> ruleList = schedule != null ? schedule.getRuleList() : null;
                List<Rule> list2 = ruleList;
                if (list2 == null || list2.isEmpty()) {
                    arrayList.add(new ScheduleRule(0, 1439, true, 20, i11 * 24 * 60));
                } else {
                    arrayList.addAll(c(ruleList, i11));
                }
                i11 = i12;
            }
        }
        return arrayList;
    }

    private static final List<ScheduleRule> k(List<Schedule> list) {
        ArrayList arrayList = new ArrayList();
        List<Schedule> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            arrayList.add(new ScheduleRule(0, 1439, true, 20, 0));
            return arrayList;
        }
        Schedule schedule = (Schedule) CollectionsKt___CollectionsKt.O(list, 0);
        List<Rule> ruleList = schedule != null ? schedule.getRuleList() : null;
        List<Rule> list3 = ruleList;
        if (list3 == null || list3.isEmpty()) {
            arrayList.add(new ScheduleRule(0, 1439, true, 20, 0));
        } else {
            arrayList.addAll(c(ruleList, 0));
        }
        Schedule schedule2 = (Schedule) CollectionsKt___CollectionsKt.O(list, 1);
        List<Rule> ruleList2 = schedule2 != null ? schedule2.getRuleList() : null;
        List<Rule> list4 = ruleList2;
        if (list4 == null || list4.isEmpty()) {
            for (int i11 = 1; i11 < 6; i11++) {
                arrayList.add(new ScheduleRule(0, 1439, true, 20, i11 * 24 * 60));
            }
        } else {
            for (int i12 = 1; i12 < 6; i12++) {
                arrayList.addAll(c(ruleList2, i12));
            }
        }
        Schedule schedule3 = (Schedule) CollectionsKt___CollectionsKt.O(list, 2);
        List<Rule> ruleList3 = schedule3 != null ? schedule3.getRuleList() : null;
        List<Rule> list5 = ruleList3;
        if (list5 == null || list5.isEmpty()) {
            arrayList.add(new ScheduleRule(0, 1439, true, 20, 8640));
        } else {
            arrayList.addAll(c(ruleList3, 6));
        }
        return arrayList;
    }

    private static final boolean l(ScheduleRule scheduleRule, boolean z11, int i11) {
        return (scheduleRule.getFrostProtectionOn() == z11 && (scheduleRule.getFrostProtectionOn() || scheduleRule.getTargetTemp() == i11)) ? false : true;
    }

    public static final List<ScheduleRule> m(String deviceIdMD5) {
        List<ScheduleRule> listO;
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        String strF = r10.d.H0().f(deviceIdMD5 + "cached_schedule_rule_list", null);
        return (strF == null || (listO = o(strF)) == null) ? r.i() : listO;
    }

    private static final String n(List<ScheduleRule> list) {
        String strU = new Gson().u(list);
        kotlin.jvm.internal.j.g(strU, "Gson().toJson(this)");
        return strU;
    }

    private static final List<ScheduleRule> o(String str) {
        Object objL = new Gson().l(str, ScheduleRule[].class);
        kotlin.jvm.internal.j.g(objL, "Gson().fromJson(this, Ar…cheduleRule>::class.java)");
        return kotlin.collections.m.N((Object[]) objL);
    }

    public static final void p(List<ScheduleRule> ruleList, String deviceIdMD5) {
        kotlin.jvm.internal.j.h(ruleList, "ruleList");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        String strN = n(ruleList);
        r10.d.H0().k(deviceIdMD5 + "cached_schedule_rule_list", strN);
    }
}
