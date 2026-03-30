package com.tplink.iot.view.ipcamera.preview.mode;

import com.tplink.libtapocameraapi.repo.AreaIntrusionRepository;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.AlarmInfo;
import com.tplink.libtapocameranetwork.model.AlarmMode;
import com.tplink.libtapocameranetwork.model.AlarmPlanInfo;
import com.tplink.libtapocameranetwork.model.AlarmType;
import com.tplink.libtapocameranetwork.model.ArmScheduleInfo;
import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDayUtils;
import com.tplink.libtapocameranetwork.model.IntrusionDetectionRegion;
import com.tplink.libtapocameranetwork.model.IntrusionSchedule;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import com.tplink.libtapocameranetwork.model.MotionDetectRegion;
import com.tplink.libtapocameranetwork.model.MsgPushInfo;
import com.tplink.libtapocameranetwork.model.MsgPushPlanInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplink.libtapocameranetwork.model.SetMsgAlarmInfo;
import com.tplink.libtpmediaother.database.model.e;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n20.d;

/* JADX INFO: compiled from: HomeAwayDataUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static MotionDetectRegion a(n20.e eVar) {
        return new MotionDetectRegion(eVar.c(), eVar.d(), eVar.b(), eVar.a());
    }

    public static HashMap<String, List<IntrusionDetectionRegion>> b(List<e.C0418e> list) {
        return AreaIntrusionRepository.INSTANCE.a(c(list));
    }

    public static List<d.a> c(List<e.C0418e> list) {
        ArrayList arrayList = new ArrayList();
        for (e.C0418e c0418e : list) {
            d.a aVar = new d.a();
            aVar.e(c0418e.c());
            aVar.f(c0418e.d());
            aVar.g(c0418e.e());
            aVar.h(c0418e.f());
            arrayList.add(aVar);
        }
        return arrayList;
    }

    public static ArrayList<AlarmType> d(List<e.a> list) {
        ArrayList<AlarmType> arrayList = new ArrayList<>();
        for (e.a aVar : list) {
            arrayList.add(new AlarmType(aVar.d(), aVar.c()));
        }
        return arrayList;
    }

    public static List<LineCrossingDetectionRegion> e(List<e.c> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<e.c> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        return arrayList;
    }

    public static HashMap<String, List<LineCrossingDetectionRegion>> f(List<e.c> list) {
        HashMap<String, List<LineCrossingDetectionRegion>> map = new HashMap<>();
        map.put("region_info", e(list));
        return map;
    }

    public static List<e.d> g(List<PushEventItem> list) {
        ArrayList arrayList = new ArrayList();
        for (PushEventItem pushEventItem : list) {
            arrayList.add(new e.d(pushEventItem.getName(), pushEventItem.getEnabled()));
        }
        return arrayList;
    }

    public static ArrayList<e.a> h(ArrayList<AlarmType> arrayList) {
        ArrayList<e.a> arrayList2 = new ArrayList<>();
        for (AlarmType alarmType : arrayList) {
            e.a aVar = new e.a();
            aVar.e(alarmType.getEnabled());
            aVar.f(alarmType.getName());
            arrayList2.add(aVar);
        }
        return arrayList2;
    }

    public static List<n20.e> i(List<e.C0418e> list) {
        ArrayList arrayList = new ArrayList();
        for (e.C0418e c0418e : list) {
            n20.e eVar = new n20.e();
            eVar.e(c0418e.c());
            eVar.f(c0418e.d());
            eVar.g(c0418e.e());
            eVar.h(c0418e.f());
            arrayList.add(eVar);
        }
        return arrayList;
    }

    public static List<PushEventItem> j(List<e.d> list) {
        ArrayList arrayList = new ArrayList();
        for (e.d dVar : list) {
            arrayList.add(new PushEventItem(dVar.d(), dVar.c()));
        }
        return arrayList;
    }

    public static AlarmInfo k(boolean z11, boolean z12, boolean z13, String str) {
        ArrayList arrayList = new ArrayList();
        if (z13) {
            arrayList.add(AlarmMode.LIGHT.getRaw());
        }
        if (z12) {
            arrayList.add(AlarmMode.SOUND.getRaw());
        }
        return new AlarmInfo(str, OptionSwitch.fromBoolean(z11).getRaw(), "0", arrayList);
    }

    public static SetMsgAlarmInfo l(boolean z11, boolean z12, boolean z13, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (z13) {
            arrayList.add(AlarmMode.LIGHT.getRaw());
        }
        if (z12) {
            arrayList.add(AlarmMode.SOUND.getRaw());
        }
        return new SetMsgAlarmInfo(OptionSwitch.fromBoolean(z11).getRaw(), str, arrayList, "0", null, null, str2, str3);
    }

    public static AlarmPlanInfo m(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        return new AlarmPlanInfo(OptionSwitch.fromBoolean(z11).getRaw(), ScheduleParser.formatAlarmSchedule(new n20.b(i11, i12, i13, i14, BitwiseWeekDayUtils.daysFromRawSet(i15)).b()));
    }

    public static ArmScheduleInfo n(e.b bVar) {
        Map<DayOfWeek, List<IntrusionSchedule>> mapT = t(bVar);
        return new ArmScheduleInfo(ScheduleParser.formatIntrusionSchedules(mapT.get(DayOfWeek.MONDAY)), ScheduleParser.formatIntrusionSchedules(mapT.get(DayOfWeek.TUESDAY)), ScheduleParser.formatIntrusionSchedules(mapT.get(DayOfWeek.WEDNESDAY)), ScheduleParser.formatIntrusionSchedules(mapT.get(DayOfWeek.THURSDAY)), ScheduleParser.formatIntrusionSchedules(mapT.get(DayOfWeek.FRIDAY)), ScheduleParser.formatIntrusionSchedules(mapT.get(DayOfWeek.SATURDAY)), ScheduleParser.formatIntrusionSchedules(mapT.get(DayOfWeek.SUNDAY)));
    }

    public static BatCamAlarmConfig o(boolean z11, boolean z12, boolean z13, String str, String str2, String str3, int i11) {
        ArrayList arrayList = new ArrayList();
        if (z13) {
            arrayList.add("light");
        }
        if (z12) {
            arrayList.add(AbstractSiren.MODULE);
        }
        if ("0".equals(str)) {
            str = "Siren";
        }
        return new BatCamAlarmConfig(OptionSwitch.fromBoolean(z11).getRaw(), arrayList, str, str2, str3, Integer.valueOf(i11));
    }

    public static BatCamAlarmPlan p(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        return new BatCamAlarmPlan(OptionSwitch.fromBoolean(z11).getRaw(), ScheduleParser.formatAlarmSchedule(new n20.b(i11, i12, i13, i14, BitwiseWeekDayUtils.daysFromRawSet(i15)).b()));
    }

    public static List<MotionDetectRegion> q(List<n20.e> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<n20.e> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public static MsgPushInfo r(boolean z11, boolean z12) {
        return new MsgPushInfo(OptionSwitch.fromBoolean(z11).getRaw(), OptionSwitch.fromBoolean(z12).getRaw());
    }

    public static MsgPushPlanInfo s(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        return new MsgPushPlanInfo(OptionSwitch.fromBoolean(z11).getRaw(), ScheduleParser.formatAlarmSchedule(new Schedule(i11, i12, i13, i14, i15)));
    }

    public static Map<DayOfWeek, List<IntrusionSchedule>> t(e.b bVar) {
        EnumMap enumMap = new EnumMap(DayOfWeek.class);
        enumMap.put(DayOfWeek.SUNDAY, ScheduleParser.parseIntrusionSchedules(bVar.f()));
        enumMap.put(DayOfWeek.MONDAY, ScheduleParser.parseIntrusionSchedules(bVar.d()));
        enumMap.put(DayOfWeek.TUESDAY, ScheduleParser.parseIntrusionSchedules(bVar.h()));
        enumMap.put(DayOfWeek.WEDNESDAY, ScheduleParser.parseIntrusionSchedules(bVar.i()));
        enumMap.put(DayOfWeek.THURSDAY, ScheduleParser.parseIntrusionSchedules(bVar.g()));
        enumMap.put(DayOfWeek.FRIDAY, ScheduleParser.parseIntrusionSchedules(bVar.c()));
        enumMap.put(DayOfWeek.SATURDAY, ScheduleParser.parseIntrusionSchedules(bVar.e()));
        return enumMap;
    }

    public static String u(int i11) {
        return i11 == 0 ? "low" : i11 == 50 ? "medium" : i11 == 100 ? "high" : "low";
    }
}
