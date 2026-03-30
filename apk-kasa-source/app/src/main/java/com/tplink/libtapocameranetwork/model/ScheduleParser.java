package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import yf0.l;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\fH\u0007J\u0018\u0010\r\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u0011\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000fH\u0007J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0007J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0007J\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0007J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0007J\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ScheduleParser;", "", "()V", "pattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "pattern2", "formatAlarmSchedule", "", "schedule", "Lcom/tplink/libtapocameranetwork/model/Schedule;", "formatIntrusionSchedule", "Lcom/tplink/libtapocameranetwork/model/IntrusionSchedule;", "formatIntrusionSchedules", "schedules", "", "formatRecordSchedule", "formatRecordSchedules", "formatTime", "hour", "", "minute", "parseIntrusionSchedule", "text", "parseIntrusionSchedules", "parseSchedule", "parseSchedules", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ScheduleParser {
    public static final ScheduleParser INSTANCE = new ScheduleParser();
    private static final Pattern pattern = Pattern.compile(".*(\\d{2})(\\d{2})-(\\d{2})(\\d{2})[,:](\\d+).*");
    private static final Pattern pattern2 = Pattern.compile(".*(\\d{2})(\\d{2})-(\\d{2})(\\d{2}).*");

    private ScheduleParser() {
    }

    public static final String formatAlarmSchedule(Schedule schedule) {
        j.h(schedule, "schedule");
        String str = String.format(Locale.US, "%02d%02d-%02d%02d,%d", Arrays.copyOf(new Object[]{Integer.valueOf(schedule.getStartHour()), Integer.valueOf(schedule.getStartMinute()), Integer.valueOf(schedule.getEndHour()), Integer.valueOf(schedule.getEndMinute()), Integer.valueOf(schedule.getType())}, 5));
        j.g(str, "format(locale, this, *args)");
        return str;
    }

    public static final String formatIntrusionSchedule(IntrusionSchedule schedule) {
        j.h(schedule, "schedule");
        String str = String.format(Locale.US, "\"%02d%02d-%02d%02d\"", Arrays.copyOf(new Object[]{Integer.valueOf(schedule.getStartHour()), Integer.valueOf(schedule.getStartMinute()), Integer.valueOf(schedule.getEndHour()), Integer.valueOf(schedule.getEndMinute())}, 4));
        j.g(str, "format(locale, this, *args)");
        return str;
    }

    public static final String formatIntrusionSchedules(List<IntrusionSchedule> schedules) {
        String strU;
        return (schedules == null || (strU = CollectionsKt___CollectionsKt.U(schedules, SSLClient.COMMA, "[", "]", 0, null, new l<IntrusionSchedule, CharSequence>() { // from class: com.tplink.libtapocameranetwork.model.ScheduleParser.formatIntrusionSchedules.1
            @Override // yf0.l
            public final CharSequence invoke(IntrusionSchedule it) {
                j.h(it, "it");
                return ScheduleParser.formatIntrusionSchedule(it);
            }
        }, 24, null)) == null) ? "[]" : strU;
    }

    public static final String formatRecordSchedule(Schedule schedule) {
        j.h(schedule, "schedule");
        String str = String.format(Locale.US, "\"%02d%02d-%02d%02d:%d\"", Arrays.copyOf(new Object[]{Integer.valueOf(schedule.getStartHour()), Integer.valueOf(schedule.getStartMinute()), Integer.valueOf(schedule.getEndHour()), Integer.valueOf(schedule.getEndMinute()), Integer.valueOf(schedule.getType())}, 5));
        j.g(str, "format(locale, this, *args)");
        return str;
    }

    public static final String formatRecordSchedules(List<Schedule> schedules) {
        String strU;
        return (schedules == null || (strU = CollectionsKt___CollectionsKt.U(schedules, SSLClient.COMMA, "[", "]", 0, null, new l<Schedule, CharSequence>() { // from class: com.tplink.libtapocameranetwork.model.ScheduleParser.formatRecordSchedules.1
            @Override // yf0.l
            public final CharSequence invoke(Schedule it) {
                j.h(it, "it");
                return ScheduleParser.formatRecordSchedule(it);
            }
        }, 24, null)) == null) ? "[]" : strU;
    }

    public static final String formatTime(int hour, int minute) {
        String str = String.format(Locale.US, "%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hour), Integer.valueOf(minute)}, 2));
        j.g(str, "format(locale, this, *args)");
        return str;
    }

    public static final IntrusionSchedule parseIntrusionSchedule(String text) {
        if (text == null) {
            return null;
        }
        Matcher matcher = pattern2.matcher(text);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        j.g(strGroup, "matcher.group(1)");
        int i11 = Integer.parseInt(strGroup);
        String strGroup2 = matcher.group(2);
        j.g(strGroup2, "matcher.group(2)");
        int i12 = Integer.parseInt(strGroup2);
        String strGroup3 = matcher.group(3);
        j.g(strGroup3, "matcher.group(3)");
        int i13 = Integer.parseInt(strGroup3);
        String strGroup4 = matcher.group(4);
        j.g(strGroup4, "matcher.group(4)");
        return new IntrusionSchedule(i11, i12, i13, Integer.parseInt(strGroup4));
    }

    public static final List<IntrusionSchedule> parseIntrusionSchedules(String text) {
        ArrayList arrayList = new ArrayList();
        if (text != null) {
            Iterator it = StringsKt__StringsKt.l0(text, new char[]{StringUtil.COMMA}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                IntrusionSchedule intrusionSchedule = parseIntrusionSchedule((String) it.next());
                if (intrusionSchedule != null) {
                    arrayList.add(intrusionSchedule);
                }
            }
        }
        return arrayList;
    }

    public static final Schedule parseSchedule(String text) {
        if (text == null) {
            return null;
        }
        Matcher matcher = pattern.matcher(text);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        j.g(strGroup, "matcher.group(1)");
        int i11 = Integer.parseInt(strGroup);
        String strGroup2 = matcher.group(2);
        j.g(strGroup2, "matcher.group(2)");
        int i12 = Integer.parseInt(strGroup2);
        String strGroup3 = matcher.group(3);
        j.g(strGroup3, "matcher.group(3)");
        int i13 = Integer.parseInt(strGroup3);
        String strGroup4 = matcher.group(4);
        j.g(strGroup4, "matcher.group(4)");
        int i14 = Integer.parseInt(strGroup4);
        String strGroup5 = matcher.group(5);
        j.g(strGroup5, "matcher.group(5)");
        return new Schedule(i11, i12, i13, i14, Integer.parseInt(strGroup5));
    }

    public static final List<Schedule> parseSchedules(String text) {
        ArrayList arrayList = new ArrayList();
        if (text != null) {
            Iterator it = StringsKt__StringsKt.l0(text, new char[]{StringUtil.COMMA}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                Schedule schedule = parseSchedule((String) it.next());
                if (schedule != null) {
                    arrayList.add(schedule);
                }
            }
        }
        return arrayList;
    }
}
