package com.tplink.iot.devices.wifiswitch.view.dimmingcalibration;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityWifiSwitchFindMinLightLevelBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.wifiswitch.utils.WiFiSwitchDialogUtils;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.CalibrateBrightnessParams;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: WiFiSwitchFindMaxLightLevelActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016R\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchFindMaxLightLevelActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchFindMinLightLevelBinding;", "", "drawY", "Lpf0/j;", "Fh", "vh", "initData", "loadData", "", "getLayoutId", "initView", "subscribeToViewModel", "onBackPressed", "a", "I", "mMaxLightLevel", "", "b", "Ljava/lang/String;", "mDeviceMd5", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "c", "Lpf0/f;", "uh", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "", "d", "Z", "mFromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "e", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "mQuickSetupInfoBean", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchFindMaxLightLevelActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchFindMinLightLevelBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean mQuickSetupInfoBean;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f41913f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mMaxLightLevel = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceMd5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMaxLightLevelActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            WiFiSwitchFindMaxLightLevelActivity wiFiSwitchFindMaxLightLevelActivity = this.this$0;
            return (WiFiSwitchSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(wiFiSwitchFindMaxLightLevelActivity, new IoTViewModelFactory(wiFiSwitchFindMaxLightLevelActivity, wiFiSwitchFindMaxLightLevelActivity.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMaxLightLevelActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchFindMaxLightLevelActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ,\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchFindMaxLightLevelActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, boolean z11, CommonQuickSetupBean commonQuickSetupBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) WiFiSwitchFindMaxLightLevelActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("Extra.FromOnboarding", z11);
            intent.putExtra("common_quick_setup_bean", commonQuickSetupBean);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(WiFiSwitchFindMaxLightLevelActivity this$0, ActivityWifiSwitchFindMinLightLevelBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        if (this$0.mMaxLightLevel > 80) {
            this_run.f30674a.b(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(WiFiSwitchFindMaxLightLevelActivity this$0, ActivityWifiSwitchFindMinLightLevelBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        if (this$0.mMaxLightLevel < 100) {
            this_run.f30674a.b(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fh(float f11) {
        getMBinding().f30681i.setTranslationY(f11 - (r0.f30681i.getHeight() / 2.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityWifiSwitchFindMinLightLevelBinding oh(WiFiSwitchFindMaxLightLevelActivity wiFiSwitchFindMaxLightLevelActivity) {
        return wiFiSwitchFindMaxLightLevelActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WiFiSwitchSettingsViewModel uh() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    private final void vh() {
        int i11 = this.mMaxLightLevel;
        boolean z11 = false;
        if (80 <= i11 && i11 < 101) {
            z11 = true;
        }
        WiFiSwitchFindMinLightLevelActivity.INSTANCE.a(this, getMDeviceIdMD5(), this.mFromOnboarding, z11 ? i11 : 80, this.mQuickSetupInfoBean);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(WiFiSwitchFindMaxLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(WiFiSwitchFindMaxLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WiFiSwitchDialogUtils.f41854a.a(this$0, this$0.mQuickSetupInfoBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(WiFiSwitchFindMaxLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WiFiSwitchWhatIsThisFragment wiFiSwitchWhatIsThisFragment = new WiFiSwitchWhatIsThisFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        wiFiSwitchWhatIsThisFragment.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(WiFiSwitchFindMaxLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.vh();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41913f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41913f;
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
        return R.layout.activity_wifi_switch_find_min_light_level;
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
        this.mDeviceMd5 = getMDeviceIdMD5();
        final ActivityWifiSwitchFindMinLightLevelBinding mBinding = getMBinding();
        mBinding.f30690x.setText(R.string.find_maximum_light_level);
        mBinding.f30691y.setText(R.string.maximum_light_level);
        mBinding.f30676c.setText(getString(R.string.common_next));
        mBinding.f30679f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMaxLightLevelActivity.wh(this.f41968a, view);
            }
        });
        ImageView ivNavClose = mBinding.f30680g;
        kotlin.jvm.internal.j.g(ivNavClose, "ivNavClose");
        ivNavClose.setVisibility(this.mFromOnboarding ? 0 : 8);
        mBinding.f30680g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMaxLightLevelActivity.xh(this.f41969a, view);
            }
        });
        if (com.tplink.libbaseui.base.core.m.i()) {
            mBinding.f30678e.setImageResource(R.drawable.ic_reduce_kasa);
            mBinding.f30677d.setImageResource(R.drawable.ic_add_kasa);
            mBinding.f30692z.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        }
        w0.n(mBinding.f30692z, getString(R.string.what_is_this));
        mBinding.f30692z.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMaxLightLevelActivity.yh(this.f41970a, view);
            }
        });
        TextView textView = mBinding.f30687s;
        String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{1}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        textView.setText(getString(R.string.dimming_calibration_step_x, str));
        mBinding.f30686r.setText(R.string.slowly_increase_the_lights_brightness_tips1);
        TextView textView2 = mBinding.f30689w;
        String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{2}, 1));
        kotlin.jvm.internal.j.g(str2, "format(this, *args)");
        textView2.setText(getString(R.string.dimming_calibration_step_x, str2));
        String string = getString(R.string.slowly_increase_the_lights_brightness_tips2);
        kotlin.jvm.internal.j.g(string, "getString(R.string.slowl…_lights_brightness_tips2)");
        int iQ = StringsKt__StringsKt.Q(string, "-", 0, false, 6, null);
        int iQ2 = StringsKt__StringsKt.Q(string, "+", 0, false, 6, null);
        SpannableString spannableString = new SpannableString(string);
        int color = ContextCompat.getColor(this, R.color.common_iot_main_blue);
        if (iQ != -1) {
            spannableString.setSpan(new ForegroundColorSpan(color), iQ, iQ + 1, 17);
        }
        if (iQ2 != -1) {
            spannableString.setSpan(new ForegroundColorSpan(color), iQ2, iQ2 + 1, 17);
        }
        mBinding.f30688v.setText(spannableString);
        mBinding.f30676c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMaxLightLevelActivity.zh(this.f41971a, view);
            }
        });
        mBinding.f30674a.setOnBrightnessChangeListener(new b(mBinding, this));
        mBinding.f30685q.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMaxLightLevelActivity.Ah(this.f41928a, mBinding, view);
            }
        });
        mBinding.f30684p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMaxLightLevelActivity.Bh(this.f41931a, mBinding, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ze0.a aVarU = uh().C0().G(jf0.a.c()).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMaxLightLevelActivity.loadData.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(WiFiSwitchFindMaxLightLevelActivity.this, null, 1, null);
            }
        };
        ze0.a aVarO = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.s
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchFindMaxLightLevelActivity.Ch(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMaxLightLevelActivity.loadData.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(WiFiSwitchFindMaxLightLevelActivity.this, null, 1, null);
            }
        };
        aVarO.m(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.t
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchFindMaxLightLevelActivity.Dh(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.u
            @Override // df0.a
            public final void run() {
                WiFiSwitchFindMaxLightLevelActivity.Eh();
            }
        }).C();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        WiFiSwitchDimmingTestResultActivity.INSTANCE.a(this, getMDeviceIdMD5(), this.mFromOnboarding, this.mQuickSetupInfoBean);
        overridePendingTransition(R.anim.push_in_from_left, R.anim.push_out_to_right);
        finish();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<CalibrateBrightnessParams> liveDataD0 = uh().D0();
        final yf0.l<CalibrateBrightnessParams, pf0.j> lVar = new yf0.l<CalibrateBrightnessParams, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMaxLightLevelActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CalibrateBrightnessParams calibrateBrightnessParams) {
                invoke2(calibrateBrightnessParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CalibrateBrightnessParams calibrateBrightnessParams) {
                Integer max_threshold;
                WiFiSwitchFindMaxLightLevelActivity.this.mMaxLightLevel = (calibrateBrightnessParams == null || (max_threshold = calibrateBrightnessParams.getMax_threshold()) == null) ? 80 : max_threshold.intValue();
                LightLevelAdjustView lightLevelAdjustView = WiFiSwitchFindMaxLightLevelActivity.oh(WiFiSwitchFindMaxLightLevelActivity.this).f30674a;
                kotlin.jvm.internal.j.g(lightLevelAdjustView, "mBinding.brightnessController");
                LightLevelAdjustView.setRange$default(lightLevelAdjustView, 80, 0, 2, null);
                LightLevelAdjustView lightLevelAdjustView2 = WiFiSwitchFindMaxLightLevelActivity.oh(WiFiSwitchFindMaxLightLevelActivity.this).f30674a;
                kotlin.jvm.internal.j.g(lightLevelAdjustView2, "mBinding.brightnessController");
                LightLevelAdjustView.setBrightness$default(lightLevelAdjustView2, WiFiSwitchFindMaxLightLevelActivity.this.mMaxLightLevel, false, 2, null);
                WiFiSwitchFindMaxLightLevelActivity.this.Fh((1.0f - (WiFiSwitchFindMaxLightLevelActivity.this.mMaxLightLevel / 100.0f)) * WiFiSwitchFindMaxLightLevelActivity.oh(WiFiSwitchFindMaxLightLevelActivity.this).f30674a.getHeight());
            }
        };
        liveDataD0.observe(this, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchFindMaxLightLevelActivity.Gh(lVar, obj);
            }
        });
    }

    /* JADX INFO: compiled from: WiFiSwitchFindMaxLightLevelActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchFindMaxLightLevelActivity$b", "Lcom/tplink/iot/devices/wifiswitch/widget/LightLevelAdjustView$a;", "", "percent", "Lpf0/j;", "c", "a", "", DefaultStatesBean.KEY_BRIGHTNESS, "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements LightLevelAdjustView.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActivityWifiSwitchFindMinLightLevelBinding f41914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WiFiSwitchFindMaxLightLevelActivity f41915b;

        b(ActivityWifiSwitchFindMinLightLevelBinding activityWifiSwitchFindMinLightLevelBinding, WiFiSwitchFindMaxLightLevelActivity wiFiSwitchFindMaxLightLevelActivity) {
            this.f41914a = activityWifiSwitchFindMinLightLevelBinding;
            this.f41915b = wiFiSwitchFindMaxLightLevelActivity;
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void b(int i11, float f11) {
            this.f41915b.Fh((1.0f - f11) * this.f41914a.f30674a.getHeight());
            this.f41915b.mMaxLightLevel = i11;
            this.f41915b.uh().f1(new CalibrateBrightnessParams(null, Integer.valueOf(this.f41915b.mMaxLightLevel), 1, null)).C();
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void c(float f11) {
            this.f41915b.Fh((1.0f - f11) * this.f41914a.f30674a.getHeight());
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void a() {
        }
    }
}
