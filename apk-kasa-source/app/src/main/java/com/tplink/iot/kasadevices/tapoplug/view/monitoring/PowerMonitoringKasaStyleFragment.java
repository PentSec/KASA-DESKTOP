package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.FragmentPowerMonitoringKasaStyleBinding;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataLandKasaStyleActivity;
import com.tplink.iot.view.iotplug.energymonitor.adapter.PowerDataFragmentAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PowerMonitoringKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/PowerMonitoringKasaStyleFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentPowerMonitoringKasaStyleBinding;", "Lpf0/j;", "initView", "onResume", "onDestroyView", "", "getLayoutId", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerMonitoringKasaStyleFragment extends IoTMVVMBaseFragment<FragmentPowerMonitoringKasaStyleBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f45269i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerMonitoringKasaStyleFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerMonitoringKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/PowerMonitoringKasaStyleFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/PowerMonitoringKasaStyleFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PowerMonitoringKasaStyleFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            PowerMonitoringKasaStyleFragment powerMonitoringKasaStyleFragment = new PowerMonitoringKasaStyleFragment();
            powerMonitoringKasaStyleFragment.setArguments(bundle);
            return powerMonitoringKasaStyleFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 == 0 ? R.string.past_hours24 : R.string.past_days7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(PowerMonitoringKasaStyleFragment this$0, FragmentPowerMonitoringKasaStyleBinding this_apply, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        PowerDataLandKasaStyleActivity.Companion companion = PowerDataLandKasaStyleActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        companion.a(fragmentActivityRequireActivity, this$0.getMDeviceIdMD5(), this_apply.f33820c.getCurrentItem());
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f45269i.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_power_monitoring_kasa_style;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        final FragmentPowerMonitoringKasaStyleBinding mBinding = getMBinding();
        mBinding.f33820c.setUserInputEnabled(false);
        ViewPager2 viewPager2 = mBinding.f33820c;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        viewPager2.setAdapter(new PowerDataFragmentAdapter(fragmentActivityRequireActivity, getMDeviceIdMD5()));
        mBinding.f33820c.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerMonitoringKasaStyleFragment$initView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (i11 == 0) {
                    uo.i.l(this.f45270a.getMDeviceIdMD5());
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    uo.i.o(this.f45270a.getMDeviceIdMD5());
                }
            }
        });
        new TabLayoutMediator(mBinding.f33819b, mBinding.f33820c, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.z1
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                PowerMonitoringKasaStyleFragment.kd(tab, i11);
            }
        }).attach();
        mBinding.f33818a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PowerMonitoringKasaStyleFragment.pd(this.f45278a, mBinding, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        q1.b().e(0);
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (kotlin.collections.r.l(0, 1).contains(Integer.valueOf(q1.b().c()))) {
            getMBinding().f33820c.setCurrentItem(q1.b().c());
        }
    }
}
