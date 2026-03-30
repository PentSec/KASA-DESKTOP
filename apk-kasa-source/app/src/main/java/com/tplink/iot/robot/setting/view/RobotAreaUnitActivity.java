package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotAreaUnitBinding;
import com.tplink.iot.robot.setting.adapter.RobotSingleChoiceAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotAreaUnitActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001)B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0014J\b\u0010\u0007\u001a\u00020\u0004H\u0014J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00130\u00130\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotAreaUnitActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotAreaUnitBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotGeneralSettingViewModel;", "Lpf0/j;", "vh", "initView", "subscribeToViewModel", "loadData", "", "getLayoutId", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "", "e", "Ljava/lang/String;", "areaUnit", "", "kotlin.jvm.PlatformType", "f", "Ljava/util/List;", "areaUnitList", "g", "Z", EventConstants.ClientConnection.NAME_CHANGED, "i", "I", "selectedPosition", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter;", "k", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter;", "singleChoiceAdapter", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAreaUnitActivity extends RobotBaseSettingsActivity<ActivityRobotAreaUnitBinding, RobotGeneralSettingViewModel> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f48011q = com.tplink.libbaseui.base.utils.q.b(R.string.robot_area_unit_square_meters);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f48012r = com.tplink.libbaseui.base.utils.q.b(R.string.robot_area_unit_square_feet);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String areaUnit;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<String> areaUnitList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean changed;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RobotSingleChoiceAdapter singleChoiceAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f48018o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotAreaUnitActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotAreaUnitActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001c\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotAreaUnitActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "kotlin.jvm.PlatformType", "AREA_UNIT_FEET", "Ljava/lang/String;", "AREA_UNIT_METERS", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotAreaUnitActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotAreaUnitActivity() {
        super(RobotGeneralSettingViewModel.class);
        String AREA_UNIT_METERS = f48011q;
        kotlin.jvm.internal.j.g(AREA_UNIT_METERS, "AREA_UNIT_METERS");
        this.areaUnit = AREA_UNIT_METERS;
        this.areaUnitList = kotlin.collections.r.n(AREA_UNIT_METERS, f48012r);
    }

    public static final /* synthetic */ ActivityRobotAreaUnitBinding nh(RobotAreaUnitActivity robotAreaUnitActivity) {
        return robotAreaUnitActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(RobotAreaUnitActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().y0(this$0.selectedPosition);
        com.tplink.libbaseui.base.utils.f0.w(this$0);
    }

    private final void vh() {
        if (this.changed) {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotAreaUnitActivity$setBack$1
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
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_area_unit;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f28974a.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotAreaUnitActivity.uh(this.f48126a, view);
            }
        });
        RecyclerView recyclerView = eh().f28975b;
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        RobotSingleChoiceAdapter robotSingleChoiceAdapter = new RobotSingleChoiceAdapter(this.areaUnitList, this.areaUnit, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotAreaUnitActivity$initView$2$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                boolean z11;
                RobotAreaUnitActivity robotAreaUnitActivity = this.this$0;
                if (robotAreaUnitActivity.areaUnitList.indexOf(this.this$0.areaUnit) == i11) {
                    z11 = false;
                } else {
                    this.this$0.selectedPosition = i11;
                    z11 = true;
                }
                robotAreaUnitActivity.changed = z11;
                RobotAreaUnitActivity.nh(this.this$0).f28974a.setRightEnabled(this.this$0.changed);
            }
        });
        this.singleChoiceAdapter = robotSingleChoiceAdapter;
        recyclerView.setAdapter(robotSingleChoiceAdapter);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        gh().L();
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
        LiveData<Integer> liveDataM = gh().M();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotAreaUnitActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer unit) {
                RobotAreaUnitActivity robotAreaUnitActivity = RobotAreaUnitActivity.this;
                kotlin.jvm.internal.j.g(unit, "unit");
                robotAreaUnitActivity.selectedPosition = unit.intValue();
                if (RobotAreaUnitActivity.this.selectedPosition != -1) {
                    int size = RobotAreaUnitActivity.this.areaUnitList.size();
                    int iIntValue = unit.intValue();
                    if (iIntValue >= 0 && iIntValue < size) {
                        RobotAreaUnitActivity robotAreaUnitActivity2 = RobotAreaUnitActivity.this;
                        Object obj = robotAreaUnitActivity2.areaUnitList.get(unit.intValue());
                        kotlin.jvm.internal.j.g(obj, "areaUnitList[unit]");
                        robotAreaUnitActivity2.areaUnit = (String) obj;
                        RobotSingleChoiceAdapter robotSingleChoiceAdapter = RobotAreaUnitActivity.this.singleChoiceAdapter;
                        RobotSingleChoiceAdapter robotSingleChoiceAdapter2 = null;
                        if (robotSingleChoiceAdapter == null) {
                            kotlin.jvm.internal.j.y("singleChoiceAdapter");
                            robotSingleChoiceAdapter = null;
                        }
                        robotSingleChoiceAdapter.s(RobotAreaUnitActivity.this.areaUnit);
                        RobotSingleChoiceAdapter robotSingleChoiceAdapter3 = RobotAreaUnitActivity.this.singleChoiceAdapter;
                        if (robotSingleChoiceAdapter3 == null) {
                            kotlin.jvm.internal.j.y("singleChoiceAdapter");
                        } else {
                            robotSingleChoiceAdapter2 = robotSingleChoiceAdapter3;
                        }
                        robotSingleChoiceAdapter2.t(RobotAreaUnitActivity.this.areaUnitList);
                        RobotAreaUnitActivity.nh(RobotAreaUnitActivity.this).f28974a.setRightEnabled(false);
                    }
                }
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAreaUnitActivity.wh(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataZ = gh().Z();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotAreaUnitActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.A(RobotAreaUnitActivity.this, R.string.general_failed);
                } else {
                    com.tplink.libbaseui.base.utils.f0.j();
                    RobotAreaUnitActivity.this.finish();
                }
            }
        };
        liveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAreaUnitActivity.xh(lVar2, obj);
            }
        });
    }
}
