package com.tplink.iot.kasadevices.tapoplug.view;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.ActivityPowerProtectionKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.EditMaxPowerDialog;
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

/* JADX INFO: compiled from: PowerProtectionKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\"\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/PowerProtectionKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityPowerProtectionKasaStyleBinding;", "Lpf0/j;", "Eh", "", "showSeekBar", "Fh", "", "power", "", "vh", "(Ljava/lang/Integer;)Ljava/lang/String;", NotificationCompat.CATEGORY_PROGRESS, "uh", "xh", "(Ljava/lang/Integer;)I", "getLayoutId", "initView", "subscribeToViewModel", "a", "I", "defaultMaxPower", "Lcom/tplink/iot/viewmodel/iotplug/PowerProtectionViewModel;", "b", "Lpf0/f;", "sh", "()Lcom/tplink/iot/viewmodel/iotplug/PowerProtectionViewModel;", "mViewModel", "c", "th", "()I", "Bh", "(I)V", "maxPower", "d", "wh", "()Ljava/lang/String;", "powerUnit", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerProtectionKasaStyleActivity extends IoTMVVMBaseActivity<ActivityPowerProtectionKasaStyleBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44907e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int defaultMaxPower = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PowerProtectionViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.PowerProtectionKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PowerProtectionViewModel invoke() {
            PowerProtectionKasaStyleActivity powerProtectionKasaStyleActivity = this.this$0;
            return (PowerProtectionViewModel) ((AndroidViewModel) new ViewModelProvider(powerProtectionKasaStyleActivity, new IoTViewModelFactory(powerProtectionKasaStyleActivity, powerProtectionKasaStyleActivity.getMDeviceIdMD5())).get(PowerProtectionViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int maxPower = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f powerUnit = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.PowerProtectionKasaStyleActivity$powerUnit$2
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
    public static final void Ah(PowerProtectionKasaStyleActivity this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.sh().u(new PowerProtectionConfig(true, Integer.valueOf(i11)));
        this$0.getMBinding().f28789e.setProgress(this$0.xh(Integer.valueOf(i11)));
        this$0.getMBinding().f28794o.setText(this$0.vh(Integer.valueOf(i11)));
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
    public final void Eh() {
        PowerProtectionConfig powerProtectionConfig = new PowerProtectionConfig(getMBinding().f28790f.isChecked(), Integer.valueOf(uh(getMBinding().f28789e.getProgress())));
        if (powerProtectionConfig.getEnabled() && this.maxPower == 0) {
            powerProtectionConfig.setProtectionPower(null);
        }
        sh().u(powerProtectionConfig);
        f0.w(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fh(boolean z11) {
        ActivityPowerProtectionKasaStyleBinding mBinding = getMBinding();
        SeekBar seekBar = mBinding.f28789e;
        kotlin.jvm.internal.j.g(seekBar, "seekBar");
        seekBar.setVisibility(z11 ? 0 : 8);
        LinearLayout viewValue = mBinding.f28795p;
        kotlin.jvm.internal.j.g(viewValue, "viewValue");
        viewValue.setVisibility(z11 ? 0 : 8);
        RelativeLayout rlMinMax = mBinding.f28788d;
        kotlin.jvm.internal.j.g(rlMinMax, "rlMinMax");
        rlMinMax.setVisibility(z11 ? 0 : 8);
    }

    public static final /* synthetic */ ActivityPowerProtectionKasaStyleBinding lh(PowerProtectionKasaStyleActivity powerProtectionKasaStyleActivity) {
        return powerProtectionKasaStyleActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int uh(int progress) {
        if (progress == 0) {
            return 1;
        }
        return progress * 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String vh(Integer power) {
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(power != null ? power.intValue() : 0);
        String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int xh(Integer power) {
        if ((power != null && power.intValue() == 1) || power == null) {
            return 0;
        }
        return power.intValue() / 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(PowerProtectionKasaStyleActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.Eh();
            this$0.Fh(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(final PowerProtectionKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        EditMaxPowerDialog editMaxPowerDialogDd = EditMaxPowerDialog.Ad(this$0.getMDeviceIdMD5(), Integer.parseInt(this$0.getMBinding().f28794o.getText().toString())).Dd(new EditMaxPowerDialog.c() { // from class: com.tplink.iot.kasadevices.tapoplug.view.g
            @Override // com.tplink.iot.kasadevices.tapoplug.view.monitoring.EditMaxPowerDialog.c
            public final void a(int i11) {
                PowerProtectionKasaStyleActivity.Ah(this.f45009a, i11);
            }
        });
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        editMaxPowerDialogDd.showSingle(supportFragmentManager);
    }

    public final void Bh(int i11) {
        this.maxPower = i11;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44907e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44907e;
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
        return R.layout.activity_power_protection_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.power_protection);
        ActivityPowerProtectionKasaStyleBinding mBinding = getMBinding();
        mBinding.f28790f.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.tapoplug.view.b
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                PowerProtectionKasaStyleActivity.yh(this.f45004a, compoundButton, z11, z12);
            }
        });
        mBinding.f28789e.setOnSeekBarChangeListener(new a());
        TextView textView = mBinding.f28792i;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%d%s", Arrays.copyOf(new Object[]{1, wh()}, 2));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        textView.setText(str);
        mBinding.f28786b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PowerProtectionKasaStyleActivity.zh(this.f45005a, view);
            }
        });
    }

    public final PowerProtectionViewModel sh() {
        return (PowerProtectionViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<MaxPowerResult> liveDataR = sh().r();
        final yf0.l<MaxPowerResult, pf0.j> lVar = new yf0.l<MaxPowerResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.PowerProtectionKasaStyleActivity.subscribeToViewModel.1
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
                    PowerProtectionKasaStyleActivity powerProtectionKasaStyleActivity = PowerProtectionKasaStyleActivity.this;
                    powerProtectionKasaStyleActivity.Bh((maxPowerResult.getMaxPower() / 10) * 10);
                    TextView textView = PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28791g;
                    kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                    String str = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(powerProtectionKasaStyleActivity.getMaxPower()), powerProtectionKasaStyleActivity.wh()}, 2));
                    kotlin.jvm.internal.j.g(str, "format(format, *args)");
                    textView.setText(str);
                    PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28789e.setMax(powerProtectionKasaStyleActivity.getMaxPower() / 10);
                }
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerProtectionKasaStyleActivity.Ch(lVar, obj);
            }
        });
        LiveData<PowerProtectionConfig> liveDataS = sh().s();
        final yf0.l<PowerProtectionConfig, pf0.j> lVar2 = new yf0.l<PowerProtectionConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.PowerProtectionKasaStyleActivity.subscribeToViewModel.2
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
                    PowerProtectionKasaStyleActivity powerProtectionKasaStyleActivity = PowerProtectionKasaStyleActivity.this;
                    Integer protectionPower = powerProtectionConfig.getProtectionPower();
                    if (protectionPower == null || protectionPower.intValue() != 0) {
                        PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28789e.setProgress(powerProtectionKasaStyleActivity.xh(powerProtectionConfig.getProtectionPower()));
                        PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28794o.setText(powerProtectionKasaStyleActivity.vh(powerProtectionConfig.getProtectionPower()));
                    } else if (powerProtectionKasaStyleActivity.sh().r().getValue() == null) {
                        PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28789e.setProgress((powerProtectionKasaStyleActivity.defaultMaxPower / 10) * 9);
                        PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28794o.setText(powerProtectionKasaStyleActivity.vh(Integer.valueOf((powerProtectionKasaStyleActivity.defaultMaxPower / 10) * 9)));
                    } else {
                        MaxPowerResult value = powerProtectionKasaStyleActivity.sh().r().getValue();
                        kotlin.jvm.internal.j.e(value);
                        int maxPower = (((int) (((double) value.getMaxPower()) * 0.9d)) / 10) * 10;
                        PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28789e.setProgress(powerProtectionKasaStyleActivity.xh(Integer.valueOf(maxPower)));
                        PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28794o.setText(powerProtectionKasaStyleActivity.vh(Integer.valueOf(maxPower)));
                    }
                    PowerProtectionKasaStyleActivity.lh(powerProtectionKasaStyleActivity).f28790f.setChecked(powerProtectionConfig.getEnabled());
                    powerProtectionKasaStyleActivity.Fh(powerProtectionConfig.getEnabled());
                }
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerProtectionKasaStyleActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataT = sh().t();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar3 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.PowerProtectionKasaStyleActivity.subscribeToViewModel.3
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
                PowerProtectionKasaStyleActivity powerProtectionKasaStyleActivity = PowerProtectionKasaStyleActivity.this;
                f0.j();
                if (boolA.booleanValue()) {
                    return;
                }
                f0.A(powerProtectionKasaStyleActivity, R.string.operation_failed_try_again);
            }
        };
        mutableLiveDataT.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerProtectionKasaStyleActivity.Dh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: renamed from: th, reason: from getter */
    public final int getMaxPower() {
        return this.maxPower;
    }

    public final String wh() {
        return (String) this.powerUnit.getValue();
    }

    /* JADX INFO: compiled from: PowerProtectionKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/PowerProtectionKasaStyleActivity$a", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            TextView textView = PowerProtectionKasaStyleActivity.lh(PowerProtectionKasaStyleActivity.this).f28794o;
            PowerProtectionKasaStyleActivity powerProtectionKasaStyleActivity = PowerProtectionKasaStyleActivity.this;
            textView.setText(powerProtectionKasaStyleActivity.vh(Integer.valueOf(powerProtectionKasaStyleActivity.uh(i11))));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            PowerProtectionKasaStyleActivity.this.Eh();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
