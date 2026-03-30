package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.databinding.FragmentEnergyDataKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.adapter.EnergyDataSingleChartFragmentAdapter;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.plug.EnergyChartBottomDots;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnergyDataKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016R\u0016\u0010\u000f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyDataKasaStyleFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentEnergyDataKasaStyleBinding;", "", "isEmpty", "Lpf0/j;", "td", "isLoad", "ud", "", "getLayoutId", "initView", "Zc", "i", "I", "mPosition", "", "k", "Ljava/lang/String;", "mTag", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "o", "Lpf0/f;", "rd", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyDataKasaStyleFragment extends IoTMVVMBaseFragment<FragmentEnergyDataKasaStyleBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f45225p = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mTag = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataKasaStyleFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            EnergyDataKasaStyleFragment energyDataKasaStyleFragment = this.this$0;
            String mDeviceIdMD5 = energyDataKasaStyleFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = energyDataKasaStyleFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (PlugEnergyMonitorViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(energyDataKasaStyleFragment.requireActivity(), mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataKasaStyleFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnergyDataKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyDataKasaStyleFragment$a;", "", "", "deviceIdMD5", "", "position", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyDataKasaStyleFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final EnergyDataKasaStyleFragment a(String deviceIdMD5, int position) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("position", position);
            EnergyDataKasaStyleFragment energyDataKasaStyleFragment = new EnergyDataKasaStyleFragment();
            energyDataKasaStyleFragment.setArguments(bundle);
            return energyDataKasaStyleFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ FragmentEnergyDataKasaStyleBinding kd(EnergyDataKasaStyleFragment energyDataKasaStyleFragment) {
        return energyDataKasaStyleFragment.getMBinding();
    }

    private final PlugEnergyMonitorViewModel rd() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(EnergyDataKasaStyleFragment this$0, EnergyDataSingleChartFragmentAdapter adapter) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(adapter, "$adapter");
        this$0.getMBinding().f32766g.setCurrentItem(adapter.getItemCount() - 1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void td(boolean z11) {
        FragmentEnergyDataKasaStyleBinding mBinding = getMBinding();
        ud(false);
        FrameLayout flChart = mBinding.f32761b;
        kotlin.jvm.internal.j.g(flChart, "flChart");
        flChart.setVisibility(z11 ^ true ? 0 : 8);
        if (kotlin.jvm.internal.j.c(this.mTag, "year_energy")) {
            EnergyChartBottomDots bottomDots = mBinding.f32760a;
            kotlin.jvm.internal.j.g(bottomDots, "bottomDots");
            bottomDots.setVisibility(8);
        } else {
            EnergyChartBottomDots bottomDots2 = mBinding.f32760a;
            kotlin.jvm.internal.j.g(bottomDots2, "bottomDots");
            bottomDots2.setVisibility(z11 ^ true ? 0 : 8);
        }
        ViewPager2 vp2 = mBinding.f32766g;
        kotlin.jvm.internal.j.g(vp2, "vp2");
        vp2.setVisibility(z11 ^ true ? 0 : 8);
        TextView tvEmpty = mBinding.f32765f;
        kotlin.jvm.internal.j.g(tvEmpty, "tvEmpty");
        tvEmpty.setVisibility(z11 ? 0 : 8);
    }

    private final void ud(boolean z11) {
        RelativeLayout loadingView = getMBinding().f32763d;
        kotlin.jvm.internal.j.g(loadingView, "loadingView");
        loadingView.setVisibility(z11 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataE = rd().E(this.mTag);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<EnergyPowerDataResult, pf0.j> lVar = new yf0.l<EnergyPowerDataResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataKasaStyleFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EnergyPowerDataResult energyPowerDataResult) {
                invoke2(energyPowerDataResult);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult r3) {
                /*
                    r2 = this;
                    com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataKasaStyleFragment r0 = r2.this$0
                    if (r3 == 0) goto L1b
                    java.util.List r3 = r3.getData()
                    java.lang.Iterable r3 = (java.lang.Iterable) r3
                    java.lang.Comparable r3 = kotlin.collections.p.X(r3)
                    java.lang.Integer r3 = (java.lang.Integer) r3
                    r1 = 0
                    if (r3 == 0) goto L18
                    int r3 = r3.intValue()
                    goto L19
                L18:
                    r3 = r1
                L19:
                    if (r3 != 0) goto L1c
                L1b:
                    r1 = 1
                L1c:
                    com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataKasaStyleFragment.qd(r0, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataKasaStyleFragment$subscribeToViewModel$1.invoke2(com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult):void");
            }
        };
        mutableLiveDataE.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyDataKasaStyleFragment.yd(lVar, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataB = rd().B();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataKasaStyleFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                ViewPager2 viewPager2 = EnergyDataKasaStyleFragment.kd(this.this$0).f32766g;
                kotlin.jvm.internal.j.g(it, "it");
                viewPager2.setUserInputEnabled(it.booleanValue());
            }
        };
        mutableLiveDataB.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyDataKasaStyleFragment.Ad(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f45225p.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_energy_data_kasa_style;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        int i11 = arguments != null ? arguments.getInt("position") : 0;
        this.mPosition = i11;
        this.mTag = i11 != 0 ? i11 != 1 ? "year_energy" : "month_energy" : "day_energy";
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        final EnergyDataSingleChartFragmentAdapter energyDataSingleChartFragmentAdapter = new EnergyDataSingleChartFragmentAdapter(fragmentActivityRequireActivity, getMDeviceIdMD5(), this.mTag, null, 8, null);
        getMBinding().f32766g.setAdapter(energyDataSingleChartFragmentAdapter);
        getMBinding().f32766g.post(new Runnable() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.v0
            @Override // java.lang.Runnable
            public final void run() {
                EnergyDataKasaStyleFragment.sd(this.f45348a, energyDataSingleChartFragmentAdapter);
            }
        });
        EnergyChartBottomDots energyChartBottomDots = getMBinding().f32760a;
        String str = this.mTag;
        energyChartBottomDots.setDotsNum(kotlin.jvm.internal.j.c(str, "day_energy") ? 7 : kotlin.jvm.internal.j.c(str, "month_energy") ? 3 : 1);
        getMBinding().f32760a.setVisibility(8);
        getMBinding().f32766g.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataKasaStyleFragment.initView.2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i12) {
                EnergyDataKasaStyleFragment.kd(EnergyDataKasaStyleFragment.this).f32760a.c(i12);
            }
        });
        ud(true);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
