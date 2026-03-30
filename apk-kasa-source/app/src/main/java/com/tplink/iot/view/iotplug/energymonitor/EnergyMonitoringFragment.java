package com.tplink.iot.view.iotplug.energymonitor;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.FragmentEnergyMonitoringBinding;
import com.tplink.iot.view.iotplug.energymonitor.adapter.EnergyDataFragmentAdapter;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.plug.EnergyMonitoringViewV2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnergyMonitoringFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016R\u001b\u0010\r\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/EnergyMonitoringFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentEnergyMonitoringBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Zc", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "i", "Lpf0/f;", "rd", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyMonitoringFragment extends IoTMVVMBaseFragment<FragmentEnergyMonitoringBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f51182k = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyMonitoringFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            EnergyMonitoringFragment energyMonitoringFragment = this.this$0;
            String mDeviceIdMD5 = energyMonitoringFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = energyMonitoringFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (PlugEnergyMonitorViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(energyMonitoringFragment.requireActivity(), mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.EnergyMonitoringFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnergyMonitoringFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/EnergyMonitoringFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/iotplug/energymonitor/EnergyMonitoringFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final EnergyMonitoringFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            EnergyMonitoringFragment energyMonitoringFragment = new EnergyMonitoringFragment();
            energyMonitoringFragment.setArguments(bundle);
            return energyMonitoringFragment;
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
    public static final void td(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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
        final yf0.l<EnergyUsageResult, pf0.j> lVar = new yf0.l<EnergyUsageResult, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyMonitoringFragment$subscribeToViewModel$1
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
                this.this$0.getMBinding().f32816a.o(energyUsageResult);
            }
        };
        liveDataL.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyMonitoringFragment.td(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataP = rd().P();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyMonitoringFragment$subscribeToViewModel$2

            /* JADX INFO: compiled from: EnergyMonitoringFragment.kt */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/EnergyMonitoringFragment$subscribeToViewModel$2$a", "Lcom/tplink/iot/widget/plug/EnergyMonitoringViewV2$a;", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements EnergyMonitoringViewV2.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ EnergyMonitoringFragment f51184a;

                a(EnergyMonitoringFragment energyMonitoringFragment) {
                    this.f51184a = energyMonitoringFragment;
                }

                @Override // com.tplink.iot.widget.plug.EnergyMonitoringViewV2.a
                public void d() {
                    Toast.makeText(this.f51184a.requireContext(), R.string.camera_share_tip_no_permission, 0).show();
                }
            }

            /* JADX INFO: compiled from: EnergyMonitoringFragment.kt */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/EnergyMonitoringFragment$subscribeToViewModel$2$b", "Lcom/tplink/iot/widget/plug/EnergyMonitoringViewV2$a;", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class b implements EnergyMonitoringViewV2.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ EnergyMonitoringFragment f51185a;

                b(EnergyMonitoringFragment energyMonitoringFragment) {
                    this.f51185a = energyMonitoringFragment;
                }

                @Override // com.tplink.iot.widget.plug.EnergyMonitoringViewV2.a
                public void d() {
                    FragmentActivity activity = this.f51185a.getActivity();
                    kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.libbaseui.base.core.BaseActivity");
                    ((BaseActivity) activity).gotoActivityByDeviceIdMD5(BillSettingActivity.class, this.f51185a.getMDeviceIdMD5());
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
                    EnergyMonitoringFragment energyMonitoringFragment = this.this$0;
                    boolean zBooleanValue = bool.booleanValue();
                    if (zBooleanValue) {
                        energyMonitoringFragment.getMBinding().f32816a.setClickListener(new a(energyMonitoringFragment));
                    } else {
                        energyMonitoringFragment.getMBinding().f32816a.setClickListener(new b(energyMonitoringFragment));
                    }
                    energyMonitoringFragment.getMBinding().f32816a.setBillSettingEnable(!zBooleanValue);
                }
            }
        };
        liveDataP.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyMonitoringFragment.ud(lVar2, obj);
            }
        });
        MediatorLiveData<String> mediatorLiveDataW = rd().w();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyMonitoringFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                if (str != null) {
                    EnergyMonitoringFragment energyMonitoringFragment = this.this$0;
                    if (str.length() > 0) {
                        energyMonitoringFragment.getMBinding().f32816a.m(str);
                    }
                }
            }
        };
        mediatorLiveDataW.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyMonitoringFragment.yd(lVar3, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f51182k.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_energy_monitoring;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        FragmentEnergyMonitoringBinding mBinding = getMBinding();
        mBinding.f32816a.setMCurrency(rd().v());
        mBinding.f32818c.setUserInputEnabled(false);
        ViewPager2 viewPager2 = mBinding.f32818c;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        viewPager2.setAdapter(new EnergyDataFragmentAdapter(fragmentActivityRequireActivity, getMDeviceIdMD5()));
        mBinding.f32818c.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyMonitoringFragment$initView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (i11 == 0) {
                    uo.i.p(this.f51183a.getMDeviceIdMD5());
                } else if (i11 == 1) {
                    uo.i.q(this.f51183a.getMDeviceIdMD5());
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    uo.i.r(this.f51183a.getMDeviceIdMD5());
                }
            }
        });
        new TabLayoutMediator(mBinding.f32817b, mBinding.f32818c, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.view.iotplug.energymonitor.h
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                EnergyMonitoringFragment.sd(tab, i11);
            }
        }).attach();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final PlugEnergyMonitorViewModel rd() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }
}
