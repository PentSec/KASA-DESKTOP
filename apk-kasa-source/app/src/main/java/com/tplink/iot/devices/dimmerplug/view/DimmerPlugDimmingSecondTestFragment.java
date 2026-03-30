package com.tplink.iot.devices.dimmerplug.view;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.databinding.FragmentWifiSwitchDimmingSecondTestBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingSecondTestFragment;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugSettingsViewModel;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.libpag.PAGView;

/* JADX INFO: compiled from: DimmerPlugDimmingSecondTestFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugDimmingSecondTestFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchDimmingSecondTestBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "onDestroy", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "g", "Lpf0/f;", "gd", "()Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "mViewModel", "Lio/reactivex/disposables/b;", "i", "Lio/reactivex/disposables/b;", "mDisposable0", "k", "mDisposable1", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugDimmingSecondTestFragment extends BaseBottomSheetFragment<FragmentWifiSwitchDimmingSecondTestBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDisposable0;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDisposable1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f39812o = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(DimmerPlugSettingsViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingSecondTestFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingSecondTestFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingSecondTestFragment$initView$1, reason: invalid class name */
    /* JADX INFO: compiled from: DimmerPlugDimmingSecondTestFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Long;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<Long, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(DimmerPlugDimmingSecondTestFragment this$0, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            try {
                FragmentActivity activity = this$0.getActivity();
                kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.devices.dimmerplug.view.DimmerPlugFindMinLightLevelActivity");
                DimmerPlugFindMinLightLevelActivity dimmerPlugFindMinLightLevelActivity = (DimmerPlugFindMinLightLevelActivity) activity;
                uo.v.e(dimmerPlugFindMinLightLevelActivity.getMDeviceMd5());
                this$0.startActivity(DimmerPlugCalibrationCompleteActivity.INSTANCE.a(dimmerPlugFindMinLightLevelActivity, dimmerPlugFindMinLightLevelActivity.getMDeviceMd5(), dimmerPlugFindMinLightLevelActivity.getMFromOnboarding(), dimmerPlugFindMinLightLevelActivity.getCommonQuickSetupBean()));
                this$0.dismissAllowingStateLoss();
                dimmerPlugFindMinLightLevelActivity.finish();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(DimmerPlugDimmingSecondTestFragment this$0, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.dismissAllowingStateLoss();
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
            invoke2(l11);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Long l11) {
            FragmentWifiSwitchDimmingSecondTestBinding fragmentWifiSwitchDimmingSecondTestBindingCd = DimmerPlugDimmingSecondTestFragment.cd(DimmerPlugDimmingSecondTestFragment.this);
            final DimmerPlugDimmingSecondTestFragment dimmerPlugDimmingSecondTestFragment = DimmerPlugDimmingSecondTestFragment.this;
            fragmentWifiSwitchDimmingSecondTestBindingCd.f36055e.setText(dimmerPlugDimmingSecondTestFragment.getString(R.string.test_complete));
            fragmentWifiSwitchDimmingSecondTestBindingCd.f36054d.setText(dimmerPlugDimmingSecondTestFragment.getString(R.string.test_complete_tip_content));
            KasaProgressBarButton kasaProgressBarButton = fragmentWifiSwitchDimmingSecondTestBindingCd.f36052b;
            kasaProgressBarButton.setVisibility(0);
            kasaProgressBarButton.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DimmerPlugDimmingSecondTestFragment.AnonymousClass1.c(dimmerPlugDimmingSecondTestFragment, view);
                }
            });
            com.tplink.iot.Utils.w0.n(fragmentWifiSwitchDimmingSecondTestBindingCd.f36051a, dimmerPlugDimmingSecondTestFragment.getString(R.string.back_to_adjust));
            TextView textView = fragmentWifiSwitchDimmingSecondTestBindingCd.f36051a;
            textView.setVisibility(0);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DimmerPlugDimmingSecondTestFragment.AnonymousClass1.d(dimmerPlugDimmingSecondTestFragment, view);
                }
            });
        }
    }

    public static final /* synthetic */ FragmentWifiSwitchDimmingSecondTestBinding cd(DimmerPlugDimmingSecondTestFragment dimmerPlugDimmingSecondTestFragment) {
        return dimmerPlugDimmingSecondTestFragment.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f39812o.clear();
    }

    public final DimmerPlugSettingsViewModel gd() {
        return (DimmerPlugSettingsViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_dimming_second_test;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topSpacedPixels(wb0.a.a(getContext(), 44.0f)).cancelable(false).skipCollapsed(true).fullscreen(false).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f36053c;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagWifiSwitch");
        PAGViewFeature.Companion.d(companion, this, pAGView, "dimmer_plug/p135_slow.pag", null, 8, null);
        this.mDisposable0 = gd().O0(new TestDimmerCalibrationParams(3000, 1000)).C();
        ze0.q<Long> qVarO0 = ze0.q.f1(7L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.mDisposable1 = qVarO0.M0(new df0.g() { // from class: com.tplink.iot.devices.dimmerplug.view.j
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugDimmingSecondTestFragment.jd(anonymousClass1, obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        io.reactivex.disposables.b bVar = this.mDisposable0;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.mDisposable1;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onDestroy();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
