package com.tplink.iot.devices.powerstrip.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.adapter.iotplug.PowerStripSettingsAdapter;
import com.tplink.iot.databinding.LayoutPowerStripSettingsFeatureExtBinding;
import com.tplink.iot.devicecommon.feature.LedStatusFeature;
import com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel;
import com.tplink.iot.view.iotcommon.IoTSettingLocationSelectActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtpnetwork.enumerate.EnumPowerOnState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: PowerStripSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/PowerStripSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/powerstrip/viewmodel/PowerStripSettingsViewModel;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevices", "Lpf0/j;", "Oh", "Landroid/widget/FrameLayout;", "flFeatureExt", "lh", "initData", "initView", "Landroid/view/View;", "v", "onClick", "subscribeToViewModel", "Lcom/tplink/iot/databinding/LayoutPowerStripSettingsFeatureExtBinding;", "g", "Lcom/tplink/iot/databinding/LayoutPowerStripSettingsFeatureExtBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/adapter/iotplug/PowerStripSettingsAdapter;", "i", "Lcom/tplink/iot/adapter/iotplug/PowerStripSettingsAdapter;", "adapter", "", "k", "I", "startPosition", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerStripSettingsActivity extends IoTSettingsBaseActivity<PowerStripSettingsViewModel> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutPowerStripSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final PowerStripSettingsAdapter adapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int startPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f40740o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.powerstrip.view.PowerStripSettingsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerStripSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/PowerStripSettingsActivity$a;", "", "Landroid/content/Context;", "context", "", "parentDeviceIdMD5", "", "startPosition", "Lpf0/j;", "a", "START_POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String parentDeviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(parentDeviceIdMD5, "parentDeviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) PowerStripSettingsActivity.class);
            intent.putExtra("device_id_md5", parentDeviceIdMD5);
            intent.putExtra("start_position", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public PowerStripSettingsActivity() {
        super(PowerStripSettingsViewModel.class);
        this.adapter = new PowerStripSettingsAdapter();
        this.startPosition = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oh(List<? extends BaseALIoTDevice> list) {
        List<? extends BaseALIoTDevice> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            this.adapter.o(new ArrayList(), false);
            return;
        }
        Boolean value = qh().h0().getValue();
        if (value == null) {
            value = Boolean.TRUE;
        }
        this.adapter.o(list, !value.booleanValue());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.startPosition = intent != null ? intent.getIntExtra("start_position", -1) : -1;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void initView() {
        super.initView();
        LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding = null;
        if (this.startPosition != -1) {
            LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding2 = this.mFeatureExtBinding;
            if (layoutPowerStripSettingsFeatureExtBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutPowerStripSettingsFeatureExtBinding = layoutPowerStripSettingsFeatureExtBinding2;
            }
            layoutPowerStripSettingsFeatureExtBinding.f37756d.setVisibility(8);
            layoutPowerStripSettingsFeatureExtBinding.f37755c.setVisibility(8);
            qh().M0(this.startPosition);
            return;
        }
        ph().f25790g.setVisibility(8);
        ph().f25797s.setVisibility(8);
        ph().f25796r.setVisibility(8);
        LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding3 = this.mFeatureExtBinding;
        if (layoutPowerStripSettingsFeatureExtBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutPowerStripSettingsFeatureExtBinding3 = null;
        }
        layoutPowerStripSettingsFeatureExtBinding3.f37756d.setLayoutManager(new LinearLayoutManager(this));
        LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding4 = this.mFeatureExtBinding;
        if (layoutPowerStripSettingsFeatureExtBinding4 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutPowerStripSettingsFeatureExtBinding4 = null;
        }
        layoutPowerStripSettingsFeatureExtBinding4.f37756d.setAdapter(this.adapter);
        LedStatusFeature.Companion companion = LedStatusFeature.INSTANCE;
        String mDeviceIdMD5 = getMDeviceIdMD5();
        LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding5 = this.mFeatureExtBinding;
        if (layoutPowerStripSettingsFeatureExtBinding5 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutPowerStripSettingsFeatureExtBinding = layoutPowerStripSettingsFeatureExtBinding5;
        }
        companion.a(this, mDeviceIdMD5, layoutPowerStripSettingsFeatureExtBinding.f37754b);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_power_strip_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…_ext, flFeatureExt, true)");
        LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding = (LayoutPowerStripSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutPowerStripSettingsFeatureExtBinding;
        if (layoutPowerStripSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutPowerStripSettingsFeatureExtBinding = null;
        }
        zh(layoutPowerStripSettingsFeatureExtBinding);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        BaseALIoTDevice baseALIoTDevice;
        String deviceId;
        String deviceIdMD5 = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_default_state2) {
            PowerStripDefaultStatesActivity.fh(this, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_power_strip_location) {
            BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
            if (mBaseALIoTDevice == null || (deviceId = mBaseALIoTDevice.getDeviceId()) == null) {
                return;
            }
            IoTSettingLocationSelectActivity.mh(this, deviceId);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.item_device_info) {
            super.onClick(view);
            return;
        }
        BaseALIoTDevice mBaseALIoTDevice2 = getMBaseALIoTDevice();
        boolean z11 = false;
        if (mBaseALIoTDevice2 != null && !mBaseALIoTDevice2.isUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(IoTDeviceInfoCommonActivity.class, getMDeviceIdMD5());
            return;
        }
        List<BaseALIoTDevice> value = qh().D0().getValue();
        if (value != null && (baseALIoTDevice = (BaseALIoTDevice) CollectionsKt___CollectionsKt.N(value)) != null) {
            deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        }
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        gotoActivityByDeviceIdMD5(IoTDeviceInfoCommonActivity.class, deviceIdMD5);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<List<BaseALIoTDevice>> liveDataD0 = qh().D0();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.PowerStripSettingsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                PowerStripSettingsActivity.this.Oh(list);
                if (list == null || list.isEmpty()) {
                    PowerStripSettingsActivity.this.ph().f25796r.setItemInfo("");
                    return;
                }
                PowerStripSettingsActivity.this.ph().f25796r.setItemInfo(q.e(PowerStripSettingsActivity.this, list.get(0)));
                LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding = null;
                if (PowerStripSettingsActivity.this.startPosition == -1) {
                    LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding2 = PowerStripSettingsActivity.this.mFeatureExtBinding;
                    if (layoutPowerStripSettingsFeatureExtBinding2 == null) {
                        kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    } else {
                        layoutPowerStripSettingsFeatureExtBinding = layoutPowerStripSettingsFeatureExtBinding2;
                    }
                    layoutPowerStripSettingsFeatureExtBinding.f37753a.setItemInfo("");
                    return;
                }
                for (BaseALIoTDevice baseALIoTDevice : list) {
                    Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
                    if (z.k(baseALIoTDevice, PowerStripSettingsActivity.this.startPosition) && (localIoTDevice instanceof IoTPowerStripDevice)) {
                        DefaultStatesBean defaultStates = ((IoTPowerStripDevice) localIoTDevice).getDefaultStates();
                        String strB = (defaultStates == null || kotlin.jvm.internal.j.c(EnumPowerOnState.LAST_STATES.getType(), defaultStates.getType()) || defaultStates.getLightState() == null) ? com.tplink.libbaseui.base.utils.q.b(R.string.last_on_state) : defaultStates.getLightState().isOn() ? com.tplink.libbaseui.base.utils.q.b(R.string.status_on) : com.tplink.libbaseui.base.utils.q.b(R.string.status_off);
                        LayoutPowerStripSettingsFeatureExtBinding layoutPowerStripSettingsFeatureExtBinding3 = PowerStripSettingsActivity.this.mFeatureExtBinding;
                        if (layoutPowerStripSettingsFeatureExtBinding3 == null) {
                            kotlin.jvm.internal.j.y("mFeatureExtBinding");
                        } else {
                            layoutPowerStripSettingsFeatureExtBinding = layoutPowerStripSettingsFeatureExtBinding3;
                        }
                        layoutPowerStripSettingsFeatureExtBinding.f37753a.setItemInfo(strB);
                        return;
                    }
                }
            }
        };
        liveDataD0.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripSettingsActivity.Nh(lVar, obj);
            }
        });
    }
}
