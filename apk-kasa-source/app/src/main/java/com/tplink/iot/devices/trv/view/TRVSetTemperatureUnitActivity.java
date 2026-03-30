package com.tplink.iot.devices.trv.view;

import android.view.View;
import android.widget.CompoundButton;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityTrvSetTemperatureUnitBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TRVSetTemperatureUnitActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\"\u0010\u0012\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetTemperatureUnitActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTrvSetTemperatureUnitBinding;", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "Lpf0/j;", "kh", "", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "jh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSetTemperatureUnitActivity extends IoTMVVMBaseActivity<ActivityTrvSetTemperatureUnitBinding> implements TPRadioButton.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f41659b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureUnitActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            TRVSetTemperatureUnitActivity tRVSetTemperatureUnitActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(tRVSetTemperatureUnitActivity, new IoTViewModelFactory(tRVSetTemperatureUnitActivity, tRVSetTemperatureUnitActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: compiled from: TRVSetTemperatureUnitActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41660a;

        static {
            int[] iArr = new int[EnumTemperatureUnit.values().length];
            try {
                iArr[EnumTemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumTemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f41660a = iArr;
        }
    }

    private final TRVSettingsViewModel jh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final void kh(EnumTemperatureUnit enumTemperatureUnit) {
        ze0.a aVarU = jh().N2(enumTemperatureUnit).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureUnitActivity$saveTemperatureUnit$1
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
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.trv.view.t0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetTemperatureUnitActivity.lh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.trv.view.u0
            @Override // df0.a
            public final void run() {
                TRVSetTemperatureUnitActivity.mh(this.f41739a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSetTemperatureUnitActivity$saveTemperatureUnit$3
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
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.trv.view.v0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSetTemperatureUnitActivity.nh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(TRVSetTemperatureUnitActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TRVSetTemperatureUnitActivity this$0, IoTSubDevice ioTSubDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        EnumTemperatureUnit enumTempUnit = ioTSubDevice != null ? ioTSubDevice.getEnumTempUnit() : null;
        int i11 = enumTempUnit == null ? -1 : a.f41660a[enumTempUnit.ordinal()];
        if (i11 == 1) {
            this$0.getMBinding().f30385c.check(R.id.rb_celsius);
        } else {
            if (i11 != 2) {
                return;
            }
            this$0.getMBinding().f30385c.check(R.id.rb_fahrenheit);
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if ((compoundButton != null && compoundButton.getId() == R.id.rb_celsius) && z11 && z12) {
            kh(EnumTemperatureUnit.CELSIUS);
            return;
        }
        if ((compoundButton != null && compoundButton.getId() == R.id.rb_fahrenheit) && z11 && z12) {
            kh(EnumTemperatureUnit.FAHRENHEIT);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41659b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41659b;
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
        return R.layout.activity_trv_set_temperature_unit;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.temperature_unit);
        getMBinding().f30383a.setOnCheckedChangeListener(this);
        getMBinding().f30384b.setOnCheckedChangeListener(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        jh().Y1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetTemperatureUnitActivity.oh(this.f41735a, (IoTSubDevice) obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}
