package com.tplink.iot.view.iotplug.energymonitor;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.FragmentPowerMonitoringBinding;
import com.tplink.iot.view.iotplug.energymonitor.adapter.PowerDataFragmentAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PowerMonitoringFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PowerMonitoringFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentPowerMonitoringBinding;", "Lpf0/j;", "initView", "", "getLayoutId", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerMonitoringFragment extends IoTMVVMBaseFragment<FragmentPowerMonitoringBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f51239i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.PowerMonitoringFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerMonitoringFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PowerMonitoringFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/iotplug/energymonitor/PowerMonitoringFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PowerMonitoringFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            PowerMonitoringFragment powerMonitoringFragment = new PowerMonitoringFragment();
            powerMonitoringFragment.setArguments(bundle);
            return powerMonitoringFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 == 0 ? R.string.past_hours24 : R.string.past_days7);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f51239i.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_power_monitoring;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        FragmentPowerMonitoringBinding mBinding = getMBinding();
        ViewPager2 viewPager2 = mBinding.f33813b;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        viewPager2.setAdapter(new PowerDataFragmentAdapter(fragmentActivityRequireActivity, getMDeviceIdMD5()));
        mBinding.f33813b.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerMonitoringFragment$initView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (i11 == 0) {
                    uo.i.l(this.f51240a.getMDeviceIdMD5());
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    uo.i.o(this.f51240a.getMDeviceIdMD5());
                }
            }
        });
        new TabLayoutMediator(mBinding.f33812a, mBinding.f33813b, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.view.iotplug.energymonitor.c0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                PowerMonitoringFragment.jd(tab, i11);
            }
        }).attach();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
