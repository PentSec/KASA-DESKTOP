package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.ActivityRobotSettingBinding;
import com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.model.CarpetCleanType;
import com.tplink.iot.robot.setting.view.RobotSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb;
import com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\u0016\u0010\u0013\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0007H\u0014J\b\u0010\u0015\u001a\u00020\u0007H\u0014J\b\u0010\u0016\u001a\u00020\u0007H\u0014J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotSettingsActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotSettingBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Landroid/view/View$OnClickListener;", "", FirebaseAnalytics.Param.LOCATION, "Lpf0/j;", "Gh", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DoNotDisturb;", "doNotDisturb", "Hh", "Ih", "Kh", "Jh", "uh", "Vh", "Lzy/n;", "dataWrapper", "Fh", "initDataBinding", "subscribeToViewModel", "onStart", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "e", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSettingsActivity extends RobotBaseSettingsActivity<ActivityRobotSettingBinding, RobotSettingViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f48106i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f48107k;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice baseALIoTDevice;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f48109f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotSettingsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotSettingsActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", EventConstants.Device.NAME_OFF, "Ljava/lang/String;", EventConstants.Device.NAME_ON, "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotSettingsActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotSettingsActivity$subscribeToViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: RobotSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass4 extends Lambda implements yf0.l<Boolean, pf0.j> {
        AnonymousClass4() {
            super(1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
            invoke2(bool);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Boolean it) {
            RobotSettingsActivity.wh(RobotSettingsActivity.this).A.a();
            kotlin.jvm.internal.j.g(it, "it");
            if (it.booleanValue()) {
                new TPMaterialDialogV2.Builder(RobotSettingsActivity.this).setMessage(R.string.robot_locate_succeed_msg).o(R.string.common_ok, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.robot.setting.view.s2
                    @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                    public final void onClick(View view) {
                        RobotSettingsActivity.AnonymousClass4.b(view);
                    }
                }).show();
            } else {
                com.tplink.libbaseui.base.utils.f0.A(RobotSettingsActivity.this, R.string.operation_failed_try_again);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(View view) {
        }
    }

    static {
        String strB = com.tplink.libbaseui.base.utils.q.b(R.string.common_off);
        kotlin.jvm.internal.j.g(strB, "getString(R.string.common_off)");
        f48106i = strB;
        String strB2 = com.tplink.libbaseui.base.utils.q.b(R.string.common_on);
        kotlin.jvm.internal.j.g(strB2, "getString(R.string.common_on)");
        f48107k = strB2;
    }

    public RobotSettingsActivity() {
        super(RobotSettingViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fh(zy.n<?> nVar) {
        eh().A.a();
        boolean z11 = false;
        if (nVar != null && nVar.b() == 0) {
            z11 = true;
        }
        if (!z11) {
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
        } else {
            ra0.b.e(getDeviceIdMD5());
            gotoMainActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gh(String str) {
        if (TextUtils.isEmpty(str)) {
            eh().H.setVisibility(8);
        } else {
            eh().H.setText(str);
            eh().H.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hh(DoNotDisturb doNotDisturb) {
        String str;
        if (doNotDisturb == null || !doNotDisturb.getDoNotDisturb()) {
            eh().f29472e.setRightAnnotation(getString(R.string.common_off));
            eh().f29472e.setItemInfo(null);
            return;
        }
        eh().f29472e.setRightAnnotation(null);
        String strA = com.tplink.libbaseui.base.utils.y.a(this, doNotDisturb.getStartMin());
        String strA2 = com.tplink.libbaseui.base.utils.y.a(this, doNotDisturb.getEndMin());
        if (doNotDisturb.getStartMin() >= doNotDisturb.getEndMin()) {
            str = strA + " - " + strA2 + ' ' + getString(R.string.next_day);
        } else {
            str = strA + " - " + strA2;
        }
        eh().f29472e.setItemInfo(str);
    }

    private final void Ih() {
        if (gh().getIsOnlyDeviceUser()) {
            Kh();
        } else {
            Jh();
        }
    }

    private final void Jh() {
        BaseALIoTDevice baseALIoTDevice = this.baseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        com.tplink.iot.devicecommon.utils.c.b(deviceId, supportFragmentManager, new RobotSettingsActivity$showRemoveOwnerDeviceDialog$1(this));
    }

    private final void Kh() {
        BaseALIoTDevice baseALIoTDevice = this.baseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        com.tplink.iot.devicecommon.utils.c.b(deviceId, supportFragmentManager, new RobotSettingsActivity$showRemoveUserDeviceDialog$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Vh() {
        eh().A.setMessageAutoAdjust(null);
        eh().A.b();
        gh().h1(getDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uh() {
        eh().A.setMessageAutoAdjust(null);
        eh().A.b();
        gh().M(getDeviceIdMD5());
    }

    public static final /* synthetic */ ActivityRobotSettingBinding wh(RobotSettingsActivity robotSettingsActivity) {
        return robotSettingsActivity.eh();
    }

    public static final /* synthetic */ RobotSettingViewModel zh(RobotSettingsActivity robotSettingsActivity) {
        return robotSettingsActivity.gh();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_setting;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_robot_setting);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…t.activity_robot_setting)");
        hh(contentView);
        eh().f(this);
        eh().d(Boolean.valueOf(!gh().getIsOnlyDeviceUser() && gh().getIsSupportIoTCloud()));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29480r.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            RobotInfoActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id3 = eh().f29476k.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            eh().A.setMessageAutoAdjust(com.tplink.libbaseui.base.utils.q.b(R.string.robot_locating));
            eh().A.b();
            gh().O0();
            return;
        }
        int id4 = eh().f29475i.getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            RobotGeneralSettingsActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id5 = eh().f29481s.getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            RobotSpotCleaningActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id6 = eh().f29470c.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            RobotChildLockActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id7 = eh().f29472e.getId();
        if (numValueOf != null && numValueOf.intValue() == id7) {
            RobotDoNotDisturbModeActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id8 = eh().f29468a.getId();
        if (numValueOf != null && numValueOf.intValue() == id8) {
            RobotEmptyingSettingsActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id9 = eh().f29469b.getId();
        if (numValueOf != null && numValueOf.intValue() == id9) {
            RobotCarpetCleaningActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id10 = eh().f29477o.getId();
        if (numValueOf != null && numValueOf.intValue() == id10) {
            RobotMaintenanceActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id11 = eh().f29474g.getId();
        if (numValueOf != null && numValueOf.intValue() == id11) {
            RobotFirmwareUpdateActivity.INSTANCE.a(this, getDeviceIdMD5());
            return;
        }
        int id12 = eh().f29471d.getId();
        if (numValueOf != null && numValueOf.intValue() == id12) {
            ShareDeviceUserListActivity.uh(this, getDeviceIdMD5());
            return;
        }
        int id13 = eh().f29479q.getId();
        if (numValueOf != null && numValueOf.intValue() == id13) {
            Ih();
            return;
        }
        int id14 = eh().f29473f.getId();
        if (numValueOf != null && numValueOf.intValue() == id14) {
            RobotUtils.n(this, gh().getDeviceModel());
            return;
        }
        int id15 = eh().f29478p.getId();
        if (numValueOf != null && numValueOf.intValue() == id15) {
            RobotMapManageActivity.INSTANCE.a(this, getDeviceIdMD5());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        gh().getDeviceInfo();
        gh().n0();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<Boolean> liveDataB0 = gh().b0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.1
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
                ItemSettingLayoutNew itemSettingLayoutNew = RobotSettingsActivity.wh(RobotSettingsActivity.this).f29470c;
                kotlin.jvm.internal.j.g(it, "it");
                itemSettingLayoutNew.setRightAnnotation(it.booleanValue() ? RobotSettingsActivity.f48107k : RobotSettingsActivity.f48106i);
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.g2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Lh(lVar, obj);
            }
        });
        LiveData<CarpetCleanType> liveDataZ = gh().Z();
        final yf0.l<CarpetCleanType, pf0.j> lVar2 = new yf0.l<CarpetCleanType, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CarpetCleanType carpetCleanType) {
                invoke2(carpetCleanType);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CarpetCleanType carpetCleanType) {
                if (carpetCleanType == null) {
                    RobotSettingsActivity.wh(RobotSettingsActivity.this).f29469b.setRightAnnotation(CarpetCleanType.NORMAL.getLabel());
                } else {
                    RobotSettingsActivity.wh(RobotSettingsActivity.this).f29469b.setRightAnnotation(carpetCleanType.getLabel());
                }
            }
        };
        liveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.l2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        LiveData<EmptyingSettings> liveDataY = gh().Y();
        final yf0.l<EmptyingSettings, pf0.j> lVar3 = new yf0.l<EmptyingSettings, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EmptyingSettings emptyingSettings) {
                invoke2(emptyingSettings);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[PHI: r1
  0x0023: PHI (r1v4 com.tplink.iot.robot.setting.model.AutoEmptyingType) = 
  (r1v3 com.tplink.iot.robot.setting.model.AutoEmptyingType)
  (r1v2 com.tplink.iot.robot.setting.model.AutoEmptyingType)
  (r1v1 com.tplink.iot.robot.setting.model.AutoEmptyingType)
 binds: [B:24:0x0042, B:18:0x0032, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings r5) {
                /*
                    r4 = this;
                    java.lang.Integer r5 = r5.getDustCollectionMode()
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r0 = com.tplink.iot.robot.setting.model.AutoEmptyingType.SMART
                    int r1 = r0.getValue()
                    if (r5 != 0) goto Ld
                    goto L14
                Ld:
                    int r2 = r5.intValue()
                    if (r2 != r1) goto L14
                    goto L45
                L14:
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r1 = com.tplink.iot.robot.setting.model.AutoEmptyingType.LIGHT
                    int r2 = r1.getValue()
                    if (r5 != 0) goto L1d
                    goto L25
                L1d:
                    int r3 = r5.intValue()
                    if (r3 != r2) goto L25
                L23:
                    r0 = r1
                    goto L45
                L25:
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r1 = com.tplink.iot.robot.setting.model.AutoEmptyingType.BALANCED
                    int r2 = r1.getValue()
                    if (r5 != 0) goto L2e
                    goto L35
                L2e:
                    int r3 = r5.intValue()
                    if (r3 != r2) goto L35
                    goto L23
                L35:
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r1 = com.tplink.iot.robot.setting.model.AutoEmptyingType.MAX
                    int r2 = r1.getValue()
                    if (r5 != 0) goto L3e
                    goto L45
                L3e:
                    int r5 = r5.intValue()
                    if (r5 != r2) goto L45
                    goto L23
                L45:
                    com.tplink.iot.robot.setting.view.RobotSettingsActivity r5 = com.tplink.iot.robot.setting.view.RobotSettingsActivity.this
                    com.tplink.iot.databinding.ActivityRobotSettingBinding r5 = com.tplink.iot.robot.setting.view.RobotSettingsActivity.wh(r5)
                    com.tplink.iot.widget.ItemSettingLayoutNew r5 = r5.f29468a
                    java.lang.String r0 = r0.getLabel()
                    r5.setRightAnnotation(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.setting.view.RobotSettingsActivity.AnonymousClass3.invoke2(com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings):void");
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.m2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Oh(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataQ0 = gh().q0();
        final AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        liveDataQ0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.n2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Ph(anonymousClass4, obj);
            }
        });
        LiveData<DoNotDisturb> liveDataM0 = gh().m0();
        final yf0.l<DoNotDisturb, pf0.j> lVar4 = new yf0.l<DoNotDisturb, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DoNotDisturb doNotDisturb) {
                invoke2(doNotDisturb);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DoNotDisturb doNotDisturb) {
                RobotSettingsActivity.this.Hh(doNotDisturb);
            }
        };
        liveDataM0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.o2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Qh(lVar4, obj);
            }
        });
        LiveData<RobotBaseDeviceInfo> liveDataB02 = gh().B0();
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar5 = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                if (robotBaseDeviceInfo != null) {
                    RobotSettingsActivity robotSettingsActivity = RobotSettingsActivity.this;
                    AppCompatTextView appCompatTextView = RobotSettingsActivity.wh(robotSettingsActivity).I;
                    String nickname = robotBaseDeviceInfo.getNickname();
                    appCompatTextView.setText(nickname == null || nickname.length() == 0 ? com.tplink.iot.Utils.iot.q.f(robotSettingsActivity, RobotSettingsActivity.zh(robotSettingsActivity).X().getValue()) : robotBaseDeviceInfo.getNickname());
                    robotSettingsActivity.Gh(com.tplink.iot.Utils.iot.q.o(RobotSettingsActivity.zh(robotSettingsActivity).X().getValue()));
                    RobotSettingsActivity.wh(robotSettingsActivity).f29482v.setImageResource(RobotUtils.k(RobotSettingsActivity.zh(robotSettingsActivity).getDeviceModel()));
                }
            }
        };
        liveDataB02.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.p2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.subscribeToViewModel$lambda$5(lVar5, obj);
            }
        });
        LiveData<BaseALIoTDevice> liveDataX = gh().X();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar6 = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                RobotSettingsActivity.wh(RobotSettingsActivity.this).I.setText(com.tplink.iot.Utils.iot.q.f(RobotSettingsActivity.this, baseALIoTDevice));
                RobotSettingsActivity.this.Gh(com.tplink.iot.Utils.iot.q.o(baseALIoTDevice));
                RobotSettingsActivity.wh(RobotSettingsActivity.this).f29482v.setImageResource(RobotUtils.k(RobotSettingsActivity.zh(RobotSettingsActivity.this).getDeviceModel()));
                RobotSettingsActivity.this.baseALIoTDevice = baseALIoTDevice;
            }
        };
        liveDataX.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.q2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Rh(lVar6, obj);
            }
        });
        LiveData<zy.n<CloudResult<Void>>> liveDataW = gh().W();
        final yf0.l<zy.n<CloudResult<Void>>, pf0.j> lVar7 = new yf0.l<zy.n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.8
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudResult<Void>> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<CloudResult<Void>> nVar) {
                RobotSettingsActivity.this.Fh(nVar);
            }
        };
        liveDataW.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.r2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Sh(lVar7, obj);
            }
        });
        LiveData<zy.n<pf0.j>> liveDataH0 = gh().H0();
        final yf0.l<zy.n<pf0.j>, pf0.j> lVar8 = new yf0.l<zy.n<pf0.j>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<pf0.j> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<pf0.j> nVar) {
                RobotSettingsActivity.this.Fh(nVar);
            }
        };
        liveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.h2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Th(lVar8, obj);
            }
        });
        LiveData<RobotComponent> liveDataA0 = gh().A0();
        final yf0.l<RobotComponent, pf0.j> lVar9 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.10
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent it) {
                RobotSettingsActivity.wh(RobotSettingsActivity.this).e(Boolean.valueOf(it.isSupportDustCollection()));
                RobotSettingViewModel robotSettingViewModelZh = RobotSettingsActivity.zh(RobotSettingsActivity.this);
                kotlin.jvm.internal.j.g(it, "it");
                robotSettingViewModelZh.u0(it);
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.i2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Uh(lVar9, obj);
            }
        });
        LiveData<ThingFirmware> liveDataO0 = gh().o0();
        final yf0.l<ThingFirmware, pf0.j> lVar10 = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.11
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware) {
                RobotSettingsActivity.wh(RobotSettingsActivity.this).f29474g.setRedPointVisibility(thingFirmware.isNeedToUpgrade());
            }
        };
        liveDataO0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.j2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Mh(lVar10, obj);
            }
        });
        LiveData<Boolean> liveDataE0 = gh().E0();
        final yf0.l<Boolean, pf0.j> lVar11 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSettingsActivity.subscribeToViewModel.12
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
                ItemSettingLayoutNew itemSettingLayoutNew = RobotSettingsActivity.wh(RobotSettingsActivity.this).f29478p;
                kotlin.jvm.internal.j.g(itemSettingLayoutNew, "binding.itemMapManage");
                kotlin.jvm.internal.j.g(it, "it");
                itemSettingLayoutNew.setVisibility(it.booleanValue() ? 0 : 8);
            }
        };
        liveDataE0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.k2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsActivity.Nh(lVar11, obj);
            }
        });
    }
}
