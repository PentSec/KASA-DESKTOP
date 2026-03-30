package com.tplink.iot.view.iotplug.settings;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.databinding.ActivityPowerProtectionBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.iotplug.PowerProtectionViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.MaxPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import yf0.l;

/* JADX INFO: compiled from: PowerProtectionActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\"\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/iot/view/iotplug/settings/PowerProtectionActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityPowerProtectionBinding;", "Lpf0/j;", "Bh", "", "showSeekBar", "Ch", "", "power", "", "th", "(Ljava/lang/Integer;)Ljava/lang/String;", NotificationCompat.CATEGORY_PROGRESS, "sh", "vh", "(Ljava/lang/Integer;)I", "getLayoutId", "initView", "subscribeToViewModel", "a", "I", "defaultMaxPower", "Lcom/tplink/iot/viewmodel/iotplug/PowerProtectionViewModel;", "b", "Lpf0/f;", "qh", "()Lcom/tplink/iot/viewmodel/iotplug/PowerProtectionViewModel;", "mViewModel", "c", "rh", "()I", "xh", "(I)V", "maxPower", "d", "uh", "()Ljava/lang/String;", "powerUnit", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerProtectionActivity extends IoTMVVMBaseActivity<ActivityPowerProtectionBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f51648e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int defaultMaxPower = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PowerProtectionViewModel>() { // from class: com.tplink.iot.view.iotplug.settings.PowerProtectionActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PowerProtectionViewModel invoke() {
            PowerProtectionActivity powerProtectionActivity = this.this$0;
            return (PowerProtectionViewModel) ((AndroidViewModel) new ViewModelProvider(powerProtectionActivity, new IoTViewModelFactory(powerProtectionActivity, powerProtectionActivity.getMDeviceIdMD5())).get(PowerProtectionViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int maxPower = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f powerUnit = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.view.iotplug.settings.PowerProtectionActivity$powerUnit$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            String string = this.this$0.getString(R.string.power_unit_W);
            kotlin.jvm.internal.j.g(string, "getString(R.string.power_unit_W)");
            return string;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bh() {
        PowerProtectionConfig powerProtectionConfig = new PowerProtectionConfig(getMBinding().f28776e.isChecked(), Integer.valueOf(sh(getMBinding().f28775d.getProgress())));
        if (powerProtectionConfig.getEnabled() && this.maxPower == 0) {
            powerProtectionConfig.setProtectionPower(null);
        }
        qh().u(powerProtectionConfig);
        f0.w(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ch(boolean z11) {
        ActivityPowerProtectionBinding mBinding = getMBinding();
        SeekBar seekBar = mBinding.f28775d;
        kotlin.jvm.internal.j.g(seekBar, "seekBar");
        seekBar.setVisibility(z11 ? 0 : 8);
        TextView tvPowerProtectionValue = mBinding.f28780k;
        kotlin.jvm.internal.j.g(tvPowerProtectionValue, "tvPowerProtectionValue");
        tvPowerProtectionValue.setVisibility(z11 ? 0 : 8);
        RelativeLayout rlMinMax = mBinding.f28774c;
        kotlin.jvm.internal.j.g(rlMinMax, "rlMinMax");
        rlMinMax.setVisibility(z11 ? 0 : 8);
    }

    public static final /* synthetic */ ActivityPowerProtectionBinding jh(PowerProtectionActivity powerProtectionActivity) {
        return powerProtectionActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int sh(int progress) {
        if (progress == 0) {
            return 1;
        }
        return progress * 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String th(Integer power) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getString(R.string.threshold));
        sb2.append(' ');
        p pVar = p.f81172a;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(power != null ? power.intValue() : 0);
        objArr[1] = uh();
        String str = String.format("%d%s", Arrays.copyOf(objArr, 2));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int vh(Integer power) {
        if ((power != null && power.intValue() == 1) || power == null) {
            return 0;
        }
        return power.intValue() / 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(PowerProtectionActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.Bh();
            this$0.Ch(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f51648e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f51648e;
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
        return R.layout.activity_power_protection;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.power_protection);
        ActivityPowerProtectionBinding mBinding = getMBinding();
        mBinding.f28776e.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.view.iotplug.settings.h
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                PowerProtectionActivity.wh(this.f51657a, compoundButton, z11, z12);
            }
        });
        mBinding.f28775d.setOnSeekBarChangeListener(new a());
        TextView textView = mBinding.f28778g;
        p pVar = p.f81172a;
        String str = String.format("%d%s", Arrays.copyOf(new Object[]{1, uh()}, 2));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        textView.setText(str);
    }

    public final PowerProtectionViewModel qh() {
        return (PowerProtectionViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: renamed from: rh, reason: from getter */
    public final int getMaxPower() {
        return this.maxPower;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<MaxPowerResult> liveDataR = qh().r();
        final l<MaxPowerResult, pf0.j> lVar = new l<MaxPowerResult, pf0.j>() { // from class: com.tplink.iot.view.iotplug.settings.PowerProtectionActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(MaxPowerResult maxPowerResult) {
                invoke2(maxPowerResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MaxPowerResult maxPowerResult) {
                if (maxPowerResult != null) {
                    PowerProtectionActivity powerProtectionActivity = PowerProtectionActivity.this;
                    powerProtectionActivity.xh((maxPowerResult.getMaxPower() / 10) * 10);
                    TextView textView = PowerProtectionActivity.jh(powerProtectionActivity).f28777f;
                    p pVar = p.f81172a;
                    String str = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(powerProtectionActivity.getMaxPower()), powerProtectionActivity.uh()}, 2));
                    kotlin.jvm.internal.j.g(str, "format(format, *args)");
                    textView.setText(str);
                    PowerProtectionActivity.jh(powerProtectionActivity).f28775d.setMax(powerProtectionActivity.getMaxPower() / 10);
                }
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.settings.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerProtectionActivity.yh(lVar, obj);
            }
        });
        LiveData<PowerProtectionConfig> liveDataS = qh().s();
        final l<PowerProtectionConfig, pf0.j> lVar2 = new l<PowerProtectionConfig, pf0.j>() { // from class: com.tplink.iot.view.iotplug.settings.PowerProtectionActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(PowerProtectionConfig powerProtectionConfig) {
                invoke2(powerProtectionConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PowerProtectionConfig powerProtectionConfig) {
                if (powerProtectionConfig != null) {
                    PowerProtectionActivity powerProtectionActivity = PowerProtectionActivity.this;
                    Integer protectionPower = powerProtectionConfig.getProtectionPower();
                    if (protectionPower == null || protectionPower.intValue() != 0) {
                        PowerProtectionActivity.jh(powerProtectionActivity).f28775d.setProgress(powerProtectionActivity.vh(powerProtectionConfig.getProtectionPower()));
                        PowerProtectionActivity.jh(powerProtectionActivity).f28780k.setText(powerProtectionActivity.th(powerProtectionConfig.getProtectionPower()));
                    } else if (powerProtectionActivity.qh().r().getValue() == null) {
                        PowerProtectionActivity.jh(powerProtectionActivity).f28775d.setProgress((powerProtectionActivity.defaultMaxPower / 10) * 9);
                        PowerProtectionActivity.jh(powerProtectionActivity).f28780k.setText(powerProtectionActivity.th(Integer.valueOf((powerProtectionActivity.defaultMaxPower / 10) * 9)));
                    } else {
                        MaxPowerResult value = powerProtectionActivity.qh().r().getValue();
                        kotlin.jvm.internal.j.e(value);
                        int maxPower = (((int) (((double) value.getMaxPower()) * 0.9d)) / 10) * 10;
                        PowerProtectionActivity.jh(powerProtectionActivity).f28775d.setProgress(powerProtectionActivity.vh(Integer.valueOf(maxPower)));
                        PowerProtectionActivity.jh(powerProtectionActivity).f28780k.setText(powerProtectionActivity.th(Integer.valueOf(maxPower)));
                    }
                    PowerProtectionActivity.jh(powerProtectionActivity).f28776e.setChecked(powerProtectionConfig.getEnabled());
                    powerProtectionActivity.Ch(powerProtectionConfig.getEnabled());
                }
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.settings.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerProtectionActivity.zh(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataT = qh().t();
        final l<p20.a<Boolean>, pf0.j> lVar3 = new l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.iotplug.settings.PowerProtectionActivity.subscribeToViewModel.3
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
                PowerProtectionActivity powerProtectionActivity = PowerProtectionActivity.this;
                f0.j();
                if (boolA.booleanValue()) {
                    return;
                }
                f0.A(powerProtectionActivity, R.string.operation_failed_try_again);
            }
        };
        mutableLiveDataT.observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.settings.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerProtectionActivity.Ah(lVar3, obj);
            }
        });
    }

    public final String uh() {
        return (String) this.powerUnit.getValue();
    }

    public final void xh(int i11) {
        this.maxPower = i11;
    }

    /* JADX INFO: compiled from: PowerProtectionActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/view/iotplug/settings/PowerProtectionActivity$a", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            TextView textView = PowerProtectionActivity.jh(PowerProtectionActivity.this).f28780k;
            PowerProtectionActivity powerProtectionActivity = PowerProtectionActivity.this;
            textView.setText(powerProtectionActivity.th(Integer.valueOf(powerProtectionActivity.sh(i11))));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            PowerProtectionActivity.this.Bh();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
