package com.tplink.iot.view.quicksetup.sub.common;

import androidx.annotation.NonNull;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplink.libtpnetwork.enumerate.EnumSubDeviceCategory;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SENSOR_OTHER' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class SubDeviceModel implements Serializable {
    private static final /* synthetic */ SubDeviceModel[] $VALUES;
    public static final SubDeviceModel BUTTON_S200B;
    public static final SubDeviceModel BUTTON_S200D;
    public static final SubDeviceModel CAMERA_C400;
    public static final SubDeviceModel CAMERA_C420;
    public static final SubDeviceModel CAMERA_DOORBELL_D230;
    public static final SubDeviceModel DOORBELL_D200;
    public static final SubDeviceModel SENSOR_OTHER;
    public static final SubDeviceModel SENSOR_T100;
    public static final SubDeviceModel SENSOR_T110;
    public static final SubDeviceModel SENSOR_T300;
    public static final SubDeviceModel SENSOR_T310;
    public static final SubDeviceModel SENSOR_T315;
    public static final SubDeviceModel SWITCH_S210;
    public static final SubDeviceModel SWITCH_S220;

    @Deprecated
    public static final SubDeviceModel TRV_E100;
    public static final SubDeviceModel TRV_KE100;
    public static final SubDeviceModel TRV_KE110;
    private static final Map<String, List<String>> sSubCategoryModelMap;
    private static final Map<String, List<String>> sSubCategoryModelMapKasa;
    private final String category;
    private final EnumIoTCategory enumIoTCategory;
    private final boolean isKasa;
    private final String value;

    static {
        EnumIoTCategory enumIoTCategory = EnumIoTCategory.SUBG_TRIGGER_MOTION_SENSOR;
        SubDeviceModel subDeviceModel = new SubDeviceModel("SENSOR_OTHER", 0, "Other", "all", enumIoTCategory);
        SENSOR_OTHER = subDeviceModel;
        EnumSubDeviceCategory enumSubDeviceCategory = EnumSubDeviceCategory.SUBG_TRIGGER;
        SubDeviceModel subDeviceModel2 = new SubDeviceModel("SENSOR_T100", 1, "T100", enumSubDeviceCategory.getCategory(), enumIoTCategory);
        SENSOR_T100 = subDeviceModel2;
        SubDeviceModel subDeviceModel3 = new SubDeviceModel("SENSOR_T110", 2, "T110", enumSubDeviceCategory.getCategory(), EnumIoTCategory.SUBG_TRIGGER_CONTACT_SENSOR);
        SENSOR_T110 = subDeviceModel3;
        SubDeviceModel subDeviceModel4 = new SubDeviceModel("SENSOR_T300", 3, "T300", enumSubDeviceCategory.getCategory(), EnumIoTCategory.SUBG_TRIGGER_WATER_LEAK_SENSOR);
        SENSOR_T300 = subDeviceModel4;
        String category = enumSubDeviceCategory.getCategory();
        EnumIoTCategory enumIoTCategory2 = EnumIoTCategory.SUBG_TRIGGER_TEMP_HMDT_SENSOR;
        SubDeviceModel subDeviceModel5 = new SubDeviceModel("SENSOR_T310", 4, "T310", category, enumIoTCategory2);
        SENSOR_T310 = subDeviceModel5;
        SubDeviceModel subDeviceModel6 = new SubDeviceModel("SENSOR_T315", 5, "T315", enumSubDeviceCategory.getCategory(), enumIoTCategory2);
        SENSOR_T315 = subDeviceModel6;
        String category2 = enumSubDeviceCategory.getCategory();
        EnumIoTCategory enumIoTCategory3 = EnumIoTCategory.SUBG_TRIGGER_BUTTON;
        SubDeviceModel subDeviceModel7 = new SubDeviceModel("BUTTON_S200B", 6, "S200B", category2, enumIoTCategory3);
        BUTTON_S200B = subDeviceModel7;
        SubDeviceModel subDeviceModel8 = new SubDeviceModel("BUTTON_S200D", 7, "S200D", enumSubDeviceCategory.getCategory(), enumIoTCategory3);
        BUTTON_S200D = subDeviceModel8;
        EnumSubDeviceCategory enumSubDeviceCategory2 = EnumSubDeviceCategory.SUBG_PLUGSWITCH;
        String category3 = enumSubDeviceCategory2.getCategory();
        EnumIoTCategory enumIoTCategory4 = EnumIoTCategory.SUBG_PLUGSWITCH_SWITCH;
        SubDeviceModel subDeviceModel9 = new SubDeviceModel("SWITCH_S220", 8, "S220", category3, enumIoTCategory4);
        SWITCH_S220 = subDeviceModel9;
        SubDeviceModel subDeviceModel10 = new SubDeviceModel("SWITCH_S210", 9, "S210", enumSubDeviceCategory2.getCategory(), enumIoTCategory4);
        SWITCH_S210 = subDeviceModel10;
        EnumSubDeviceCategory enumSubDeviceCategory3 = EnumSubDeviceCategory.SUBG_TRV;
        String category4 = enumSubDeviceCategory3.getCategory();
        EnumIoTCategory enumIoTCategory5 = EnumIoTCategory.SUBG_TRV;
        SubDeviceModel subDeviceModel11 = new SubDeviceModel("TRV_E100", 10, "E100", category4, enumIoTCategory5);
        TRV_E100 = subDeviceModel11;
        EnumSubDeviceCategory enumSubDeviceCategory4 = EnumSubDeviceCategory.IPCAMERA;
        String category5 = enumSubDeviceCategory4.getCategory();
        EnumIoTCategory enumIoTCategory6 = EnumIoTCategory.CAMERA;
        SubDeviceModel subDeviceModel12 = new SubDeviceModel("CAMERA_C420", 11, "C420", category5, enumIoTCategory6);
        CAMERA_C420 = subDeviceModel12;
        SubDeviceModel subDeviceModel13 = new SubDeviceModel("CAMERA_C400", 12, "C400", enumSubDeviceCategory4.getCategory(), enumIoTCategory6);
        CAMERA_C400 = subDeviceModel13;
        String category6 = enumSubDeviceCategory4.getCategory();
        EnumIoTCategory enumIoTCategory7 = EnumIoTCategory.TAPODOORBELL;
        SubDeviceModel subDeviceModel14 = new SubDeviceModel("CAMERA_DOORBELL_D230", 13, "D230", category6, enumIoTCategory7);
        CAMERA_DOORBELL_D230 = subDeviceModel14;
        SubDeviceModel subDeviceModel15 = new SubDeviceModel("DOORBELL_D200", 14, "D200", enumSubDeviceCategory4.getCategory(), enumIoTCategory7);
        DOORBELL_D200 = subDeviceModel15;
        SubDeviceModel subDeviceModel16 = new SubDeviceModel("TRV_KE100", 15, DeviceRegistry.Energy.KE100, enumSubDeviceCategory3.getCategory(), enumIoTCategory5, true);
        TRV_KE100 = subDeviceModel16;
        SubDeviceModel subDeviceModel17 = new SubDeviceModel("TRV_KE110", 16, DeviceRegistry.Energy.KE110, enumSubDeviceCategory3.getCategory(), enumIoTCategory5, true);
        TRV_KE110 = subDeviceModel17;
        $VALUES = new SubDeviceModel[]{subDeviceModel, subDeviceModel2, subDeviceModel3, subDeviceModel4, subDeviceModel5, subDeviceModel6, subDeviceModel7, subDeviceModel8, subDeviceModel9, subDeviceModel10, subDeviceModel11, subDeviceModel12, subDeviceModel13, subDeviceModel14, subDeviceModel15, subDeviceModel16, subDeviceModel17};
        sSubCategoryModelMap = new HashMap();
        for (SubDeviceModel subDeviceModel18 : values()) {
            if (!subDeviceModel18.isKasa && !filterModel(subDeviceModel18)) {
                String str = subDeviceModel18.category;
                Map<String, List<String>> map = sSubCategoryModelMap;
                List<String> arrayList = map.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(str, arrayList);
                }
                arrayList.add(subDeviceModel18.value);
            }
        }
        sSubCategoryModelMapKasa = new HashMap();
        for (SubDeviceModel subDeviceModel19 : values()) {
            if (subDeviceModel19.isKasa || isKasaSupportedTapoSensorModel(subDeviceModel19)) {
                String str2 = subDeviceModel19.category;
                Map<String, List<String>> map2 = sSubCategoryModelMapKasa;
                List<String> arrayList2 = map2.get(str2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    map2.put(str2, arrayList2);
                }
                arrayList2.add(subDeviceModel19.value);
            }
        }
    }

    private SubDeviceModel(String str, int i11, String str2, String str3, EnumIoTCategory enumIoTCategory) {
        this.value = str2;
        this.category = str3;
        this.enumIoTCategory = enumIoTCategory;
        this.isKasa = false;
    }

    private static boolean filterModel(SubDeviceModel subDeviceModel) {
        return false;
    }

    public static SubDeviceModel fromValue(String str) {
        if (str == null) {
            return SENSOR_OTHER;
        }
        if (str.matches(".*\\(.*\\)$")) {
            str = str.substring(0, str.indexOf("("));
        } else if (str.contains(SSLClient.WHITE_SPACE)) {
            str = str.substring(0, str.indexOf(SSLClient.WHITE_SPACE));
        }
        for (SubDeviceModel subDeviceModel : values()) {
            if (subDeviceModel.value.equalsIgnoreCase(str)) {
                return subDeviceModel;
            }
        }
        return SENSOR_OTHER;
    }

    public static List<String> getOrEmptyModelList(String str) {
        List<String> list = sSubCategoryModelMap.get(str);
        return list != null ? list : new ArrayList();
    }

    public static List<String> getOrEmptyModelListForKasa(String str) {
        List<String> list = sSubCategoryModelMapKasa.get(str);
        return list != null ? list : new ArrayList();
    }

    private static boolean isKasaSupportedTapoSensorModel(SubDeviceModel subDeviceModel) {
        if (subDeviceModel == null || subDeviceModel.value() == null) {
            return false;
        }
        return isKasaSupportedTapoSensorModel(subDeviceModel.value());
    }

    public static SubDeviceModel valueOf(String str) {
        return (SubDeviceModel) Enum.valueOf(SubDeviceModel.class, str);
    }

    public static SubDeviceModel[] values() {
        return (SubDeviceModel[]) $VALUES.clone();
    }

    public String getCategory() {
        return this.category;
    }

    public EnumIoTCategory getEnumIoTCategory() {
        return this.enumIoTCategory;
    }

    public boolean isCamera() {
        EnumSubDeviceCategory enumSubDeviceCategoryFromString = EnumSubDeviceCategory.fromString(this.category);
        return enumSubDeviceCategoryFromString != null && enumSubDeviceCategoryFromString.isCameraKind();
    }

    public boolean isKasa() {
        return this.isKasa;
    }

    public boolean isSubgTRV() {
        return EnumSubDeviceCategory.SUBG_TRV.getCategory().equalsIgnoreCase(this.category);
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return value();
    }

    public String value() {
        return this.value;
    }

    public static boolean isKasaSupportedTapoSensorModel(String str) {
        return "T100".equals(str) || "T110".equals(str) || "T300".equals(str) || "T310".equals(str) || "T315".equals(str) || "S200B".equals(str) || "S200D".equals(str);
    }

    private SubDeviceModel(String str, int i11, String str2, String str3, EnumIoTCategory enumIoTCategory, boolean z11) {
        this.value = str2;
        this.category = str3;
        this.enumIoTCategory = enumIoTCategory;
        this.isKasa = z11;
    }
}
