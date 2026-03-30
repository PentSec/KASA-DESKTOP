package com.tplink.iot.devicefeature.tss.view;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.PeriodicWorkRequest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.databinding.FragmentTssProvisioneeDevicesBinding;
import com.tplink.iot.devicefeature.tss.adapter.TSSProvisioneeDeviceFragmentAdapter;
import com.tplink.iot.devicefeature.tss.viewmodel.TSSViewModel;
import com.tplink.iot.devicefeature.tss.widget.ScaleCircleNavigator;
import com.tplink.iot.devicefeature.tss.widget.ViewPager2Helper;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: compiled from: TSSHomeProvisioneeDevicesFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001@B\u0007¢\u0006\u0004\b=\u0010>J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0018\u0010\r\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0016\u0010\u0015\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u0005J\u0006\u0010\u001d\u001a\u00020\u0005J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010\"\u001a\u00020!H\u0016R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b6\u00107R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0005098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006A"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/view/TSSHomeProvisioneeDevicesFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentTssProvisioneeDevicesBinding;", "Lrp/a;", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "Lpf0/j;", "sd", "", "count", "Sd", "Ld", "", "provisioneeInfoList", "rd", "getLayoutId", "initView", "Landroid/widget/FrameLayout;", "wrapperView", "customizeWrapperView", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "customBehavior", "Lcom/tplink/iot/devicefeature/tss/view/TSSController;", "tssController", "Ad", "", "deviceId", "yd", "Cd", "Ed", "onDestroy", "value", "ud", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "g", "Lpf0/f;", "qd", "()Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "mTSSViewModel", "i", "Lcom/tplink/iot/devicefeature/tss/view/TSSController;", "mTSSController", "Lcom/tplink/iot/devicefeature/tss/adapter/TSSProvisioneeDeviceFragmentAdapter;", "k", "Lcom/tplink/iot/devicefeature/tss/adapter/TSSProvisioneeDeviceFragmentAdapter;", "mAdapter", "Lcom/tplink/iot/devicefeature/tss/widget/ScaleCircleNavigator;", "o", "Lcom/tplink/iot/devicefeature/tss/widget/ScaleCircleNavigator;", "mCircleNavigator", "Landroid/os/Handler;", "p", "pd", "()Landroid/os/Handler;", "mHandler", "Lkotlin/Function0;", "q", "Lyf0/a;", "mDismissCallback", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSHomeProvisioneeDevicesFragment extends BaseBottomSheetFragment<FragmentTssProvisioneeDevicesBinding> implements rp.a<DeviceProvisioneeInfoResult> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTSSViewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TSSController mTSSController;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TSSProvisioneeDeviceFragmentAdapter mAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ScaleCircleNavigator mCircleNavigator;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mHandler;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<pf0.j> mDismissCallback;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f39541r = new LinkedHashMap();

    public TSSHomeProvisioneeDevicesFragment() {
        final yf0.a<Fragment> aVar = new yf0.a<Fragment>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSHomeProvisioneeDevicesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Fragment invoke() {
                return this;
            }
        };
        this.mTSSViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(TSSViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSHomeProvisioneeDevicesFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) aVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.j.d(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
        this.mHandler = kotlin.b.b(new yf0.a<Handler>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSHomeProvisioneeDevicesFragment$mHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        this.mDismissCallback = new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSHomeProvisioneeDevicesFragment$mDismissCallback$1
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
                if (this.this$0.isVisible()) {
                    this.this$0.dismissAllowingStateLoss();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    private final void Ld() {
        LiveData<List<DeviceProvisioneeInfoResult>> liveDataV = qd().v();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final TSSHomeProvisioneeDevicesFragment$subscribeToViewModel$1 tSSHomeProvisioneeDevicesFragment$subscribeToViewModel$1 = new TSSHomeProvisioneeDevicesFragment$subscribeToViewModel$1(this);
        liveDataV.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devicefeature.tss.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TSSHomeProvisioneeDevicesFragment.Od(tSSHomeProvisioneeDevicesFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Sd(int i11) {
        ScaleCircleNavigator scaleCircleNavigator = this.mCircleNavigator;
        if (scaleCircleNavigator != null) {
            scaleCircleNavigator.setCircleCount(i11);
            scaleCircleNavigator.j();
        }
    }

    private final Handler pd() {
        return (Handler) this.mHandler.getValue();
    }

    private final TSSViewModel qd() {
        return (TSSViewModel) this.mTSSViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rd(List<? extends DeviceProvisioneeInfoResult> list) {
        List<? extends DeviceProvisioneeInfoResult> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
            qb0.a.d("TSS_Log", "TSSHomeProvisioneeDevicesFragment handleNewProvisioneeInfoListResult none dismiss.");
            dismissAllowingStateLoss();
        } else {
            com.tplink.iot.devicefeature.tss.utils.a aVar2 = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
            qb0.a.d("TSS_Log", "TSSHomeProvisioneeDevicesFragment handleNewProvisioneeInfoListResult update.");
            TSSProvisioneeDeviceFragmentAdapter tSSProvisioneeDeviceFragmentAdapter = this.mAdapter;
            if (tSSProvisioneeDeviceFragmentAdapter != null) {
                tSSProvisioneeDeviceFragmentAdapter.p(list);
            }
            Sd(list.size());
        }
    }

    private final void sd() {
        ScaleCircleNavigator scaleCircleNavigator = new ScaleCircleNavigator(requireContext());
        scaleCircleNavigator.setNormalCircleColor(ContextCompat.getColor(requireContext(), R.color.white_transparent_40));
        scaleCircleNavigator.setSelectedCircleColor(ContextCompat.getColor(requireContext(), R.color.white));
        scaleCircleNavigator.setCircleClickListener(new ScaleCircleNavigator.a() { // from class: com.tplink.iot.devicefeature.tss.view.n
            @Override // com.tplink.iot.devicefeature.tss.widget.ScaleCircleNavigator.a
            public final void a(int i11) {
                TSSHomeProvisioneeDevicesFragment.td(this.f39561a, i11);
            }
        });
        this.mCircleNavigator = scaleCircleNavigator;
        getMBinding().f35955b.setNavigator(scaleCircleNavigator);
        ViewPager2Helper viewPager2Helper = ViewPager2Helper.f39609a;
        MagicIndicator magicIndicator = getMBinding().f35955b;
        kotlin.jvm.internal.j.g(magicIndicator, "mBinding.magicIndicator");
        ViewPager2 viewPager2 = getMBinding().f35954a;
        kotlin.jvm.internal.j.g(viewPager2, "mBinding.fragmentViewpager");
        viewPager2Helper.a(magicIndicator, viewPager2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(TSSHomeProvisioneeDevicesFragment this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f35954a.setCurrentItem(i11);
    }

    public final void Ad(TSSController tSSController) {
        this.mTSSController = tSSController;
    }

    public final void Cd() {
        com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
        qb0.a.d("TSS_Log", "TSSProvisioneeDevicesFragment startAutoDismissTimer");
        Handler handlerPd = pd();
        final yf0.a<pf0.j> aVar2 = this.mDismissCallback;
        handlerPd.postDelayed(new Runnable() { // from class: com.tplink.iot.devicefeature.tss.view.o
            @Override // java.lang.Runnable
            public final void run() {
                TSSHomeProvisioneeDevicesFragment.Dd(aVar2);
            }
        }, PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS);
    }

    public final void Ed() {
        Handler handlerPd = pd();
        final yf0.a<pf0.j> aVar = this.mDismissCallback;
        handlerPd.removeCallbacks(new Runnable() { // from class: com.tplink.iot.devicefeature.tss.view.l
            @Override // java.lang.Runnable
            public final void run() {
                TSSHomeProvisioneeDevicesFragment.Gd(aVar);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f39541r.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
        behavior.setState(3);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customizeWrapperView(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(0);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_tss_provisionee_devices;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(false).cancelable(false).hideable(false).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        ViewPager2 viewPager2 = getMBinding().f35954a;
        viewPager2.setOrientation(0);
        viewPager2.setOffscreenPageLimit(2);
        int iA = wb0.a.a(requireContext(), 16.0f);
        View childAt = viewPager2.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setClipToPadding(false);
            recyclerView.setPadding(iA, 0, iA, 0);
        }
        ViewPager2 viewPager22 = getMBinding().f35954a;
        TSSProvisioneeDeviceFragmentAdapter tSSProvisioneeDeviceFragmentAdapter = new TSSProvisioneeDeviceFragmentAdapter(this);
        this.mAdapter = tSSProvisioneeDeviceFragmentAdapter;
        tSSProvisioneeDeviceFragmentAdapter.o(this);
        viewPager22.setAdapter(tSSProvisioneeDeviceFragmentAdapter);
        sd();
        Ld();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
        qb0.a.d("TSS_Log", "TSSProvisioneeDevicesFragment onDestroy: stopAutoDismissTimer");
        Ed();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // rp.a
    /* JADX INFO: renamed from: ud, reason: merged with bridge method [inline-methods] */
    public void T4(DeviceProvisioneeInfoResult value) {
        kotlin.jvm.internal.j.h(value, "value");
        TSSController tSSController = this.mTSSController;
        if (tSSController != null) {
            tSSController.M(value.getDeviceId());
        }
    }

    public final void yd(String deviceId) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        qd().q(deviceId);
        TSSProvisioneeDeviceFragmentAdapter tSSProvisioneeDeviceFragmentAdapter = this.mAdapter;
        if (tSSProvisioneeDeviceFragmentAdapter != null) {
            tSSProvisioneeDeviceFragmentAdapter.n(deviceId);
        }
        TSSProvisioneeDeviceFragmentAdapter tSSProvisioneeDeviceFragmentAdapter2 = this.mAdapter;
        if (tSSProvisioneeDeviceFragmentAdapter2 != null) {
            Sd(tSSProvisioneeDeviceFragmentAdapter2.getItemCount());
        }
        TSSProvisioneeDeviceFragmentAdapter tSSProvisioneeDeviceFragmentAdapter3 = this.mAdapter;
        if ((tSSProvisioneeDeviceFragmentAdapter3 != null ? tSSProvisioneeDeviceFragmentAdapter3.getItemCount() : 0) == 0) {
            dismissAllowingStateLoss();
        }
    }
}
