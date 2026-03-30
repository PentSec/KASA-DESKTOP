package com.tplink.iot.robot.setting.view;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.ActivityRobotLocationBinding;
import com.tplink.iot.robot.setting.adapter.RobotSingleChoiceAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotLocationActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0005\u001a\u00020\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0004H\u0014J\b\u0010\u0007\u001a\u00020\u0004H\u0014J\b\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\n0\n0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotLocationActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotLocationBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Lpf0/j;", "initData", "initView", "subscribeToViewModel", "", "getLayoutId", "", "e", "Ljava/lang/String;", FirebaseAnalytics.Param.LOCATION, "", "kotlin.jvm.PlatformType", "f", "Ljava/util/List;", "locationList", "Lcom/tplink/iot/cloud/bean/family/common/RoomInfo;", "g", "roomInfoList", "i", "I", "selectedPosition", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotLocationActivity extends RobotBaseSettingsActivity<ActivityRobotLocationBinding, RobotSettingViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String location;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<String> locationList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<RoomInfo> roomInfoList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f48073k = new LinkedHashMap();

    public RobotLocationActivity() {
        super(RobotSettingViewModel.class);
        this.location = "";
        this.locationList = kotlin.collections.r.n(com.tplink.libbaseui.base.utils.q.b(R.string.location_bedroom), com.tplink.libbaseui.base.utils.q.b(R.string.location_custom), com.tplink.libbaseui.base.utils.q.b(R.string.location_living_room));
        this.roomInfoList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(RobotLocationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RobotSettingViewModel robotSettingViewModelGh = this$0.gh();
        String str = this$0.locationList.get(this$0.selectedPosition);
        kotlin.jvm.internal.j.g(str, "locationList[selectedPosition]");
        robotSettingViewModelGh.b1(str);
        com.tplink.libbaseui.base.utils.f0.w(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_location;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_location") : null;
        if (stringExtra == null) {
            stringExtra = this.location;
        }
        this.location = stringExtra;
        List<RoomInfo> listG0 = gh().g0();
        List<RoomInfo> list = listG0;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.locationList.clear();
        this.roomInfoList.clear();
        for (RoomInfo roomInfo : listG0) {
            if (roomInfo != null) {
                this.roomInfoList.add(roomInfo);
                this.locationList.add(roomInfo.getName());
            }
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f29221a.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotLocationActivity.oh(this.f48144a, view);
            }
        });
        RecyclerView recyclerView = eh().f29222b;
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        recyclerView.setAdapter(new RobotSingleChoiceAdapter(this.locationList, this.location, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLocationActivity$initView$2$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                if (this.this$0.locationList.indexOf(this.this$0.location) == i11) {
                    this.this$0.eh().f29221a.setRightEnabled(false);
                } else {
                    this.this$0.selectedPosition = i11;
                    this.this$0.eh().f29221a.setRightEnabled(true);
                }
            }
        }));
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<Integer> liveDataR0 = gh().r0();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLocationActivity.subscribeToViewModel.1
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
                com.tplink.libbaseui.base.utils.f0.j();
                if (num != null && num.intValue() == 0) {
                    RobotLocationActivity.this.finish();
                } else if (num != null && num.intValue() == -1012) {
                    com.tplink.iot.Utils.n0.f();
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotLocationActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotLocationActivity.ph(lVar, obj);
            }
        });
    }
}
