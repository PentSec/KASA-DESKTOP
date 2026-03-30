package com.tplink.iot.robot.setting.view;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotChildLockBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotChildLockActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0014¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotChildLockActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotChildLockBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "", "getLayoutId", "Lpf0/j;", "initView", "subscribeToViewModel", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotChildLockActivity extends RobotBaseSettingsActivity<ActivityRobotChildLockBinding, RobotSettingViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f48032e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotChildLockActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotChildLockActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotChildLockActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotChildLockActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotChildLockActivity() {
        super(RobotSettingViewModel.class);
    }

    public static final /* synthetic */ ActivityRobotChildLockBinding lh(RobotChildLockActivity robotChildLockActivity) {
        return robotChildLockActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(RobotChildLockActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().T0(!this$0.eh().f29007f.isChecked());
        this$0.eh().f29006e.b();
        com.tplink.libbaseui.base.utils.h0.a(this$0, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_child_lock;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f29004c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotChildLockActivity.mh(this.f48225a, view);
            }
        });
        RobotUtils.o(this, eh().f29009i, R.string.robot_child_lock_legend_explain);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<Boolean> liveDataB0 = gh().b0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotChildLockActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean childLockStatus) {
                SwitchCompat switchCompat = RobotChildLockActivity.lh(RobotChildLockActivity.this).f29007f;
                kotlin.jvm.internal.j.g(childLockStatus, "childLockStatus");
                switchCompat.setChecked(childLockStatus.booleanValue());
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotChildLockActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        LiveData<Integer> liveDataX0 = gh().x0();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotChildLockActivity.subscribeToViewModel.2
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
                RobotChildLockActivity.lh(RobotChildLockActivity.this).f29006e.a();
                if (num != null && num.intValue() == 0) {
                    return;
                }
                if (num != null && num.intValue() == -1012) {
                    com.tplink.iot.Utils.n0.f();
                } else if (num != null && num.intValue() == 9999) {
                    com.tplink.libbaseui.base.utils.f0.A(RobotChildLockActivity.this, R.string.common_operation_failed);
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotChildLockActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataX0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotChildLockActivity.nh(lVar2, obj);
            }
        });
    }
}
