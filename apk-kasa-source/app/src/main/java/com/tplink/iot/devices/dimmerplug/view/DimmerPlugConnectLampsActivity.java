package com.tplink.iot.devices.dimmerplug.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityDimmerPlugConnectLampsBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugSettingsViewModel;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.firmware.AutoUpdateHintActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import wq.c;

/* JADX INFO: compiled from: DimmerPlugConnectLampsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0013B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugConnectLampsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityDimmerPlugConnectLampsBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "ih", "", "lh", "hh", "gh", "jh", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "onBackPressed", "initData", "a", "Z", "mFromOnboarding", "Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "b", "Lpf0/f;", "getMViewModel", "()Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "c", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "commonQuickSetupBean", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "d", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "mQsFirmwareViewModel", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugConnectLampsActivity extends IoTMVVMBaseActivity<ActivityDimmerPlugConnectLampsBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean commonQuickSetupBean;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private QsFirmwareViewModel mQsFirmwareViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f39798e = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<DimmerPlugSettingsViewModel>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugConnectLampsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DimmerPlugSettingsViewModel invoke() {
            DimmerPlugConnectLampsActivity dimmerPlugConnectLampsActivity = this.this$0;
            return (DimmerPlugSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(dimmerPlugConnectLampsActivity, new IoTViewModelFactory(dimmerPlugConnectLampsActivity, dimmerPlugConnectLampsActivity.getMDeviceIdMD5())).get(DimmerPlugSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.dimmerplug.view.DimmerPlugConnectLampsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DimmerPlugConnectLampsActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugConnectLampsActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Landroid/content/Intent;", "a", "EXTRA_FROM_ONBOARDING", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Intent a(Context context, String deviceIdMD5, boolean fromOnboarding, CommonQuickSetupBean quickSetupInfoBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) DimmerPlugConnectLampsActivity.class);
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

    /* JADX INFO: compiled from: DimmerPlugConnectLampsActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/devices/dimmerplug/view/DimmerPlugConnectLampsActivity$b", "Lwq/c$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements c.a {
        b() {
        }

        @Override // wq.c.a
        public void a() {
            DimmerPlugConnectLampsActivity.this.ih();
        }
    }

    private final void gh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            AutoUpdateHintActivity.Companion companion = AutoUpdateHintActivity.INSTANCE;
            kotlin.jvm.internal.j.e(commonQuickSetupBean);
            companion.a(this, commonQuickSetupBean);
            finish();
        }
    }

    private final void hh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            ix.a.d(this, commonQuickSetupBean.isFromQuickDiscovery());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ih() {
        if (lh()) {
            gh();
        } else {
            hh();
        }
    }

    private final boolean jh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            kotlin.jvm.internal.j.e(commonQuickSetupBean);
            if (commonQuickSetupBean.isKeepInherit()) {
                return true;
            }
        }
        return false;
    }

    public static final Intent kh(Context context, String str, boolean z11, CommonQuickSetupBean commonQuickSetupBean) {
        return INSTANCE.a(context, str, z11, commonQuickSetupBean);
    }

    private final boolean lh() {
        QsFirmwareViewModel qsFirmwareViewModel = this.mQsFirmwareViewModel;
        Integer numValueOf = qsFirmwareViewModel != null ? Integer.valueOf(qsFirmwareViewModel.C(this.commonQuickSetupBean)) : null;
        return (numValueOf == null || numValueOf.intValue() < 2 || jh()) ? false : true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39798e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39798e;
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
        return R.layout.activity_dimmer_plug_connect_lamps;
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
        ActivityDimmerPlugConnectLampsBinding mBinding = getMBinding();
        mBinding.f26520c.setOnClickListener(this);
        mBinding.f26523f.setOnClickListener(this);
        mBinding.f26518a.setOnClickListener(this);
        TextView textView = mBinding.f26521d;
        StringBuilder sb2 = new StringBuilder();
        sb2.append('*');
        sb2.append((Object) getText(R.string.p135_connect_lamps_sub_content_1));
        textView.setText(sb2.toString());
        TextView textView2 = mBinding.f26522e;
        StringBuilder sb3 = new StringBuilder();
        sb3.append('*');
        sb3.append((Object) getText(R.string.p135_connect_lamps_sub_content_2));
        textView2.setText(sb3.toString());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.tv_skip) && (numValueOf == null || numValueOf.intValue() != R.id.iv_nav_close)) {
            z11 = false;
        }
        if (z11) {
            if (this.mFromOnboarding) {
                wq.c.f92253a.f(this, new b());
                return;
            } else {
                finish();
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_precaution_use) {
            startActivity(DimmerPlugDimmingTestActivity.INSTANCE.a(this, getMDeviceIdMD5(), this.mFromOnboarding, this.commonQuickSetupBean));
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
