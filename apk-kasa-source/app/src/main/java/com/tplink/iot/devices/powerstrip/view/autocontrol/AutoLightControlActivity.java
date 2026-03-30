package com.tplink.iot.devices.powerstrip.view.autocontrol;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.u0;
import com.tplink.iot.databinding.ActivityAutoLightControlBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.BulbAutoControlViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartPeriodSettingV2;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoLightControlActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u001b\u0010\u0016\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/autocontrol/AutoLightControlActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityAutoLightControlBinding;", "Landroid/view/View$OnClickListener;", "", "timeType", "timeOffset", "", "kh", "getLayoutId", "Lpf0/j;", "loadData", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/devices/powerstrip/viewmodel/autocontrol/BulbAutoControlViewModel;", "a", "Lpf0/f;", "lh", "()Lcom/tplink/iot/devices/powerstrip/viewmodel/autocontrol/BulbAutoControlViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoLightControlActivity extends IoTMVVMBaseActivity<ActivityAutoLightControlBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f40743b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<BulbAutoControlViewModel>() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BulbAutoControlViewModel invoke() {
            AutoLightControlActivity autoLightControlActivity = this.this$0;
            return (BulbAutoControlViewModel) ((AndroidViewModel) new ViewModelProvider(autoLightControlActivity, new IoTViewModelFactory(autoLightControlActivity, autoLightControlActivity.getMDeviceIdMD5())).get(BulbAutoControlViewModel.class));
        }
    });

    public static final /* synthetic */ ActivityAutoLightControlBinding ih(AutoLightControlActivity autoLightControlActivity) {
        return autoLightControlActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String kh(int timeType, int timeOffset) {
        String string;
        String string2;
        if (timeType == 1) {
            if (timeOffset == 0) {
                string = getString(R.string.sunrise);
            } else {
                string = getString(R.string.sunrise) + ' ' + y.q(this, timeOffset);
            }
            kotlin.jvm.internal.j.g(string, "{\n            if (timeOf…)\n            }\n        }");
            return string;
        }
        if (timeType != 2) {
            String strA = y.a(this, timeOffset);
            kotlin.jvm.internal.j.g(strA, "{\n            TimeTransf…is, timeOffset)\n        }");
            return strA;
        }
        if (timeOffset == 0) {
            string2 = getString(R.string.sunset);
        } else {
            string2 = getString(R.string.sunset) + ' ' + y.q(this, timeOffset);
        }
        kotlin.jvm.internal.j.g(string2, "{\n            if (timeOf…)\n            }\n        }");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(AutoLightControlActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        AutoLightControlConfig value;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TextView textView = this$0.getMBinding().f25611i;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvTime");
        textView.setVisibility(z11 ? 0 : 8);
        ItemSettingLayout itemSettingLayout = this$0.getMBinding().f25607d;
        kotlin.jvm.internal.j.g(itemSettingLayout, "mBinding.itemTime");
        itemSettingLayout.setVisibility(z11 ? 0 : 8);
        TextView textView2 = this$0.getMBinding().f25608e;
        kotlin.jvm.internal.j.g(textView2, "mBinding.itemTimeDesc");
        textView2.setVisibility(z11 ? 0 : 8);
        ItemSettingLayout itemSettingLayout2 = this$0.getMBinding().f25605b;
        kotlin.jvm.internal.j.g(itemSettingLayout2, "mBinding.itemLuminance");
        itemSettingLayout2.setVisibility(z11 ? 0 : 8);
        if (!z12 || (value = this$0.lh().y().getValue()) == null) {
            return;
        }
        value.setEnable(z11);
        this$0.lh().D(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40743b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40743b;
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
        return R.layout.activity_auto_light_control;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.auto_control);
        getMBinding().f25609f.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.a
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                AutoLightControlActivity.mh(this.f40755a, compoundButton, z11, z12);
            }
        });
        getMBinding().f25605b.setOnClickListener(this);
        getMBinding().f25607d.setOnClickListener(this);
    }

    public final BulbAutoControlViewModel lh() {
        return (BulbAutoControlViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        f0.w(this);
        lh().u();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AutoLightControlConfig value;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_luminance) {
            gotoActivityByDeviceIdMD5(AutoLightControlCustomBrightnessActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.item_time || (value = lh().y().getValue()) == null) {
            return;
        }
        SmartPeriodSettingV2 smartPeriodSettingV2 = new SmartPeriodSettingV2(value.getPeriodType(), (byte) value.getDaysOfWeek(), value.getCustomTime());
        smartPeriodSettingV2.setStartType(value.getStartType());
        smartPeriodSettingV2.setEndType(value.getEndType());
        AutoLightControlEffectiveTimeActivity.INSTANCE.a(this, smartPeriodSettingV2, getMDeviceIdMD5());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<p20.a<Boolean>> mutableLiveDataZ = lh().z();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlActivity.subscribeToViewModel.1
            {
                super(1);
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
                AutoLightControlActivity autoLightControlActivity = AutoLightControlActivity.this;
                if (boolA.booleanValue()) {
                    f0.j();
                } else {
                    f0.A(autoLightControlActivity, R.string.common_operation_failed);
                }
            }
        };
        mutableLiveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoLightControlActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        LiveData<AutoLightControlConfig> liveDataY = lh().y();
        final yf0.l<AutoLightControlConfig, pf0.j> lVar2 = new yf0.l<AutoLightControlConfig, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlActivity.subscribeToViewModel.2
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
                    AutoLightControlActivity autoLightControlActivity = AutoLightControlActivity.this;
                    AutoLightControlActivity.ih(autoLightControlActivity).f25609f.setChecked(autoLightControlConfig.getEnable());
                    TextView textView = AutoLightControlActivity.ih(autoLightControlActivity).f25611i;
                    kotlin.jvm.internal.j.g(textView, "mBinding.tvTime");
                    boolean z11 = false;
                    textView.setVisibility(autoLightControlConfig.getEnable() ? 0 : 8);
                    ItemSettingLayout itemSettingLayout = AutoLightControlActivity.ih(autoLightControlActivity).f25607d;
                    kotlin.jvm.internal.j.g(itemSettingLayout, "mBinding.itemTime");
                    itemSettingLayout.setVisibility(autoLightControlConfig.getEnable() ? 0 : 8);
                    ItemSettingLayout itemSettingLayout2 = AutoLightControlActivity.ih(autoLightControlActivity).f25605b;
                    kotlin.jvm.internal.j.g(itemSettingLayout2, "mBinding.itemLuminance");
                    itemSettingLayout2.setVisibility(autoLightControlConfig.getEnable() ? 0 : 8);
                    if (kotlin.jvm.internal.j.c(autoLightControlConfig.getType(), EnumAutoLightControlType.CUSTOM.getValue())) {
                        AutoLightControlActivity.ih(autoLightControlActivity).f25605b.setItemInfo(autoLightControlConfig.getCustomBrightness() + "Lux");
                    } else {
                        AutoLightControlActivity.ih(autoLightControlActivity).f25605b.setItemInfo(autoLightControlConfig.getPresetBrightness() + "Lux");
                    }
                    String str = "";
                    if (kotlin.jvm.internal.j.c(autoLightControlConfig.getPeriodType(), "ALL_DAY")) {
                        AutoLightControlActivity.ih(autoLightControlActivity).f25607d.setItemTitleHint(autoLightControlActivity.getString(R.string.common_always));
                        AutoLightControlActivity.ih(autoLightControlActivity).f25607d.setItemInfo("");
                        return;
                    }
                    String strKh = autoLightControlActivity.kh(autoLightControlConfig.getStartType(), autoLightControlConfig.getCustomTime().getStartTime());
                    String strKh2 = autoLightControlActivity.kh(autoLightControlConfig.getEndType(), autoLightControlConfig.getCustomTime().getEndTime());
                    if (autoLightControlConfig.getStartType() == 0 && autoLightControlConfig.getEndType() == 0 && autoLightControlConfig.getCustomTime().getStartTime() > autoLightControlConfig.getCustomTime().getEndTime()) {
                        z11 = true;
                    }
                    ItemSettingLayout itemSettingLayout3 = AutoLightControlActivity.ih(autoLightControlActivity).f25607d;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strKh);
                    sb2.append(" - ");
                    sb2.append(strKh2);
                    sb2.append(' ');
                    if (z11) {
                        str = '(' + autoLightControlActivity.getString(R.string.next_day) + ')';
                    }
                    sb2.append(str);
                    itemSettingLayout3.setItemTitleHint(sb2.toString());
                    AutoLightControlActivity.ih(autoLightControlActivity).f25607d.setItemInfo(u0.a(autoLightControlActivity, autoLightControlConfig.getDaysOfWeek()));
                }
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoLightControlActivity.nh(lVar2, obj);
            }
        });
    }
}
