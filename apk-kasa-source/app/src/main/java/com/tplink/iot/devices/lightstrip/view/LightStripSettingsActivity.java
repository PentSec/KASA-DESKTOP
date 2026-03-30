package com.tplink.iot.devices.lightstrip.view;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.LayoutLightStripSettingsFeatureExtBinding;
import com.tplink.iot.databinding.LayoutLightStripSettingsOtherExtBinding;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devices.lightstrip.view.LightStripPlacementGuideActivity;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripSettingsViewModel;
import com.tplink.iot.view.quicksetup.lightstrip.LightStripUserGuideActivity;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightStripSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0014J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripSettingsViewModel;", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "lightStrip", "Lpf0/j;", "Mh", "initView", "Landroid/view/View;", "v", "onClick", "subscribeToViewModel", "onResume", "Landroid/widget/FrameLayout;", "flFeatureExt", "lh", "flOtherExt", "mh", "Lcom/tplink/iot/databinding/LayoutLightStripSettingsFeatureExtBinding;", "g", "Lcom/tplink/iot/databinding/LayoutLightStripSettingsFeatureExtBinding;", "mFeatureExtBinding", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripSettingsActivity extends IoTSettingsBaseActivity<LightStripSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutLightStripSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f40268i = new LinkedHashMap();

    public LightStripSettingsActivity() {
        super(LightStripSettingsViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(LightStripSettingsActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.qh().I0(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(LightStripSettingsActivity this$0, IoTLightStripDevice ioTLightStripDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (ioTLightStripDevice != null) {
            this$0.Mh(ioTLightStripDevice);
        }
    }

    private final void Mh(IoTLightStripDevice ioTLightStripDevice) {
        DefaultStatesBean defaultStates = ioTLightStripDevice.getDefaultStates();
        if (defaultStates != null) {
            LayoutLightStripSettingsFeatureExtBinding layoutLightStripSettingsFeatureExtBinding = this.mFeatureExtBinding;
            if (layoutLightStripSettingsFeatureExtBinding == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
                layoutLightStripSettingsFeatureExtBinding = null;
            }
            layoutLightStripSettingsFeatureExtBinding.f37479a.setItemInfo(kotlin.jvm.internal.j.c(defaultStates.getType(), "custom") ? getString(R.string.common_custom) : getString(R.string.last_on_state));
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void initView() {
        super.initView();
        LayoutLightStripSettingsFeatureExtBinding layoutLightStripSettingsFeatureExtBinding = this.mFeatureExtBinding;
        LayoutLightStripSettingsFeatureExtBinding layoutLightStripSettingsFeatureExtBinding2 = null;
        if (layoutLightStripSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutLightStripSettingsFeatureExtBinding = null;
        }
        layoutLightStripSettingsFeatureExtBinding.f37483e.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.lightstrip.view.e0
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                LightStripSettingsActivity.Kh(this.f40281a, compoundButton, z11, z12);
            }
        });
        LayoutLightStripSettingsFeatureExtBinding layoutLightStripSettingsFeatureExtBinding3 = this.mFeatureExtBinding;
        if (layoutLightStripSettingsFeatureExtBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutLightStripSettingsFeatureExtBinding3 = null;
        }
        ItemSettingLayout itemSettingLayout = layoutLightStripSettingsFeatureExtBinding3.f37479a;
        kotlin.jvm.internal.j.g(itemSettingLayout, "mFeatureExtBinding.itemDefaultState");
        itemSettingLayout.setVisibility(so.a.h(getMDeviceIdMD5(), EnumIoTComponent.DEFAULT_STATES) ? 0 : 8);
        LayoutLightStripSettingsFeatureExtBinding layoutLightStripSettingsFeatureExtBinding4 = this.mFeatureExtBinding;
        if (layoutLightStripSettingsFeatureExtBinding4 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutLightStripSettingsFeatureExtBinding2 = layoutLightStripSettingsFeatureExtBinding4;
        }
        ItemInfoLayout itemInfoLayout = layoutLightStripSettingsFeatureExtBinding2.f37482d;
        kotlin.jvm.internal.j.g(itemInfoLayout, "mFeatureExtBinding.itemStripLength");
        itemInfoLayout.setVisibility(so.a.h(getMDeviceIdMD5(), EnumIoTComponent.SEGMENT) ? 0 : 8);
        ph().f25799w.setVisibility(0);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_light_strip_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…_ext, flFeatureExt, true)");
        LayoutLightStripSettingsFeatureExtBinding layoutLightStripSettingsFeatureExtBinding = (LayoutLightStripSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutLightStripSettingsFeatureExtBinding;
        if (layoutLightStripSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutLightStripSettingsFeatureExtBinding = null;
        }
        zh(layoutLightStripSettingsFeatureExtBinding);
        wh(true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void mh(FrameLayout flOtherExt) {
        kotlin.jvm.internal.j.h(flOtherExt, "flOtherExt");
        zh((LayoutLightStripSettingsOtherExtBinding) DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_light_strip_settings_other_ext, flOtherExt, true));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_default_state) {
            gotoActivityByDeviceIdMD5(LightStripSetDefaultStateActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_strip_length) {
            gotoActivityByDeviceIdMD5(LightStripSetLengthActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_feature_tutorial) {
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.item_placement_guide) {
            if (numValueOf != null && numValueOf.intValue() == R.id.item_control_button) {
                startActivity(LightStripUserGuideActivity.eh(this, false));
                return;
            } else {
                super.onClick(view);
                return;
            }
        }
        LightStripPlacementGuideActivity.Companion companion = LightStripPlacementGuideActivity.INSTANCE;
        BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
        String deviceModel = mBaseALIoTDevice != null ? mBaseALIoTDevice.getDeviceModel() : null;
        if (deviceModel == null) {
            deviceModel = "";
        }
        companion.a(this, deviceModel, false);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (kotlin.jvm.internal.j.c(qh().D0().getValue(), Boolean.TRUE)) {
            qh().A0();
        }
        if (qh().getIsSupportSegment()) {
            qh().x0();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        qh().w0().observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripSettingsActivity.Lh(this.f40279a, (IoTLightStripDevice) obj);
            }
        });
    }
}
