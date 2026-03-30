package com.tplink.iot.robot.setting.view.schedule;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotScheduleAlarmBinding;
import com.tplink.iot.robot.setting.adapter.RobotSingleChoiceAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.base.RobotSettingsBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotScheduleAlarmActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00013B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J'\u0010\f\u001a\u0004\u0018\u00010\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\b\u0010\u0010\u001a\u00020\u0004H\u0014J\b\u0010\u0011\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u001a\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010 \u001a\n \u001d*\u0004\u0018\u00010\b0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R:\u0010'\u001a(\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\b0\b \u001d*\u0014\u0012\u000e\b\u0001\u0012\n \u001d*\u0004\u0018\u00010\b0\b\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.¨\u00064"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleAlarmActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotScheduleAlarmBinding;", "Lcom/tplink/iot/robot/setting/base/RobotSettingsBaseViewModel;", "Lpf0/j;", "th", "uh", "", "", "array", "", "value", "sh", "([Ljava/lang/String;I)Ljava/lang/Integer;", "yh", "initData", "initView", "getLayoutId", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "e", "I", "alarmMin", "kotlin.jvm.PlatformType", "f", "Ljava/lang/String;", "currentItem", "", "g", "Ljava/util/List;", "itemList", "i", "[Ljava/lang/String;", "timePickList", "", "k", "Ljava/util/Map;", "map", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter;", "o", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter;", "robotSingleChoiceAdapter", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleAlarmActivity extends RobotBaseSettingsActivity<ActivityRobotScheduleAlarmBinding, RobotSettingsBaseViewModel> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f48267r = com.tplink.libbaseui.base.utils.q.b(R.string.robot_schedule_alarm_none);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int alarmMin;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String currentItem;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<String> itemList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String[] timePickList;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Map<Integer, String> map;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private RobotSingleChoiceAdapter robotSingleChoiceAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f48274p = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.schedule.RobotScheduleAlarmActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotScheduleAlarmActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleAlarmActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "", "alarmMin", "Lpf0/j;", "a", "kotlin.jvm.PlatformType", "ITEM_NONE", "Ljava/lang/String;", "KEY_ALARM_MIN", "REQUEST_CODE", "I", "RESULT_CODE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotScheduleAlarmActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("key_alarm_min", i11);
            context.startActivityForResult(intent, 52515);
        }

        private Companion() {
        }
    }

    public RobotScheduleAlarmActivity() {
        super(RobotSettingsBaseViewModel.class);
        this.currentItem = f48267r;
        this.itemList = new ArrayList();
        this.timePickList = com.tplink.libbaseui.base.widget.v.i(60, 5);
        this.map = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer sh(String[] array, int value) {
        int length = array.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (kotlin.jvm.internal.j.c(array[i11], String.valueOf(value))) {
                return Integer.valueOf(i11);
            }
        }
        return null;
    }

    private final void th() {
        RecyclerView recyclerView = eh().f29386e;
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        RobotSingleChoiceAdapter robotSingleChoiceAdapter = new RobotSingleChoiceAdapter(this.itemList, this.currentItem, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleAlarmActivity$initAdapter$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                RobotScheduleAlarmActivity robotScheduleAlarmActivity = this.this$0;
                robotScheduleAlarmActivity.currentItem = (String) robotScheduleAlarmActivity.itemList.get(i11);
                if (i11 != this.this$0.itemList.size() - 1) {
                    if (i11 == 0) {
                        this.this$0.alarmMin = 10;
                    } else if (i11 == 1) {
                        this.this$0.alarmMin = 30;
                    } else if (i11 == 2) {
                        this.this$0.alarmMin = 60;
                    }
                    this.this$0.eh().f29384c.setVisibility(8);
                } else if (this.this$0.eh().f29384c.getVisibility() == 8) {
                    RobotScheduleAlarmActivity robotScheduleAlarmActivity2 = this.this$0;
                    String[] timePickList = robotScheduleAlarmActivity2.timePickList;
                    kotlin.jvm.internal.j.g(timePickList, "timePickList");
                    Integer numSh = robotScheduleAlarmActivity2.sh(timePickList, this.this$0.alarmMin);
                    int iIntValue = numSh != null ? numSh.intValue() : 2;
                    this.this$0.eh().f29389i.Y(iIntValue);
                    this.this$0.eh().f29389i.setValue(iIntValue);
                    this.this$0.eh().f29384c.setVisibility(0);
                }
                this.this$0.eh().f29382a.setVisibility(8);
            }
        });
        this.robotSingleChoiceAdapter = robotSingleChoiceAdapter;
        recyclerView.setAdapter(robotSingleChoiceAdapter);
    }

    private final void uh() {
        NumberPickerView numberPickerView = eh().f29389i;
        numberPickerView.S(this.timePickList);
        numberPickerView.setWrapSelectorWheel(false);
        String[] timePickList = this.timePickList;
        kotlin.jvm.internal.j.g(timePickList, "timePickList");
        Integer numSh = sh(timePickList, this.alarmMin);
        numberPickerView.Y(numSh != null ? numSh.intValue() : 2);
        numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.robot.setting.view.schedule.b
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                RobotScheduleAlarmActivity.vh(this.f48316a, numberPickerView2, i11, i12);
            }
        });
        numberPickerView.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: com.tplink.iot.robot.setting.view.schedule.c
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView2, int i11, int i12) {
                RobotScheduleAlarmActivity.wh(this.f48318a, numberPickerView2, i11, i12);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(RobotScheduleAlarmActivity this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = this$0.timePickList[i12];
        kotlin.jvm.internal.j.g(str, "timePickList[newValIndex]");
        this$0.alarmMin = Integer.parseInt(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(RobotScheduleAlarmActivity this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = this$0.timePickList[i12];
        kotlin.jvm.internal.j.g(str, "timePickList[newValIndex]");
        this$0.alarmMin = Integer.parseInt(str);
        h0.a(this$0, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(RobotScheduleAlarmActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.eh().f29382a.setVisibility(0);
        this$0.eh().f29384c.setVisibility(8);
        RobotSingleChoiceAdapter robotSingleChoiceAdapter = this$0.robotSingleChoiceAdapter;
        if (robotSingleChoiceAdapter == null) {
            kotlin.jvm.internal.j.y("robotSingleChoiceAdapter");
            robotSingleChoiceAdapter = null;
        }
        robotSingleChoiceAdapter.u();
        this$0.currentItem = f48267r;
        this$0.alarmMin = 0;
    }

    private final void yh() {
        Intent intent = new Intent();
        intent.putExtra("key_alarm_min", this.alarmMin);
        setResult(52516, intent);
        finish();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_schedule_alarm;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        List<String> list = this.itemList;
        String[] stringArray = getResources().getStringArray(R.array.robot_schedule_alarm_levels);
        kotlin.jvm.internal.j.g(stringArray, "resources.getStringArray…ot_schedule_alarm_levels)");
        kotlin.collections.w.y(list, stringArray);
        Map<Integer, String> map = this.map;
        String ITEM_NONE = f48267r;
        kotlin.jvm.internal.j.g(ITEM_NONE, "ITEM_NONE");
        map.put(0, ITEM_NONE);
        this.map.put(10, this.itemList.get(0));
        this.map.put(30, this.itemList.get(1));
        this.map.put(60, this.itemList.get(2));
        Intent intent = getIntent();
        int intExtra = intent != null ? intent.getIntExtra("key_alarm_min", 0) : 0;
        this.alarmMin = intExtra;
        String str = this.map.get(Integer.valueOf(intExtra));
        if (str == null) {
            str = this.itemList.get(3);
        }
        this.currentItem = str;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        uh();
        th();
        eh().f29383b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.schedule.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotScheduleAlarmActivity.xh(this.f48313a, view);
            }
        });
        TextView textView = eh().f29387f;
        String str = f48267r;
        textView.setText(str);
        eh().f29382a.setVisibility(kotlin.jvm.internal.j.c(this.currentItem, str) ? 0 : 8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        yh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        yh();
        return true;
    }
}
