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
import com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingSecondTestFragment;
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

/* JADX INFO: compiled from: WiFiSwitchFindMinLightLevelActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b+\u0010,J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0006\u0010\r\u001a\u00020\u0005J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0006\u0010\u000f\u001a\u00020\u0005R\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0011¨\u0006."}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchFindMinLightLevelActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchFindMinLightLevelBinding;", "", "drawY", "Lpf0/j;", "Ih", "initData", "loadData", "", "getLayoutId", "initView", "subscribeToViewModel", "xh", "onBackPressed", "yh", "a", "I", "mMinLightLevel", "", "b", "Ljava/lang/String;", "vh", "()Ljava/lang/String;", "setMDeviceMd5", "(Ljava/lang/String;)V", "mDeviceMd5", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "c", "Lpf0/f;", "wh", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "", "d", "Z", "mFromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "e", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "mQuickSetupInfoBean", "f", "maxLevel", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchFindMinLightLevelActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchFindMinLightLevelBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean mQuickSetupInfoBean;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f41923g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mMinLightLevel = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceMd5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMinLightLevelActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            WiFiSwitchFindMinLightLevelActivity wiFiSwitchFindMinLightLevelActivity = this.this$0;
            return (WiFiSwitchSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(wiFiSwitchFindMinLightLevelActivity, new IoTViewModelFactory(wiFiSwitchFindMinLightLevelActivity, wiFiSwitchFindMinLightLevelActivity.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int maxLevel = 80;

    /* JADX INFO: renamed from: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMinLightLevelActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchFindMinLightLevelActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchFindMinLightLevelActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "", "maxLevel", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, boolean z11, int i11, CommonQuickSetupBean commonQuickSetupBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) WiFiSwitchFindMinLightLevelActivity.class);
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
    public static final void Ah(WiFiSwitchFindMinLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WiFiSwitchDialogUtils.f41854a.a(this$0, this$0.mQuickSetupInfoBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(WiFiSwitchFindMinLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WiFiSwitchWhatIsThisFragment wiFiSwitchWhatIsThisFragment = new WiFiSwitchWhatIsThisFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        wiFiSwitchWhatIsThisFragment.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(WiFiSwitchFindMinLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.i(this$0.mDeviceMd5, String.valueOf(this$0.mMinLightLevel));
        WiFiSwitchDimmingSecondTestFragment.Companion companion = WiFiSwitchDimmingSecondTestFragment.INSTANCE;
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        companion.a(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(WiFiSwitchFindMinLightLevelActivity this$0, ActivityWifiSwitchFindMinLightLevelBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        if (this$0.mMinLightLevel > 1) {
            this_run.f30674a.b(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(WiFiSwitchFindMinLightLevelActivity this$0, ActivityWifiSwitchFindMinLightLevelBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        if (this$0.mMinLightLevel < this$0.maxLevel) {
            this_run.f30674a.b(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ih(float f11) {
        getMBinding().f30681i.setTranslationY(f11 - (r0.f30681i.getHeight() / 2.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityWifiSwitchFindMinLightLevelBinding oh(WiFiSwitchFindMinLightLevelActivity wiFiSwitchFindMinLightLevelActivity) {
        return wiFiSwitchFindMinLightLevelActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WiFiSwitchSettingsViewModel wh() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(WiFiSwitchFindMinLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41923g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41923g;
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
        this.maxLevel = aVar.c(getIntent());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        this.mDeviceMd5 = getMDeviceIdMD5();
        final ActivityWifiSwitchFindMinLightLevelBinding mBinding = getMBinding();
        mBinding.f30690x.setText(getString(R.string.find_minimum_light_level));
        mBinding.f30679f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMinLightLevelActivity.zh(this.f41936a, view);
            }
        });
        ImageView ivNavClose = mBinding.f30680g;
        kotlin.jvm.internal.j.g(ivNavClose, "ivNavClose");
        ivNavClose.setVisibility(this.mFromOnboarding ? 0 : 8);
        mBinding.f30680g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMinLightLevelActivity.Ah(this.f41939a, view);
            }
        });
        w0.n(mBinding.f30692z, getString(R.string.what_is_this));
        mBinding.f30692z.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMinLightLevelActivity.Bh(this.f41941a, view);
            }
        });
        TextView textView = mBinding.f30687s;
        String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{1}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        textView.setText(getString(R.string.dimming_calibration_step_x, str));
        mBinding.f30686r.setText(R.string.slowly_reduce_the_lights_brightness_tips1);
        TextView textView2 = mBinding.f30689w;
        String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{2}, 1));
        kotlin.jvm.internal.j.g(str2, "format(this, *args)");
        textView2.setText(getString(R.string.dimming_calibration_step_x, str2));
        String string = getString(R.string.slowly_reduce_the_lights_brightness_tips2);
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
        mBinding.f30676c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMinLightLevelActivity.Ch(this.f41943a, view);
            }
        });
        mBinding.f30674a.setOnBrightnessChangeListener(new b(mBinding, this));
        mBinding.f30685q.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMinLightLevelActivity.Dh(this.f41945a, mBinding, view);
            }
        });
        mBinding.f30684p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchFindMinLightLevelActivity.Eh(this.f41948a, mBinding, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ze0.a aVarU = wh().C0().G(jf0.a.c()).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMinLightLevelActivity.loadData.1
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
                com.tplink.iot.Utils.extension.l.x(WiFiSwitchFindMinLightLevelActivity.this, null, 1, null);
            }
        };
        ze0.a aVarO = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.j0
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchFindMinLightLevelActivity.Fh(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMinLightLevelActivity.loadData.2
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
                com.tplink.iot.Utils.extension.l.l(WiFiSwitchFindMinLightLevelActivity.this, null, 1, null);
            }
        };
        aVarO.m(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.k0
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchFindMinLightLevelActivity.Gh(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.l0
            @Override // df0.a
            public final void run() {
                WiFiSwitchFindMinLightLevelActivity.Hh();
            }
        }).C();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        yh();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<CalibrateBrightnessParams> liveDataD0 = wh().D0();
        final yf0.l<CalibrateBrightnessParams, pf0.j> lVar = new yf0.l<CalibrateBrightnessParams, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchFindMinLightLevelActivity.subscribeToViewModel.1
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
                int iIntValue;
                Integer min_threshold;
                WiFiSwitchFindMinLightLevelActivity wiFiSwitchFindMinLightLevelActivity = WiFiSwitchFindMinLightLevelActivity.this;
                if (calibrateBrightnessParams == null || (min_threshold = calibrateBrightnessParams.getMin_threshold()) == null) {
                    iIntValue = WiFiSwitchFindMinLightLevelActivity.this.maxLevel;
                } else {
                    WiFiSwitchFindMinLightLevelActivity wiFiSwitchFindMinLightLevelActivity2 = WiFiSwitchFindMinLightLevelActivity.this;
                    iIntValue = min_threshold.intValue();
                    if (iIntValue > wiFiSwitchFindMinLightLevelActivity2.maxLevel) {
                        iIntValue = wiFiSwitchFindMinLightLevelActivity2.maxLevel;
                    }
                }
                wiFiSwitchFindMinLightLevelActivity.mMinLightLevel = iIntValue;
                LightLevelAdjustView lightLevelAdjustView = WiFiSwitchFindMinLightLevelActivity.oh(WiFiSwitchFindMinLightLevelActivity.this).f30674a;
                kotlin.jvm.internal.j.g(lightLevelAdjustView, "mBinding.brightnessController");
                LightLevelAdjustView.setRange$default(lightLevelAdjustView, 0, 80, 1, null);
                LightLevelAdjustView lightLevelAdjustView2 = WiFiSwitchFindMinLightLevelActivity.oh(WiFiSwitchFindMinLightLevelActivity.this).f30674a;
                kotlin.jvm.internal.j.g(lightLevelAdjustView2, "mBinding.brightnessController");
                LightLevelAdjustView.setBrightness$default(lightLevelAdjustView2, WiFiSwitchFindMinLightLevelActivity.this.mMinLightLevel, false, 2, null);
                WiFiSwitchFindMinLightLevelActivity.this.Ih((1.0f - (WiFiSwitchFindMinLightLevelActivity.this.mMinLightLevel / 100.0f)) * WiFiSwitchFindMinLightLevelActivity.oh(WiFiSwitchFindMinLightLevelActivity.this).f30674a.getHeight());
            }
        };
        liveDataD0.observe(this, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchFindMinLightLevelActivity.Jh(lVar, obj);
            }
        });
    }

    /* JADX INFO: renamed from: vh, reason: from getter */
    public final String getMDeviceMd5() {
        return this.mDeviceMd5;
    }

    public final void xh() {
        WiFiSwitchCalibrationCompleteActivity.INSTANCE.a(this, getMDeviceIdMD5(), this.mFromOnboarding, this.maxLevel, this.mQuickSetupInfoBean);
        finish();
    }

    public final void yh() {
        WiFiSwitchFindMaxLightLevelActivity.INSTANCE.a(this, getMDeviceIdMD5(), this.mFromOnboarding, this.mQuickSetupInfoBean);
        overridePendingTransition(R.anim.push_in_from_left, R.anim.push_out_to_right);
        finish();
    }

    /* JADX INFO: compiled from: WiFiSwitchFindMinLightLevelActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchFindMinLightLevelActivity$b", "Lcom/tplink/iot/devices/wifiswitch/widget/LightLevelAdjustView$a;", "", "percent", "Lpf0/j;", "c", "a", "", DefaultStatesBean.KEY_BRIGHTNESS, "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements LightLevelAdjustView.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActivityWifiSwitchFindMinLightLevelBinding f41924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WiFiSwitchFindMinLightLevelActivity f41925b;

        b(ActivityWifiSwitchFindMinLightLevelBinding activityWifiSwitchFindMinLightLevelBinding, WiFiSwitchFindMinLightLevelActivity wiFiSwitchFindMinLightLevelActivity) {
            this.f41924a = activityWifiSwitchFindMinLightLevelBinding;
            this.f41925b = wiFiSwitchFindMinLightLevelActivity;
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void b(int i11, float f11) {
            this.f41925b.Ih((1.0f - f11) * this.f41924a.f30674a.getHeight());
            this.f41925b.mMinLightLevel = i11;
            this.f41925b.wh().f1(new CalibrateBrightnessParams(Integer.valueOf(this.f41925b.mMinLightLevel), Integer.valueOf(this.f41925b.maxLevel))).C();
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void c(float f11) {
            this.f41925b.Ih((1.0f - f11) * this.f41924a.f30674a.getHeight());
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void a() {
        }
    }
}
