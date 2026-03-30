package com.tplink.iot.devices.featuredactions.viewmodel.base;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iab.beans.SubscriptionState;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLocation;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import df0.g;
import fg0.j;
import g80.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;
import yf0.p;
import yq.FeaturedActionDeviceInfo;
import ze0.q;

/* JADX INFO: compiled from: AbstractFeaturedActionViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010o\u001a\u00020n\u0012\n\u0010q\u001a\u0006\u0012\u0002\b\u00030p¢\u0006\u0004\br\u0010sJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J(\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0014\u0010\u0012\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010J@\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u0017H\u0004J@\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00182\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u0017H\u0004J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0013H\u0004J\b\u0010!\u001a\u00020 H\u0004J\u0012\u0010\"\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0004J\b\u0010$\u001a\u00020#H\u0004J\u0012\u0010%\u001a\u00020\u00182\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0004J\u001b\u0010(\u001a\u00020\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0&¢\u0006\u0004\b(\u0010)J\b\u0010+\u001a\u00020*H\u0004J\u0010\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\u0013H\u0004J(\u00105\u001a\u0002042\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/2\u0006\u00102\u001a\u00020/2\u0006\u00103\u001a\u00020/H\u0004J\u0018\u00109\u001a\u0002082\u0006\u00106\u001a\u00020-2\u0006\u00107\u001a\u000204H\u0004J\u0010\u0010;\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u001aH\u0004R\u001b\u0010A\u001a\u00020<8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bI\u0010JR\u0019\u0010P\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR%\u0010V\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00100Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR#\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010>\u001a\u0004\bX\u0010UR(\u0010`\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020/\u0018\u00010[0Z8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R%\u0010c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020/\u0018\u00010[0Q8\u0006¢\u0006\f\n\u0004\ba\u0010S\u001a\u0004\bb\u0010UR0\u0010h\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050dj\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0005`e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\"\u0010j\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00100Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010]R%\u0010m\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00100Q8\u0006¢\u0006\f\n\u0004\bk\u0010S\u001a\u0004\bl\u0010U¨\u0006t"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "X", "J", "Lyq/c;", "deviceInfo", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "cachedFw", "Lze0/q;", StreamControlType.REQUEST, "Y", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "R", "", "devices", "b0", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "Lkotlin/Function2;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "configThingAction", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "thingAction", "configThingTrigger", "z", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/iot/cloud/bean/smart/common/SmartTrigger;", ExifInterface.LONGITUDE_WEST, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/iot/cloud/bean/smart/common/SmartAction;", ExifInterface.LATITUDE_SOUTH, "U", "", "smarts", "v", "([Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;)V", "Lze0/f;", "D", "days", "", "B", "", "startHourIn24", "startMin", "endHourIn24", "endMin", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTimeSetting;", "y", "daysOfWeek", "timeSetting", "Lcom/tplink/iot/cloud/bean/smart/common/SmartPeriodSetting;", "w", "smartInfo", "a0", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "a", "Lbg0/d;", "Q", "()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "b", "P", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "c", "O", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "mSmartRepository", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "M", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mALIoTDevice", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", "C", "()Landroidx/lifecycle/LiveData;", "allDeviceListLiveData", "f", "getMBaseALIoTDeviceLiveData", "mBaseALIoTDeviceLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "g", "Landroidx/lifecycle/MutableLiveData;", "N", "()Landroidx/lifecycle/MutableLiveData;", "mApplyFeaturedActionEvent", "i", "I", "applyFeaturedActionEvent", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "mFeaturedActionDeviceInfoMap", "o", "mFeaturedActionDevicesLiveData", "p", "L", "featuredActionDevicesLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "baseDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractFeaturedActionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f40025q = {m.h(new PropertyReference1Impl(AbstractFeaturedActionViewModel.class, "mThingCloudRepository", "getMThingCloudRepository()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", 0)), m.h(new PropertyReference1Impl(AbstractFeaturedActionViewModel.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), m.h(new PropertyReference1Impl(AbstractFeaturedActionViewModel.class, "mSmartRepository", "getMSmartRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", 0)), m.h(new PropertyReference1Impl(AbstractFeaturedActionViewModel.class, "mBaseALIoTDeviceLiveData", "getMBaseALIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mThingCloudRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mSmartRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final BaseALIoTDevice mALIoTDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<BaseALIoTDevice>> allDeviceListLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mBaseALIoTDeviceLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mApplyFeaturedActionEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> applyFeaturedActionEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, FeaturedActionDeviceInfo> mFeaturedActionDeviceInfoMap;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<FeaturedActionDeviceInfo>> mFeaturedActionDevicesLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<FeaturedActionDeviceInfo>> featuredActionDevicesLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, ThingCloudRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ThingCloudRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libiotcloud.repository.ThingCloudRepository, java.lang.Object, s7.a] */
        public a() {
            ?? A = s7.b.a(u10.a.g(), ThingCloudRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(TPAppCloudC…text(), REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThingCloudRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, TPIoTClientManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TPIoTClientManager mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager, java.lang.Object, s7.a] */
        public b() {
            ?? A = s7.b.a(u10.a.g(), TPIoTClientManager.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(TPAppCloudC…text(), REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TPIoTClientManager getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, SmartRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SmartRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository, java.lang.Object, s7.a] */
        public c() {
            ?? A = s7.b.a(u10.a.g(), SmartRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(TPAppCloudC…text(), REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractFeaturedActionViewModel(Application application, TPBaseDeviceContext<?> baseDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(baseDeviceContext, "baseDeviceContext");
        this.mThingCloudRepository = new a();
        this.mTPIoTClientManager = new b();
        this.mSmartRepository = new c();
        this.mALIoTDevice = baseDeviceContext.getIoTDevice();
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = P().Q0();
        kotlin.jvm.internal.j.g(mutableLiveDataQ0, "mTPIoTClientManager.allIoTDeviceLiveData");
        this.allDeviceListLiveData = mutableLiveDataQ0;
        this.mBaseALIoTDeviceLiveData = DelegateUtilsKt.a(baseDeviceContext);
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mApplyFeaturedActionEvent = mutableLiveData;
        this.applyFeaturedActionEvent = mutableLiveData;
        this.mFeaturedActionDeviceInfoMap = new HashMap<>();
        MutableLiveData<List<FeaturedActionDeviceInfo>> mutableLiveData2 = new MutableLiveData<>();
        this.mFeaturedActionDevicesLiveData = mutableLiveData2;
        this.featuredActionDevicesLiveData = mutableLiveData2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e E(final AbstractFeaturedActionViewModel this$0, ze0.a upstream) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(upstream, "upstream");
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel$getApplyCompletableTransformer$1$1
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
                this.this$0.N().postValue(new p20.a<>(-100));
            }
        };
        ze0.a aVarL = upstream.o(new g() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.c
            @Override // df0.g
            public final void accept(Object obj) {
                AbstractFeaturedActionViewModel.F(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.d
            @Override // df0.a
            public final void run() {
                AbstractFeaturedActionViewModel.G(this.f40043a);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel$getApplyCompletableTransformer$1$3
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
                int iA = u.a(th2);
                if (iA == -1) {
                    iA = SubscriptionState.ACKNOWLEDGEMENT_ERROR;
                }
                this.this$0.N().postValue(new p20.a<>(Integer.valueOf(iA)));
            }
        };
        return aVarL.m(new g() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.e
            @Override // df0.g
            public final void accept(Object obj) {
                AbstractFeaturedActionViewModel.H(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(AbstractFeaturedActionViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mApplyFeaturedActionEvent.postValue(new p20.a<>(-200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void J() {
        for (FeaturedActionDeviceInfo deviceInfo : new ArrayList(this.mFeaturedActionDeviceInfoMap.values())) {
            final BaseALIoTDevice device = deviceInfo.getDevice();
            if (!deviceInfo.getIsSupport() && device.isOnline()) {
                if (device.isCamera() || device.isCameraHub()) {
                    FirmwareRepository firmwareRepository = (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(device.getDeviceIdMD5(), FirmwareRepository.class);
                    q<LatestFirmwareInfo> qVarU = firmwareRepository.U();
                    final l<LatestFirmwareInfo, ThingFirmware> lVar = new l<LatestFirmwareInfo, ThingFirmware>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel$getDevicesLatestFirmwareInfo$request$1
                        {
                            super(1);
                        }

                        @Override // yf0.l
                        public final ThingFirmware invoke(LatestFirmwareInfo it) {
                            kotlin.jvm.internal.j.h(it, "it");
                            return g20.a.a(device, it);
                        }
                    };
                    q<ThingFirmware> request = qVarU.i0(new df0.l() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.b
                        @Override // df0.l
                        public final Object apply(Object obj) {
                            return AbstractFeaturedActionViewModel.K(lVar, obj);
                        }
                    });
                    LatestFirmwareInfo value = firmwareRepository.X().getValue();
                    ThingFirmware thingFirmwareA = value != null ? g20.a.a(device, value) : null;
                    kotlin.jvm.internal.j.g(deviceInfo, "deviceInfo");
                    kotlin.jvm.internal.j.g(request, "request");
                    Y(deviceInfo, thingFirmwareA, request);
                } else {
                    String deviceIdMD5 = device.getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
                    ThingBaseRepository thingBaseRepositoryI = c30.b.i(deviceIdMD5);
                    if (thingBaseRepositoryI instanceof AbstractThingRepository) {
                        kotlin.jvm.internal.j.g(deviceInfo, "deviceInfo");
                        AbstractThingRepository abstractThingRepository = (AbstractThingRepository) thingBaseRepositoryI;
                        ThingFirmware value2 = abstractThingRepository.getFirmwareLatestInfoData().getValue();
                        q<ThingFirmware> firmwareLatestInfo = abstractThingRepository.getFirmwareLatestInfo();
                        kotlin.jvm.internal.j.g(firmwareLatestInfo, "repo.firmwareLatestInfo");
                        Y(deviceInfo, value2, firmwareLatestInfo);
                    } else if (thingBaseRepositoryI instanceof AbstractSubThingRepository) {
                        kotlin.jvm.internal.j.g(deviceInfo, "deviceInfo");
                        AbstractSubThingRepository abstractSubThingRepository = (AbstractSubThingRepository) thingBaseRepositoryI;
                        ThingFirmware value3 = abstractSubThingRepository.C1().getValue();
                        q<ThingFirmware> firmwareLatestInfo2 = abstractSubThingRepository.getFirmwareLatestInfo();
                        kotlin.jvm.internal.j.g(firmwareLatestInfo2, "repo.firmwareLatestInfo");
                        Y(deviceInfo, value3, firmwareLatestInfo2);
                    }
                }
            }
        }
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThingFirmware K(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ThingFirmware) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X() {
        this.mFeaturedActionDevicesLiveData.postValue(new ArrayList(this.mFeaturedActionDeviceInfoMap.values()));
    }

    private final void Y(final FeaturedActionDeviceInfo featuredActionDeviceInfo, ThingFirmware thingFirmware, q<ThingFirmware> qVar) {
        if (thingFirmware != null) {
            featuredActionDeviceInfo.d(thingFirmware);
        }
        final l<ThingFirmware, pf0.j> lVar = new l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel$setFirmwareByCacheOrRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware2) {
                invoke2(thingFirmware2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware2) {
                featuredActionDeviceInfo.d(thingFirmware2);
                this.X();
            }
        };
        qVar.G(new g() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.f
            @Override // df0.g
            public final void accept(Object obj) {
                AbstractFeaturedActionViewModel.Z(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    protected final SmartInfo A(String title, SmartThingTrigger thingTrigger, List<? extends BaseALIoTDevice> devices, p<? super SmartThingAction, ? super BaseALIoTDevice, pf0.j> configThingAction) {
        kotlin.jvm.internal.j.h(title, "title");
        kotlin.jvm.internal.j.h(thingTrigger, "thingTrigger");
        kotlin.jvm.internal.j.h(devices, "devices");
        kotlin.jvm.internal.j.h(configThingAction, "configThingAction");
        SmartInfo smartInfoT = T(title);
        SmartTrigger smartTriggerW = W();
        smartTriggerW.setThings(r.n(thingTrigger));
        smartInfoT.setTriggerSetting(smartTriggerW);
        SmartAction smartActionS = S();
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : devices) {
            SmartThingAction smartThingActionU = U(baseALIoTDevice);
            configThingAction.mo6invoke(smartThingActionU, baseALIoTDevice);
            arrayList.add(smartThingActionU);
        }
        smartActionS.setThings(arrayList);
        smartInfoT.setActionSetting(smartActionS);
        return smartInfoT;
    }

    protected final byte B(String days) {
        kotlin.jvm.internal.j.h(days, "days");
        try {
            return (byte) Integer.parseInt(days, kotlin.text.b.a(2));
        } catch (Exception unused) {
            return (byte) 127;
        }
    }

    public final LiveData<List<BaseALIoTDevice>> C() {
        return this.allDeviceListLiveData;
    }

    protected final ze0.f D() {
        return new ze0.f() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.base.a
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return AbstractFeaturedActionViewModel.E(this.f40040a, aVar);
            }
        };
    }

    public final LiveData<p20.a<Integer>> I() {
        return this.applyFeaturedActionEvent;
    }

    public final LiveData<List<FeaturedActionDeviceInfo>> L() {
        return this.featuredActionDevicesLiveData;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final BaseALIoTDevice getMALIoTDevice() {
        return this.mALIoTDevice;
    }

    protected final MutableLiveData<p20.a<Integer>> N() {
        return this.mApplyFeaturedActionEvent;
    }

    protected final SmartRepository O() {
        return (SmartRepository) this.mSmartRepository.getValue(this, f40025q[2]);
    }

    protected final TPIoTClientManager P() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, f40025q[1]);
    }

    protected final ThingCloudRepository Q() {
        return (ThingCloudRepository) this.mThingCloudRepository.getValue(this, f40025q[0]);
    }

    public final ThingModel R(BaseALIoTDevice device) {
        ThingDevice thingDevice;
        String thingModelId;
        ThingModel thingModel;
        ThingModel thingModelX0 = null;
        if (device == null) {
            return null;
        }
        TPBaseDeviceContext tPBaseDeviceContextY0 = device instanceof ALCameraDevice ? TPIoTClientManager.Y0(((ALCameraDevice) device).getDeviceIdMD5()) : device instanceof ALIoTDevice ? TPIoTClientManager.M1(((ALIoTDevice) device).getDeviceIdMD5()) : device instanceof ALKasaDevice ? TPIoTClientManager.C1(((ALKasaDevice) device).getDeviceIdMD5()) : device instanceof ALRobotDevice ? TPIoTClientManager.I1(((ALRobotDevice) device).getDeviceIdMD5()) : null;
        if (tPBaseDeviceContextY0 != null && (thingModel = tPBaseDeviceContextY0.getThingModel()) != null) {
            return thingModel;
        }
        if (tPBaseDeviceContextY0 != null && (thingDevice = tPBaseDeviceContextY0.getThingDevice()) != null && (thingModelId = thingDevice.getThingModelId()) != null) {
            thingModelX0 = Q().x0(thingModelId);
        }
        return thingModelX0;
    }

    protected final SmartAction S() {
        SmartAction smartAction = new SmartAction();
        smartAction.setSmarts(null);
        smartAction.setThings(null);
        return smartAction;
    }

    protected final SmartInfo T(String title) {
        kotlin.jvm.internal.j.h(title, "title");
        SmartInfo smartInfo = new SmartInfo();
        smartInfo.setId(O().k0());
        smartInfo.setName(title);
        smartInfo.setAvatarUrl(SmartRepository.F[1]);
        smartInfo.setEnabled(true);
        SmartLocation smartLocation = new SmartLocation();
        TimeZone timeZone = TimeZone.getDefault();
        smartLocation.setRegion(timeZone.getID());
        smartLocation.setTimeDiff(Integer.valueOf((timeZone.getRawOffset() / 1000) / 60));
        smartInfo.setAppLocationInfo(smartLocation);
        smartInfo.setEffectivePeriod(new SmartPeriodSetting("ALL_DAY", (byte) 127));
        return smartInfo;
    }

    protected final SmartThingAction U(BaseALIoTDevice device) {
        String deviceName;
        String avatarUrl;
        SmartThingAction smartThingAction = new SmartThingAction();
        String deviceIcon = null;
        smartThingAction.setThingName(device != null ? device.getDeviceId() : null);
        smartThingAction.setCategory(device != null ? device.getCategory() : null);
        smartThingAction.setDeviceType(device != null ? device.getDeviceType() : null);
        smartThingAction.setHwVer(device != null ? device.getDeviceHwVer() : null);
        smartThingAction.setModel(device != null ? device.getDeviceModel() : null);
        ThingInfo thingInfoI0 = O().i0(device != null ? device.getDeviceId() : null);
        if (thingInfoI0 == null || (deviceName = thingInfoI0.getNickname()) == null) {
            deviceName = device != null ? device.getDeviceName() : null;
        }
        smartThingAction.setNickname(deviceName);
        if (thingInfoI0 != null && (avatarUrl = thingInfoI0.getAvatarUrl()) != null) {
            deviceIcon = avatarUrl;
        } else if (device != null) {
            deviceIcon = device.getDeviceIcon();
        }
        smartThingAction.setAvatarUrl(deviceIcon);
        smartThingAction.setSubThing(thingInfoI0 != null ? thingInfoI0.isSubThing() : device != null ? device.isSubDevice() : false);
        return smartThingAction;
    }

    protected final SmartThingTrigger V(BaseALIoTDevice device) {
        String deviceName;
        String avatarUrl;
        SmartThingTrigger smartThingTrigger = new SmartThingTrigger();
        String deviceIcon = null;
        smartThingTrigger.setThingName(device != null ? device.getDeviceId() : null);
        smartThingTrigger.setCategory(device != null ? device.getCategory() : null);
        ThingInfo thingInfoI0 = O().i0(device != null ? device.getDeviceId() : null);
        if (thingInfoI0 == null || (deviceName = thingInfoI0.getNickname()) == null) {
            deviceName = device != null ? device.getDeviceName() : null;
        }
        smartThingTrigger.setNickname(deviceName);
        if (thingInfoI0 != null && (avatarUrl = thingInfoI0.getAvatarUrl()) != null) {
            deviceIcon = avatarUrl;
        } else if (device != null) {
            deviceIcon = device.getDeviceIcon();
        }
        smartThingTrigger.setAvatarUrl(deviceIcon);
        smartThingTrigger.setSubThing(thingInfoI0 != null ? thingInfoI0.isSubThing() : device != null ? device.isSubDevice() : false);
        return smartThingTrigger;
    }

    protected final SmartTrigger W() {
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setManual(false);
        smartTrigger.setCondition((byte) 0);
        smartTrigger.setSchedules(null);
        smartTrigger.setThings(null);
        return smartTrigger;
    }

    protected final void a0(SmartInfo smartInfo) {
        kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
        String strI = h.i(smartInfo);
        if (strI.length() == 0) {
            strI = SmartRepository.F[1];
        }
        smartInfo.setAvatarUrl(strI);
    }

    public final void b0(List<FeaturedActionDeviceInfo> devices) {
        kotlin.jvm.internal.j.h(devices, "devices");
        this.mFeaturedActionDeviceInfoMap.clear();
        for (FeaturedActionDeviceInfo featuredActionDeviceInfo : devices) {
            HashMap<String, FeaturedActionDeviceInfo> map = this.mFeaturedActionDeviceInfoMap;
            String deviceIdMD5 = featuredActionDeviceInfo.getDevice().getDeviceIdMD5();
            kotlin.jvm.internal.j.g(deviceIdMD5, "deviceInfo.device.deviceIdMD5");
            map.put(deviceIdMD5, featuredActionDeviceInfo);
        }
        J();
        X();
    }

    public final void v(SmartInfo[] smarts) {
        kotlin.jvm.internal.j.h(smarts, "smarts");
        ArrayList arrayList = new ArrayList(smarts.length);
        for (SmartInfo smartInfo : smarts) {
            a0(smartInfo);
            arrayList.add(O().Y(smartInfo));
        }
        ze0.a.s(arrayList).f(D()).C();
    }

    protected final SmartPeriodSetting w(byte daysOfWeek, SmartTimeSetting timeSetting) {
        kotlin.jvm.internal.j.h(timeSetting, "timeSetting");
        return new SmartPeriodSetting("CUSTOM", daysOfWeek, timeSetting);
    }

    protected final SmartTimeSetting y(int startHourIn24, int startMin, int endHourIn24, int endMin) {
        SmartTimeSetting smartTimeSetting = new SmartTimeSetting();
        smartTimeSetting.setStartTime((startHourIn24 * 60) + startMin);
        smartTimeSetting.setEndTime((endHourIn24 * 60) + endMin);
        return smartTimeSetting;
    }

    protected final SmartInfo z(String title, SmartThingAction thingAction, List<? extends BaseALIoTDevice> devices, p<? super SmartThingTrigger, ? super BaseALIoTDevice, pf0.j> configThingTrigger) {
        kotlin.jvm.internal.j.h(title, "title");
        kotlin.jvm.internal.j.h(thingAction, "thingAction");
        kotlin.jvm.internal.j.h(devices, "devices");
        kotlin.jvm.internal.j.h(configThingTrigger, "configThingTrigger");
        SmartInfo smartInfoT = T(title);
        SmartAction smartActionS = S();
        smartActionS.setThings(r.n(thingAction));
        smartInfoT.setActionSetting(smartActionS);
        SmartTrigger smartTriggerW = W();
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : devices) {
            SmartThingTrigger smartThingTriggerV = V(baseALIoTDevice);
            configThingTrigger.mo6invoke(smartThingTriggerV, baseALIoTDevice);
            arrayList.add(smartThingTriggerV);
        }
        smartTriggerW.setThings(arrayList);
        smartInfoT.setTriggerSetting(smartTriggerW);
        return smartInfoT;
    }
}
