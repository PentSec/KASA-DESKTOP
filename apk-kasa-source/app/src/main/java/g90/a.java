package g90;

import com.tplink.iot.cloud.bean.thing.common.ThingEventData;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotErrorStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPromptStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotStatusType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.AtBaseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapPauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CollectDustState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.GotoChargeState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.StandbyState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.s;

/* JADX INFO: compiled from: RobotExtendMethod.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u001a$\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u001a\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0004*\u0004\u0018\u00010\tH\u0002\u001a\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004*\u0004\u0018\u00010\tH\u0002\u001a.\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00042\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004\u001a.\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00042\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00042\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004\u001a\u0012\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0004*\u00020\u0017\u001a\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0004*\u0004\u0018\u00010\tH\u0002\u001a\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b\u001a\n\u0010\u001f\u001a\u00020\u001a*\u00020\u001d¨\u0006 "}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/ThingShadowResult;", "shadowResult", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "thingModel", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotErrorStatus;", "c", "", "", "", "desired", "e", "", "a", "", "b", "errorCodeList", "errorIdList", "d", "promptCodeList", "promptIdList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPromptStatus;", "h", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventData;", "g", "f", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotStatusType;", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "device", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "i", "j", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: g90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RobotExtendMethod.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0498a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76488a;

        static {
            int[] iArr = new int[RobotStatusType.values().length];
            try {
                iArr[RobotStatusType.STATUS_TYPE_STANDBY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_SLEEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_GOTO_CHARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_CHARGING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_CHARGE_DONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_CLEANING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_COLLECTING_DUST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_BUILD_MAP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[RobotStatusType.STATUS_TYPE_BUILD_MAP_PAUSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f76488a = iArr;
        }
    }

    private static final List<Integer> a(Object obj) {
        List listL0;
        ArrayList arrayList = null;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null && (listL0 = StringsKt__StringsKt.l0(str, new char[]{'@'}, false, 0, 6, null)) != null) {
            arrayList = new ArrayList();
            Iterator it = listL0.iterator();
            while (it.hasNext()) {
                Integer numK = s.k((String) it.next());
                if (numK != null) {
                    arrayList.add(numK);
                }
            }
        }
        return arrayList;
    }

    private static final List<Long> b(Object obj) {
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                Number number = obj2 instanceof Number ? (Number) obj2 : null;
                Long lValueOf = number != null ? Long.valueOf(number.longValue()) : null;
                if (lValueOf != null) {
                    arrayList.add(lValueOf);
                }
            }
            return arrayList;
        }
        Object[] objArr = obj instanceof Object[] ? (Object[]) obj : null;
        if (objArr == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : objArr) {
            Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
            Long lValueOf2 = number2 != null ? Long.valueOf(number2.longValue()) : null;
            if (lValueOf2 != null) {
                arrayList2.add(lValueOf2);
            }
        }
        return arrayList2;
    }

    public static final List<RobotErrorStatus> c(ThingShadowResult thingShadowResult, ThingModel thingModel) {
        ThingProperty thingProperty;
        List<Integer> listA;
        ThingProperty thingProperty2;
        List<Long> listB;
        if (thingShadowResult == null || thingModel == null || (thingProperty = thingModel.getThingProperty("errorCode")) == null || (listA = a(thingShadowResult.getReportedValue(thingProperty))) == null || (thingProperty2 = thingModel.getThingProperty("errorCodeId")) == null || (listB = b(thingShadowResult.getReportedValue(thingProperty2))) == null) {
            return null;
        }
        return d(listA, listB);
    }

    public static final List<RobotErrorStatus> d(List<Integer> list, List<Long> list2) {
        if (list == null || list2 == null) {
            return null;
        }
        List<Integer> list3 = list;
        Iterator<T> it = list3.iterator();
        List<Long> list4 = list2;
        Iterator<T> it2 = list4.iterator();
        ArrayList arrayList = new ArrayList(Math.min(kotlin.collections.s.s(list3, 10), kotlin.collections.s.s(list4, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            arrayList.add(new RobotErrorStatus(((Number) next).intValue(), ((Number) it2.next()).longValue()));
        }
        return arrayList;
    }

    public static final List<RobotErrorStatus> e(Map<String, ? extends Object> map) {
        List<Integer> listA = a(map != null ? map.get("errorCode") : null);
        if (listA == null) {
            return null;
        }
        List<Long> listB = b(map != null ? map.get("errorCodeId") : null);
        if (listB == null) {
            return null;
        }
        return d(listA, listB);
    }

    private static final List<Integer> f(Object obj) {
        List listL0;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || (listL0 = StringsKt__StringsKt.l0(str, new char[]{'@'}, false, 0, 6, null)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            Integer numK = s.k((String) it.next());
            if (numK != null) {
                arrayList.add(numK);
            }
        }
        return CollectionsKt___CollectionsKt.J(arrayList);
    }

    public static final List<RobotPromptStatus> g(ThingEventData thingEventData) {
        j.h(thingEventData, "<this>");
        Map<String, Object> params = thingEventData.getParams();
        ArrayList arrayList = null;
        List<Integer> listF = f(params != null ? params.get("prompt_code") : null);
        if (listF != null) {
            List<Integer> list = listF;
            arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new RobotPromptStatus(((Number) it.next()).intValue(), System.currentTimeMillis()));
            }
        }
        return arrayList;
    }

    public static final List<RobotPromptStatus> h(List<Integer> list, List<Long> list2) {
        if (list == null || list2 == null) {
            return null;
        }
        List<Integer> list3 = list;
        Iterator<T> it = list3.iterator();
        List<Long> list4 = list2;
        Iterator<T> it2 = list4.iterator();
        ArrayList arrayList = new ArrayList(Math.min(kotlin.collections.s.s(list3, 10), kotlin.collections.s.s(list4, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            arrayList.add(new RobotPromptStatus(((Number) next).intValue(), ((Number) it2.next()).longValue()));
        }
        return arrayList;
    }

    public static final RobotState i(RobotStatusType robotStatusType, RobotBaseDeviceInfo device) {
        j.h(robotStatusType, "<this>");
        j.h(device, "device");
        switch (C0498a.f76488a[robotStatusType.ordinal()]) {
        }
        return device.getStandbyState();
    }

    public static final RobotStatusType j(RobotState robotState) {
        j.h(robotState, "<this>");
        return robotState instanceof StandbyState ? RobotStatusType.STATUS_TYPE_STANDBY : robotState instanceof PauseState ? RobotStatusType.STATUS_TYPE_PAUSED : robotState instanceof GotoChargeState ? RobotStatusType.STATUS_TYPE_GOTO_CHARGE : robotState instanceof AtBaseState ? RobotStatusType.STATUS_TYPE_CHARGING : robotState instanceof CleanState ? RobotStatusType.STATUS_TYPE_CLEANING : robotState instanceof CollectDustState ? RobotStatusType.STATUS_TYPE_COLLECTING_DUST : robotState instanceof BuildMapState ? RobotStatusType.STATUS_TYPE_BUILD_MAP : robotState instanceof BuildMapPauseState ? RobotStatusType.STATUS_TYPE_BUILD_MAP_PAUSE : RobotStatusType.STATUS_TYPE_STANDBY;
    }
}
