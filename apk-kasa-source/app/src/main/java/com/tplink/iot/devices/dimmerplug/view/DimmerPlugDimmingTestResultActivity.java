package com.tplink.iot.devices.dimmerplug.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityWifiSwitchDimmingTestResultBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.firmware.AutoUpdateHintActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;
import wq.c;

/* JADX INFO: compiled from: DimmerPlugDimmingTestResultActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0016\u0010\u0011\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugDimmingTestResultActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchDimmingTestResultBinding;", "Lpf0/j;", "lh", "", "rh", "kh", "jh", "qh", "", "getLayoutId", "initView", "onBackPressed", "initData", "a", "Z", "mFromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "b", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "commonQuickSetupBean", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "c", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "mQsFirmwareViewModel", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugDimmingTestResultActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchDimmingTestResultBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean commonQuickSetupBean;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private QsFirmwareViewModel mQsFirmwareViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f39827d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingTestResultActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DimmerPlugDimmingTestResultActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugDimmingTestResultActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Landroid/content/Intent;", "a", "EXTRA_FROM_ONBOARDING", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Intent a(Context context, String deviceIdMD5, boolean fromOnboarding, CommonQuickSetupBean quickSetupInfoBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) DimmerPlugDimmingTestResultActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("Extra.FromOnboarding", fromOnboarding);
            Bundle bundle = new Bundle();
            bundle.putSerializable("common_quick_setup_bean", quickSetupInfoBean);
            intent.putExtras(bundle);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DimmerPlugDimmingTestResultActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/devices/dimmerplug/view/DimmerPlugDimmingTestResultActivity$b", "Lwq/c$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements c.a {
        b() {
        }

        @Override // wq.c.a
        public void a() {
            DimmerPlugDimmingTestResultActivity.this.lh();
        }
    }

    private final void jh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            AutoUpdateHintActivity.Companion companion = AutoUpdateHintActivity.INSTANCE;
            kotlin.jvm.internal.j.e(commonQuickSetupBean);
            companion.a(this, commonQuickSetupBean);
            finish();
        }
    }

    private final void kh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            ix.a.d(this, commonQuickSetupBean.isFromQuickDiscovery());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lh() {
        if (rh()) {
            jh();
        } else {
            kh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(DimmerPlugDimmingTestResultActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.mFromOnboarding) {
            wq.c.f92253a.f(this$0, this$0.new b());
        } else {
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(DimmerPlugDimmingTestResultActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.c(this$0.getMDeviceIdMD5(), 1);
        this$0.startActivity(DimmerPlugFindMinLightLevelActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), this$0.mFromOnboarding, this$0.commonQuickSetupBean));
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(DimmerPlugDimmingTestResultActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.c(this$0.getMDeviceIdMD5(), 2);
        DimmerPlugDimmingJudgeFragment dimmerPlugDimmingJudgeFragment = new DimmerPlugDimmingJudgeFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        dimmerPlugDimmingJudgeFragment.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(DimmerPlugDimmingTestResultActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.c(this$0.getMDeviceIdMD5(), 3);
        this$0.startActivity(DimmerPlugDimmingTestActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), this$0.mFromOnboarding, this$0.commonQuickSetupBean));
        this$0.finish();
    }

    private final boolean qh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            kotlin.jvm.internal.j.e(commonQuickSetupBean);
            if (commonQuickSetupBean.isKeepInherit()) {
                return true;
            }
        }
        return false;
    }

    private final boolean rh() {
        QsFirmwareViewModel qsFirmwareViewModel = this.mQsFirmwareViewModel;
        Integer numValueOf = qsFirmwareViewModel != null ? Integer.valueOf(qsFirmwareViewModel.C(this.commonQuickSetupBean)) : null;
        return (numValueOf == null || numValueOf.intValue() < 2 || qh()) ? false : true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39827d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39827d;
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
        Intent intent = getIntent();
        this.mFromOnboarding = intent != null ? intent.getBooleanExtra("Extra.FromOnboarding", false) : false;
        this.mQsFirmwareViewModel = (QsFirmwareViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, getMDeviceIdMD5())).get(QsFirmwareViewModel.class);
        if (getIntent() != null) {
            Bundle extras = getIntent().getExtras();
            CommonQuickSetupBean commonQuickSetupBean = null;
            if ((extras != null ? extras.getSerializable("common_quick_setup_bean") : null) != null) {
                Serializable serializable = extras.getSerializable("common_quick_setup_bean");
                kotlin.jvm.internal.j.f(serializable, "null cannot be cast to non-null type com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean");
                commonQuickSetupBean = (CommonQuickSetupBean) serializable;
            }
            this.commonQuickSetupBean = commonQuickSetupBean;
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        ActivityWifiSwitchDimmingTestResultBinding mBinding = getMBinding();
        mBinding.f30665a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugDimmingTestResultActivity.mh(this.f39887a, view);
            }
        });
        mBinding.f30668d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugDimmingTestResultActivity.nh(this.f39889a, view);
            }
        });
        mBinding.f30666b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugDimmingTestResultActivity.oh(this.f39891a, view);
            }
        });
        com.tplink.iot.Utils.w0.n(mBinding.f30669e, getString(R.string.action_test_again));
        mBinding.f30669e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugDimmingTestResultActivity.ph(this.f39893a, view);
            }
        });
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f30667c;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagWifiSwitch");
        PAGViewFeature.Companion.c(companion, this, pAGView, "dimmer_plug/p135_fast.pag", null, 8, null);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
