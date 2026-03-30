package com.tplink.iot.devices.sensor.viewmodel;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogItem;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotapi.repository.child.ThingEventLogRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: SensorEventsLogViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010i\u001a\u00020h\u0012\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010mJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0002J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0019\u001a\u00020\u0016J\u0006\u0010\u001a\u001a\u00020\u0005R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001d\u001a\u0004\b2\u00103R\u001c\u00108\u001a\n 5*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R#\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u001d\u001a\u0004\b<\u0010=R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR<\u0010I\u001a*\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030E0Dj\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030E`F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR#\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u0002098\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010=R\"\u0010R\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR%\u0010V\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010O0N8\u0006¢\u0006\f\n\u0004\bS\u0010Q\u001a\u0004\bT\u0010UR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\r0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010QR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020\r0N8\u0006¢\u0006\f\n\u0004\bY\u0010Q\u001a\u0004\bZ\u0010UR\u0017\u0010_\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\\\u0010\b\u001a\u0004\b]\u0010^R\"\u0010a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010QR%\u0010d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010O0N8\u0006¢\u0006\f\n\u0004\bb\u0010Q\u001a\u0004\bc\u0010UR\u0016\u0010g\u001a\u0004\u0018\u00010:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010f¨\u0006n"}, d2 = {"Lcom/tplink/iot/devices/sensor/viewmodel/SensorEventsLogViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "allLogs", "Lpf0/j;", "q0", "Ljava/util/Comparator;", "Z", "e0", "h0", "u0", "x0", "", "timeInMillis", "n0", "k0", "P", "", "smartId", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "N", "", "filterSmart", "A0", "c0", "r0", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "a", "Lbg0/d;", "U", "()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mSensorRepository", "Lcom/tplink/libtapoiotapi/repository/child/ThingEventLogRepository;", "b", "X", "()Lcom/tplink/libtapoiotapi/repository/child/ThingEventLogRepository;", "mTriggerLogRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "c", ExifInterface.LONGITUDE_WEST, "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "d", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "mSmartRepository", "Lcom/tplink/libtapoiotapi/repository/child/LocalEventLogRepository;", "e", ExifInterface.LATITUDE_SOUTH, "()Lcom/tplink/libtapoiotapi/repository/child/LocalEventLogRepository;", "mLocalEventLogRepository", "kotlin.jvm.PlatformType", "f", "Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "g", "O", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/iot/adapter/iotsensor/a;", "i", "Landroidx/lifecycle/MediatorLiveData;", "mTriggerLogItemsLiveData", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "mCachedTriggerLogMap", "o", "Landroidx/lifecycle/LiveData;", "b0", "triggerLogsLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "p", "Landroidx/lifecycle/MutableLiveData;", "mLogGetFinishedEvent", "q", "R", "()Landroidx/lifecycle/MutableLiveData;", "logGetFinishedEvent", "r", "mSelectedDateInMillisLiveData", "s", "Y", "selectedDateInMillisLiveData", "v", "d0", "()Z", "isNoCloud", "w", "mLogFilterFinishedEvent", "x", "Q", "logFilterFinishedEvent", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mSensorDevice", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorEventsLogViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41059y = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorEventsLogViewModel.class, "mSensorRepository", "getMSensorRepository()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorEventsLogViewModel.class, "mTriggerLogRepository", "getMTriggerLogRepository()Lcom/tplink/libtapoiotapi/repository/child/ThingEventLogRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorEventsLogViewModel.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorEventsLogViewModel.class, "mSmartRepository", "getMSmartRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorEventsLogViewModel.class, "mLocalEventLogRepository", "getMLocalEventLogRepository()Lcom/tplink/libtapoiotapi/repository/child/LocalEventLogRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorEventsLogViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mSensorRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTriggerLogRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mSmartRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLocalEventLogRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<SensorTriggerLogItem>> mTriggerLogItemsLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final HashMap<Long, List<TriggerLog>> mCachedTriggerLogMap;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<SensorTriggerLogItem>> triggerLogsLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mLogGetFinishedEvent;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> logGetFinishedEvent;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Long> mSelectedDateInMillisLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Long> selectedDateInMillisLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean isNoCloud;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mLogFilterFinishedEvent;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> logFilterFinishedEvent;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorEventsLogViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, TPIoTClientManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TPIoTClientManager mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager, java.lang.Object, s7.a] */
        public a(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), TPIoTClientManager.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TPIoTClientManager getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorEventsLogViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, SmartRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SmartRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository, java.lang.Object, s7.a] */
        public b(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), SmartRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorEventsLogViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, SensorRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SensorRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.SensorRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, SensorRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SensorRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorEventsLogViewModel$d", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements bg0.d<Object, ThingEventLogRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ThingEventLogRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.ThingEventLogRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public d(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, ThingEventLogRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThingEventLogRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorEventsLogViewModel$e", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements bg0.d<Object, LocalEventLogRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LocalEventLogRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public e(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, LocalEventLogRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalEventLogRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorEventsLogViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mSensorRepository = new c(iotDeviceContext);
        this.mTriggerLogRepository = new d(iotDeviceContext);
        this.mTPIoTClientManager = new a(iotDeviceContext);
        this.mSmartRepository = new b(iotDeviceContext);
        this.mLocalEventLogRepository = new e(iotDeviceContext);
        this.mDeviceIdMD5 = iotDeviceContext.getDeviceIdMD5();
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(iotDeviceContext);
        MediatorLiveData<List<SensorTriggerLogItem>> mediatorLiveData = new MediatorLiveData<>();
        this.mTriggerLogItemsLiveData = mediatorLiveData;
        this.mCachedTriggerLogMap = new HashMap<>();
        this.triggerLogsLiveData = mediatorLiveData;
        MutableLiveData<p20.a<Boolean>> mutableLiveData = new MutableLiveData<>();
        this.mLogGetFinishedEvent = mutableLiveData;
        this.logGetFinishedEvent = mutableLiveData;
        MutableLiveData<Long> mutableLiveData2 = new MutableLiveData<>();
        this.mSelectedDateInMillisLiveData = mutableLiveData2;
        this.selectedDateInMillisLiveData = mutableLiveData2;
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        boolean zIsNoCloud = ioTDevice != null ? ioTDevice.isNoCloud() : true;
        this.isNoCloud = zIsNoCloud;
        MutableLiveData<p20.a<Boolean>> mutableLiveData3 = new MutableLiveData<>();
        this.mLogFilterFinishedEvent = mutableLiveData3;
        this.logFilterFinishedEvent = mutableLiveData3;
        LiveData<List<ThingEventLog>> liveDataK = X().k();
        final yf0.l<List<? extends ThingEventLog>, pf0.j> lVar = new yf0.l<List<? extends ThingEventLog>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ThingEventLog> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ThingEventLog> list) {
                if (list != null) {
                    List<? extends ThingEventLog> list2 = list;
                    ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new TriggerLog((ThingEventLog) it.next()));
                    }
                    SensorEventsLogViewModel.this.q0(arrayList);
                }
                if (list != null) {
                    SensorEventsLogViewModel sensorEventsLogViewModel = SensorEventsLogViewModel.this;
                    if (sensorEventsLogViewModel.c0()) {
                        return;
                    }
                    sensorEventsLogViewModel.U().F1().postValue(mq.b.e(list));
                }
            }
        };
        mediatorLiveData.addSource(liveDataK, new Observer() { // from class: com.tplink.iot.devices.sensor.viewmodel.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorEventsLogViewModel.G(lVar, obj);
            }
        });
        if (zIsNoCloud) {
            LiveData<List<TriggerLog>> liveDataT = S().T();
            final yf0.l<List<? extends TriggerLog>, pf0.j> lVar2 = new yf0.l<List<? extends TriggerLog>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel.2
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends TriggerLog> list) {
                    invoke2((List<TriggerLog>) list);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<TriggerLog> list) {
                    if (list != null) {
                        SensorEventsLogViewModel.this.q0(list);
                    }
                    if (list != null) {
                        SensorEventsLogViewModel.this.U().F1().postValue(mq.b.f(list));
                    }
                }
            };
            mediatorLiveData.addSource(liveDataT, new Observer() { // from class: com.tplink.iot.devices.sensor.viewmodel.y
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SensorEventsLogViewModel.H(lVar2, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final LocalEventLogRepository S() {
        return (LocalEventLogRepository) this.mLocalEventLogRepository.getValue(this, f41059y[4]);
    }

    private final BaseALIoTDevice T() {
        return W().s1(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SensorRepository U() {
        return (SensorRepository) this.mSensorRepository.getValue(this, f41059y[0]);
    }

    private final SmartRepository V() {
        return (SmartRepository) this.mSmartRepository.getValue(this, f41059y[3]);
    }

    private final TPIoTClientManager W() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, f41059y[2]);
    }

    private final ThingEventLogRepository X() {
        return (ThingEventLogRepository) this.mTriggerLogRepository.getValue(this, f41059y[1]);
    }

    private final Comparator<TriggerLog> Z() {
        return new Comparator() { // from class: com.tplink.iot.devices.sensor.viewmodel.d0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SensorEventsLogViewModel.a0((TriggerLog) obj, (TriggerLog) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int a0(TriggerLog triggerLog, TriggerLog triggerLog2) {
        return triggerLog.getTimestamp() != triggerLog2.getTimestamp() ? (int) (triggerLog2.getTimestamp() - triggerLog.getTimestamp()) : triggerLog2.getId() - triggerLog.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(SensorEventsLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(SensorEventsLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(SensorEventsLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(SensorEventsLogViewModel this$0, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSelectedDateInMillisLiveData.postValue(Long.valueOf(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(List<TriggerLog> list) {
        BaseALIoTDevice baseALIoTDeviceT = T();
        TimeZone deviceTimeZone = com.tplink.libbaseui.base.utils.z.d(baseALIoTDeviceT != null ? baseALIoTDeviceT.getDeviceRegion() : null);
        this.mCachedTriggerLogMap.clear();
        for (TriggerLog triggerLog : list) {
            long jT = e00.a.t(triggerLog.getTimestamp());
            kotlin.jvm.internal.j.g(deviceTimeZone, "deviceTimeZone");
            long jP = e00.a.p(jT, deviceTimeZone);
            List<TriggerLog> list2 = this.mCachedTriggerLogMap.get(Long.valueOf(jP));
            if (list2 == null) {
                this.mCachedTriggerLogMap.put(Long.valueOf(jP), kotlin.collections.r.n(triggerLog));
            } else {
                list2.add(triggerLog);
            }
        }
        Set<Long> setKeySet = this.mCachedTriggerLogMap.keySet();
        kotlin.jvm.internal.j.g(setKeySet, "mCachedTriggerLogMap.keys");
        List listH0 = CollectionsKt___CollectionsKt.h0(setKeySet);
        ArrayList arrayList = new ArrayList();
        Comparator<TriggerLog> comparatorZ = Z();
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            arrayList.add(new SensorTriggerLogItem(1, Long.valueOf(jLongValue), null, 4, null));
            List<TriggerLog> list3 = this.mCachedTriggerLogMap.get(Long.valueOf(jLongValue));
            if (list3 != null) {
                kotlin.jvm.internal.j.g(list3, "mCachedTriggerLogMap[it]");
                List listI0 = CollectionsKt___CollectionsKt.i0(list3, comparatorZ);
                if (listI0 != null) {
                    Iterator it2 = listI0.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new SensorTriggerLogItem(2, null, (TriggerLog) it2.next(), 2, null));
                    }
                }
            }
        }
        this.mTriggerLogItemsLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(SensorEventsLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogFilterFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(SensorEventsLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(SensorEventsLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    public final void A0(boolean z11) {
        X().p(z11 ? SummaryConfig.STRATEGE_SMART : "normal");
    }

    public final SmartInfo N(String smartId) {
        return V().h0(smartId);
    }

    public final LiveData<BaseALIoTDevice> O() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f41059y[5]);
    }

    public final void P() {
        List<SmartInfo> value = V().l0().getValue();
        if (value == null || value.isEmpty()) {
            V().p0().L0();
        }
    }

    public final MutableLiveData<p20.a<Boolean>> Q() {
        return this.logFilterFinishedEvent;
    }

    public final MutableLiveData<p20.a<Boolean>> R() {
        return this.logGetFinishedEvent;
    }

    public final MutableLiveData<Long> Y() {
        return this.selectedDateInMillisLiveData;
    }

    public final LiveData<List<SensorTriggerLogItem>> b0() {
        return this.triggerLogsLiveData;
    }

    public final boolean c0() {
        return kotlin.jvm.internal.j.c(X().P(), SummaryConfig.STRATEGE_SMART);
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final boolean getIsNoCloud() {
        return this.isNoCloud;
    }

    public final void e0() {
        ze0.a aVarC = X().c();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel$loadMoreTriggerLogs$1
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
                this.this$0.mLogGetFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarC.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.u
            @Override // df0.g
            public final void accept(Object obj) {
                SensorEventsLogViewModel.f0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.v
            @Override // df0.a
            public final void run() {
                SensorEventsLogViewModel.g0(this.f41145a);
            }
        }).C();
    }

    public final void h0() {
        ze0.a aVarC = S().c();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel$loadMoreTriggerLogsLocally$1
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
                this.this$0.mLogGetFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarC.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.e0
            @Override // df0.g
            public final void accept(Object obj) {
                SensorEventsLogViewModel.i0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.f0
            @Override // df0.a
            public final void run() {
                SensorEventsLogViewModel.j0(this.f41124a);
            }
        }).C();
    }

    public final void k0() {
        ze0.a aVarG = X().g();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel$loadTriggerLogsLater$1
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
                this.this$0.mLogGetFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarG.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.g0
            @Override // df0.g
            public final void accept(Object obj) {
                SensorEventsLogViewModel.l0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.r
            @Override // df0.a
            public final void run() {
                SensorEventsLogViewModel.m0(this.f41141a);
            }
        }).C();
    }

    public final void n0(long j11) {
        final long jF = com.tplink.libbaseui.base.utils.a0.f(j11);
        ze0.a aVarL = X().o(jF / ((long) 1000)).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.w
            @Override // df0.a
            public final void run() {
                SensorEventsLogViewModel.o0(this.f41146a, jF);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel$loadTriggerLogsSpecificDay$2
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
                this.this$0.mSelectedDateInMillisLiveData.postValue(0L);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.x
            @Override // df0.g
            public final void accept(Object obj) {
                SensorEventsLogViewModel.p0(lVar, obj);
            }
        }).C();
    }

    public final void r0() {
        ze0.a aVarB = X().b();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel$refreshLogByFilter$1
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
                this.this$0.mLogFilterFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarB.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.z
            @Override // df0.g
            public final void accept(Object obj) {
                SensorEventsLogViewModel.s0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.a0
            @Override // df0.a
            public final void run() {
                SensorEventsLogViewModel.t0(this.f41116a);
            }
        }).C();
    }

    public final void u0() {
        ze0.a aVarB = X().b();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel$refreshTriggerLogs$1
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
                this.this$0.mLogGetFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarB.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.b0
            @Override // df0.g
            public final void accept(Object obj) {
                SensorEventsLogViewModel.v0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.c0
            @Override // df0.a
            public final void run() {
                SensorEventsLogViewModel.w0(this.f41119a);
            }
        }).C();
    }

    public final void x0() {
        ze0.a aVarB = S().b();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel$refreshTriggerLogsLocally$1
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
                this.this$0.mLogGetFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarB.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.s
            @Override // df0.g
            public final void accept(Object obj) {
                SensorEventsLogViewModel.y0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.t
            @Override // df0.a
            public final void run() {
                SensorEventsLogViewModel.z0(this.f41143a);
            }
        }).C();
    }
}
