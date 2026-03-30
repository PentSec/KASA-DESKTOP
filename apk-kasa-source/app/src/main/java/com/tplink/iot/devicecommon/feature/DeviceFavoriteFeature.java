package com.tplink.iot.devicecommon.feature;

import android.app.Activity;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: DeviceFavoriteFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u000eB?\b\u0002\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010#\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b4\u00105J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0007R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u0004\u0018\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R#\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b+\u00100R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u0016¨\u00066"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/DeviceFavoriteFeature;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lpf0/j;", "p", "", "l", "m", "isCommonDevice", "Lze0/a;", "n", "onResume", "Landroidx/lifecycle/LifecycleOwner;", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "b", "Ljava/lang/String;", "deviceIdMD5", "c", "Z", "isCamera", "Lcom/tplink/libtpcontrols/materialnormalcompat/swicth/TPSwitchCompat;", "d", "Lcom/tplink/libtpcontrols/materialnormalcompat/swicth/TPSwitchCompat;", "switchView", "Landroid/view/View;", "e", "Landroid/view/View;", "containerView", "Landroid/app/Activity;", "f", "Landroid/app/Activity;", "activity", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "g", "Lbg0/d;", "j", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "i", "k", "()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "mALIoTDeviceLiveData", "o", "cacheCommonDeviceStatus", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;ZLcom/tplink/libtpcontrols/materialnormalcompat/swicth/TPSwitchCompat;Landroid/view/View;Landroid/app/Activity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceFavoriteFeature implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isCamera;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TPSwitchCompat switchView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final View containerView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Activity activity;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mThingCloudRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mALIoTDeviceLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean cacheCommonDeviceStatus;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f39023q = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(DeviceFavoriteFeature.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(DeviceFavoriteFeature.class, "mThingCloudRepository", "getMThingCloudRepository()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(DeviceFavoriteFeature.class, "mALIoTDeviceLiveData", "getMALIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.DeviceFavoriteFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceFavoriteFeature.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/DeviceFavoriteFeature$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "deviceIdMD5", "", "isCamera", "Lcom/tplink/libtpcontrols/materialnormalcompat/swicth/TPSwitchCompat;", "switchView", "Landroid/view/View;", "containerView", "Landroid/app/Activity;", "activity", "Lcom/tplink/iot/devicecommon/feature/DeviceFavoriteFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final DeviceFavoriteFeature a(LifecycleOwner owner, String deviceIdMD5, boolean isCamera, TPSwitchCompat switchView, View containerView, Activity activity) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            return new DeviceFavoriteFeature(owner, deviceIdMD5, isCamera, switchView, containerView, activity, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/feature/DeviceFavoriteFeature$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
        public TPIoTClientManager getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/feature/DeviceFavoriteFeature$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, ThingCloudRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ThingCloudRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libiotcloud.repository.ThingCloudRepository, java.lang.Object, s7.a] */
        public c() {
            ?? A = s7.b.a(u10.a.g(), ThingCloudRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(TPAppCloudC…text(), REPO::class.java)");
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

    public /* synthetic */ DeviceFavoriteFeature(LifecycleOwner lifecycleOwner, String str, boolean z11, TPSwitchCompat tPSwitchCompat, View view, Activity activity, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, str, z11, tPSwitchCompat, view, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(DeviceFavoriteFeature this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.n(z11).C();
            uo.i.G(this$0.deviceIdMD5, z11);
            if (z11) {
                return;
            }
            this$0.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final LiveData<BaseALIoTDevice> i() {
        return (LiveData) this.mALIoTDeviceLiveData.getValue(this, f39023q[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TPIoTClientManager j() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, f39023q[0]);
    }

    private final ThingCloudRepository k() {
        return (ThingCloudRepository) this.mThingCloudRepository.getValue(this, f39023q[1]);
    }

    private final boolean l() {
        if (!this.isCamera) {
            return so.a.j(this.deviceIdMD5);
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.deviceIdMD5).getCameraDevice();
        if (cameraDevice != null) {
            return cameraDevice.isFirmwareSupportIoTCloud();
        }
        return false;
    }

    private final void m() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = u10.a.g();
        String cloudUserName = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getCloudUserName();
        if (cloudUserName == null) {
            cloudUserName = "";
        }
        com.tplink.iot.viewmodel.home.m.s(this.activity, cloudUserName);
    }

    private final ze0.a n(boolean isCommonDevice) {
        final TPBaseDeviceContext tPBaseDeviceContextY0 = this.isCamera ? TPIoTClientManager.Y0(this.deviceIdMD5) : TPIoTClientManager.M1(this.deviceIdMD5);
        BaseALIoTDevice ioTDevice = tPBaseDeviceContextY0.getIoTDevice();
        if (ioTDevice != null) {
            this.cacheCommonDeviceStatus = ioTDevice.isCommonDevice();
            ioTDevice.setCommonDevice(isCommonDevice);
            j().b3();
        }
        ThingSetting thingSetting = new ThingSetting();
        thingSetting.setCommonDevice(Boolean.valueOf(isCommonDevice));
        ze0.a aVarV1 = k().v1(tPBaseDeviceContextY0.getThingUrl(), tPBaseDeviceContextY0.getThingName(), thingSetting);
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.DeviceFavoriteFeature$updateDeviceCommonDevice$2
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
                BaseALIoTDevice ioTDevice2 = tPBaseDeviceContextY0.getIoTDevice();
                if (ioTDevice2 != null) {
                    DeviceFavoriteFeature deviceFavoriteFeature = this;
                    ioTDevice2.setCommonDevice(deviceFavoriteFeature.cacheCommonDeviceStatus);
                    deviceFavoriteFeature.j().b3();
                }
            }
        };
        ze0.a aVarM = aVarV1.m(new df0.g() { // from class: com.tplink.iot.devicecommon.feature.c
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceFavoriteFeature.o(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "private fun updateDevice…    }\n            }\n    }");
        return aVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(BaseALIoTDevice baseALIoTDevice) {
        boolean zIsSupportIoTCloud = baseALIoTDevice != null ? baseALIoTDevice.isSupportIoTCloud() : false;
        TPSwitchCompat tPSwitchCompat = this.switchView;
        if (tPSwitchCompat != null) {
            tPSwitchCompat.setChecked(baseALIoTDevice != null ? baseALIoTDevice.isCommonDevice() : true);
            tPSwitchCompat.setEnabled(zIsSupportIoTCloud);
        }
        View view = this.containerView;
        if (view != null) {
            view.setAlpha(zIsSupportIoTCloud ? 1.0f : 0.5f);
        }
    }

    private DeviceFavoriteFeature(LifecycleOwner lifecycleOwner, String str, boolean z11, TPSwitchCompat tPSwitchCompat, View view, Activity activity) {
        this.owner = lifecycleOwner;
        this.deviceIdMD5 = str;
        this.isCamera = z11;
        this.switchView = tPSwitchCompat;
        this.containerView = view;
        this.activity = activity;
        this.mTPIoTClientManager = new b();
        this.mThingCloudRepository = new c();
        this.mALIoTDeviceLiveData = DelegateUtilsKt.b(j(), str);
        lifecycleOwner.getLifecycle().addObserver(this);
        if (view != null) {
            view.setVisibility(l() ? 0 : 8);
        }
        if (tPSwitchCompat != null) {
            tPSwitchCompat.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devicecommon.feature.a
                @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
                public final void A(CompoundButton compoundButton, boolean z12, boolean z13) {
                    DeviceFavoriteFeature.d(this.f39100a, compoundButton, z12, z13);
                }
            });
        }
        LiveData<BaseALIoTDevice> liveDataI = i();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.DeviceFavoriteFeature.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                DeviceFavoriteFeature.this.p(baseALIoTDevice);
            }
        };
        liveDataI.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.devicecommon.feature.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFavoriteFeature.e(lVar, obj);
            }
        });
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
    }
}
