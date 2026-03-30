package com.tplink.iot.devices.wifiswitch.view.dimmingcalibration;

import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentWifiSwitchDimmingSecondTestBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import io.reactivex.subjects.PublishSubject;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: WiFiSwitchDimmingSecondTestFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingSecondTestFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchDimmingSecondTestBinding;", "Lpf0/j;", "rd", "sd", "", "getLayoutId", "initView", "onDestroy", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "g", "Lpf0/f;", "qd", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "Lio/reactivex/disposables/b;", "i", "Lio/reactivex/disposables/b;", "mDisposable0", "Lio/reactivex/subjects/PublishSubject;", "", "k", "Lio/reactivex/subjects/PublishSubject;", "subject", "Landroid/os/CountDownTimer;", "o", "Landroid/os/CountDownTimer;", "timer", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchDimmingSecondTestFragment extends BaseBottomSheetFragment<FragmentWifiSwitchDimmingSecondTestBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDisposable0;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private PublishSubject<Boolean> subject;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f41891p = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(WiFiSwitchSettingsViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingSecondTestFragment$special$$inlined$activityViewModels$default$1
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
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingSecondTestFragment$special$$inlined$activityViewModels$default$2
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

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final CountDownTimer timer = new b();

    /* JADX INFO: renamed from: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingSecondTestFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchDimmingSecondTestFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingSecondTestFragment$a;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(FragmentManager fragmentManager) {
            kotlin.jvm.internal.j.h(fragmentManager, "fragmentManager");
            new WiFiSwitchDimmingSecondTestFragment().showSingle(fragmentManager);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: WiFiSwitchDimmingSecondTestFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingSecondTestFragment$b", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "Lpf0/j;", "onTick", "onFinish", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends CountDownTimer {
        b() {
            super(7000L, 100L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            PublishSubject publishSubject = WiFiSwitchDimmingSecondTestFragment.this.subject;
            if (publishSubject != null) {
                publishSubject.onNext(Boolean.TRUE);
            }
            PublishSubject publishSubject2 = WiFiSwitchDimmingSecondTestFragment.this.subject;
            if (publishSubject2 != null) {
                publishSubject2.onComplete();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            long j12 = ((long) 7000) - j11;
            if (j12 > 0) {
                int iG = com.tplink.iot.devices.wifiswitch.utils.a.g((int) j12, 7000);
                KasaProgressBarButton kasaProgressBarButton = WiFiSwitchDimmingSecondTestFragment.kd(WiFiSwitchDimmingSecondTestFragment.this).f36052b;
                String str = String.format("%s %d%%", Arrays.copyOf(new Object[]{WiFiSwitchDimmingSecondTestFragment.this.getString(R.string.action_testing), Integer.valueOf(iG)}, 2));
                kotlin.jvm.internal.j.g(str, "format(this, *args)");
                kasaProgressBarButton.setProgressModeAndTextParamsWithAnim(iG, str, 100);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(WiFiSwitchDimmingSecondTestFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.rd();
    }

    public static final /* synthetic */ FragmentWifiSwitchDimmingSecondTestBinding kd(WiFiSwitchDimmingSecondTestFragment wiFiSwitchDimmingSecondTestFragment) {
        return wiFiSwitchDimmingSecondTestFragment.getMBinding();
    }

    private final void rd() {
        sd();
        FragmentWifiSwitchDimmingSecondTestBinding mBinding = getMBinding();
        KasaProgressBarButton kasaProgressBarButton = getMBinding().f36052b;
        String str = String.format("%s %d%%", Arrays.copyOf(new Object[]{getString(R.string.action_testing), 0}, 2));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        kasaProgressBarButton.setProgressModeAndTextParams(0, str);
        KasaProgressBarButton btnNext = mBinding.f36052b;
        kotlin.jvm.internal.j.g(btnNext, "btnNext");
        btnNext.setVisibility(0);
        this.timer.start();
    }

    private final void sd() {
        final FragmentWifiSwitchDimmingSecondTestBinding mBinding = getMBinding();
        if (this.subject != null) {
            this.subject = null;
        }
        PublishSubject<Boolean> publishSubjectX1 = PublishSubject.x1();
        publishSubjectX1.R0(jf0.a.c()).o0(bf0.a.a()).B(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.e
            @Override // df0.a
            public final void run() {
                WiFiSwitchDimmingSecondTestFragment.td(mBinding, this);
            }
        }).L0();
        this.subject = publishSubjectX1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(FragmentWifiSwitchDimmingSecondTestBinding this_run, final WiFiSwitchDimmingSecondTestFragment this$0) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_run.f36055e.setText(this$0.getString(R.string.test_complete));
        this_run.f36054d.setText(this$0.getString(R.string.test_complete_tip_content));
        KasaProgressBarButton kasaProgressBarButton = this_run.f36052b;
        kasaProgressBarButton.setModeAndTextParams(0, this$0.getString(R.string.dimming_test_success));
        kasaProgressBarButton.setVisibility(0);
        kasaProgressBarButton.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingSecondTestFragment.ud(this.f41940a, view);
            }
        });
        w0.n(this_run.f36051a, this$0.getString(R.string.back_to_adjust));
        TextView textView = this_run.f36051a;
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingSecondTestFragment.yd(this.f41942a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(WiFiSwitchDimmingSecondTestFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        try {
            FragmentActivity activity = this$0.getActivity();
            kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMinLightLevelActivity");
            WiFiSwitchFindMinLightLevelActivity wiFiSwitchFindMinLightLevelActivity = (WiFiSwitchFindMinLightLevelActivity) activity;
            uo.v.e(wiFiSwitchFindMinLightLevelActivity.getMDeviceMd5());
            wiFiSwitchFindMinLightLevelActivity.xh();
            this$0.dismissAllowingStateLoss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(WiFiSwitchDimmingSecondTestFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        try {
            FragmentActivity activity = this$0.getActivity();
            kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMinLightLevelActivity");
            ((WiFiSwitchFindMinLightLevelActivity) activity).yh();
            this$0.dismissAllowingStateLoss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f41891p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_dimming_second_test;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().hideable(false).draggable(false).cancelable(false).skipCollapsed(true).fullscreen(true).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f36053c;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagWifiSwitch");
        PAGViewFeature.Companion.d(companion, this, pAGView, "wifi_switch/wifi_switch_dimming_calibration_smooth.pag", null, 8, null);
        this.mDisposable0 = qd().n1(new TestDimmerCalibrationParams(3000, 1000)).k(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.d
            @Override // df0.a
            public final void run() {
                WiFiSwitchDimmingSecondTestFragment.Ad(this.f41935a);
            }
        }).C();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        io.reactivex.disposables.b bVar = this.mDisposable0;
        if (bVar != null) {
            bVar.dispose();
        }
        this.subject = null;
        this.timer.cancel();
        super.onDestroy();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final WiFiSwitchSettingsViewModel qd() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }
}
