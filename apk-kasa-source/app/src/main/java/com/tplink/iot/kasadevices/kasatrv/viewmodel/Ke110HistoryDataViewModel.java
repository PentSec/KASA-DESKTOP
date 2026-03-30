package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.work.PeriodicWorkRequest;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataResult;
import com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.DayHistoryData;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.KE110HistoryData;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.MonthOrYearItem;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TempHmdtItem;
import es.DayHistoryDataLocal;
import es.MonthOrYearItemLocal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: Ke110HistoryDataViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 W2\u00020\u0001:\u0001XB\u0017\u0012\u0006\u0010R\u001a\u00020Q\u0012\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0019H\u0002J \u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0006\u0010!\u001a\u00020\u0004J\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#J\u000e\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0019J\u0006\u0010)\u001a\u00020\u0004J\u0006\u0010*\u001a\u00020'R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0016018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u0016018\u0006¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b6\u00107R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00103R#\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n0;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00103R#\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n0;8\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020F018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00103R\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020F0;8\u0006¢\u0006\f\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010?R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020#018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u00103R\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020#0;8\u0006¢\u0006\f\n\u0004\bN\u0010=\u001a\u0004\bO\u0010?¨\u0006Y"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "Lcom/tplink/iot/devices/ths/viewmodel/THSHistoryDataViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/KE110HistoryData;", "data", "Lpf0/j;", "U", "", "timestamp", "m0", "j0", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/MonthOrYearItem;", "originalYearData", "responseTimestamp", "Les/h;", "n0", "originalMonthData", "l0", "item", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TempHmdtItem;", "tempHmdtList", "Les/b;", "k0", "zeroClockTime", "", ExifInterface.GPS_DIRECTION_TRUE, "result", "count", ExifInterface.LONGITUDE_WEST, "Ljava/util/TimeZone;", "deviceTimeZone", "h0", "o0", "p0", "Ljava/util/Calendar;", "calendar", "q0", FirebaseAnalytics.Param.INDEX, "Lze0/a;", "Z", "i0", "b0", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "o", "Lbg0/d;", "d0", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Landroidx/lifecycle/MutableLiveData;", "p", "Landroidx/lifecycle/MutableLiveData;", "_dayHistoryDataLiveData", "q", "Y", "()Landroidx/lifecycle/MutableLiveData;", "dayHistoryDataLiveData", "r", "_monthHistoryDataLiveData", "Landroidx/lifecycle/LiveData;", "s", "Landroidx/lifecycle/LiveData;", "e0", "()Landroidx/lifecycle/LiveData;", "monthHistoryDataLiveData", "v", "_yearHistoryDataLiveData", "w", "g0", "yearHistoryDataLiveData", "", "x", "_noHistoryDataLiveData", "y", "f0", "noHistoryDataLiveData", "z", "_currentCalendarLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "X", "currentCalendarLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "B", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class Ke110HistoryDataViewModel extends THSHistoryDataViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<Calendar> currentCalendarLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTRVRepository;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DayHistoryDataLocal> _dayHistoryDataLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DayHistoryDataLocal> dayHistoryDataLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<MonthOrYearItemLocal>> _monthHistoryDataLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<MonthOrYearItemLocal>> monthHistoryDataLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<MonthOrYearItemLocal>> _yearHistoryDataLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<MonthOrYearItemLocal>> yearHistoryDataLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> _noHistoryDataLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> noHistoryDataLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Calendar> _currentCalendarLiveData;
    static final /* synthetic */ fg0.j<Object>[] H = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(Ke110HistoryDataViewModel.class, "mTRVRepository", "getMTRVRepository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0))};

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, TRVRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TRVRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.TRVRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, TRVRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TRVRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke110HistoryDataViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mTRVRepository = new b(iotDeviceContext);
        MutableLiveData<DayHistoryDataLocal> mutableLiveData = new MutableLiveData<>();
        this._dayHistoryDataLiveData = mutableLiveData;
        this.dayHistoryDataLiveData = mutableLiveData;
        MutableLiveData<List<MonthOrYearItemLocal>> mutableLiveData2 = new MutableLiveData<>();
        this._monthHistoryDataLiveData = mutableLiveData2;
        this.monthHistoryDataLiveData = mutableLiveData2;
        MutableLiveData<List<MonthOrYearItemLocal>> mutableLiveData3 = new MutableLiveData<>();
        this._yearHistoryDataLiveData = mutableLiveData3;
        this.yearHistoryDataLiveData = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this._noHistoryDataLiveData = mutableLiveData4;
        this.noHistoryDataLiveData = mutableLiveData4;
        MutableLiveData<Calendar> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(getDeviceRegion())));
        this._currentCalendarLiveData = mutableLiveData5;
        this.currentCalendarLiveData = mutableLiveData5;
    }

    private final int T(long timestamp, long zeroClockTime) {
        return (int) ((timestamp - zeroClockTime) / PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(KE110HistoryData kE110HistoryData) {
        if (kE110HistoryData.getMonthHistoryData() == null && kE110HistoryData.getYearHistoryData() == null) {
            DayHistoryData dayHistoryData = (DayHistoryData) CollectionsKt___CollectionsKt.O(kE110HistoryData.getDay(), 0);
            List<TempHmdtItem> tempHmdtList = dayHistoryData != null ? dayHistoryData.getTempHmdtList() : null;
            if (tempHmdtList == null || tempHmdtList.isEmpty()) {
                this._noHistoryDataLiveData.postValue(Boolean.TRUE);
                return;
            }
        }
        this._noHistoryDataLiveData.postValue(Boolean.FALSE);
    }

    private final MonthOrYearItemLocal V(MonthOrYearItem item, long timestamp) {
        return new MonthOrYearItemLocal((((float) item.getTempMax()) > (-1000.0f) ? 1 : (((float) item.getTempMax()) == (-1000.0f) ? 0 : -1)) == 0 ? -1000.0f : item.getTempMax() / 10.0f, (((float) item.getTempMin()) > (-1000.0f) ? 1 : (((float) item.getTempMin()) == (-1000.0f) ? 0 : -1)) == 0 ? -1000.0f : item.getTempMin() / 10.0f, item.getHmdtMax(), item.getHmdtMin(), item.getHeatingSum(), timestamp, (((float) item.getTempMaxException()) > (-1000.0f) ? 1 : (((float) item.getTempMaxException()) == (-1000.0f) ? 0 : -1)) == 0 ? -1000.0f : item.getTempMaxException() / 10.0f, ((float) item.getTempMinException()) == -1000.0f ? -1000.0f : item.getTempMinException() / 10.0f, item.getHmdtMaxException(), item.getHmdtMinException());
    }

    private final void W(DayHistoryDataLocal dayHistoryDataLocal, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            dayHistoryDataLocal.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TRVRepository d0() {
        return (TRVRepository) this.mTRVRepository.getValue(this, H[0]);
    }

    private final void h0(DayHistoryDataLocal dayHistoryDataLocal, long j11, TimeZone timeZone) {
        long j12 = j11 * ((long) 1000);
        boolean zE = com.tplink.libbaseui.base.utils.b0.e(new Timestamp(j12));
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j12);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (zE) {
            W(dayHistoryDataLocal, eg0.g.b(T(Calendar.getInstance(timeZone).getTimeInMillis(), timeInMillis), 0) + 1);
        } else {
            W(dayHistoryDataLocal, 97);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(KE110HistoryData kE110HistoryData, long j11) {
        pf0.j jVar;
        List<TempHmdtItem> tempHmdtList;
        DayHistoryData dayHistoryData = (DayHistoryData) CollectionsKt___CollectionsKt.O(kE110HistoryData.getDay(), 0);
        if (dayHistoryData == null || (tempHmdtList = dayHistoryData.getTempHmdtList()) == null) {
            jVar = null;
        } else {
            this._dayHistoryDataLiveData.postValue(k0(tempHmdtList, j11));
            jVar = pf0.j.f86523a;
        }
        if (jVar == null) {
            i0();
        }
        this._monthHistoryDataLiveData.postValue(l0(kE110HistoryData.getMonthHistoryData(), j11));
        this._yearHistoryDataLiveData.postValue(n0(kE110HistoryData.getYearHistoryData(), j11));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final es.DayHistoryDataLocal k0(java.util.List<com.tplink.libtpnetwork.IoTNetwork.bean.trv.TempHmdtItem> r27, long r28) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110HistoryDataViewModel.k0(java.util.List, long):es.b");
    }

    private final List<MonthOrYearItemLocal> l0(List<MonthOrYearItem> originalMonthData, long responseTimestamp) {
        MonthOrYearItemLocal monthOrYearItemLocal;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Calendar calendar = Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(getDeviceRegion()));
        if (originalMonthData != null) {
            for (MonthOrYearItem monthOrYearItem : originalMonthData) {
                long j11 = 1000;
                calendar.setTimeInMillis(monthOrYearItem.getTimestamp() * j11);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                map.put(Long.valueOf(calendar.getTimeInMillis() / j11), monthOrYearItem);
            }
        }
        long j12 = 1000;
        calendar.setTimeInMillis(responseTimestamp * j12);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis = calendar.getTimeInMillis() / j12;
        for (int i11 = 30; -1 < i11; i11--) {
            long j13 = timeInMillis - (((long) i11) * 86400);
            MonthOrYearItem monthOrYearItem2 = (MonthOrYearItem) map.get(Long.valueOf(j13));
            if (monthOrYearItem2 == null || (monthOrYearItemLocal = V(monthOrYearItem2, j13)) == null) {
                monthOrYearItemLocal = new MonthOrYearItemLocal(0.0f, 0.0f, 0, 0, 0, j13, 0.0f, 0.0f, 0, 0, 991, null);
            }
            arrayList.add(monthOrYearItemLocal);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(KE110HistoryData kE110HistoryData, long j11) {
        List<TempHmdtItem> tempHmdtList;
        DayHistoryData dayHistoryData = (DayHistoryData) CollectionsKt___CollectionsKt.O(kE110HistoryData.getDay(), 0);
        if (dayHistoryData == null || (tempHmdtList = dayHistoryData.getTempHmdtList()) == null) {
            return;
        }
        this._dayHistoryDataLiveData.postValue(k0(tempHmdtList, j11));
    }

    private final List<MonthOrYearItemLocal> n0(List<MonthOrYearItem> originalYearData, long responseTimestamp) {
        MonthOrYearItemLocal monthOrYearItemLocal;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Calendar calendar = Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(getDeviceRegion()));
        if (originalYearData != null) {
            for (MonthOrYearItem monthOrYearItem : originalYearData) {
                long j11 = 1000;
                calendar.setTimeInMillis(monthOrYearItem.getTimestamp() * j11);
                calendar.set(5, 1);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                map.put(Long.valueOf(calendar.getTimeInMillis() / j11), monthOrYearItem);
            }
        }
        long j12 = 1000;
        calendar.setTimeInMillis(responseTimestamp * j12);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        for (int i11 = 11; -1 < i11; i11--) {
            Object objClone = calendar.clone();
            kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
            Calendar calendar2 = (Calendar) objClone;
            calendar2.add(2, -i11);
            long timeInMillis = calendar2.getTimeInMillis() / j12;
            MonthOrYearItem monthOrYearItem2 = (MonthOrYearItem) map.get(Long.valueOf(timeInMillis));
            if (monthOrYearItem2 == null || (monthOrYearItemLocal = V(monthOrYearItem2, timeInMillis)) == null) {
                monthOrYearItemLocal = new MonthOrYearItemLocal(0.0f, 0.0f, 0, 0, 0, timeInMillis, 0.0f, 0.0f, 0, 0, 991, null);
            }
            arrayList.add(monthOrYearItemLocal);
        }
        return arrayList;
    }

    public final LiveData<Calendar> X() {
        return this.currentCalendarLiveData;
    }

    public final MutableLiveData<DayHistoryDataLocal> Y() {
        return this.dayHistoryDataLiveData;
    }

    public final ze0.a Z(int index) {
        ze0.q<ThingHistoryDataResult> qVarQ6 = d0().Q6(index);
        final yf0.l<ThingHistoryDataResult, pf0.j> lVar = new yf0.l<ThingHistoryDataResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110HistoryDataViewModel$getDayReport$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingHistoryDataResult thingHistoryDataResult) {
                invoke2(thingHistoryDataResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingHistoryDataResult thingHistoryDataResult) {
                KE110HistoryData data = (KE110HistoryData) new Gson().g(thingHistoryDataResult.getData(), KE110HistoryData.class);
                Ke110HistoryDataViewModel ke110HistoryDataViewModel = this.this$0;
                kotlin.jvm.internal.j.g(data, "data");
                ke110HistoryDataViewModel.m0(data, thingHistoryDataResult.getTimestamp());
            }
        };
        ze0.a aVarB0 = qVarQ6.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.m0
            @Override // df0.g
            public final void accept(Object obj) {
                Ke110HistoryDataViewModel.a0(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getDayReport(index: …  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a b0() {
        ze0.q<ThingHistoryDataResult> qVarA6 = d0().A6();
        final yf0.l<ThingHistoryDataResult, pf0.j> lVar = new yf0.l<ThingHistoryDataResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110HistoryDataViewModel$getHistoryData$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingHistoryDataResult thingHistoryDataResult) {
                invoke2(thingHistoryDataResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingHistoryDataResult thingHistoryDataResult) {
                KE110HistoryData data = (KE110HistoryData) new Gson().g(thingHistoryDataResult.getData(), KE110HistoryData.class);
                Ke110HistoryDataViewModel ke110HistoryDataViewModel = this.this$0;
                kotlin.jvm.internal.j.g(data, "data");
                ke110HistoryDataViewModel.U(data);
                this.this$0.j0(data, thingHistoryDataResult.getTimestamp());
            }
        };
        ze0.a aVarB0 = qVarA6.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.l0
            @Override // df0.g
            public final void accept(Object obj) {
                Ke110HistoryDataViewModel.c0(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getHistoryData(): Co…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<List<MonthOrYearItemLocal>> e0() {
        return this.monthHistoryDataLiveData;
    }

    public final LiveData<Boolean> f0() {
        return this.noHistoryDataLiveData;
    }

    public final LiveData<List<MonthOrYearItemLocal>> g0() {
        return this.yearHistoryDataLiveData;
    }

    public final void i0() {
        this._dayHistoryDataLiveData.postValue(k0(kotlin.collections.r.i(), System.currentTimeMillis() / ((long) 1000)));
    }

    public final void o0() {
        Calendar value = this._currentCalendarLiveData.getValue();
        if (value != null) {
            Object objClone = value.clone();
            kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
            Calendar calendar = (Calendar) objClone;
            calendar.add(5, 1);
            this._currentCalendarLiveData.setValue(calendar);
        }
    }

    public final void p0() {
        Calendar value = this._currentCalendarLiveData.getValue();
        if (value != null) {
            Object objClone = value.clone();
            kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
            Calendar calendar = (Calendar) objClone;
            calendar.add(5, -1);
            this._currentCalendarLiveData.setValue(calendar);
        }
    }

    public final void q0(Calendar calendar) {
        kotlin.jvm.internal.j.h(calendar, "calendar");
        this._currentCalendarLiveData.setValue(calendar);
    }
}
