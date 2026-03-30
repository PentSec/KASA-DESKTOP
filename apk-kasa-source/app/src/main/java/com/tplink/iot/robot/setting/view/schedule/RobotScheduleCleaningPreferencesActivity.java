package com.tplink.iot.robot.setting.view.schedule;

import android.app.Activity;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotScheduleCleaningPreferencesBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.robot.widget.RobotScheduleCleanSettingView;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanAttr;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotScheduleCleaningPreferencesActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0006\u0010\u0013\u001a\u00020\u0004R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015¨\u0006#"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleCleaningPreferencesActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotScheduleCleaningPreferencesBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "Lpf0/j;", "vh", "", "getLayoutId", "initData", "initView", "subscribeToViewModel", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "wh", "e", "Z", "rightVisible", "f", "rightEnabled", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "g", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "cleanAttr", "i", "isCreate", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleCleaningPreferencesActivity extends RobotBaseSettingsActivity<ActivityRobotScheduleCleaningPreferencesBinding, RobotScheduleViewModel> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean rightVisible;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean rightEnabled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private CleanAttr cleanAttr;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isCreate;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f48280k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.schedule.RobotScheduleCleaningPreferencesActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotScheduleCleaningPreferencesActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleCleaningPreferencesActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "clearAttr", "", "isCreate", "Lpf0/j;", "a", "KEY_CLEAN_ATTR", "Ljava/lang/String;", "MODE_CREATE", "", "REQUEST_CODE", "I", "RESULT_CODE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5, CleanAttr cleanAttr, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotScheduleCleaningPreferencesActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("key_clean_attr", cleanAttr);
            intent.putExtra("key_mode_create", z11);
            context.startActivityForResult(intent, 52517);
        }

        private Companion() {
        }
    }

    public RobotScheduleCleaningPreferencesActivity() {
        super(RobotScheduleViewModel.class);
        this.isCreate = true;
    }

    public static final /* synthetic */ ActivityRobotScheduleCleaningPreferencesBinding mh(RobotScheduleCleaningPreferencesActivity robotScheduleCleaningPreferencesActivity) {
        return robotScheduleCleaningPreferencesActivity.eh();
    }

    public static final /* synthetic */ RobotScheduleViewModel qh(RobotScheduleCleaningPreferencesActivity robotScheduleCleaningPreferencesActivity) {
        return robotScheduleCleaningPreferencesActivity.gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(RobotScheduleCleaningPreferencesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh();
        this$0.finish();
    }

    private final void vh() {
        if (!this.rightVisible) {
            wh();
            finish();
            return;
        }
        CleanAttr cleanAttr = eh().f29408c.getCleanAttr();
        if (this.isCreate || kotlin.jvm.internal.j.c(cleanAttr, this.cleanAttr)) {
            finish();
        } else {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleCleaningPreferencesActivity$setBack$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.finish();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_schedule_cleaning_preferences;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        Intent intent = getIntent();
        CleanAttr cleanAttr = intent != null ? (CleanAttr) intent.getParcelableExtra("key_clean_attr") : null;
        this.cleanAttr = cleanAttr;
        if (cleanAttr == null) {
            this.cleanAttr = new CleanAttr(0, 0, 0, 0, null, null, null, null, null, null, 1023, null);
        }
        Intent intent2 = getIntent();
        this.isCreate = intent2 != null ? intent2.getBooleanExtra("key_mode_create", true) : true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f29408c.setSaveListener(new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleCleaningPreferencesActivity$initView$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(boolean z11) {
                this.this$0.rightEnabled = z11;
                RobotScheduleCleaningPreferencesActivity.mh(this.this$0).f29406a.setRightEnabled(z11);
            }
        });
        eh().f29406a.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.schedule.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotScheduleCleaningPreferencesActivity.uh(this.f48319a, view);
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        vh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        vh();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<List<cu.e>> liveDataU1 = gh().U1();
        final yf0.l<List<? extends cu.e>, pf0.j> lVar = new yf0.l<List<? extends cu.e>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleCleaningPreferencesActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends cu.e> list) {
                invoke2((List<cu.e>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<cu.e> list) {
                RobotScheduleCleanSettingView robotScheduleCleanSettingView = RobotScheduleCleaningPreferencesActivity.mh(RobotScheduleCleaningPreferencesActivity.this).f29408c;
                kotlin.jvm.internal.j.f(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.tplink.iot.robot.detail.model.RobotMapShortcutBean>");
                robotScheduleCleanSettingView.setRobotMapShortCuts(kotlin.jvm.internal.q.c(list));
            }
        };
        liveDataU1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleCleaningPreferencesActivity.xh(lVar, obj);
            }
        });
        LiveData<RobotComponent> liveDataA0 = gh().A0();
        final yf0.l<RobotComponent, pf0.j> lVar2 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleCleaningPreferencesActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent) {
                RobotScheduleCleaningPreferencesActivity.this.rightVisible = robotComponent.isSupportMapManagement();
                RobotScheduleCleaningPreferencesActivity.mh(RobotScheduleCleaningPreferencesActivity.this).f29406a.setRightVisible(RobotScheduleCleaningPreferencesActivity.this.rightVisible);
                RobotScheduleCleaningPreferencesActivity.mh(RobotScheduleCleaningPreferencesActivity.this).f29408c.setRobotSupportMop(robotComponent.isSupportMopMode());
                CleanAttr cleanAttr = RobotScheduleCleaningPreferencesActivity.this.cleanAttr;
                if (cleanAttr != null) {
                    RobotScheduleCleaningPreferencesActivity robotScheduleCleaningPreferencesActivity = RobotScheduleCleaningPreferencesActivity.this;
                    RobotScheduleCleaningPreferencesActivity.mh(robotScheduleCleaningPreferencesActivity).f29408c.setData(cleanAttr, robotScheduleCleaningPreferencesActivity.getDeviceIdMD5(), robotComponent.isSupportMapManagement());
                    RobotScheduleCleaningPreferencesActivity.mh(robotScheduleCleaningPreferencesActivity).f29408c.setRightSave(robotScheduleCleaningPreferencesActivity.isCreate);
                }
                if (robotComponent.isSupportMapManagement()) {
                    RobotScheduleCleaningPreferencesActivity.qh(RobotScheduleCleaningPreferencesActivity.this).d2();
                    RobotScheduleCleaningPreferencesActivity.qh(RobotScheduleCleaningPreferencesActivity.this).K1();
                    List<CustomCleanRuleInfo> value = RobotScheduleCleaningPreferencesActivity.qh(RobotScheduleCleaningPreferencesActivity.this).N1().getValue();
                    if (value != null) {
                        RobotScheduleCleaningPreferencesActivity.mh(RobotScheduleCleaningPreferencesActivity.this).f29408c.setCustomCleanConfig(value);
                    }
                }
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleCleaningPreferencesActivity.yh(lVar2, obj);
            }
        });
        LiveData<List<CustomCleanRuleInfo>> liveDataN1 = gh().N1();
        final yf0.l<List<? extends CustomCleanRuleInfo>, pf0.j> lVar3 = new yf0.l<List<? extends CustomCleanRuleInfo>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleCleaningPreferencesActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends CustomCleanRuleInfo> list) {
                invoke2((List<CustomCleanRuleInfo>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CustomCleanRuleInfo> it) {
                List<CustomCleanRuleInfo> list = it;
                if (list == null || list.isEmpty()) {
                    return;
                }
                RobotScheduleCleanSettingView robotScheduleCleanSettingView = RobotScheduleCleaningPreferencesActivity.mh(RobotScheduleCleaningPreferencesActivity.this).f29408c;
                kotlin.jvm.internal.j.g(it, "it");
                robotScheduleCleanSettingView.setCustomCleanConfig(it);
            }
        };
        liveDataN1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleCleaningPreferencesActivity.zh(lVar3, obj);
            }
        });
    }

    public final void wh() {
        Intent intent = new Intent();
        intent.putExtra("key_clean_attr", eh().f29408c.getCleanAttr());
        setResult(52518, intent);
    }
}
