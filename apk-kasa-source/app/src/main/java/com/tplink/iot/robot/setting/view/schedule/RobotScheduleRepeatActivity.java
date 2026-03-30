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
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotScheduleRepeatModeBinding;
import com.tplink.iot.robot.setting.adapter.RobotSingleChoiceAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;

/* JADX INFO: compiled from: RobotScheduleRepeatActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 12\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00012B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\"\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u001a\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R'\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001c0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010!R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleRepeatActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotScheduleRepeatModeBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "Lpf0/j;", "oh", "qh", "", "getLayoutId", "initData", "initView", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "e", "I", "daysOfWeek", "", "", "f", "Ljava/util/List;", "itemList", "g", "Ljava/lang/String;", "itemType", "", "i", "Lpf0/f;", "nh", "()Ljava/util/Map;", "map", "k", "daysOfWeekStr", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter;", "o", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter;", "robotRadioListAdapter", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleRepeatActivity extends RobotBaseSettingsActivity<ActivityRobotScheduleRepeatModeBinding, RobotScheduleViewModel> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f48305r = com.tplink.libbaseui.base.utils.q.b(R.string.common_custom);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int daysOfWeek;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<String> itemList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String itemType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f map;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String daysOfWeekStr;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private RobotSingleChoiceAdapter robotRadioListAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f48312p = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.schedule.RobotScheduleRepeatActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotScheduleRepeatActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleRepeatActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "", "daysOfWeek", "Lpf0/j;", "a", "kotlin.jvm.PlatformType", "ITEM_CUSTOM", "Ljava/lang/String;", "KEY_WEEK_DAY", "REQUEST_CODE", "I", "RESULT_CODE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotScheduleRepeatActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("key_week_day", i11);
            context.startActivityForResult(intent, 52409);
        }

        private Companion() {
        }
    }

    public RobotScheduleRepeatActivity() {
        super(RobotScheduleViewModel.class);
        this.itemList = new ArrayList();
        this.itemType = "";
        this.map = kotlin.b.b(new yf0.a<Map<Integer, ? extends String>>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleRepeatActivity$map$2
            {
                super(0);
            }

            @Override // yf0.a
            public final Map<Integer, ? extends String> invoke() {
                return i0.i(pf0.h.a(0, this.this$0.itemList.get(0)), pf0.h.a(Integer.valueOf(BR.liveTagVisible), this.this$0.itemList.get(1)), pf0.h.a(62, this.this$0.itemList.get(2)), pf0.h.a(65, this.this$0.itemList.get(3)));
            }
        });
        this.daysOfWeekStr = "";
    }

    private final Map<Integer, String> nh() {
        return (Map) this.map.getValue();
    }

    private final void oh() {
        RecyclerView recyclerView = eh().f29461e;
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        RobotSingleChoiceAdapter robotSingleChoiceAdapter = new RobotSingleChoiceAdapter(this.itemList, this.itemType, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleRepeatActivity$initAdapter$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                RobotScheduleRepeatActivity robotScheduleRepeatActivity = this.this$0;
                robotScheduleRepeatActivity.itemType = (String) robotScheduleRepeatActivity.itemList.get(i11);
                RobotScheduleRepeatActivity robotScheduleRepeatActivity2 = this.this$0;
                int i12 = 0;
                if (i11 != 0) {
                    if (i11 == 1 || i11 == 2) {
                        i12 = 62;
                    } else if (i11 == 3) {
                        i12 = 65;
                    }
                }
                robotScheduleRepeatActivity2.daysOfWeek = i12;
                this.this$0.eh().f29457a.setVisibility(8);
            }
        });
        this.robotRadioListAdapter = robotSingleChoiceAdapter;
        recyclerView.setAdapter(robotSingleChoiceAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(RobotScheduleRepeatActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RobotSingleChoiceAdapter robotSingleChoiceAdapter = this$0.robotRadioListAdapter;
        if (robotSingleChoiceAdapter == null) {
            kotlin.jvm.internal.j.y("robotRadioListAdapter");
            robotSingleChoiceAdapter = null;
        }
        robotSingleChoiceAdapter.u();
        this$0.eh().f29457a.setVisibility(0);
        String ITEM_CUSTOM = f48305r;
        kotlin.jvm.internal.j.g(ITEM_CUSTOM, "ITEM_CUSTOM");
        this$0.itemType = ITEM_CUSTOM;
        RobotScheduleCustomActivity.INSTANCE.a(this$0, this$0.getDeviceIdMD5(), this$0.daysOfWeek);
    }

    private final void qh() {
        Intent intent = new Intent();
        intent.putExtra("key_week_day", this.daysOfWeek);
        setResult(52410, intent);
        finish();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_schedule_repeat_mode;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        Intent intent = getIntent();
        int intExtra = intent != null ? intent.getIntExtra("key_week_day", this.daysOfWeek) : this.daysOfWeek;
        this.daysOfWeek = intExtra;
        String strC = zz.a.c(this, intExtra);
        kotlin.jvm.internal.j.g(strC, "getWeekDescription(this, daysOfWeek)");
        this.daysOfWeekStr = strC;
        String[] stringArray = getResources().getStringArray(R.array.robot_schedule_repeat_levels);
        kotlin.jvm.internal.j.g(stringArray, "resources.getStringArray…t_schedule_repeat_levels)");
        kotlin.collections.w.y(this.itemList, stringArray);
        this.itemType = this.itemList.get(0);
        this.daysOfWeekStr = this.itemList.get(0);
        String ITEM_CUSTOM = nh().get(Integer.valueOf(this.daysOfWeek));
        if (ITEM_CUSTOM == null) {
            ITEM_CUSTOM = f48305r;
            kotlin.jvm.internal.j.g(ITEM_CUSTOM, "ITEM_CUSTOM");
        }
        this.itemType = ITEM_CUSTOM;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        oh();
        TextView textView = eh().f29463g;
        String str = f48305r;
        textView.setText(str);
        if (kotlin.jvm.internal.j.c(this.itemType, str)) {
            eh().f29457a.setVisibility(0);
            eh().f29462f.setText(this.daysOfWeekStr);
        }
        eh().f29458b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.schedule.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotScheduleRepeatActivity.ph(this.f48317a, view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 52420 && i12 == 52419) {
            int intExtra = intent != null ? intent.getIntExtra("key_week_day", 0) : 0;
            this.daysOfWeek = intExtra;
            String strC = zz.a.c(this, intExtra);
            kotlin.jvm.internal.j.g(strC, "getWeekDescription(this, daysOfWeek)");
            this.daysOfWeekStr = strC;
            eh().f29462f.setText(this.daysOfWeekStr);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        qh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        qh();
        return true;
    }
}
