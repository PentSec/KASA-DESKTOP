package com.tplink.iot.view.ipcamera.onboardingv2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityCameraV2OnboardingBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class CameraOnBoardingV2Activity extends AppCompatActivity implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Stack<com.tplink.libbaseui.base.utils.o> f51946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f51947b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityCameraV2OnboardingBinding f51948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CameraOnBoardingViewModel f51949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51950e;

    private CameraPairingFailedFragment Ah() {
        Xh(false);
        CameraPairingFailedFragment cameraPairingFailedFragment = (CameraPairingFailedFragment) getSupportFragmentManager().findFragmentByTag("CameraPairingFailedFragment.TAG");
        return cameraPairingFailedFragment == null ? new CameraPairingFailedFragment() : cameraPairingFailedFragment;
    }

    private CameraRescanWifiFragment Bh() {
        Xh(true);
        CameraRescanWifiFragment cameraRescanWifiFragment = (CameraRescanWifiFragment) getSupportFragmentManager().findFragmentByTag("CameraRescanWifiFragment.TAG");
        return cameraRescanWifiFragment == null ? new CameraRescanWifiFragment() : cameraRescanWifiFragment;
    }

    private CameraResetFragment Ch() {
        CameraResetFragment cameraResetFragment = (CameraResetFragment) getSupportFragmentManager().findFragmentByTag("CameraResetFragment.TAG");
        return cameraResetFragment == null ? new CameraResetFragment() : cameraResetFragment;
    }

    private CameraRoomCustomFragment Dh() {
        Xh(false);
        CameraRoomCustomFragment cameraRoomCustomFragment = (CameraRoomCustomFragment) getSupportFragmentManager().findFragmentByTag("CameraRoomCustomFragment.TAG");
        return cameraRoomCustomFragment == null ? new CameraRoomCustomFragment() : cameraRoomCustomFragment;
    }

    private CameraRoomSelectFragment Eh() {
        Xh(false);
        CameraRoomSelectFragment cameraRoomSelectFragment = (CameraRoomSelectFragment) getSupportFragmentManager().findFragmentByTag("CameraRoomSelectFragment.TAG");
        return cameraRoomSelectFragment == null ? new CameraRoomSelectFragment() : cameraRoomSelectFragment;
    }

    private CameraSSIDListFragment Fh() {
        Xh(false);
        CameraSSIDListFragment cameraSSIDListFragment = (CameraSSIDListFragment) getSupportFragmentManager().findFragmentByTag("CameraSSIDListFragment.TAG");
        return cameraSSIDListFragment == null ? new CameraSSIDListFragment() : cameraSSIDListFragment;
    }

    private CameraSaveSettingFragment Gh() {
        Xh(true);
        CameraSaveSettingFragment cameraSaveSettingFragment = (CameraSaveSettingFragment) getSupportFragmentManager().findFragmentByTag("CameraSaveSettingFragment.TAG");
        return cameraSaveSettingFragment == null ? new CameraSaveSettingFragment() : cameraSaveSettingFragment;
    }

    private CameraSdHintFragment Hh() {
        Xh(false);
        CameraSdHintFragment cameraSdHintFragment = (CameraSdHintFragment) getSupportFragmentManager().findFragmentByTag("CameraSdHintFragment.TAG");
        return cameraSdHintFragment == null ? new CameraSdHintFragment() : cameraSdHintFragment;
    }

    private CameraSearchAfterSetupFragment Ih() {
        Xh(true);
        CameraSearchAfterSetupFragment cameraSearchAfterSetupFragment = (CameraSearchAfterSetupFragment) getSupportFragmentManager().findFragmentByTag("CameraSearchAfterSetupFragment.TAG");
        return cameraSearchAfterSetupFragment == null ? new CameraSearchAfterSetupFragment() : cameraSearchAfterSetupFragment;
    }

    private CameraSetLocationFragment Jh() {
        Xh(false);
        CameraSetLocationFragment cameraSetLocationFragment = (CameraSetLocationFragment) getSupportFragmentManager().findFragmentByTag("CameraSetLocationFragment.TAG");
        return cameraSetLocationFragment == null ? new CameraSetLocationFragment() : cameraSetLocationFragment;
    }

    private CameraSetNameFragment Kh() {
        Xh(false);
        CameraSetNameFragment cameraSetNameFragment = (CameraSetNameFragment) getSupportFragmentManager().findFragmentByTag("CameraSetNameFragment.TAG");
        return cameraSetNameFragment == null ? new CameraSetNameFragment() : cameraSetNameFragment;
    }

    private CameraTapoCareIntroduceNewFragment Lh() {
        Xh(false);
        CameraTapoCareIntroduceNewFragment cameraTapoCareIntroduceNewFragment = (CameraTapoCareIntroduceNewFragment) getSupportFragmentManager().findFragmentByTag("CameraTapoCareIntroduceNewFragment.TAG");
        return cameraTapoCareIntroduceNewFragment == null ? new CameraTapoCareIntroduceNewFragment() : cameraTapoCareIntroduceNewFragment;
    }

    private CameraTroubleShootingFragment Mh() {
        Xh(false);
        CameraTroubleShootingFragment cameraTroubleShootingFragment = (CameraTroubleShootingFragment) getSupportFragmentManager().findFragmentByTag("CameraTroubleShootingFragment.TAG");
        return cameraTroubleShootingFragment == null ? new CameraTroubleShootingFragment() : cameraTroubleShootingFragment;
    }

    private CameraWifiListFragment Nh() {
        Xh(false);
        CameraWifiListFragment cameraWifiListFragment = (CameraWifiListFragment) getSupportFragmentManager().findFragmentByTag("CameraWifiListFragment.TAG");
        return cameraWifiListFragment == null ? new CameraWifiListFragment() : cameraWifiListFragment;
    }

    private CameraWiredCompleteFragment Oh() {
        Xh(false);
        CameraWiredCompleteFragment cameraWiredCompleteFragment = (CameraWiredCompleteFragment) getSupportFragmentManager().findFragmentByTag("CameraWiredCompleteFragment.TAG");
        return cameraWiredCompleteFragment == null ? new CameraWiredCompleteFragment() : cameraWiredCompleteFragment;
    }

    private CameraWiredConnectApFragment Ph() {
        Xh(true);
        CameraWiredConnectApFragment cameraWiredConnectApFragment = (CameraWiredConnectApFragment) getSupportFragmentManager().findFragmentByTag("CameraWiredConnectApFragment.TAG");
        return cameraWiredConnectApFragment == null ? new CameraWiredConnectApFragment() : cameraWiredConnectApFragment;
    }

    private CameraWiredConnectingFragment Qh() {
        Xh(true);
        CameraWiredConnectingFragment cameraWiredConnectingFragment = (CameraWiredConnectingFragment) getSupportFragmentManager().findFragmentByTag("CameraWiredConnectingFragment.TAG");
        return cameraWiredConnectingFragment == null ? new CameraWiredConnectingFragment() : cameraWiredConnectingFragment;
    }

    private CameraWiredSetWirelessFailedFragment Rh() {
        Xh(false);
        CameraWiredSetWirelessFailedFragment cameraWiredSetWirelessFailedFragment = (CameraWiredSetWirelessFailedFragment) getSupportFragmentManager().findFragmentByTag("CameraWiredSetWirelessFailedFragment.TAG");
        return cameraWiredSetWirelessFailedFragment == null ? new CameraWiredSetWirelessFailedFragment() : cameraWiredSetWirelessFailedFragment;
    }

    private void Sh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f51949d.b3(DeviceModel.fromValue(extras.getString("device", "C200")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Th() {
        g80.y.a(this);
        uo.g.k(this.f51949d.R0(), this.f51950e);
        com.tplink.iot.view.quicksetup.base.j.N(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Uh(p20.a aVar) {
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        if (num.intValue() == 20001) {
            Vh();
        } else if (num.intValue() == 20002) {
            onBackPressed();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void Yh(String str, Bundle bundle, int i11) {
        Fragment fragmentKh = kh();
        this.f51950e = str;
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2078871525:
                if (str.equals("CameraWiredConnectApFragment.TAG")) {
                    b11 = 0;
                }
                break;
            case -2017007530:
                if (str.equals("CameraOnboardingFwUpdateFragment.TAG")) {
                    b11 = 1;
                }
                break;
            case -1977640039:
                if (str.equals("CameraSdHintFragment.TAG")) {
                    b11 = 2;
                }
                break;
            case -1612627066:
                if (str.equals("CameraRescanWifiFragment.TAG")) {
                    b11 = 3;
                }
                break;
            case -1582334756:
                if (str.equals("CameraPairingFailedFragment.TAG")) {
                    b11 = 4;
                }
                break;
            case -1516659752:
                if (str.equals("CameraRoomSelectFragment.TAG")) {
                    b11 = 5;
                }
                break;
            case -1288075539:
                if (str.equals("CameraIdentifyFragment.TAG")) {
                    b11 = 6;
                }
                break;
            case -1248588411:
                if (str.equals("CameraInstructionFragment.TAG")) {
                    b11 = 7;
                }
                break;
            case -1112117856:
                if (str.equals("CameraAutoUpdateHintFragment.TAG")) {
                    b11 = 8;
                }
                break;
            case -1106653554:
                if (str.equals("CameraWiredConnectingFragment.TAG")) {
                    b11 = 9;
                }
                break;
            case -1101762370:
                if (str.equals("CameraConfiguredBeforeFragment.TAG")) {
                    b11 = 10;
                }
                break;
            case -772422689:
                if (str.equals("CameraWiredSetWirelessFailedFragment.TAG")) {
                    b11 = 11;
                }
                break;
            case -733694149:
                if (str.equals("CameraConnectTypeFragment.TAG")) {
                    b11 = 12;
                }
                break;
            case -544527954:
                if (str.equals("CameraSetLocationFragment.TAG")) {
                    b11 = 13;
                }
                break;
            case -426291367:
                if (str.equals("CameraConnectingFragment.TAG")) {
                    b11 = 14;
                }
                break;
            case -423499059:
                if (str.equals("CameraRoomCustomFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -344620035:
                if (str.equals("CameraCannotFindFragment.TAG")) {
                    b11 = 16;
                }
                break;
            case -330190086:
                if (str.equals("CameraSSIDListFragment.TAG")) {
                    b11 = 17;
                }
                break;
            case -255809040:
                if (str.equals("CameraConnectApFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -157092293:
                if (str.equals("CameraHubSetAvatarFragment")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 82444273:
                if (str.equals("CameraTroubleShootingFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 190356596:
                if (str.equals("CameraInputPwdFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 316128518:
                if (str.equals("CameraResetFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 488484746:
                if (str.equals("CameraSaveSettingFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 613492404:
                if (str.equals("CameraWifiListFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 629894554:
                if (str.equals("CameraCompleteFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 800795190:
                if (str.equals("CameraConnectToPairFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 848180751:
                if (str.equals("CameraWiredCompleteFragment.TAG")) {
                    b11 = 27;
                }
                break;
            case 1179968464:
                if (str.equals("CameraNotFoundFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 1628114015:
                if (str.equals("CameraTapoCareIntroduceNewFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 1685992330:
                if (str.equals("CameraConnectRouterFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 1873820164:
                if (str.equals("CameraSetNameFragment.TAG")) {
                    b11 = 31;
                }
                break;
            case 1908828689:
                if (str.equals("CameraCheckStatusFragment.TAG")) {
                    b11 = 32;
                }
                break;
            case 1951242650:
                if (str.equals("CameraManualInputPwdFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 1959267626:
                if (str.equals("CameraSearchAfterSetupFragment.TAG")) {
                    b11 = 34;
                }
                break;
            case 2034670853:
                if (str.equals("CameraLocationPermissionFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
        }
        switch (b11) {
            case 0:
                fragmentKh = Ph();
                break;
            case 1:
                fragmentKh = zh();
                break;
            case 2:
                fragmentKh = Hh();
                break;
            case 3:
                fragmentKh = Bh();
                break;
            case 4:
                fragmentKh = Ah();
                break;
            case 5:
                fragmentKh = Eh();
                break;
            case 6:
                fragmentKh = th();
                break;
            case 7:
                fragmentKh = vh();
                break;
            case 8:
                fragmentKh = ih();
                break;
            case 9:
                fragmentKh = Qh();
                break;
            case 10:
                fragmentKh = mh();
                break;
            case 11:
                fragmentKh = Rh();
                break;
            case 12:
                fragmentKh = qh();
                break;
            case 13:
                fragmentKh = Jh();
                break;
            case 14:
                fragmentKh = rh();
                break;
            case 15:
                fragmentKh = Dh();
                break;
            case 16:
                fragmentKh = jh();
                break;
            case 17:
                fragmentKh = Fh();
                break;
            case 18:
                fragmentKh = nh();
                break;
            case 19:
                fragmentKh = sh();
                break;
            case 20:
                fragmentKh = Mh();
                break;
            case 21:
                fragmentKh = uh();
                break;
            case 22:
                fragmentKh = Ch();
                break;
            case 23:
                fragmentKh = Gh();
                break;
            case 24:
                fragmentKh = Nh();
                break;
            case 25:
                fragmentKh = lh();
                break;
            case 26:
                fragmentKh = ph();
                break;
            case 27:
                fragmentKh = Oh();
                break;
            case 28:
                fragmentKh = yh();
                break;
            case 29:
                fragmentKh = Lh();
                break;
            case 30:
                fragmentKh = oh();
                break;
            case 31:
                fragmentKh = Kh();
                break;
            case 32:
                fragmentKh = kh();
                break;
            case 33:
                fragmentKh = xh();
                break;
            case 34:
                fragmentKh = Ih();
                break;
            case 35:
                fragmentKh = wh();
                break;
        }
        Fragment fragment = fragmentKh;
        this.f51947b = true;
        Wh(fragment, str, bundle, i11, R.id.content);
    }

    private void Zh() {
        this.f51949d.n1().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52086a.Uh((p20.a) obj);
            }
        });
    }

    private void gh() {
        if (this.f51946a.size() <= 1) {
            finish();
            return;
        }
        this.f51946a.pop();
        com.tplink.libbaseui.base.utils.o oVarPeek = this.f51946a.peek();
        Yh(oVarPeek.b(), oVarPeek.a(), 4);
    }

    private void hh() {
        if (!vv.c.U(this.f51949d.T0())) {
            Od("CameraCheckStatusFragment.TAG", null);
        } else {
            if (!vv.c.E(this.f51949d.T0())) {
                Od("CameraConnectTypeFragment.TAG", null);
                return;
            }
            this.f51949d.f58971p.set(true);
            this.f51949d.f58982s4 = true;
            Od("CameraConnectRouterFragment.TAG", null);
        }
    }

    private CameraAutoUpdateHintFragment ih() {
        Xh(false);
        CameraAutoUpdateHintFragment cameraAutoUpdateHintFragment = (CameraAutoUpdateHintFragment) getSupportFragmentManager().findFragmentByTag("CameraAutoUpdateHintFragment.TAG");
        return cameraAutoUpdateHintFragment == null ? new CameraAutoUpdateHintFragment() : cameraAutoUpdateHintFragment;
    }

    private CameraCannotFindFragment jh() {
        Xh(false);
        CameraCannotFindFragment cameraCannotFindFragment = (CameraCannotFindFragment) getSupportFragmentManager().findFragmentByTag("CameraCannotFindFragment.TAG");
        return cameraCannotFindFragment == null ? new CameraCannotFindFragment() : cameraCannotFindFragment;
    }

    private CameraCheckStatusFragment kh() {
        Xh(false);
        CameraCheckStatusFragment cameraCheckStatusFragment = (CameraCheckStatusFragment) getSupportFragmentManager().findFragmentByTag("CameraCheckStatusFragment.TAG");
        return cameraCheckStatusFragment == null ? new CameraCheckStatusFragment() : cameraCheckStatusFragment;
    }

    private CameraCompleteFragment lh() {
        Xh(false);
        CameraCompleteFragment cameraCompleteFragment = (CameraCompleteFragment) getSupportFragmentManager().findFragmentByTag("CameraCompleteFragment.TAG");
        return cameraCompleteFragment == null ? new CameraCompleteFragment() : cameraCompleteFragment;
    }

    private CameraConfiguredBeforeFragment mh() {
        Xh(false);
        CameraConfiguredBeforeFragment cameraConfiguredBeforeFragment = (CameraConfiguredBeforeFragment) getSupportFragmentManager().findFragmentByTag("CameraConfiguredBeforeFragment.TAG");
        return cameraConfiguredBeforeFragment == null ? new CameraConfiguredBeforeFragment() : cameraConfiguredBeforeFragment;
    }

    private CameraConnectApFragment nh() {
        Xh(true);
        CameraConnectApFragment cameraConnectApFragment = (CameraConnectApFragment) getSupportFragmentManager().findFragmentByTag("CameraConnectApFragment.TAG");
        return cameraConnectApFragment == null ? new CameraConnectApFragment() : cameraConnectApFragment;
    }

    private CameraConnectRouterFragment oh() {
        Xh(false);
        CameraConnectRouterFragment cameraConnectRouterFragment = (CameraConnectRouterFragment) getSupportFragmentManager().findFragmentByTag("CameraConnectRouterFragment.TAG");
        return cameraConnectRouterFragment == null ? new CameraConnectRouterFragment() : cameraConnectRouterFragment;
    }

    private CameraConnectToPairFragment ph() {
        Xh(false);
        CameraConnectToPairFragment cameraConnectToPairFragment = (CameraConnectToPairFragment) getSupportFragmentManager().findFragmentByTag("CameraConnectToPairFragment.TAG");
        return cameraConnectToPairFragment == null ? new CameraConnectToPairFragment() : cameraConnectToPairFragment;
    }

    private CameraConnectTypeFragment qh() {
        Xh(false);
        CameraConnectTypeFragment cameraConnectTypeFragment = (CameraConnectTypeFragment) getSupportFragmentManager().findFragmentByTag("CameraConnectTypeFragment.TAG");
        return cameraConnectTypeFragment == null ? new CameraConnectTypeFragment() : cameraConnectTypeFragment;
    }

    private CameraConnectingFragment rh() {
        Xh(true);
        CameraConnectingFragment cameraConnectingFragment = (CameraConnectingFragment) getSupportFragmentManager().findFragmentByTag("CameraConnectingFragment.TAG");
        return cameraConnectingFragment == null ? new CameraConnectingFragment() : cameraConnectingFragment;
    }

    private CameraHubSetAvatarFragment sh() {
        Xh(false);
        CameraHubSetAvatarFragment cameraHubSetAvatarFragment = (CameraHubSetAvatarFragment) getSupportFragmentManager().findFragmentByTag("CameraHubSetAvatarFragment");
        return cameraHubSetAvatarFragment == null ? new CameraHubSetAvatarFragment() : cameraHubSetAvatarFragment;
    }

    private CameraIdentifyFragment th() {
        Xh(false);
        CameraIdentifyFragment cameraIdentifyFragment = (CameraIdentifyFragment) getSupportFragmentManager().findFragmentByTag("CameraIdentifyFragment.TAG");
        return cameraIdentifyFragment == null ? new CameraIdentifyFragment() : cameraIdentifyFragment;
    }

    private CameraInputPwdFragment uh() {
        Xh(false);
        CameraInputPwdFragment cameraInputPwdFragment = (CameraInputPwdFragment) getSupportFragmentManager().findFragmentByTag("CameraInputPwdFragment.TAG");
        return cameraInputPwdFragment == null ? new CameraInputPwdFragment() : cameraInputPwdFragment;
    }

    private CameraInstructionFragment vh() {
        Xh(false);
        CameraInstructionFragment cameraInstructionFragment = (CameraInstructionFragment) getSupportFragmentManager().findFragmentByTag("CameraInstructionFragment.TAG");
        return cameraInstructionFragment == null ? new CameraInstructionFragment() : cameraInstructionFragment;
    }

    private CameraLocationPermissionFragment wh() {
        Xh(false);
        CameraLocationPermissionFragment cameraLocationPermissionFragment = (CameraLocationPermissionFragment) getSupportFragmentManager().findFragmentByTag("CameraLocationPermissionFragment.TAG");
        return cameraLocationPermissionFragment == null ? new CameraLocationPermissionFragment() : cameraLocationPermissionFragment;
    }

    private CameraManualInputPwdFragment xh() {
        Xh(false);
        CameraManualInputPwdFragment cameraManualInputPwdFragment = (CameraManualInputPwdFragment) getSupportFragmentManager().findFragmentByTag("CameraManualInputPwdFragment.TAG");
        return cameraManualInputPwdFragment == null ? new CameraManualInputPwdFragment() : cameraManualInputPwdFragment;
    }

    private CameraNotFoundFragment yh() {
        Xh(false);
        CameraNotFoundFragment cameraNotFoundFragment = (CameraNotFoundFragment) getSupportFragmentManager().findFragmentByTag("CameraNotFoundFragment.TAG");
        return cameraNotFoundFragment == null ? new CameraNotFoundFragment() : cameraNotFoundFragment;
    }

    private CameraOnboardingFwUpdateFragment zh() {
        Xh(false);
        CameraOnboardingFwUpdateFragment cameraOnboardingFwUpdateFragment = (CameraOnboardingFwUpdateFragment) getSupportFragmentManager().findFragmentByTag("CameraOnboardingFwUpdateFragment.TAG");
        return cameraOnboardingFwUpdateFragment == null ? new CameraOnboardingFwUpdateFragment() : cameraOnboardingFwUpdateFragment;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.f51947b = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String str, Bundle bundle) {
        boolean z11;
        com.tplink.libbaseui.base.utils.o oVar = new com.tplink.libbaseui.base.utils.o();
        oVar.d(str);
        oVar.c(bundle);
        if (this.f51946a.size() <= 0 || !TextUtils.equals(str, this.f51946a.peek().b())) {
            Iterator<com.tplink.libbaseui.base.utils.o> it = this.f51946a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                } else if (it.next().b().equalsIgnoreCase(str)) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                while (!this.f51946a.pop().b().equalsIgnoreCase(str) && this.f51946a.size() > 0) {
                }
            }
            this.f51946a.push(oVar);
            if (z11) {
                Yh(str, bundle, 4);
            } else {
                Yh(str, bundle, 3);
            }
        }
    }

    public void Vh() {
        new UniversalDialog.a().r(getString(R.string.onboarding_new_ipc_almost_done_hint)).v(getString(R.string.action_exit)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.r0
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52089a.Th();
            }
        }).m().show(getSupportFragmentManager(), "");
    }

    protected void Wh(Fragment fragment, String str, Bundle bundle, int i11, int i12) {
        int i13;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded() || fragment.isVisible() || fragment.getArguments() != null) {
                for (String str2 : bundle.keySet()) {
                    if (bundle.get(str2) instanceof String) {
                        fragment.getArguments().putString(str2, bundle.getString(str2));
                    } else if (bundle.get(str2) instanceof Boolean) {
                        fragment.getArguments().putBoolean(str2, bundle.getBoolean(str2));
                    } else if (bundle.get(str2) instanceof Long) {
                        fragment.getArguments().putLong(str2, bundle.getLong(str2));
                    } else if (bundle.get(str2) instanceof Serializable) {
                        fragment.getArguments().putSerializable(str2, bundle.getSerializable(str2));
                    } else if (bundle.get(str2) instanceof Parcelable) {
                        fragment.getArguments().putParcelable(str2, bundle.getParcelable(str2));
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        int[] iArrA = com.tplink.libbaseui.base.utils.g.a(i11);
        int i14 = iArrA[0];
        if (i14 != 0 && (i13 = iArrA[1]) != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
        }
        fragmentTransactionBeginTransaction.replace(i12, fragment, str).commitAllowingStateLoss();
    }

    public void Xh(boolean z11) {
        com.tplink.iot.view.quicksetup.base.j.l0(this, z11 ? R.color.common_colorAccent : R.color.white);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
        Stack<com.tplink.libbaseui.base.utils.o> stack = this.f51946a;
        if (stack == null) {
            this.f51946a = new Stack<>();
            return;
        }
        if (stack.size() < 0) {
            return;
        }
        com.tplink.libbaseui.base.utils.o oVarPeek = this.f51946a.peek();
        while (!this.f51946a.peek().b().equalsIgnoreCase(str)) {
            this.f51946a.pop();
            if (this.f51946a.size() <= 0) {
                break;
            }
        }
        if (oVarPeek != null) {
            this.f51946a.push(oVarPeek);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("CameraTapoCareIntroduceNewFragment.TAG");
        if (fragmentFindFragmentByTag != null) {
            fragmentFindFragmentByTag.onActivityResult(i11, i12, intent);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f51947b) {
            gh();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f51948c = (ActivityCameraV2OnboardingBinding) DataBindingUtil.setContentView(this, R.layout.activity_camera_v2_onboarding);
        CameraOnBoardingViewModel cameraOnBoardingViewModel = (CameraOnBoardingViewModel) ViewModelProviders.of(this).get(CameraOnBoardingViewModel.class);
        this.f51949d = cameraOnBoardingViewModel;
        this.f51948c.d(cameraOnBoardingViewModel);
        this.f51946a = new Stack<>();
        Sh();
        Zh();
        hh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        g80.y.a(AppContext.f64084c);
        super.onDestroy();
    }
}
