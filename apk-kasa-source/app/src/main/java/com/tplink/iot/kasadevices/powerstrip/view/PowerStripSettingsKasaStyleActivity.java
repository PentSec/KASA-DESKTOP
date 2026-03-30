package com.tplink.iot.kasadevices.powerstrip.view;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.LayoutPowerStripSettingsFeatureExtKasaStyleBinding;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingLocationSelectActivity;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity;
import com.tplink.iot.kasadevices.powerstrip.adapter.PowerStripSettingsKasaStyleAdapter;
import com.tplink.iot.kasadevices.tapoplug.view.ledcontrol.TapoLedStatusKasaStyleActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;
import com.tplink.libtpnetwork.enumerate.EnumPowerOnState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: PowerStripSettingsKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0014J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010#R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010#R\u0014\u0010,\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010#R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00065"}, d2 = {"Lcom/tplink/iot/kasadevices/powerstrip/view/PowerStripSettingsKasaStyleActivity;", "Lcom/tplink/iot/kasadevices/common/view/TapoIoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/powerstrip/viewmodel/PowerStripSettingsViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/LedInfoBean;", "ledInfoBean", "Lpf0/j;", "Rh", "", "Oh", "startStr", "endStr", "Nh", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevices", "Sh", "Landroid/widget/FrameLayout;", "flFeatureExt", "mh", "initData", "initView", "onResume", "Landroid/view/View;", "v", "onClick", "subscribeToViewModel", "Lcom/tplink/iot/databinding/LayoutPowerStripSettingsFeatureExtKasaStyleBinding;", "g", "Lcom/tplink/iot/databinding/LayoutPowerStripSettingsFeatureExtKasaStyleBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/kasadevices/powerstrip/adapter/PowerStripSettingsKasaStyleAdapter;", "i", "Lcom/tplink/iot/kasadevices/powerstrip/adapter/PowerStripSettingsKasaStyleAdapter;", "adapter", "k", "Ljava/lang/String;", "LED_RULE_ALWAYS", "o", "LED_RULE_NEVER", "p", "LED_RULE_NIGHT_MODE", "q", "NIGHT_MODE_CUSTOM", "r", "NIGHT_NODE_SUNRISE_SUNSET", "", "s", "I", "startPosition", "<init>", "()V", "w", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerStripSettingsKasaStyleActivity extends TapoIoTSettingsBaseActivity<PowerStripSettingsViewModel> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutPowerStripSettingsFeatureExtKasaStyleBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final PowerStripSettingsKasaStyleAdapter adapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_ALWAYS;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_NEVER;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_NIGHT_MODE;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_MODE_CUSTOM;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_NODE_SUNRISE_SUNSET;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int startPosition;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f44793v = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.powerstrip.view.PowerStripSettingsKasaStyleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerStripSettingsKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/powerstrip/view/PowerStripSettingsKasaStyleActivity$a;", "", "Landroid/content/Context;", "context", "", "parentDeviceIdMD5", "", "startPosition", "Lpf0/j;", "a", "START_POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String parentDeviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(parentDeviceIdMD5, "parentDeviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) PowerStripSettingsKasaStyleActivity.class);
            intent.putExtra("device_id_md5", parentDeviceIdMD5);
            intent.putExtra("start_position", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public PowerStripSettingsKasaStyleActivity() {
        super(PowerStripSettingsViewModel.class);
        this.adapter = new PowerStripSettingsKasaStyleAdapter();
        this.LED_RULE_ALWAYS = "always";
        this.LED_RULE_NEVER = "never";
        this.LED_RULE_NIGHT_MODE = "night_mode";
        this.NIGHT_MODE_CUSTOM = "custom";
        this.NIGHT_NODE_SUNRISE_SUNSET = "sunrise_sunset";
        this.startPosition = -1;
    }

    private final String Nh(String startStr, String endStr) {
        return getString(R.string.status_off) + '(' + startStr + '-' + endStr + ')';
    }

    private final String Oh(LedInfoBean ledInfoBean) {
        LedNightModeBean nightMode;
        int iE0;
        int iE02;
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_ALWAYS)) {
            return getString(R.string.kc_vision_mode_auto);
        }
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_NEVER)) {
            return getString(R.string.always_off);
        }
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_NIGHT_MODE) && (nightMode = ledInfoBean.getNightMode()) != null) {
            if (TextUtils.equals(nightMode.getNightModeType(), this.NIGHT_MODE_CUSTOM)) {
                if (nightMode.getStartTime() == null) {
                    iE0 = 1200;
                } else {
                    PowerStripSettingsViewModel powerStripSettingsViewModelQh = qh();
                    Integer startTime = nightMode.getStartTime();
                    kotlin.jvm.internal.j.g(startTime, "ledNightModeBean.startTime");
                    iE0 = powerStripSettingsViewModelQh.E0(startTime.intValue());
                }
                if (nightMode.getEndTime() == null) {
                    iE02 = 420;
                } else {
                    PowerStripSettingsViewModel powerStripSettingsViewModelQh2 = qh();
                    Integer endTime = nightMode.getEndTime();
                    kotlin.jvm.internal.j.g(endTime, "ledNightModeBean.endTime");
                    iE02 = powerStripSettingsViewModelQh2.E0(endTime.intValue());
                }
                String strA = y.a(this, iE0);
                kotlin.jvm.internal.j.g(strA, "get12And24hourTimeStr(this, startTime)");
                String strA2 = y.a(this, iE02);
                kotlin.jvm.internal.j.g(strA2, "get12And24hourTimeStr(this, endTime)");
                return Nh(strA, strA2);
            }
            if (TextUtils.equals(nightMode.getNightModeType(), this.NIGHT_NODE_SUNRISE_SUNSET)) {
                String string = getString(R.string.sunset);
                kotlin.jvm.internal.j.g(string, "getString(R.string.sunset)");
                String string2 = getString(R.string.sunrise);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.sunrise)");
                return Nh(string, string2);
            }
        }
        return null;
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
    public final void Rh(LedInfoBean ledInfoBean) {
        LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding = this.mFeatureExtBinding;
        if (layoutPowerStripSettingsFeatureExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutPowerStripSettingsFeatureExtKasaStyleBinding = null;
        }
        layoutPowerStripSettingsFeatureExtKasaStyleBinding.f37764b.setRightAnnotationTv(Oh(ledInfoBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sh(List<? extends BaseALIoTDevice> list) {
        List<? extends BaseALIoTDevice> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            this.adapter.o(new ArrayList(), false);
        } else {
            this.adapter.o(list, true);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.startPosition = intent != null ? intent.getIntExtra("start_position", -1) : -1;
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void initView() {
        super.initView();
        ph().f25817v.setVisibility(8);
        ph().f25810i.getRightAnnotationTv().setVisibility(8);
        LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding = null;
        if (this.startPosition != -1) {
            LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding2 = this.mFeatureExtBinding;
            if (layoutPowerStripSettingsFeatureExtKasaStyleBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutPowerStripSettingsFeatureExtKasaStyleBinding = layoutPowerStripSettingsFeatureExtKasaStyleBinding2;
            }
            layoutPowerStripSettingsFeatureExtKasaStyleBinding.f37766d.setVisibility(8);
            layoutPowerStripSettingsFeatureExtKasaStyleBinding.f37765c.setVisibility(8);
            qh().M0(this.startPosition);
            return;
        }
        ph().f25807e.setVisibility(8);
        ph().f25811k.setVisibility(8);
        LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding3 = this.mFeatureExtBinding;
        if (layoutPowerStripSettingsFeatureExtKasaStyleBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutPowerStripSettingsFeatureExtKasaStyleBinding3 = null;
        }
        layoutPowerStripSettingsFeatureExtKasaStyleBinding3.f37766d.setLayoutManager(new LinearLayoutManager(this));
        LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding4 = this.mFeatureExtBinding;
        if (layoutPowerStripSettingsFeatureExtKasaStyleBinding4 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutPowerStripSettingsFeatureExtKasaStyleBinding = layoutPowerStripSettingsFeatureExtKasaStyleBinding4;
        }
        layoutPowerStripSettingsFeatureExtKasaStyleBinding.f37766d.setAdapter(this.adapter);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void mh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_power_strip_settings_feature_ext_kasa_style, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…tyle, flFeatureExt, true)");
        LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding = (LayoutPowerStripSettingsFeatureExtKasaStyleBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutPowerStripSettingsFeatureExtKasaStyleBinding;
        if (layoutPowerStripSettingsFeatureExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutPowerStripSettingsFeatureExtKasaStyleBinding = null;
        }
        xh(layoutPowerStripSettingsFeatureExtKasaStyleBinding);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        BaseALIoTDevice baseALIoTDevice;
        String deviceId;
        String deviceIdMD5 = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_default_state2) {
            PowerStripDefaultStatesKasaStyleActivity.fh(this, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_power_strip_location) {
            BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
            if (mBaseALIoTDevice == null || (deviceId = mBaseALIoTDevice.getDeviceId()) == null) {
                return;
            }
            TapoIoTSettingLocationSelectActivity.mh(this, deviceId);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.item_device_info) {
            if (numValueOf != null && numValueOf.intValue() == R.id.item_led) {
                TapoLedStatusKasaStyleActivity.nh(this, getMDeviceIdMD5());
                return;
            } else if (numValueOf != null && numValueOf.intValue() == R.id.item_group) {
                PowerStripGroupSettingActivity.INSTANCE.a(this, getMDeviceIdMD5());
                return;
            } else {
                super.onClick(view);
                return;
            }
        }
        BaseALIoTDevice mBaseALIoTDevice2 = getMBaseALIoTDevice();
        boolean z11 = false;
        if (mBaseALIoTDevice2 != null && !mBaseALIoTDevice2.isUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(TapoIoTDeviceInfoCommonKasaStyleActivity.class, getMDeviceIdMD5());
            return;
        }
        List<BaseALIoTDevice> value = qh().D0().getValue();
        if (value != null && (baseALIoTDevice = (BaseALIoTDevice) CollectionsKt___CollectionsKt.N(value)) != null) {
            deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        }
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        gotoActivityByDeviceIdMD5(TapoIoTDeviceInfoCommonKasaStyleActivity.class, deviceIdMD5);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (so.a.m(getMDeviceIdMD5())) {
            qh().G0();
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<List<BaseALIoTDevice>> liveDataD0 = qh().D0();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripSettingsKasaStyleActivity.subscribeToViewModel.1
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
                PowerStripSettingsKasaStyleActivity.this.Sh(list);
                LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding = null;
                if (list == null || list.isEmpty()) {
                    PowerStripSettingsKasaStyleActivity.this.ph().f25811k.setRightAnnotationTv("");
                    LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding2 = PowerStripSettingsKasaStyleActivity.this.mFeatureExtBinding;
                    if (layoutPowerStripSettingsFeatureExtKasaStyleBinding2 == null) {
                        kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    } else {
                        layoutPowerStripSettingsFeatureExtKasaStyleBinding = layoutPowerStripSettingsFeatureExtKasaStyleBinding2;
                    }
                    layoutPowerStripSettingsFeatureExtKasaStyleBinding.f37765c.setRightAnnotationTv("");
                    return;
                }
                String strE = q.e(PowerStripSettingsKasaStyleActivity.this, list.get(0));
                PowerStripSettingsKasaStyleActivity.this.ph().f25811k.setRightAnnotationTv(strE);
                LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding3 = PowerStripSettingsKasaStyleActivity.this.mFeatureExtBinding;
                if (layoutPowerStripSettingsFeatureExtKasaStyleBinding3 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutPowerStripSettingsFeatureExtKasaStyleBinding3 = null;
                }
                layoutPowerStripSettingsFeatureExtKasaStyleBinding3.f37765c.setRightAnnotationTv(strE);
                if (PowerStripSettingsKasaStyleActivity.this.startPosition == -1) {
                    LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding4 = PowerStripSettingsKasaStyleActivity.this.mFeatureExtBinding;
                    if (layoutPowerStripSettingsFeatureExtKasaStyleBinding4 == null) {
                        kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    } else {
                        layoutPowerStripSettingsFeatureExtKasaStyleBinding = layoutPowerStripSettingsFeatureExtKasaStyleBinding4;
                    }
                    layoutPowerStripSettingsFeatureExtKasaStyleBinding.f37763a.setRightAnnotationTv("");
                    return;
                }
                for (BaseALIoTDevice baseALIoTDevice : list) {
                    Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
                    if (z.k(baseALIoTDevice, PowerStripSettingsKasaStyleActivity.this.startPosition) && (localIoTDevice instanceof IoTPowerStripDevice)) {
                        DefaultStatesBean defaultStates = ((IoTPowerStripDevice) localIoTDevice).getDefaultStates();
                        String strB = (defaultStates == null || kotlin.jvm.internal.j.c(EnumPowerOnState.LAST_STATES.getType(), defaultStates.getType()) || defaultStates.getLightState() == null) ? com.tplink.libbaseui.base.utils.q.b(R.string.last_on_state) : defaultStates.getLightState().isOn() ? com.tplink.libbaseui.base.utils.q.b(R.string.status_on) : com.tplink.libbaseui.base.utils.q.b(R.string.status_off);
                        LayoutPowerStripSettingsFeatureExtKasaStyleBinding layoutPowerStripSettingsFeatureExtKasaStyleBinding5 = PowerStripSettingsKasaStyleActivity.this.mFeatureExtBinding;
                        if (layoutPowerStripSettingsFeatureExtKasaStyleBinding5 == null) {
                            kotlin.jvm.internal.j.y("mFeatureExtBinding");
                        } else {
                            layoutPowerStripSettingsFeatureExtKasaStyleBinding = layoutPowerStripSettingsFeatureExtKasaStyleBinding5;
                        }
                        layoutPowerStripSettingsFeatureExtKasaStyleBinding.f37763a.setRightAnnotationTv(strB);
                        return;
                    }
                }
            }
        };
        liveDataD0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripSettingsKasaStyleActivity.Ph(lVar, obj);
            }
        });
        MediatorLiveData<LedInfoBean> mediatorLiveDataI0 = qh().I0();
        final yf0.l<LedInfoBean, pf0.j> lVar2 = new yf0.l<LedInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripSettingsKasaStyleActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LedInfoBean ledInfoBean) {
                invoke2(ledInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LedInfoBean ledInfoBean) {
                if (ledInfoBean != null) {
                    PowerStripSettingsKasaStyleActivity.this.Rh(ledInfoBean);
                }
            }
        };
        mediatorLiveDataI0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripSettingsKasaStyleActivity.Qh(lVar2, obj);
            }
        });
    }
}
