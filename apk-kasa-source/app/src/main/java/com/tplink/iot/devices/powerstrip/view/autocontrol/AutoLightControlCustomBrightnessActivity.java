package com.tplink.iot.devices.powerstrip.view.autocontrol;

import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityAutoLightControlCustomBrightnessBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlCustomBrightnessActivity;
import com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.BulbAutoControlViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.RangeableLabelSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.BrightnessBean;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AutoLightControlCustomBrightnessActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000fB\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0014J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u001b\u0010\u0019\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/autocontrol/AutoLightControlCustomBrightnessActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityAutoLightControlCustomBrightnessBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "onResume", "onPause", "initView", "Landroid/view/View;", "v", "onClick", "subscribeToViewModel", "onBackPressed", "a", "I", "minProgress", "b", "maxProgress", "Lcom/tplink/iot/devices/powerstrip/viewmodel/autocontrol/BulbAutoControlViewModel;", "c", "Lpf0/f;", "kh", "()Lcom/tplink/iot/devices/powerstrip/viewmodel/autocontrol/BulbAutoControlViewModel;", "mViewModel", "Lkotlin/Function1;", "", "d", "Lyf0/l;", "mTransformer", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoLightControlCustomBrightnessActivity extends IoTMVVMBaseActivity<ActivityAutoLightControlCustomBrightnessBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int minProgress;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f40749e = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int maxProgress = 200;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<BulbAutoControlViewModel>() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlCustomBrightnessActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BulbAutoControlViewModel invoke() {
            AutoLightControlCustomBrightnessActivity autoLightControlCustomBrightnessActivity = this.this$0;
            return (BulbAutoControlViewModel) ((AndroidViewModel) new ViewModelProvider(autoLightControlCustomBrightnessActivity, new IoTViewModelFactory(autoLightControlCustomBrightnessActivity, autoLightControlCustomBrightnessActivity.getMDeviceIdMD5())).get(BulbAutoControlViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final yf0.l<Integer, String> mTransformer = new yf0.l<Integer, String>() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlCustomBrightnessActivity$mTransformer$1
        @Override // yf0.l
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final String invoke(int i11) {
            return i11 + "Lux";
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlCustomBrightnessActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: AutoLightControlCustomBrightnessActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lp20/a;", "", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Lp20/a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass3 extends Lambda implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass3() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(AutoLightControlCustomBrightnessActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.finish();
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            Boolean boolA;
            if (aVar == null || (boolA = aVar.a()) == null) {
                return;
            }
            final AutoLightControlCustomBrightnessActivity autoLightControlCustomBrightnessActivity = AutoLightControlCustomBrightnessActivity.this;
            if (boolA.booleanValue()) {
                autoLightControlCustomBrightnessActivity.finish();
            } else {
                f0.B(autoLightControlCustomBrightnessActivity, R.string.common_operation_failed, new f0.g() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.h
                    @Override // com.tplink.libbaseui.base.utils.f0.g
                    public final void onDismiss() {
                        AutoLightControlCustomBrightnessActivity.AnonymousClass3.b(autoLightControlCustomBrightnessActivity);
                    }
                });
            }
        }
    }

    public static final /* synthetic */ ActivityAutoLightControlCustomBrightnessBinding ih(AutoLightControlCustomBrightnessActivity autoLightControlCustomBrightnessActivity) {
        return autoLightControlCustomBrightnessActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(ActivityAutoLightControlCustomBrightnessBinding this_apply, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        RangeableLabelSeekbar seekbarLuminance = this_apply.f25622g;
        kotlin.jvm.internal.j.g(seekbarLuminance, "seekbarLuminance");
        seekbarLuminance.setVisibility(z11 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40749e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40749e;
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
        return R.layout.activity_auto_light_control_custom_brightness;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trigger_levels);
        final ActivityAutoLightControlCustomBrightnessBinding mBinding = getMBinding();
        mBinding.d(this);
        mBinding.setLifecycleOwner(this);
        mBinding.f25618c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AutoLightControlCustomBrightnessActivity.lh(mBinding, compoundButton, z11);
            }
        });
        mBinding.f25622g.setMinAndMaxValue(this.minProgress, this.maxProgress);
        mBinding.f25622g.setValueTextTransformer(this.mTransformer);
        getMBinding().f25620e.setText(getString(R.string.trigger_levels_with_lux, getString(R.string.mode_sound_sensitive_low), 1));
        getMBinding().f25621f.setText(getString(R.string.trigger_levels_with_lux, getString(R.string.common_medium), 4));
        getMBinding().f25619d.setText(getString(R.string.trigger_levels_with_lux, getString(R.string.mode_sound_sensitive_high), 7));
    }

    public final BulbAutoControlViewModel kh() {
        return (BulbAutoControlViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int value;
        String str;
        Integer presetBrightness;
        AutoLightControlConfig value2 = kh().y().getValue();
        if (value2 == null) {
            finish();
            return;
        }
        switch (getMBinding().f25617b.getCheckedRadioButtonId()) {
            case R.id.rb_high /* 2131367337 */:
                value = 7;
                str = EnumAutoLightControlType.TYPE_PRESET;
                break;
            case R.id.rb_low /* 2131367345 */:
                value = 1;
                str = EnumAutoLightControlType.TYPE_PRESET;
                break;
            case R.id.rb_medium /* 2131367346 */:
                value = 4;
                str = EnumAutoLightControlType.TYPE_PRESET;
                break;
            default:
                value = getMBinding().f25622g.getValue();
                str = "custom";
                break;
        }
        if ((kotlin.jvm.internal.j.c(str, value2.getType()) && kotlin.jvm.internal.j.c(str, "custom") && value == value2.getCustomBrightness()) || (kotlin.jvm.internal.j.c(str, value2.getType()) && kotlin.jvm.internal.j.c(str, EnumAutoLightControlType.TYPE_PRESET) && (presetBrightness = value2.getPresetBrightness()) != null && value == presetBrightness.intValue())) {
            finish();
            return;
        }
        value2.setType(str);
        if (kotlin.jvm.internal.j.c(str, EnumAutoLightControlType.TYPE_PRESET)) {
            value2.setPresetBrightness(Integer.valueOf(value));
        } else {
            value2.setCustomBrightness(value);
        }
        kh().D(value2);
        f0.w(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_question) {
            AutoLightControlHelpDialog autoLightControlHelpDialog = new AutoLightControlHelpDialog();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            autoLightControlHelpDialog.showSingle(supportFragmentManager);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        kh().I();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        kh().G();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<AutoLightControlConfig> liveDataY = kh().y();
        final yf0.l<AutoLightControlConfig, pf0.j> lVar = new yf0.l<AutoLightControlConfig, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlCustomBrightnessActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AutoLightControlConfig autoLightControlConfig) {
                invoke2(autoLightControlConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AutoLightControlConfig autoLightControlConfig) {
                if (autoLightControlConfig != null) {
                    AutoLightControlCustomBrightnessActivity autoLightControlCustomBrightnessActivity = AutoLightControlCustomBrightnessActivity.this;
                    if (kotlin.jvm.internal.j.c(autoLightControlConfig.getType(), EnumAutoLightControlType.TYPE_PRESET)) {
                        Integer presetBrightness = autoLightControlConfig.getPresetBrightness();
                        if (presetBrightness != null && presetBrightness.intValue() == 1) {
                            AutoLightControlCustomBrightnessActivity.ih(autoLightControlCustomBrightnessActivity).f25620e.setChecked(true);
                        } else if (presetBrightness != null && presetBrightness.intValue() == 7) {
                            AutoLightControlCustomBrightnessActivity.ih(autoLightControlCustomBrightnessActivity).f25619d.setChecked(true);
                        } else if (presetBrightness != null && presetBrightness.intValue() == 4) {
                            AutoLightControlCustomBrightnessActivity.ih(autoLightControlCustomBrightnessActivity).f25621f.setChecked(true);
                        } else {
                            AutoLightControlCustomBrightnessActivity.ih(autoLightControlCustomBrightnessActivity).f25618c.setChecked(true);
                        }
                    } else {
                        AutoLightControlCustomBrightnessActivity.ih(autoLightControlCustomBrightnessActivity).f25618c.setChecked(true);
                    }
                    AutoLightControlCustomBrightnessActivity.ih(autoLightControlCustomBrightnessActivity).f25622g.setValue(autoLightControlConfig.getCustomBrightness());
                }
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoLightControlCustomBrightnessActivity.mh(lVar, obj);
            }
        });
        LiveData<BrightnessBean> liveDataC = kh().C();
        final yf0.l<BrightnessBean, pf0.j> lVar2 = new yf0.l<BrightnessBean, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlCustomBrightnessActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BrightnessBean brightnessBean) {
                invoke2(brightnessBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BrightnessBean brightnessBean) {
                if (brightnessBean != null) {
                    AutoLightControlCustomBrightnessActivity.ih(AutoLightControlCustomBrightnessActivity.this).f25623i.setText(brightnessBean.getBrightness() + " lux");
                }
            }
        };
        liveDataC.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoLightControlCustomBrightnessActivity.nh(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataB = kh().B();
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        mutableLiveDataB.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoLightControlCustomBrightnessActivity.oh(anonymousClass3, obj);
            }
        });
    }
}
