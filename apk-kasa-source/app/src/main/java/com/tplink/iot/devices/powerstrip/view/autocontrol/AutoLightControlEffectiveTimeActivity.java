package com.tplink.iot.devices.powerstrip.view.autocontrol;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlEffectiveTimeActivity;
import com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.BulbAutoControlViewModel;
import com.tplink.iot.view.iotcommon.EffectiveTimeActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartPeriodSettingV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AutoLightControlEffectiveTimeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/autocontrol/AutoLightControlEffectiveTimeActivity;", "Lcom/tplink/iot/view/iotcommon/EffectiveTimeActivity;", "Lpf0/j;", "loadData", "mh", "subscribeToViewModel", "", "k", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "Lcom/tplink/iot/devices/powerstrip/viewmodel/autocontrol/BulbAutoControlViewModel;", "o", "Lpf0/f;", "zh", "()Lcom/tplink/iot/devices/powerstrip/viewmodel/autocontrol/BulbAutoControlViewModel;", "mViewModel", "lh", "periodTypeAlwaysAllDay", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartPeriodSettingV2;", "hh", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartPeriodSettingV2;", "defaultSetting", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoLightControlEffectiveTimeActivity extends EffectiveTimeActivity {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f40753p = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<BulbAutoControlViewModel>() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlEffectiveTimeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BulbAutoControlViewModel invoke() {
            AutoLightControlEffectiveTimeActivity autoLightControlEffectiveTimeActivity = this.this$0;
            return (BulbAutoControlViewModel) ((AndroidViewModel) new ViewModelProvider(autoLightControlEffectiveTimeActivity, new IoTViewModelFactory(autoLightControlEffectiveTimeActivity, autoLightControlEffectiveTimeActivity.getMDeviceIdMD5())).get(BulbAutoControlViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlEffectiveTimeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AutoLightControlEffectiveTimeActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/autocontrol/AutoLightControlEffectiveTimeActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartPeriodSettingV2;", "periodSetting", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, SmartPeriodSettingV2 periodSetting, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(periodSetting, "periodSetting");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(activity, (Class<?>) AutoLightControlEffectiveTimeActivity.class);
            intent.putExtra("json", xc0.b.g(periodSetting));
            intent.putExtra("device_id_md5", deviceIdMD5);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.powerstrip.view.autocontrol.AutoLightControlEffectiveTimeActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutoLightControlEffectiveTimeActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lp20/a;", "", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Lp20/a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(AutoLightControlEffectiveTimeActivity this$0) {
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
            final AutoLightControlEffectiveTimeActivity autoLightControlEffectiveTimeActivity = AutoLightControlEffectiveTimeActivity.this;
            if (boolA.booleanValue()) {
                autoLightControlEffectiveTimeActivity.finish();
            } else {
                f0.B(autoLightControlEffectiveTimeActivity, R.string.common_operation_failed, new f0.g() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.j
                    @Override // com.tplink.libbaseui.base.utils.f0.g
                    public final void onDismiss() {
                        AutoLightControlEffectiveTimeActivity.AnonymousClass1.b(autoLightControlEffectiveTimeActivity);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    @Override // com.tplink.iot.view.iotcommon.EffectiveTimeActivity
    /* JADX INFO: renamed from: hh */
    public SmartPeriodSettingV2 getDefaultSetting() {
        return new SmartPeriodSettingV2("ALL_DAY", (byte) 127, new SmartTimeSetting(1320, 420));
    }

    @Override // com.tplink.iot.view.iotcommon.EffectiveTimeActivity
    /* JADX INFO: renamed from: lh */
    public String getPeriodTypeAlwaysAllDay() {
        return "ALL_DAY";
    }

    @Override // com.tplink.iot.view.iotcommon.EffectiveTimeActivity
    public void loadData() {
        super.loadData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    @Override // com.tplink.iot.view.iotcommon.EffectiveTimeActivity
    public void mh() {
        AutoLightControlConfig value = zh().y().getValue();
        if (value == null) {
            finish();
            return;
        }
        value.setDaysOfWeek(jh().getDaysOfWeek());
        value.setStartType(jh().getStartType());
        value.setEndType(jh().getEndType());
        String periodType = jh().getPeriodType();
        kotlin.jvm.internal.j.g(periodType, "newSetting.periodType");
        value.setPeriodType(periodType);
        SmartTimeSetting customTime = jh().getCustomTime();
        kotlin.jvm.internal.j.g(customTime, "newSetting.customTime");
        value.setCustomTime(customTime);
        f0.w(this);
        zh().D(value);
    }

    @Override // com.tplink.iot.view.iotcommon.EffectiveTimeActivity
    public void subscribeToViewModel() {
        MutableLiveData<p20.a<Boolean>> mutableLiveDataB = zh().B();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        mutableLiveDataB.observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoLightControlEffectiveTimeActivity.subscribeToViewModel$lambda$1(anonymousClass1, obj);
            }
        });
    }

    public final BulbAutoControlViewModel zh() {
        return (BulbAutoControlViewModel) this.mViewModel.getValue();
    }
}
