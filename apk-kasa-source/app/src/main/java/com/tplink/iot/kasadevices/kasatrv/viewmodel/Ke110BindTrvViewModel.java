package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.kasadevices.kasatrv.adapter.BindTrvItemBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoundTRVInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: Ke110BindTrvViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010d\u001a\u00020c\u0012\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\fJ\u0006\u0010\u0011\u001a\u00020\fJ\u0016\u0010\u0014\u001a\u00020\f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0002J\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019J\u000e\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0016J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010,R\u0017\u00102\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R#\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0003038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010 \u001a\u0004\b5\u00106R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;038\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u00106R\u001f\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@038\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u00106R?\u0010K\u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00160Ej\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0016`F0\u00020D8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR#\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u0002038\u0006¢\u0006\f\n\u0004\bM\u0010=\u001a\u0004\bN\u00106R$\u0010V\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010Z\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR%\u0010]\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00020D8\u0006¢\u0006\f\n\u0004\b[\u0010H\u001a\u0004\b\\\u0010JR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00160\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010_¨\u0006i"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "Lze0/a;", "P", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "deviceId", "", "status", "Lpf0/j;", "w", "Landroidx/lifecycle/MediatorLiveData;", "y", "C", "O", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/e;", "trvList", ExifInterface.LATITUDE_SOUTH, "z", "", "isFinish", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "D", "done", ExifInterface.LONGITUDE_WEST, "N", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "a", "Lbg0/d;", "I", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mKe110Repository", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "b", "L", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", "c", "F", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", "groupRepository", "d", "Ljava/lang/String;", "H", "()Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/lifecycle/LiveData;", "e", "getAlIoTDeviceLiveData", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "f", "Landroidx/lifecycle/MediatorLiveData;", "allDeviceListLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoundTRVInfo;", "g", "Landroidx/lifecycle/LiveData;", "G", "mBoundTRVDeviceInfoLiveData", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "i", "K", "mSmartControlInfoLiveData", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "k", "Landroidx/lifecycle/MutableLiveData;", "M", "()Landroidx/lifecycle/MutableLiveData;", "mTrvBoundInfoLiveData", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "o", ExifInterface.LONGITUDE_EAST, "groupListLiveData", "p", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getMBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "setMBaseALIoTDevice", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "q", "J", "setMParentDevice", "mParentDevice", "r", "B", "bindTrvListLiveData", "s", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mFinishBindEvent", "v", "mObProcessBindEvent", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class Ke110BindTrvViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f44180w = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(Ke110BindTrvViewModel.class, "mKe110Repository", "getMKe110Repository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(Ke110BindTrvViewModel.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(Ke110BindTrvViewModel.class, "groupRepository", "getGroupRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(Ke110BindTrvViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mKe110Repository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d groupRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<BaseALIoTDevice>> allDeviceListLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<BoundTRVInfo> mBoundTRVDeviceInfoLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartControlScheduleInfo> mSmartControlInfoLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<HashMap<String, Boolean>>> mTrvBoundInfoLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<GroupInfo>> groupListLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mParentDevice;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<BindTrvItemBean>> bindTrvListLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> mFinishBindEvent;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> mObProcessBindEvent;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, GroupRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final GroupRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository, java.lang.Object, s7.a] */
        public b(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), GroupRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, TRVRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TRVRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.TRVRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(ThingContext thingContext) {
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
    public Ke110BindTrvViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mKe110Repository = new c(iotDeviceContext);
        this.mTPIoTClientManager = new a(iotDeviceContext);
        this.groupRepository = new b(iotDeviceContext);
        String deviceIdMD5 = iotDeviceContext.getDeviceIdMD5();
        deviceIdMD5 = deviceIdMD5 == null ? "" : deviceIdMD5;
        this.mDeviceIdMD5 = deviceIdMD5;
        this.alIoTDeviceLiveData = DelegateUtilsKt.b(L(), deviceIdMD5);
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.allDeviceListLiveData = mediatorLiveData;
        this.mBoundTRVDeviceInfoLiveData = I().K6();
        this.mSmartControlInfoLiveData = I().h8();
        this.mTrvBoundInfoLiveData = new MutableLiveData<>();
        MutableLiveData<List<GroupInfo>> mutableLiveDataJ = F().J();
        kotlin.jvm.internal.j.g(mutableLiveDataJ, "groupRepository.groupInfoListLiveData");
        this.groupListLiveData = mutableLiveDataJ;
        this.mBaseALIoTDevice = iotDeviceContext.getIoTDevice();
        this.bindTrvListLiveData = new MutableLiveData<>(null);
        this.mFinishBindEvent = new SingleLiveEvent<>();
        this.mObProcessBindEvent = new SingleLiveEvent<>();
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = L().Q0();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                Ke110BindTrvViewModel.this.allDeviceListLiveData.postValue(list);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Ke110BindTrvViewModel.t(lVar, obj);
            }
        });
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice == null || !baseALIoTDevice.isSubDevice()) {
            return;
        }
        this.mParentDevice = L().s1(baseALIoTDevice.getParentDeviceIDMD5());
    }

    private final List<BaseALIoTDevice> A() {
        ArrayList arrayList = new ArrayList();
        List<BaseALIoTDevice> value = L().Q0().getValue();
        if (value != null) {
            for (BaseALIoTDevice baseALIoTDevice : value) {
                if (es.g.e(baseALIoTDevice) && !baseALIoTDevice.isDeviceOffLine()) {
                    String parentDeviceIDMD5 = baseALIoTDevice.getParentDeviceIDMD5();
                    BaseALIoTDevice baseALIoTDevice2 = this.mParentDevice;
                    if (TextUtils.equals(parentDeviceIDMD5, baseALIoTDevice2 != null ? baseALIoTDevice2.getDeviceIdMD5() : null)) {
                        arrayList.add(baseALIoTDevice);
                    }
                }
            }
        }
        return arrayList;
    }

    private final GroupRepository F() {
        return (GroupRepository) this.groupRepository.getValue(this, f44180w[2]);
    }

    private final TRVRepository I() {
        return (TRVRepository) this.mKe110Repository.getValue(this, f44180w[0]);
    }

    private final TPIoTClientManager L() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, f44180w[1]);
    }

    private final ze0.a P(List<? extends BaseALIoTDevice> devices) {
        ze0.q qVarA0 = ze0.q.a0(devices);
        final Ke110BindTrvViewModel$getTrvBoundInfo$1 ke110BindTrvViewModel$getTrvBoundInfo$1 = Ke110BindTrvViewModel$getTrvBoundInfo$1.INSTANCE;
        ze0.q qVarQ = qVarA0.P(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return Ke110BindTrvViewModel.Q(ke110BindTrvViewModel$getTrvBoundInfo$1, obj);
            }
        }).i1().q();
        final yf0.l<List<HashMap<String, Boolean>>, pf0.j> lVar = new yf0.l<List<HashMap<String, Boolean>>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel$getTrvBoundInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<HashMap<String, Boolean>> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<HashMap<String, Boolean>> list) {
                this.this$0.M().postValue(list);
            }
        };
        ze0.a aVarB0 = qVarQ.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.j0
            @Override // df0.g
            public final void accept(Object obj) {
                Ke110BindTrvViewModel.R(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "private fun getTrvBoundI…  .ignoreElements()\n    }");
        return aVarB0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(Ke110BindTrvViewModel this$0, BindTrvItemBean trvItem) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(trvItem, "$trvItem");
        String deviceId = trvItem.getDevice().getDeviceId();
        kotlin.jvm.internal.j.g(deviceId, "trvItem.device.deviceId");
        this$0.w(deviceId, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(String str, int i11) {
        List<BindTrvItemBean> value = this.bindTrvListLiveData.getValue();
        if (value != null) {
            for (BindTrvItemBean bindTrvItemBean : value) {
                if (kotlin.jvm.internal.j.c(bindTrvItemBean.getDevice().getDeviceId(), str)) {
                    bindTrvItemBean.c(i11);
                    this.bindTrvListLiveData.postValue(value);
                    return;
                }
            }
        }
    }

    public final MutableLiveData<List<BindTrvItemBean>> B() {
        return this.bindTrvListLiveData;
    }

    public final void C() {
        I().H6().L0();
    }

    public final SingleLiveEvent<Boolean> D() {
        return this.mFinishBindEvent;
    }

    public final LiveData<List<GroupInfo>> E() {
        return this.groupListLiveData;
    }

    public final LiveData<BoundTRVInfo> G() {
        return this.mBoundTRVDeviceInfoLiveData;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final BaseALIoTDevice getMParentDevice() {
        return this.mParentDevice;
    }

    public final LiveData<SmartControlScheduleInfo> K() {
        return this.mSmartControlInfoLiveData;
    }

    public final MutableLiveData<List<HashMap<String, Boolean>>> M() {
        return this.mTrvBoundInfoLiveData;
    }

    public final SingleLiveEvent<Boolean> N() {
        return this.mObProcessBindEvent;
    }

    public final void O() {
        I().e8().C();
    }

    public final void S(List<BindTrvItemBean> list) {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice == null || list == null) {
            return;
        }
        for (final BindTrvItemBean bindTrvItemBean : list) {
            String deviceId = bindTrvItemBean.getDevice().getDeviceId();
            kotlin.jvm.internal.j.g(deviceId, "trvItem.device.deviceId");
            w(deviceId, 1);
            String deviceIdMD5 = bindTrvItemBean.getDevice().getDeviceIdMD5();
            kotlin.jvm.internal.j.g(deviceIdMD5, "trvItem.device.deviceIdMD5");
            ThingBaseRepository thingBaseRepositoryI = c30.b.i(deviceIdMD5);
            if (thingBaseRepositoryI == null || !(thingBaseRepositoryI instanceof TRVRepository)) {
                bindTrvItemBean.c(2);
            } else {
                TRVRepository tRVRepository = (TRVRepository) thingBaseRepositoryI;
                TemperatureCorrectionBean value = tRVRepository.u8().getValue();
                int offset = value != null ? value.getOffset() : 0;
                String deviceId2 = baseALIoTDevice.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId2, "it.deviceId");
                ze0.a aVarL = tRVRepository.Z9(new TemperatureCorrectionBean(true, offset, deviceId2, true)).H(30L, TimeUnit.SECONDS).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.g0
                    @Override // df0.a
                    public final void run() {
                        Ke110BindTrvViewModel.T(this.f44244a, bindTrvItemBean);
                    }
                });
                final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel$setBindTrvConfig$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        Ke110BindTrvViewModel ke110BindTrvViewModel = this.this$0;
                        String deviceId3 = bindTrvItemBean.getDevice().getDeviceId();
                        kotlin.jvm.internal.j.g(deviceId3, "trvItem.device.deviceId");
                        ke110BindTrvViewModel.w(deviceId3, 2);
                    }
                };
                aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.h0
                    @Override // df0.g
                    public final void accept(Object obj) {
                        Ke110BindTrvViewModel.U(lVar, obj);
                    }
                }).C();
            }
        }
    }

    public final void V(boolean z11) {
        this.mFinishBindEvent.postValue(Boolean.valueOf(z11));
    }

    public final void W(boolean z11) {
        this.mObProcessBindEvent.postValue(Boolean.valueOf(z11));
    }

    public final MediatorLiveData<List<BaseALIoTDevice>> y() {
        return this.allDeviceListLiveData;
    }

    public final ze0.a z() {
        return P(A());
    }
}
