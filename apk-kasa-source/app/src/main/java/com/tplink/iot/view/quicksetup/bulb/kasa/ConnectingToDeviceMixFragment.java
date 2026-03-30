package com.tplink.iot.view.quicksetup.bulb.kasa;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.TaskManager;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.kasadevices.onboarding.softap.view.common.KasaSoftApWiFiListActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.APInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sk.k;
import sk.l;
import uo.s;
import xk.b;
import ze0.q;
import zy.n;

/* JADX INFO: compiled from: ConnectingToDeviceMixFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/ob/connecting_ap")
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 t2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0001uB\u0007¢\u0006\u0004\br\u0010sJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0011H\u0002J&\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\u001a\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020\u0005H\u0016J\u0012\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010$H\u0016J\n\u0010'\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010)\u001a\u00020(H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016J\b\u0010,\u001a\u00020\u0005H\u0016J\u0016\u0010/\u001a\u00020\u00052\f\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010-H\u0016J\u0012\u00101\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\"\u00108\u001a\u00020\u00052\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\b\u00107\u001a\u0004\u0018\u000106H\u0016R\u001c\u0010<\u001a\n 9*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010;R\u0016\u0010\\\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020`0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010[R\u001b\u0010k\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010[¨\u0006v"}, d2 = {"Lcom/tplink/iot/view/quicksetup/bulb/kasa/ConnectingToDeviceMixFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/iot/view/quicksetup/bulb/kasa/b;", "Lcom/tplink/iot/view/quicksetup/bulb/kasa/a;", "Lsk/l;", "Lpf0/j;", "If", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/QuickSetupComponentResult;", "componentResult", "Ve", "wf", "tf", "qf", "Bf", "Ze", "jf", "Le", "", "Fe", "Ye", "errorMsg", "Ff", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "Lcom/tplink/iot/view/quicksetup/bulb/kasa/h;", "De", "view", "onViewCreated", "onResume", "onDestroyView", "Lsk/k;", "softAPSetupInterface", "ma", "f", "", "onBackPressed", "b0", "C0", "t0", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "J", "hwVer", "A0", "Y2", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "kotlin.jvm.PlatformType", "i", "Ljava/lang/String;", "TAG", "Lcom/tplinkra/iot/devices/DeviceContext;", "k", "Lcom/tplink/hellotp/features/onboarding/b;", "o", "Lsk/k;", "Lxk/a;", "p", "Lxk/a;", "viewDelegate", "Lcom/tplink/hellotp/ui/svg/AppSVGImageView;", "q", "Lcom/tplink/hellotp/ui/svg/AppSVGImageView;", "deviceBackgroundImageView", "r", "deviceArtworkImageView", "Lcom/tplink/hellotp/ui/lottie/KasaLottieAnimationView;", "s", "Lcom/tplink/hellotp/ui/lottie/KasaLottieAnimationView;", "animationView", "Lcom/tplink/hellotp/features/onboarding/OnboardingLoadingUIResourceResolver;", "v", "Lcom/tplink/hellotp/features/onboarding/OnboardingLoadingUIResourceResolver;", "uiResourceResolver", "Lcom/tplink/iot/view/quicksetup/bulb/utils/QuickSetupInfoBundle;", "w", "Lcom/tplink/iot/view/quicksetup/bulb/utils/QuickSetupInfoBundle;", "mQuickSetupInfo", "x", "deviceIdMD5", "y", "Z", "isDestroy", "z", "inNeedDisplayInherit", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/util/List;", "apList", "B", "isNeedGetInherit", "Lcom/tplink/iot/viewmodel/quicksetup/bulb/BulbQuickSetupViewModel;", "H", "Lpf0/f;", "Ke", "()Lcom/tplink/iot/viewmodel/quicksetup/bulb/BulbQuickSetupViewModel;", "quickSetupViewModel", "Lio/reactivex/disposables/b;", "I", "Lio/reactivex/disposables/b;", "bulbTdpDisposable", "L", "backToRefreshWifi", "<init>", "()V", "P", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ConnectingToDeviceMixFragment extends AbstractMvpFragment<b, a> implements b, l {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean isNeedGetInherit;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private io.reactivex.disposables.b bulbTdpDisposable;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean backToRefreshWifi;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.features.onboarding.b<DeviceContext> onboardingContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private k softAPSetupInterface;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private xk.a viewDelegate;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private AppSVGImageView deviceBackgroundImageView;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private AppSVGImageView deviceArtworkImageView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private KasaLottieAnimationView animationView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private OnboardingLoadingUIResourceResolver uiResourceResolver;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private volatile boolean isDestroy;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean inNeedDisplayInherit;
    public Map<Integer, View> M = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String TAG = ConnectingToDeviceMixFragment.class.getSimpleName();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private QuickSetupInfoBundle mQuickSetupInfo = new QuickSetupInfoBundle();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5 = "";

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final List<WirelessScanInfoBean> apList = new ArrayList();

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final pf0.f quickSetupViewModel = kotlin.b.b(new yf0.a<BulbQuickSetupViewModel>() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.ConnectingToDeviceMixFragment$quickSetupViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BulbQuickSetupViewModel invoke() {
            return (BulbQuickSetupViewModel) new ViewModelProvider(this.this$0).get(BulbQuickSetupViewModel.class);
        }
    });

    private final void Bf() {
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = this.uiResourceResolver;
        j.e(onboardingLoadingUIResourceResolver);
        com.tplink.hellotp.features.onboarding.b<DeviceContext> bVar = this.onboardingContext;
        j.e(bVar);
        String strC = onboardingLoadingUIResourceResolver.c(bVar.e0());
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        AppSVGImageView appSVGImageView = this.deviceArtworkImageView;
        j.e(appSVGImageView);
        appSVGImageView.setImageAsset(strC);
    }

    private final String Fe() {
        APInfo aPInfoI0;
        com.tplink.hellotp.features.onboarding.b<DeviceContext> bVar = this.onboardingContext;
        if (bVar == null || (aPInfoI0 = bVar.i0()) == null) {
            return null;
        }
        return aPInfoI0.getSSID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ff(String str) {
        if (this.isDestroy) {
            return;
        }
        this.isDestroy = true;
        ((a) this.f22611g).U0();
        new Handler().removeCallbacksAndMessages(null);
        b0();
    }

    private final void If() {
        LiveData<n<QuickSetupComponentResult>> liveDataY0 = Ke().y0();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        final yf0.l<n<QuickSetupComponentResult>, pf0.j> lVar = new yf0.l<n<QuickSetupComponentResult>, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.ConnectingToDeviceMixFragment$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(n<QuickSetupComponentResult> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<QuickSetupComponentResult> nVar) {
                if (nVar != null && nVar.b() == 0) {
                    this.this$0.Ve(nVar.a());
                } else {
                    qb0.a.e("getQsComponentResultLiveData fail");
                    this.this$0.Ff("get component fail");
                }
            }
        };
        liveDataY0.observe(fragmentActivityRequireActivity, new Observer() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ConnectingToDeviceMixFragment.Lf(lVar, obj);
            }
        });
        LiveData<n<List<WirelessScanInfoBean>>> liveDataE0 = Ke().E0();
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        final yf0.l<n<List<WirelessScanInfoBean>>, pf0.j> lVar2 = new yf0.l<n<List<WirelessScanInfoBean>>, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.ConnectingToDeviceMixFragment$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(n<List<WirelessScanInfoBean>> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<List<WirelessScanInfoBean>> nVar) {
                if (nVar == null || nVar.b() != 0) {
                    qb0.a.e("getWirelessScanInfoLiveData fail");
                    this.this$0.Ff("get wireless list fail");
                    s.E(this.this$0.mQuickSetupInfo.getDeviceType(), this.this$0.mQuickSetupInfo.getDeviceModel(), this.this$0.deviceIdMD5);
                    return;
                }
                this.this$0.apList.clear();
                if (nVar.a() != null) {
                    List list = this.this$0.apList;
                    List<WirelessScanInfoBean> listA = nVar.a();
                    j.g(listA, "dataWrapper.data");
                    list.addAll(listA);
                }
                if (!this.this$0.isNeedGetInherit) {
                    this.this$0.Ye();
                } else {
                    this.this$0.isNeedGetInherit = false;
                    this.this$0.Ke().s0();
                }
            }
        };
        liveDataE0.observe(fragmentActivityRequireActivity2, new Observer() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ConnectingToDeviceMixFragment.Pf(lVar2, obj);
            }
        });
        LiveData<n<InheritInfoResult>> liveDataT0 = Ke().t0();
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        final yf0.l<n<InheritInfoResult>, pf0.j> lVar3 = new yf0.l<n<InheritInfoResult>, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.ConnectingToDeviceMixFragment$subscribeViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(n<InheritInfoResult> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<InheritInfoResult> nVar) {
                boolean z11 = false;
                if (nVar == null || nVar.b() != 0) {
                    this.this$0.inNeedDisplayInherit = false;
                } else {
                    InheritInfoResult inheritInfoResultA = nVar.a();
                    ConnectingToDeviceMixFragment connectingToDeviceMixFragment = this.this$0;
                    if (inheritInfoResultA != null && inheritInfoResultA.isInheritStatus()) {
                        z11 = true;
                    }
                    connectingToDeviceMixFragment.inNeedDisplayInherit = z11;
                }
                this.this$0.Ye();
            }
        };
        liveDataT0.observe(fragmentActivityRequireActivity3, new Observer() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ConnectingToDeviceMixFragment.Sf(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BulbQuickSetupViewModel Ke() {
        return (BulbQuickSetupViewModel) this.quickSetupViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Le() {
        Ke().x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lf(yf0.l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pf(yf0.l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sf(yf0.l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ve(QuickSetupComponentResult quickSetupComponentResult) {
        if (com.tplink.iot.view.quicksetup.base.j.B(quickSetupComponentResult) <= 0) {
            qb0.a.e("parseComponentResult fail");
            Ff("parse component fail");
            return;
        }
        if (this.mQuickSetupInfo == null) {
            this.mQuickSetupInfo = new QuickSetupInfoBundle();
        }
        this.mQuickSetupInfo.setComponentResult(quickSetupComponentResult);
        String strH = r.h(com.tplink.iot.view.quicksetup.base.j.v(quickSetupComponentResult));
        if (!TextUtils.isEmpty(strH)) {
            this.mQuickSetupInfo.setDeviceModel(strH);
        }
        this.isNeedGetInherit = ix.a.e(this.mQuickSetupInfo);
        if (this.isDestroy) {
            return;
        }
        Ke().D0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ye() {
        if (this.isDestroy || getContext() == null) {
            qb0.a.f(this.TAG, "go to apList but context is null");
            return;
        }
        a aVar = (a) this.f22611g;
        if (aVar != null) {
            aVar.U0();
        }
        Intent intent = new Intent(getContext(), (Class<?>) KasaSoftApWiFiListActivity.class);
        Bundle bundle = new Bundle();
        if (this.mQuickSetupInfo == null) {
            this.mQuickSetupInfo = new QuickSetupInfoBundle();
        }
        this.mQuickSetupInfo.setBulbSSID(Fe());
        this.mQuickSetupInfo.setDeviceIdMD5(this.deviceIdMD5);
        QuickSetupInfoBundle quickSetupInfoBundle = this.mQuickSetupInfo;
        quickSetupInfoBundle.setOnBoardingType(ix.b.w(quickSetupInfoBundle.getDeviceType(), this.mQuickSetupInfo.getDeviceModel()));
        this.mQuickSetupInfo.setNeedDisplayInherit(this.inNeedDisplayInherit);
        bundle.putSerializable("quick_setup_bundle", this.mQuickSetupInfo);
        if (!this.apList.isEmpty()) {
            bundle.putSerializable("ap_ssid_list", (Serializable) this.apList);
        }
        intent.putExtras(bundle);
        this.isDestroy = true;
        startActivityForResult(intent, 102);
    }

    private final void Ze() {
        q<Boolean> qVarB1 = Ke().b1();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.ConnectingToDeviceMixFragment$sendTDPBroadcase$1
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
                if (this.this$0.isDestroy) {
                    return;
                }
                this.this$0.jf();
            }
        };
        qVarB1.G(new df0.g() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.f
            @Override // df0.g
            public final void accept(Object obj) {
                ConnectingToDeviceMixFragment.ff(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ff(yf0.l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jf() {
        q<i80.a> qVarD1;
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(getActivity()) || TextUtils.isEmpty(Fe())) {
            qb0.a.e("sendTDPBroadcast 2");
            qVarD1 = Ke().d1(ix.b.l(this.mQuickSetupInfo.getDeviceModel()));
            j.g(qVarD1, "{\n            TLog.e(\"se…o.deviceModel))\n        }");
        } else {
            qb0.a.e("sendTDPBroadcast 1");
            qVarD1 = Ke().e1(Fe(), ix.b.l(this.mQuickSetupInfo.getDeviceModel()));
            j.g(qVarD1, "{\n            TLog.e(\"se…o.deviceModel))\n        }");
        }
        final yf0.l<i80.a, pf0.j> lVar = new yf0.l<i80.a, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.ConnectingToDeviceMixFragment$sendTDPBroadcastInner$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(i80.a aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(i80.a aVar) {
                if (!aVar.d()) {
                    qb0.a.e("sendTDPBroadcast 4");
                    this.this$0.Ff("TDP scan fail");
                    return;
                }
                qb0.a.e("sendTDPBroadcast 3");
                ConnectingToDeviceMixFragment connectingToDeviceMixFragment = this.this$0;
                String strA = aVar.a();
                j.g(strA, "result.deviceIdMD5");
                connectingToDeviceMixFragment.deviceIdMD5 = strA;
                this.this$0.Le();
            }
        };
        this.bulbTdpDisposable = qVarD1.M0(new df0.g() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.g
            @Override // df0.g
            public final void accept(Object obj) {
                ConnectingToDeviceMixFragment.nf(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nf(yf0.l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void qf() {
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = this.uiResourceResolver;
        j.e(onboardingLoadingUIResourceResolver);
        String strA = onboardingLoadingUIResourceResolver.a();
        j.g(strA, "uiResourceResolver!!.resolveAnimationFilename()");
        KasaLottieAnimationView kasaLottieAnimationView = this.animationView;
        j.e(kasaLottieAnimationView);
        kasaLottieAnimationView.setAnimation(strA);
        KasaLottieAnimationView kasaLottieAnimationView2 = this.animationView;
        j.e(kasaLottieAnimationView2);
        kasaLottieAnimationView2.o(true);
        KasaLottieAnimationView kasaLottieAnimationView3 = this.animationView;
        j.e(kasaLottieAnimationView3);
        kasaLottieAnimationView3.q();
    }

    private final void tf() {
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = this.uiResourceResolver;
        j.e(onboardingLoadingUIResourceResolver);
        com.tplink.hellotp.features.onboarding.b<DeviceContext> bVar = this.onboardingContext;
        j.e(bVar);
        String strB = onboardingLoadingUIResourceResolver.b(bVar.e0());
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        AppSVGImageView appSVGImageView = this.deviceBackgroundImageView;
        j.e(appSVGImageView);
        appSVGImageView.setImageAsset(strB);
    }

    private final void wf() {
        tf();
        qf();
        Bf();
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.b
    public void A0(String str) {
        io.reactivex.disposables.b bVar = this.bulbTdpDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        k kVar = this.softAPSetupInterface;
        if (kVar == null || !this.f21519c || kVar == null) {
            return;
        }
        kVar.j(str);
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.b
    public void C0() {
        k kVar = this.softAPSetupInterface;
        if (kVar == null || !this.f21519c || kVar == null) {
            return;
        }
        kVar.c();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: De, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public h td() {
        TaskManager taskManagerQ = this.f21517a.q();
        AppManager appManagerC = this.f21517a.c();
        sk.n nVar = new sk.n(getContext(), new OnboardingNetworkChecker());
        Executor executorG = this.f21517a.g();
        j.f(executorG, "null cannot be cast to non-null type java.util.concurrent.ExecutorService");
        tk.d dVar = new tk.d((ExecutorService) executorG, zd0.a.s(getContext()));
        Handler handler = new Handler();
        OnboardingDiscoveryTimeoutPersistence.Companion companion = OnboardingDiscoveryTimeoutPersistence.INSTANCE;
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        return new h(taskManagerQ, appManagerC, nVar, dVar, handler, companion.a(contextRequireContext));
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.b
    public void J(com.tplink.hellotp.features.onboarding.b<?> bVar) {
        k kVar;
        io.reactivex.disposables.b bVar2 = this.bulbTdpDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        k kVar2 = this.softAPSetupInterface;
        if (kVar2 != null) {
            kVar2.h(bVar);
        }
        if (!this.f21519c || (kVar = this.softAPSetupInterface) == null) {
            return;
        }
        kVar.b0();
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.b
    public void Y2() {
        Ze();
    }

    public void _$_clearFindViewByIdCache() {
        this.M.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.b
    public void b0() {
        io.reactivex.disposables.b bVar = this.bulbTdpDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        k kVar = this.softAPSetupInterface;
        if (kVar == null || !this.f21519c || kVar == null) {
            return;
        }
        kVar.f();
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.softAPSetupInterface = kVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1) {
            return;
        }
        if (i11 == 102) {
            this.backToRefreshWifi = true;
            Ke().D0();
        } else {
            if (i11 != 103) {
                return;
            }
            Ze();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        Bundle arguments = getArguments();
        AddDeviceViewType addDeviceViewTypeFromValue = AddDeviceViewType.fromValue(arguments != null ? arguments.getString("EXTRA_KEY_ADD_DEVICE_TYPE") : null);
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("EXTRA_KEY_DEVICE_TYPE") : null;
        Bundle arguments3 = getArguments();
        String string2 = arguments3 != null ? arguments3.getString("EXTRA_KEY_DEVICE_MODEL") : null;
        Bundle arguments4 = getArguments();
        Serializable serializable = arguments4 != null ? arguments4.getSerializable("EXTRA_KEY_AP_INFO") : null;
        com.tplink.hellotp.features.onboarding.c cVar = new com.tplink.hellotp.features.onboarding.c(addDeviceViewTypeFromValue, string, string2, OnboardingStep.SOFT_AP_SETUP);
        this.onboardingContext = cVar;
        this.onboardingContext = new c.b(cVar).l((APInfo) serializable).k();
        if (addDeviceViewTypeFromValue == AddDeviceViewType.DEVICE_SMART_SWITCH) {
            this.mQuickSetupInfo.setDeviceModel(DeviceRegistry.SmartPlug.HS200);
        } else if (addDeviceViewTypeFromValue == AddDeviceViewType.DEVICE_SMART_DIMMER_HS220) {
            this.mQuickSetupInfo.setDeviceModel(DeviceRegistry.SmartPlug.HS220);
        }
        return inflater.inflate(R.layout.layout_connecting_progress, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getPresenter().b();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.isDestroy = false;
        if (this.backToRefreshWifi) {
            return;
        }
        getPresenter().D(this.onboardingContext);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AddDeviceViewType addDeviceViewTypeE0;
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.viewDelegate = new xk.a(view);
        this.uiResourceResolver = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        com.tplink.hellotp.features.onboarding.b<DeviceContext> bVar = this.onboardingContext;
        xk.b bVarE = new b.C0802b().f0(getString(R.string.wifi_setup_connecting_to_device_title, (bVar == null || (addDeviceViewTypeE0 = bVar.e0()) == null) ? null : addDeviceViewTypeE0.getDisplayString(getContext()))).c0(getString(R.string.wifi_setup_connecting_to_device_text)).E();
        xk.a aVar = this.viewDelegate;
        if (aVar != null) {
            aVar.d(bVarE);
        }
        View viewFindViewById = view.findViewById(R.id.image_svg_background);
        j.f(viewFindViewById, "null cannot be cast to non-null type com.tplink.hellotp.ui.svg.AppSVGImageView");
        this.deviceBackgroundImageView = (AppSVGImageView) viewFindViewById;
        this.animationView = (KasaLottieAnimationView) view.findViewById(R.id.view_animation);
        View viewFindViewById2 = view.findViewById(R.id.image_svg_foreground);
        j.f(viewFindViewById2, "null cannot be cast to non-null type com.tplink.hellotp.ui.svg.AppSVGImageView");
        this.deviceArtworkImageView = (AppSVGImageView) viewFindViewById2;
        wf();
        getPresenter().a();
        getPresenter().g(this.onboardingContext);
        If();
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.b
    public void t0() {
        k kVar = this.softAPSetupInterface;
        if (kVar == null || !this.f21519c || kVar == null) {
            return;
        }
        kVar.g();
    }
}
