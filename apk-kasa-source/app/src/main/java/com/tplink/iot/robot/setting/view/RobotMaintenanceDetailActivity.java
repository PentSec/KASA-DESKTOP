package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.databinding.ActivityRobotMaintenanceDetailBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.model.Maintenance;
import com.tplink.iot.robot.setting.model.a;
import com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel;
import com.tplink.iot.widget.actionsheet.BottomActionSheet;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.sensor.AbstractSensor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotMaintenanceDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0014J\b\u0010\f\u001a\u00020\u0007H\u0014J\b\u0010\r\u001a\u00020\u0007H\u0014J\u0006\u0010\u000e\u001a\u00020\u0007J\b\u0010\u000f\u001a\u00020\u0007H\u0014J\b\u0010\u0010\u001a\u00020\u0007H\u0014R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotMaintenanceDetailActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotMaintenanceDetailBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotMaintenanceViewModel;", "", "hours", "Lkotlin/Function0;", "Lpf0/j;", AbstractSmartDevice.reset, "ph", "getLayoutId", "initData", "initView", "initDataBinding", "nh", "subscribeToViewModel", "loadData", "", "e", "Ljava/lang/String;", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "f", "D", "workTime", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMaintenanceDetailActivity extends RobotBaseSettingsActivity<ActivityRobotMaintenanceDetailBinding, RobotMaintenanceViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private double workTime;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f48082g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotMaintenanceDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotMaintenanceDetailActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotMaintenanceDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "workTime", "Lpf0/j;", "a", "KEY_MAINTENANCE_NAME", "Ljava/lang/String;", "KEY_MAINTENANCE_WORK_TIME", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, String name, double d11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(name, "name");
            Intent intent = new Intent(context, (Class<?>) RobotMaintenanceDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("key_maintenance_name", name);
            intent.putExtra("key_maintenance_work_time", d11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotMaintenanceDetailActivity() {
        super(RobotMaintenanceViewModel.class);
        this.name = "";
        this.workTime = -1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(final RobotMaintenanceDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = this$0.name;
        if (kotlin.jvm.internal.j.c(str, a.e.f47991e.e())) {
            this$0.ph(400, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotMaintenanceDetailActivity$initView$1$1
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
                    this.this$0.gh().w1("roll_brush");
                }
            });
            return;
        }
        if (kotlin.jvm.internal.j.c(str, a.h.f48002e.e())) {
            this$0.ph(200, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotMaintenanceDetailActivity$initView$1$2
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
                    this.this$0.gh().w1("edge_brush");
                }
            });
        } else if (kotlin.jvm.internal.j.c(str, a.d.f47988e.e())) {
            this$0.ph(200, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotMaintenanceDetailActivity$initView$1$3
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
                    this.this$0.gh().w1("filter");
                }
            });
        } else if (kotlin.jvm.internal.j.c(str, a.g.f47997e.e())) {
            this$0.ph(30, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotMaintenanceDetailActivity$initView$1$4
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
                    this.this$0.gh().w1(AbstractSensor.MODULE);
                }
            });
        }
    }

    private final void ph(int i11, final yf0.a<pf0.j> aVar) {
        BottomActionSheet.a aVar2 = new BottomActionSheet.a(this);
        String string = getString(R.string.robot_maintenance_reset_tip, Integer.valueOf(i11));
        kotlin.jvm.internal.j.g(string, "getString(R.string.robot…tenance_reset_tip, hours)");
        BottomActionSheet bottomActionSheetC = aVar2.h(string).a(new fz.a(R.string.panorama_reset_btn_text, R.color.common_iot_main_blue, new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMaintenanceDetailActivity.qh(aVar, view);
            }
        })).d(new fz.a(R.string.common_cancel, R.color.common_iot_main_blue, null)).e(true).c();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomActionSheetC.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.a reset, View view) {
        kotlin.jvm.internal.j.h(reset, "$reset");
        reset.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_maintenance_detail;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        if (getIntent() == null) {
            return;
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("key_maintenance_name") : null;
        if (stringExtra == null) {
            return;
        }
        this.name = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            this.workTime = intent2.getDoubleExtra("key_maintenance_work_time", -1.0d);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().h(gh());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        nh();
        eh().f29246a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMaintenanceDetailActivity.oh(this.f48164a, view);
            }
        });
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        gh().t1();
    }

    public final void nh() {
        String str = this.name;
        a.e eVar = a.e.f47991e;
        if (kotlin.jvm.internal.j.c(str, eVar.e())) {
            ActivityRobotMaintenanceDetailBinding activityRobotMaintenanceDetailBindingEh = eh();
            String str2 = this.name;
            String strD = eVar.d();
            double d11 = 400;
            double d12 = this.workTime;
            activityRobotMaintenanceDetailBindingEh.d(new Maintenance(str2, strD, d11 - d12, d12, ag0.c.a(((d11 - d12) * 100.0d) / d11)));
            ConstraintLayout layoutRemainingDetail = activityRobotMaintenanceDetailBindingEh.f29252g;
            kotlin.jvm.internal.j.g(layoutRemainingDetail, "layoutRemainingDetail");
            layoutRemainingDetail.setVisibility(0);
            LinearLayout layoutState = activityRobotMaintenanceDetailBindingEh.f29254k;
            kotlin.jvm.internal.j.g(layoutState, "layoutState");
            layoutState.setVisibility(8);
            activityRobotMaintenanceDetailBindingEh.e(Integer.valueOf(R.drawable.ic_robot_main_brush_large));
            return;
        }
        a.h hVar = a.h.f48002e;
        if (kotlin.jvm.internal.j.c(str, hVar.e())) {
            ActivityRobotMaintenanceDetailBinding activityRobotMaintenanceDetailBindingEh2 = eh();
            String str3 = this.name;
            String strD2 = hVar.d();
            double d13 = 200;
            double d14 = this.workTime;
            activityRobotMaintenanceDetailBindingEh2.d(new Maintenance(str3, strD2, d13 - d14, d14, ag0.c.a(((d13 - d14) * 100.0d) / d13)));
            ConstraintLayout layoutRemainingDetail2 = activityRobotMaintenanceDetailBindingEh2.f29252g;
            kotlin.jvm.internal.j.g(layoutRemainingDetail2, "layoutRemainingDetail");
            layoutRemainingDetail2.setVisibility(0);
            LinearLayout layoutState2 = activityRobotMaintenanceDetailBindingEh2.f29254k;
            kotlin.jvm.internal.j.g(layoutState2, "layoutState");
            layoutState2.setVisibility(8);
            activityRobotMaintenanceDetailBindingEh2.e(Integer.valueOf(R.drawable.ic_robot_side_brush_large));
            return;
        }
        a.d dVar = a.d.f47988e;
        if (kotlin.jvm.internal.j.c(str, dVar.e())) {
            ActivityRobotMaintenanceDetailBinding activityRobotMaintenanceDetailBindingEh3 = eh();
            String str4 = this.name;
            String strD3 = dVar.d();
            double d15 = 200;
            double d16 = this.workTime;
            activityRobotMaintenanceDetailBindingEh3.d(new Maintenance(str4, strD3, d15 - d16, d16, ag0.c.a(((d15 - d16) * 100.0d) / d15)));
            ConstraintLayout layoutRemainingDetail3 = activityRobotMaintenanceDetailBindingEh3.f29252g;
            kotlin.jvm.internal.j.g(layoutRemainingDetail3, "layoutRemainingDetail");
            layoutRemainingDetail3.setVisibility(0);
            LinearLayout layoutState3 = activityRobotMaintenanceDetailBindingEh3.f29254k;
            kotlin.jvm.internal.j.g(layoutState3, "layoutState");
            layoutState3.setVisibility(8);
            activityRobotMaintenanceDetailBindingEh3.e(Integer.valueOf(R.drawable.ic_robot_filter_large));
            return;
        }
        a.g gVar = a.g.f47997e;
        if (kotlin.jvm.internal.j.c(str, gVar.e())) {
            ActivityRobotMaintenanceDetailBinding activityRobotMaintenanceDetailBindingEh4 = eh();
            activityRobotMaintenanceDetailBindingEh4.d(new Maintenance(this.name, gVar.d(), 0.0d, 0.0d, 0, 28, null));
            ConstraintLayout layoutRemainingDetail4 = activityRobotMaintenanceDetailBindingEh4.f29252g;
            kotlin.jvm.internal.j.g(layoutRemainingDetail4, "layoutRemainingDetail");
            layoutRemainingDetail4.setVisibility(8);
            LinearLayout layoutState4 = activityRobotMaintenanceDetailBindingEh4.f29254k;
            kotlin.jvm.internal.j.g(layoutState4, "layoutState");
            layoutState4.setVisibility(0);
            eh().f(Boolean.valueOf(this.workTime >= 30.0d));
            return;
        }
        a.c cVar = a.c.f47985e;
        if (kotlin.jvm.internal.j.c(str, cVar.e())) {
            ActivityRobotMaintenanceDetailBinding activityRobotMaintenanceDetailBindingEh5 = eh();
            activityRobotMaintenanceDetailBindingEh5.d(new Maintenance(this.name, cVar.d(), 0.0d, 0.0d, 0, 28, null));
            ConstraintLayout layoutRemainingDetail5 = activityRobotMaintenanceDetailBindingEh5.f29252g;
            kotlin.jvm.internal.j.g(layoutRemainingDetail5, "layoutRemainingDetail");
            layoutRemainingDetail5.setVisibility(8);
            LinearLayout layoutState5 = activityRobotMaintenanceDetailBindingEh5.f29254k;
            kotlin.jvm.internal.j.g(layoutState5, "layoutState");
            layoutState5.setVisibility(8);
            FrameLayout layoutReset = activityRobotMaintenanceDetailBindingEh5.f29253i;
            kotlin.jvm.internal.j.g(layoutReset, "layoutReset");
            layoutReset.setVisibility(8);
            activityRobotMaintenanceDetailBindingEh5.e(Integer.valueOf(R.drawable.ic_robot_dust_bag_large));
            return;
        }
        a.f fVar = a.f.f47994e;
        if (kotlin.jvm.internal.j.c(str, fVar.e())) {
            ActivityRobotMaintenanceDetailBinding activityRobotMaintenanceDetailBindingEh6 = eh();
            activityRobotMaintenanceDetailBindingEh6.d(new Maintenance(this.name, fVar.d(), 0.0d, 0.0d, 0, 28, null));
            ConstraintLayout layoutRemainingDetail6 = activityRobotMaintenanceDetailBindingEh6.f29252g;
            kotlin.jvm.internal.j.g(layoutRemainingDetail6, "layoutRemainingDetail");
            layoutRemainingDetail6.setVisibility(8);
            LinearLayout layoutState6 = activityRobotMaintenanceDetailBindingEh6.f29254k;
            kotlin.jvm.internal.j.g(layoutState6, "layoutState");
            layoutState6.setVisibility(8);
            FrameLayout layoutReset2 = activityRobotMaintenanceDetailBindingEh6.f29253i;
            kotlin.jvm.internal.j.g(layoutReset2, "layoutReset");
            layoutReset2.setVisibility(8);
            activityRobotMaintenanceDetailBindingEh6.e(Integer.valueOf(R.drawable.ic_robot_mop_large));
            return;
        }
        a.C0383a c0383a = a.C0383a.f47982e;
        if (kotlin.jvm.internal.j.c(str, c0383a.e())) {
            ActivityRobotMaintenanceDetailBinding activityRobotMaintenanceDetailBindingEh7 = eh();
            activityRobotMaintenanceDetailBindingEh7.d(new Maintenance(this.name, c0383a.d(), 0.0d, 0.0d, 0, 28, null));
            ConstraintLayout layoutRemainingDetail7 = activityRobotMaintenanceDetailBindingEh7.f29252g;
            kotlin.jvm.internal.j.g(layoutRemainingDetail7, "layoutRemainingDetail");
            layoutRemainingDetail7.setVisibility(8);
            LinearLayout layoutState7 = activityRobotMaintenanceDetailBindingEh7.f29254k;
            kotlin.jvm.internal.j.g(layoutState7, "layoutState");
            layoutState7.setVisibility(8);
            FrameLayout layoutReset3 = activityRobotMaintenanceDetailBindingEh7.f29253i;
            kotlin.jvm.internal.j.g(layoutReset3, "layoutReset");
            layoutReset3.setVisibility(8);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<Boolean> liveDataR1 = gh().r1();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotMaintenanceDetailActivity.subscribeToViewModel.1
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
                kotlin.jvm.internal.j.g(result, "result");
                if (!result.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.A(RobotMaintenanceDetailActivity.this, R.string.operation_failed_try_again);
                } else {
                    RobotMaintenanceDetailActivity.this.workTime = 0.0d;
                    RobotMaintenanceDetailActivity.this.nh();
                }
            }
        };
        liveDataR1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.h1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMaintenanceDetailActivity.rh(lVar, obj);
            }
        });
    }
}
