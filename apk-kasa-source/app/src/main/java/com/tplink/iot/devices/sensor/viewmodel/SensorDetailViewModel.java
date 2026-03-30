package com.tplink.iot.devices.sensor.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogItem;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotapi.repository.child.ThingEventLogRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplinkra.db.android.model.Device;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: SensorDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010!\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010z\u001a\u00020y\u0012\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0006J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0006J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u0006\u0010\u0019\u001a\u00020\u0006J\u0006\u0010\u001a\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\nJ\u0006\u0010\u001d\u001a\u00020\nJ\u0006\u0010\u001e\u001a\u00020\u0006J\b\u0010\u001f\u001a\u00020\u0006H\u0016R\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010.R\u001a\u00104\u001a\u0002008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\"\u001a\u0004\b7\u00108R\u0017\u0010>\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010B\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010AR\"\u0010F\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010ER%\u0010J\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010D0C8\u0006¢\u0006\f\n\u0004\bG\u0010E\u001a\u0004\bH\u0010IR\u001f\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR \u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0\u00040Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010SR&\u0010Y\u001a\u0014\u0012\u0004\u0012\u00020V\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020W0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010XR#\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0\u00040K8\u0006¢\u0006\f\n\u0004\bZ\u0010M\u001a\u0004\b[\u0010OR \u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0\u00040Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010SR#\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0\u00040K8\u0006¢\u0006\f\n\u0004\b_\u0010M\u001a\u0004\b`\u0010OR\"\u0010c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010ER%\u0010f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010D0C8\u0006¢\u0006\f\n\u0004\bd\u0010E\u001a\u0004\be\u0010IR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020\n0K8\u0006¢\u0006\f\n\u0004\bg\u0010M\u001a\u0004\bh\u0010OR\u0017\u0010n\u001a\u00020j8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bG\u0010mR\u0017\u0010t\u001a\u00020o8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0016\u0010x\u001a\u0004\u0018\u00010u8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010w¨\u0006\u007f"}, d2 = {"Lcom/tplink/iot/devices/sensor/viewmodel/SensorDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "e1", "", "allLogs", "Lpf0/j;", "D1", "Ljava/util/Comparator;", "o1", "", "r1", "u0", "x0", "c1", "w1", "H1", "K1", "x1", "A1", "a1", "", "smartId", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "Z0", "Q1", "O1", "filterSmart", "N1", "s1", "E1", "R", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "P", "Lbg0/d;", "l1", "()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mSensorRepository", "Lcom/tplink/libtapoiotapi/repository/child/ThingEventLogRepository;", "Q", "n1", "()Lcom/tplink/libtapoiotapi/repository/child/ThingEventLogRepository;", "mTriggerLogRepository", "Lcom/tplink/libtapoiotapi/repository/child/LocalEventLogRepository;", ExifInterface.LONGITUDE_WEST, "j1", "()Lcom/tplink/libtapoiotapi/repository/child/LocalEventLogRepository;", "mLocalEventLogRepository", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "X", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "Y", "m1", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "mSmartRepository", "Z", "Ljava/lang/String;", "b1", "()Ljava/lang/String;", Device.DEVICE_MODEL, "p0", "v1", "()Z", "isWaterLeakSensor", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "Landroidx/lifecycle/MutableLiveData;", "mLogFilterFinishedEvent", "i1", "g1", "()Landroidx/lifecycle/MutableLiveData;", "logFilterFinishedEvent", "Landroidx/lifecycle/LiveData;", "p1", "Landroidx/lifecycle/LiveData;", "f1", "()Landroidx/lifecycle/LiveData;", "latestTriggerLogLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/iot/adapter/iotsensor/a;", "Landroidx/lifecycle/MediatorLiveData;", "mTriggerLogItemsLiveData", "Ljava/util/HashMap;", "", "", "Ljava/util/HashMap;", "mCachedTriggerLogMap", "y1", "q1", "triggerLogsLiveData", "M1", "mLocalLogsLiveData", "V1", "getLocalLogsLiveData", "localLogsLiveData", "b2", "mLogGetFinishedEvent", "i2", "h1", "logGetFinishedEvent", "p2", "t1", "isSupportIoTCloud", "Lmr/c;", "v2", "Lmr/c;", "()Lmr/c;", "lowBatteryFeatureHelper", "Lmr/a;", "x2", "Lmr/a;", "d1", "()Lmr/a;", "firmwareErrorStatusFeatureHelper", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "k1", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mSensorDevice", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41042y2 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorDetailViewModel.class, "mSensorRepository", "getMSensorRepository()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorDetailViewModel.class, "mTriggerLogRepository", "getMTriggerLogRepository()Lcom/tplink/libtapoiotapi/repository/child/ThingEventLogRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorDetailViewModel.class, "mLocalEventLogRepository", "getMLocalEventLogRepository()Lcom/tplink/libtapoiotapi/repository/child/LocalEventLogRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorDetailViewModel.class, "mSmartRepository", "getMSmartRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", 0))};

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final MediatorLiveData<List<SensorTriggerLogItem>> mLocalLogsLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d mSensorRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final bg0.d mTriggerLogRepository;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final LiveData<List<SensorTriggerLogItem>> localLogsLiveData;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final bg0.d mLocalEventLogRepository;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final ThingBaseRepository mThingBaseRepository;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final bg0.d mSmartRepository;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final String deviceModel;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mLogFilterFinishedEvent;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mLogGetFinishedEvent;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> logFilterFinishedEvent;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> logGetFinishedEvent;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final boolean isWaterLeakSensor;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<TriggerLog> latestTriggerLogLiveData;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSupportIoTCloud;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<SensorTriggerLogItem>> mTriggerLogItemsLiveData;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final mr.c lowBatteryFeatureHelper;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final HashMap<Long, List<TriggerLog>> mCachedTriggerLogMap;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final mr.a firmwareErrorStatusFeatureHelper;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<SensorTriggerLogItem>> triggerLogsLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorDetailViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, SmartRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SmartRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository, java.lang.Object, s7.a] */
        public a(TPBaseDeviceContext tPBaseDeviceContext) {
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorDetailViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, SensorRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SensorRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.SensorRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorDetailViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, ThingEventLogRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ThingEventLogRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.ThingEventLogRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(ThingContext thingContext) {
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorDetailViewModel$d", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements bg0.d<Object, LocalEventLogRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LocalEventLogRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.LocalEventLogRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public d(ThingContext thingContext) {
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
    public SensorDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mSensorRepository = new b(iotDeviceContext);
        this.mTriggerLogRepository = new c(iotDeviceContext);
        this.mLocalEventLogRepository = new d(iotDeviceContext);
        this.mThingBaseRepository = l1();
        this.mSmartRepository = new a(iotDeviceContext);
        BaseALIoTDevice baseALIoTDeviceK1 = k1();
        String deviceModel = baseALIoTDeviceK1 != null ? baseALIoTDeviceK1.getDeviceModel() : null;
        deviceModel = deviceModel == null ? "" : deviceModel;
        this.deviceModel = deviceModel;
        this.isWaterLeakSensor = com.tplink.iot.Utils.iot.a0.C(deviceModel);
        MutableLiveData<p20.a<Boolean>> mutableLiveData = new MutableLiveData<>();
        this.mLogFilterFinishedEvent = mutableLiveData;
        this.logFilterFinishedEvent = mutableLiveData;
        MutableLiveData<TriggerLog> mutableLiveDataF1 = l1().F1();
        kotlin.jvm.internal.j.g(mutableLiveDataF1, "mSensorRepository.latestTriggerLogLiveData");
        this.latestTriggerLogLiveData = mutableLiveDataF1;
        MediatorLiveData<List<SensorTriggerLogItem>> mediatorLiveData = new MediatorLiveData<>();
        this.mTriggerLogItemsLiveData = mediatorLiveData;
        this.mCachedTriggerLogMap = new HashMap<>();
        this.triggerLogsLiveData = mediatorLiveData;
        MediatorLiveData<List<SensorTriggerLogItem>> mediatorLiveData2 = new MediatorLiveData<>();
        this.mLocalLogsLiveData = mediatorLiveData2;
        this.localLogsLiveData = mediatorLiveData2;
        MutableLiveData<p20.a<Boolean>> mutableLiveData2 = new MutableLiveData<>();
        this.mLogGetFinishedEvent = mutableLiveData2;
        this.logGetFinishedEvent = mutableLiveData2;
        LiveData<Boolean> map = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devices.sensor.viewmodel.j
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SensorDetailViewModel.u1((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…rtIoTCloud ?: false\n    }");
        this.isSupportIoTCloud = map;
        LiveData<List<ThingEventLog>> liveDataO = n1().O();
        final yf0.l<List<? extends ThingEventLog>, pf0.j> lVar = new yf0.l<List<? extends ThingEventLog>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel.1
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
                    SensorDetailViewModel.this.D1(arrayList);
                }
                if (list != null) {
                    SensorDetailViewModel sensorDetailViewModel = SensorDetailViewModel.this;
                    if (sensorDetailViewModel.s1()) {
                        return;
                    }
                    sensorDetailViewModel.l1().F1().postValue(mq.b.e(list));
                }
            }
        };
        mediatorLiveData.addSource(liveDataO, new Observer() { // from class: com.tplink.iot.devices.sensor.viewmodel.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorDetailViewModel.S0(lVar, obj);
            }
        });
        n1().Q("sub_trigger_log_cache_list");
        if (j0()) {
            LiveData<List<TriggerLog>> liveDataT = j1().T();
            final yf0.l<List<? extends TriggerLog>, pf0.j> lVar2 = new yf0.l<List<? extends TriggerLog>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel.2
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
                        SensorDetailViewModel.this.D1(list);
                    }
                    if (list != null) {
                        SensorDetailViewModel.this.l1().F1().postValue(mq.b.f(list));
                    }
                }
            };
            mediatorLiveData.addSource(liveDataT, new Observer() { // from class: com.tplink.iot.devices.sensor.viewmodel.l
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SensorDetailViewModel.T0(lVar2, obj);
                }
            });
        }
        this.lowBatteryFeatureHelper = new mr.c(l1(), M());
        this.firmwareErrorStatusFeatureHelper = new mr.a(l1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C1(SensorDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D1(List<TriggerLog> list) {
        BaseALIoTDevice baseALIoTDeviceK1 = k1();
        TimeZone deviceTimeZone = com.tplink.libbaseui.base.utils.z.d(baseALIoTDeviceK1 != null ? baseALIoTDeviceK1.getDeviceRegion() : null);
        this.mCachedTriggerLogMap.clear();
        boolean z11 = true;
        for (TriggerLog triggerLog : list) {
            if (!mq.b.g(triggerLog)) {
                z11 = false;
            }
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
        List<SensorTriggerLogItem> arrayList = new ArrayList<>();
        Comparator<TriggerLog> comparatorO1 = o1();
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            arrayList.add(new SensorTriggerLogItem(1, Long.valueOf(jLongValue), null, 4, null));
            List<TriggerLog> list3 = this.mCachedTriggerLogMap.get(Long.valueOf(jLongValue));
            if (list3 != null) {
                kotlin.jvm.internal.j.g(list3, "mCachedTriggerLogMap[it]");
                List listI0 = CollectionsKt___CollectionsKt.i0(list3, comparatorO1);
                if (listI0 != null) {
                    Iterator it2 = listI0.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new SensorTriggerLogItem(2, null, (TriggerLog) it2.next(), 2, null));
                    }
                }
            }
        }
        MediatorLiveData<List<SensorTriggerLogItem>> mediatorLiveData = this.mTriggerLogItemsLiveData;
        if (z11) {
            arrayList = Collections.emptyList();
        }
        mediatorLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G1(SensorDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogFilterFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J1(SensorDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(SensorDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TriggerLog e1() {
        return l1().F1().getValue();
    }

    private final LocalEventLogRepository j1() {
        return (LocalEventLogRepository) this.mLocalEventLogRepository.getValue(this, f41042y2[2]);
    }

    private final BaseALIoTDevice k1() {
        return W().s1(getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SensorRepository l1() {
        return (SensorRepository) this.mSensorRepository.getValue(this, f41042y2[0]);
    }

    private final SmartRepository m1() {
        return (SmartRepository) this.mSmartRepository.getValue(this, f41042y2[3]);
    }

    private final ThingEventLogRepository n1() {
        return (ThingEventLogRepository) this.mTriggerLogRepository.getValue(this, f41042y2[1]);
    }

    private final Comparator<TriggerLog> o1() {
        return new Comparator() { // from class: com.tplink.iot.devices.sensor.viewmodel.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SensorDetailViewModel.p1((TriggerLog) obj, (TriggerLog) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p1(TriggerLog triggerLog, TriggerLog triggerLog2) {
        return triggerLog.getTimestamp() != triggerLog2.getTimestamp() ? (int) (triggerLog2.getTimestamp() - triggerLog.getTimestamp()) : triggerLog2.getId() - triggerLog.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean u1(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isSupportIoTCloud() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z1(SensorDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    public final void A1() {
        ze0.a aVarC = j1().c();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel$loadMoreTriggerLogsLocally$1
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
        aVarC.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                SensorDetailViewModel.B1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.e
            @Override // df0.a
            public final void run() {
                SensorDetailViewModel.C1(this.f41121a);
            }
        }).C();
    }

    public final void E1() {
        ze0.a aVarB = n1().b();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel$refreshLogByFilter$1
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
        aVarB.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.o
            @Override // df0.g
            public final void accept(Object obj) {
                SensorDetailViewModel.F1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.p
            @Override // df0.a
            public final void run() {
                SensorDetailViewModel.G1(this.f41139a);
            }
        }).C();
    }

    public final void H1() {
        ze0.a aVarB = n1().b();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel$refreshTriggerLogs$1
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
        aVarB.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.m
            @Override // df0.g
            public final void accept(Object obj) {
                SensorDetailViewModel.I1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.n
            @Override // df0.a
            public final void run() {
                SensorDetailViewModel.J1(this.f41137a);
            }
        }).C();
    }

    public final void K1() {
        ze0.a aVarB = j1().b();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel$refreshTriggerLogsLocally$1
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
        aVarB.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.h
            @Override // df0.g
            public final void accept(Object obj) {
                SensorDetailViewModel.L1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.i
            @Override // df0.a
            public final void run() {
                SensorDetailViewModel.M1(this.f41129a);
            }
        }).C();
    }

    public final void N1(boolean z11) {
        n1().p(z11 ? SummaryConfig.STRATEGE_SMART : "normal");
    }

    public final void O1() {
        if (com.tplink.iot.Utils.iot.a0.C(this.deviceModel)) {
            BaseALIoTDevice baseALIoTDeviceK1 = k1();
            if ((baseALIoTDeviceK1 != null ? baseALIoTDeviceK1.getLocalIoTDevice() : null) instanceof IoTSubDevice) {
                String value = EnumWaterLeakStatus.WATER_DRY.getValue();
                BaseALIoTDevice baseALIoTDeviceK12 = k1();
                Object localIoTDevice = baseALIoTDeviceK12 != null ? baseALIoTDeviceK12.getLocalIoTDevice() : null;
                kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                if (TextUtils.equals(value, ((IoTSubDevice) localIoTDevice).getWaterLeakStatus())) {
                    l1().b6().C();
                }
            }
        }
    }

    public final void Q1() {
        l1().c6().C();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void R() {
        super.R();
        l1().getFirmwareLatestInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    /* JADX INFO: renamed from: X, reason: from getter */
    public ThingBaseRepository getMThingBaseRepository() {
        return this.mThingBaseRepository;
    }

    public final SmartInfo Z0(String smartId) {
        return m1().h0(smartId);
    }

    public final void a1() {
        List<SmartInfo> value = m1().l0().getValue();
        if (value == null || value.isEmpty()) {
            m1().p0().L0();
        }
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final void c1() {
        l1().getDeviceRunningInfo().L0();
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public final mr.a getFirmwareErrorStatusFeatureHelper() {
        return this.firmwareErrorStatusFeatureHelper;
    }

    public final LiveData<TriggerLog> f1() {
        return this.latestTriggerLogLiveData;
    }

    public final MutableLiveData<p20.a<Boolean>> g1() {
        return this.logFilterFinishedEvent;
    }

    public final MutableLiveData<p20.a<Boolean>> h1() {
        return this.logGetFinishedEvent;
    }

    /* JADX INFO: renamed from: i1, reason: from getter */
    public final mr.c getLowBatteryFeatureHelper() {
        return this.lowBatteryFeatureHelper;
    }

    public final LiveData<List<SensorTriggerLogItem>> q1() {
        return this.triggerLogsLiveData;
    }

    public final boolean r1() {
        String event;
        TriggerLog triggerLogE1 = e1();
        if (triggerLogE1 == null || (event = triggerLogE1.getEvent()) == null) {
            event = "open";
        }
        return kotlin.jvm.internal.j.c(event, "open") || kotlin.jvm.internal.j.c(event, "keepOpen");
    }

    public final boolean s1() {
        return kotlin.jvm.internal.j.c(n1().P(), SummaryConfig.STRATEGE_SMART);
    }

    public final LiveData<Boolean> t1() {
        return this.isSupportIoTCloud;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        c1();
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public final boolean getIsWaterLeakSensor() {
        return this.isWaterLeakSensor;
    }

    public final void w1() {
        n1().l();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = l1().C1();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel$setupSettingRedPointEvent$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware) {
                MediatorLiveData mediatorLiveDataV2 = this.this$0.V();
                boolean z11 = false;
                if (thingFirmware != null && thingFirmware.isNeedToUpgrade()) {
                    z11 = true;
                }
                mediatorLiveDataV2.postValue(Boolean.valueOf(z11));
            }
        };
        mediatorLiveDataV.addSource(mutableLiveDataC1, new Observer() { // from class: com.tplink.iot.devices.sensor.viewmodel.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorDetailViewModel.P1(lVar, obj);
            }
        });
    }

    public final void x1() {
        ze0.a aVarC = n1().c();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel$loadMoreTriggerLogs$1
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
        aVarC.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.f
            @Override // df0.g
            public final void accept(Object obj) {
                SensorDetailViewModel.y1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.g
            @Override // df0.a
            public final void run() {
                SensorDetailViewModel.z1(this.f41125a);
            }
        }).C();
    }
}
