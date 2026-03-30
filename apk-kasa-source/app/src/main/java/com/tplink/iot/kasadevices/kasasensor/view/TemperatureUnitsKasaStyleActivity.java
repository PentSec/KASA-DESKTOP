package com.tplink.iot.kasadevices.kasasensor.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityTemperatureUnitsKasaStyleBinding;
import com.tplink.iot.devices.ths.viewmodel.TemperatureUnitsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TemperatureUnitsKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b0\u00101J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010/\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/TemperatureUnitsKasaStyleActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "Lpf0/j;", "nh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "initView", "subscribeToViewModel", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "onBackPressed", "Lcom/tplink/iot/databinding/ActivityTemperatureUnitsKasaStyleBinding;", "a", "Lcom/tplink/iot/databinding/ActivityTemperatureUnitsKasaStyleBinding;", "ih", "()Lcom/tplink/iot/databinding/ActivityTemperatureUnitsKasaStyleBinding;", "kh", "(Lcom/tplink/iot/databinding/ActivityTemperatureUnitsKasaStyleBinding;)V", "mBinding", "Lcom/tplink/iot/devices/ths/viewmodel/TemperatureUnitsViewModel;", "b", "Lcom/tplink/iot/devices/ths/viewmodel/TemperatureUnitsViewModel;", "jh", "()Lcom/tplink/iot/devices/ths/viewmodel/TemperatureUnitsViewModel;", "lh", "(Lcom/tplink/iot/devices/ths/viewmodel/TemperatureUnitsViewModel;)V", "mViewModel", "", "c", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "d", "Z", "getOriginalUnitIsCelsius", "()Z", "mh", "(Z)V", "originalUnitIsCelsius", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TemperatureUnitsKasaStyleActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ActivityTemperatureUnitsKasaStyleBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public TemperatureUnitsViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f42744e = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean originalUnitIsCelsius = true;

    private final void nh(final EnumTemperatureUnit enumTemperatureUnit) {
        ze0.a aVarU = jh().q(enumTemperatureUnit).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.TemperatureUnitsKasaStyleActivity$setTemperatureUnit$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasasensor.view.x0
            @Override // df0.g
            public final void accept(Object obj) {
                TemperatureUnitsKasaStyleActivity.oh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasasensor.view.y0
            @Override // df0.a
            public final void run() {
                TemperatureUnitsKasaStyleActivity.ph(this.f42796a, enumTemperatureUnit);
            }
        });
        final TemperatureUnitsKasaStyleActivity$setTemperatureUnit$3 temperatureUnitsKasaStyleActivity$setTemperatureUnit$3 = new TemperatureUnitsKasaStyleActivity$setTemperatureUnit$3(this);
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasasensor.view.z0
            @Override // df0.g
            public final void accept(Object obj) {
                TemperatureUnitsKasaStyleActivity.qh(temperatureUnitsKasaStyleActivity$setTemperatureUnit$3, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(TemperatureUnitsKasaStyleActivity this$0, EnumTemperatureUnit unit) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(unit, "$unit");
        uo.x.e(this$0.mDeviceIdMD5, unit.getValue());
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final ActivityTemperatureUnitsKasaStyleBinding ih() {
        ActivityTemperatureUnitsKasaStyleBinding activityTemperatureUnitsKasaStyleBinding = this.mBinding;
        if (activityTemperatureUnitsKasaStyleBinding != null) {
            return activityTemperatureUnitsKasaStyleBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    public final void initData() {
        Intent intent = getIntent();
        this.mDeviceIdMD5 = intent != null ? intent.getStringExtra("device_id_md5") : null;
    }

    public final void initView() {
        setToolbarTitle(R.string.temperature_unit_V2);
    }

    public final TemperatureUnitsViewModel jh() {
        TemperatureUnitsViewModel temperatureUnitsViewModel = this.mViewModel;
        if (temperatureUnitsViewModel != null) {
            return temperatureUnitsViewModel;
        }
        kotlin.jvm.internal.j.y("mViewModel");
        return null;
    }

    public final void kh(ActivityTemperatureUnitsKasaStyleBinding activityTemperatureUnitsKasaStyleBinding) {
        kotlin.jvm.internal.j.h(activityTemperatureUnitsKasaStyleBinding, "<set-?>");
        this.mBinding = activityTemperatureUnitsKasaStyleBinding;
    }

    public final void lh(TemperatureUnitsViewModel temperatureUnitsViewModel) {
        kotlin.jvm.internal.j.h(temperatureUnitsViewModel, "<set-?>");
        this.mViewModel = temperatureUnitsViewModel;
    }

    public final void mh(boolean z11) {
        this.originalUnitIsCelsius = z11;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (ih().f30172a.isChecked() == this.originalUnitIsCelsius) {
            finish();
        } else if (ih().f30172a.isChecked()) {
            nh(EnumTemperatureUnit.CELSIUS);
        } else {
            nh(EnumTemperatureUnit.FAHRENHEIT);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_temperature_units_kasa_style);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…erature_units_kasa_style)");
        kh((ActivityTemperatureUnitsKasaStyleBinding) contentView);
        initData();
        lh((TemperatureUnitsViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.mDeviceIdMD5)).get(TemperatureUnitsViewModel.class));
        ActivityTemperatureUnitsKasaStyleBinding activityTemperatureUnitsKasaStyleBindingIh = ih();
        activityTemperatureUnitsKasaStyleBindingIh.d(jh());
        activityTemperatureUnitsKasaStyleBindingIh.setLifecycleOwner(this);
        initView();
        subscribeToViewModel();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    public final void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataO = jh().o();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.TemperatureUnitsKasaStyleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                TPRadioButton tPRadioButton = TemperatureUnitsKasaStyleActivity.this.ih().f30172a;
                EnumTemperatureUnit.Companion companion = EnumTemperatureUnit.INSTANCE;
                Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
                kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                tPRadioButton.setChecked(TextUtils.equals(companion.a(((IoTSubDevice) localIoTDevice).getTempUnit()).getValue(), EnumTemperatureUnit.CELSIUS.getValue()));
                TPRadioButton tPRadioButton2 = TemperatureUnitsKasaStyleActivity.this.ih().f30173b;
                kotlin.jvm.internal.j.f(baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                tPRadioButton2.setChecked(!TextUtils.equals(companion.a(((IoTSubDevice) r2).getTempUnit()).getValue(), r5.getValue()));
                TemperatureUnitsKasaStyleActivity temperatureUnitsKasaStyleActivity = TemperatureUnitsKasaStyleActivity.this;
                temperatureUnitsKasaStyleActivity.mh(temperatureUnitsKasaStyleActivity.ih().f30172a.isChecked());
            }
        };
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TemperatureUnitsKasaStyleActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }
}
