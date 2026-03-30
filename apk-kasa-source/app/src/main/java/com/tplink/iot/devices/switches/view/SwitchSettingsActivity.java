package com.tplink.iot.devices.switches.view;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.LayoutSwitchSettingsFeatureExtBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devices.switches.viewmodel.SwitchSettingsViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0014J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/switches/viewmodel/SwitchSettingsViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lpf0/j;", "Jh", "initView", "subscribeToViewModel", "onResume", "Landroid/view/View;", "v", "onClick", "Landroid/widget/FrameLayout;", "flFeatureExt", "lh", "sh", "Lcom/tplink/iot/databinding/LayoutSwitchSettingsFeatureExtBinding;", "g", "Lcom/tplink/iot/databinding/LayoutSwitchSettingsFeatureExtBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "i", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "k", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchSettingsActivity extends IoTSettingsBaseActivity<SwitchSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutSwitchSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f41182o = new LinkedHashMap();

    public SwitchSettingsActivity() {
        super(SwitchSettingsViewModel.class);
    }

    private final void Jh(DelayActionInfoBean delayActionInfoBean) {
        LayoutSwitchSettingsFeatureExtBinding layoutSwitchSettingsFeatureExtBinding = null;
        if (delayActionInfoBean.getEnabled()) {
            LayoutSwitchSettingsFeatureExtBinding layoutSwitchSettingsFeatureExtBinding2 = this.mFeatureExtBinding;
            if (layoutSwitchSettingsFeatureExtBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutSwitchSettingsFeatureExtBinding = layoutSwitchSettingsFeatureExtBinding2;
            }
            layoutSwitchSettingsFeatureExtBinding.f38174a.setItemInfo(getString(R.string.time_seconds, Integer.valueOf(delayActionInfoBean.getTime())));
            return;
        }
        LayoutSwitchSettingsFeatureExtBinding layoutSwitchSettingsFeatureExtBinding3 = this.mFeatureExtBinding;
        if (layoutSwitchSettingsFeatureExtBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutSwitchSettingsFeatureExtBinding = layoutSwitchSettingsFeatureExtBinding3;
        }
        layoutSwitchSettingsFeatureExtBinding.f38174a.setItemInfo(getString(R.string.item_disabled));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(SwitchSettingsActivity this$0, DelayActionInfoBean delayActionInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (delayActionInfoBean != null) {
            this$0.Jh(delayActionInfoBean);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void initView() {
        super.initView();
        ItemInfoLayout itemInfoLayout = ph().f25795q;
        kotlin.jvm.internal.j.g(itemInfoLayout, "mBinding.itemInstallGuide");
        itemInfoLayout.setVisibility(0);
        LinearLayout linearLayout = ph().f25799w;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.layoutGroup");
        linearLayout.setVisibility(0);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_switch_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…_ext, flFeatureExt, true)");
        LayoutSwitchSettingsFeatureExtBinding layoutSwitchSettingsFeatureExtBinding = (LayoutSwitchSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutSwitchSettingsFeatureExtBinding;
        if (layoutSwitchSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutSwitchSettingsFeatureExtBinding = null;
        }
        zh(layoutSwitchSettingsFeatureExtBinding);
        wh(true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_delay_off) {
            gotoActivityByDeviceIdMD5(SwitchSetDelayOffActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_double_click) {
            gotoActivityByDeviceIdMD5(DoubleClickActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_install_guide) {
            gotoActivityByDeviceIdMD5(SwitchInstallGuideActivity.class, getMDeviceIdMD5());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        qh().u0();
        qh().w0();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void sh() {
        ThingFirmware value = qh().Q().getValue();
        if (!(value != null && value.isNeedToUpgrade())) {
            super.sh();
            return;
        }
        FirmwareErrorStatusFeature firmwareErrorStatusFeature = this.mFirmwareErrorStatusFeature;
        if (firmwareErrorStatusFeature != null && firmwareErrorStatusFeature.i()) {
            FirmwareErrorStatusUtils.e(this, getMBaseALIoTDevice(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchSettingsActivity$gotoFirmwareUpdateActivity$1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }
            }, null, 8, null);
            return;
        }
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        if (lowBatteryFeature.n()) {
            DeviceLowBatteryUtils.d(this, getMBaseALIoTDevice());
        } else {
            super.sh();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        qh().v0().observe(this, new Observer() { // from class: com.tplink.iot.devices.switches.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchSettingsActivity.Kh(this.f41194a, (DelayActionInfoBean) obj);
            }
        });
        if (!qh().getIsDeviceUser()) {
            this.mFirmwareErrorStatusFeature = FirmwareErrorStatusFeature.Companion.b(FirmwareErrorStatusFeature.INSTANCE, this, null, qh().getFirmwareErrorStatusFeatureHelper(), null, 8, null);
        }
        LowBatteryFeature lowBatteryFeatureA = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), qh().getLowBatteryFeatureHelper());
        this.mLowBatteryFeature = lowBatteryFeatureA;
        if (lowBatteryFeatureA == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeatureA = null;
        }
        lowBatteryFeatureA.h();
    }
}
