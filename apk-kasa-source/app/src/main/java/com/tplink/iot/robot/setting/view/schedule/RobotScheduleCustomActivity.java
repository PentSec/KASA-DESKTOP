package com.tplink.iot.robot.setting.view.schedule;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotScheduleCustomBinding;
import com.tplink.iot.robot.setting.adapter.RobotMultipleChoiceAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotScheduleCustomActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\b\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\t\u001a\u00020\u0004H\u0014J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001a\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleCustomActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotScheduleCustomBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "Lpf0/j;", "ih", "", "getLayoutId", "initData", "initView", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "", "e", "Ljava/util/Set;", "selectedPositionSet", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleCustomActivity extends RobotBaseSettingsActivity<ActivityRobotScheduleCustomBinding, RobotScheduleViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Set<Integer> selectedPositionSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f48283f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.schedule.RobotScheduleCustomActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotScheduleCustomActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleCustomActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "", "daysOfWeek", "Lpf0/j;", "a", "KEY_WEEK_DAY", "Ljava/lang/String;", "REQUEST_CODE", "I", "RESULT_CODE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotScheduleCustomActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("key_week_day", i11);
            context.startActivityForResult(intent, 52420);
        }

        private Companion() {
        }
    }

    public RobotScheduleCustomActivity() {
        super(RobotScheduleViewModel.class);
        this.selectedPositionSet = new LinkedHashSet();
    }

    private final void ih() {
        Intent intent = new Intent();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = this.selectedPositionSet.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(Integer.valueOf((7 - ((Number) it.next()).intValue()) - 1));
        }
        intent.putExtra("key_week_day", zz.a.b(linkedHashSet));
        setResult(52419, intent);
        finish();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_schedule_custom;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        Intent intent = getIntent();
        int i11 = 0;
        int[] selectedDays = zz.a.a(intent != null ? intent.getIntExtra("key_week_day", 0) : 0);
        kotlin.jvm.internal.j.g(selectedDays, "selectedDays");
        int length = selectedDays.length;
        int i12 = 0;
        while (i11 < length) {
            int i13 = i12 + 1;
            if (selectedDays[i11] == 1) {
                this.selectedPositionSet.add(Integer.valueOf((7 - i12) - 1));
            }
            i11++;
            i12 = i13;
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        RecyclerView recyclerView = eh().f29415b;
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        ArrayList arrayList = new ArrayList();
        String[] WEEK_DAYS = zz.a.f94034a;
        kotlin.jvm.internal.j.g(WEEK_DAYS, "WEEK_DAYS");
        kotlin.collections.w.y(arrayList, WEEK_DAYS);
        recyclerView.setAdapter(new RobotMultipleChoiceAdapter(arrayList, this.selectedPositionSet, null, 4, null));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        ih();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        ih();
        return true;
    }
}
