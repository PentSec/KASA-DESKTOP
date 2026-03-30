package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.FragmentEnergyMonitoringKasaStyleBinding;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataLandKasaStyleActivity;
import com.tplink.iot.view.iotplug.energymonitor.adapter.EnergyDataFragmentAdapter;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.plug.EnergyMonitoringKasaStyleViewV2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnergyMonitoringKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016R\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyMonitoringKasaStyleFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentEnergyMonitoringKasaStyleBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "onResume", "onDestroyView", "Zc", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "i", "Lpf0/f;", "rd", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyMonitoringKasaStyleFragment extends IoTMVVMBaseFragment<FragmentEnergyMonitoringKasaStyleBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f45239k = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyMonitoringKasaStyleFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            EnergyMonitoringKasaStyleFragment energyMonitoringKasaStyleFragment = this.this$0;
            String mDeviceIdMD5 = energyMonitoringKasaStyleFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = energyMonitoringKasaStyleFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (PlugEnergyMonitorViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(energyMonitoringKasaStyleFragment.requireActivity(), mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyMonitoringKasaStyleFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnergyMonitoringKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyMonitoringKasaStyleFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyMonitoringKasaStyleFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final EnergyMonitoringKasaStyleFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            EnergyMonitoringKasaStyleFragment energyMonitoringKasaStyleFragment = new EnergyMonitoringKasaStyleFragment();
            energyMonitoringKasaStyleFragment.setArguments(bundle);
            return energyMonitoringKasaStyleFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 != 0 ? i11 != 1 ? R.string.pem_year_tab : R.string.pem_month_tab : R.string.common_day);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(EnergyMonitoringKasaStyleFragment this$0, FragmentEnergyMonitoringKasaStyleBinding this_apply, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        EnergyDataLandKasaStyleActivity.Companion companion = EnergyDataLandKasaStyleActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        companion.a(fragmentActivityRequireActivity, this$0.getMDeviceIdMD5(), this_apply.f32826d.getCurrentItem());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<EnergyUsageResult> liveDataL = rd().L();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<EnergyUsageResult, pf0.j> lVar = new yf0.l<EnergyUsageResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyMonitoringKasaStyleFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EnergyUsageResult energyUsageResult) {
                invoke2(energyUsageResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EnergyUsageResult energyUsageResult) {
                this.this$0.getMBinding().f32823a.k(energyUsageResult);
            }
        };
        liveDataL.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyMonitoringKasaStyleFragment.ud(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataP = rd().P();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyMonitoringKasaStyleFragment$subscribeToViewModel$2

            /* JADX INFO: compiled from: EnergyMonitoringKasaStyleFragment.kt */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyMonitoringKasaStyleFragment$subscribeToViewModel$2$a", "Lcom/tplink/iot/widget/plug/EnergyMonitoringKasaStyleViewV2$a;", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements EnergyMonitoringKasaStyleViewV2.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ EnergyMonitoringKasaStyleFragment f45241a;

                a(EnergyMonitoringKasaStyleFragment energyMonitoringKasaStyleFragment) {
                    this.f45241a = energyMonitoringKasaStyleFragment;
                }

                @Override // com.tplink.iot.widget.plug.EnergyMonitoringKasaStyleViewV2.a
                public void d() {
                    Toast.makeText(this.f45241a.requireContext(), R.string.camera_share_tip_no_permission, 0).show();
                }
            }

            /* JADX INFO: compiled from: EnergyMonitoringKasaStyleFragment.kt */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyMonitoringKasaStyleFragment$subscribeToViewModel$2$b", "Lcom/tplink/iot/widget/plug/EnergyMonitoringKasaStyleViewV2$a;", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class b implements EnergyMonitoringKasaStyleViewV2.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ EnergyMonitoringKasaStyleFragment f45242a;

                b(EnergyMonitoringKasaStyleFragment energyMonitoringKasaStyleFragment) {
                    this.f45242a = energyMonitoringKasaStyleFragment;
                }

                @Override // com.tplink.iot.widget.plug.EnergyMonitoringKasaStyleViewV2.a
                public void d() {
                    FragmentActivity activity = this.f45242a.getActivity();
                    kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.libbaseui.base.core.BaseActivity");
                    ((BaseActivity) activity).gotoActivityByDeviceIdMD5(BillSettingActivity.class, this.f45242a.getMDeviceIdMD5());
                }
            }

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
                if (bool != null) {
                    EnergyMonitoringKasaStyleFragment energyMonitoringKasaStyleFragment = this.this$0;
                    boolean zBooleanValue = bool.booleanValue();
                    if (zBooleanValue) {
                        energyMonitoringKasaStyleFragment.getMBinding().f32823a.setClickListener(new a(energyMonitoringKasaStyleFragment));
                    } else {
                        energyMonitoringKasaStyleFragment.getMBinding().f32823a.setClickListener(new b(energyMonitoringKasaStyleFragment));
                    }
                    energyMonitoringKasaStyleFragment.getMBinding().f32823a.setBillSettingEnable(!zBooleanValue);
                }
            }
        };
        liveDataP.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyMonitoringKasaStyleFragment.yd(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f45239k.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_energy_monitoring_kasa_style;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        final FragmentEnergyMonitoringKasaStyleBinding mBinding = getMBinding();
        mBinding.f32826d.setUserInputEnabled(false);
        ViewPager2 viewPager2 = mBinding.f32826d;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        viewPager2.setAdapter(new EnergyDataFragmentAdapter(fragmentActivityRequireActivity, getMDeviceIdMD5()));
        mBinding.f32826d.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyMonitoringKasaStyleFragment$initView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (i11 == 0) {
                    uo.i.p(this.f45240a.getMDeviceIdMD5());
                } else if (i11 == 1) {
                    uo.i.q(this.f45240a.getMDeviceIdMD5());
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    uo.i.r(this.f45240a.getMDeviceIdMD5());
                }
            }
        });
        new TabLayoutMediator(mBinding.f32825c, mBinding.f32826d, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.g1
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                EnergyMonitoringKasaStyleFragment.sd(tab, i11);
            }
        }).attach();
        mBinding.f32824b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyMonitoringKasaStyleFragment.td(this.f45304a, mBinding, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        q1.b().d(0);
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (kotlin.collections.r.l(0, 1, 2).contains(Integer.valueOf(q1.b().a()))) {
            getMBinding().f32826d.setCurrentItem(q1.b().a());
        }
    }

    public final PlugEnergyMonitorViewModel rd() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }
}
