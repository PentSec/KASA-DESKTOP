package com.tplink.iot.devices.dimmerplug.view;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.LayoutDimmerPlugSettingsFeatureExtBinding;
import com.tplink.iot.devicecommon.feature.LedStatusFeature;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devicefeature.defaultstates.IoTDefaultStatesActivity;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugSettingsViewModel;
import com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffState;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DimmerPlugSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0014R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lpf0/j;", "Oh", "Landroid/widget/FrameLayout;", "flFeatureExt", "lh", "subscribeToViewModel", "initView", "Landroid/view/View;", "v", "onClick", "onResume", "Lcom/tplink/iot/databinding/LayoutDimmerPlugSettingsFeatureExtBinding;", "g", "Lcom/tplink/iot/databinding/LayoutDimmerPlugSettingsFeatureExtBinding;", "mFeatureExtBinding", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugSettingsActivity extends IoTSettingsBaseActivity<DimmerPlugSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutDimmerPlugSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f39846i = new LinkedHashMap();

    public DimmerPlugSettingsActivity() {
        super(DimmerPlugSettingsViewModel.class);
    }

    public static final /* synthetic */ DimmerPlugSettingsViewModel Mh(DimmerPlugSettingsActivity dimmerPlugSettingsActivity) {
        return dimmerPlugSettingsActivity.qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oh(DelayActionInfoBean delayActionInfoBean) {
        LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding = null;
        if (delayActionInfoBean.getEnabled()) {
            LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding2 = this.mFeatureExtBinding;
            if (layoutDimmerPlugSettingsFeatureExtBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutDimmerPlugSettingsFeatureExtBinding = layoutDimmerPlugSettingsFeatureExtBinding2;
            }
            layoutDimmerPlugSettingsFeatureExtBinding.f37114d.setItemInfo(getString(R.string.time_seconds, Integer.valueOf(delayActionInfoBean.getTime())));
            return;
        }
        LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding3 = this.mFeatureExtBinding;
        if (layoutDimmerPlugSettingsFeatureExtBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutDimmerPlugSettingsFeatureExtBinding = layoutDimmerPlugSettingsFeatureExtBinding3;
        }
        layoutDimmerPlugSettingsFeatureExtBinding.f37114d.setItemInfo(getString(R.string.item_disabled));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void initView() {
        super.initView();
        LedStatusFeature.Companion companion = LedStatusFeature.INSTANCE;
        String mDeviceIdMD5 = getMDeviceIdMD5();
        LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding = this.mFeatureExtBinding;
        if (layoutDimmerPlugSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutDimmerPlugSettingsFeatureExtBinding = null;
        }
        companion.a(this, mDeviceIdMD5, layoutDimmerPlugSettingsFeatureExtBinding.f37116f);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_dimmer_plug_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(\n            lay…eatureExt, true\n        )");
        LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding = (LayoutDimmerPlugSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutDimmerPlugSettingsFeatureExtBinding;
        if (layoutDimmerPlugSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutDimmerPlugSettingsFeatureExtBinding = null;
        }
        zh(layoutDimmerPlugSettingsFeatureExtBinding);
        wh(true);
        View view = ph().f25785b;
        kotlin.jvm.internal.j.g(view, "mBinding.featureExtBottomDivider");
        view.setVisibility(8);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_brightness_preset) {
            uo.v.h(getMDeviceIdMD5());
            gotoActivityByDeviceIdMD5(DimmerPlugBrightnessPresetActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_default_state) {
            gotoActivityByDeviceIdMD5(IoTDefaultStatesActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_light_on_off_gradually) {
            uo.v.g(getMDeviceIdMD5());
            gotoActivityByDeviceIdMD5(DimmerPlugLightOnOffGradually.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_delay_off) {
            gotoActivityByDeviceIdMD5(SwitchSetDelayOffActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_dimming_calibration) {
            gotoActivityByDeviceIdMD5(DimmerPlugConnectLampsActivity.class, getMDeviceIdMD5());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (qh().getIsSupportBrightness().get()) {
            qh().C0().C();
        } else {
            qh().y0();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<DelayActionInfoBean> liveDataZ0 = qh().z0();
        final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugSettingsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DelayActionInfoBean delayActionInfoBean) {
                invoke2(delayActionInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DelayActionInfoBean delayActionInfoBean) {
                if (delayActionInfoBean != null) {
                    DimmerPlugSettingsActivity.this.Oh(delayActionInfoBean);
                }
            }
        };
        liveDataZ0.observe(this, new Observer() { // from class: com.tplink.iot.devices.dimmerplug.view.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DimmerPlugSettingsActivity.Ph(lVar, obj);
            }
        });
        LiveData<OnOffGraduallyInfoResult> liveDataD0 = qh().D0();
        final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar2 = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugSettingsActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                invoke2(onOffGraduallyInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                OnOffState off_state;
                OnOffState on_state;
                boolean zC = false;
                LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding = null;
                if (!((onOffGraduallyInfoResult == null || (on_state = onOffGraduallyInfoResult.getOn_state()) == null) ? false : kotlin.jvm.internal.j.c(on_state.getEnable(), Boolean.TRUE))) {
                    if (onOffGraduallyInfoResult != null && (off_state = onOffGraduallyInfoResult.getOff_state()) != null) {
                        zC = kotlin.jvm.internal.j.c(off_state.getEnable(), Boolean.TRUE);
                    }
                    if (!zC) {
                        LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding2 = DimmerPlugSettingsActivity.this.mFeatureExtBinding;
                        if (layoutDimmerPlugSettingsFeatureExtBinding2 == null) {
                            kotlin.jvm.internal.j.y("mFeatureExtBinding");
                        } else {
                            layoutDimmerPlugSettingsFeatureExtBinding = layoutDimmerPlugSettingsFeatureExtBinding2;
                        }
                        layoutDimmerPlugSettingsFeatureExtBinding.f37117g.setItemInfo(DimmerPlugSettingsActivity.this.getString(R.string.common_off));
                        return;
                    }
                }
                LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding3 = DimmerPlugSettingsActivity.this.mFeatureExtBinding;
                if (layoutDimmerPlugSettingsFeatureExtBinding3 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                } else {
                    layoutDimmerPlugSettingsFeatureExtBinding = layoutDimmerPlugSettingsFeatureExtBinding3;
                }
                layoutDimmerPlugSettingsFeatureExtBinding.f37117g.setItemInfo(DimmerPlugSettingsActivity.this.getString(R.string.common_on));
            }
        };
        liveDataD0.observe(this, new Observer() { // from class: com.tplink.iot.devices.dimmerplug.view.t0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DimmerPlugSettingsActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        LiveData<IoTPlugDevice> liveDataA0 = qh().A0();
        final yf0.l<IoTPlugDevice, pf0.j> lVar3 = new yf0.l<IoTPlugDevice, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugSettingsActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTPlugDevice ioTPlugDevice) {
                invoke2(ioTPlugDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTPlugDevice ioTPlugDevice) {
                LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding = null;
                String strA = com.tplink.iot.devicefeature.defaultstates.b.a(DimmerPlugSettingsActivity.this, ioTPlugDevice != null ? ioTPlugDevice.getDefaultStates() : null, DimmerPlugSettingsActivity.Mh(DimmerPlugSettingsActivity.this).getDefaultStatesTextHelper());
                LayoutDimmerPlugSettingsFeatureExtBinding layoutDimmerPlugSettingsFeatureExtBinding2 = DimmerPlugSettingsActivity.this.mFeatureExtBinding;
                if (layoutDimmerPlugSettingsFeatureExtBinding2 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                } else {
                    layoutDimmerPlugSettingsFeatureExtBinding = layoutDimmerPlugSettingsFeatureExtBinding2;
                }
                layoutDimmerPlugSettingsFeatureExtBinding.f37113c.setItemInfo(strA);
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.devices.dimmerplug.view.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DimmerPlugSettingsActivity.Qh(lVar3, obj);
            }
        });
    }
}
