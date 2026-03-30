package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.thing.result.DetailReportsResult;
import com.tplink.iot.cloud.bean.thing.result.OverallReportsResult;
import com.tplink.iot.cloud.bean.thing.result.RequestParams;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TRVCacheDataBean;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: TRVTempRecordViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007J*\u0010\u000e\u001a\u00020\u00072\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\fJ\u0006\u0010\u000f\u001a\u00020\u0007R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR#\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010$R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0 8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010$R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010 8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u0010$R%\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000206\u0018\u0001050&8\u0006¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b8\u0010*¨\u0006@"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVTempRecordViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/iot/cloud/bean/thing/result/RequestParams;", "params", "Lze0/a;", "p", "v", "Lpf0/j;", "r", "Ljava/util/HashMap;", "", "Lcom/tplink/iot/cloud/bean/thing/result/DetailReportsResult;", "Lkotlin/collections/HashMap;", "mLocalCacheReport", "z", "y", "", "a", "Ljava/lang/String;", "KASA_TRV_REPORT_DETAIL", "b", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "c", "Lbg0/d;", "u", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "d", "o", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Landroidx/lifecycle/MutableLiveData;", "e", "Landroidx/lifecycle/MutableLiveData;", "q", "()Landroidx/lifecycle/MutableLiveData;", "detailReportsLiveData", "Lcom/tplink/iot/cloud/bean/thing/result/OverallReportsResult;", "f", "Landroidx/lifecycle/LiveData;", "w", "overallReportsLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "g", "s", "frostProtectionLiveData", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TRVCacheDataBean;", "i", "t", "localCacheDetailReportLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVTempRecordViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f44221k = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVTempRecordViewModel.class, "mTRVRepository", "getMTRVRepository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVTempRecordViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String KASA_TRV_REPORT_DETAIL;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTRVRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DetailReportsResult> detailReportsLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OverallReportsResult> overallReportsLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FrostProtectionBean> frostProtectionLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<TRVCacheDataBean>> localCacheDetailReportLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/viewmodel/TRVTempRecordViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, TRVRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TRVRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.TRVRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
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
    public TRVTempRecordViewModel(Application application, ThingContext thingContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.KASA_TRV_REPORT_DETAIL = "kasa_trv_report_detail";
        this.mDeviceIdMD5 = "";
        String deviceIdMD5 = thingContext.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "thingContext.deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mTRVRepository = new a(thingContext);
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(thingContext);
        this.detailReportsLiveData = u().V6();
        this.overallReportsLiveData = u().v7();
        this.frostProtectionLiveData = u().g7();
        this.localCacheDetailReportLiveData = u().l7();
    }

    private final TRVRepository u() {
        return (TRVRepository) this.mTRVRepository.getValue(this, f44221k[0]);
    }

    public final LiveData<BaseALIoTDevice> o() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f44221k[1]);
    }

    public final ze0.a p(RequestParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return u().S6(params);
    }

    public final MutableLiveData<DetailReportsResult> q() {
        return this.detailReportsLiveData;
    }

    public final void r() {
        u().d7().L0();
    }

    public final LiveData<FrostProtectionBean> s() {
        return this.frostProtectionLiveData;
    }

    public final MutableLiveData<List<TRVCacheDataBean>> t() {
        return this.localCacheDetailReportLiveData;
    }

    public final ze0.a v(RequestParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return u().s7(params);
    }

    public final LiveData<OverallReportsResult> w() {
        return this.overallReportsLiveData;
    }

    public final void y() {
        u().M8();
    }

    public final void z(HashMap<Long, DetailReportsResult> mLocalCacheReport) {
        kotlin.jvm.internal.j.h(mLocalCacheReport, "mLocalCacheReport");
        u().O8(mLocalCacheReport);
    }
}
