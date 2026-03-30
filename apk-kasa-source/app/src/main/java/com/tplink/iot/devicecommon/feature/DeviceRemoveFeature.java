package com.tplink.iot.devicecommon.feature;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.iab.SingleLiveEvent;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtapocameraapi.repo.CameraAPIRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: DeviceRemoveFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 72\u00020\u0001:\u0002\u0011\u0015B!\b\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0016\u0010\f\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0002J\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010&R\"\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R(\u0010/\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010,0\n0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\u0018\u00102\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00068"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/DeviceRemoveFeature;", "", "Lpf0/j;", "w", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "y", "x", "k", "z", "Lzy/n;", "dataWrapper", "u", "Lcom/tplink/iot/devicecommon/feature/DeviceRemoveFeature$b;", "callback", "v", "Landroidx/appcompat/app/AppCompatActivity;", "a", "Landroidx/appcompat/app/AppCompatActivity;", "mActivity", "", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "c", "Lbg0/d;", "getMTPIoTClientManager", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libcommonapi/HomeRepository;", "d", "t", "()Lcom/tplink/libcommonapi/HomeRepository;", "mHomeRepository", "Lcom/tplink/libtapocameraapi/repo/CameraAPIRepository;", "e", "s", "()Lcom/tplink/libtapocameraapi/repo/CameraAPIRepository;", "mCameraApiRepository", "Lcom/tplink/iab/SingleLiveEvent;", "f", "Lcom/tplink/iab/SingleLiveEvent;", "mUnbindDeviceListLiveData", "Lcom/tplink/cloud/bean/common/CloudResult;", "Ljava/lang/Void;", "g", "mAbandonDeviceUserRoleLiveData", "h", "Lcom/tplink/iot/devicecommon/feature/DeviceRemoveFeature$b;", "mCallback", "Landroid/view/View;", "actionView", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Landroid/view/View;)V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceRemoveFeature {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AppCompatActivity mActivity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mHomeRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mCameraApiRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<zy.n<pf0.j>> mUnbindDeviceListLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<zy.n<CloudResult<Void>>> mAbandonDeviceUserRoleLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private b mCallback;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f39037j = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(DeviceRemoveFeature.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(DeviceRemoveFeature.class, "mHomeRepository", "getMHomeRepository()Lcom/tplink/libcommonapi/HomeRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(DeviceRemoveFeature.class, "mCameraApiRepository", "getMCameraApiRepository()Lcom/tplink/libtapocameraapi/repo/CameraAPIRepository;", 0))};

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.DeviceRemoveFeature$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceRemoveFeature.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements yf0.l<zy.n<?>, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, DeviceRemoveFeature.class, "handleRemoveDeviceResult", "handleRemoveDeviceResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<?> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<?> nVar) {
            ((DeviceRemoveFeature) this.receiver).u(nVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.DeviceRemoveFeature$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceRemoveFeature.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements yf0.l<zy.n<?>, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, DeviceRemoveFeature.class, "handleRemoveDeviceResult", "handleRemoveDeviceResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<?> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<?> nVar) {
            ((DeviceRemoveFeature) this.receiver).u(nVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.DeviceRemoveFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceRemoveFeature.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/DeviceRemoveFeature$a;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/view/View;", "actionView", "", "deviceIdMD5", "Lcom/tplink/iot/devicecommon/feature/DeviceRemoveFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final DeviceRemoveFeature a(AppCompatActivity activity, View actionView, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(actionView, "actionView");
            if (deviceIdMD5 == null) {
                deviceIdMD5 = "";
            }
            return new DeviceRemoveFeature(activity, deviceIdMD5, actionView, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DeviceRemoveFeature.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/DeviceRemoveFeature$b;", "", "Lpf0/j;", "onSuccess", "Q2", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Q2();

        void onSuccess();
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/feature/DeviceRemoveFeature$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, TPIoTClientManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TPIoTClientManager mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager, java.lang.Object, s7.a] */
        public c() {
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/feature/DeviceRemoveFeature$d", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements bg0.d<Object, HomeRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final HomeRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libcommonapi.HomeRepository, java.lang.Object, s7.a] */
        public d() {
            ?? A = s7.b.a(u10.a.g(), HomeRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(TPAppCloudC…text(), REPO::class.java)");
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/feature/DeviceRemoveFeature$e", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements bg0.d<Object, CameraAPIRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CameraAPIRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libtapocameraapi.repo.CameraAPIRepository, java.lang.Object, s7.a] */
        public e() {
            ?? A = s7.b.a(u10.a.g(), CameraAPIRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(TPAppCloudC…text(), REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CameraAPIRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    public /* synthetic */ DeviceRemoveFeature(AppCompatActivity appCompatActivity, String str, View view, kotlin.jvm.internal.f fVar) {
        this(appCompatActivity, str, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(DeviceRemoveFeature this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        com.tplink.iot.Utils.extension.l.x(this.mActivity, null, 1, null);
        ze0.a aVarL = t().f(kotlin.collections.q.d(this.mDeviceIdMD5)).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.devicecommon.feature.i
            @Override // df0.a
            public final void run() {
                DeviceRemoveFeature.l(this.f39108a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.DeviceRemoveFeature$abandonDeviceUserRole$2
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
                    this.this$0.mAbandonDeviceUserRoleLiveData.setValue(new zy.n(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0.mAbandonDeviceUserRoleLiveData.setValue(new zy.n(1, null));
                }
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devicecommon.feature.j
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceRemoveFeature.m(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(DeviceRemoveFeature this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mAbandonDeviceUserRoleLiveData.setValue(new zy.n<>(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final CameraAPIRepository s() {
        return (CameraAPIRepository) this.mCameraApiRepository.getValue(this, f39037j[2]);
    }

    private final HomeRepository t() {
        return (HomeRepository) this.mHomeRepository.getValue(this, f39037j[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(zy.n<?> nVar) {
        if (nVar == null) {
            return;
        }
        com.tplink.iot.Utils.extension.l.j();
        if (nVar.b() == 0) {
            b bVar = this.mCallback;
            if (bVar != null) {
                bVar.onSuccess();
                return;
            }
            return;
        }
        b bVar2 = this.mCallback;
        if (bVar2 != null) {
            bVar2.Q2();
        }
    }

    private final void w() {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.mDeviceIdMD5);
        if (baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.isUserRoleTypeDevice() : false) {
            y(baseALIoTDeviceW0);
        } else {
            x(baseALIoTDeviceW0);
        }
    }

    private final void x(final BaseALIoTDevice baseALIoTDevice) {
        String deviceId;
        String str;
        if (com.tplink.libbaseui.base.core.m.i()) {
            deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
            str = deviceId != null ? deviceId : "";
            FragmentManager supportFragmentManager = this.mActivity.getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "mActivity.supportFragmentManager");
            ss.d.b(str, supportFragmentManager, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.DeviceRemoveFeature$showRemoveOwnerDeviceDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.z(baseALIoTDevice);
                }
            });
            return;
        }
        deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        str = deviceId != null ? deviceId : "";
        FragmentManager supportFragmentManager2 = this.mActivity.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager2, "mActivity.supportFragmentManager");
        com.tplink.iot.devicecommon.utils.c.b(str, supportFragmentManager2, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.DeviceRemoveFeature$showRemoveOwnerDeviceDialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.z(baseALIoTDevice);
            }
        });
    }

    private final void y(BaseALIoTDevice baseALIoTDevice) {
        String deviceId;
        String str;
        if (com.tplink.libbaseui.base.core.m.i()) {
            deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
            str = deviceId != null ? deviceId : "";
            FragmentManager supportFragmentManager = this.mActivity.getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "mActivity.supportFragmentManager");
            ss.d.b(str, supportFragmentManager, new DeviceRemoveFeature$showRemoveUserDeviceDialog$1(this));
            return;
        }
        deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        str = deviceId != null ? deviceId : "";
        FragmentManager supportFragmentManager2 = this.mActivity.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager2, "mActivity.supportFragmentManager");
        com.tplink.iot.devicecommon.utils.c.b(str, supportFragmentManager2, new DeviceRemoveFeature$showRemoveUserDeviceDialog$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(BaseALIoTDevice baseALIoTDevice) {
        boolean z11 = true;
        com.tplink.iot.Utils.extension.l.x(this.mActivity, null, 1, null);
        boolean z12 = false;
        if (baseALIoTDevice != null) {
            if (!baseALIoTDevice.isCamera() && !baseALIoTDevice.isCameraHub()) {
                z11 = false;
            }
            z12 = z11;
        }
        ze0.q<Boolean> qVarO0 = (z12 ? s().n(this.mDeviceIdMD5) : t().q(this.mDeviceIdMD5)).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.DeviceRemoveFeature$unbindDevice$1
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
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devicecommon.feature.g
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceRemoveFeature.A(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.DeviceRemoveFeature$unbindDevice$2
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
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devicecommon.feature.h
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceRemoveFeature.B(lVar2, obj);
            }
        }).L0();
        uo.n.C(baseALIoTDevice);
    }

    public final void v(b callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mCallback = callback;
    }

    private DeviceRemoveFeature(AppCompatActivity appCompatActivity, String str, View view) {
        this.mActivity = appCompatActivity;
        this.mDeviceIdMD5 = str;
        this.mTPIoTClientManager = new c();
        this.mHomeRepository = new d();
        this.mCameraApiRepository = new e();
        SingleLiveEvent<zy.n<pf0.j>> singleLiveEvent = new SingleLiveEvent<>();
        this.mUnbindDeviceListLiveData = singleLiveEvent;
        SingleLiveEvent<zy.n<CloudResult<Void>>> singleLiveEvent2 = new SingleLiveEvent<>();
        this.mAbandonDeviceUserRoleLiveData = singleLiveEvent2;
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        singleLiveEvent.observe(appCompatActivity, new Observer() { // from class: com.tplink.iot.devicecommon.feature.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceRemoveFeature.h(anonymousClass1, obj);
            }
        });
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        singleLiveEvent2.observe(appCompatActivity, new Observer() { // from class: com.tplink.iot.devicecommon.feature.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceRemoveFeature.i(anonymousClass2, obj);
            }
        });
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devicecommon.feature.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DeviceRemoveFeature.j(this.f39105a, view2);
            }
        });
    }
}
