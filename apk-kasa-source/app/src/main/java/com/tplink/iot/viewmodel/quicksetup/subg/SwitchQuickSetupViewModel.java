package com.tplink.iot.viewmodel.quicksetup.subg;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.params.SubThingQuickSetupInfoListParams;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchButton;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubModel;
import com.tplink.libtapoiotapi.repository.child.SubGQuickSetupRepository;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: SwitchQuickSetupViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002:=B\u0013\u0012\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\f\u0010\u000b\u001a\u00020\n*\u00020\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\bH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0002J\b\u0010\u0013\u001a\u00020\bH\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\bH\u0002J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\b\u0010\u001a\u001a\u00020\bH\u0002J\b\u0010\u001b\u001a\u00020\bH\u0002J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u001d\u001a\u00020\bH\u0002J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\fH\u0002J\b\u0010!\u001a\u00020\bH\u0002J\b\u0010\"\u001a\u00020\bH\u0002J\u0010\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#J\u000e\u0010&\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010#J\u0016\u0010*\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020#J\u000e\u0010+\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010-\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020#J\u000e\u0010.\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u00100\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010/\u001a\u00020#J\u000e\u00101\u001a\u00020\b2\u0006\u0010/\u001a\u00020#J\u0006\u00102\u001a\u00020#J\u0006\u00103\u001a\u00020\bJ\u0006\u00104\u001a\u00020\bJ\u0006\u00105\u001a\u00020\bJ\u0006\u00106\u001a\u00020\bR0\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020807j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000208`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R0\u0010>\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n07j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010A\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010E\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010@R\u0016\u0010H\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR \u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR#\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180J0N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\"\u0010Y\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u00010\f0\f0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010LR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020\f0N8\u0006¢\u0006\f\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010RR\u001e\u0010`\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0016\u0010h\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010GR\u0016\u0010j\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010GR\u001b\u0010p\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001b\u0010v\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010s\u001a\u0004\by\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010m\u001a\u0004\b~\u0010\u007f¨\u0006\u0086\u0001"}, d2 = {"Lcom/tplink/iot/viewmodel/quicksetup/subg/SwitchQuickSetupViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton;", "button", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "iotSubDevice", "Lcom/tplink/libiotcloud/bean/ThingDevice;", "thingDevice", "Lpf0/j;", "Z0", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SwitchQuickSetupViewModel$a;", "U0", "", "findType", "S0", "K0", "H0", "X", "i0", "n0", "j0", "E0", "Y", "Lze0/q;", "", "C0", ExifInterface.LONGITUDE_WEST, "y0", "Y0", "A0", "e0", "errorCode", "z0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "U", "", "deviceId", "T0", "g0", "deviceIdMD5", "P0", AppMeasurementSdk.ConditionalUserProperty.NAME, "G0", "h0", "avatar", "F0", "f0", FirebaseAnalytics.Param.LOCATION, "Q0", "R0", "r0", "B0", "c0", ExifInterface.GPS_DIRECTION_TRUE, "V0", "Ljava/util/HashMap;", "Lcom/tplink/libtapoiotnetwork/common/ALIoTDevice;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "mButtonDeviceMap", "b", "mButtonSetupInfoMap", "c", "Ljava/lang/String;", "mLocationForAllButtons", "d", "mSwitchDeviceId", "e", "mHubDeviceIdMD5", "f", "Z", "mIsCameraHub", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "g", "Landroidx/lifecycle/MutableLiveData;", "mSetQuickSetupInfoEvent", "Landroidx/lifecycle/LiveData;", "i", "Landroidx/lifecycle/LiveData;", "x0", "()Landroidx/lifecycle/LiveData;", "setQuickSetupInfoEvent", "k", "I", "mRetryCount", "kotlin.jvm.PlatformType", "o", "mRetryCountLiveData", "p", "w0", "retryCountLiveData", "Lio/reactivex/subjects/ReplaySubject;", "q", "Lio/reactivex/subjects/ReplaySubject;", "mFindSubject", "Lio/reactivex/disposables/b;", "r", "Lio/reactivex/disposables/b;", "mLocalFindDeviceDisposable", "s", "mCloudFindDeviceDisposable", "v", "mIsCloudFindFinish", "w", "mIsLocalFindFinish", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "x", "Lbg0/d;", "v0", "()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "Lcom/tplink/libtapoiotapi/repository/child/SubGQuickSetupRepository;", "y", "Lpf0/f;", "t0", "()Lcom/tplink/libtapoiotapi/repository/child/SubGQuickSetupRepository;", "mSubGRepository", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubChildControlRepository;", "z", "s0", "()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubChildControlRepository;", "mCameraHubRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "u0", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "B", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchQuickSetupViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final HashMap<SwitchButton, ALIoTDevice> mButtonDeviceMap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final HashMap<SwitchButton, ButtonSetupInfo> mButtonSetupInfoMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mLocationForAllButtons;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mSwitchDeviceId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mHubDeviceIdMD5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsCameraHub;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mSetQuickSetupInfoEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Boolean>> setQuickSetupInfoEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mRetryCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mRetryCountLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> retryCountLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ReplaySubject<Integer> mFindSubject;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mLocalFindDeviceDisposable;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mCloudFindDeviceDisposable;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean mIsCloudFindFinish;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean mIsLocalFindFinish;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mThingCloudRepository;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSubGRepository;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCameraHubRepository;
    static final /* synthetic */ fg0.j<Object>[] H = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(SwitchQuickSetupViewModel.class, "mThingCloudRepository", "getMThingCloudRepository()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SwitchQuickSetupViewModel.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0))};

    /* JADX INFO: renamed from: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$a, reason: from toString */
    /* JADX INFO: compiled from: SwitchQuickSetupViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/viewmodel/quicksetup/subg/SwitchQuickSetupViewModel$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", AppMeasurementSdk.ConditionalUserProperty.NAME, "c", "avatar", "getLocation", "d", FirebaseAnalytics.Param.LOCATION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final /* data */ class ButtonSetupInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private String name;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private String avatar;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private String location;

        public ButtonSetupInfo() {
            this(null, null, null, 7, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAvatar() {
            return this.avatar;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final void c(String str) {
            kotlin.jvm.internal.j.h(str, "<set-?>");
            this.avatar = str;
        }

        public final void d(String str) {
            kotlin.jvm.internal.j.h(str, "<set-?>");
            this.location = str;
        }

        public final void e(String str) {
            kotlin.jvm.internal.j.h(str, "<set-?>");
            this.name = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ButtonSetupInfo)) {
                return false;
            }
            ButtonSetupInfo buttonSetupInfo = (ButtonSetupInfo) other;
            return kotlin.jvm.internal.j.c(this.name, buttonSetupInfo.name) && kotlin.jvm.internal.j.c(this.avatar, buttonSetupInfo.avatar) && kotlin.jvm.internal.j.c(this.location, buttonSetupInfo.location);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.avatar.hashCode()) * 31) + this.location.hashCode();
        }

        public String toString() {
            return "ButtonSetupInfo(name=" + this.name + ", avatar=" + this.avatar + ", location=" + this.location + ')';
        }

        public ButtonSetupInfo(String name, String avatar, String location) {
            kotlin.jvm.internal.j.h(name, "name");
            kotlin.jvm.internal.j.h(avatar, "avatar");
            kotlin.jvm.internal.j.h(location, "location");
            this.name = name;
            this.avatar = avatar;
            this.location = location;
        }

        public /* synthetic */ ButtonSetupInfo(String str, String str2, String str3, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3);
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/quicksetup/subg/SwitchQuickSetupViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, ThingCloudRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ThingCloudRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libiotcloud.repository.ThingCloudRepository, java.lang.Object, s7.a] */
        public c(n7.b bVar) {
            ?? A = s7.b.a(bVar, ThingCloudRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThingCloudRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/quicksetup/subg/SwitchQuickSetupViewModel$d", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements bg0.d<Object, TPIoTClientManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TPIoTClientManager mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager, java.lang.Object, s7.a] */
        public d(n7.b bVar) {
            ?? A = s7.b.a(bVar, TPIoTClientManager.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchQuickSetupViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.mButtonDeviceMap = new HashMap<>();
        this.mButtonSetupInfoMap = new HashMap<>();
        this.mSwitchDeviceId = "";
        this.mHubDeviceIdMD5 = "";
        MutableLiveData<p20.a<Boolean>> mutableLiveData = new MutableLiveData<>();
        this.mSetQuickSetupInfoEvent = mutableLiveData;
        this.setQuickSetupInfoEvent = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>(Integer.valueOf(this.mRetryCount));
        this.mRetryCountLiveData = mutableLiveData2;
        this.retryCountLiveData = mutableLiveData2;
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mThingCloudRepository = new c(aVarG);
        this.mSubGRepository = kotlin.b.b(new yf0.a<SubGQuickSetupRepository>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$mSubGRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final SubGQuickSetupRepository invoke() {
                return (SubGQuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(this.this$0.mHubDeviceIdMD5, SubGQuickSetupRepository.class);
            }
        });
        this.mCameraHubRepository = kotlin.b.b(new yf0.a<CameraHubChildControlRepository>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$mCameraHubRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CameraHubChildControlRepository invoke() {
                return (CameraHubChildControlRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.this$0.mHubDeviceIdMD5, CameraHubChildControlRepository.class);
            }
        });
        zp.a aVarG2 = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG2, "getCurrentAccountContext()");
        this.mTPIoTClientManager = new d(aVarG2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0() {
        qb0.a.f("SwitchQuickSetupViewModel", "noTDPFindDeviceResult error");
        this.mIsLocalFindFinish = true;
        z0(543);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<Boolean> C0() {
        ze0.q<List<ThingInfo>> qVarS = v0().S();
        final yf0.l<List<ThingInfo>, Boolean> lVar = new yf0.l<List<ThingInfo>, Boolean>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$realFindDeviceByIoTCloud$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(List<ThingInfo> thingInfoList) {
                kotlin.jvm.internal.j.h(thingInfoList, "thingInfoList");
                int i11 = 0;
                for (ThingInfo thingInfo : thingInfoList) {
                    if (kotlin.jvm.internal.j.c(thingInfo.getOriginalThingName(), this.this$0.mSwitchDeviceId)) {
                        i11++;
                        SwitchButton switchButtonA = SwitchButton.INSTANCE.a(thingInfo.getPosition());
                        if (switchButtonA != null) {
                            this.this$0.Z0(switchButtonA, null, new ThingDevice(thingInfo));
                        }
                    }
                }
                return Boolean.valueOf(i11 >= 2);
            }
        };
        ze0.q qVarI0 = qVarS.i0(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.e2
            @Override // df0.l
            public final Object apply(Object obj) {
                return SwitchQuickSetupViewModel.D0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "private fun realFindDevi… >= 2\n            }\n    }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean D0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final void E0() {
        if (this.mIsCameraHub) {
            s0().Y();
        } else {
            t0().Q1().C();
        }
    }

    private final void H0() {
        SwitchButton[] switchButtonArrValues = SwitchButton.values();
        ArrayList arrayList = new ArrayList(switchButtonArrValues.length);
        for (SwitchButton switchButton : switchButtonArrValues) {
            arrayList.add(s0().V(g0(switchButton), h0(switchButton), f0(switchButton)));
        }
        ze0.a.s(arrayList).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.c2
            @Override // df0.a
            public final void run() {
                SwitchQuickSetupViewModel.I0(this.f62028a);
            }
        }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.d2
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.J0(this.f62064a, (Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(SwitchQuickSetupViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.f("SwitchQuickSetupViewModel", "setChildrenQuickSetupInfoByCameraHub for IoT SubG complete");
        this$0.mSetQuickSetupInfoEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(SwitchQuickSetupViewModel this$0, Throwable th2) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.g("SwitchQuickSetupViewModel", th2, "setChildrenQuickSetupInfoByCameraHub for IoT SubG error", new Object[0]);
        this$0.X();
    }

    private final void K0(int i11) {
        int i12 = 0;
        if (i11 == 1) {
            SwitchButton[] switchButtonArrValues = SwitchButton.values();
            ArrayList arrayList = new ArrayList(switchButtonArrValues.length);
            int length = switchButtonArrValues.length;
            while (i12 < length) {
                SwitchButton switchButton = switchButtonArrValues[i12];
                arrayList.add(t0().O1(new DeviceInfoParams(h0(switchButton), f0(switchButton)), g0(switchButton)));
                i12++;
            }
            ze0.a aVarL = ze0.a.s(arrayList).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.n2
                @Override // df0.a
                public final void run() {
                    SwitchQuickSetupViewModel.N0(this.f62109a);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$setChildrenQuickSetupInfoByIoTHub$2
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
                    qb0.a.f("SwitchQuickSetupViewModel", "setQuickSetupInfoLocal onError");
                    this.this$0.X();
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.w1
                @Override // df0.g
                public final void accept(Object obj) {
                    SwitchQuickSetupViewModel.O0(lVar, obj);
                }
            }).C();
            return;
        }
        SwitchButton[] switchButtonArrValues2 = SwitchButton.values();
        ArrayList arrayList2 = new ArrayList(switchButtonArrValues2.length);
        int length2 = switchButtonArrValues2.length;
        while (i12 < length2) {
            SwitchButton switchButton2 = switchButtonArrValues2[i12];
            arrayList2.add(t0().E1(g0(switchButton2), h0(switchButton2), f0(switchButton2)));
            i12++;
        }
        SubThingQuickSetupInfoListParams subThingQuickSetupInfoListParams = new SubThingQuickSetupInfoListParams();
        subThingQuickSetupInfoListParams.setDataList(arrayList2);
        ze0.a aVarL2 = t0().N1(subThingQuickSetupInfoListParams).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.x1
            @Override // df0.a
            public final void run() {
                SwitchQuickSetupViewModel.L0(this.f62141a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$setChildrenQuickSetupInfoByIoTHub$4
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
                qb0.a.f("SwitchQuickSetupViewModel", "setQuickSetupInfoCloud onError");
                this.this$0.X();
            }
        };
        aVarL2.m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.y1
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.M0(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(SwitchQuickSetupViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.f("SwitchQuickSetupViewModel", "setQuickSetupInfoCloud onComplete");
        this$0.mSetQuickSetupInfoEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(SwitchQuickSetupViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.f("SwitchQuickSetupViewModel", "setQuickSetupInfoLocal onComplete");
        this$0.mSetQuickSetupInfoEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(int i11) {
        T();
        qb0.a.f("SwitchQuickSetupViewModel", "setQuickSetupInfo findType: " + i11);
        if (this.mIsCameraHub) {
            H0();
        } else {
            K0(i11);
        }
    }

    private final void U() {
        io.reactivex.disposables.b bVar = this.mCloudFindDeviceDisposable;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        bVar.dispose();
    }

    private final ButtonSetupInfo U0(SwitchButton switchButton) {
        ButtonSetupInfo buttonSetupInfo = this.mButtonSetupInfoMap.get(switchButton);
        if (buttonSetupInfo != null) {
            return buttonSetupInfo;
        }
        ButtonSetupInfo buttonSetupInfo2 = new ButtonSetupInfo(null, null, null, 7, null);
        this.mButtonSetupInfoMap.put(switchButton, buttonSetupInfo2);
        return buttonSetupInfo2;
    }

    private final void V() {
        io.reactivex.disposables.b bVar = this.mLocalFindDeviceDisposable;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        bVar.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W() {
        this.mIsCloudFindFinish = true;
        e0(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t W0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X() {
        this.mRetryCount++;
        this.mSetQuickSetupInfoEvent.postValue(new p20.a<>(Boolean.FALSE));
        this.mRetryCountLiveData.postValue(Integer.valueOf(this.mRetryCount));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t X0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final void Y() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ze0.q<Long> qVarF1 = ze0.q.f1(3L, timeUnit);
        final yf0.l<Long, ze0.t<? extends Boolean>> lVar = new yf0.l<Long, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$findDeviceByCloud$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.C0();
            }
        };
        ze0.q qVarC1 = qVarF1.P(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.h2
            @Override // df0.l
            public final Object apply(Object obj) {
                return SwitchQuickSetupViewModel.Z(lVar, obj);
            }
        }).c1(20L, timeUnit);
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$findDeviceByCloud$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean isFind) {
                qb0.a.f("SwitchQuickSetupViewModel", "findDeviceByCloud doNext find: " + isFind);
                kotlin.jvm.internal.j.g(isFind, "isFind");
                if (isFind.booleanValue()) {
                    this.this$0.W();
                } else {
                    this.this$0.y0();
                }
            }
        };
        ze0.q qVarG = qVarC1.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.i2
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.a0(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$findDeviceByCloud$3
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
                qb0.a.f("SwitchQuickSetupViewModel", "findDeviceByCloud doOnError throwable: " + th2);
                this.this$0.y0();
            }
        };
        this.mCloudFindDeviceDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.j2
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.b0(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0(int i11) {
        qb0.a.f("SwitchQuickSetupViewModel", "tdpFindDeviceResult success");
        this.mIsLocalFindFinish = true;
        e0(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z0(SwitchButton switchButton, IoTSubDevice ioTSubDevice, ThingDevice thingDevice) {
        HashMap<SwitchButton, ALIoTDevice> map = this.mButtonDeviceMap;
        ALIoTDevice aLIoTDevice = map.get(switchButton);
        if (aLIoTDevice == null) {
            aLIoTDevice = new ALIoTDevice(ioTSubDevice);
            map.put(switchButton, aLIoTDevice);
        }
        ALIoTDevice aLIoTDevice2 = aLIoTDevice;
        if (ioTSubDevice != null) {
            aLIoTDevice2.setLocalIoTDevice((LocalIoTBaseDevice) ioTSubDevice);
        }
        if (thingDevice != null) {
            aLIoTDevice2.setThingDevice(thingDevice);
        }
        u0().F3(aLIoTDevice2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void e0(int i11) {
        if (i11 == 3 && !this.mIsCloudFindFinish) {
            qb0.a.f("SwitchQuickSetupViewModel", "findDeviceResult LOCAL_FIND_DEVICE_THROUGH_REMOTE and not isCloudFindFinish");
            return;
        }
        ReplaySubject<Integer> replaySubject = this.mFindSubject;
        if (replaySubject != null) {
            if (!(!replaySubject.t1())) {
                replaySubject = null;
            }
            if (replaySubject != null) {
                replaySubject.onNext(Integer.valueOf(i11));
                replaySubject.onComplete();
                if (!this.mIsLocalFindFinish) {
                    V();
                }
                if (this.mIsCloudFindFinish) {
                    return;
                }
                U();
            }
        }
    }

    private final void i0() {
        if (this.mIsCameraHub) {
            j0();
        } else {
            n0();
        }
    }

    private final void j0() {
        final boolean zA = s0().A();
        ze0.q<List<com.google.gson.j>> qVarZ0 = s0().getAllChildDeviceList().z0(1L);
        final yf0.l<List<? extends com.google.gson.j>, pf0.j> lVar = new yf0.l<List<? extends com.google.gson.j>, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$getChildDeviceListByCameraHub$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends com.google.gson.j> list) {
                invoke2((List<com.google.gson.j>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<com.google.gson.j> list) {
                int i11 = 0;
                for (com.google.gson.j jVar : list) {
                    if (!CameraHubModel.isChildCameraType(jVar)) {
                        IoTSubDevice ioTSubDeviceB = h20.a.b(jVar);
                        if (kotlin.jvm.internal.j.c(ioTSubDeviceB.getOriginalDeviceId(), this.this$0.mSwitchDeviceId)) {
                            i11++;
                            SwitchButton switchButtonA = SwitchButton.INSTANCE.a(ioTSubDeviceB.getPosition());
                            if (switchButtonA != null) {
                                this.this$0.Z0(switchButtonA, ioTSubDeviceB, null);
                            }
                        }
                    }
                }
                boolean z11 = i11 >= 2;
                qb0.a.e("getChildDeviceListByCameraHub onNext isFindAll=" + z11 + " isLocal=" + zA);
                if (z11) {
                    qb0.a.f("SwitchQuickSetupViewModel", "getChildDeviceListByCameraHub find success");
                    this.this$0.Y0(zA ? 1 : 3);
                } else {
                    qb0.a.f("SwitchQuickSetupViewModel", "getChildDeviceListByCameraHub find fail");
                    this.this$0.A0();
                }
            }
        };
        ze0.q<List<com.google.gson.j>> qVarG = qVarZ0.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.k2
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.k0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$getChildDeviceListByCameraHub$2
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
                qb0.a.f("SwitchQuickSetupViewModel", "getChildDeviceList error " + th2);
                this.this$0.A0();
            }
        };
        this.mLocalFindDeviceDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.l2
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.l0(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.m2
            @Override // df0.a
            public final void run() {
                SwitchQuickSetupViewModel.m0(this.f62102a);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(SwitchQuickSetupViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.E0();
    }

    private final void n0() {
        ze0.q<List<IoTSubDevice>> allChildDeviceList = t0().getAllChildDeviceList();
        final yf0.l<List<IoTSubDevice>, pf0.j> lVar = new yf0.l<List<IoTSubDevice>, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$getChildDeviceListByIoTHub$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<IoTSubDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<IoTSubDevice> list) {
                qb0.a.f("SwitchQuickSetupViewModel", "getChildDeviceList list " + list.size());
                SwitchQuickSetupViewModel switchQuickSetupViewModel = this.this$0;
                int i11 = 0;
                for (IoTSubDevice ioTSubDevice : list) {
                    if (kotlin.jvm.internal.j.c(ioTSubDevice.getOriginalDeviceId(), switchQuickSetupViewModel.mSwitchDeviceId)) {
                        i11++;
                        SwitchButton switchButtonA = SwitchButton.INSTANCE.a(ioTSubDevice.getPosition());
                        if (switchButtonA != null) {
                            switchQuickSetupViewModel.Z0(switchButtonA, ioTSubDevice, null);
                        }
                    }
                }
                if (i11 >= 2) {
                    this.this$0.Y0(1);
                } else {
                    this.this$0.A0();
                }
            }
        };
        ze0.q<List<IoTSubDevice>> qVarG = allChildDeviceList.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.z1
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.o0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$getChildDeviceListByIoTHub$2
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
                qb0.a.f("SwitchQuickSetupViewModel", "getChildDeviceList error " + th2);
                this.this$0.A0();
            }
        };
        this.mLocalFindDeviceDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.a2
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.p0(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.b2
            @Override // df0.a
            public final void run() {
                SwitchQuickSetupViewModel.q0(this.f62023a);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(SwitchQuickSetupViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.E0();
    }

    private final CameraHubChildControlRepository s0() {
        Object value = this.mCameraHubRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mCameraHubRepository>(...)");
        return (CameraHubChildControlRepository) value;
    }

    private final SubGQuickSetupRepository t0() {
        Object value = this.mSubGRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mSubGRepository>(...)");
        return (SubGQuickSetupRepository) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TPIoTClientManager u0() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, H[1]);
    }

    private final ThingCloudRepository v0() {
        return (ThingCloudRepository) this.mThingCloudRepository.getValue(this, H[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0() {
        this.mIsCloudFindFinish = true;
        z0(548);
    }

    private final void z0(int i11) {
        ReplaySubject<Integer> replaySubject;
        qb0.a.f("SwitchQuickSetupViewModel", "noFindDeviceResult errorCode: " + i11);
        if (this.mIsLocalFindFinish && this.mIsCloudFindFinish && (replaySubject = this.mFindSubject) != null) {
            if (!(!replaySubject.t1())) {
                replaySubject = null;
            }
            if (replaySubject != null) {
                replaySubject.onNext(0);
                replaySubject.onComplete();
            }
        }
    }

    public final void B0() {
        qb0.a.f("SwitchQuickSetupViewModel", "Switch QuickSetup Info: " + this.mButtonSetupInfoMap);
    }

    public final void F0(SwitchButton button, String avatar) {
        kotlin.jvm.internal.j.h(button, "button");
        kotlin.jvm.internal.j.h(avatar, "avatar");
        U0(button).c(avatar);
    }

    public final void G0(SwitchButton button, String name) {
        kotlin.jvm.internal.j.h(button, "button");
        kotlin.jvm.internal.j.h(name, "name");
        U0(button).e(name);
    }

    public final void P0(String str) {
        qb0.a.f("SwitchQuickSetupViewModel", "setHubDeviceIdMD5: " + str);
        if (str == null) {
            str = "";
        }
        this.mHubDeviceIdMD5 = str;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        boolean z11 = false;
        if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub()) {
            z11 = true;
        }
        this.mIsCameraHub = z11;
    }

    public final void Q0(SwitchButton button, String location) {
        kotlin.jvm.internal.j.h(button, "button");
        kotlin.jvm.internal.j.h(location, "location");
        U0(button).d(location);
    }

    public final void R0(String location) {
        kotlin.jvm.internal.j.h(location, "location");
        this.mLocationForAllButtons = location;
        for (SwitchButton switchButton : SwitchButton.values()) {
            Q0(switchButton, location);
        }
    }

    public final void T() {
        V();
        U();
    }

    public final void T0(String str) {
        qb0.a.f("SwitchQuickSetupViewModel", "setSwitchDeviceId deviceId: " + str);
        if (str == null) {
            str = "";
        }
        this.mSwitchDeviceId = str;
    }

    public final void V0() {
        qb0.a.d("SwitchQuickSetupViewModel", "syncChildComponentInfoAndDeviceInfo");
        for (final ALIoTDevice aLIoTDevice : this.mButtonDeviceMap.values()) {
            ze0.q<Long> qVarF1 = ze0.q.f1(2L, TimeUnit.SECONDS);
            final yf0.l<Long, ze0.t<? extends Boolean>> lVar = new yf0.l<Long, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$syncChildComponentInfoAndDeviceInfo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.t<? extends Boolean> invoke(Long it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    return this.this$0.u0().n1(aLIoTDevice.getDeviceIdMD5()).J(aLIoTDevice);
                }
            };
            ze0.q<R> qVarP = qVarF1.P(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.v1
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SwitchQuickSetupViewModel.W0(lVar, obj);
                }
            });
            final yf0.l<Boolean, ze0.t<? extends Boolean>> lVar2 = new yf0.l<Boolean, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$syncChildComponentInfoAndDeviceInfo$2
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.t<? extends Boolean> invoke(Boolean it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    return aLIoTDevice.getDeviceState() == EnumIoTDeviceState.ONLINE ? ze0.q.h0(Boolean.TRUE) : ze0.q.L(new Throwable("Device is offline."));
                }
            };
            qVarP.P(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.f2
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SwitchQuickSetupViewModel.X0(lVar2, obj);
                }
            }).z0(2L).L0();
        }
    }

    public final void c0() {
        qb0.a.f("SwitchQuickSetupViewModel", "findDeviceByTDPAndCloud setupInfo: " + this.mButtonSetupInfoMap);
        if (this.mSwitchDeviceId.length() == 0) {
            qb0.a.f("SwitchQuickSetupViewModel", "findDeviceByTDPAndCloud false");
            this.mSetQuickSetupInfoEvent.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        this.mIsCloudFindFinish = false;
        this.mIsLocalFindFinish = false;
        ReplaySubject<Integer> replaySubjectX1 = ReplaySubject.x1();
        ze0.q<Integer> qVarT0 = replaySubjectX1.c1(30L, TimeUnit.SECONDS).t0(0);
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel$findDeviceByTDPAndCloud$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer findType) {
                qb0.a.f("SwitchQuickSetupViewModel", "findDeviceByTDPAndCloud doOnNext findType: " + findType);
                this.this$0.T();
                SwitchQuickSetupViewModel switchQuickSetupViewModel = this.this$0;
                kotlin.jvm.internal.j.g(findType, "findType");
                switchQuickSetupViewModel.S0(findType.intValue());
            }
        };
        qVarT0.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.g2
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchQuickSetupViewModel.d0(lVar, obj);
            }
        }).L0();
        this.mFindSubject = replaySubjectX1;
        Y();
        i0();
    }

    public final String f0(SwitchButton button) {
        kotlin.jvm.internal.j.h(button, "button");
        return U0(button).getAvatar();
    }

    public final String g0(SwitchButton button) {
        kotlin.jvm.internal.j.h(button, "button");
        ALIoTDevice aLIoTDevice = this.mButtonDeviceMap.get(button);
        String deviceId = aLIoTDevice != null ? aLIoTDevice.getDeviceId() : null;
        if (!(deviceId == null || deviceId.length() == 0)) {
            qb0.a.f("SwitchQuickSetupViewModel", "getButtonDeviceId direct");
            return deviceId;
        }
        qb0.a.f("SwitchQuickSetupViewModel", "getButtonDeviceId concat");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('0');
        sb2.append(button.getPos() - 1);
        return this.mSwitchDeviceId + sb2.toString();
    }

    public final String h0(SwitchButton button) {
        kotlin.jvm.internal.j.h(button, "button");
        return U0(button).getName();
    }

    public final String r0() {
        String str = this.mLocationForAllButtons;
        return str == null ? "" : str;
    }

    public final LiveData<Integer> w0() {
        return this.retryCountLiveData;
    }

    public final LiveData<p20.a<Boolean>> x0() {
        return this.setQuickSetupInfoEvent;
    }
}
