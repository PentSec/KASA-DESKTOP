package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotMaintenanceBinding;
import com.tplink.iot.databinding.ItemRobotMaintenanceBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.model.a;
import com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotMaintenanceActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0013\n\u0002\b\b\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0014J\u0012\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotMaintenanceActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotMaintenanceBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotMaintenanceViewModel;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/databinding/ItemRobotMaintenanceBinding;", "maintenanceBinding", "", "workTime", "", "totalTime", "replaceRemindTime", "Lpf0/j;", "ph", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "e", "I", "needReplaceNum", "f", "notEnoughNum", "", "g", "[D", "workTimeList", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMaintenanceActivity extends RobotBaseSettingsActivity<ActivityRobotMaintenanceBinding, RobotMaintenanceViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int needReplaceNum;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int notEnoughNum;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private double[] workTimeList;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f48078i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotMaintenanceActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotMaintenanceActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotMaintenanceActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotMaintenanceActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotMaintenanceActivity() {
        super(RobotMaintenanceViewModel.class);
        this.workTimeList = new double[4];
    }

    public static final /* synthetic */ ActivityRobotMaintenanceBinding kh(RobotMaintenanceActivity robotMaintenanceActivity) {
        return robotMaintenanceActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ph(ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, double d11, int i11, int i12) {
        double d12 = i11;
        double d13 = d12 - d11;
        double dC = ku.a.c((100.0d * d13) / d12, 1);
        if (d11 >= d12) {
            itemRobotMaintenanceBinding.f36587b.setBackgroundResource(R.drawable.ic_dangerous);
            itemRobotMaintenanceBinding.f36587b.setVisibility(0);
            AppCompatTextView appCompatTextView = itemRobotMaintenanceBinding.f36592g;
            a.Companion companion = com.tplink.iot.robot.setting.model.a.INSTANCE;
            appCompatTextView.setText(companion.b());
            itemRobotMaintenanceBinding.f36594k.setText('0' + companion.c());
            itemRobotMaintenanceBinding.f36591f.setProgress(0);
            this.needReplaceNum = this.needReplaceNum + 1;
            return;
        }
        if (d11 < i12) {
            itemRobotMaintenanceBinding.f36587b.setVisibility(8);
            AppCompatTextView appCompatTextView2 = itemRobotMaintenanceBinding.f36592g;
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            a.Companion companion2 = com.tplink.iot.robot.setting.model.a.INSTANCE;
            String str = String.format(companion2.a(), Arrays.copyOf(new Object[]{String.valueOf(d13)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            appCompatTextView2.setText(str);
            itemRobotMaintenanceBinding.f36594k.setText(dC + companion2.c());
            itemRobotMaintenanceBinding.f36591f.setProgress(ag0.c.a(dC));
            itemRobotMaintenanceBinding.f36591f.setProgressDrawable(ContextCompat.getDrawable(this, R.drawable.bg_progress_horizontal));
            return;
        }
        itemRobotMaintenanceBinding.f36587b.setBackgroundResource(R.drawable.ic_warn);
        itemRobotMaintenanceBinding.f36587b.setVisibility(0);
        AppCompatTextView appCompatTextView3 = itemRobotMaintenanceBinding.f36592g;
        kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
        a.Companion companion3 = com.tplink.iot.robot.setting.model.a.INSTANCE;
        String str2 = String.format(companion3.a(), Arrays.copyOf(new Object[]{String.valueOf(d13)}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        appCompatTextView3.setText(str2);
        itemRobotMaintenanceBinding.f36594k.setText(dC + companion3.c());
        itemRobotMaintenanceBinding.f36591f.setProgress(ag0.c.a(dC));
        itemRobotMaintenanceBinding.f36591f.setProgressDrawable(ContextCompat.getDrawable(this, R.drawable.bg_progress_horizontal_warn));
        this.notEnoughNum = this.notEnoughNum + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_maintenance;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        ActivityRobotMaintenanceBinding activityRobotMaintenanceBindingEh = eh();
        ItemRobotMaintenanceBinding itemRobotMaintenanceBinding = activityRobotMaintenanceBindingEh.f29234i;
        itemRobotMaintenanceBinding.f36593i.setText(a.e.f47991e.e());
        itemRobotMaintenanceBinding.f36586a.setBackgroundResource(R.drawable.ic_robot_main_brush_small);
        itemRobotMaintenanceBinding.d(this);
        ItemRobotMaintenanceBinding itemRobotMaintenanceBinding2 = activityRobotMaintenanceBindingEh.f29237p;
        itemRobotMaintenanceBinding2.f36593i.setText(a.h.f48002e.e());
        itemRobotMaintenanceBinding2.f36586a.setBackgroundResource(R.drawable.ic_robot_side_brush_small);
        itemRobotMaintenanceBinding2.d(this);
        ItemRobotMaintenanceBinding itemRobotMaintenanceBinding3 = activityRobotMaintenanceBindingEh.f29233g;
        itemRobotMaintenanceBinding3.f36593i.setText(a.d.f47988e.e());
        itemRobotMaintenanceBinding3.f36586a.setBackgroundResource(R.drawable.ic_robot_filter_small);
        itemRobotMaintenanceBinding3.d(this);
        ItemRobotMaintenanceBinding itemRobotMaintenanceBinding4 = activityRobotMaintenanceBindingEh.f29236o;
        LinearLayout layout2 = activityRobotMaintenanceBindingEh.f29229c;
        kotlin.jvm.internal.j.g(layout2, "layout2");
        layout2.setVisibility(8);
        itemRobotMaintenanceBinding4.f36593i.setText(a.g.f47997e.e());
        itemRobotMaintenanceBinding4.f36590e.setVisibility(8);
        itemRobotMaintenanceBinding4.d(this);
        ItemRobotMaintenanceBinding itemRobotMaintenanceBinding5 = activityRobotMaintenanceBindingEh.f29232f;
        itemRobotMaintenanceBinding5.f36593i.setText(a.c.f47985e.e());
        itemRobotMaintenanceBinding5.f36586a.setBackgroundResource(R.drawable.ic_robot_dust_bag_small);
        itemRobotMaintenanceBinding5.f36590e.setVisibility(8);
        itemRobotMaintenanceBinding5.f36592g.setVisibility(8);
        itemRobotMaintenanceBinding5.d(this);
        ItemRobotMaintenanceBinding itemRobotMaintenanceBinding6 = activityRobotMaintenanceBindingEh.f29235k;
        itemRobotMaintenanceBinding6.f36593i.setText(a.f.f47994e.e());
        itemRobotMaintenanceBinding6.f36586a.setBackgroundResource(R.drawable.ic_robot_mop_small);
        itemRobotMaintenanceBinding6.f36590e.setVisibility(8);
        itemRobotMaintenanceBinding6.f36592g.setVisibility(8);
        itemRobotMaintenanceBinding6.d(this);
        ItemRobotMaintenanceBinding itemRobotMaintenanceBinding7 = activityRobotMaintenanceBindingEh.f29231e;
        View root = itemRobotMaintenanceBinding7.getRoot();
        kotlin.jvm.internal.j.g(root, "root");
        root.setVisibility(8);
        itemRobotMaintenanceBinding7.f36593i.setText(a.C0383a.f47982e.e());
        itemRobotMaintenanceBinding7.f36590e.setVisibility(8);
        itemRobotMaintenanceBinding7.f36592g.setVisibility(8);
        itemRobotMaintenanceBinding7.d(this);
        activityRobotMaintenanceBindingEh.d(this);
        activityRobotMaintenanceBindingEh.e(gh());
        r10.d.H0().e2(getDeviceIdMD5(), true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29234i.getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            RobotMaintenanceDetailActivity.INSTANCE.a(this, getDeviceIdMD5(), a.e.f47991e.e(), this.workTimeList[0]);
            return;
        }
        int id3 = eh().f29237p.getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            RobotMaintenanceDetailActivity.INSTANCE.a(this, getDeviceIdMD5(), a.h.f48002e.e(), this.workTimeList[1]);
            return;
        }
        int id4 = eh().f29233g.getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            RobotMaintenanceDetailActivity.INSTANCE.a(this, getDeviceIdMD5(), a.d.f47988e.e(), this.workTimeList[2]);
            return;
        }
        int id5 = eh().f29236o.getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            RobotMaintenanceDetailActivity.INSTANCE.a(this, getDeviceIdMD5(), a.g.f47997e.e(), this.workTimeList[3]);
            return;
        }
        int id6 = eh().f29232f.getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            RobotMaintenanceDetailActivity.INSTANCE.a(this, getDeviceIdMD5(), a.c.f47985e.e(), -1.0d);
            return;
        }
        int id7 = eh().f29235k.getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id7) {
            RobotMaintenanceDetailActivity.INSTANCE.a(this, getDeviceIdMD5(), a.f.f47994e.e(), -1.0d);
            return;
        }
        int id8 = eh().f29231e.getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id8) {
            RobotMaintenanceDetailActivity.INSTANCE.a(this, getDeviceIdMD5(), a.C0383a.f47982e.e(), -1.0d);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<RobotComponent> liveDataA0 = gh().A0();
        final yf0.l<RobotComponent, pf0.j> lVar = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotMaintenanceActivity.subscribeToViewModel.1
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
                ActivityRobotMaintenanceBinding activityRobotMaintenanceBindingKh = RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this);
                View root = activityRobotMaintenanceBindingKh.f29232f.getRoot();
                kotlin.jvm.internal.j.g(root, "layoutDustBag.root");
                root.setVisibility(robotComponent.isSupportDustCollection() ? 0 : 8);
                View root2 = activityRobotMaintenanceBindingKh.f29235k.getRoot();
                kotlin.jvm.internal.j.g(root2, "layoutMop.root");
                root2.setVisibility(robotComponent.isSupportMopMode() ? 0 : 8);
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.f1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMaintenanceActivity.qh(lVar, obj);
            }
        });
        LiveData<double[]> liveDataS1 = gh().s1();
        final yf0.l<double[], pf0.j> lVar2 = new yf0.l<double[], pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotMaintenanceActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(double[] dArr) {
                invoke2(dArr);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(double[] it) {
                kotlin.jvm.internal.j.g(it, "it");
                boolean z11 = true;
                if (it.length == 0) {
                    return;
                }
                RobotMaintenanceActivity.this.workTimeList = it;
                RobotMaintenanceActivity robotMaintenanceActivity = RobotMaintenanceActivity.this;
                ItemRobotMaintenanceBinding itemRobotMaintenanceBinding = RobotMaintenanceActivity.kh(robotMaintenanceActivity).f29234i;
                kotlin.jvm.internal.j.g(itemRobotMaintenanceBinding, "binding.layoutMainBrush");
                robotMaintenanceActivity.ph(itemRobotMaintenanceBinding, it[0], 400, 360);
                RobotMaintenanceActivity robotMaintenanceActivity2 = RobotMaintenanceActivity.this;
                ItemRobotMaintenanceBinding itemRobotMaintenanceBinding2 = RobotMaintenanceActivity.kh(robotMaintenanceActivity2).f29237p;
                kotlin.jvm.internal.j.g(itemRobotMaintenanceBinding2, "binding.layoutSideBrush");
                robotMaintenanceActivity2.ph(itemRobotMaintenanceBinding2, it[1], 200, 180);
                RobotMaintenanceActivity robotMaintenanceActivity3 = RobotMaintenanceActivity.this;
                ItemRobotMaintenanceBinding itemRobotMaintenanceBinding3 = RobotMaintenanceActivity.kh(robotMaintenanceActivity3).f29233g;
                kotlin.jvm.internal.j.g(itemRobotMaintenanceBinding3, "binding.layoutFilter");
                robotMaintenanceActivity3.ph(itemRobotMaintenanceBinding3, it[2], 200, 180);
                ItemRobotMaintenanceBinding itemRobotMaintenanceBinding4 = RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29236o;
                if (it[3] >= 30.0d) {
                    itemRobotMaintenanceBinding4.f36587b.setVisibility(0);
                    itemRobotMaintenanceBinding4.f36587b.setBackgroundResource(R.drawable.ic_dangerous);
                    itemRobotMaintenanceBinding4.f36592g.setText(a.g.f47997e.f());
                } else {
                    itemRobotMaintenanceBinding4.f36587b.setVisibility(8);
                    itemRobotMaintenanceBinding4.f36592g.setText(a.g.f47997e.g());
                    z11 = false;
                }
                if (RobotMaintenanceActivity.this.needReplaceNum > 0) {
                    RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29227a.setBackgroundResource(R.drawable.shape_robot_maintenance_state_need_replace);
                    RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29241v.setText(RobotMaintenanceActivity.this.getString(R.string.robot_maintenance_need_to_be_replaced));
                } else if (z11) {
                    RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29227a.setBackgroundResource(R.drawable.shape_robot_maintenance_state_need_replace);
                    RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29241v.setText(RobotMaintenanceActivity.this.getString(R.string.robot_maintenance_cleaning_is_needed));
                } else if (RobotMaintenanceActivity.this.notEnoughNum > 0) {
                    RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29227a.setBackgroundResource(R.drawable.shape_robot_maintenance_state_not_enough);
                    RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29241v.setText(RobotMaintenanceActivity.this.getString(R.string.robot_maintenance_lack));
                } else {
                    RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29227a.setBackgroundResource(R.drawable.shape_robot_maintenance_state_enough);
                    RobotMaintenanceActivity.kh(RobotMaintenanceActivity.this).f29241v.setText(RobotMaintenanceActivity.this.getString(R.string.robot_maintenance_enough));
                }
            }
        };
        liveDataS1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.g1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMaintenanceActivity.rh(lVar2, obj);
            }
        });
    }
}
