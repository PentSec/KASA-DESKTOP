package com.tplink.iot.robot.onboarding.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotSetupBinding;
import com.tplink.iot.robot.onboarding.base.BaseSetupFragmentActivity;
import com.tplink.iot.robot.onboarding.view.firmware.RobotAutoUpdateFragment;
import com.tplink.iot.robot.onboarding.view.firmware.RobotFirmwareUpdateFragment;
import com.tplink.iot.robot.onboarding.view.firmware.RobotUpdateFwFailFragment;
import com.tplink.iot.robot.onboarding.view.firmware.RobotUpdateFwSuccessFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiCannotFindFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiInputPwdFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiListFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiManualInputPwdFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiRescanFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotSetupActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 N2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001OB\u0007¢\u0006\u0004\bL\u0010MJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020(H\u0002J\b\u0010+\u001a\u00020*H\u0002J\b\u0010-\u001a\u00020,H\u0002J\b\u0010/\u001a\u00020.H\u0002J\b\u00101\u001a\u000200H\u0002J\b\u00103\u001a\u000202H\u0002J\b\u00105\u001a\u000204H\u0002J\b\u00107\u001a\u000206H\u0002J\b\u00109\u001a\u000208H\u0002J\b\u0010;\u001a\u00020:H\u0002J\b\u0010=\u001a\u00020<H\u0002J\b\u0010?\u001a\u00020>H\u0014J\u0010\u0010A\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0003H\u0014J\b\u0010B\u001a\u00020\u0004H\u0014J\b\u0010C\u001a\u00020\u0004H\u0014J\b\u0010D\u001a\u00020\u0004H\u0014J\"\u0010J\u001a\u00020\u00042\u0006\u0010F\u001a\u00020E2\b\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010I\u001a\u00020>H\u0014J\b\u0010K\u001a\u00020\u0004H\u0014¨\u0006P"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotSetupActivity;", "Lcom/tplink/iot/robot/onboarding/base/BaseSetupFragmentActivity;", "Lcom/tplink/iot/databinding/ActivityRobotSetupBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "Lpf0/j;", "Wh", "Lcom/tplink/iot/robot/onboarding/view/RobotGuideRemoveStripsFragment;", "Ch", "Lcom/tplink/iot/robot/onboarding/view/RobotGuideInstallFragment;", "Bh", "Lcom/tplink/iot/robot/onboarding/view/RobotPrepareFragment;", "Ih", "Lcom/tplink/iot/robot/onboarding/view/RobotCheckStatusFragment;", "uh", "Lcom/tplink/iot/robot/onboarding/view/RobotGuideResetFragment;", "Dh", "Lcom/tplink/iot/robot/onboarding/view/RobotConnectDeviceFragment;", "yh", "Lcom/tplink/iot/robot/onboarding/view/RobotNotFoundFragment;", "Gh", "Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiListFragment;", "Rh", "Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiInputPwdFragment;", "Qh", "Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiManualInputPwdFragment;", "Sh", "Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiCannotFindFragment;", "Th", "Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiRescanFragment;", "Uh", "Lcom/tplink/iot/robot/onboarding/view/RobotConnectAPFragment;", "xh", "Lcom/tplink/iot/robot/onboarding/view/RobotConnectAPBleFailFragment;", "wh", "Lcom/tplink/iot/robot/onboarding/view/RobotInheritAfterSetQsInfoFragment;", "Eh", "Lcom/tplink/iot/robot/onboarding/view/RobotSetNameFragment;", "Nh", "Lcom/tplink/iot/robot/onboarding/view/RobotRoomSelectFragment;", "Kh", "Lcom/tplink/iot/robot/onboarding/view/RobotRoomCustomFragment;", "Jh", "Lcom/tplink/iot/robot/onboarding/view/RobotSetAvatarFragment;", "Mh", "Lcom/tplink/iot/robot/onboarding/view/RobotSearchAfterSetupFragment;", "Lh", "Lcom/tplink/iot/robot/onboarding/view/RobotConnectWifiPairFragment;", "zh", "Lcom/tplink/iot/robot/onboarding/view/RobotPairingFailFragment;", "Hh", "Lcom/tplink/iot/robot/onboarding/view/RobotCompleteFragment;", "vh", "Lcom/tplink/iot/robot/onboarding/view/firmware/RobotFirmwareUpdateFragment;", "Ah", "Lcom/tplink/iot/robot/onboarding/view/firmware/RobotUpdateFwSuccessFragment;", "Ph", "Lcom/tplink/iot/robot/onboarding/view/firmware/RobotUpdateFwFailFragment;", "Oh", "Lcom/tplink/iot/robot/onboarding/view/firmware/RobotAutoUpdateFragment;", "th", "Lcom/tplink/iot/robot/onboarding/view/RobotMapHintFragment;", "Fh", "", "getLayoutId", "viewModel", "Yh", "ih", "qh", "fh", "", "tag", "Landroid/os/Bundle;", "bundle", "direction", "ph", "onDestroy", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSetupActivity extends BaseSetupFragmentActivity<ActivityRobotSetupBinding, RobotSetupViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f47717g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotSetupActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotSetupActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotSetupActivity$a;", "", "Landroid/content/Context;", "activity", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context activity, String deviceModel) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            Intent intent = new Intent(activity, (Class<?>) RobotSetupActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("device_model", deviceModel);
            intent.putExtras(bundle);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotSetupActivity() {
        super(RobotSetupViewModel.class);
    }

    private final RobotFirmwareUpdateFragment Ah() {
        mh(false);
        RobotFirmwareUpdateFragment robotFirmwareUpdateFragment = (RobotFirmwareUpdateFragment) getSupportFragmentManager().findFragmentByTag(RobotFirmwareUpdateFragment.INSTANCE.a());
        return robotFirmwareUpdateFragment == null ? new RobotFirmwareUpdateFragment() : robotFirmwareUpdateFragment;
    }

    private final RobotGuideInstallFragment Bh() {
        mh(false);
        RobotGuideInstallFragment robotGuideInstallFragment = (RobotGuideInstallFragment) getSupportFragmentManager().findFragmentByTag(RobotGuideInstallFragment.INSTANCE.a());
        return robotGuideInstallFragment == null ? new RobotGuideInstallFragment() : robotGuideInstallFragment;
    }

    private final RobotGuideRemoveStripsFragment Ch() {
        mh(false);
        RobotGuideRemoveStripsFragment robotGuideRemoveStripsFragment = (RobotGuideRemoveStripsFragment) getSupportFragmentManager().findFragmentByTag(RobotGuideRemoveStripsFragment.INSTANCE.a());
        return robotGuideRemoveStripsFragment == null ? new RobotGuideRemoveStripsFragment() : robotGuideRemoveStripsFragment;
    }

    private final RobotGuideResetFragment Dh() {
        mh(false);
        RobotGuideResetFragment robotGuideResetFragment = (RobotGuideResetFragment) getSupportFragmentManager().findFragmentByTag(RobotGuideResetFragment.INSTANCE.a());
        return robotGuideResetFragment == null ? new RobotGuideResetFragment() : robotGuideResetFragment;
    }

    private final RobotInheritAfterSetQsInfoFragment Eh() {
        mh(false);
        RobotInheritAfterSetQsInfoFragment robotInheritAfterSetQsInfoFragment = (RobotInheritAfterSetQsInfoFragment) getSupportFragmentManager().findFragmentByTag(RobotInheritAfterSetQsInfoFragment.INSTANCE.a());
        return robotInheritAfterSetQsInfoFragment == null ? new RobotInheritAfterSetQsInfoFragment() : robotInheritAfterSetQsInfoFragment;
    }

    private final RobotMapHintFragment Fh() {
        mh(false);
        RobotMapHintFragment robotMapHintFragment = (RobotMapHintFragment) getSupportFragmentManager().findFragmentByTag(RobotMapHintFragment.INSTANCE.a());
        return robotMapHintFragment == null ? new RobotMapHintFragment() : robotMapHintFragment;
    }

    private final RobotNotFoundFragment Gh() {
        mh(false);
        RobotNotFoundFragment robotNotFoundFragment = (RobotNotFoundFragment) getSupportFragmentManager().findFragmentByTag(RobotNotFoundFragment.INSTANCE.a());
        return robotNotFoundFragment == null ? new RobotNotFoundFragment() : robotNotFoundFragment;
    }

    private final RobotPairingFailFragment Hh() {
        mh(false);
        RobotPairingFailFragment robotPairingFailFragment = (RobotPairingFailFragment) getSupportFragmentManager().findFragmentByTag(RobotPairingFailFragment.INSTANCE.a());
        return robotPairingFailFragment == null ? new RobotPairingFailFragment() : robotPairingFailFragment;
    }

    private final RobotPrepareFragment Ih() {
        mh(false);
        RobotPrepareFragment robotPrepareFragment = (RobotPrepareFragment) getSupportFragmentManager().findFragmentByTag(RobotPrepareFragment.INSTANCE.a());
        return robotPrepareFragment == null ? new RobotPrepareFragment() : robotPrepareFragment;
    }

    private final RobotRoomCustomFragment Jh() {
        mh(false);
        RobotRoomCustomFragment robotRoomCustomFragment = (RobotRoomCustomFragment) getSupportFragmentManager().findFragmentByTag(RobotRoomCustomFragment.INSTANCE.a());
        return robotRoomCustomFragment == null ? new RobotRoomCustomFragment() : robotRoomCustomFragment;
    }

    private final RobotRoomSelectFragment Kh() {
        mh(false);
        RobotRoomSelectFragment robotRoomSelectFragment = (RobotRoomSelectFragment) getSupportFragmentManager().findFragmentByTag(RobotRoomSelectFragment.INSTANCE.a());
        return robotRoomSelectFragment == null ? new RobotRoomSelectFragment() : robotRoomSelectFragment;
    }

    private final RobotSearchAfterSetupFragment Lh() {
        mh(true);
        RobotSearchAfterSetupFragment robotSearchAfterSetupFragment = (RobotSearchAfterSetupFragment) getSupportFragmentManager().findFragmentByTag(RobotSearchAfterSetupFragment.INSTANCE.a());
        return robotSearchAfterSetupFragment == null ? new RobotSearchAfterSetupFragment() : robotSearchAfterSetupFragment;
    }

    private final RobotSetAvatarFragment Mh() {
        mh(false);
        RobotSetAvatarFragment robotSetAvatarFragment = (RobotSetAvatarFragment) getSupportFragmentManager().findFragmentByTag(RobotSetAvatarFragment.INSTANCE.a());
        return robotSetAvatarFragment == null ? new RobotSetAvatarFragment() : robotSetAvatarFragment;
    }

    private final RobotSetNameFragment Nh() {
        mh(false);
        RobotSetNameFragment robotSetNameFragment = (RobotSetNameFragment) getSupportFragmentManager().findFragmentByTag(RobotSetNameFragment.INSTANCE.a());
        return robotSetNameFragment == null ? new RobotSetNameFragment() : robotSetNameFragment;
    }

    private final RobotUpdateFwFailFragment Oh() {
        mh(false);
        RobotUpdateFwFailFragment robotUpdateFwFailFragment = (RobotUpdateFwFailFragment) getSupportFragmentManager().findFragmentByTag(RobotUpdateFwFailFragment.INSTANCE.a());
        return robotUpdateFwFailFragment == null ? new RobotUpdateFwFailFragment() : robotUpdateFwFailFragment;
    }

    private final RobotUpdateFwSuccessFragment Ph() {
        mh(false);
        RobotUpdateFwSuccessFragment robotUpdateFwSuccessFragment = (RobotUpdateFwSuccessFragment) getSupportFragmentManager().findFragmentByTag(RobotUpdateFwSuccessFragment.INSTANCE.a());
        return robotUpdateFwSuccessFragment == null ? new RobotUpdateFwSuccessFragment() : robotUpdateFwSuccessFragment;
    }

    private final RobotWifiInputPwdFragment Qh() {
        mh(false);
        RobotWifiInputPwdFragment robotWifiInputPwdFragment = (RobotWifiInputPwdFragment) getSupportFragmentManager().findFragmentByTag(RobotWifiInputPwdFragment.INSTANCE.a());
        return robotWifiInputPwdFragment == null ? new RobotWifiInputPwdFragment() : robotWifiInputPwdFragment;
    }

    private final RobotWifiListFragment Rh() {
        mh(false);
        RobotWifiListFragment robotWifiListFragment = (RobotWifiListFragment) getSupportFragmentManager().findFragmentByTag(RobotWifiListFragment.INSTANCE.a());
        return robotWifiListFragment == null ? new RobotWifiListFragment() : robotWifiListFragment;
    }

    private final RobotWifiManualInputPwdFragment Sh() {
        mh(false);
        RobotWifiManualInputPwdFragment robotWifiManualInputPwdFragment = (RobotWifiManualInputPwdFragment) getSupportFragmentManager().findFragmentByTag(RobotWifiManualInputPwdFragment.INSTANCE.a());
        return robotWifiManualInputPwdFragment == null ? new RobotWifiManualInputPwdFragment() : robotWifiManualInputPwdFragment;
    }

    private final RobotWifiCannotFindFragment Th() {
        mh(false);
        RobotWifiCannotFindFragment robotWifiCannotFindFragment = (RobotWifiCannotFindFragment) getSupportFragmentManager().findFragmentByTag(RobotWifiCannotFindFragment.INSTANCE.a());
        return robotWifiCannotFindFragment == null ? new RobotWifiCannotFindFragment() : robotWifiCannotFindFragment;
    }

    private final RobotWifiRescanFragment Uh() {
        mh(true);
        RobotWifiRescanFragment robotWifiRescanFragment = (RobotWifiRescanFragment) getSupportFragmentManager().findFragmentByTag(RobotWifiRescanFragment.INSTANCE.a());
        return robotWifiRescanFragment == null ? new RobotWifiRescanFragment() : robotWifiRescanFragment;
    }

    public static final void Vh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    private final void Wh() {
        new UniversalDialog.a().r(getString(R.string.onboarding_new_ipc_almost_done_hint)).v(getString(R.string.action_exit)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.robot.onboarding.view.e0
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                RobotSetupActivity.Xh(this.f47727a);
            }
        }).m().show(getSupportFragmentManager(), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(RobotSetupActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        g80.y.a(this$0);
        this$0.hh().n0();
        com.tplink.iot.view.quicksetup.base.j.N(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zh(RobotSetupActivity this$0, p20.a aVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        RobotSetupViewModel.Companion companion = RobotSetupViewModel.INSTANCE;
        if (iIntValue == companion.d()) {
            this$0.Wh();
        } else if (iIntValue == companion.c()) {
            this$0.onBackPressed();
        }
    }

    private final RobotAutoUpdateFragment th() {
        mh(false);
        RobotAutoUpdateFragment robotAutoUpdateFragment = (RobotAutoUpdateFragment) getSupportFragmentManager().findFragmentByTag(RobotAutoUpdateFragment.INSTANCE.a());
        return robotAutoUpdateFragment == null ? new RobotAutoUpdateFragment() : robotAutoUpdateFragment;
    }

    private final RobotCheckStatusFragment uh() {
        mh(false);
        RobotCheckStatusFragment robotCheckStatusFragment = (RobotCheckStatusFragment) getSupportFragmentManager().findFragmentByTag(RobotCheckStatusFragment.INSTANCE.a());
        return robotCheckStatusFragment == null ? new RobotCheckStatusFragment() : robotCheckStatusFragment;
    }

    private final RobotCompleteFragment vh() {
        mh(false);
        RobotCompleteFragment robotCompleteFragment = (RobotCompleteFragment) getSupportFragmentManager().findFragmentByTag(RobotCompleteFragment.INSTANCE.a());
        return robotCompleteFragment == null ? new RobotCompleteFragment() : robotCompleteFragment;
    }

    private final RobotConnectAPBleFailFragment wh() {
        mh(false);
        RobotConnectAPBleFailFragment robotConnectAPBleFailFragment = (RobotConnectAPBleFailFragment) getSupportFragmentManager().findFragmentByTag(RobotConnectAPBleFailFragment.INSTANCE.a());
        return robotConnectAPBleFailFragment == null ? new RobotConnectAPBleFailFragment() : robotConnectAPBleFailFragment;
    }

    private final RobotConnectAPFragment xh() {
        mh(true);
        RobotConnectAPFragment robotConnectAPFragment = (RobotConnectAPFragment) getSupportFragmentManager().findFragmentByTag(RobotConnectAPFragment.INSTANCE.a());
        return robotConnectAPFragment == null ? new RobotConnectAPFragment() : robotConnectAPFragment;
    }

    private final RobotConnectDeviceFragment yh() {
        mh(true);
        RobotConnectDeviceFragment robotConnectDeviceFragment = (RobotConnectDeviceFragment) getSupportFragmentManager().findFragmentByTag(RobotConnectDeviceFragment.INSTANCE.a());
        return robotConnectDeviceFragment == null ? new RobotConnectDeviceFragment() : robotConnectDeviceFragment;
    }

    private final RobotConnectWifiPairFragment zh() {
        mh(false);
        RobotConnectWifiPairFragment robotConnectWifiPairFragment = (RobotConnectWifiPairFragment) getSupportFragmentManager().findFragmentByTag(RobotConnectWifiPairFragment.INSTANCE.a());
        return robotConnectWifiPairFragment == null ? new RobotConnectWifiPairFragment() : robotConnectWifiPairFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.robot.onboarding.base.BaseSetupFragmentActivity
    /* JADX INFO: renamed from: Yh, reason: merged with bridge method [inline-methods] */
    public void oh(RobotSetupViewModel viewModel) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        gh().d(viewModel);
    }

    @Override // com.tplink.iot.robot.onboarding.base.BaseSetupFragmentActivity
    protected void fh() {
        Od(RobotGuideRemoveStripsFragment.INSTANCE.a(), null);
    }

    @Override // com.tplink.iot.robot.onboarding.base.BaseSetupFragmentActivity
    protected int getLayoutId() {
        return R.layout.activity_robot_setup;
    }

    @Override // com.tplink.iot.robot.onboarding.base.BaseSetupFragmentActivity
    protected void ih() {
        Bundle extras;
        if (getIntent() == null || (extras = getIntent().getExtras()) == null) {
            return;
        }
        Object obj = extras.get("device_model");
        if (obj == null) {
            obj = "RV10";
        }
        kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type kotlin.String");
        hh().Z1((String) obj);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        hh().n0();
        g80.y.a(this);
        super.onDestroy();
    }

    @Override // com.tplink.iot.robot.onboarding.base.BaseSetupFragmentActivity
    protected void ph(String tag, Bundle bundle, int i11) {
        kotlin.jvm.internal.j.h(tag, "tag");
        nh(tag);
        Fragment fragmentCh = kotlin.jvm.internal.j.c(tag, RobotGuideRemoveStripsFragment.INSTANCE.a()) ? Ch() : kotlin.jvm.internal.j.c(tag, RobotGuideInstallFragment.INSTANCE.a()) ? Bh() : kotlin.jvm.internal.j.c(tag, RobotPrepareFragment.INSTANCE.a()) ? Ih() : kotlin.jvm.internal.j.c(tag, RobotCheckStatusFragment.INSTANCE.a()) ? uh() : kotlin.jvm.internal.j.c(tag, RobotConnectDeviceFragment.INSTANCE.a()) ? yh() : kotlin.jvm.internal.j.c(tag, RobotGuideResetFragment.INSTANCE.a()) ? Dh() : kotlin.jvm.internal.j.c(tag, RobotNotFoundFragment.INSTANCE.a()) ? Gh() : kotlin.jvm.internal.j.c(tag, RobotWifiListFragment.INSTANCE.a()) ? Rh() : kotlin.jvm.internal.j.c(tag, RobotWifiInputPwdFragment.INSTANCE.a()) ? Qh() : kotlin.jvm.internal.j.c(tag, RobotWifiManualInputPwdFragment.INSTANCE.a()) ? Sh() : kotlin.jvm.internal.j.c(tag, RobotWifiCannotFindFragment.INSTANCE.a()) ? Th() : kotlin.jvm.internal.j.c(tag, RobotWifiRescanFragment.INSTANCE.a()) ? Uh() : kotlin.jvm.internal.j.c(tag, RobotConnectAPFragment.INSTANCE.a()) ? xh() : kotlin.jvm.internal.j.c(tag, RobotConnectAPBleFailFragment.INSTANCE.a()) ? wh() : kotlin.jvm.internal.j.c(tag, RobotInheritAfterSetQsInfoFragment.INSTANCE.a()) ? Eh() : kotlin.jvm.internal.j.c(tag, RobotSetNameFragment.INSTANCE.a()) ? Nh() : kotlin.jvm.internal.j.c(tag, RobotRoomSelectFragment.INSTANCE.a()) ? Kh() : kotlin.jvm.internal.j.c(tag, RobotRoomCustomFragment.INSTANCE.a()) ? Jh() : kotlin.jvm.internal.j.c(tag, RobotSetAvatarFragment.INSTANCE.a()) ? Mh() : kotlin.jvm.internal.j.c(tag, RobotConnectWifiPairFragment.INSTANCE.a()) ? zh() : kotlin.jvm.internal.j.c(tag, RobotSearchAfterSetupFragment.INSTANCE.a()) ? Lh() : kotlin.jvm.internal.j.c(tag, RobotPairingFailFragment.INSTANCE.a()) ? Hh() : kotlin.jvm.internal.j.c(tag, RobotCompleteFragment.INSTANCE.a()) ? vh() : kotlin.jvm.internal.j.c(tag, RobotFirmwareUpdateFragment.INSTANCE.a()) ? Ah() : kotlin.jvm.internal.j.c(tag, RobotUpdateFwSuccessFragment.INSTANCE.a()) ? Ph() : kotlin.jvm.internal.j.c(tag, RobotUpdateFwFailFragment.INSTANCE.a()) ? Oh() : kotlin.jvm.internal.j.c(tag, RobotAutoUpdateFragment.INSTANCE.a()) ? th() : kotlin.jvm.internal.j.c(tag, RobotMapHintFragment.INSTANCE.a()) ? Fh() : uh();
        lh(true);
        jh(fragmentCh, tag, bundle, i11, R.id.content);
    }

    @Override // com.tplink.iot.robot.onboarding.base.BaseSetupFragmentActivity
    protected void qh() {
        hh().w1().observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSetupActivity.Zh(this.f47725a, (p20.a) obj);
            }
        });
    }
}
