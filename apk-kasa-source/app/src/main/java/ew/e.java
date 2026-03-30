package ew;

import android.app.Activity;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.view.home.DeviceOfflineTroubleshootingActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: BatterySettingUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: compiled from: BatterySettingUtils.java */
    class a implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f75441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f75442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f75443c;

        a(TPMaterialDialogV2 tPMaterialDialogV2, int i11, Activity activity) {
            this.f75441a = tPMaterialDialogV2;
            this.f75442b = i11;
            this.f75443c = activity;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f75441a.dismiss();
            if (this.f75442b == 0) {
                this.f75443c.finish();
            }
        }
    }

    /* JADX INFO: compiled from: BatterySettingUtils.java */
    class b implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f75444a;

        b(String str) {
            this.f75444a = str;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BatterySettingRepository batterySettingRepository = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f75444a, BatterySettingRepository.class);
            BatteryPowerSave batteryPowerSave = new BatteryPowerSave();
            batteryPowerSave.setEnabled(OptionSwitch.fromBoolean(true).getRaw());
            batterySettingRepository.t0(batteryPowerSave).C();
        }
    }

    /* JADX INFO: compiled from: BatterySettingUtils.java */
    class c implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f75445a;

        c(TPMaterialDialogV2 tPMaterialDialogV2) {
            this.f75445a = tPMaterialDialogV2;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f75445a.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    @android.annotation.SuppressLint({"CheckResult"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.app.Activity r10, java.lang.String r11, int r12) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ew.e.b(android.app.Activity, java.lang.String, int):void");
    }

    private static String c(int i11) {
        return String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Activity activity, BaseALIoTDevice baseALIoTDevice, View view) {
        DeviceOfflineTroubleshootingActivity.Ih(activity, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getDeviceHwVer(), baseALIoTDevice.getDeviceIdMD5());
    }

    public static BatteryPowerSave e(String str) {
        ALCameraDevice aLCameraDevice;
        if (str == null || (aLCameraDevice = (ALCameraDevice) TPIoTClientManager.W0(str)) == null || aLCameraDevice.getCameraComponent() == null || !aLCameraDevice.getCameraComponent().isBatCamera()) {
            return null;
        }
        return ((BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, BatterySettingRepository.class)).c0();
    }

    public static boolean f(String str, int i11, int i12) {
        if (i11 >= i12) {
            return false;
        }
        BatterySettingRepository batterySettingRepository = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, BatterySettingRepository.class);
        if (!"NORMAL".equals(batterySettingRepository.d0().getBatteryCharging()) && !"QUICK".equals(batterySettingRepository.d0().getBatteryCharging()) && i11 >= 0 && i11 <= 20) {
            if (i12 > 20) {
                return true;
            }
            if (i12 > 10 && i11 <= 10) {
                return true;
            }
            if ((i12 > 5 && i11 <= 5) || i11 == 0) {
                return true;
            }
        }
        return false;
    }

    public static void g(@Nullable final Activity activity, @Nullable final BaseALIoTDevice baseALIoTDevice) {
        if (activity == null) {
            return;
        }
        if (baseALIoTDevice == null) {
            new TPMaterialDialogV3.Builder(activity).setTitle(R.string.camera_battery_empty).setMessage(R.string.camera_battery_empty_content).n(R.string.share_device_share_device_got_it, R.color.common_iot_main_blue, null).show();
        } else {
            new TPMaterialDialogV3.Builder(activity).setTitle(R.string.camera_battery_empty).setMessage(R.string.camera_battery_empty_content).k(R.string.share_device_share_device_got_it, R.color.common_iot_light_black, null).n(R.string.common_details, R.color.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: ew.d
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
                public final void onClick(View view) {
                    e.d(activity, baseALIoTDevice, view);
                }
            }).show();
        }
    }
}
