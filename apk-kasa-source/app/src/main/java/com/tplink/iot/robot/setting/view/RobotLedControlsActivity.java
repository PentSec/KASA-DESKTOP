package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotLedControlsBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotLedControlsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\u0007H\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotLedControlsActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotLedControlsBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotGeneralSettingViewModel;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "loadData", "initDataBinding", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotLedControlsActivity extends RobotBaseSettingsActivity<ActivityRobotLedControlsBinding, RobotGeneralSettingViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f48067e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotLedControlsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotLedControlsActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotLedControlsActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotLedControlsActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotLedControlsActivity() {
        super(RobotGeneralSettingViewModel.class);
    }

    public static final /* synthetic */ ActivityRobotLedControlsBinding lh(RobotLedControlsActivity robotLedControlsActivity) {
        return robotLedControlsActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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
        return R.layout.activity_robot_led_controls;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().d(this);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        super.loadData();
        gh().S();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29212a.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            gh().B0(!eh().f29214c.isChecked(), eh().f29215d.isChecked());
            com.tplink.libbaseui.base.utils.f0.w(this);
            return;
        }
        int id3 = eh().f29213b.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            gh().B0(eh().f29214c.isChecked(), !eh().f29215d.isChecked());
            com.tplink.libbaseui.base.utils.f0.w(this);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<Boolean> liveDataN = gh().N();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLedControlsActivity.subscribeToViewModel.1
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
                SwitchCompat switchCompat = RobotLedControlsActivity.lh(RobotLedControlsActivity.this).f29214c;
                kotlin.jvm.internal.j.g(it, "it");
                switchCompat.setChecked(it.booleanValue());
            }
        };
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotLedControlsActivity.mh(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataC0 = gh().c0();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLedControlsActivity.subscribeToViewModel.2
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
                SwitchCompat switchCompat = RobotLedControlsActivity.lh(RobotLedControlsActivity.this).f29215d;
                kotlin.jvm.internal.j.g(it, "it");
                switchCompat.setChecked(it.booleanValue());
            }
        };
        liveDataC0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotLedControlsActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataT = gh().T();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLedControlsActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.j();
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotLedControlsActivity.this, R.string.general_failed);
                }
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.c1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotLedControlsActivity.nh(lVar3, obj);
            }
        });
    }
}
