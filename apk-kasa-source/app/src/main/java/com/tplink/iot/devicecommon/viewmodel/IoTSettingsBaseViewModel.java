package com.tplink.iot.devicecommon.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: IoTSettingsBaseViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010l\u001a\u00020k\u0012\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH'J\u0010\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH&J\b\u0010\u0010\u001a\u00020\u0004H&J\b\u0010\u0011\u001a\u00020\u0004H&J \u0010\u0016\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016R\u001b\u0010\u001c\u001a\u00020\u00178DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0019\u001a\u0004\b.\u0010/R#\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0019\u001a\u0004\b2\u00103R\"\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000406058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R%\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004060\r8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u00103R.\u0010C\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020?\u0018\u00010>06058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b@\u00108\u001a\u0004\bA\u0010BR.\u0010F\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020?\u0018\u00010>060\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010;\u001a\u0004\bE\u00103R#\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\r8\u0006¢\u0006\f\n\u0004\bG\u0010;\u001a\u0004\bH\u00103R \u0010M\u001a\b\u0012\u0004\u0012\u00020J0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010;\u001a\u0004\bL\u00103R \u0010P\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010;\u001a\u0004\bO\u00103R \u0010S\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010;\u001a\u0004\bR\u00103R\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\bT\u0010;\u001a\u0004\bU\u00103R \u0010Y\u001a\b\u0012\u0004\u0012\u00020J0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010;\u001a\u0004\bX\u00103R \u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u0010;\u001a\u0004\b[\u00103R\u0017\u0010`\u001a\u00020J8\u0006¢\u0006\f\n\u0004\b]\u0010R\u001a\u0004\b^\u0010_R\u0017\u0010c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\ba\u0010(\u001a\u0004\bb\u0010*R \u0010f\u001a\b\u0012\u0004\u0012\u00020J0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010;\u001a\u0004\be\u00103R \u0010h\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\bg\u00103R\u0011\u0010j\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\bi\u0010_¨\u0006q"}, d2 = {"Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "deviceIdMD5", "Lpf0/j;", "B", "p0", "m0", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "n0", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "P", "O", "", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "groupInfoList", "deviceIdMd5", "M", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "a", "Lbg0/d;", "Y", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libcommonapi/HomeRepository;", "b", "U", "()Lcom/tplink/libcommonapi/HomeRepository;", "homeRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", "c", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", "groupRepository", "d", "Ljava/lang/String;", "X", "()Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "e", ExifInterface.LONGITUDE_WEST, "()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "mComponentProxyRepository", "f", "J", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "Lzy/n;", "g", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mUnbindDeviceListLiveData", "i", "Landroidx/lifecycle/LiveData;", "b0", "unbindDeviceListLiveData", "Lcom/tplink/cloud/bean/common/CloudResult;", "Ljava/lang/Void;", "k", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mAbandonDeviceUserRoleLiveData", "o", "I", "abandonDeviceUserRoleLiveData", "p", ExifInterface.LATITUDE_SOUTH, "groupListLiveData", "", "q", "h0", "isSettingItemDisabled", "r", "K", "avatar", "s", "Z", "nickname", "v", "a0", "roomLocation", "w", "j0", "isSupportFirmware", "x", "R", "fwVersion", "y", "d0", "()Z", "isDeviceUser", "z", "c0", "userManualUrl", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "e0", "isGroupItemDisabled", "N", "deviceInGroupCount", "g0", "isNoCloud", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class IoTSettingsBaseViewModel extends AndroidViewModel {
    static final /* synthetic */ fg0.j<Object>[] H = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTSettingsBaseViewModel.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTSettingsBaseViewModel.class, "homeRepository", "getHomeRepository()Lcom/tplink/libcommonapi/HomeRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTSettingsBaseViewModel.class, "groupRepository", "getGroupRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTSettingsBaseViewModel.class, "mComponentProxyRepository", "getMComponentProxyRepository()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTSettingsBaseViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<Boolean> isGroupItemDisabled;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final LiveData<Integer> deviceInGroupCount;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d homeRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d groupRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mComponentProxyRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<zy.n<pf0.j>> mUnbindDeviceListLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<zy.n<pf0.j>> unbindDeviceListLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<zy.n<CloudResult<Void>>> mAbandonDeviceUserRoleLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<zy.n<CloudResult<Void>>> abandonDeviceUserRoleLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<GroupInfo>> groupListLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSettingItemDisabled;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> avatar;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> nickname;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> roomLocation;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSupportFirmware;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> fwVersion;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final boolean isDeviceUser;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final String userManualUrl;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, HomeRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final HomeRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libcommonapi.HomeRepository, java.lang.Object, s7.a] */
        public b(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), HomeRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HomeRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, GroupRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final GroupRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository, java.lang.Object, s7.a] */
        public c(TPBaseDeviceContext tPBaseDeviceContext) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IoTSettingsBaseViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mTPIoTClientManager = new a(iotDeviceContext);
        this.homeRepository = new b(iotDeviceContext);
        this.groupRepository = new c(iotDeviceContext);
        String deviceIdMD5 = iotDeviceContext.getDeviceIdMD5();
        deviceIdMD5 = deviceIdMD5 == null ? "" : deviceIdMD5;
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mComponentProxyRepository = DelegateUtilsKt.c(iotDeviceContext);
        this.alIoTDeviceLiveData = DelegateUtilsKt.b(Y(), deviceIdMD5);
        SingleLiveEvent<zy.n<pf0.j>> singleLiveEvent = new SingleLiveEvent<>();
        this.mUnbindDeviceListLiveData = singleLiveEvent;
        this.unbindDeviceListLiveData = singleLiveEvent;
        SingleLiveEvent<zy.n<CloudResult<Void>>> singleLiveEvent2 = new SingleLiveEvent<>();
        this.mAbandonDeviceUserRoleLiveData = singleLiveEvent2;
        this.abandonDeviceUserRoleLiveData = singleLiveEvent2;
        MutableLiveData<List<GroupInfo>> mutableLiveDataJ = T().J();
        kotlin.jvm.internal.j.g(mutableLiveDataJ, "groupRepository.groupInfoListLiveData");
        this.groupListLiveData = mutableLiveDataJ;
        LiveData<Boolean> map = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.y
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTSettingsBaseViewModel.i0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ypeDevice\n        }\n    }");
        this.isSettingItemDisabled = map;
        LiveData<Integer> map2 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.z
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTSettingsBaseViewModel.F(this.f39284a, (BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…iceAvatarImgRes(it)\n    }");
        this.avatar = map2;
        LiveData<String> map3 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.a0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTSettingsBaseViewModel.l0(this.f39272a, (BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(alIoTDeviceLiveData)…e, it?.deviceModel)\n    }");
        this.nickname = map3;
        LiveData<String> map4 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.b0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTSettingsBaseViewModel.o0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map4, "map(alIoTDeviceLiveData)…getRoomLocation(it)\n    }");
        this.roomLocation = map4;
        LiveData<Boolean> map5 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.c0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTSettingsBaseViewModel.k0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map5, "map(alIoTDeviceLiveData)…rtFirmware ?: false\n    }");
        this.isSupportFirmware = map5;
        LiveData<String> map6 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.d0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTSettingsBaseViewModel.H((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map6, "map(alIoTDeviceLiveData) { it?.deviceFwVer ?: \"\" }");
        this.fwVersion = map6;
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.isDeviceUser = ioTDevice != null ? ioTDevice.isUserRoleTypeDevice() : false;
        this.userManualUrl = tq.b.d(iotDeviceContext.getIoTDevice());
        LiveData<Boolean> map7 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.t
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTSettingsBaseViewModel.f0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map7, "map(alIoTDeviceLiveData)…tIoTCloud\n        }\n    }");
        this.isGroupItemDisabled = map7;
        LiveData<Integer> map8 = Transformations.map(mutableLiveDataJ, new Function() { // from class: com.tplink.iot.devicecommon.viewmodel.u
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTSettingsBaseViewModel.G(this.f39280a, (List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map8, "map(groupListLiveData) {…MD5)\n        } ?: 0\n    }");
        this.deviceInGroupCount = map8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(IoTSettingsBaseViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mAbandonDeviceUserRoleLiveData.setValue(new zy.n<>(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer F(IoTSettingsBaseViewModel this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return Integer.valueOf(this$0.L(baseALIoTDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer G(IoTSettingsBaseViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List<GroupInfo> value = this$0.groupListLiveData.getValue();
        return Integer.valueOf(value != null ? this$0.M(value, this$0.mDeviceIdMD5) : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String H(BaseALIoTDevice baseALIoTDevice) {
        String deviceFwVer = baseALIoTDevice != null ? baseALIoTDevice.getDeviceFwVer() : null;
        return deviceFwVer == null ? "" : deviceFwVer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean f0(BaseALIoTDevice baseALIoTDevice) {
        boolean z11 = true;
        if (baseALIoTDevice != null && baseALIoTDevice.isSupportIoTCloud()) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean i0(BaseALIoTDevice baseALIoTDevice) {
        boolean z11 = true;
        if (baseALIoTDevice != null && baseALIoTDevice.isSupportIoTCloud() && !baseALIoTDevice.isUserRoleTypeDevice()) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean k0(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        return Boolean.valueOf(localIoTBaseDevice != null ? localIoTBaseDevice.isSupportFirmware() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l0(IoTSettingsBaseViewModel this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return com.tplink.iot.Utils.iot.q.h(this$0.getApplication(), baseALIoTDevice != null ? baseALIoTDevice.getDeviceType() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceName() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o0(BaseALIoTDevice baseALIoTDevice) {
        return com.tplink.iot.Utils.iot.q.o(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void B(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ze0.a aVarL = U().f(kotlin.collections.q.d(deviceIdMD5)).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.devicecommon.viewmodel.w
            @Override // df0.a
            public final void run() {
                IoTSettingsBaseViewModel.C(this.f39282a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel$abandonDeviceUserRole$2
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
                if (th2 instanceof CloudException) {
                    this.this$0.V().setValue(new zy.n<>(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0.V().setValue(new zy.n<>(1, null));
                }
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devicecommon.viewmodel.x
            @Override // df0.g
            public final void accept(Object obj) {
                IoTSettingsBaseViewModel.D(lVar, obj);
            }
        }).C();
    }

    public LiveData<zy.n<CloudResult<Void>>> I() {
        return this.abandonDeviceUserRoleLiveData;
    }

    public final LiveData<BaseALIoTDevice> J() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, H[4]);
    }

    public LiveData<Integer> K() {
        return this.avatar;
    }

    @DrawableRes
    public abstract int L(BaseALIoTDevice baseALIoTDevice);

    public int M(List<? extends GroupInfo> groupInfoList, String deviceIdMd5) {
        kotlin.jvm.internal.j.h(groupInfoList, "groupInfoList");
        int i11 = 0;
        if (!groupInfoList.isEmpty() && !TextUtils.isEmpty(deviceIdMd5)) {
            BaseALIoTDevice baseALIoTDeviceS1 = Y().s1(deviceIdMd5);
            if (baseALIoTDeviceS1 == null) {
                return 0;
            }
            String deviceId = baseALIoTDeviceS1.getDeviceId();
            if (TextUtils.isEmpty(deviceId)) {
                return 0;
            }
            Iterator<? extends GroupInfo> it = groupInfoList.iterator();
            while (it.hasNext()) {
                List<String> thingNames = it.next().getThingNames();
                if (thingNames != null && (!thingNames.isEmpty()) && thingNames.contains(deviceId)) {
                    i11++;
                }
            }
        }
        return i11;
    }

    public LiveData<Integer> N() {
        return this.deviceInGroupCount;
    }

    public abstract void O();

    public abstract void P();

    public abstract LiveData<ThingFirmware> Q();

    public LiveData<String> R() {
        return this.fwVersion;
    }

    public final LiveData<List<GroupInfo>> S() {
        return this.groupListLiveData;
    }

    protected final GroupRepository T() {
        return (GroupRepository) this.groupRepository.getValue(this, H[2]);
    }

    protected final HomeRepository U() {
        return (HomeRepository) this.homeRepository.getValue(this, H[1]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final SingleLiveEvent<zy.n<CloudResult<Void>>> V() {
        return this.mAbandonDeviceUserRoleLiveData;
    }

    protected final IoTComponentProxyRepository W() {
        return (IoTComponentProxyRepository) this.mComponentProxyRepository.getValue(this, H[3]);
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    protected final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    protected final TPIoTClientManager Y() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, H[0]);
    }

    public LiveData<String> Z() {
        return this.nickname;
    }

    public final LiveData<String> a0() {
        return this.roomLocation;
    }

    public final LiveData<zy.n<pf0.j>> b0() {
        return this.unbindDeviceListLiveData;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final String getUserManualUrl() {
        return this.userManualUrl;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final boolean getIsDeviceUser() {
        return this.isDeviceUser;
    }

    public LiveData<Boolean> e0() {
        return this.isGroupItemDisabled;
    }

    public final boolean g0() {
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

    public LiveData<Boolean> h0() {
        return this.isSettingItemDisabled;
    }

    public LiveData<Boolean> j0() {
        return this.isSupportFirmware;
    }

    public final void m0() {
        ALIoTDevice ioTDevice = TPIoTClientManager.M1(this.mDeviceIdMD5).getIoTDevice();
        if (ioTDevice != null) {
            n0(ioTDevice);
        }
    }

    public abstract void n0(BaseALIoTDevice baseALIoTDevice);

    public final void p0(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        uo.n.C(J().getValue());
        ze0.q<Boolean> qVarO0 = U().q(deviceIdMD5).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel$unbindDeviceList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.mUnbindDeviceListLiveData.setValue(new zy.n(0, null));
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devicecommon.viewmodel.s
            @Override // df0.g
            public final void accept(Object obj) {
                IoTSettingsBaseViewModel.q0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel$unbindDeviceList$2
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
                if (th2 instanceof CloudException) {
                    this.this$0.mUnbindDeviceListLiveData.setValue(new zy.n(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0.mUnbindDeviceListLiveData.setValue(new zy.n(1, null));
                }
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devicecommon.viewmodel.v
            @Override // df0.g
            public final void accept(Object obj) {
                IoTSettingsBaseViewModel.r0(lVar2, obj);
            }
        }).L0();
    }
}
