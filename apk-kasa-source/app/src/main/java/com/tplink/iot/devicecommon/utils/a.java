package com.tplink.iot.devicecommon.utils;

import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity;
import com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity;
import com.tplink.iot.devices.iothub.view.HubDetailActivity;
import com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity;
import com.tplink.iot.devices.sensor.view.SensorDetailActivity;
import com.tplink.iot.devices.switches.view.SwitchDetailActivity;
import com.tplink.iot.devices.ths.view.THSDetailActivity;
import com.tplink.iot.devices.trv.view.TRVDetailActivity;
import com.tplink.iot.devices.wifiswitch.view.WiFiSwitchDetailActivity;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity;
import com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.WifiSwitchDetailActivityKasaUi;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity;
import com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi;
import com.tplink.iot.kasadevices.switchstrip.view.SwitchStripDetailActivityKasaUi;
import com.tplink.iot.kasadevices.tapoplug.view.TapoPlugDetailKasaStyleActivity;
import com.tplink.iot.robot.detail.view.RobotDetailActivity;
import com.tplink.iot.view.iotplug.PlugDetailActivity;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceNavigationUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u001a\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u001a\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "a", "", "deviceIdMD5", "b", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final boolean a(FragmentActivity fragmentActivity, BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || fragmentActivity == null) {
            return false;
        }
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
        qb0.a.d("DeviceNavigationUtils", "gotoDeviceDetailPage deviceId: " + baseALIoTDevice.getDeviceId() + " deviceName: " + baseALIoTDevice.getDeviceName());
        if (baseALIoTDevice.isCamera()) {
            m.B(fragmentActivity, deviceIdMD5);
        } else if (baseALIoTDevice.isBulb()) {
            if (baseALIoTDevice.isTapoPowerStrip() && (localIoTDevice instanceof IoTPowerStripDevice)) {
                Integer position = ((IoTPowerStripDevice) localIoTDevice).getPosition();
                int iIntValue = position == null ? z.f23542a : position.intValue();
                String originalDeviceIdMD5 = baseALIoTDevice.getOriginalDeviceIdMD5();
                if (!(originalDeviceIdMD5 == null || originalDeviceIdMD5.length() == 0)) {
                    deviceIdMD5 = originalDeviceIdMD5;
                }
                PowerStripDetailActivity.INSTANCE.a(fragmentActivity, deviceIdMD5, iIntValue);
            } else {
                com.tplink.iot.Utils.iot.a.j(fragmentActivity, deviceIdMD5);
            }
        } else if (baseALIoTDevice.isPlug()) {
            if (baseALIoTDevice.isTapoPowerStrip() && (localIoTDevice instanceof IoTPowerStripDevice)) {
                Integer position2 = ((IoTPowerStripDevice) localIoTDevice).getPosition();
                int iIntValue2 = position2 == null ? z.f23542a : position2.intValue();
                String originalDeviceIdMD52 = baseALIoTDevice.getOriginalDeviceIdMD5();
                if (!(originalDeviceIdMD52 == null || originalDeviceIdMD52.length() == 0)) {
                    deviceIdMD5 = originalDeviceIdMD52;
                }
                if (c()) {
                    PowerStripDetailActivityKasaUi.INSTANCE.a(fragmentActivity, deviceIdMD5, iIntValue2);
                } else {
                    PowerStripDetailActivity.INSTANCE.a(fragmentActivity, deviceIdMD5, iIntValue2);
                }
            } else if (wq.c.f92253a.d(baseALIoTDevice) && !c()) {
                DimmerPlugDetailActivity.Companion aVar = DimmerPlugDetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                aVar.a(fragmentActivity, deviceIdMD5);
            } else if (c()) {
                TapoPlugDetailKasaStyleActivity.Lh(fragmentActivity, deviceIdMD5);
            } else {
                PlugDetailActivity.Uh(fragmentActivity, deviceIdMD5);
            }
        } else if (baseALIoTDevice.isTapoHub()) {
            if (!baseALIoTDevice.isCameraHub()) {
                HubDetailActivity.Companion aVar2 = HubDetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                aVar2.a(fragmentActivity, deviceIdMD5);
            } else {
                if (com.tplink.iot.viewmodel.home.m.J(fragmentActivity, deviceIdMD5, fragmentActivity.getSupportFragmentManager())) {
                    return false;
                }
                CameraHubDetailActivity.Companion aVar3 = CameraHubDetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                aVar3.a(fragmentActivity, deviceIdMD5);
            }
        } else if (baseALIoTDevice.isTapoRemodelKasaHub()) {
            KasaHubDetailActivity.Companion companion = KasaHubDetailActivity.INSTANCE;
            kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
            companion.a(fragmentActivity, deviceIdMD5);
        } else if (baseALIoTDevice.isTapoSensor()) {
            if (c()) {
                KasaSensorDetailActivity.Companion companion2 = KasaSensorDetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                companion2.a(fragmentActivity, deviceIdMD5);
            } else if (rr.a.e(baseALIoTDevice)) {
                THSDetailActivity.Companion aVar4 = THSDetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                aVar4.a(fragmentActivity, deviceIdMD5);
            } else {
                SensorDetailActivity.Companion aVar5 = SensorDetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                aVar5.a(fragmentActivity, deviceIdMD5);
            }
        } else if (baseALIoTDevice.isTapoProtocolSwitch()) {
            if (ds.a.f74850a.m(baseALIoTDevice)) {
                if (!c()) {
                    WiFiSwitchDetailActivity.Companion aVar6 = WiFiSwitchDetailActivity.INSTANCE;
                    kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                    aVar6.a(fragmentActivity, deviceIdMD5);
                } else if (baseALIoTDevice.isTapoSwitchStrip() && (localIoTDevice instanceof IoTWiFiSwitchDevice)) {
                    String originalDeviceIdMD53 = baseALIoTDevice.getOriginalDeviceIdMD5();
                    if (originalDeviceIdMD53 == null || originalDeviceIdMD53.length() == 0) {
                        originalDeviceIdMD53 = deviceIdMD5;
                    }
                    SwitchStripDetailActivityKasaUi.Companion aVar7 = SwitchStripDetailActivityKasaUi.INSTANCE;
                    kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                    aVar7.a(fragmentActivity, originalDeviceIdMD53, deviceIdMD5);
                } else {
                    WifiSwitchDetailActivityKasaUi.Companion aVar8 = WifiSwitchDetailActivityKasaUi.INSTANCE;
                    kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                    aVar8.a(fragmentActivity, deviceIdMD5);
                }
            } else if (!c()) {
                SwitchDetailActivity.Companion aVar9 = SwitchDetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                aVar9.a(fragmentActivity, deviceIdMD5);
            }
        } else if (baseALIoTDevice.isTapoProtocolEnergy()) {
            if (tr.a.q(baseALIoTDevice)) {
                TRVDetailActivity.Companion aVar10 = TRVDetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                aVar10.a(fragmentActivity, deviceIdMD5);
            } else if (es.g.e(baseALIoTDevice)) {
                KasaTRVDetailNewActivity.Companion companion3 = KasaTRVDetailNewActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                companion3.a(fragmentActivity, deviceIdMD5);
            } else {
                if (!es.g.c(baseALIoTDevice)) {
                    return false;
                }
                KasaTRVKe110DetailActivity.Companion companion4 = KasaTRVKe110DetailActivity.INSTANCE;
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                companion4.a(fragmentActivity, deviceIdMD5);
            }
        } else {
            if (!baseALIoTDevice.isRobot()) {
                return false;
            }
            RobotDetailActivity.Companion companion5 = RobotDetailActivity.INSTANCE;
            kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
            RobotDetailActivity.Companion.b(companion5, fragmentActivity, deviceIdMD5, false, 4, null);
        }
        return true;
    }

    public static final boolean b(FragmentActivity fragmentActivity, String str) {
        if (fragmentActivity != null) {
            if (!(str == null || str.length() == 0)) {
                return a(fragmentActivity, TPIoTClientManager.W0(str));
            }
        }
        return false;
    }

    public static final boolean c() {
        return com.tplink.libbaseui.base.core.m.i();
    }
}
