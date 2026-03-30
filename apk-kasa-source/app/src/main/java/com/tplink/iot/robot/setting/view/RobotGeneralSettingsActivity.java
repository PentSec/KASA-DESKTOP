package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotGeneralSettingsBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotGeneralSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\u0007H\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotGeneralSettingsActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotGeneralSettingsBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotGeneralSettingViewModel;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "loadData", "initDataBinding", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotGeneralSettingsActivity extends RobotBaseSettingsActivity<ActivityRobotGeneralSettingsBinding, RobotGeneralSettingViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f48054e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotGeneralSettingsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotGeneralSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotGeneralSettingsActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotGeneralSettingsActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotGeneralSettingsActivity() {
        super(RobotGeneralSettingViewModel.class);
    }

    public static final /* synthetic */ ActivityRobotGeneralSettingsBinding jh(RobotGeneralSettingsActivity robotGeneralSettingsActivity) {
        return robotGeneralSettingsActivity.eh();
    }

    public static final /* synthetic */ RobotGeneralSettingViewModel kh(RobotGeneralSettingsActivity robotGeneralSettingsActivity) {
        return robotGeneralSettingsActivity.gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_general_settings;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().d(this);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        super.loadData();
        gh().U();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29174b.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            RobotLedControlsActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id3 = eh().f29177e.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            RobotVolumeActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id4 = eh().f29176d.getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            RobotLanguageActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id5 = eh().f29173a.getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            RobotAreaUnitActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id6 = eh().f29175c.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            RobotNetworkManagementActivity.INSTANCE.a(this, getDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<RobotComponent> liveDataX = gh().X();
        final yf0.l<RobotComponent, pf0.j> lVar = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotGeneralSettingsActivity.subscribeToViewModel.1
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
                RobotGeneralSettingsActivity.jh(RobotGeneralSettingsActivity.this).f(Boolean.valueOf(robotComponent.isSupportLanguage()));
                RobotGeneralSettingsActivity.jh(RobotGeneralSettingsActivity.this).e(Boolean.valueOf(robotComponent.isSupportAdjustVolume()));
                ItemSettingLayoutNew itemSettingLayoutNew = RobotGeneralSettingsActivity.jh(RobotGeneralSettingsActivity.this).f29175c;
                kotlin.jvm.internal.j.g(itemSettingLayoutNew, "binding.itemNetworkManagement");
                boolean z11 = false;
                itemSettingLayoutNew.setVisibility(robotComponent.isSupportManageNetwork() ? 0 : 8);
                ItemSettingLayoutNew itemSettingLayoutNew2 = RobotGeneralSettingsActivity.jh(RobotGeneralSettingsActivity.this).f29176d;
                if (!RobotGeneralSettingsActivity.kh(RobotGeneralSettingsActivity.this).getIsOnlyDeviceUser() && RobotGeneralSettingsActivity.kh(RobotGeneralSettingsActivity.this).getIsSupportIoTCloud()) {
                    z11 = true;
                }
                itemSettingLayoutNew2.setItemEnabled(z11);
            }
        };
        liveDataX.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotGeneralSettingsActivity.lh(lVar, obj);
            }
        });
    }
}
