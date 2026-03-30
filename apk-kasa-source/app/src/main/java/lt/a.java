package lt;

import com.tplink.iot.model.firmware.IotSeriesBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Comparator;

/* JADX INFO: compiled from: FirmwareUpdateComparator.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Comparator<IotSeriesBean> {
    public static int b(String str, String str2) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        String strG = qz.a.g(str2);
        if (enumDeviceTypeFromType == null) {
            return Integer.MAX_VALUE;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_CAMERA || enumDeviceTypeFromType == EnumDeviceType.KASA_CAMERA) {
            return 0;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_PLUG || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_PLUG) {
            return 1;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.KASA_PLUG && qz.a.b(enumDeviceTypeFromType, str2)) {
            return 1;
        }
        EnumDeviceType enumDeviceType = EnumDeviceType.TAPO_BULB;
        if (enumDeviceTypeFromType == enumDeviceType && !jr.b.i(strG)) {
            return 2;
        }
        EnumDeviceType enumDeviceType2 = EnumDeviceType.KASA_BULB;
        if (enumDeviceTypeFromType == enumDeviceType2 && !x10.a.g(strG)) {
            return 2;
        }
        if (enumDeviceTypeFromType == enumDeviceType && jr.b.i(strG)) {
            return 3;
        }
        if (enumDeviceTypeFromType == enumDeviceType2 && x10.a.g(strG)) {
            return 3;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_HUB || enumDeviceTypeFromType == EnumDeviceType.KASA_HUB || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_HUB) {
            return 4;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_SENSOR) {
            return 5;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_SWITCH || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_SWITCH || qz.a.e(enumDeviceTypeFromType, str2)) {
            return 6;
        }
        return (enumDeviceTypeFromType == EnumDeviceType.TAPO_ENERGY || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_ENERGY) ? 7 : Integer.MAX_VALUE;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(IotSeriesBean iotSeriesBean, IotSeriesBean iotSeriesBean2) {
        if (iotSeriesBean == null && iotSeriesBean2 == null) {
            return 0;
        }
        if (iotSeriesBean == null) {
            return Integer.MAX_VALUE;
        }
        if (iotSeriesBean2 == null) {
            return Integer.MIN_VALUE;
        }
        int iB = b(iotSeriesBean.getDeviceType(), iotSeriesBean.getModel());
        int iB2 = b(iotSeriesBean2.getDeviceType(), iotSeriesBean2.getModel());
        if (iB < iB2) {
            return -1;
        }
        if (iB > iB2) {
            return 1;
        }
        String model = iotSeriesBean.getModel();
        String model2 = iotSeriesBean2.getModel();
        if (model == null) {
            model = "";
        }
        if (model2 == null) {
            model2 = "";
        }
        if (model.isEmpty() && model2.isEmpty()) {
            return 0;
        }
        if (model.isEmpty()) {
            return Integer.MAX_VALUE;
        }
        if (model2.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return model.compareToIgnoreCase(model2);
    }
}
