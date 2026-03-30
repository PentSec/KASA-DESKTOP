package com.tplink.iot.devices.wifiswitch.view.dimmingcalibration;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityWifiSwitchDimmingTestResultBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.wifiswitch.utils.WiFiSwitchDialogUtils;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: WiFiSwitchDimmingTestResultActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingTestResultActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchDimmingTestResultBinding;", "", "getLayoutId", "Lpf0/j;", "initData", "initView", "onBackPressed", "", "a", "Z", "mFromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "b", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "mQuickSetupInfoBean", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchDimmingTestResultActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchDimmingTestResultBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean mQuickSetupInfoBean;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f41906c = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestResultActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchDimmingTestResultActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingTestResultActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, boolean z11, CommonQuickSetupBean commonQuickSetupBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) WiFiSwitchDimmingTestResultActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("Extra.FromOnboarding", z11);
            intent.putExtra("common_quick_setup_bean", commonQuickSetupBean);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(WiFiSwitchDimmingTestResultActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(WiFiSwitchDimmingTestResultActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.c(this$0.getMDeviceIdMD5(), 1);
        WiFiSwitchFindMaxLightLevelActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), this$0.mFromOnboarding, this$0.mQuickSetupInfoBean);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(WiFiSwitchDimmingTestResultActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.c(this$0.getMDeviceIdMD5(), 2);
        WiFiSwitchDimmingJudgeFragment wiFiSwitchDimmingJudgeFragment = new WiFiSwitchDimmingJudgeFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        wiFiSwitchDimmingJudgeFragment.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(WiFiSwitchDimmingTestResultActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.c(this$0.getMDeviceIdMD5(), 3);
        WiFiSwitchDimmingTestActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), this$0.mFromOnboarding, this$0.mQuickSetupInfoBean);
        this$0.overridePendingTransition(R.anim.push_in_from_left, R.anim.push_out_to_right);
        this$0.finish();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41906c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41906c;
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
        return R.layout.activity_wifi_switch_dimming_test_result;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        com.tplink.iot.devices.wifiswitch.utils.a aVar = com.tplink.iot.devices.wifiswitch.utils.a.f41855a;
        this.mFromOnboarding = aVar.b(getIntent());
        this.mQuickSetupInfoBean = aVar.a(getIntent());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        ActivityWifiSwitchDimmingTestResultBinding mBinding = getMBinding();
        mBinding.f30665a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingTestResultActivity.ih(this.f41961a, view);
            }
        });
        mBinding.f30668d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingTestResultActivity.jh(this.f41962a, view);
            }
        });
        mBinding.f30666b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingTestResultActivity.kh(this.f41963a, view);
            }
        });
        w0.n(mBinding.f30669e, getString(R.string.action_test_again));
        mBinding.f30669e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingTestResultActivity.lh(this.f41964a, view);
            }
        });
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f30667c;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagWifiSwitch");
        PAGViewFeature.Companion.c(companion, this, pAGView, "wifi_switch/wifi_switch_dimming_calibration_smooth.pag", null, 8, null);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.mFromOnboarding) {
            WiFiSwitchDialogUtils.f41854a.a(this, this.mQuickSetupInfoBean);
        } else {
            finish();
        }
    }
}
