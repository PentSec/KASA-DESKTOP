package g20;

import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;

/* JADX INFO: compiled from: CameraFirmwareUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static ThingFirmware a(BaseALIoTDevice baseALIoTDevice, LatestFirmwareInfo latestFirmwareInfo) {
        ThingFirmware thingFirmware = new ThingFirmware();
        thingFirmware.setType(b(latestFirmwareInfo.getType()));
        thingFirmware.setReleaseNote(latestFirmwareInfo.getRelease_log());
        thingFirmware.setReleaseDate(latestFirmwareInfo.getRelease_date());
        thingFirmware.setFwVer(latestFirmwareInfo.getVersion());
        thingFirmware.setHwId(baseALIoTDevice.getCloudIoTDevice() != null ? baseALIoTDevice.getCloudIoTDevice().getHwId() : "");
        thingFirmware.setOemId(baseALIoTDevice.getCloudIoTDevice() != null ? baseALIoTDevice.getCloudIoTDevice().getOemId() : "");
        thingFirmware.setNeedToUpgrade(latestFirmwareInfo.getVersion() != null);
        return thingFirmware;
    }

    private static int b(String str) {
        int i11;
        if (ac0.b.d(str)) {
            return 1;
        }
        try {
            i11 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        if (i11 < 1 || i11 > 4) {
            return 1;
        }
        return i11;
    }
}
