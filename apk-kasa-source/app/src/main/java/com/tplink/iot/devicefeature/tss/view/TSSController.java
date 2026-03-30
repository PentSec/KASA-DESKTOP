package com.tplink.iot.devicefeature.tss.view;

import android.net.NetworkInfo;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.devicefeature.tss.utils.TSSUtils;
import com.tplink.iot.devicefeature.tss.view.TSSChooseNetworkFragment;
import com.tplink.iot.devicefeature.tss.view.TSSController;
import com.tplink.iot.devicefeature.tss.viewmodel.TSSViewModel;
import com.tplink.iot.view.quicksetup.bulb.SoftAPBulbConnectAPActivity;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplinkra.iot.events.EventConstants;
import g80.u;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.r;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TSSController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0002&.B\u0011\b\u0016\u0012\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LB\u0011\b\u0016\u0012\u0006\u0010M\u001a\u000201¢\u0006\u0004\bK\u0010NJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u001a\u0010\u0011\u001a\u00020\u00032\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u000fH\u0002J\u0018\u0010\u0015\u001a\u00020\u00032\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002J\u0018\u0010\u0016\u001a\u00020\u00032\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002J\u001c\u0010\u001a\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0002J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u0003H\u0007J\b\u0010!\u001a\u00020\u0003H\u0007J\b\u0010\"\u001a\u00020\u0003H\u0007J\b\u0010#\u001a\u00020\u0003H\u0007J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0010\u0010%\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u001c\u0010&\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016J\u000e\u0010)\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010H\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010A\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006P"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/view/TSSController;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/tplink/iot/devicefeature/tss/view/TSSChooseNetworkFragment$a;", "Lpf0/j;", "U", "I", "", "isNetworkConnected", "D", "N", "", "startDelay", "O", ExifInterface.GPS_DIRECTION_TRUE, "Y", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "C", "", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "provisioneeInfoList", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "provisioneeDeviceId", "ssid", ExifInterface.LONGITUDE_EAST, "errorCode", "Lcom/tplink/cloud/bean/device/params/DeviceProvisioneeNotifyParams;", "params", "B", "w", "onCreate", "onResume", "onStop", "onDestroy", "y", "M", "a", "Lcom/tplink/iot/devicefeature/tss/view/TSSController$b;", "helper", "L", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/LifecycleOwner;", "mLifecycleOwner", "Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "b", "Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "mTSSViewModel", "Landroidx/fragment/app/FragmentActivity;", "c", "Landroidx/fragment/app/FragmentActivity;", "mActivity", "d", "Lcom/tplink/iot/devicefeature/tss/view/TSSController$b;", "mHelper", "Lio/reactivex/disposables/a;", "e", "Lio/reactivex/disposables/a;", "mScanningCompositeDisposable", "Lio/reactivex/disposables/b;", "f", "Lio/reactivex/disposables/b;", "mNetworkDisposable", "g", "Z", "mLastNetworkConnected", "i", "getEnableRepeatScan", "()Z", "K", "(Z)V", "enableRepeatScan", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "activity", "(Landroidx/fragment/app/FragmentActivity;)V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSController implements LifecycleObserver, TSSChooseNetworkFragment.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner mLifecycleOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TSSViewModel mTSSViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final FragmentActivity mActivity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b mHelper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a mScanningCompositeDisposable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mNetworkDisposable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mLastNetworkConnected;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean enableRepeatScan;

    /* JADX INFO: compiled from: TSSController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H&J\u0016\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\r\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\u000e\u001a\u00020\u0004H&J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/view/TSSController$b;", "", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "u4", "d3", FirebaseAnalytics.Param.SUCCESS, "g6", "", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "provisioneeInfoList", "Z4", "nb", "ue", "", "errorCode", "Ua", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Ua(int i11);

        void Z4(List<? extends DeviceProvisioneeInfoResult> list);

        void d3();

        void g6(boolean z11);

        void nb(List<? extends DeviceProvisioneeInfoResult> list);

        void u4(boolean z11);

        void ue();
    }

    public TSSController(Fragment fragment) {
        kotlin.jvm.internal.j.h(fragment, "fragment");
        this.mScanningCompositeDisposable = new io.reactivex.disposables.a();
        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
        kotlin.jvm.internal.j.g(viewLifecycleOwner, "fragment.viewLifecycleOwner");
        this.mLifecycleOwner = viewLifecycleOwner;
        this.mTSSViewModel = (TSSViewModel) new ViewModelProvider(fragment).get(TSSViewModel.class);
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "fragment.requireActivity()");
        this.mActivity = fragmentActivityRequireActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(List<? extends DeviceProvisioneeInfoResult> list) {
        com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
        qb0.a.q("TSS_Log", "handleNewProvisioneeInfoListResult: " + g80.l.l(list, new yf0.l<DeviceProvisioneeInfoResult, String>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSController$handleNewProvisioneeInfoListResult$1$1
            @Override // yf0.l
            public final String invoke(DeviceProvisioneeInfoResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                String deviceId = it.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "it.deviceId");
                return deviceId;
            }
        }));
        b bVar = this.mHelper;
        if (bVar != null) {
            if (list == null) {
                list = r.i();
            }
            bVar.nb(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(int i11, DeviceProvisioneeNotifyParams deviceProvisioneeNotifyParams) {
        if (i11 == -25204) {
            b bVar = this.mHelper;
            if (bVar != null) {
                bVar.Ua(i11);
            }
            com.tplink.iot.Utils.extension.l.r(this.mActivity, "Device SSID not match", null);
            return;
        }
        if (i11 == -25202) {
            b bVar2 = this.mHelper;
            if (bVar2 != null) {
                bVar2.Ua(i11);
            }
            com.tplink.iot.Utils.extension.l.r(this.mActivity, "Provisionee device not exists", null);
            return;
        }
        if (i11 == -20571) {
            b bVar3 = this.mHelper;
            if (bVar3 != null) {
                bVar3.Ua(i11);
            }
            com.tplink.iot.Utils.extension.l.r(this.mActivity, "Provisioner device is offline", null);
            return;
        }
        if (i11 != 0) {
            com.tplink.iot.Utils.extension.l.l(this.mActivity, null, 1, null);
            return;
        }
        b bVar4 = this.mHelper;
        if (bVar4 != null) {
            bVar4.ue();
        }
        w(deviceProvisioneeNotifyParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(p20.a<Integer> aVar) {
        Integer numA;
        if (aVar == null || (numA = aVar.a()) == null) {
            return;
        }
        switch (numA.intValue()) {
            case 1000:
                b bVar = this.mHelper;
                if (bVar != null) {
                    bVar.d3();
                }
                break;
            case 1001:
                b bVar2 = this.mHelper;
                if (bVar2 != null) {
                    bVar2.g6(true);
                }
                break;
            case 1002:
                b bVar3 = this.mHelper;
                if (bVar3 != null) {
                    bVar3.g6(false);
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(boolean z11) {
        com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
        qb0.a.q("TSS_Log", "handleTSSScanningByNetworkStatus isNetworkConnected: " + z11);
        if (this.mLifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (z11) {
                b bVar = this.mHelper;
                if (bVar != null) {
                    bVar.u4(true);
                }
                N();
                return;
            }
            b bVar2 = this.mHelper;
            if (bVar2 != null) {
                bVar2.u4(false);
            }
            T();
            this.mTSSViewModel.s();
        }
    }

    private final void E(String str, String str2) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        final DeviceProvisioneeNotifyParams deviceProvisioneeNotifyParams = new DeviceProvisioneeNotifyParams(str, str2);
        q<CloudResult<Void>> qVarO0 = this.mTSSViewModel.C(deviceProvisioneeNotifyParams).o0(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSController$notifyProvisionee$1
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
                com.tplink.iot.Utils.extension.l.x(this.this$0.mActivity, null, 1, null);
            }
        };
        q<CloudResult<Void>> qVarH = qVarO0.H(new df0.g() { // from class: com.tplink.iot.devicefeature.tss.view.b
            @Override // df0.g
            public final void accept(Object obj) {
                TSSController.F(lVar, obj);
            }
        });
        final yf0.l<CloudResult<Void>, pf0.j> lVar2 = new yf0.l<CloudResult<Void>, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSController$notifyProvisionee$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudResult<Void> cloudResult) {
                invoke2(cloudResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudResult<Void> cloudResult) {
                com.tplink.iot.Utils.extension.l.j();
                this.this$0.B(0, deviceProvisioneeNotifyParams);
            }
        };
        q<CloudResult<Void>> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.devicefeature.tss.view.c
            @Override // df0.g
            public final void accept(Object obj) {
                TSSController.G(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSController$notifyProvisionee$3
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
                com.tplink.iot.Utils.extension.l.j();
                this.this$0.B(u.a(th2), deviceProvisioneeNotifyParams);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devicefeature.tss.view.d
            @Override // df0.g
            public final void accept(Object obj) {
                TSSController.H(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    private final void I() {
        q<o1.a> qVarO0 = o1.d.a(AppContext.f64084c).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<o1.a, pf0.j> lVar = new yf0.l<o1.a, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSController$registerNetworkStatusChangeListener$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(o1.a aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(o1.a aVar) {
                boolean z11 = aVar.h() == NetworkInfo.State.CONNECTED;
                if (this.this$0.mLastNetworkConnected != z11) {
                    this.this$0.mLastNetworkConnected = z11;
                    this.this$0.D(z11);
                }
            }
        };
        this.mNetworkDisposable = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devicefeature.tss.view.a
            @Override // df0.g
            public final void accept(Object obj) {
                TSSController.J(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void N() {
        if (!this.enableRepeatScan) {
            this.mTSSViewModel.A();
            return;
        }
        com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
        qb0.a.d("TSS_Log", "TSSController startTSSScanning repeat: " + kotlin.jvm.internal.m.b(this.mActivity.getClass()).b());
        P(this, 0, 1, null);
    }

    private final void O(final int i11) {
        T();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        q<Long> qVarF1 = q.f1(i11, timeUnit);
        final TSSController$startTSScanningTimer$scanDisposable$1 tSSController$startTSScanningTimer$scanDisposable$1 = new TSSController$startTSScanningTimer$scanDisposable$1(this);
        q<R> qVarP = qVarF1.P(new df0.l() { // from class: com.tplink.iot.devicefeature.tss.view.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return TSSController.R(tSSController$startTSScanningTimer$scanDisposable$1, obj);
            }
        });
        final yf0.l<q<Object>, t<?>> lVar = new yf0.l<q<Object>, t<?>>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSController$startTSScanningTimer$scanDisposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final t<?> invoke(q<Object> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it.q(5 - i11, TimeUnit.SECONDS);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarP.x0(new df0.l() { // from class: com.tplink.iot.devicefeature.tss.view.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return TSSController.S(lVar, obj);
            }
        }).L0();
        q<Long> qVarO0 = q.f1(300L, timeUnit).o0(bf0.a.a());
        final yf0.l<Long, pf0.j> lVar2 = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSController$startTSScanningTimer$totalTimeDisposable$1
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
                TSSController.b bVar = this.this$0.mHelper;
                if (bVar != null) {
                    bVar.u4(false);
                }
                this.this$0.T();
            }
        };
        io.reactivex.disposables.b bVarL02 = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devicefeature.tss.view.j
            @Override // df0.g
            public final void accept(Object obj) {
                TSSController.Q(lVar2, obj);
            }
        }).L0();
        this.mScanningCompositeDisposable.c(bVarL0);
        this.mScanningCompositeDisposable.c(bVarL02);
    }

    static /* synthetic */ void P(TSSController tSSController, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        tSSController.O(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        this.mTSSViewModel.r();
        this.mScanningCompositeDisposable.e();
    }

    private final void U() {
        LiveData<p20.a<Integer>> liveDataZ = this.mTSSViewModel.z();
        LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
        final TSSController$subscribeToViewModel$1 tSSController$subscribeToViewModel$1 = new TSSController$subscribeToViewModel$1(this);
        liveDataZ.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.devicefeature.tss.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TSSController.V(tSSController$subscribeToViewModel$1, obj);
            }
        });
        LiveData<List<DeviceProvisioneeInfoResult>> liveDataT = this.mTSSViewModel.t();
        LifecycleOwner lifecycleOwner2 = this.mLifecycleOwner;
        final TSSController$subscribeToViewModel$2 tSSController$subscribeToViewModel$2 = new TSSController$subscribeToViewModel$2(this);
        liveDataT.observe(lifecycleOwner2, new Observer() { // from class: com.tplink.iot.devicefeature.tss.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TSSController.W(tSSController$subscribeToViewModel$2, obj);
            }
        });
        LiveData<List<DeviceProvisioneeInfoResult>> liveDataV = this.mTSSViewModel.v();
        LifecycleOwner lifecycleOwner3 = this.mLifecycleOwner;
        final TSSController$subscribeToViewModel$3 tSSController$subscribeToViewModel$3 = new TSSController$subscribeToViewModel$3(this);
        liveDataV.observe(lifecycleOwner3, new Observer() { // from class: com.tplink.iot.devicefeature.tss.view.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TSSController.X(tSSController$subscribeToViewModel$3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Y() {
        io.reactivex.disposables.b bVar = this.mNetworkDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        this.mNetworkDisposable = null;
    }

    private final void w(DeviceProvisioneeNotifyParams deviceProvisioneeNotifyParams) {
        DeviceProvisioneeInfoResult deviceProvisioneeInfoResultW = this.mTSSViewModel.w(deviceProvisioneeNotifyParams.getProvisioneeDeviceId());
        if (deviceProvisioneeInfoResultW == null) {
            return;
        }
        SoftAPBulbConnectAPActivity.Eh(this.mActivity, TSSUtils.e(this.mActivity, deviceProvisioneeInfoResultW, null, null, deviceProvisioneeNotifyParams.getSSID()), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(List<? extends DeviceProvisioneeInfoResult> list) {
        b bVar = this.mHelper;
        if (bVar != null) {
            if (list == null) {
                list = r.i();
            }
            bVar.Z4(list);
        }
    }

    public final void K(boolean z11) {
        this.enableRepeatScan = z11;
    }

    public final void L(b helper) {
        kotlin.jvm.internal.j.h(helper, "helper");
        this.mHelper = helper;
    }

    public final void M(String str) {
        if (str == null) {
            return;
        }
        DeviceProvisioneeInfoResult deviceProvisioneeInfoResultW = this.mTSSViewModel.w(str);
        List<String> sSIDs = deviceProvisioneeInfoResultW != null ? deviceProvisioneeInfoResultW.getSSIDs() : null;
        if (sSIDs == null) {
            sSIDs = r.i();
        }
        if (sSIDs.size() == 1) {
            a(str, ac0.a.a(sSIDs.get(0)));
            return;
        }
        TSSChooseNetworkFragment tSSChooseNetworkFragmentA = TSSChooseNetworkFragment.INSTANCE.a(str);
        tSSChooseNetworkFragmentA.cd(this);
        FragmentManager supportFragmentManager = this.mActivity.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "mActivity.supportFragmentManager");
        tSSChooseNetworkFragmentA.showSingle(supportFragmentManager);
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSChooseNetworkFragment.a
    public void a(String str, String str2) {
        E(str, str2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        U();
        I();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
        qb0.a.d("TSS_Log", "TSSController onDestroy");
        T();
        Y();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
        qb0.a.d("TSS_Log", "TSSController onStop");
        T();
    }

    public final List<DeviceProvisioneeInfoResult> y() {
        return this.mTSSViewModel.y();
    }

    public TSSController(FragmentActivity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        this.mScanningCompositeDisposable = new io.reactivex.disposables.a();
        this.mLifecycleOwner = activity;
        this.mTSSViewModel = (TSSViewModel) new ViewModelProvider(activity).get(TSSViewModel.class);
        this.mActivity = activity;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
    }
}
