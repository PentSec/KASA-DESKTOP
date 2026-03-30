package com.tplink.iot.devices.wifiswitch.view.dimmingcalibration;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tplink.iot.databinding.ActivityWifiSwitchCalibrationCompleteBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.firmware.AutoUpdateHintActivity;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: WiFiSwitchCalibrationCompleteActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchCalibrationCompleteActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchCalibrationCompleteBinding;", "Lpf0/j;", "initData", "", "getLayoutId", "initView", "onBackPressed", "", "a", "Z", "mFromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "b", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "mQuickSetupInfoBean", "c", "I", "maxLevel", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchCalibrationCompleteActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchCalibrationCompleteBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean mQuickSetupInfoBean;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f41884d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int maxLevel = 80;

    /* JADX INFO: renamed from: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchCalibrationCompleteActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchCalibrationCompleteActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchCalibrationCompleteActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "", "maxLevel", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, boolean z11, int i11, CommonQuickSetupBean commonQuickSetupBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) WiFiSwitchCalibrationCompleteActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("Extra.FromOnboarding", z11);
            intent.putExtra("common_quick_setup_bean", commonQuickSetupBean);
            intent.putExtra("max_light_level", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(WiFiSwitchCalibrationCompleteActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(WiFiSwitchCalibrationCompleteActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.d(this$0.getMDeviceIdMD5());
        if (!this$0.mFromOnboarding) {
            this$0.finish();
            return;
        }
        AutoUpdateHintActivity.Companion companion = AutoUpdateHintActivity.INSTANCE;
        CommonQuickSetupBean commonQuickSetupBean = this$0.mQuickSetupInfoBean;
        if (commonQuickSetupBean == null) {
            commonQuickSetupBean = new CommonQuickSetupBean();
        }
        companion.a(this$0, commonQuickSetupBean);
        this$0.finish();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41884d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41884d;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_wifi_switch_calibration_complete;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        com.tplink.iot.devices.wifiswitch.utils.a aVar = com.tplink.iot.devices.wifiswitch.utils.a.f41855a;
        this.mFromOnboarding = aVar.b(getIntent());
        this.mQuickSetupInfoBean = aVar.a(getIntent());
        this.maxLevel = aVar.c(getIntent());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        ActivityWifiSwitchCalibrationCompleteBinding mBinding = getMBinding();
        mBinding.f30647b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchCalibrationCompleteActivity.gh(this.f41927a, view);
            }
        });
        mBinding.f30646a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchCalibrationCompleteActivity.hh(this.f41930a, view);
            }
        });
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f30648c;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagCalibrationComplete");
        PAGViewFeature.Companion.c(companion, this, pAGView, "wifi_switch/s500d_wifi_switch_calibration.pag", null, 8, null);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        WiFiSwitchFindMinLightLevelActivity.INSTANCE.a(this, getMDeviceIdMD5(), this.mFromOnboarding, this.maxLevel, this.mQuickSetupInfoBean);
        overridePendingTransition(R.anim.push_in_from_left, R.anim.push_out_to_right);
        finish();
    }
}
