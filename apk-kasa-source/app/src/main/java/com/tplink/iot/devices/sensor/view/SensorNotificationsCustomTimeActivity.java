package com.tplink.iot.devices.sensor.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iab.SingleLiveEvent;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.cloud.bean.thing.common.MsgPushSetting;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devices.sensor.viewmodel.SensorNotificationsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.TimeScrollPickerDialog;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorNotificationsCustomTimeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\bg\u0010hJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0012\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J\u0006\u0010\u001e\u001a\u00020\u0004R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010!R\"\u0010*\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00101\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00107\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\"\u0010;\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010!\u001a\u0004\b9\u0010'\"\u0004\b:\u0010)R\"\u0010B\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010F\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010Z\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR\"\u0010^\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010S\"\u0004\b]\u0010UR\"\u0010f\u001a\u00020_8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010e¨\u0006i"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorNotificationsCustomTimeActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/libbaseui/base/widget/TimeScrollPickerDialog$a;", "Lpf0/j;", "subscribeToViewModel", "", FirebaseAnalytics.Param.INDEX, "ih", "Lcom/tplink/iot/cloud/bean/thing/common/MsgPushSetting;", "gh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "initView", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/libbaseui/base/widget/TimeScrollPickerDialog;", "view", "minutesOfDay", "x7", "hh", "", "a", "Ljava/lang/String;", "TAG_START_TIME", "b", "TAG_END_TIME", "c", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "d", "Landroid/view/MenuItem;", "getItemSave", "()Landroid/view/MenuItem;", "setItemSave", "(Landroid/view/MenuItem;)V", "itemSave", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorNotificationsViewModel;", "e", "Lpf0/f;", "lh", "()Lcom/tplink/iot/devices/sensor/viewmodel/SensorNotificationsViewModel;", "mViewModel", "f", "getMEventIds", "setMEventIds", "mEventIds", "g", "I", "kh", "()I", "setMStartTime", "(I)V", "mStartTime", "i", "jh", "setMEndTime", "mEndTime", "", "k", "B", "getMDaysOfWeek", "()B", "setMDaysOfWeek", "(B)V", "mDaysOfWeek", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "oh", "()Landroid/widget/TextView;", "th", "(Landroid/widget/TextView;)V", "tvStartTime", "p", "mh", "rh", "tvEndTime", "q", "nh", "sh", "tvNextDay", "Lcom/tplink/libbaseui/base/widget/WeekdayPickerView;", "r", "Lcom/tplink/libbaseui/base/widget/WeekdayPickerView;", "ph", "()Lcom/tplink/libbaseui/base/widget/WeekdayPickerView;", "uh", "(Lcom/tplink/libbaseui/base/widget/WeekdayPickerView;)V", "weekDayPicker", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorNotificationsCustomTimeActivity extends BaseActivity implements View.OnClickListener, TimeScrollPickerDialog.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MenuItem itemSave;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mStartTime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mEndTime;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private byte mDaysOfWeek;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public TextView tvStartTime;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public TextView tvEndTime;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public TextView tvNextDay;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public WeekdayPickerView weekDayPicker;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f40943s = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String TAG_START_TIME = "tag_start_time";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String TAG_END_TIME = "tag_end_time";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SensorNotificationsViewModel>() { // from class: com.tplink.iot.devices.sensor.view.SensorNotificationsCustomTimeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SensorNotificationsViewModel invoke() {
            SensorNotificationsCustomTimeActivity sensorNotificationsCustomTimeActivity = this.this$0;
            SensorNotificationsCustomTimeActivity sensorNotificationsCustomTimeActivity2 = this.this$0;
            return (SensorNotificationsViewModel) new ViewModelProvider(sensorNotificationsCustomTimeActivity, new IoTViewModelFactory(sensorNotificationsCustomTimeActivity2, sensorNotificationsCustomTimeActivity2.getMDeviceIdMD5())).get(SensorNotificationsViewModel.class);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mEventIds = "motion";

    private final MsgPushSetting gh() {
        return new MsgPushSetting(this.mEventIds, true, new SmartPeriodSetting("CUSTOM", this.mDaysOfWeek, new SmartTimeSetting(this.mStartTime, this.mEndTime)));
    }

    private final void ih(int i11) {
        List listL = kotlin.collections.r.l(1, 2, 4, 8, 16, 32, 64);
        WeekdayPickerView weekdayPickerViewPh = ph();
        if (weekdayPickerViewPh.getWeekDay() != 0) {
            this.mDaysOfWeek = (byte) ph().getWeekDay();
        } else {
            weekdayPickerViewPh.setWeekDay(((Number) listL.get(i11)).intValue());
            Toast.makeText(this, getString(R.string.smart_effect_time_tip), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(SensorNotificationsCustomTimeActivity this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ih(i11);
    }

    private final void subscribeToViewModel() {
        SingleLiveEvent<Integer> singleLiveEventS = lh().s();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorNotificationsCustomTimeActivity.subscribeToViewModel.1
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
                    SensorNotificationsCustomTimeActivity sensorNotificationsCustomTimeActivity = SensorNotificationsCustomTimeActivity.this;
                    num.intValue();
                    if (num.intValue() != 0) {
                        if (num.intValue() == -1) {
                            com.tplink.libbaseui.base.utils.f0.A(sensorNotificationsCustomTimeActivity, R.string.operation_failed_try_again);
                            return;
                        }
                        return;
                    }
                    com.tplink.libbaseui.base.utils.f0.j();
                    Intent intent = new Intent();
                    intent.putExtra("start_time", sensorNotificationsCustomTimeActivity.getMStartTime());
                    intent.putExtra("end_time", sensorNotificationsCustomTimeActivity.getMEndTime());
                    intent.putExtra("days_of_week", (byte) sensorNotificationsCustomTimeActivity.ph().getWeekDay());
                    sensorNotificationsCustomTimeActivity.setResult(-1, intent);
                    sensorNotificationsCustomTimeActivity.finish();
                }
            }
        };
        singleLiveEventS.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.g1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorNotificationsCustomTimeActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    public final void hh() {
        nh().setVisibility(this.mStartTime >= this.mEndTime ? 0 : 8);
    }

    public final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("event_ids") : null;
        if (stringExtra2 == null) {
            stringExtra2 = "motion";
        }
        this.mEventIds = stringExtra2;
        Intent intent3 = getIntent();
        this.mStartTime = intent3 != null ? intent3.getIntExtra("start_time", 540) : 540;
        Intent intent4 = getIntent();
        this.mEndTime = intent4 != null ? intent4.getIntExtra("end_time", 1080) : 1080;
        Intent intent5 = getIntent();
        this.mDaysOfWeek = intent5 != null ? intent5.getByteExtra("days_of_week", (byte) 62) : (byte) 62;
    }

    public final void initView() {
        setContentView(R.layout.activity_msg_push_custom_time);
        setToolbarTitle(R.string.custom_time);
        findViewById(R.id.save_btn).setVisibility(8);
        View viewFindViewById = findViewById(R.id.start_time);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.start_time)");
        th((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.end_time);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.end_time)");
        rh((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.item_schedule_next_day_tv);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.item_schedule_next_day_tv)");
        sh((TextView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.weekday_picker_view);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.weekday_picker_view)");
        uh((WeekdayPickerView) viewFindViewById4);
        oh().setOnClickListener(this);
        mh().setOnClickListener(this);
        nh().setOnClickListener(this);
        oh().setText(com.tplink.libbaseui.base.utils.y.a(this, this.mStartTime));
        mh().setText(com.tplink.libbaseui.base.utils.y.a(this, this.mEndTime));
        ph().setWeekDay(this.mDaysOfWeek);
        ph().setOnWeekPickClick(new WeekdayPickerView.a() { // from class: com.tplink.iot.devices.sensor.view.h1
            @Override // com.tplink.libbaseui.base.widget.WeekdayPickerView.a
            public final void a(int i11) {
                SensorNotificationsCustomTimeActivity.qh(this.f40992a, i11);
            }
        });
        hh();
    }

    /* JADX INFO: renamed from: jh, reason: from getter */
    public final int getMEndTime() {
        return this.mEndTime;
    }

    /* JADX INFO: renamed from: kh, reason: from getter */
    public final int getMStartTime() {
        return this.mStartTime;
    }

    public final SensorNotificationsViewModel lh() {
        return (SensorNotificationsViewModel) this.mViewModel.getValue();
    }

    public final TextView mh() {
        TextView textView = this.tvEndTime;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvEndTime");
        return null;
    }

    public final TextView nh() {
        TextView textView = this.tvNextDay;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvNextDay");
        return null;
    }

    public final TextView oh() {
        TextView textView = this.tvStartTime;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvStartTime");
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.start_time) {
            com.tplink.libbaseui.base.utils.x.a(getSupportFragmentManager(), this.mStartTime, false, false, this.mEndTime, this, this.TAG_START_TIME);
            return;
        }
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.end_time) && (numValueOf == null || numValueOf.intValue() != R.id.item_schedule_next_day_tv)) {
            z11 = false;
        }
        if (z11) {
            com.tplink.libbaseui.base.utils.x.a(getSupportFragmentManager(), this.mEndTime, false, true, this.mStartTime, this, this.TAG_END_TIME);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        subscribeToViewModel();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.itemSave = menu != null ? menu.findItem(R.id.common_save) : null;
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            if (lh().p()) {
                FirmwareErrorStatusUtils.e(this, lh().getBaseALIoTDevice(), null, null, 12, null);
            } else {
                com.tplink.libbaseui.base.utils.f0.w(this);
                lh().u(true, gh());
            }
        }
        return super.onOptionsItemSelected(item);
    }

    public final WeekdayPickerView ph() {
        WeekdayPickerView weekdayPickerView = this.weekDayPicker;
        if (weekdayPickerView != null) {
            return weekdayPickerView;
        }
        kotlin.jvm.internal.j.y("weekDayPicker");
        return null;
    }

    public final void rh(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvEndTime = textView;
    }

    public final void sh(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvNextDay = textView;
    }

    public final void th(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvStartTime = textView;
    }

    public final void uh(WeekdayPickerView weekdayPickerView) {
        kotlin.jvm.internal.j.h(weekdayPickerView, "<set-?>");
        this.weekDayPicker = weekdayPickerView;
    }

    @Override // com.tplink.libbaseui.base.widget.TimeScrollPickerDialog.a
    public void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11) {
        if (timeScrollPickerDialog != null) {
            if (kotlin.jvm.internal.j.c(this.TAG_START_TIME, timeScrollPickerDialog.getTag())) {
                this.mStartTime = i11;
                oh().setText(com.tplink.libbaseui.base.utils.y.a(this, this.mStartTime));
            } else if (kotlin.jvm.internal.j.c(this.TAG_END_TIME, timeScrollPickerDialog.getTag())) {
                this.mEndTime = i11;
                mh().setText(com.tplink.libbaseui.base.utils.y.a(this, this.mEndTime));
            }
            hh();
        }
    }
}
