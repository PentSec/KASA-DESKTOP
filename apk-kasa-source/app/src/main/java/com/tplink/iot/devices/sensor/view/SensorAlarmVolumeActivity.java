package com.tplink.iot.devices.sensor.view;

import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivitySensorAlarmVolumeBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter;
import com.tplink.iot.devices.sensor.viewmodel.SensorAlarmVolumeViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.SensorPlayAlarmParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.SensorAlarmConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorAlarmVolumeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u001b\u0010\u0017\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u001fR\u001b\u0010&\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u001fR\u001b\u0010)\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0014\u001a\u0004\b(\u0010\u001f¨\u0006,"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorAlarmVolumeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySensorAlarmVolumeBinding;", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$a;", "", "volume", "qh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmVolume;", "ph", "", "getLayoutId", "Lpf0/j;", "initView", "subscribeToViewModel", "Lar/a;", "item", "Ea", "Rb", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorAlarmVolumeViewModel;", "a", "Lpf0/f;", "lh", "()Lcom/tplink/iot/devices/sensor/viewmodel/SensorAlarmVolumeViewModel;", "mViewModel", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter;", "b", "oh", "()Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter;", "volumeAdapter", "c", "mh", "()Ljava/lang/String;", "muteStr", "d", "kh", "lowStr", "e", "nh", "normalStr", "f", "jh", "highStr", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorAlarmVolumeActivity extends IoTMVVMBaseActivity<ActivitySensorAlarmVolumeBinding> implements AlarmTypeAdapter.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f40883g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SensorAlarmVolumeViewModel>() { // from class: com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SensorAlarmVolumeViewModel invoke() {
            SensorAlarmVolumeActivity sensorAlarmVolumeActivity = this.this$0;
            return (SensorAlarmVolumeViewModel) ((AndroidViewModel) new ViewModelProvider(sensorAlarmVolumeActivity, new IoTViewModelFactory(sensorAlarmVolumeActivity, sensorAlarmVolumeActivity.getMDeviceIdMD5())).get(SensorAlarmVolumeViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f volumeAdapter = kotlin.b.b(new yf0.a<AlarmTypeAdapter>() { // from class: com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity$volumeAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AlarmTypeAdapter invoke() {
            return new AlarmTypeAdapter(this.this$0);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f muteStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity$muteStr$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            return this.this$0.getString(R.string.voice_mute);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f lowStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity$lowStr$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            return this.this$0.getString(R.string.mode_sound_sensitive_low);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f normalStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity$normalStr$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            return this.this$0.getString(R.string.mode_sound_sensitive_normal);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f highStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity$highStr$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            return this.this$0.getString(R.string.mode_sound_sensitive_high);
        }
    });

    /* JADX INFO: compiled from: SensorAlarmVolumeActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40884a;

        static {
            int[] iArr = new int[AlarmVolume.values().length];
            try {
                iArr[AlarmVolume.MUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlarmVolume.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlarmVolume.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40884a = iArr;
        }
    }

    public static final /* synthetic */ ActivitySensorAlarmVolumeBinding gh(SensorAlarmVolumeActivity sensorAlarmVolumeActivity) {
        return sensorAlarmVolumeActivity.getMBinding();
    }

    private final AlarmVolume ph(String volume) {
        return kotlin.jvm.internal.j.c(volume, mh()) ? AlarmVolume.MUTE : kotlin.jvm.internal.j.c(volume, kh()) ? AlarmVolume.LOW : kotlin.jvm.internal.j.c(volume, nh()) ? AlarmVolume.NORMAL : AlarmVolume.HIGH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String qh(String volume) {
        AlarmVolume alarmVolumeFromString = AlarmVolume.INSTANCE.fromString(volume);
        int i11 = alarmVolumeFromString == null ? -1 : a.f40884a[alarmVolumeFromString.ordinal()];
        if (i11 == 1) {
            String muteStr = mh();
            kotlin.jvm.internal.j.g(muteStr, "muteStr");
            return muteStr;
        }
        if (i11 == 2) {
            String lowStr = kh();
            kotlin.jvm.internal.j.g(lowStr, "lowStr");
            return lowStr;
        }
        if (i11 != 3) {
            String normalStr = nh();
            kotlin.jvm.internal.j.g(normalStr, "normalStr");
            return normalStr;
        }
        String highStr = jh();
        kotlin.jvm.internal.j.g(highStr, "highStr");
        return highStr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rh(String it) {
        kotlin.jvm.internal.j.h(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter.a
    public void Ea(ar.a item) {
        kotlin.jvm.internal.j.h(item, "item");
        uo.x.A(getMDeviceIdMD5());
        lh().s(new SensorPlayAlarmParams(ph(item.getTypeName()).getValue()));
    }

    @Override // com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter.a
    public void Rb(ar.a item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (TextUtils.equals(item.getTypeName(), mh())) {
            getMBinding().f29655b.setText(getString(R.string.note_water_leak_sensor_alarm_is_disabled));
        } else {
            getMBinding().f29655b.setText(getString(R.string.note_water_leak_detected));
        }
        lh().t(new SensorAlarmConfig(null, ph(item.getTypeName()).getValue(), null));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40883g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40883g;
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
        return R.layout.activity_sensor_alarm_volume;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        String strQh;
        setToolbarTitle(getString(R.string.gm_config_alarm_volume));
        String muteStr = mh();
        kotlin.jvm.internal.j.g(muteStr, "muteStr");
        String lowStr = kh();
        kotlin.jvm.internal.j.g(lowStr, "lowStr");
        String normalStr = nh();
        kotlin.jvm.internal.j.g(normalStr, "normalStr");
        String highStr = jh();
        kotlin.jvm.internal.j.g(highStr, "highStr");
        List<ar.a> listL = kotlin.collections.r.l(new ar.a(muteStr), new ar.a(lowStr), new ar.a(normalStr), new ar.a(highStr));
        oh().C(true);
        oh().B(new yf0.l<ar.a, Boolean>() { // from class: com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity.initView.1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(ar.a it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(kotlin.jvm.internal.j.c(it.getTypeName(), SensorAlarmVolumeActivity.this.mh()));
            }
        });
        oh().z(new AlarmTypeAdapter.b() { // from class: com.tplink.iot.devices.sensor.view.i0
            @Override // com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter.b
            public final String a(String str) {
                return SensorAlarmVolumeActivity.rh(str);
            }
        });
        oh().E(listL);
        oh().A(this);
        AlarmTypeAdapter alarmTypeAdapterOh = oh();
        if (lh().r().getValue() == null) {
            strQh = nh();
        } else {
            SensorAlarmConfig value = lh().r().getValue();
            kotlin.jvm.internal.j.e(value);
            strQh = qh(value.getVolume());
        }
        kotlin.jvm.internal.j.g(strQh, "if (mViewModel.sensorAla…gLiveData.value!!.volume)");
        alarmTypeAdapterOh.y(strQh);
        getMBinding().f29654a.setAdapter(oh());
    }

    public final String jh() {
        return (String) this.highStr.getValue();
    }

    public final String kh() {
        return (String) this.lowStr.getValue();
    }

    public final SensorAlarmVolumeViewModel lh() {
        return (SensorAlarmVolumeViewModel) this.mViewModel.getValue();
    }

    public final String mh() {
        return (String) this.muteStr.getValue();
    }

    public final String nh() {
        return (String) this.normalStr.getValue();
    }

    public final AlarmTypeAdapter oh() {
        return (AlarmTypeAdapter) this.volumeAdapter.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<SensorAlarmConfig> liveDataR = lh().r();
        final yf0.l<SensorAlarmConfig, pf0.j> lVar = new yf0.l<SensorAlarmConfig, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SensorAlarmConfig sensorAlarmConfig) {
                invoke2(sensorAlarmConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SensorAlarmConfig sensorAlarmConfig) {
                if (sensorAlarmConfig != null) {
                    SensorAlarmVolumeActivity sensorAlarmVolumeActivity = SensorAlarmVolumeActivity.this;
                    sensorAlarmVolumeActivity.oh().y(sensorAlarmVolumeActivity.qh(sensorAlarmConfig.getVolume()));
                    if (TextUtils.equals(sensorAlarmConfig.getVolume(), AlarmVolume.MUTE.getValue())) {
                        SensorAlarmVolumeActivity.gh(sensorAlarmVolumeActivity).f29655b.setText(sensorAlarmVolumeActivity.getString(R.string.note_water_leak_sensor_alarm_is_disabled));
                    } else {
                        SensorAlarmVolumeActivity.gh(sensorAlarmVolumeActivity).f29655b.setText(sensorAlarmVolumeActivity.getString(R.string.note_water_leak_detected));
                    }
                }
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorAlarmVolumeActivity.sh(lVar, obj);
            }
        });
    }
}
