package com.tplink.iot.view.iotplug.energymonitor;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.databinding.FragmentEnergyDataBinding;
import com.tplink.iot.view.iotplug.energymonitor.adapter.EnergyDataSingleChartFragmentAdapter;
import com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandActivity;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.PowerStripBottomDots;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: EnergyDataFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0006\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/EnergyDataFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentEnergyDataBinding;", "", "", "energyData", "Ad", "", "isEmpty", "Lpf0/j;", "Ed", "getLayoutId", "initView", "Zc", "i", "I", "mPosition", "", "k", "Ljava/lang/String;", "mTag", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "o", "Lpf0/f;", "yd", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyDataFragment extends IoTMVVMBaseFragment<FragmentEnergyDataBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f51162p = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mTag = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyDataFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            EnergyDataFragment energyDataFragment = this.this$0;
            String mDeviceIdMD5 = energyDataFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = energyDataFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (PlugEnergyMonitorViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(energyDataFragment.requireActivity(), mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.EnergyDataFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnergyDataFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/EnergyDataFragment$a;", "", "", "deviceIdMD5", "", "position", "Lcom/tplink/iot/view/iotplug/energymonitor/EnergyDataFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final EnergyDataFragment a(String deviceIdMD5, int position) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("position", position);
            EnergyDataFragment energyDataFragment = new EnergyDataFragment();
            energyDataFragment.setArguments(bundle);
            return energyDataFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Ad(List<Integer> energyData) {
        if (energyData == null || energyData.size() != 24) {
            return 0;
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.X(energyData.subList(0, 12));
        return (num != null ? num.intValue() : 0) == 0 ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(EnergyDataFragment this$0, EnergyDataSingleChartFragmentAdapter adapter) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(adapter, "$adapter");
        if (this$0.isVisible()) {
            this$0.getMBinding().f32755f.setCurrentItem(adapter.getItemCount() - 1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(EnergyDataFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        EnergyDataLandActivity.Companion companion = EnergyDataLandActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        companion.a(fragmentActivityRequireActivity, this$0.getMDeviceIdMD5(), this$0.mPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ed(boolean z11) {
        FragmentEnergyDataBinding mBinding = getMBinding();
        FrameLayout flChart = mBinding.f32751b;
        kotlin.jvm.internal.j.g(flChart, "flChart");
        flChart.setVisibility(z11 ^ true ? 0 : 8);
        if (z11) {
            PowerStripBottomDots bottomDots = mBinding.f32750a;
            kotlin.jvm.internal.j.g(bottomDots, "bottomDots");
            bottomDots.setVisibility(8);
        } else if (!kotlin.jvm.internal.j.c(this.mTag, "year_energy")) {
            PowerStripBottomDots bottomDots2 = mBinding.f32750a;
            kotlin.jvm.internal.j.g(bottomDots2, "bottomDots");
            bottomDots2.setVisibility(0);
        }
        ViewPager2 vp2 = mBinding.f32755f;
        kotlin.jvm.internal.j.g(vp2, "vp2");
        vp2.setVisibility(z11 ^ true ? 0 : 8);
        TextView tvEmpty = mBinding.f32754e;
        kotlin.jvm.internal.j.g(tvEmpty, "tvEmpty");
        tvEmpty.setVisibility(z11 ? 0 : 8);
        ImageView imageView = getMBinding().f32753d;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivFullScreen");
        imageView.setVisibility(z11 ^ true ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ FragmentEnergyDataBinding pd(EnergyDataFragment energyDataFragment) {
        return energyDataFragment.getMBinding();
    }

    private final PlugEnergyMonitorViewModel yd() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataE = yd().E(this.mTag);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final EnergyDataFragment$subscribeToViewModel$1 energyDataFragment$subscribeToViewModel$1 = new EnergyDataFragment$subscribeToViewModel$1(this);
        mutableLiveDataE.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyDataFragment.Gd(energyDataFragment$subscribeToViewModel$1, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataB = yd().B();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyDataFragment$subscribeToViewModel$2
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
                ViewPager2 viewPager2 = EnergyDataFragment.pd(this.this$0).f32755f;
                kotlin.jvm.internal.j.g(it, "it");
                viewPager2.setUserInputEnabled(it.booleanValue());
            }
        };
        mutableLiveDataB.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyDataFragment.Ld(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f51162p.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_energy_data;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        int i11 = arguments != null ? arguments.getInt("position") : 0;
        this.mPosition = i11;
        this.mTag = i11 != 0 ? i11 != 1 ? "year_energy" : "month_energy" : "day_energy";
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        final EnergyDataSingleChartFragmentAdapter energyDataSingleChartFragmentAdapter = new EnergyDataSingleChartFragmentAdapter(fragmentActivityRequireActivity, getMDeviceIdMD5(), this.mTag, 1);
        getMBinding().f32755f.setAdapter(energyDataSingleChartFragmentAdapter);
        getMBinding().f32755f.post(new Runnable() { // from class: com.tplink.iot.view.iotplug.energymonitor.a
            @Override // java.lang.Runnable
            public final void run() {
                EnergyDataFragment.Cd(this.f51246a, energyDataSingleChartFragmentAdapter);
            }
        });
        getMBinding().f32753d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyDataFragment.Dd(this.f51283a, view);
            }
        });
        PowerStripBottomDots powerStripBottomDots = getMBinding().f32750a;
        String str = this.mTag;
        powerStripBottomDots.setDotsNum(kotlin.jvm.internal.j.c(str, "day_energy") ? 7 : kotlin.jvm.internal.j.c(str, "month_energy") ? 3 : 2);
        getMBinding().f32750a.setVisibility(8);
        getMBinding().f32755f.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyDataFragment.initView.3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i12) {
                EnergyDataFragment.pd(EnergyDataFragment.this).f32750a.c(i12);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
