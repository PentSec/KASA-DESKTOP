package com.tplink.libtpnetwork.IoTNetwork.repository.eventlog;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.iot.cloud.bean.thing.result.ThingEventLogResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtpmediastatistics.SSLClient;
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
import kotlin.collections.r;
import kotlin.collections.v;
import kotlin.jvm.internal.j;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.t;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: ThingEventLogRepositoryImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u00014B\u001b\u0012\n\u00106\u001a\u0006\u0012\u0002\b\u000303\u0012\u0006\u00109\u001a\u000207¢\u0006\u0004\ba\u0010bJ;\u0010\u000b\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u0002J(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0014\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0017H\u0002J\u0014\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0017H\u0002J'\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\u001c2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJS\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00172\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010#\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010%\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0016\u0010)\u001a\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0016\u0010*\u001a\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u0002J\u000e\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u001cJ\b\u0010-\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020.H\u0016J\b\u00100\u001a\u00020.H\u0016J\u0010\u00101\u001a\u00020.2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u00102\u001a\u00020.H\u0016R\u0018\u00106\u001a\u0006\u0012\u0002\b\u0003038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00108R\u0016\u0010;\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010:R\u0016\u0010>\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010G\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\u00050\u00050?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010AR(\u0010M\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR \u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010J\u001a\u0004\bO\u0010LR\"\u0010R\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010AR(\u0010U\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020?8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010A\u001a\u0004\bS\u0010TR\"\u0010Z\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010:\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0016\u0010\\\u001a\u0004\u0018\u00010\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010WR\u001c\u0010`\u001a\n F*\u0004\u0018\u00010]0]8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006c"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/ThingEventLogRepositoryImpl;", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/b;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "partLogs", "", "isRefresh", "isPullDown", "", "dayInSeconds", "Lpf0/j;", "G", "(Ljava/util/List;ZZLjava/lang/Long;)V", "", "allLogs", "m", "", "map", "z", "timeInMillis", "O", "can", "F", "Lze0/q;", "J", ExifInterface.LONGITUDE_EAST, "eventLogs", "time", "", "n", "(Ljava/util/List;Ljava/lang/Long;)Ljava/lang/String;", "q", "afterTime", "beforeTime", "", "fetchSize", "filterIds", "order", "w", "(Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;)Lze0/q;", "L", "M", "K", "dirName", "N", "l", "Lze0/a;", "b", "c", "o", "g", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "a", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "mBaseDeviceContext", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "Ljava/lang/String;", "mCacheModelName", "d", "I", "mFetchSize", "Landroidx/lifecycle/MutableLiveData;", "e", "Landroidx/lifecycle/MutableLiveData;", "mEventLogListLiveData", "f", "Z", "mCanLoadMoreLog", "kotlin.jvm.PlatformType", "mCanLoadMoreLogLiveData", "Landroidx/lifecycle/LiveData;", "h", "Landroidx/lifecycle/LiveData;", "k", "()Landroidx/lifecycle/LiveData;", "eventLogListLiveData", "i", "r", "canLoadMoreLogLiveData", "j", "mDetailEventLogListLiveData", "s", "()Landroidx/lifecycle/MutableLiveData;", "detailEventLogListLiveData", "t", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "fetchType", "u", "mDeviceRegion", "Ljava/util/TimeZone;", "v", "()Ljava/util/TimeZone;", "mDeviceTimeZone", "<init>", "(Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;Lcom/tplink/libiotcloud/repository/ThingCloudRepository;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ThingEventLogRepositoryImpl implements com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPBaseDeviceContext<?> mBaseDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ThingCloudRepository mThingCloudRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mCacheModelName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mFetchSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<ThingEventLog>> mEventLogListLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mCanLoadMoreLog;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mCanLoadMoreLogLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<ThingEventLog>> eventLogListLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> canLoadMoreLogLiveData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<ThingEventLog>> mDetailEventLogListLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<ThingEventLog>> detailEventLogListLiveData;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private String fetchType;

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThingEventLogRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/ThingEventLogRepositoryImpl$a;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "eventLog", "", "b", "", "timestamp", "a", "", "DEFAULT_FETCH_SIZE", "I", "", "DEFAULT_THING_EVENT_LOG_LIST_KEY", "Ljava/lang/String;", "FETCH_TYPE_NORMAL", "FETCH_TYPE_SMART", "THING_EVENT_LOG_NO_EVENTS_ID", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final ThingEventLog a(long timestamp) {
            ThingEventLog thingEventLog = new ThingEventLog();
            thingEventLog.setEventId("ThingEventLog.NoEvents" + timestamp);
            thingEventLog.setTimestamp(timestamp);
            thingEventLog.setLogId(Integer.valueOf((int) timestamp));
            return thingEventLog;
        }

        public final boolean b(ThingEventLog eventLog) {
            if (eventLog == null) {
                return true;
            }
            String eventId = eventLog.getEventId();
            return eventId != null && t.C(eventId, "ThingEventLog.NoEvents", false, 2, null);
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
            return rf0.b.a(Long.valueOf(((ThingEventLog) t12).getTimestamp()), Long.valueOf(((ThingEventLog) t11).getTimestamp()));
        }
    }

    public ThingEventLogRepositoryImpl(TPBaseDeviceContext<?> mBaseDeviceContext, ThingCloudRepository mThingCloudRepository) {
        j.h(mBaseDeviceContext, "mBaseDeviceContext");
        j.h(mThingCloudRepository, "mThingCloudRepository");
        this.mBaseDeviceContext = mBaseDeviceContext;
        this.mThingCloudRepository = mThingCloudRepository;
        this.mCacheModelName = "default_thing_event_log_list";
        this.mFetchSize = 50;
        MutableLiveData<List<ThingEventLog>> mutableLiveData = new MutableLiveData<>();
        this.mEventLogListLiveData = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.valueOf(this.mCanLoadMoreLog));
        this.mCanLoadMoreLogLiveData = mutableLiveData2;
        this.eventLogListLiveData = mutableLiveData;
        this.canLoadMoreLogLiveData = mutableLiveData2;
        MutableLiveData<List<ThingEventLog>> mutableLiveData3 = new MutableLiveData<>();
        this.mDetailEventLogListLiveData = mutableLiveData3;
        this.detailEventLogListLiveData = mutableLiveData3;
        this.fetchType = "normal";
    }

    public static final boolean A(ThingEventLog thingEventLog) {
        return INSTANCE.b(thingEventLog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final q<List<ThingEventLog>> E() {
        List<ThingEventLog> listL = L();
        ThingEventLog thingEventLog = (ThingEventLog) CollectionsKt___CollectionsKt.W(listL);
        Long lValueOf = thingEventLog != null ? Long.valueOf(thingEventLog.getTimestamp()) : null;
        String strN = n(listL, lValueOf);
        qb0.a.q("ThingEventLog", "FilterIds: " + strN);
        return x(this, null, lValueOf, 0, strN, null, 21, null);
    }

    private final void F(boolean z11) {
        this.mCanLoadMoreLog = z11;
        this.mCanLoadMoreLogLiveData.postValue(Boolean.valueOf(z11));
    }

    private final void G(List<? extends ThingEventLog> partLogs, boolean isRefresh, boolean isPullDown, Long dayInSeconds) {
        List<ThingEventLog> listQ0;
        List<ThingEventLog> listQ02;
        ThingEventLog thingEventLog;
        ThingEventLog thingEventLog2;
        List<? extends ThingEventLog> list = partLogs;
        boolean z11 = !list.isEmpty();
        long j11 = 1000;
        long jO = O(System.currentTimeMillis()) / j11;
        long j12 = jO - ((long) 2592000);
        if (isRefresh) {
            listQ02 = CollectionsKt___CollectionsKt.q0(list);
            listQ0 = null;
        } else {
            listQ0 = CollectionsKt___CollectionsKt.q0(L());
            listQ0.addAll(list);
            listQ02 = listQ0;
        }
        if (partLogs.isEmpty()) {
            if (dayInSeconds == null) {
                Calendar calendar = Calendar.getInstance(v());
                if (!isPullDown) {
                    calendar.setTimeInMillis(((listQ0 == null || (thingEventLog = (ThingEventLog) CollectionsKt___CollectionsKt.W(listQ0)) == null) ? System.currentTimeMillis() / j11 : thingEventLog.getTimestamp()) * j11);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    long timeInMillis = calendar.getTimeInMillis() / j11;
                    long j13 = 86400;
                    while (true) {
                        timeInMillis -= j13;
                        if (timeInMillis < j12) {
                            break;
                        } else {
                            listQ02.add(INSTANCE.a(timeInMillis));
                        }
                    }
                } else {
                    calendar.setTimeInMillis(((listQ0 == null || (thingEventLog2 = (ThingEventLog) CollectionsKt___CollectionsKt.N(listQ0)) == null) ? System.currentTimeMillis() / j11 : thingEventLog2.getTimestamp()) * j11);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    long timeInMillis2 = calendar.getTimeInMillis() / j11;
                    long j14 = 86400;
                    while (true) {
                        timeInMillis2 += j14;
                        if (timeInMillis2 > jO) {
                            break;
                        } else {
                            listQ02.add(INSTANCE.a(timeInMillis2));
                        }
                    }
                }
            } else {
                for (Long lValueOf = dayInSeconds; lValueOf.longValue() >= j12; lValueOf = Long.valueOf(lValueOf.longValue() - ((long) 86400))) {
                    listQ02.add(INSTANCE.a(lValueOf.longValue()));
                }
            }
        } else if (dayInSeconds != null) {
            ThingEventLog thingEventLog3 = (ThingEventLog) CollectionsKt___CollectionsKt.N(partLogs);
            long jO2 = O((thingEventLog3 != null ? thingEventLog3.getTimestamp() : dayInSeconds.longValue()) * j11) / j11;
            long j15 = 86400;
            while (true) {
                jO2 += j15;
                if (jO2 > dayInSeconds.longValue()) {
                    break;
                } else {
                    listQ02.add(INSTANCE.a(jO2));
                }
            }
            if (partLogs.size() < this.mFetchSize) {
                ThingEventLog thingEventLog4 = (ThingEventLog) CollectionsKt___CollectionsKt.W(partLogs);
                long jO3 = O((thingEventLog4 != null ? thingEventLog4.getTimestamp() : dayInSeconds.longValue()) * j11) / j11;
                while (true) {
                    jO3 -= j15;
                    if (jO3 < j12) {
                        break;
                    } else {
                        listQ02.add(INSTANCE.a(jO3));
                    }
                }
            }
        }
        m(listQ02);
        if (listQ02.size() > 1) {
            v.w(listQ02, new b());
        }
        K(listQ02);
        M(listQ02);
        this.mEventLogListLiveData.postValue(listQ02);
        if (dayInSeconds != null) {
            dayInSeconds.longValue();
            if (isRefresh && O(dayInSeconds.longValue() * j11) == jO * j11) {
                this.mDetailEventLogListLiveData.postValue(listQ02);
            }
        }
        F(z11);
    }

    static /* synthetic */ void H(ThingEventLogRepositoryImpl thingEventLogRepositoryImpl, List list, boolean z11, boolean z12, Long l11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        if ((i11 & 8) != 0) {
            l11 = null;
        }
        thingEventLogRepositoryImpl.G(list, z11, z12, l11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final q<List<ThingEventLog>> J() {
        return x(this, null, null, 0, null, null, 31, null);
    }

    private final void K(List<ThingEventLog> list) {
        List listS = SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.h(SequencesKt___SequencesKt.l(CollectionsKt___CollectionsKt.F(list), new l<ThingEventLog, Boolean>() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl$removeDuplicateAndInvalidLogsWithOrder$newList$1
            @Override // yf0.l
            public final Boolean invoke(ThingEventLog it) {
                j.h(it, "it");
                String eventId = it.getEventId();
                return Boolean.valueOf(eventId == null || eventId.length() == 0);
            }
        }), new l<ThingEventLog, String>() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl$removeDuplicateAndInvalidLogsWithOrder$newList$2
            @Override // yf0.l
            public final String invoke(ThingEventLog it) {
                j.h(it, "it");
                return it.getEventId();
            }
        }));
        list.clear();
        list.addAll(listS);
    }

    private final List<ThingEventLog> L() {
        List<ThingEventLog> listC = yb0.a.c(ac0.a.h(u10.a.g().e().getCloudUserName()), this.mCacheModelName, this.mBaseDeviceContext.getDeviceIdMD5(), ThingEventLog.class);
        if (listC == null) {
            listC = new ArrayList<>();
        }
        K(listC);
        return listC;
    }

    private final void M(List<? extends ThingEventLog> list) {
        yb0.a.j(ac0.a.h(u10.a.g().e().getCloudUserName()), list, this.mCacheModelName, this.mBaseDeviceContext.getDeviceIdMD5());
    }

    private final long O(long timeInMillis) {
        Date date = new Date(timeInMillis);
        Calendar calendar = Calendar.getInstance(v());
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static final ThingEventLog j(long j11) {
        return INSTANCE.a(j11);
    }

    private final void m(List<ThingEventLog> list) {
        Object next;
        Object next2;
        if (list.isEmpty()) {
            return;
        }
        List<ThingEventLog> list2 = list;
        Iterator<T> it = list2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long timestamp = ((ThingEventLog) next).getTimestamp();
                do {
                    Object next3 = it.next();
                    long timestamp2 = ((ThingEventLog) next3).getTimestamp();
                    if (timestamp > timestamp2) {
                        next = next3;
                        timestamp = timestamp2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        ThingEventLog thingEventLog = (ThingEventLog) next;
        Long lValueOf = thingEventLog != null ? Long.valueOf(thingEventLog.getTimestamp()) : null;
        j.e(lValueOf);
        long j11 = 1000;
        long jO = O(lValueOf.longValue() * j11);
        Iterator<T> it2 = list2.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                long timestamp3 = ((ThingEventLog) next2).getTimestamp();
                do {
                    Object next4 = it2.next();
                    long timestamp4 = ((ThingEventLog) next4).getTimestamp();
                    if (timestamp3 < timestamp4) {
                        next2 = next4;
                        timestamp3 = timestamp4;
                    }
                } while (it2.hasNext());
            }
        } else {
            next2 = null;
        }
        ThingEventLog thingEventLog2 = (ThingEventLog) next2;
        Long lValueOf2 = thingEventLog2 != null ? Long.valueOf(thingEventLog2.getTimestamp()) : null;
        j.e(lValueOf2);
        HashMap map = new HashMap();
        for (ThingEventLog thingEventLog3 : list2) {
            long jO2 = O(thingEventLog3.getTimestamp() * j11);
            List list3 = (List) map.get(Long.valueOf(jO2));
            if (list3 == null) {
                map.put(Long.valueOf(jO2), r.n(thingEventLog3));
            } else {
                list3.add(thingEventLog3);
            }
        }
        Iterator<Long> it3 = z(map).iterator();
        while (it3.hasNext()) {
            long jLongValue = it3.next().longValue();
            Iterator<ThingEventLog> it4 = list.iterator();
            while (true) {
                if (it4.hasNext()) {
                    ThingEventLog next5 = it4.next();
                    if (next5.getTimestamp() == jLongValue && INSTANCE.b(next5)) {
                        list.remove(next5);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (long jO3 = O(lValueOf2.longValue() * j11); jO3 >= jO; jO3 -= 86400000) {
            arrayList.add(Long.valueOf(jO3));
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            long jLongValue2 = ((Number) it5.next()).longValue();
            if (map.get(Long.valueOf(jLongValue2)) == null) {
                list.add(INSTANCE.a(jLongValue2 / j11));
            }
        }
    }

    private final String n(List<? extends ThingEventLog> eventLogs, Long time) {
        if (eventLogs.isEmpty() || time == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("");
        for (int size = eventLogs.size() - 1; -1 < size && eventLogs.get(size).getTimestamp() == time.longValue(); size--) {
            if (sb2.length() > 0) {
                sb2.append(SSLClient.COMMA);
            }
            sb2.append(eventLogs.get(size).getEventId());
        }
        String string = sb2.toString();
        j.g(string, "ids.toString()");
        return string;
    }

    private final String q(List<? extends ThingEventLog> eventLogs, Long time) {
        if (eventLogs.isEmpty() || time == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("");
        int size = eventLogs.size();
        for (int i11 = 0; i11 < size && eventLogs.get(i11).getTimestamp() == time.longValue(); i11++) {
            if (sb2.length() > 0) {
                sb2.append(SSLClient.COMMA);
            }
            sb2.append(eventLogs.get(i11).getEventId());
        }
        String string = sb2.toString();
        j.g(string, "ids.toString()");
        return string;
    }

    private final String u() {
        BaseALIoTDevice ioTDevice = this.mBaseDeviceContext.getIoTDevice();
        if (ioTDevice != null) {
            return ioTDevice.getDeviceRegion();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TimeZone v() {
        return u() == null ? TimeZone.getDefault() : TimeZone.getTimeZone(u());
    }

    private final q<List<ThingEventLog>> w(Long afterTime, Long beforeTime, int fetchSize, String filterIds, String order) {
        q<ThingEventLogResult> qVarS0 = this.mThingCloudRepository.s0(this.mBaseDeviceContext.getThingUrl(), this.mBaseDeviceContext.getThingName(), afterTime, beforeTime, fetchSize, filterIds, order, getFetchType());
        final ThingEventLogRepositoryImpl$getPartEventLogsRemotely$1 thingEventLogRepositoryImpl$getPartEventLogsRemotely$1 = new l<ThingEventLogResult, List<? extends ThingEventLog>>() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl$getPartEventLogsRemotely$1
            @Override // yf0.l
            public final List<ThingEventLog> invoke(ThingEventLogResult result) {
                j.h(result, "result");
                List<ThingEventLog> events = result.getEvents();
                return events == null ? r.i() : events;
            }
        };
        q qVarI0 = qVarS0.i0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return ThingEventLogRepositoryImpl.y(thingEventLogRepositoryImpl$getPartEventLogsRemotely$1, obj);
            }
        });
        j.g(qVarI0, "mThingCloudRepository.ge…emptyList()\n            }");
        return qVarI0;
    }

    static /* synthetic */ q x(ThingEventLogRepositoryImpl thingEventLogRepositoryImpl, Long l11, Long l12, int i11, String str, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            l11 = null;
        }
        if ((i12 & 2) != 0) {
            l12 = null;
        }
        if ((i12 & 4) != 0) {
            i11 = thingEventLogRepositoryImpl.mFetchSize;
        }
        if ((i12 & 8) != 0) {
            str = null;
        }
        if ((i12 & 16) != 0) {
            str2 = "DESC";
        }
        return thingEventLogRepositoryImpl.w(l11, l12, i11, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List y(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    private final List<Long> z(Map<Long, ? extends List<ThingEventLog>> map) {
        ArrayList arrayList = new ArrayList();
        for (List<ThingEventLog> list : map.values()) {
            if (list.size() > 2) {
                Iterator<ThingEventLog> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ThingEventLog next = it.next();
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

    public final void N(String dirName) {
        j.h(dirName, "dirName");
        this.mCacheModelName = dirName;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a b() {
        q<List<ThingEventLog>> qVarJ = J();
        final l<List<? extends ThingEventLog>, pf0.j> lVar = new l<List<? extends ThingEventLog>, pf0.j>() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl$refreshEventLogs$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ThingEventLog> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ThingEventLog> it) {
                long timeInMillis = Calendar.getInstance(this.this$0.v()).getTimeInMillis() / ((long) 1000);
                ThingEventLogRepositoryImpl thingEventLogRepositoryImpl = this.this$0;
                j.g(it, "it");
                ThingEventLogRepositoryImpl.H(thingEventLogRepositoryImpl, it, true, false, Long.valueOf(timeInMillis), 4, null);
            }
        };
        ze0.a aVarB0 = qVarJ.G(new df0.g() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.c
            @Override // df0.g
            public final void accept(Object obj) {
                ThingEventLogRepositoryImpl.I(lVar, obj);
            }
        }).b0();
        j.g(aVarB0, "override fun refreshEven…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a c() {
        q<List<ThingEventLog>> qVarE = E();
        final l<List<? extends ThingEventLog>, pf0.j> lVar = new l<List<? extends ThingEventLog>, pf0.j>() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl$loadMoreEventLogs$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ThingEventLog> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ThingEventLog> it) {
                ThingEventLogRepositoryImpl thingEventLogRepositoryImpl = this.this$0;
                j.g(it, "it");
                ThingEventLogRepositoryImpl.H(thingEventLogRepositoryImpl, it, false, false, null, 12, null);
            }
        };
        ze0.a aVarB0 = qVarE.G(new df0.g() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.d
            @Override // df0.g
            public final void accept(Object obj) {
                ThingEventLogRepositoryImpl.D(lVar, obj);
            }
        }).b0();
        j.g(aVarB0, "override fun loadMoreEve…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a g() {
        List<ThingEventLog> listL = L();
        ThingEventLog thingEventLog = (ThingEventLog) CollectionsKt___CollectionsKt.N(listL);
        Long lValueOf = thingEventLog != null ? Long.valueOf(thingEventLog.getTimestamp()) : null;
        q qVarX = x(this, lValueOf, null, this.mFetchSize, q(listL, lValueOf), "ASC", 2, null);
        final l<List<? extends ThingEventLog>, pf0.j> lVar = new l<List<? extends ThingEventLog>, pf0.j>() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl$loadEventLogsLater$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ThingEventLog> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ThingEventLog> it) {
                ThingEventLogRepositoryImpl thingEventLogRepositoryImpl = this.this$0;
                j.g(it, "it");
                ThingEventLogRepositoryImpl.H(thingEventLogRepositoryImpl, it, false, true, null, 8, null);
            }
        };
        ze0.a aVarB0 = qVarX.G(new df0.g() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.g
            @Override // df0.g
            public final void accept(Object obj) {
                ThingEventLogRepositoryImpl.B(lVar, obj);
            }
        }).b0();
        j.g(aVarB0, "override fun loadEventLo…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public LiveData<List<ThingEventLog>> k() {
        return this.eventLogListLiveData;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public void l() {
        this.mEventLogListLiveData.postValue(L());
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a o(final long dayInSeconds) {
        q qVarX = x(this, null, Long.valueOf((((long) 86400) + dayInSeconds) - 1), this.mFetchSize, null, null, 25, null);
        final l<List<? extends ThingEventLog>, pf0.j> lVar = new l<List<? extends ThingEventLog>, pf0.j>() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl$loadEventLogsSpecificDay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ThingEventLog> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ThingEventLog> it) {
                ThingEventLogRepositoryImpl thingEventLogRepositoryImpl = this.this$0;
                j.g(it, "it");
                ThingEventLogRepositoryImpl.H(thingEventLogRepositoryImpl, it, true, false, Long.valueOf(dayInSeconds), 4, null);
            }
        };
        ze0.a aVarB0 = qVarX.G(new df0.g() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.e
            @Override // df0.g
            public final void accept(Object obj) {
                ThingEventLogRepositoryImpl.C(lVar, obj);
            }
        }).b0();
        j.g(aVarB0, "override fun loadEventLo…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public void p(String str) {
        j.h(str, "<set-?>");
        this.fetchType = str;
    }

    public LiveData<Boolean> r() {
        return this.canLoadMoreLogLiveData;
    }

    public MutableLiveData<List<ThingEventLog>> s() {
        return this.detailEventLogListLiveData;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public String getFetchType() {
        return this.fetchType;
    }
}
