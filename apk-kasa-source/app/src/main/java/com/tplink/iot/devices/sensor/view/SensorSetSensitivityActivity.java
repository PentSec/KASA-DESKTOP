package com.tplink.iot.devices.sensor.view;

import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivitySensorSetSensitivityBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devices.sensor.viewmodel.SensorSetSensitivityViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorSetSensitivityActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorSetSensitivityActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySensorSetSensitivityBinding;", "Lpf0/j;", "nh", "", "getLayoutId", "initView", "subscribeToViewModel", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSetSensitivityViewModel;", "a", "Lpf0/f;", "jh", "()Lcom/tplink/iot/devices/sensor/viewmodel/SensorSetSensitivityViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorSetSensitivityActivity extends IoTMVVMBaseActivity<ActivitySensorSetSensitivityBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f40948b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SensorSetSensitivityViewModel>() { // from class: com.tplink.iot.devices.sensor.view.SensorSetSensitivityActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SensorSetSensitivityViewModel invoke() {
            SensorSetSensitivityActivity sensorSetSensitivityActivity = this.this$0;
            return (SensorSetSensitivityViewModel) ((AndroidViewModel) new ViewModelProvider(sensorSetSensitivityActivity, new IoTViewModelFactory(sensorSetSensitivityActivity, sensorSetSensitivityActivity.getMDeviceIdMD5())).get(SensorSetSensitivityViewModel.class));
        }
    });

    /* JADX INFO: compiled from: SensorSetSensitivityActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/devices/sensor/view/SensorSetSensitivityActivity$a", "Lcom/tplink/iot/widget/SmoothSeekbar$b;", "", "visibleProgress", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SmoothSeekbar.b {
        a() {
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            SensorSetSensitivityActivity.this.jh().getSensitivityProgress().set(i11 - 1);
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void b(int i11) {
            SensorSetSensitivityActivity.this.jh().B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SensorSetSensitivityViewModel jh() {
        return (SensorSetSensitivityViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(SensorSetSensitivityActivity this$0, String it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SensorSetSensitivityViewModel sensorSetSensitivityViewModelJh = this$0.jh();
        kotlin.jvm.internal.j.g(it, "it");
        sensorSetSensitivityViewModelJh.C(it);
        this$0.getMBinding().f29737b.setVisibleProgress(this$0.jh().getSensitivityProgress().get() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(SensorSetSensitivityActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.nh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(SensorSetSensitivityActivity this$0, Integer num) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.j();
        if (num != null && num.intValue() == -1) {
            com.tplink.libbaseui.base.utils.f0.C(this$0, this$0.getString(R.string.common_operation_failed));
        } else if (num != null && num.intValue() == 0) {
            com.tplink.libbaseui.base.utils.f0.P(this$0, null);
            uo.x.D(this$0.getMDeviceIdMD5(), this$0.jh().y().getValue());
        }
    }

    private final void nh() {
        if (jh().p()) {
            FirmwareErrorStatusUtils.e(this, jh().getBaseALIoTDevice(), null, null, 12, null);
        } else {
            com.tplink.libbaseui.base.utils.f0.w(this);
            jh().D();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40948b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40948b;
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
        return R.layout.activity_sensor_set_sensitivity;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        ActivitySensorSetSensitivityBinding mBinding = getMBinding();
        mBinding.d(jh());
        mBinding.setLifecycleOwner(this);
        mBinding.f29737b.setVisibleProgressListener(new a());
        setToolbarTitle(R.string.sensor_motion_sensitivity_title);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        jh().y().observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorSetSensitivityActivity.kh(this.f41006a, (String) obj);
            }
        });
        jh().w().observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.n1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorSetSensitivityActivity.lh(this.f41009a, (Boolean) obj);
            }
        });
        jh().A().observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorSetSensitivityActivity.mh(this.f41012a, (Integer) obj);
            }
        });
    }
}
