package com.tplink.iot.devices.dimmerplug.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityWifiSwitchFindMinLightLevelBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugSettingsViewModel;
import com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.CalibrateBrightnessParams;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: DimmerPlugFindMinLightLevelActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b3\u00104J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016R\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugFindMinLightLevelActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchFindMinLightLevelBinding;", "", "drawY", "Lpf0/j;", "Hh", "loadData", "", "getLayoutId", "initView", "subscribeToViewModel", "onBackPressed", "initData", "", "a", "Z", "wh", "()Z", "setMFromOnboarding", "(Z)V", "mFromOnboarding", "b", "I", "mMinLightLevel", "", "c", "Ljava/lang/String;", "vh", "()Ljava/lang/String;", "setMDeviceMd5", "(Ljava/lang/String;)V", "mDeviceMd5", "Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "d", "Lpf0/f;", "xh", "()Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "e", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "uh", "()Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "setCommonQuickSetupBean", "(Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;)V", "commonQuickSetupBean", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "f", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "mQsFirmwareViewModel", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugFindMinLightLevelActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchFindMinLightLevelBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean commonQuickSetupBean;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private QsFirmwareViewModel mQsFirmwareViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f39836g = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mMinLightLevel = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceMd5 = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<DimmerPlugSettingsViewModel>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugFindMinLightLevelActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DimmerPlugSettingsViewModel invoke() {
            DimmerPlugFindMinLightLevelActivity dimmerPlugFindMinLightLevelActivity = this.this$0;
            return (DimmerPlugSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(dimmerPlugFindMinLightLevelActivity, new IoTViewModelFactory(dimmerPlugFindMinLightLevelActivity, dimmerPlugFindMinLightLevelActivity.getMDeviceIdMD5())).get(DimmerPlugSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.dimmerplug.view.DimmerPlugFindMinLightLevelActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DimmerPlugFindMinLightLevelActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugFindMinLightLevelActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Landroid/content/Intent;", "a", "EXTRA_FROM_ONBOARDING", "Ljava/lang/String;", "", "MAX_LIGHT_LEVEL", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Intent a(Context context, String deviceIdMD5, boolean fromOnboarding, CommonQuickSetupBean quickSetupInfoBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) DimmerPlugFindMinLightLevelActivity.class);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(DimmerPlugFindMinLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.v.i(this$0.mDeviceMd5, String.valueOf(this$0.mMinLightLevel));
        DimmerPlugDimmingSecondTestFragment dimmerPlugDimmingSecondTestFragment = new DimmerPlugDimmingSecondTestFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        dimmerPlugDimmingSecondTestFragment.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(DimmerPlugFindMinLightLevelActivity this$0, ActivityWifiSwitchFindMinLightLevelBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        if (this$0.mMinLightLevel > 1) {
            this_run.f30674a.b(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(DimmerPlugFindMinLightLevelActivity this$0, ActivityWifiSwitchFindMinLightLevelBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        if (this$0.mMinLightLevel < 80) {
            this_run.f30674a.b(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(DimmerPlugFindMinLightLevelActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Hh(this$0.getMBinding().f30674a.getMSlidePercent() * this$0.getMBinding().f30674a.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hh(float f11) {
        getMBinding().f30681i.setTranslationY(f11 - (r0.f30681i.getHeight() / 2.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityWifiSwitchFindMinLightLevelBinding oh(DimmerPlugFindMinLightLevelActivity dimmerPlugFindMinLightLevelActivity) {
        return dimmerPlugFindMinLightLevelActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DimmerPlugSettingsViewModel xh() {
        return (DimmerPlugSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(DimmerPlugFindMinLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.startActivity(DimmerPlugDimmingTestResultActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), this$0.mFromOnboarding, this$0.commonQuickSetupBean));
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(DimmerPlugFindMinLightLevelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        DimmerPlugWhatIsThisFragment dimmerPlugWhatIsThisFragment = new DimmerPlugWhatIsThisFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        dimmerPlugWhatIsThisFragment.showSingle(supportFragmentManager);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39836g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39836g;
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
        this.mDeviceMd5 = getMDeviceIdMD5();
        final ActivityWifiSwitchFindMinLightLevelBinding mBinding = getMBinding();
        mBinding.f30679f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugFindMinLightLevelActivity.yh(this.f39896a, view);
            }
        });
        com.tplink.iot.Utils.w0.n(mBinding.f30692z, getString(R.string.what_is_this));
        mBinding.f30692z.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugFindMinLightLevelActivity.zh(this.f39897a, view);
            }
        });
        StringBuilder sb2 = new StringBuilder();
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.dimming_calibration_step_x);
        kotlin.jvm.internal.j.g(string, "getString(R.string.dimming_calibration_step_x)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"1"}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        sb2.append(str);
        sb2.append(' ');
        sb2.append(getString(R.string.p135_slowly_reduce_the_lights_brightness_tips1));
        sb2.append('\n');
        String string2 = getString(R.string.dimming_calibration_step_x);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.dimming_calibration_step_x)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{ExifInterface.GPS_MEASUREMENT_2D}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        sb2.append(str2);
        sb2.append(' ');
        sb2.append(getString(R.string.slowly_reduce_the_lights_brightness_tips2));
        String string3 = sb2.toString();
        int iQ = StringsKt__StringsKt.Q(string3, "-", 0, false, 6, null);
        int iQ2 = StringsKt__StringsKt.Q(string3, "+", 0, false, 6, null);
        if (iQ == -1 || iQ2 == -1) {
            mBinding.f30688v.setText(string3);
        } else {
            SpannableString spannableString = new SpannableString(string3);
            int color = ContextCompat.getColor(this, R.color.common_iot_main_blue);
            spannableString.setSpan(new ForegroundColorSpan(color), iQ, iQ + 1, 17);
            spannableString.setSpan(new ForegroundColorSpan(color), iQ2, iQ2 + 1, 17);
            mBinding.f30688v.setText(spannableString);
        }
        mBinding.f30676c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugFindMinLightLevelActivity.Ah(this.f39849a, view);
            }
        });
        mBinding.f30674a.setOnBrightnessChangeListener(new b(mBinding, this));
        mBinding.f30685q.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugFindMinLightLevelActivity.Bh(this.f39851a, mBinding, view);
            }
        });
        mBinding.f30684p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugFindMinLightLevelActivity.Ch(this.f39854a, mBinding, view);
            }
        });
        getMBinding().f30674a.post(new Runnable() { // from class: com.tplink.iot.devices.dimmerplug.view.d0
            @Override // java.lang.Runnable
            public final void run() {
                DimmerPlugFindMinLightLevelActivity.Dh(this.f39857a);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ze0.a aVarU = xh().v0().G(jf0.a.c()).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugFindMinLightLevelActivity.loadData.1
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
                com.tplink.iot.Utils.extension.l.x(DimmerPlugFindMinLightLevelActivity.this, null, 1, null);
            }
        };
        ze0.a aVarO = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.dimmerplug.view.e0
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugFindMinLightLevelActivity.Eh(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugFindMinLightLevelActivity.loadData.2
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
                com.tplink.iot.Utils.extension.l.l(DimmerPlugFindMinLightLevelActivity.this, null, 1, null);
            }
        };
        aVarO.m(new df0.g() { // from class: com.tplink.iot.devices.dimmerplug.view.f0
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugFindMinLightLevelActivity.Fh(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.dimmerplug.view.g0
            @Override // df0.a
            public final void run() {
                DimmerPlugFindMinLightLevelActivity.Gh();
            }
        }).C();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<CalibrateBrightnessParams> liveDataW0 = xh().w0();
        final yf0.l<CalibrateBrightnessParams, pf0.j> lVar = new yf0.l<CalibrateBrightnessParams, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugFindMinLightLevelActivity.subscribeToViewModel.1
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
                Integer min_threshold;
                DimmerPlugFindMinLightLevelActivity.this.mMinLightLevel = (calibrateBrightnessParams == null || (min_threshold = calibrateBrightnessParams.getMin_threshold()) == null) ? 80 : min_threshold.intValue();
                LightLevelAdjustView lightLevelAdjustView = DimmerPlugFindMinLightLevelActivity.oh(DimmerPlugFindMinLightLevelActivity.this).f30674a;
                kotlin.jvm.internal.j.g(lightLevelAdjustView, "mBinding.brightnessController");
                LightLevelAdjustView.setBrightness$default(lightLevelAdjustView, DimmerPlugFindMinLightLevelActivity.this.mMinLightLevel, false, 2, null);
                DimmerPlugFindMinLightLevelActivity.this.Hh((1.0f - (DimmerPlugFindMinLightLevelActivity.this.mMinLightLevel / 100.0f)) * DimmerPlugFindMinLightLevelActivity.oh(DimmerPlugFindMinLightLevelActivity.this).f30674a.getHeight());
            }
        };
        liveDataW0.observe(this, new Observer() { // from class: com.tplink.iot.devices.dimmerplug.view.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DimmerPlugFindMinLightLevelActivity.Ih(lVar, obj);
            }
        });
    }

    /* JADX INFO: renamed from: uh, reason: from getter */
    public final CommonQuickSetupBean getCommonQuickSetupBean() {
        return this.commonQuickSetupBean;
    }

    /* JADX INFO: renamed from: vh, reason: from getter */
    public final String getMDeviceMd5() {
        return this.mDeviceMd5;
    }

    /* JADX INFO: renamed from: wh, reason: from getter */
    public final boolean getMFromOnboarding() {
        return this.mFromOnboarding;
    }

    /* JADX INFO: compiled from: DimmerPlugFindMinLightLevelActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/dimmerplug/view/DimmerPlugFindMinLightLevelActivity$b", "Lcom/tplink/iot/devices/wifiswitch/widget/LightLevelAdjustView$a;", "", "percent", "Lpf0/j;", "c", "a", "", DefaultStatesBean.KEY_BRIGHTNESS, "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements LightLevelAdjustView.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActivityWifiSwitchFindMinLightLevelBinding f39837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DimmerPlugFindMinLightLevelActivity f39838b;

        b(ActivityWifiSwitchFindMinLightLevelBinding activityWifiSwitchFindMinLightLevelBinding, DimmerPlugFindMinLightLevelActivity dimmerPlugFindMinLightLevelActivity) {
            this.f39837a = activityWifiSwitchFindMinLightLevelBinding;
            this.f39838b = dimmerPlugFindMinLightLevelActivity;
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void b(int i11, float f11) {
            this.f39838b.Hh((1.0f - f11) * this.f39837a.f30674a.getHeight());
            this.f39838b.mMinLightLevel = i11;
            this.f39838b.xh().M0(new CalibrateBrightnessParams(Integer.valueOf(this.f39838b.mMinLightLevel), 99)).C();
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void c(float f11) {
            this.f39838b.Hh((1.0f - f11) * this.f39837a.f30674a.getHeight());
        }

        @Override // com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.a
        public void a() {
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
