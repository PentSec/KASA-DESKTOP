package com.tplink.iot.kasadevices.kasasensor.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iab.SingleLiveEvent;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.cloud.bean.thing.common.MsgPushSetting;
import com.tplink.iot.databinding.ActivitySensorNotificationsKasaStyleBinding;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devices.sensor.view.SensorNotificationsCustomTimeActivity;
import com.tplink.iot.devices.sensor.viewmodel.SensorNotificationsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libiotcloud.bean.SubscribeItemBean;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorNotificationsKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\bP\u0010QJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J8\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\u0006\u0010\u0019\u001a\u00020\u0003J\u0006\u0010\u001a\u001a\u00020\u0003J\u0006\u0010\u001b\u001a\u00020\u0003J\u0012\u0010\u001e\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\u000e\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tJ\"\u0010$\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J9\u0010'\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b'\u0010(R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00107\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u0010=\u001a\u0002088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00102R\u0016\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00102R\u0016\u0010G\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010L\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006S"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/SensorNotificationsKasaStyleActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "rh", "nh", "Lcom/tplink/iot/cloud/bean/thing/common/MsgPushSetting;", "msgPushSetting", "sh", "", "qh", "jh", "", "eventIds", "isEnabled", "periodType", "", "daysOfWeek", "", "startTime", "endTime", "kh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "th", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "view", "vh", "(Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Byte;)V", "Lcom/tplink/iot/databinding/ActivitySensorNotificationsKasaStyleBinding;", "a", "Lcom/tplink/iot/databinding/ActivitySensorNotificationsKasaStyleBinding;", "lh", "()Lcom/tplink/iot/databinding/ActivitySensorNotificationsKasaStyleBinding;", "uh", "(Lcom/tplink/iot/databinding/ActivitySensorNotificationsKasaStyleBinding;)V", "mBinding", "b", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorNotificationsViewModel;", "c", "Lpf0/f;", "mh", "()Lcom/tplink/iot/devices/sensor/viewmodel/SensorNotificationsViewModel;", "mViewModel", "d", "mEventIds", "e", "Z", "mIsEnabled", "f", "mPeriodType", "g", "I", "mStartTime", "i", "mEndTime", "k", "B", "mDaysOfWeek", "o", "Lcom/tplink/iot/cloud/bean/thing/common/MsgPushSetting;", "customMsgPushSetting", "<init>", "()V", "q", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorNotificationsKasaStyleActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ActivitySensorNotificationsKasaStyleBinding mBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mIsEnabled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mStartTime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mEndTime;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private byte mDaysOfWeek;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private MsgPushSetting customMsgPushSetting;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f42733p = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SensorNotificationsViewModel>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.SensorNotificationsKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SensorNotificationsViewModel invoke() {
            SensorNotificationsKasaStyleActivity sensorNotificationsKasaStyleActivity = this.this$0;
            SensorNotificationsKasaStyleActivity sensorNotificationsKasaStyleActivity2 = this.this$0;
            return (SensorNotificationsViewModel) new ViewModelProvider(sensorNotificationsKasaStyleActivity, new IoTViewModelFactory(sensorNotificationsKasaStyleActivity2, sensorNotificationsKasaStyleActivity2.getMDeviceIdMD5())).get(SensorNotificationsViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mEventIds = "motion";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mPeriodType = "ALWAYS";

    private final MsgPushSetting jh() {
        return new MsgPushSetting(this.mEventIds, this.mIsEnabled, new SmartPeriodSetting(this.mPeriodType, this.mDaysOfWeek, new SmartTimeSetting(this.mStartTime, this.mEndTime)));
    }

    private final MsgPushSetting kh(String eventIds, boolean isEnabled, String periodType, byte daysOfWeek, int startTime, int endTime) {
        return new MsgPushSetting(eventIds, isEnabled, new SmartPeriodSetting(periodType, daysOfWeek, new SmartTimeSetting(startTime, endTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nh() {
        th(this.mIsEnabled);
        boolean zQh = qh();
        ActivitySensorNotificationsKasaStyleBinding activitySensorNotificationsKasaStyleBindingLh = lh();
        if (TextUtils.equals(this.mPeriodType, "ALWAYS")) {
            activitySensorNotificationsKasaStyleBindingLh.f29716e.setChecked(true);
        } else {
            int i11 = this.mStartTime;
            if (i11 == 480 && this.mEndTime == 1200 && this.mDaysOfWeek == 127 && !zQh) {
                activitySensorNotificationsKasaStyleBindingLh.f29718g.setChecked(true);
            } else if (i11 == 1200 && this.mEndTime == 480 && this.mDaysOfWeek == 127 && !zQh) {
                activitySensorNotificationsKasaStyleBindingLh.f29719i.setChecked(true);
            } else {
                activitySensorNotificationsKasaStyleBindingLh.f29717f.setChecked(true);
            }
        }
        activitySensorNotificationsKasaStyleBindingLh.f29714c.setVisibility((activitySensorNotificationsKasaStyleBindingLh.f29721o.isChecked() && activitySensorNotificationsKasaStyleBindingLh.f29717f.isChecked()) ? 0 : 8);
        ItemSettingLayout itemCustomTime = activitySensorNotificationsKasaStyleBindingLh.f29714c;
        kotlin.jvm.internal.j.g(itemCustomTime, "itemCustomTime");
        vh(itemCustomTime, Integer.valueOf(this.mStartTime), Integer.valueOf(this.mEndTime), Byte.valueOf(this.mDaysOfWeek));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(SensorNotificationsKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(SensorNotificationsKasaStyleActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.mIsEnabled = z11;
            this$0.th(z11);
            this$0.sh(this$0.jh());
        }
    }

    private final boolean qh() {
        SensorRepository.Companion.C0411a c0411a = (SensorRepository.Companion.C0411a) yb0.a.b(ac0.a.h(u10.a.g().e().getCloudUserName()), "sensor_notification_custom_cache_map", "sensor_notification_custom_cache_map", SensorRepository.Companion.C0411a.class);
        if (c0411a == null) {
            c0411a = new SensorRepository.Companion.C0411a(new HashMap());
        }
        Boolean bool = c0411a.a().get(this.mDeviceIdMD5);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh() {
        SmartTimeSetting customTime;
        SmartTimeSetting customTime2;
        MsgPushSetting value = mh().t().getValue();
        if (value == null) {
            value = new MsgPushSetting();
        }
        String eventId = value.getEventId();
        kotlin.jvm.internal.j.g(eventId, "eventId");
        this.mEventIds = eventId;
        this.mIsEnabled = value.isEnabled();
        SmartPeriodSetting effectivePeriod = value.getEffectivePeriod();
        String periodType = effectivePeriod != null ? effectivePeriod.getPeriodType() : null;
        if (periodType == null) {
            periodType = "ALWAYS";
        } else {
            kotlin.jvm.internal.j.g(periodType, "effectivePeriod?.periodT…Setting.PeriodType.ALWAYS");
        }
        this.mPeriodType = periodType;
        SmartPeriodSetting effectivePeriod2 = value.getEffectivePeriod();
        this.mStartTime = (effectivePeriod2 == null || (customTime2 = effectivePeriod2.getCustomTime()) == null) ? 540 : customTime2.getStartTime();
        SmartPeriodSetting effectivePeriod3 = value.getEffectivePeriod();
        this.mEndTime = (effectivePeriod3 == null || (customTime = effectivePeriod3.getCustomTime()) == null) ? 1080 : customTime.getEndTime();
        SmartPeriodSetting effectivePeriod4 = value.getEffectivePeriod();
        this.mDaysOfWeek = effectivePeriod4 != null ? effectivePeriod4.getDaysOfWeek() : (byte) 62;
    }

    private final void sh(MsgPushSetting msgPushSetting) {
        if (mh().p()) {
            FirmwareErrorStatusUtils.e(this, mh().getBaseALIoTDevice(), null, null, 12, null);
        } else {
            com.tplink.libbaseui.base.utils.f0.w(this);
            mh().u(lh().f29717f.isChecked(), msgPushSetting);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    public final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        rh();
        if (qh()) {
            this.customMsgPushSetting = jh();
        }
    }

    public final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_sensor_notifications_kasa_style);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…notifications_kasa_style)");
        uh((ActivitySensorNotificationsKasaStyleBinding) contentView);
        ActivitySensorNotificationsKasaStyleBinding activitySensorNotificationsKasaStyleBindingLh = lh();
        activitySensorNotificationsKasaStyleBindingLh.d(this);
        activitySensorNotificationsKasaStyleBindingLh.setLifecycleOwner(this);
        activitySensorNotificationsKasaStyleBindingLh.f29722p.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasasensor.view.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SensorNotificationsKasaStyleActivity.oh(this.f42778a, view);
            }
        });
        activitySensorNotificationsKasaStyleBindingLh.f29721o.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasasensor.view.q0
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                SensorNotificationsKasaStyleActivity.ph(this.f42780a, compoundButton, z11, z12);
            }
        });
        String strA = com.tplink.libbaseui.base.utils.y.a(this, 480);
        String strA2 = com.tplink.libbaseui.base.utils.y.a(this, 1200);
        activitySensorNotificationsKasaStyleBindingLh.f29725s.setText(getString(R.string.led_off_time_interval_desc, strA, strA2));
        activitySensorNotificationsKasaStyleBindingLh.f29726v.setText(getString(R.string.led_off_time_interval_desc, strA2, strA));
        nh();
    }

    public final ActivitySensorNotificationsKasaStyleBinding lh() {
        ActivitySensorNotificationsKasaStyleBinding activitySensorNotificationsKasaStyleBinding = this.mBinding;
        if (activitySensorNotificationsKasaStyleBinding != null) {
            return activitySensorNotificationsKasaStyleBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    public final SensorNotificationsViewModel mh() {
        return (SensorNotificationsViewModel) this.mViewModel.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1 && i12 == -1) {
            int intExtra = intent != null ? intent.getIntExtra("start_time", this.mStartTime) : this.mStartTime;
            int intExtra2 = intent != null ? intent.getIntExtra("end_time", this.mEndTime) : this.mEndTime;
            byte byteExtra = intent != null ? intent.getByteExtra("days_of_week", this.mDaysOfWeek) : this.mDaysOfWeek;
            this.mStartTime = intExtra;
            this.mEndTime = intExtra2;
            this.mDaysOfWeek = byteExtra;
            ItemSettingLayout itemSettingLayout = lh().f29714c;
            kotlin.jvm.internal.j.g(itemSettingLayout, "mBinding.itemCustomTime");
            vh(itemSettingLayout, Integer.valueOf(intExtra), Integer.valueOf(intExtra2), Byte.valueOf(byteExtra));
            this.customMsgPushSetting = new MsgPushSetting(this.mEventIds, true, new SmartPeriodSetting("CUSTOM", byteExtra, new SmartTimeSetting(intExtra, intExtra2)));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.rb_always) {
            this.mPeriodType = "ALWAYS";
            lh().f29714c.setVisibility(8);
            sh(jh());
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.rb_only_day) || (numValueOf != null && numValueOf.intValue() == R.id.tv_only_day)) {
            lh().f29718g.setChecked(true);
            lh().f29714c.setVisibility(8);
            sh(kh(this.mEventIds, true, "CUSTOM", (byte) 127, 480, 1200));
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.rb_only_night) || (numValueOf != null && numValueOf.intValue() == R.id.tv_only_night)) {
            lh().f29719i.setChecked(true);
            lh().f29714c.setVisibility(8);
            sh(kh(this.mEventIds, true, "CUSTOM", (byte) 127, 1200, 480));
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.rb_custom) {
            if (numValueOf != null && numValueOf.intValue() == R.id.item_custom_time) {
                Intent intent = new Intent(this, (Class<?>) SensorNotificationsCustomTimeActivity.class);
                intent.putExtra("device_id_md5", this.mDeviceIdMD5);
                intent.putExtra("event_ids", this.mEventIds);
                intent.putExtra("start_time", this.mStartTime);
                intent.putExtra("end_time", this.mEndTime);
                intent.putExtra("days_of_week", this.mDaysOfWeek);
                startActivityForResult(intent, 1);
                return;
            }
            return;
        }
        this.mStartTime = 540;
        this.mEndTime = 1080;
        this.mDaysOfWeek = (byte) 62;
        MsgPushSetting msgPushSetting = this.customMsgPushSetting;
        if (msgPushSetting != null) {
            this.mStartTime = msgPushSetting.getEffectivePeriod().getCustomTime().getStartTime();
            this.mEndTime = msgPushSetting.getEffectivePeriod().getCustomTime().getEndTime();
            this.mDaysOfWeek = msgPushSetting.getEffectivePeriod().getDaysOfWeek();
        }
        ItemSettingLayout itemSettingLayout = lh().f29714c;
        kotlin.jvm.internal.j.g(itemSettingLayout, "mBinding.itemCustomTime");
        vh(itemSettingLayout, Integer.valueOf(this.mStartTime), Integer.valueOf(this.mEndTime), Byte.valueOf(this.mDaysOfWeek));
        lh().f29714c.setVisibility(0);
        this.mPeriodType = "CUSTOM";
        sh(jh());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        subscribeToViewModel();
    }

    public final void subscribeToViewModel() {
        SingleLiveEvent<Integer> singleLiveEventS = mh().s();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.SensorNotificationsKasaStyleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null) {
                    SensorNotificationsKasaStyleActivity sensorNotificationsKasaStyleActivity = SensorNotificationsKasaStyleActivity.this;
                    num.intValue();
                    if (num.intValue() == 0) {
                        com.tplink.libbaseui.base.utils.f0.j();
                        uo.x.x(sensorNotificationsKasaStyleActivity.getMDeviceIdMD5(), sensorNotificationsKasaStyleActivity.mh().t().getValue());
                    } else if (num.intValue() == -1) {
                        com.tplink.libbaseui.base.utils.f0.A(sensorNotificationsKasaStyleActivity, R.string.operation_failed_try_again);
                        sensorNotificationsKasaStyleActivity.rh();
                        sensorNotificationsKasaStyleActivity.nh();
                    }
                }
            }
        };
        singleLiveEventS.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorNotificationsKasaStyleActivity.wh(lVar, obj);
            }
        });
    }

    public final void th(boolean z11) {
        int i11 = z11 ? 0 : 8;
        ActivitySensorNotificationsKasaStyleBinding activitySensorNotificationsKasaStyleBindingLh = lh();
        activitySensorNotificationsKasaStyleBindingLh.f29721o.setChecked(z11);
        activitySensorNotificationsKasaStyleBindingLh.f29727w.setVisibility(i11);
        activitySensorNotificationsKasaStyleBindingLh.f29720k.setVisibility(i11);
        activitySensorNotificationsKasaStyleBindingLh.f29714c.setVisibility((z11 && activitySensorNotificationsKasaStyleBindingLh.f29717f.isChecked()) ? 0 : 8);
        boolean zB = w10.c.b();
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.mDeviceIdMD5);
        String deviceId = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceId() : null;
        SubscribeItemBean subscribeItemBeanY = deviceId != null ? ((TCMessagePushRepository) s7.b.a(u10.a.g(), TCMessagePushRepository.class)).y(deviceId) : null;
        Boolean boolValueOf = subscribeItemBeanY != null ? Boolean.valueOf(subscribeItemBeanY.isSubscribeCameraMotion()) : null;
        if (!z11 || (zB && !(zB && kotlin.jvm.internal.j.c(boolValueOf, Boolean.FALSE)))) {
            activitySensorNotificationsKasaStyleBindingLh.f29713b.getRoot().setVisibility(8);
        } else {
            activitySensorNotificationsKasaStyleBindingLh.f29713b.getRoot().setVisibility(0);
        }
    }

    public final void uh(ActivitySensorNotificationsKasaStyleBinding activitySensorNotificationsKasaStyleBinding) {
        kotlin.jvm.internal.j.h(activitySensorNotificationsKasaStyleBinding, "<set-?>");
        this.mBinding = activitySensorNotificationsKasaStyleBinding;
    }

    public final void vh(ItemSettingLayout view, Integer startTime, Integer endTime, Byte daysOfWeek) {
        String str;
        kotlin.jvm.internal.j.h(view, "view");
        String strA = com.tplink.libbaseui.base.utils.y.a(view.getContext(), startTime != null ? startTime.intValue() : 540);
        String strA2 = com.tplink.libbaseui.base.utils.y.a(view.getContext(), endTime != null ? endTime.intValue() : 1080);
        boolean z11 = (endTime != null ? endTime.intValue() : 1080) <= (startTime != null ? startTime.intValue() : 540);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strA);
        sb2.append(" - ");
        sb2.append(strA2);
        sb2.append(' ');
        if (z11) {
            str = '(' + getString(R.string.next_day) + ')';
        } else {
            str = "";
        }
        sb2.append(str);
        view.setItemTitleHint(sb2.toString());
        view.setItemInfo(com.tplink.iot.Utils.u0.a(view.getContext(), daysOfWeek != null ? daysOfWeek.byteValue() : (byte) 62));
    }
}
