package com.tplink.iot.robot.setting.view.schedule;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.databinding.ActivityRobotScheduleBinding;
import com.tplink.iot.robot.setting.adapter.RobotScheduleAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.view.schedule.RobotScheduleDetailActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.iot.robot.widget.RobotAboutScheduleBottomFragment;
import com.tplink.iot.widget.ToolBar;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotScheduleListActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleListActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotScheduleBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "Lpf0/j;", "vh", "wh", "", "getLayoutId", "initView", "loadData", "subscribeToViewModel", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "e", "Ljava/util/List;", "schedules", "Lcom/tplink/iot/robot/setting/adapter/RobotScheduleAdapter;", "f", "Lcom/tplink/iot/robot/setting/adapter/RobotScheduleAdapter;", "scheduleAdapter", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleListActivity extends RobotBaseSettingsActivity<ActivityRobotScheduleBinding, RobotScheduleViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<ScheduleRule> schedules;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private RobotScheduleAdapter scheduleAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f48302g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotScheduleListActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/schedule/RobotScheduleListActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotScheduleListActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotScheduleListActivity() {
        super(RobotScheduleViewModel.class);
        this.schedules = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityRobotScheduleBinding qh(RobotScheduleListActivity robotScheduleListActivity) {
        return robotScheduleListActivity.eh();
    }

    public static final /* synthetic */ RobotScheduleViewModel uh(RobotScheduleListActivity robotScheduleListActivity) {
        return robotScheduleListActivity.gh();
    }

    private final void vh() {
        RobotScheduleAdapter robotScheduleAdapter = this.scheduleAdapter;
        if (robotScheduleAdapter == null) {
            kotlin.jvm.internal.j.y("scheduleAdapter");
            robotScheduleAdapter = null;
        }
        if (robotScheduleAdapter.getItemCount() >= gh().X1()) {
            f0.I(this, getResources().getString(R.string.smart_action_add_limit_tip, Integer.valueOf(gh().X1())));
        } else {
            RobotScheduleDetailActivity.Companion.b(RobotScheduleDetailActivity.INSTANCE, this, getDeviceIdMD5(), null, 4, null);
        }
    }

    private final void wh() {
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        RecyclerView recyclerView = eh().f29399f;
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        RobotScheduleAdapter robotScheduleAdapter = new RobotScheduleAdapter(this, null, gh(), 2, null);
        this.scheduleAdapter = robotScheduleAdapter;
        robotScheduleAdapter.w(new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity$initAdapter$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                RobotScheduleDetailActivity.Companion companion = RobotScheduleDetailActivity.INSTANCE;
                RobotScheduleListActivity robotScheduleListActivity = this.this$0;
                companion.a(robotScheduleListActivity, robotScheduleListActivity.getDeviceIdMD5(), (ScheduleRule) this.this$0.schedules.get(i11));
            }
        });
        RobotScheduleAdapter robotScheduleAdapter2 = this.scheduleAdapter;
        RobotScheduleAdapter robotScheduleAdapter3 = null;
        if (robotScheduleAdapter2 == null) {
            kotlin.jvm.internal.j.y("scheduleAdapter");
            robotScheduleAdapter2 = null;
        }
        robotScheduleAdapter2.x(new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity$initAdapter$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                ScheduleRule scheduleRule = (ScheduleRule) this.this$0.schedules.get(i11);
                ScheduleRule scheduleRuleCopy = scheduleRule.copy((4095 & 1) != 0 ? scheduleRule.id : null, (4095 & 2) != 0 ? scheduleRule.enable : false, (4095 & 4) != 0 ? scheduleRule.sMin : 0, (4095 & 8) != 0 ? scheduleRule.weekDay : 0, (4095 & 16) != 0 ? scheduleRule.mode : null, (4095 & 32) != 0 ? scheduleRule.alarmMin : 0, (4095 & 64) != 0 ? scheduleRule.cleanAttr : null, (4095 & 128) != 0 ? scheduleRule.year : null, (4095 & 256) != 0 ? scheduleRule.month : null, (4095 & 512) != 0 ? scheduleRule.day : null, (4095 & 1024) != 0 ? scheduleRule.cancel : null, (4095 & 2048) != 0 ? scheduleRule.invalid : null);
                scheduleRuleCopy.setEnable(!scheduleRuleCopy.getEnable());
                RobotScheduleListActivity.uh(this.this$0).E1(scheduleRuleCopy);
                RobotScheduleListActivity.qh(this.this$0).f29398e.b();
            }
        });
        RobotScheduleAdapter robotScheduleAdapter4 = this.scheduleAdapter;
        if (robotScheduleAdapter4 == null) {
            kotlin.jvm.internal.j.y("scheduleAdapter");
            robotScheduleAdapter4 = null;
        }
        robotScheduleAdapter4.y(new RobotScheduleListActivity$initAdapter$1$3(this));
        RobotScheduleAdapter robotScheduleAdapter5 = this.scheduleAdapter;
        if (robotScheduleAdapter5 == null) {
            kotlin.jvm.internal.j.y("scheduleAdapter");
        } else {
            robotScheduleAdapter3 = robotScheduleAdapter5;
        }
        recyclerView.setAdapter(robotScheduleAdapter3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(RobotScheduleListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(RobotScheduleListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RobotComponent value = this$0.gh().A0().getValue();
        RobotAboutScheduleBottomFragment robotAboutScheduleBottomFragmentA = RobotAboutScheduleBottomFragment.INSTANCE.a(value != null ? value.isSupportMapManagement() : false);
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotAboutScheduleBottomFragmentA.gd(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(RobotScheduleListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.vh();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_schedule;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        wh();
        ToolBar toolBar = eh().f29397d;
        toolBar.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.schedule.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotScheduleListActivity.xh(this.f48334a, view);
            }
        });
        toolBar.setOnQuestionClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.schedule.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotScheduleListActivity.yh(this.f48335a, view);
            }
        });
        eh().f29400g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.schedule.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotScheduleListActivity.zh(this.f48336a, view);
            }
        });
        PullToRefreshContainer pullToRefreshContainer = eh().f29396c;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new b());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        gh().f2();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<List<ScheduleRule>> liveDataA2 = gh().a2();
        final yf0.l<List<? extends ScheduleRule>, pf0.j> lVar = new yf0.l<List<? extends ScheduleRule>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ScheduleRule> list) {
                invoke2((List<ScheduleRule>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ScheduleRule> it) {
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29396c.A();
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29398e.a();
                List<ScheduleRule> list = it;
                if (list == null || list.isEmpty()) {
                    RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29399f.setVisibility(8);
                    RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29395b.setVisibility(0);
                    return;
                }
                RobotScheduleListActivity.this.schedules.clear();
                List list2 = RobotScheduleListActivity.this.schedules;
                kotlin.jvm.internal.j.g(it, "it");
                list2.addAll(list);
                RobotScheduleAdapter robotScheduleAdapter = RobotScheduleListActivity.this.scheduleAdapter;
                if (robotScheduleAdapter == null) {
                    kotlin.jvm.internal.j.y("scheduleAdapter");
                    robotScheduleAdapter = null;
                }
                robotScheduleAdapter.z(RobotScheduleListActivity.this.schedules);
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29399f.setVisibility(0);
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29395b.setVisibility(8);
            }
        };
        liveDataA2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleListActivity.Bh(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataP1 = gh().P1();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean result) {
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29396c.A();
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29398e.a();
                if (result == null) {
                    kotlin.jvm.internal.j.g(result, "result");
                    if (!result.booleanValue()) {
                        return;
                    }
                }
                f0.A(RobotScheduleListActivity.this, R.string.general_failed);
            }
        };
        liveDataP1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleListActivity.Ch(lVar2, obj);
            }
        });
        LiveData<Integer> liveDataQ1 = gh().Q1();
        final yf0.l<Integer, pf0.j> lVar3 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity.subscribeToViewModel.3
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
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29396c.A();
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29398e.a();
                if (num != null && num.intValue() == 0) {
                    return;
                }
                if (num != null && num.intValue() == 10000) {
                    f0.F(RobotScheduleListActivity.this, R.string.schedule_event_conflict);
                    return;
                }
                if (num != null && num.intValue() == -1012) {
                    n0.f();
                    return;
                }
                if (num != null && num.intValue() == -1803) {
                    f0.A(RobotScheduleListActivity.this, R.string.schedule_event_conflict);
                } else if (num != null && num.intValue() == -1) {
                    f0.A(RobotScheduleListActivity.this, R.string.common_operation_failed);
                } else {
                    f0.A(RobotScheduleListActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataQ1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleListActivity.Dh(lVar3, obj);
            }
        });
        LiveData<Integer> liveDataV1 = gh().V1();
        final yf0.l<Integer, pf0.j> lVar4 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity.subscribeToViewModel.4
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
                RobotScheduleListActivity.qh(RobotScheduleListActivity.this).f29398e.a();
                if (num != null && num.intValue() == 0) {
                    return;
                }
                if (num != null && num.intValue() == -1012) {
                    n0.f();
                } else if (num != null && num.intValue() == -1) {
                    f0.A(RobotScheduleListActivity.this, R.string.common_operation_failed);
                } else {
                    f0.A(RobotScheduleListActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataV1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleListActivity.Eh(lVar4, obj);
            }
        });
        LiveData<RobotComponent> liveDataA0 = gh().A0();
        final yf0.l<RobotComponent, pf0.j> lVar5 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity.subscribeToViewModel.5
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
                RobotScheduleAdapter robotScheduleAdapter = RobotScheduleListActivity.this.scheduleAdapter;
                if (robotScheduleAdapter == null) {
                    kotlin.jvm.internal.j.y("scheduleAdapter");
                    robotScheduleAdapter = null;
                }
                robotScheduleAdapter.t(robotComponent.isSupportMapManagement());
                if (robotComponent.isSupportMapManagement()) {
                    RobotScheduleListActivity.uh(RobotScheduleListActivity.this).d2();
                }
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.schedule.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotScheduleListActivity.Ah(lVar5, obj);
            }
        });
    }

    /* JADX INFO: compiled from: RobotScheduleListActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/robot/setting/view/schedule/RobotScheduleListActivity$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {
        b() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            RobotScheduleListActivity.uh(RobotScheduleListActivity.this).f2();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
