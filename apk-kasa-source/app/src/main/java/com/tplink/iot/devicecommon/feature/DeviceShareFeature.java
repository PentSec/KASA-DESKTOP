package com.tplink.iot.devicecommon.feature;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: DeviceShareFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\fB-\b\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b%\u0010&J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/DeviceShareFeature;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "j", "", "i", "Landroid/content/Context;", "context", "h", "Landroidx/lifecycle/LifecycleOwner;", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "b", "Ljava/lang/String;", "deviceIdMD5", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "countTextView", "Landroid/view/View;", "d", "Landroid/view/View;", "containerView", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "e", "Lbg0/d;", "g", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Landroidx/lifecycle/LiveData;", "f", "()Landroidx/lifecycle/LiveData;", "mALIoTDeviceLiveData", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceShareFeature {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView countTextView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final View containerView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mALIoTDeviceLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f39050h = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(DeviceShareFeature.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(DeviceShareFeature.class, "mALIoTDeviceLiveData", "getMALIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.DeviceShareFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceShareFeature.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ,\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/DeviceShareFeature$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "deviceIdMD5", "Landroid/widget/TextView;", "countTextView", "Landroid/view/View;", "containerView", "Lcom/tplink/iot/devicecommon/feature/DeviceShareFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final DeviceShareFeature a(LifecycleOwner owner, String deviceIdMD5, TextView countTextView, View containerView) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            return new DeviceShareFeature(owner, deviceIdMD5, countTextView, containerView, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicecommon/feature/DeviceShareFeature$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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

    public /* synthetic */ DeviceShareFeature(LifecycleOwner lifecycleOwner, String str, TextView textView, View view, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, str, textView, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(DeviceShareFeature this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Context context = view.getContext();
        kotlin.jvm.internal.j.g(context, "it.context");
        this$0.h(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final LiveData<BaseALIoTDevice> f() {
        return (LiveData) this.mALIoTDeviceLiveData.getValue(this, f39050h[1]);
    }

    private final TPIoTClientManager g() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, f39050h[0]);
    }

    private final void h(Context context) {
        ShareDeviceUserListActivity.uh(context, this.deviceIdMD5);
        uo.i.T();
    }

    private final boolean i(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            return (!baseALIoTDevice.isSupportIoTCloud() && baseALIoTDevice.getCloudIoTDevice() == null) || baseALIoTDevice.isUserRoleTypeDevice();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(BaseALIoTDevice baseALIoTDevice) {
        DeviceManagerInfoBean deviceManagerInfo;
        List<TCDeviceUserInfoBean> userInfo;
        int iMax = Math.max(((baseALIoTDevice == null || (deviceManagerInfo = baseALIoTDevice.getDeviceManagerInfo()) == null || (userInfo = deviceManagerInfo.getUserInfo()) == null) ? 1 : userInfo.size()) - 1, 0);
        TextView textView = this.countTextView;
        if (textView != null) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(iMax)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            textView.setText(str);
        }
        boolean zI = i(baseALIoTDevice);
        boolean zIsUserRoleTypeDevice = baseALIoTDevice != null ? baseALIoTDevice.isUserRoleTypeDevice() : false;
        View view = this.containerView;
        if (view != null) {
            view.setAlpha(zI ? 0.5f : 1.0f);
            view.setEnabled(!zI);
            view.setVisibility(zIsUserRoleTypeDevice ^ true ? 0 : 8);
        }
    }

    private DeviceShareFeature(LifecycleOwner lifecycleOwner, String str, TextView textView, View view) {
        this.owner = lifecycleOwner;
        this.deviceIdMD5 = str;
        this.countTextView = textView;
        this.containerView = view;
        this.mTPIoTClientManager = new b();
        this.mALIoTDeviceLiveData = DelegateUtilsKt.b(g(), str);
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devicecommon.feature.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DeviceShareFeature.c(this.f39110a, view2);
                }
            });
        }
        LiveData<BaseALIoTDevice> liveDataF = f();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.DeviceShareFeature.2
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
                DeviceShareFeature.this.j(baseALIoTDevice);
            }
        };
        liveDataF.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.devicecommon.feature.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceShareFeature.d(lVar, obj);
            }
        });
    }
}
