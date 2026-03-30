package com.tplink.iot.dailysummary.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.dailysummary.network.bean.common.DeleteSummaryInfo;
import com.tplink.iot.dailysummary.network.bean.params.DeleteSummaryParams;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import eq.SummaryItem;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: DailySummaryViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ \u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\rJ\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001b\u001a\u00020\u0006R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0'8\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R-\u00102\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040'8\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0006¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0006¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b7\u0010+R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0006¢\u0006\f\n\u0004\b9\u0010)\u001a\u0004\b:\u0010+R)\u0010@\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010\b0\b0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010+¨\u0006G"}, d2 = {"Lcom/tplink/iot/dailysummary/viewmodel/DailySummaryViewModel;", "Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryListViewModel;", "Ljava/util/ArrayList;", "Leq/a;", "Lkotlin/collections/ArrayList;", "summaryItemList", "Lpf0/j;", "q2", "", "date", "", "S1", "R1", "Landroidx/lifecycle/MutableLiveData;", "a2", "c2", "i2", "j2", "show", "o2", CurrentSmartMode.AUTO_MODE, "P1", "newNotify", "Q1", "", "position", "T1", "m2", "Ljava/util/Calendar;", "H", "Ljava/util/Calendar;", "mYesterdayCalendar", "I", "mThreeDayBeforeCalendar", "L", "Landroidx/lifecycle/MutableLiveData;", "mShowSummarySetting", "M", "mSummarySettingChanged", "Landroidx/lifecycle/LiveData;", "P", "Landroidx/lifecycle/LiveData;", "d2", "()Landroidx/lifecycle/LiveData;", "yesterdaySummary", "Q", "e2", "yesterdaySummaryDateStr", ExifInterface.LONGITUDE_WEST, "b2", "summaryAdapterList", "X", "X1", "hasSummaryAdapterList", "Y", "Z1", "hasYesterdaySummary", "Z", "Y1", "hasViewAll", "kotlin.jvm.PlatformType", "p0", "Lpf0/f;", "getSummaryCreateTipsLiveData", "summaryCreateTipsLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DailySummaryViewModel extends BaseSummaryListViewModel {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private Calendar mYesterdayCalendar;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Calendar mThreeDayBeforeCalendar;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mShowSummarySetting;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mSummarySettingChanged;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final LiveData<SummaryItem> yesterdaySummary;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<String> yesterdaySummaryDateStr;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<ArrayList<SummaryItem>> summaryAdapterList;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<Boolean> hasSummaryAdapterList;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<Boolean> hasYesterdaySummary;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<Boolean> hasViewAll;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final pf0.f summaryCreateTipsLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailySummaryViewModel(final Application application, ALCameraDevice cameraDevice) {
        super(application, cameraDevice);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        this.mShowSummarySetting = new MutableLiveData<>();
        this.mSummarySettingChanged = new MutableLiveData<>();
        LiveData<SummaryItem> map = Transformations.map(K0(), new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.f0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DailySummaryViewModel.r2((ArrayList) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mSummaryList) {\n    …    it[0]\n        }\n    }");
        this.yesterdaySummary = map;
        LiveData<String> map2 = Transformations.map(K0(), new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.g0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DailySummaryViewModel.s2(this.f25299a, application, (ArrayList) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(mSummaryList) {\n    …        }\n        }\n    }");
        this.yesterdaySummaryDateStr = map2;
        LiveData<ArrayList<SummaryItem>> map3 = Transformations.map(K0(), new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.h0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DailySummaryViewModel.p2(this.f25303a, (ArrayList) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(mSummaryList) {\n    …rd(it)\n        list\n    }");
        this.summaryAdapterList = map3;
        LiveData<Boolean> map4 = Transformations.map(map3, new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.i0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DailySummaryViewModel.f2((ArrayList) obj);
            }
        });
        kotlin.jvm.internal.j.g(map4, "map(summaryAdapterList) …        it.size > 0\n    }");
        this.hasSummaryAdapterList = map4;
        LiveData<Boolean> map5 = Transformations.map(K0(), new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.j0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DailySummaryViewModel.h2((ArrayList) obj);
            }
        });
        kotlin.jvm.internal.j.g(map5, "map(mSummaryList) {\n        it.size > 0\n    }");
        this.hasYesterdaySummary = map5;
        LiveData<Boolean> map6 = Transformations.map(K0(), new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.k0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DailySummaryViewModel.g2((ArrayList) obj);
            }
        });
        kotlin.jvm.internal.j.g(map6, "map(mSummaryList) {\n    …LY_SUMMARY_SHOW_NUM\n    }");
        this.hasViewAll = map6;
        this.summaryCreateTipsLiveData = kotlin.b.b(new DailySummaryViewModel$summaryCreateTipsLiveData$2(this, application));
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone(TimeZone.getDefault().getID()));
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(5, -1);
        kotlin.jvm.internal.j.g(calendar, "getInstance().apply {\n  …Y_OF_MONTH, -1)\n        }");
        this.mYesterdayCalendar = calendar;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(TimeZone.getTimeZone(TimeZone.getDefault().getID()));
        calendar2.setTimeInMillis(System.currentTimeMillis());
        calendar2.add(5, -3);
        kotlin.jvm.internal.j.g(calendar2, "getInstance().apply {\n  …Y_OF_MONTH, -3)\n        }");
        this.mThreeDayBeforeCalendar = calendar2;
    }

    private final boolean R1() {
        eq.c value;
        eq.c value2 = E0().getValue();
        if (value2 == null || (value = F0().getValue()) == null) {
            return false;
        }
        return (value2.getMNotify() == value.getMNotify() && value2.getMAutoCreate() == value.getMAutoCreate() && value2.getMRotationAll() == value.getMRotationAll()) ? false : true;
    }

    private final boolean S1(String date) {
        com.tplink.libbaseui.base.widget.calendar.a aVarA = com.tplink.iot.dailysummary.util.a.a(date);
        return aVarA.e() == this.mYesterdayCalendar.get(1) && aVarA.d() == this.mYesterdayCalendar.get(2) + 1 && aVarA.c() == this.mYesterdayCalendar.get(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V1(DailySummaryViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.m1(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean f2(ArrayList arrayList) {
        return Boolean.valueOf(arrayList.size() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g2(ArrayList arrayList) {
        return Boolean.valueOf(arrayList.size() > 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h2(ArrayList arrayList) {
        return Boolean.valueOf(arrayList.size() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t l2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n2(DailySummaryViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.i2();
        this$0.o2(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList p2(DailySummaryViewModel this$0, ArrayList it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ArrayList arrayList = new ArrayList();
        int size = it.size();
        for (int i11 = 1; i11 < size; i11++) {
            if (arrayList.size() < 2) {
                arrayList.add(it.get(i11));
            }
        }
        kotlin.jvm.internal.j.g(it, "it");
        this$0.q2(it);
        return arrayList;
    }

    private final void q2(ArrayList<SummaryItem> arrayList) {
        for (SummaryItem summaryItem : arrayList) {
            if (summaryItem.getStatus() == 0) {
                w10.c.t0(getCameraDevice().getDeviceId(), summaryItem.getDate());
            }
        }
        getMDailySummaryRepository().X0(Boolean.FALSE, getCameraDevice().getDeviceId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SummaryItem r2(ArrayList arrayList) {
        if (arrayList.size() == 0) {
            return null;
        }
        return (SummaryItem) arrayList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String s2(DailySummaryViewModel this$0, Application application, ArrayList arrayList) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(application, "$application");
        if (arrayList.size() == 0 || TextUtils.isEmpty(((SummaryItem) arrayList.get(0)).getDate())) {
            return null;
        }
        return this$0.S1(((SummaryItem) arrayList.get(0)).getDate()) ? application.getApplicationContext().getString(R.string.yesterday) : com.tplink.iot.dailysummary.util.a.b(application, ((SummaryItem) arrayList.get(0)).getDate());
    }

    public final void P1(boolean z11) {
        eq.c value = E0().getValue();
        if (value != null) {
            value.g(z11);
            this.mSummarySettingChanged.setValue(Boolean.valueOf(R1()));
            E0().setValue(E0().getValue());
        }
    }

    public final void Q1(boolean z11) {
        eq.c value = E0().getValue();
        if (value != null) {
            value.h(z11);
            this.mSummarySettingChanged.setValue(Boolean.valueOf(R1()));
            E0().setValue(E0().getValue());
        }
    }

    public final void T1(int i11) {
        ArrayList<SummaryItem> value = K0().getValue();
        if (value == null || value.size() <= i11) {
            return;
        }
        SummaryItem summaryItem = value.get(i11);
        DeleteSummaryParams deleteSummaryParams = new DeleteSummaryParams();
        DeleteSummaryInfo deleteSummaryInfo = new DeleteSummaryInfo();
        deleteSummaryInfo.setDate(summaryItem.getDate());
        ArrayList arrayList = new ArrayList();
        String uuid = summaryItem.getUuid();
        if (uuid != null) {
            arrayList.add(uuid);
        }
        deleteSummaryInfo.setUuidList(arrayList);
        deleteSummaryParams.setDeviceId(getCameraDevice().getDeviceId());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(deleteSummaryInfo);
        deleteSummaryParams.setDateList(arrayList2);
        ze0.a aVarU0 = u0(deleteSummaryParams);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel$deleteSummary$1$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.J0().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarU0.o(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.n0
            @Override // df0.g
            public final void accept(Object obj) {
                DailySummaryViewModel.U1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.d0
            @Override // df0.a
            public final void run() {
                DailySummaryViewModel.V1(this.f25291a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel$deleteSummary$1$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.I0().postValue(Boolean.TRUE);
                qb0.a.e("deleteSummary failed: " + th2.getMessage());
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.e0
            @Override // df0.g
            public final void accept(Object obj) {
                DailySummaryViewModel.W1(lVar2, obj);
            }
        }).C();
    }

    public final LiveData<Boolean> X1() {
        return this.hasSummaryAdapterList;
    }

    public final LiveData<Boolean> Y1() {
        return this.hasViewAll;
    }

    public final LiveData<Boolean> Z1() {
        return this.hasYesterdaySummary;
    }

    public final MutableLiveData<Boolean> a2() {
        return this.mShowSummarySetting;
    }

    public final LiveData<ArrayList<SummaryItem>> b2() {
        return this.summaryAdapterList;
    }

    public final MutableLiveData<Boolean> c2() {
        return this.mSummarySettingChanged;
    }

    public final LiveData<SummaryItem> d2() {
        return this.yesterdaySummary;
    }

    public final LiveData<String> e2() {
        return this.yesterdaySummaryDateStr;
    }

    public final void i2() {
        BaseSummaryListViewModel.n1(this, false, 1, null);
        j2();
        SummaryManager.f24937a.l(false);
    }

    public final void j2() {
        ze0.q<Boolean> qVarW = w();
        final DailySummaryViewModel$refreshSettingData$1 dailySummaryViewModel$refreshSettingData$1 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel$refreshSettingData$1
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it;
            }
        };
        ze0.q<Boolean> qVarN = qVarW.N(new df0.n() { // from class: com.tplink.iot.dailysummary.viewmodel.l0
            @Override // df0.n
            public final boolean test(Object obj) {
                return DailySummaryViewModel.k2(dailySummaryViewModel$refreshSettingData$1, obj);
            }
        });
        final yf0.l<Boolean, ze0.t<? extends eq.c>> lVar = new yf0.l<Boolean, ze0.t<? extends eq.c>>() { // from class: com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel$refreshSettingData$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends eq.c> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.c1();
            }
        };
        qVarN.P(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.m0
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryViewModel.l2(lVar, obj);
            }
        }).L0();
    }

    public final void m2() {
        eq.c value = E0().getValue();
        if (value != null) {
            String deviceId = getCameraDevice().getDeviceId();
            kotlin.jvm.internal.j.g(deviceId, "cameraDevice.deviceId");
            q1(value.i(deviceId)).l(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.c0
                @Override // df0.a
                public final void run() {
                    DailySummaryViewModel.n2(this.f25287a);
                }
            }).C();
        }
    }

    public final void o2(boolean z11) {
        this.mSummarySettingChanged.setValue(Boolean.FALSE);
        MutableLiveData<eq.c> mutableLiveDataE0 = E0();
        eq.c value = F0().getValue();
        mutableLiveDataE0.setValue(value != null ? value.a() : null);
        this.mShowSummarySetting.setValue(Boolean.valueOf(z11));
    }
}
