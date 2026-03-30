package com.tplink.iot.devicecommon.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtapoiotapi.repository.CloudConnectRepository;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import java.util.Formatter;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: IoTDetailBaseViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001\u0012\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\t\u001a\u00020\u0002H&J\b\u0010\n\u001a\u00020\u0002H&J\b\u0010\u000b\u001a\u00020\u0002H\u0016R\u001b\u0010\u0011\u001a\u00020\f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00128\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u001bR#\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b \u0010!R*\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010$0#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R'\u0010.\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010$0\u001d8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010!R%\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010/0\u001d8\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010!R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR \u0010J\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010,\u001a\u0004\bI\u0010!R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8\u0006¢\u0006\f\n\u0004\bK\u0010,\u001a\u0004\b4\u0010!R \u0010O\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010,\u001a\u0004\bN\u0010!R\u0017\u0010S\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bP\u00104\u001a\u0004\bQ\u0010RR \u0010V\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010,\u001a\u0004\bU\u0010!R\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0006¢\u0006\f\n\u0004\bW\u0010,\u001a\u0004\bX\u0010!R \u0010]\u001a\b\u0012\u0004\u0012\u00020Z0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010,\u001a\u0004\b\\\u0010!R \u0010`\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010,\u001a\u0004\b_\u0010!R\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0006¢\u0006\f\n\u0004\ba\u0010,\u001a\u0004\bb\u0010!R\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0006¢\u0006\f\n\u0004\bd\u0010,\u001a\u0004\be\u0010!R\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8\u0006¢\u0006\f\n\u0004\bg\u0010,\u001a\u0004\bh\u0010!R\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020Z0\u001d8\u0006¢\u0006\f\n\u0004\bj\u0010,\u001a\u0004\bk\u0010!R\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0006¢\u0006\f\n\u0004\bm\u0010,\u001a\u0004\bn\u0010!R\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8F¢\u0006\u0006\u001a\u0004\bp\u0010!R\u0011\u0010s\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\br\u0010RR\u0011\u0010u\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bt\u0010RR\u0011\u0010w\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bv\u0010RR\u0011\u0010y\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bx\u0010RR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010!R\u0014\u0010\u007f\u001a\u00020|8&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~¨\u0006\u0086\u0001"}, d2 = {"Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "G", "y0", "A0", "", "isFavorite", "F", "u0", "x0", "R", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "a", "Lbg0/d;", ExifInterface.LONGITUDE_WEST, "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "", "b", "Ljava/lang/String;", "U", "()Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/libtapoiotapi/repository/CloudConnectRepository;", "c", ExifInterface.LATITUDE_SOUTH, "()Lcom/tplink/libtapoiotapi/repository/CloudConnectRepository;", "mCloudConnectRepository", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "d", "M", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "e", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.GPS_DIRECTION_TRUE, "()Landroidx/lifecycle/MutableLiveData;", "mCloudConnectStateResultLiveData", "f", "Landroidx/lifecycle/LiveData;", "N", "cloudConnectStateResultLiveData", "Lp20/a;", "g", "O", "cloudConnectSuccessEventLiveData", "i", "Z", "mIsRedPointEventSet", "Landroidx/lifecycle/MediatorLiveData;", "k", "Landroidx/lifecycle/MediatorLiveData;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Landroidx/lifecycle/MediatorLiveData;", "mSettingRedPointLiveData", "", "o", "J", "getRefreshInterval", "()J", "w0", "(J)V", "refreshInterval", "Lio/reactivex/disposables/b;", "p", "Lio/reactivex/disposables/b;", "timerDisposable", "q", "Y", "nickname", "r", "roomLocation", "s", "h0", "isLocationVisible", "v", "s0", "()Z", "isUserRoleTypeDevice", "w", "d0", "isCommonDevice", "x", "f0", "isCommonEnabled", "", "y", "getDeviceShareCount", "deviceShareCount", "z", "Q", "deviceShareCountStr", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "n0", "isSharedDevice", "B", "l0", "isShareDisabled", "H", "P", "deviceAvatar", "I", "c0", "trvDeviceBatteryPercentageImgRes", "L", "b0", "trvDeviceBatteryIconVisible", "a0", "settingRedPointLiveData", "j0", "isNoCloud", "k0", "isNoIoTCloud", "r0", "isTapoSensorDevice", "p0", "isSupportCloudConnect", "q0", "isSupportIoTCloudComponent", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "X", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class IoTDetailBaseViewModel extends AndroidViewModel {
    static final /* synthetic */ fg0.j<Object>[] M = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTDetailBaseViewModel.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTDetailBaseViewModel.class, "mCloudConnectRepository", "getMCloudConnectRepository()Lcom/tplink/libtapoiotapi/repository/CloudConnectRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTDetailBaseViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<Boolean> isSharedDevice;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final LiveData<Boolean> isShareDisabled;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final LiveData<String> deviceAvatar;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final LiveData<Integer> trvDeviceBatteryPercentageImgRes;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final LiveData<Boolean> trvDeviceBatteryIconVisible;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mCloudConnectRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CloudConnectStateResult>> mCloudConnectStateResultLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<zy.n<CloudConnectStateResult>> cloudConnectStateResultLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Boolean>> cloudConnectSuccessEventLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsRedPointEventSet;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> mSettingRedPointLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long refreshInterval;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b timerDisposable;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> nickname;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> roomLocation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isLocationVisible;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean isUserRoleTypeDevice;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isCommonDevice;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isCommonEnabled;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> deviceShareCount;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> deviceShareCountStr;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, CloudConnectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CloudConnectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.CloudConnectRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, CloudConnectRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudConnectRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IoTDetailBaseViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mTPIoTClientManager = new a(iotDeviceContext);
        String deviceIdMD5 = iotDeviceContext.getDeviceIdMD5();
        this.mDeviceIdMD5 = deviceIdMD5 == null ? "" : deviceIdMD5;
        this.mCloudConnectRepository = new b(iotDeviceContext);
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(iotDeviceContext);
        MutableLiveData<zy.n<CloudConnectStateResult>> mutableLiveData = new MutableLiveData<>();
        this.mCloudConnectStateResultLiveData = mutableLiveData;
        this.cloudConnectStateResultLiveData = mutableLiveData;
        LiveData<p20.a<Boolean>> liveDataA0 = S().a0();
        kotlin.jvm.internal.j.g(liveDataA0, "mCloudConnectRepository.…nnectSuccessEventLiveData");
        this.cloudConnectSuccessEventLiveData = liveDataA0;
        this.mSettingRedPointLiveData = new MediatorLiveData<>();
        this.refreshInterval = 20L;
        LiveData<String> map = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.i
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.t0(this.f39275a, (BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…e, it?.deviceModel)\n    }");
        this.nickname = map;
        LiveData<String> map2 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.l
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.v0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…getRoomLocation(it)\n    }");
        this.roomLocation = map2;
        LiveData<Boolean> map3 = Transformations.map(map2, new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.m
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.i0((String) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(roomLocation) {\n    …xtUtils.isEmpty(it)\n    }");
        this.isLocationVisible = map3;
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.isUserRoleTypeDevice = ioTDevice != null ? ioTDevice.isUserRoleTypeDevice() : false;
        LiveData<Boolean> map4 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.n
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.e0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map4, "map(alIoTDeviceLiveData)….isCommonDevice ?: true }");
        this.isCommonDevice = map4;
        LiveData<Boolean> map5 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.o
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.g0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map5, "map(alIoTDeviceLiveData)…upportIoTCloud ?: false }");
        this.isCommonEnabled = map5;
        LiveData<Integer> map6 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.K((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map6, "map(alIoTDeviceLiveData)….size ?: 1) - 1, 0)\n    }");
        this.deviceShareCount = map6;
        LiveData<String> map7 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.c
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.L((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map7, "map(alIoTDeviceLiveData)…       personNumStr\n    }");
        this.deviceShareCountStr = map7;
        LiveData<Boolean> map8 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.d
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.o0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map8, "map(alIoTDeviceLiveData)…TypeDevice ?: false\n    }");
        this.isSharedDevice = map8;
        LiveData<Boolean> map9 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.e
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.m0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map9, "map(alIoTDeviceLiveData)…e\n        } ?: true\n    }");
        this.isShareDisabled = map9;
        LiveData<String> liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.f
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.J((BaseALIoTDevice) obj);
            }
        }));
        kotlin.jvm.internal.j.g(liveDataDistinctUntilChanged, "distinctUntilChanged(\n  …it?.deviceIcon\n        })");
        this.deviceAvatar = liveDataDistinctUntilChanged;
        LiveData<Integer> map10 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.j
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.C0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map10, "map(alIoTDeviceLiveData)…         } ?: 0\n        }");
        this.trvDeviceBatteryPercentageImgRes = map10;
        LiveData<Boolean> map11 = Transformations.map(map10, new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.k
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDetailBaseViewModel.B0((Integer) obj);
            }
        });
        kotlin.jvm.internal.j.g(map11, "map(trvDeviceBatteryPerc…        it != 0\n        }");
        this.trvDeviceBatteryIconVisible = map11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean B0(Integer num) {
        return Boolean.valueOf(num == null || num.intValue() != 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer C0(BaseALIoTDevice baseALIoTDevice) {
        Integer batteryPercentage;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        return Integer.valueOf((ioTSubDevice == null || (batteryPercentage = ioTSubDevice.getBatteryPercentage()) == null) ? 0 : com.tplink.iot.Utils.iot.a0.E(baseALIoTDevice.getDeviceModel(), Integer.valueOf(batteryPercentage.intValue())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.getDeviceIcon();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer K(BaseALIoTDevice baseALIoTDevice) {
        DeviceManagerInfoBean deviceManagerInfo;
        List<TCDeviceUserInfoBean> userInfo;
        return Integer.valueOf(Math.max(((baseALIoTDevice == null || (deviceManagerInfo = baseALIoTDevice.getDeviceManagerInfo()) == null || (userInfo = deviceManagerInfo.getUserInfo()) == null) ? 1 : userInfo.size()) - 1, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String L(BaseALIoTDevice baseALIoTDevice) {
        DeviceManagerInfoBean deviceManagerInfo;
        List<TCDeviceUserInfoBean> userInfo;
        Formatter formatter = new Formatter();
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(Math.max(((baseALIoTDevice == null || (deviceManagerInfo = baseALIoTDevice.getDeviceManagerInfo()) == null || (userInfo = deviceManagerInfo.getUserInfo()) == null) ? 1 : userInfo.size()) - 1, 0));
        Formatter formatter2 = formatter.format(TimeModel.NUMBER_FORMAT, objArr);
        String string = formatter2.toString();
        kotlin.jvm.internal.j.g(string, "fmt.toString()");
        formatter2.close();
        return string;
    }

    private final CloudConnectRepository S() {
        return (CloudConnectRepository) this.mCloudConnectRepository.getValue(this, M[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e0(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isCommonDevice() : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g0(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isSupportIoTCloud() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean i0(String str) {
        return Boolean.valueOf(!TextUtils.isEmpty(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean m0(BaseALIoTDevice baseALIoTDevice) {
        boolean z11 = true;
        if (baseALIoTDevice != null && ((baseALIoTDevice.isSupportIoTCloud() || baseALIoTDevice.getCloudIoTDevice() != null) && !baseALIoTDevice.isUserRoleTypeDevice())) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o0(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isUserRoleTypeDevice() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t0(IoTDetailBaseViewModel this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return com.tplink.iot.Utils.iot.q.h(this$0.getApplication(), baseALIoTDevice != null ? baseALIoTDevice.getDeviceType() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceName() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v0(BaseALIoTDevice baseALIoTDevice) {
        return com.tplink.iot.Utils.iot.q.o(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void A0() {
        io.reactivex.disposables.b bVar = this.timerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final void F(boolean z11) {
        X().updateDeviceCommonDeviceSubscribe(z11).C();
    }

    public final void G() {
        ze0.q<CloudConnectStateResult> qVarW = S().W();
        final yf0.l<CloudConnectStateResult, pf0.j> lVar = new yf0.l<CloudConnectStateResult, pf0.j>() { // from class: com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel$checkCloudConnectStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudConnectStateResult cloudConnectStateResult) {
                invoke2(cloudConnectStateResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudConnectStateResult cloudConnectStateResult) {
                this.this$0.T().postValue(new zy.n<>(0, cloudConnectStateResult));
            }
        };
        ze0.q<CloudConnectStateResult> qVarG = qVarW.G(new df0.g() { // from class: com.tplink.iot.devicecommon.viewmodel.g
            @Override // df0.g
            public final void accept(Object obj) {
                IoTDetailBaseViewModel.H(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel$checkCloudConnectStatus$2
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
                this.this$0.T().postValue(new zy.n<>(1, null));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devicecommon.viewmodel.h
            @Override // df0.g
            public final void accept(Object obj) {
                IoTDetailBaseViewModel.I(lVar2, obj);
            }
        }).L0();
    }

    public final LiveData<BaseALIoTDevice> M() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, M[2]);
    }

    public final LiveData<zy.n<CloudConnectStateResult>> N() {
        return this.cloudConnectStateResultLiveData;
    }

    public final LiveData<p20.a<Boolean>> O() {
        return this.cloudConnectSuccessEventLiveData;
    }

    public final LiveData<String> P() {
        return this.deviceAvatar;
    }

    public LiveData<String> Q() {
        return this.deviceShareCountStr;
    }

    protected final MutableLiveData<zy.n<CloudConnectStateResult>> T() {
        return this.mCloudConnectStateResultLiveData;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: U, reason: from getter */
    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MediatorLiveData<Boolean> V() {
        return this.mSettingRedPointLiveData;
    }

    protected final TPIoTClientManager W() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, M[0]);
    }

    public abstract ThingBaseRepository X();

    public LiveData<String> Y() {
        return this.nickname;
    }

    public final LiveData<String> Z() {
        return this.roomLocation;
    }

    public final LiveData<Boolean> a0() {
        if (!this.mIsRedPointEventSet) {
            this.mIsRedPointEventSet = true;
            x0();
        }
        return this.mSettingRedPointLiveData;
    }

    public final LiveData<Boolean> b0() {
        return this.trvDeviceBatteryIconVisible;
    }

    public final LiveData<Integer> c0() {
        return this.trvDeviceBatteryPercentageImgRes;
    }

    public LiveData<Boolean> d0() {
        return this.isCommonDevice;
    }

    public final LiveData<Boolean> f0() {
        return this.isCommonEnabled;
    }

    public LiveData<Boolean> h0() {
        return this.isLocationVisible;
    }

    public final boolean j0() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.mDeviceIdMD5);
        if (aLIoTDeviceB == null) {
            return true;
        }
        if (aLIoTDeviceB.isSupportIoTCloudComponent()) {
            if (aLIoTDeviceB.getThingDevice() == null) {
                return true;
            }
        } else if (aLIoTDeviceB.getCloudIoTDevice() == null) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.mDeviceIdMD5);
        return aLIoTDeviceB == null || aLIoTDeviceB.getThingDevice() == null;
    }

    public final LiveData<Boolean> l0() {
        return this.isShareDisabled;
    }

    public final LiveData<Boolean> n0() {
        return this.isSharedDevice;
    }

    public final boolean p0() {
        return so.a.d(this.mDeviceIdMD5);
    }

    public LiveData<Boolean> q0() {
        return new MutableLiveData(Boolean.valueOf(so.a.j(this.mDeviceIdMD5)));
    }

    public final boolean r0() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.mDeviceIdMD5);
        if (aLIoTDeviceB == null) {
            return false;
        }
        return aLIoTDeviceB.isTapoSensor();
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final boolean getIsUserRoleTypeDevice() {
        return this.isUserRoleTypeDevice;
    }

    public abstract void u0();

    protected final void w0(long j11) {
        this.refreshInterval = j11;
    }

    public abstract void x0();

    public final void y0() {
        A0();
        if (!X().isHttpTMPAvailable()) {
            u0();
            return;
        }
        ze0.q<Long> qVarC0 = ze0.q.c0(0L, this.refreshInterval, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel$startRefreshTimer$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                if (this.this$0.X().isHttpTMPAvailable()) {
                    this.this$0.u0();
                    return;
                }
                io.reactivex.disposables.b bVar = this.this$0.timerDisposable;
                if (bVar != null) {
                    bVar.dispose();
                }
            }
        };
        this.timerDisposable = qVarC0.M0(new df0.g() { // from class: com.tplink.iot.devicecommon.viewmodel.a
            @Override // df0.g
            public final void accept(Object obj) {
                IoTDetailBaseViewModel.z0(lVar, obj);
            }
        });
    }

    public void R() {
    }
}
