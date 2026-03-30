package com.tplink.libtapoiotapi.repository.child;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLogsParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLogsResult;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: LocalEventLogRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 B2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010%\u001a\u00020 ¢\u0006\u0004\b@\u0010AJ\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0016\u0010\n\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0016\u0010\r\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0016\u0010\u0012\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0002J(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f0\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u001bR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u001c\u0010,\u001a\n **\u0004\u0018\u00010)0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u001e0-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R%\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\"\u0010<\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00050\u00050-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010/R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0005058\u0006¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b>\u00109¨\u0006C"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/LocalEventLogRepository;", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "partLogs", "", "isRefresh", "Lpf0/j;", "a0", "eventLogs", "e0", "d0", "", "c0", "", "timeInMillis", "f0", "allLogs", ExifInterface.LATITUDE_SOUTH, "", "map", "X", "can", "Z", "Lze0/a;", "b", "c", "", "startId", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLogsResult;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/libtapoiotnetwork/ThingContext;", "a", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "getThingContext", "()Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "", "Ljava/lang/String;", "mDeviceRegion", "Ljava/util/TimeZone;", "kotlin.jvm.PlatformType", "Ljava/util/TimeZone;", "mDeviceTimeZone", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "U", "()Landroidx/lifecycle/MutableLiveData;", "mTriggerLogsResultLiveData", "e", "mLocalLogListLiveData", "Landroidx/lifecycle/LiveData;", "f", "Landroidx/lifecycle/LiveData;", ExifInterface.GPS_DIRECTION_TRUE, "()Landroidx/lifecycle/LiveData;", "localLogListLiveData", "g", "mCanLoadMoreLogLiveData", "h", "getCanLoadMoreLogLiveData", "canLoadMoreLogLiveData", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "i", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LocalEventLogRepository extends ThingBaseRepository {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ThingContext thingContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceRegion;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TimeZone mDeviceTimeZone;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<TriggerLogsResult> mTriggerLogsResultLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<TriggerLog>> mLocalLogListLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<TriggerLog>> localLogListLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mCanLoadMoreLogLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> canLoadMoreLogLiveData;

    /* JADX INFO: renamed from: com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocalEventLogRepository.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/LocalEventLogRepository$a;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "eventLog", "", "b", "", "timestamp", "a", "", "SUB_DEVICE_LOCAL_TRIGGER_LOG_CACHE_LIST_KEY", "Ljava/lang/String;", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TriggerLog a(long timestamp) {
            return new TriggerLog(-1, timestamp, null, null, null, null);
        }

        public final boolean b(TriggerLog eventLog) {
            return eventLog == null || eventLog.getId() == -1;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(Long.valueOf(((TriggerLog) t12).getTimestamp()), Long.valueOf(((TriggerLog) t11).getTimestamp()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalEventLogRepository(ThingContext thingContext) {
        super(thingContext);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.thingContext = thingContext;
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        String deviceRegion = ioTDevice != null ? ioTDevice.getDeviceRegion() : null;
        this.mDeviceRegion = deviceRegion;
        this.mDeviceTimeZone = deviceRegion == null ? TimeZone.getDefault() : TimeZone.getTimeZone(deviceRegion);
        this.mTriggerLogsResultLiveData = new MutableLiveData<>();
        MutableLiveData<List<TriggerLog>> mutableLiveData = new MutableLiveData<>();
        this.mLocalLogListLiveData = mutableLiveData;
        this.localLogListLiveData = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        this.mCanLoadMoreLogLiveData = mutableLiveData2;
        this.canLoadMoreLogLiveData = mutableLiveData2;
    }

    private final void S(List<TriggerLog> list) {
        Object next;
        Object next2;
        if (list.isEmpty()) {
            return;
        }
        List<TriggerLog> list2 = list;
        Iterator<T> it = list2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long timestamp = ((TriggerLog) next).getTimestamp();
                do {
                    Object next3 = it.next();
                    long timestamp2 = ((TriggerLog) next3).getTimestamp();
                    if (timestamp > timestamp2) {
                        next = next3;
                        timestamp = timestamp2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        TriggerLog triggerLog = (TriggerLog) next;
        Long lValueOf = triggerLog != null ? Long.valueOf(triggerLog.getTimestamp()) : null;
        kotlin.jvm.internal.j.e(lValueOf);
        long j11 = 1000;
        long jF0 = f0(lValueOf.longValue() * j11);
        Iterator<T> it2 = list2.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                long timestamp3 = ((TriggerLog) next2).getTimestamp();
                do {
                    Object next4 = it2.next();
                    long timestamp4 = ((TriggerLog) next4).getTimestamp();
                    if (timestamp3 < timestamp4) {
                        next2 = next4;
                        timestamp3 = timestamp4;
                    }
                } while (it2.hasNext());
            }
        } else {
            next2 = null;
        }
        TriggerLog triggerLog2 = (TriggerLog) next2;
        Long lValueOf2 = triggerLog2 != null ? Long.valueOf(triggerLog2.getTimestamp()) : null;
        kotlin.jvm.internal.j.e(lValueOf2);
        HashMap map = new HashMap();
        for (TriggerLog triggerLog3 : list2) {
            long jF02 = f0(triggerLog3.getTimestamp() * j11);
            List list3 = (List) map.get(Long.valueOf(jF02));
            if (list3 == null) {
                map.put(Long.valueOf(jF02), kotlin.collections.r.n(triggerLog3));
            } else {
                list3.add(triggerLog3);
            }
        }
        Iterator<Long> it3 = X(map).iterator();
        while (it3.hasNext()) {
            long jLongValue = it3.next().longValue();
            Iterator<TriggerLog> it4 = list.iterator();
            while (true) {
                if (it4.hasNext()) {
                    TriggerLog next5 = it4.next();
                    if (next5.getTimestamp() == jLongValue && INSTANCE.b(next5)) {
                        list.remove(next5);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (long jF03 = f0(lValueOf2.longValue() * j11); jF03 >= jF0; jF03 -= 86400000) {
            arrayList.add(Long.valueOf(jF03));
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            long jLongValue2 = ((Number) it5.next()).longValue();
            if (map.get(Long.valueOf(jLongValue2)) == null) {
                list.add(INSTANCE.a(jLongValue2 / j11));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final List<Long> X(Map<Long, ? extends List<TriggerLog>> map) {
        ArrayList arrayList = new ArrayList();
        for (List<TriggerLog> list : map.values()) {
            if (list.size() > 2) {
                Iterator<TriggerLog> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        TriggerLog next = it.next();
                        if (INSTANCE.b(next)) {
                            arrayList.add(Long.valueOf(next.getTimestamp()));
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Z(boolean z11) {
        this.mCanLoadMoreLogLiveData.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(List<TriggerLog> list, boolean z11) {
        List<TriggerLog> listQ0;
        List<TriggerLog> list2 = list;
        boolean z12 = !list2.isEmpty();
        if (z11) {
            listQ0 = CollectionsKt___CollectionsKt.q0(list2);
        } else {
            List<TriggerLog> listQ02 = CollectionsKt___CollectionsKt.q0(d0());
            listQ02.addAll(list2);
            listQ0 = listQ02;
        }
        S(listQ0);
        if (listQ0.size() > 1) {
            kotlin.collections.v.w(listQ0, new b());
        }
        c0(listQ0);
        e0(listQ0);
        this.mLocalLogListLiveData.postValue(listQ0);
        Z(z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void c0(List<TriggerLog> list) {
        List listS = SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.h(CollectionsKt___CollectionsKt.F(list), new yf0.l<TriggerLog, Integer>() { // from class: com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository$removeDuplicateAndInvalidLogsWithOrder$newList$1
            @Override // yf0.l
            public final Integer invoke(TriggerLog it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Integer.valueOf(it.getId());
            }
        }));
        list.clear();
        list.addAll(listS);
    }

    private final List<TriggerLog> d0() {
        List<TriggerLog> listC = yb0.a.c(ac0.a.h(u10.a.g().e().getCloudUserName()), "sub_local_trigger_log_cache_list", ((ThingContext) this.mThingContext).getDeviceIdMD5(), TriggerLog.class);
        if (listC == null) {
            listC = new ArrayList<>();
        }
        c0(listC);
        return listC;
    }

    private final void e0(List<TriggerLog> list) {
        yb0.a.j(ac0.a.h(u10.a.g().e().getCloudUserName()), list, "sub_local_trigger_log_cache_list", ((ThingContext) this.mThingContext).getDeviceIdMD5());
    }

    private final long f0(long timeInMillis) {
        Date date = new Date(timeInMillis);
        Calendar calendar = Calendar.getInstance(this.mDeviceTimeZone);
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public final LiveData<List<TriggerLog>> T() {
        return this.localLogListLiveData;
    }

    public final MutableLiveData<TriggerLogsResult> U() {
        return this.mTriggerLogsResultLiveData;
    }

    public final ze0.q<TriggerLogsResult> V(int startId) {
        String thingName = ((ThingContext) this.mThingContext).getThingName();
        if (thingName == null) {
            thingName = "";
        }
        ze0.q qVarPostRequest = postRequest("get_trigger_logs", new TriggerLogsParams(thingName, startId, 10), TriggerLogsResult.class);
        final yf0.l<TriggerLogsResult, pf0.j> lVar = new yf0.l<TriggerLogsResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository$getPartTriggerLogsLocally$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TriggerLogsResult triggerLogsResult) {
                invoke2(triggerLogsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TriggerLogsResult triggerLogsResult) {
                this.this$0.U().postValue(triggerLogsResult);
            }
        };
        ze0.q<TriggerLogsResult> qVarG = qVarPostRequest.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.j2
            @Override // df0.g
            public final void accept(Object obj) {
                LocalEventLogRepository.W(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getPartTriggerLogsLo…e(it)\n            }\n    }");
        return qVarG;
    }

    public final ze0.a b() {
        ze0.q<TriggerLogsResult> qVarV = V(0);
        final yf0.l<TriggerLogsResult, pf0.j> lVar = new yf0.l<TriggerLogsResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository$refreshEventLogs$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TriggerLogsResult triggerLogsResult) {
                invoke2(triggerLogsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TriggerLogsResult triggerLogsResult) {
                this.this$0.a0(triggerLogsResult.getLogs(), true);
            }
        };
        ze0.a aVarB0 = qVarV.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.i2
            @Override // df0.g
            public final void accept(Object obj) {
                LocalEventLogRepository.b0(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun refreshEventLogs(): …  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a c() {
        kotlin.sequences.g gVarF;
        kotlin.sequences.g gVarL;
        List<TriggerLog> value = this.mLocalLogListLiveData.getValue();
        TriggerLog triggerLog = null;
        Object next = null;
        triggerLog = null;
        triggerLog = null;
        if (value != null && (gVarF = CollectionsKt___CollectionsKt.F(value)) != null && (gVarL = SequencesKt___SequencesKt.l(gVarF, new yf0.l<TriggerLog, Boolean>() { // from class: com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository$loadMoreEventLogs$minStartIdLog$1
            @Override // yf0.l
            public final Boolean invoke(TriggerLog it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(it.getId() == -1);
            }
        })) != null) {
            Iterator it = gVarL.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int id2 = ((TriggerLog) next).getId();
                    do {
                        Object next2 = it.next();
                        int id3 = ((TriggerLog) next2).getId();
                        if (id2 > id3) {
                            next = next2;
                            id2 = id3;
                        }
                    } while (it.hasNext());
                }
            }
            triggerLog = (TriggerLog) next;
        }
        ze0.q<TriggerLogsResult> qVarV = V(triggerLog != null ? triggerLog.getId() : 0);
        final yf0.l<TriggerLogsResult, pf0.j> lVar = new yf0.l<TriggerLogsResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository$loadMoreEventLogs$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TriggerLogsResult triggerLogsResult) {
                invoke2(triggerLogsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TriggerLogsResult triggerLogsResult) {
                this.this$0.a0(triggerLogsResult.getLogs(), false);
            }
        };
        ze0.a aVarB0 = qVarV.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.k2
            @Override // df0.g
            public final void accept(Object obj) {
                LocalEventLogRepository.Y(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun loadMoreEventLogs():…  .ignoreElements()\n    }");
        return aVarB0;
    }
}
