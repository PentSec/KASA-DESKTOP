package com.tplink.hellotp.features.setup.iotdevice;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.ConfigSucceedDialogFragment;
import com.tplink.hellotp.features.setup.common.TPProgressFragment;
import com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.InstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.InstallGuideFragmentResolver;
import com.tplink.hellotp.features.setup.iotdevice.IOTDeviceChooseResetTypeFragment;
import com.tplink.hellotp.features.setup.iotdevice.IOTDeviceSetupIncompleteFragment;
import com.tplink.hellotp.features.setup.iotdevice.IOTDeviceStatusFragment;
import com.tplink.hellotp.features.setup.iotdevice.IOTDeviceUnexpectedFragment;
import com.tplink.hellotp.features.setup.iotdevice.iotzigbeeresetinstruction.IOTDeviceZigbeeResetInstructionFragment;
import com.tplink.hellotp.features.setup.iotdevice.physicalinstallationinstruction.DeviceSetupSucceedWithActionButtonDialogFragment;
import com.tplink.hellotp.features.setup.iotdevice.physicalinstallationinstruction.PhysicalInstallationInstructionFragment;
import com.tplink.hellotp.fragment.SetupProgressFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.CustomizeIconFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceSetupActivity extends AbstractMvpActivity<dm.c, dm.b> implements um.b, dm.c, com.tplink.hellotp.features.setup.iotdevice.a, TPProgressFragment.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f20793k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceType f20794o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f20796q;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContext f20795p = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f20797r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private IOTDeviceZigbeeResetInstructionFragment.c f20798s = new d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeviceSetupSucceedWithActionButtonDialogFragment.d f20799v = new e();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private PhysicalInstallationInstructionFragment.b f20800w = new f();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IOTDeviceSetupActivity.this.Vh("IOTDeviceSetupActivity.TAG_DEVICE_FOUND_FRAGMENT", null);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IOTDeviceSetupActivity.this.getPresenter().z6();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IOTDeviceSetupActivity.this.Wh();
        }
    }

    class d implements IOTDeviceZigbeeResetInstructionFragment.c {
        d() {
        }

        @Override // com.tplink.hellotp.features.setup.iotdevice.iotzigbeeresetinstruction.IOTDeviceZigbeeResetInstructionFragment.c
        public void a() {
            IOTDeviceSetupActivity.this.f20797r = true;
            IOTDeviceSetupActivity.this.Ba();
        }

        @Override // com.tplink.hellotp.features.setup.iotdevice.iotzigbeeresetinstruction.IOTDeviceZigbeeResetInstructionFragment.c
        public void m() {
            IOTDeviceSetupActivity.this.onBackPressed();
        }
    }

    class e implements DeviceSetupSucceedWithActionButtonDialogFragment.d {
        e() {
        }

        @Override // com.tplink.hellotp.features.setup.iotdevice.physicalinstallationinstruction.DeviceSetupSucceedWithActionButtonDialogFragment.d
        public void a() {
            IOTDeviceSetupActivity.this.Vh("PhysicalInstallationInstructionFragment", null);
        }

        @Override // com.tplink.hellotp.features.setup.iotdevice.physicalinstallationinstruction.DeviceSetupSucceedWithActionButtonDialogFragment.d
        public void d() {
            w00.a.i(IOTDeviceSetupActivity.this);
        }
    }

    class f implements PhysicalInstallationInstructionFragment.b {
        f() {
        }

        @Override // com.tplink.hellotp.features.setup.iotdevice.physicalinstallationinstruction.PhysicalInstallationInstructionFragment.b
        public void a() {
            w00.a.i(IOTDeviceSetupActivity.this);
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f20809c;

        static {
            int[] iArr = new int[TPProgressFragment.TPProgressType.values().length];
            f20809c = iArr;
            try {
                iArr[TPProgressFragment.TPProgressType.PAIRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20809c[TPProgressFragment.TPProgressType.RESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[IOTDeviceChooseResetTypeFragment.ResetZDeviceType.values().length];
            f20808b = iArr2;
            try {
                iArr2[IOTDeviceChooseResetTypeFragment.ResetZDeviceType.THIRD_PARTY_ZWAVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20808b[IOTDeviceChooseResetTypeFragment.ResetZDeviceType.THIRD_PARTY_ZIGBEE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20808b[IOTDeviceChooseResetTypeFragment.ResetZDeviceType.TPLINK_Z_DEVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[DeviceType.values().length];
            f20807a = iArr3;
            try {
                iArr3[DeviceType.DOOR_LOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20807a[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20807a[DeviceType.CONTACT_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20807a[DeviceType.IOT_ROUTER_SMART_BULB.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private IOTDeviceStatusFragment Ah() {
        IOTDeviceStatusFragment iOTDeviceStatusFragment = (IOTDeviceStatusFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_DEVICE_FOUND_FRAGMENT");
        if (iOTDeviceStatusFragment == null) {
            iOTDeviceStatusFragment = new IOTDeviceStatusFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("IOTDeviceStatusFragment.EXTRA_DEVICE_STATUS_TYPE", IOTDeviceStatusFragment.DeviceStatusType.FOUND);
            DeviceContext deviceContext = this.f20795p;
            if (deviceContext != null) {
                String displayString = DeviceType.getDeviceTypeFrom(deviceContext).getDisplayString(this);
                if (TextUtils.isEmpty(displayString)) {
                    displayString = this.f20795p.getDeviceType();
                }
                bundle.putString("IOTDeviceStatusFragment.EXTRA_BRAND", this.f20795p.getManufacturer());
                bundle.putString("IOTDeviceStatusFragment.EXTRA_DEVICE_TYPE", displayString);
                iOTDeviceStatusFragment.setArguments(bundle);
            }
        }
        return iOTDeviceStatusFragment;
    }

    private IOTDeviceSetupIncompleteFragment Bh() {
        IOTDeviceSetupIncompleteFragment iOTDeviceSetupIncompleteFragment = (IOTDeviceSetupIncompleteFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_INCOMPLETE_SETUP_DEVICE_NOT_FOUND_FRAGMENT");
        if (iOTDeviceSetupIncompleteFragment != null) {
            return iOTDeviceSetupIncompleteFragment;
        }
        IOTDeviceSetupIncompleteFragment iOTDeviceSetupIncompleteFragment2 = new IOTDeviceSetupIncompleteFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("IOTDeviceSetupIncompleteFragment.EXTRA_INCOMPLETE_SETUP_STATUS_TYPE", IOTDeviceSetupIncompleteFragment.IncompleteSetupType.NOT_FOUND);
        iOTDeviceSetupIncompleteFragment2.setArguments(bundle);
        return iOTDeviceSetupIncompleteFragment2;
    }

    private IOTDeviceSetupIncompleteFragment Ch() {
        IOTDeviceSetupIncompleteFragment iOTDeviceSetupIncompleteFragment = (IOTDeviceSetupIncompleteFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_INCOMPLETE_SETUP_UNEXPECTED_DEVICE_FRAGMENT");
        if (iOTDeviceSetupIncompleteFragment != null) {
            return iOTDeviceSetupIncompleteFragment;
        }
        IOTDeviceSetupIncompleteFragment iOTDeviceSetupIncompleteFragment2 = new IOTDeviceSetupIncompleteFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("IOTDeviceSetupIncompleteFragment.EXTRA_INCOMPLETE_SETUP_STATUS_TYPE", IOTDeviceSetupIncompleteFragment.IncompleteSetupType.UNEXPECTED_TYPE);
        iOTDeviceSetupIncompleteFragment2.setArguments(bundle);
        return iOTDeviceSetupIncompleteFragment2;
    }

    private TPProgressFragment Dh() {
        TPProgressFragment tPProgressFragment = (TPProgressFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_PAIRING_PROGRESS_FRAGMENT");
        return tPProgressFragment == null ? TextUtils.isEmpty(this.f20796q) ? TPProgressFragment.Dd(TPProgressFragment.TPProgressType.PAIRING, this.f20794o, 90000L) : TPProgressFragment.Ed(TPProgressFragment.TPProgressType.PAIRING, this.f20794o, 90000L, this.f20796q) : tPProgressFragment;
    }

    private IOTDeviceResetInstructionsFragment Eh() {
        IOTDeviceResetInstructionsFragment iOTDeviceResetInstructionsFragment = (IOTDeviceResetInstructionsFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceResetInstructionsFragment");
        return iOTDeviceResetInstructionsFragment == null ? IOTDeviceResetInstructionsFragment.yd(this.f20794o) : iOTDeviceResetInstructionsFragment;
    }

    private TPProgressFragment Fh() {
        TPProgressFragment tPProgressFragment = (TPProgressFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_RESET_PROGRESS_FRAGMENT");
        return tPProgressFragment == null ? TPProgressFragment.Dd(TPProgressFragment.TPProgressType.RESET, this.f20794o, 60000L) : tPProgressFragment;
    }

    private IOTDeviceStatusFragment Gh() {
        IOTDeviceStatusFragment iOTDeviceStatusFragment = (IOTDeviceStatusFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_RESET_SUCCESSFUL_FRAGMENT");
        if (iOTDeviceStatusFragment != null) {
            return iOTDeviceStatusFragment;
        }
        IOTDeviceStatusFragment iOTDeviceStatusFragment2 = new IOTDeviceStatusFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("IOTDeviceStatusFragment.EXTRA_DEVICE_STATUS_TYPE", IOTDeviceStatusFragment.DeviceStatusType.RESET_SUCCESSFUL);
        iOTDeviceStatusFragment2.setArguments(bundle);
        return iOTDeviceStatusFragment2;
    }

    private IOTDeviceStatusFragment Hh() {
        IOTDeviceStatusFragment iOTDeviceStatusFragment = (IOTDeviceStatusFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_RESET_UNSUCCESSFUL_FRAGMENT");
        if (iOTDeviceStatusFragment != null) {
            return iOTDeviceStatusFragment;
        }
        IOTDeviceStatusFragment iOTDeviceStatusFragment2 = new IOTDeviceStatusFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("IOTDeviceStatusFragment.EXTRA_DEVICE_STATUS_TYPE", IOTDeviceStatusFragment.DeviceStatusType.RESET_UNSUCCESSFUL);
        iOTDeviceStatusFragment2.setArguments(bundle);
        return iOTDeviceStatusFragment2;
    }

    private IOTDeviceTroubleshootingFragment Ih() {
        IOTDeviceTroubleshootingFragment iOTDeviceTroubleshootingFragment = (IOTDeviceTroubleshootingFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceTroubleshootingFragment");
        if (iOTDeviceTroubleshootingFragment == null) {
            iOTDeviceTroubleshootingFragment = new IOTDeviceTroubleshootingFragment();
            Bundle bundleYh = yh();
            if (bundleYh != null) {
                iOTDeviceTroubleshootingFragment.setArguments(bundleYh);
            }
        }
        return iOTDeviceTroubleshootingFragment;
    }

    private IOTDeviceStatusFragment Jh() {
        IOTDeviceStatusFragment iOTDeviceStatusFragment = (IOTDeviceStatusFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_UNEXPECTED_DEVICE_FRAGMENT");
        if (iOTDeviceStatusFragment == null) {
            iOTDeviceStatusFragment = new IOTDeviceStatusFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("IOTDeviceStatusFragment.EXTRA_DEVICE_STATUS_TYPE", IOTDeviceStatusFragment.DeviceStatusType.FOUND_UNEXPECTED_DEVICE_TYPE);
            DeviceContext deviceContext = this.f20795p;
            if (deviceContext != null) {
                bundle.putString("IOTDeviceStatusFragment.EXTRA_BRAND", deviceContext.getManufacturer());
                bundle.putString("IOTDeviceStatusFragment.EXTRA_DEVICE_TYPE", DeviceType.getDeviceTypeFrom(this.f20795p).getDisplayString(this));
                iOTDeviceStatusFragment.setArguments(bundle);
            }
        }
        return iOTDeviceStatusFragment;
    }

    private IOTDeviceUnexpectedFragment Kh() {
        IOTDeviceUnexpectedFragment iOTDeviceUnexpectedFragment = (IOTDeviceUnexpectedFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_INCOMPATIBLE_DEVICE_FRAGMENT");
        if (iOTDeviceUnexpectedFragment != null) {
            return iOTDeviceUnexpectedFragment;
        }
        IOTDeviceUnexpectedFragment iOTDeviceUnexpectedFragment2 = new IOTDeviceUnexpectedFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("IOTDeviceUnexpectedFragment.EXTRA_UNEXPECTED_TYPE", IOTDeviceUnexpectedFragment.UnexpectedType.INCOMPATIBLE);
        bundle.putString("IOTDeviceUnexpectedFragment.EXTRA_BRAND", this.f20795p.getManufacturer());
        bundle.putString("IOTDeviceUnexpectedFragment.EXTRA_DEVICE_TYPE", this.f20795p.getDeviceType());
        iOTDeviceUnexpectedFragment2.setArguments(bundle);
        return iOTDeviceUnexpectedFragment2;
    }

    private AbstractInstallGuideFragment Lh(boolean z11) {
        AbstractInstallGuideFragment abstractInstallGuideFragmentB = (AbstractInstallGuideFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT");
        if (abstractInstallGuideFragmentB == null) {
            if (TextUtils.isEmpty(this.f20796q)) {
                abstractInstallGuideFragmentB = InstallGuideFragmentResolver.a(this.f20794o);
                Bundle bundle = new Bundle();
                bundle.putSerializable("InstallGuideFragment_deviceType", this.f20794o);
                abstractInstallGuideFragmentB.setArguments(bundle);
                abstractInstallGuideFragmentB.Ad(false);
            } else {
                abstractInstallGuideFragmentB = InstallGuideFragmentResolver.b(this.f20794o, this.f20796q);
                if (this.f20797r) {
                    abstractInstallGuideFragmentB.Ad(true);
                    this.f20797r = false;
                } else {
                    abstractInstallGuideFragmentB.Ad(false);
                }
            }
        }
        if (abstractInstallGuideFragmentB instanceof InstallGuideFragment) {
            ((InstallGuideFragment) abstractInstallGuideFragmentB).Dd(z11);
        }
        return abstractInstallGuideFragmentB;
    }

    private PhysicalInstallationInstructionFragment Mh() {
        PhysicalInstallationInstructionFragment physicalInstallationInstructionFragment = (PhysicalInstallationInstructionFragment) getSupportFragmentManager().findFragmentByTag("PhysicalInstallationInstructionFragment");
        return physicalInstallationInstructionFragment == null ? PhysicalInstallationInstructionFragment.ce(this.f20794o, this.f20796q, this.f20800w) : physicalInstallationInstructionFragment;
    }

    private em.a Nh() {
        Resources resources = getResources();
        if (DeviceRegistry.Sensor.MS100.equalsIgnoreCase(this.f20796q)) {
            return new em.a(resources.getString(p.tp_contact_sensor_reset_device_title), resources.getString(p.tp_ms_reset_your_device_desc), resources.getString(p.button_next_uppercase), null, h.graphic_ms100_reset_instructions);
        }
        if (DeviceRegistry.Sensor.CS100.equalsIgnoreCase(this.f20796q)) {
            return new em.a(resources.getString(p.tp_contact_sensor_reset_device_title), resources.getString(p.tp_contact_sensor_reset_device_desc), resources.getString(p.button_next_uppercase), null, h.graphic_cs100_reset_instructions);
        }
        int i11 = h.motion_sensor_reset_instructions;
        int i12 = g.f20807a[this.f20794o.ordinal()];
        if (i12 == 1) {
            i11 = h.lock_reset_instructions;
        } else if (i12 != 2) {
            if (i12 == 3) {
                i11 = h.contact_sensor_reset_instructions;
            } else if (i12 == 4) {
                i11 = h.zbulb_reset_instructions;
            }
        }
        return new em.a(resources.getString(p.smart_sensor_reset_device_reset_your_zigbee_device), resources.getString(p.smart_sensor_reset_zigbee_smart_bulb_choose_device_type), resources.getString(p.button_continue_setup_uppercase), resources.getString(p.button_exit_setup), i11);
    }

    private IOTDeviceSetNameFragment Oh() {
        IOTDeviceSetNameFragment iOTDeviceSetNameFragment = (IOTDeviceSetNameFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_SET_NAME_FRAGMENT");
        return iOTDeviceSetNameFragment == null ? IOTDeviceSetNameFragment.Ad() : iOTDeviceSetNameFragment;
    }

    private SetupProgressFragment Ph() {
        SetupProgressFragment setupProgressFragment = (SetupProgressFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_PROGRESS_FRAGMENT");
        if (setupProgressFragment == null) {
            setupProgressFragment = new SetupProgressFragment();
        }
        setupProgressFragment.ud(getString(p.almost_done_title));
        int i11 = g.f20807a[this.f20794o.ordinal()];
        setupProgressFragment.td(getString(p.almost_done_config_message, i11 != 1 ? i11 != 2 ? "" : getString(p.smart_sensor).toLowerCase() : getString(p.iot_setup_sr_required_doorlock).toLowerCase()));
        return setupProgressFragment;
    }

    private IOTDeviceUnexpectedFragment Qh() {
        IOTDeviceUnexpectedFragment iOTDeviceUnexpectedFragment = (IOTDeviceUnexpectedFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_UNKNOWN_DEVICE_FRAGMENT");
        if (iOTDeviceUnexpectedFragment != null) {
            return iOTDeviceUnexpectedFragment;
        }
        IOTDeviceUnexpectedFragment iOTDeviceUnexpectedFragment2 = new IOTDeviceUnexpectedFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("IOTDeviceUnexpectedFragment.EXTRA_UNEXPECTED_TYPE", IOTDeviceUnexpectedFragment.UnexpectedType.UNKNNOWN);
        iOTDeviceUnexpectedFragment2.setArguments(bundle);
        return iOTDeviceUnexpectedFragment2;
    }

    private IOTDeviceUnexpectedFragment Rh() {
        IOTDeviceUnexpectedFragment iOTDeviceUnexpectedFragment = (IOTDeviceUnexpectedFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_UNSUPPORTED_DEVICE_FRAGMENT");
        if (iOTDeviceUnexpectedFragment != null) {
            return iOTDeviceUnexpectedFragment;
        }
        IOTDeviceUnexpectedFragment iOTDeviceUnexpectedFragment2 = new IOTDeviceUnexpectedFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("IOTDeviceUnexpectedFragment.EXTRA_UNEXPECTED_TYPE", IOTDeviceUnexpectedFragment.UnexpectedType.UNSUPPORTED);
        iOTDeviceUnexpectedFragment2.setArguments(bundle);
        return iOTDeviceUnexpectedFragment2;
    }

    private IOTDeviceZigbeeResetInstructionFragment Sh() {
        IOTDeviceZigbeeResetInstructionFragment iOTDeviceZigbeeResetInstructionFragment = (IOTDeviceZigbeeResetInstructionFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceZigbeeResetInstructionFragment");
        return iOTDeviceZigbeeResetInstructionFragment == null ? IOTDeviceZigbeeResetInstructionFragment.yd(Nh(), this.f20798s) : iOTDeviceZigbeeResetInstructionFragment;
    }

    private void uh() {
        getSupportFragmentManager().beginTransaction().add(i.content, Lh(false), "IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT").commit();
        this.f10592d.push(new TPActivity.e("IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null));
    }

    private CustomizeIconFragment wh() {
        CustomizeIconFragment customizeIconFragment = (CustomizeIconFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_CUSTOM_ICON_FRAGMENT");
        return customizeIconFragment == null ? new CustomizeIconFragment() : customizeIconFragment;
    }

    private fm.a xh() {
        Resources resources = getResources();
        fm.a aVar = new fm.a();
        aVar.j(resources.getString(p.config_success_exclamation_title));
        aVar.f(resources.getString(p.button_installation_instructions));
        aVar.h(resources.getString(p.button_skip));
        if (DeviceRegistry.Sensor.CS100.equalsIgnoreCase(this.f20796q)) {
            aVar.i(h.graphic_setup_success_cs100);
            aVar.g(resources.getString(p.tp_smart_sensor_succeed_popup_detail));
        } else {
            aVar.i(h.graphic_setup_success_ms100);
            aVar.g(resources.getString(p.smart_sensor_succeed_popup_detail));
        }
        return aVar;
    }

    @Nullable
    private Bundle yh() {
        DeviceType deviceType = this.f20794o;
        if (deviceType == DeviceType.DOOR_LOCK) {
            Bundle bundle = new Bundle();
            bundle.putString("IOTDeviceTroubleshootingFragment.EXTRA_TITLE_2", getString(p.door_lock_troubleshooting_extend_network));
            bundle.putString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_1", getString(p.door_lock_troubleshooting_paring_desc));
            bundle.putString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_2", getString(p.door_lock_troubleshooting_extend_network_desc));
            bundle.putBoolean("IOTDeviceTroubleshootingFragment.EXTRA_IS_TPLINK_DEVICE", false);
            return bundle;
        }
        if (!dm.e.a(deviceType, this.f20796q)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_3", getString(p.contact_sensor_troubleshooting_reset_desc_1));
            bundle2.putString("IOTDeviceTroubleshootingFragment.EXTRA_TITLE_3", getString(p.contact_sensor_troubleshooting_reset_device));
            bundle2.putString("IOTDeviceTroubleshootingFragment.EXTRA_BUTTON_MESSAGE", getString(p.tp_contact_sensor_troubleshooting_button_text_all_caps));
            bundle2.putBoolean("IOTDeviceTroubleshootingFragment.EXTRA_IS_TPLINK_DEVICE", false);
            return bundle2;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_1", getString(p.tp_contact_sensor_troubleshooting_paring_desc));
        bundle3.putString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_2", getString(p.tp_contact_sensor_troubleshooting_location_desc));
        bundle3.putString("IOTDeviceTroubleshootingFragment.EXTRA_MESSAGE_3", getString(p.tp_contact_sensor_troubleshooting_reset_desc));
        bundle3.putString("IOTDeviceTroubleshootingFragment.EXTRA_TITLE_3", getString(p.tp_contact_sensor_troubleshooting_reset_title));
        bundle3.putString("IOTDeviceTroubleshootingFragment.EXTRA_BUTTON_MESSAGE", getString(p.tp_contact_sensor_troubleshooting_button_text_all_caps));
        bundle3.putBoolean("IOTDeviceTroubleshootingFragment.EXTRA_IS_TPLINK_DEVICE", true);
        return bundle3;
    }

    private IOTDeviceChooseResetTypeFragment zh() {
        IOTDeviceChooseResetTypeFragment iOTDeviceChooseResetTypeFragment = (IOTDeviceChooseResetTypeFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceChooseResetTypeFragment");
        return iOTDeviceChooseResetTypeFragment == null ? new IOTDeviceChooseResetTypeFragment() : iOTDeviceChooseResetTypeFragment;
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void B3(IOTDeviceChooseResetTypeFragment.ResetZDeviceType resetZDeviceType) {
        int i11 = g.f20808b[resetZDeviceType.ordinal()];
        if (i11 == 1) {
            Vh("IOTDeviceResetInstructionsFragment", null);
        } else if (i11 == 2) {
            Vh("IOTDeviceZigbeeResetInstructionFragment", null);
        } else {
            if (i11 != 3) {
                return;
            }
            Vh("IOTDeviceZigbeeResetInstructionFragment", null);
        }
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void Ba() {
        this.f10592d.clear();
        Vh("IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null);
    }

    @Override // dm.c
    public void C6() {
        Vh("IOTDeviceSetupActivity.TAG_RESET_UNSUCCESSFUL_FRAGMENT", null);
    }

    @Override // dm.c
    public void Db() {
        Vh("IOTDeviceSetupActivity.TAG_SET_NAME_FRAGMENT", null);
    }

    @Override // um.b
    public void Dd() {
        getPresenter().O3();
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void E() {
        w00.a.i(this);
    }

    @Override // dm.c
    public void G4(DeviceContext deviceContext) {
        this.f20795p = deviceContext;
        this.f20796q = deviceContext.getDeviceModel();
        runOnUiThread(new a());
        this.f20793k.postDelayed(new b(), 3000L);
    }

    @Override // com.tplink.hellotp.features.setup.common.TPProgressFragment.e
    public void Lf(TPProgressFragment.TPProgressType tPProgressType) {
        if (g.f20809c[tPProgressType.ordinal()] != 1) {
            return;
        }
        Th();
        f();
    }

    @Override // com.tplink.hellotp.features.setup.common.TPProgressFragment.e
    public void N9(TPProgressFragment.TPProgressType tPProgressType) {
        if (tPProgressType == null) {
            return;
        }
        int i11 = g.f20809c[tPProgressType.ordinal()];
        if (i11 == 1) {
            Th();
        } else {
            if (i11 != 2) {
                return;
            }
            Uh();
        }
    }

    @Override // dm.c, com.tplink.hellotp.features.setup.iotdevice.a
    public void Q() {
        try {
            if (dm.e.a(this.f20794o, this.f20796q)) {
                if (((DeviceSetupSucceedWithActionButtonDialogFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_TPLINK_SENSOR_SUCCEED_DIALOG")) == null) {
                    DeviceSetupSucceedWithActionButtonDialogFragment.Zc(xh(), this.f20799v).show(getSupportFragmentManager(), "IOTDeviceSetupActivity.TAG_TPLINK_SENSOR_SUCCEED_DIALOG");
                }
            } else if (((ConfigSucceedDialogFragment) getSupportFragmentManager().findFragmentByTag("IOTDeviceSetupActivity.TAG_CONFIG_IOT_SUCCEED_DIALOG")) == null) {
                new ConfigSucceedDialogFragment().show(getSupportFragmentManager(), "IOTDeviceSetupActivity.TAG_CONFIG_IOT_SUCCEED_DIALOG");
            }
        } catch (Exception e11) {
            r.c("IOTDeviceSetupActivity", "Failed to show succeed dialog fragment", e11);
        }
    }

    @Override // dm.c
    public void Qf() {
        Vh("IOTDeviceSetupActivity.TAG_UNKNOWN_DEVICE_FRAGMENT", null);
    }

    @Override // dm.c
    public void R0() {
        E();
    }

    public void Th() {
        getPresenter().v3();
        onBackPressed();
    }

    @Override // dm.c
    public void Ue() {
        Vh("IOTDeviceSetupActivity.TAG_RESET_PROGRESS_FRAGMENT", null);
    }

    public void Uh() {
        getPresenter().i5();
        onBackPressed();
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void V5() {
        Db();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void Vh(String str, Bundle bundle) {
        Fragment fragmentWh;
        r.e("IOTDeviceSetupActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -1776013645:
                if (str.equals("IOTDeviceSetupActivity.TAG_CUSTOM_ICON_FRAGMENT")) {
                    b11 = 0;
                }
                break;
            case -1378609031:
                if (str.equals("IOTDeviceSetupActivity.TAG_UNKNOWN_DEVICE_FRAGMENT")) {
                    b11 = 1;
                }
                break;
            case -928562816:
                if (str.equals("IOTDeviceSetupActivity.TAG_PAIRING_PROGRESS_FRAGMENT")) {
                    b11 = 2;
                }
                break;
            case -652402282:
                if (str.equals("IOTDeviceSetupActivity.TAG_UNEXPECTED_DEVICE_FRAGMENT")) {
                    b11 = 3;
                }
                break;
            case -615162550:
                if (str.equals("IOTDeviceSetupActivity.TAG_INCOMPLETE_SETUP_DEVICE_NOT_FOUND_FRAGMENT")) {
                    b11 = 4;
                }
                break;
            case -361618822:
                if (str.equals("IOTDeviceSetupActivity.TAG_RESET_SUCCESSFUL_FRAGMENT")) {
                    b11 = 5;
                }
                break;
            case -354108085:
                if (str.equals("IOTDeviceSetupActivity.TAG_DEVICE_FOUND_FRAGMENT")) {
                    b11 = 6;
                }
                break;
            case -346989444:
                if (str.equals("IOTDeviceSetupActivity.TAG_SET_NAME_FRAGMENT")) {
                    b11 = 7;
                }
                break;
            case -118390271:
                if (str.equals("IOTDeviceSetupActivity.TAG_RESET_UNSUCCESSFUL_FRAGMENT")) {
                    b11 = 8;
                }
                break;
            case 259148989:
                if (str.equals("IOTDeviceZigbeeResetInstructionFragment")) {
                    b11 = 9;
                }
                break;
            case 471277959:
                if (str.equals("IOTDeviceSetupActivity.TAG_RESET_PROGRESS_FRAGMENT")) {
                    b11 = 10;
                }
                break;
            case 604886125:
                if (str.equals("PhysicalInstallationInstructionFragment")) {
                    b11 = 11;
                }
                break;
            case 836443223:
                if (str.equals("IOTDeviceSetupActivity.TAG_PROGRESS_FRAGMENT")) {
                    b11 = 12;
                }
                break;
            case 1143470662:
                if (str.equals("IOTDeviceTroubleshootingFragment")) {
                    b11 = 13;
                }
                break;
            case 1202462180:
                if (str.equals("IOTDeviceSetupActivity.TAG_UNSUPPORTED_DEVICE_FRAGMENT")) {
                    b11 = 14;
                }
                break;
            case 1690824766:
                if (str.equals("IOTDeviceSetupActivity.TAG_INCOMPATIBLE_DEVICE_FRAGMENT")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 1731764354:
                if (str.equals("IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT")) {
                    b11 = 16;
                }
                break;
            case 1745454270:
                if (str.equals("IOTDeviceChooseResetTypeFragment")) {
                    b11 = 17;
                }
                break;
            case 2083918851:
                if (str.equals("IOTDeviceSetupActivity.TAG_INCOMPLETE_SETUP_UNEXPECTED_DEVICE_FRAGMENT")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 2106578816:
                if (str.equals("IOTDeviceResetInstructionsFragment")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
        }
        switch (b11) {
            case 0:
                fragmentWh = wh();
                break;
            case 1:
                fragmentWh = Qh();
                break;
            case 2:
                fragmentWh = Dh();
                break;
            case 3:
                fragmentWh = Jh();
                break;
            case 4:
                fragmentWh = Bh();
                break;
            case 5:
                fragmentWh = Gh();
                break;
            case 6:
                fragmentWh = Ah();
                break;
            case 7:
                fragmentWh = Oh();
                break;
            case 8:
                fragmentWh = Hh();
                break;
            case 9:
                fragmentWh = Sh();
                break;
            case 10:
                fragmentWh = Fh();
                break;
            case 11:
                fragmentWh = Mh();
                break;
            case 12:
                fragmentWh = Ph();
                break;
            case 13:
                fragmentWh = Ih();
                break;
            case 14:
                fragmentWh = Rh();
                break;
            case 15:
                fragmentWh = Kh();
                break;
            case 16:
                fragmentWh = Lh(false);
                break;
            case 17:
                fragmentWh = zh();
                break;
            case 18:
                fragmentWh = Ch();
                break;
            case 19:
                fragmentWh = Eh();
                break;
            default:
                fragmentWh = null;
                break;
        }
        ih(fragmentWh, str, bundle);
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void Wc() {
        getPresenter().M7();
    }

    public void Wh() {
        Vh("IOTDeviceSetupActivity.TAG_INCOMPLETE_SETUP_UNEXPECTED_DEVICE_FRAGMENT", null);
    }

    @Override // dm.c
    public void Z3() {
        Vh("IOTDeviceSetupActivity.TAG_PAIRING_PROGRESS_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void Za() {
        this.f20794o = DeviceType.getDeviceTypeFrom(this.f20795p);
        getPresenter().L7(this.f20794o);
        Db();
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void e4(String str) {
        DeviceType deviceType = this.f20794o;
        if (deviceType == DeviceType.MOTION_SENSOR || deviceType == DeviceType.DOOR_LOCK) {
            Vh("IOTDeviceSetupActivity.TAG_PROGRESS_FRAGMENT", null);
        }
        getPresenter().b0(str);
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void f() {
        this.f10592d.clear();
        this.f10592d.push(new TPActivity.e("IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null));
        Vh("IOTDeviceTroubleshootingFragment", null);
    }

    @Override // dm.c
    public void fd() {
        Vh("IOTDeviceSetupActivity.TAG_CUSTOM_ICON_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public DeviceContext getDeviceContext() {
        return getPresenter().getDeviceContext();
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public DeviceType getDeviceType() {
        return this.f20794o;
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void i8() {
        getPresenter().Z6();
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void ib() {
        Vh("IOTDeviceChooseResetTypeFragment", null);
    }

    protected void m() {
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("IOTDeviceSetupActivity", "onBackPressed");
        TPFragment tPFragment = (TPFragment) getSupportFragmentManager().findFragmentById(i.content);
        if (this.f10592d.isEmpty()) {
            return;
        }
        if ((tPFragment instanceof AbstractInstallGuideFragment) && !"PhysicalInstallationInstructionFragment".equalsIgnoreCase(this.f10592d.peek().f10597a)) {
            r.e("IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", InstallGuideFragment.class.getSimpleName() + " back pressed");
            if (((AbstractInstallGuideFragment) tPFragment).td()) {
                return;
            }
            m();
            return;
        }
        if (this.f10592d.peek().f10597a.equals("IOTDeviceSetupActivity.TAG_PAIRING_PROGRESS_FRAGMENT")) {
            getPresenter().v3();
        } else if (this.f10592d.peek().f10597a.equals("IOTDeviceSetupActivity.TAG_RESET_PROGRESS_FRAGMENT")) {
            getPresenter().i5();
        } else if (this.f10592d.peek().f10597a.equalsIgnoreCase("IOTDeviceZigbeeResetInstructionFragment")) {
            finish();
        } else if ("PhysicalInstallationInstructionFragment".equalsIgnoreCase(this.f10592d.peek().f10597a)) {
            ((AbstractInstallGuideFragment) tPFragment).td();
            return;
        } else if (!this.f10592d.peek().f10597a.equals("IOTDeviceResetInstructionsFragment")) {
            return;
        } else {
            r.a("IOTDeviceSetupActivity", "Return from Device Reset Instructions Page");
        }
        r.e("IOTDeviceSetupActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        this.f10592d.pop();
        Vh(this.f10592d.pop().f10597a, null);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        getSupportActionBar().hide();
        this.f20793k = new Handler();
        if (bundle == null) {
            uh();
        }
    }

    @Override // dm.c
    public void q7() {
        Vh("IOTDeviceSetupActivity.TAG_INCOMPLETE_SETUP_DEVICE_NOT_FOUND_FRAGMENT", null);
    }

    @Override // dm.c
    public void qa() {
        Vh("IOTDeviceSetupActivity.TAG_UNEXPECTED_DEVICE_FRAGMENT", null);
        this.f20793k.postDelayed(new c(), 3000L);
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void sd() {
        getPresenter().a3();
        this.f10592d.clear();
        ih(Lh(true), "IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null);
    }

    @Override // dm.c
    public void sf() {
        Vh("IOTDeviceSetupActivity.TAG_INCOMPATIBLE_DEVICE_FRAGMENT", null);
    }

    @Override // dm.c
    public void showMessage(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // com.tplink.hellotp.features.setup.iotdevice.a
    public void u9() {
        this.f10592d.clear();
        Vh("IOTDeviceSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null);
        Vh("IOTDeviceSetupActivity.TAG_RESET_PROGRESS_FRAGMENT", null);
        Wc();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: vh, reason: merged with bridge method [inline-methods] */
    public dm.b i1() {
        if (getIntent().getExtras() != null) {
            if (getIntent().getExtras().containsKey("IOTDeviceSetupActivity.EXTRA_DEVICE_TYPE")) {
                this.f20794o = DeviceType.valueOf(getIntent().getExtras().getString("IOTDeviceSetupActivity.EXTRA_DEVICE_TYPE"));
            }
            if (getIntent().getExtras().containsKey("IOTDeviceSetupActivity.EXTRA_DEVICE_MODEL_NUMBER")) {
                this.f20796q = getIntent().getExtras().getString("IOTDeviceSetupActivity.EXTRA_DEVICE_MODEL_NUMBER");
            }
        }
        return new dm.d(this, this.f20794o, this.f10589a.c(), zd0.a.s(getApplicationContext()));
    }

    @Override // dm.c
    public void z4() {
        Vh("IOTDeviceSetupActivity.TAG_RESET_SUCCESSFUL_FRAGMENT", null);
    }

    @Override // dm.c
    public void z6() {
        Vh("IOTDeviceSetupActivity.TAG_UNSUPPORTED_DEVICE_FRAGMENT", null);
    }

    @Override // um.b
    public void Y() {
    }

    @Override // um.b
    public void d() {
    }

    @Override // um.b
    public void wf() {
    }
}
