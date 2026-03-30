package com.tplink.iot.view.smart.utils;

import com.tplink.iot.view.smart.model.EnumDeviceSmartClassifyType;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;

/* JADX INFO: compiled from: SmartDefine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0005R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0005\u0012\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0005R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0005R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0005R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0005R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0005R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0005\u0012\u0004\b\u001a\u0010\fR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0005¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/view/smart/utils/b;", "", "", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "b", "Ljava/util/List;", "DeviceTriggerDeviceTypeList", "", "c", "DeviceTriggerCategoryList", "d", "getSortedDeviceTriggerCategoryList$annotations", "()V", "SortedDeviceTriggerCategoryList", "Lcom/tplink/iot/view/smart/model/EnumDeviceSmartClassifyType;", "e", "SortedDeviceTriggerClassifyTypeList", "f", "SortedDeviceTriggerClassifyTypeListKasaBuild", "g", "AutoOffTimerDeviceTypeList", "h", "DeviceActionDeviceTypeList", "i", "DeviceActionCategoryList", "j", "getSortedDeviceActionCategoryList$annotations", "SortedDeviceActionCategoryList", "k", "SortedDeviceActionClassifyTypeList", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f57751a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final List<EnumDeviceType> DeviceTriggerDeviceTypeList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final List<String> DeviceTriggerCategoryList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final List<String> SortedDeviceTriggerCategoryList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final List<EnumDeviceSmartClassifyType> SortedDeviceTriggerClassifyTypeList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final List<EnumDeviceSmartClassifyType> SortedDeviceTriggerClassifyTypeListKasaBuild;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final List<EnumDeviceType> AutoOffTimerDeviceTypeList;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final List<EnumDeviceType> DeviceActionDeviceTypeList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final List<String> DeviceActionCategoryList;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final List<String> SortedDeviceActionCategoryList;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final List<EnumDeviceSmartClassifyType> SortedDeviceActionClassifyTypeList;

    static {
        EnumDeviceType enumDeviceType = EnumDeviceType.TAPO_CAMERA;
        EnumDeviceType enumDeviceType2 = EnumDeviceType.TAPO_DOORBELL;
        EnumDeviceType enumDeviceType3 = EnumDeviceType.KASA_PLUG;
        EnumDeviceType enumDeviceType4 = EnumDeviceType.TAPO_REMODEL_KASA_HUB;
        EnumDeviceType enumDeviceType5 = EnumDeviceType.TAPO_REMODEL_KASA_ENERGY;
        EnumDeviceType enumDeviceType6 = EnumDeviceType.TAPO_HUB;
        EnumDeviceType enumDeviceType7 = EnumDeviceType.TAPO_SWITCH;
        EnumDeviceType enumDeviceType8 = EnumDeviceType.TAPO_REMODEL_KASA_SWITCH;
        EnumDeviceType enumDeviceType9 = EnumDeviceType.ROBOVAC;
        List<EnumDeviceType> listN = r.n(enumDeviceType, enumDeviceType2, EnumDeviceType.KASA_CAMERA, enumDeviceType3, enumDeviceType4, enumDeviceType5, enumDeviceType6, EnumDeviceType.TAPO_SENSOR, enumDeviceType7, enumDeviceType8, enumDeviceType9);
        EnumDeviceType enumDeviceType10 = EnumDeviceType.KASA_BULB;
        listN.addAll(q.d(enumDeviceType10));
        EnumDeviceType enumDeviceType11 = EnumDeviceType.TAPO_PLUG;
        EnumDeviceType enumDeviceType12 = EnumDeviceType.TAPO_REMODEL_KASA_PLUG;
        EnumDeviceType enumDeviceType13 = EnumDeviceType.TAPO_BULB;
        listN.addAll(r.l(enumDeviceType11, enumDeviceType12, enumDeviceType13, enumDeviceType12));
        DeviceTriggerDeviceTypeList = listN;
        EnumIoTCategory enumIoTCategory = EnumIoTCategory.CAMERA;
        EnumIoTCategory enumIoTCategory2 = EnumIoTCategory.TAPODOORBELL;
        EnumIoTCategory enumIoTCategory3 = EnumIoTCategory.SWITCH;
        EnumIoTCategory enumIoTCategory4 = EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER;
        EnumIoTCategory enumIoTCategory5 = EnumIoTCategory.KASA_SWITCH_STRIP_SUB_FAN;
        EnumIoTCategory enumIoTCategory6 = EnumIoTCategory.HUB;
        EnumIoTCategory enumIoTCategory7 = EnumIoTCategory.SUBG_TRIGGER_MOTION_SENSOR;
        EnumIoTCategory enumIoTCategory8 = EnumIoTCategory.SUBG_TRIGGER_CONTACT_SENSOR;
        EnumIoTCategory enumIoTCategory9 = EnumIoTCategory.SUBG_TRIGGER_WATER_LEAK_SENSOR;
        EnumIoTCategory enumIoTCategory10 = EnumIoTCategory.SUBG_TRIGGER_TEMP_HMDT_SENSOR;
        EnumIoTCategory enumIoTCategory11 = EnumIoTCategory.SUBG_TRIGGER_BUTTON;
        EnumIoTCategory enumIoTCategory12 = EnumIoTCategory.SUBG_PLUGSWITCH_SWITCH;
        EnumIoTCategory enumIoTCategory13 = EnumIoTCategory.SUBG_TRV;
        EnumIoTCategory enumIoTCategory14 = EnumIoTCategory.ROBOT_VAC;
        List<String> listN2 = r.n(enumIoTCategory.value(), enumIoTCategory2.value(), enumIoTCategory3.value(), enumIoTCategory4.value(), enumIoTCategory5.value(), enumIoTCategory6.value(), enumIoTCategory7.value(), enumIoTCategory8.value(), enumIoTCategory9.value(), enumIoTCategory10.value(), enumIoTCategory11.value(), enumIoTCategory12.value(), enumIoTCategory13.value(), enumIoTCategory14.value());
        EnumIoTCategory enumIoTCategory15 = EnumIoTCategory.PLUG;
        listN2.addAll(q.d(enumIoTCategory15.value()));
        EnumIoTCategory enumIoTCategory16 = EnumIoTCategory.LIGHT;
        EnumIoTCategory enumIoTCategory17 = EnumIoTCategory.LIGHT_STRIP;
        EnumIoTCategory enumIoTCategory18 = EnumIoTCategory.PLUG_POWER_STRIP;
        EnumIoTCategory enumIoTCategory19 = EnumIoTCategory.PLUG_POWER_STRIP_SUB_PLUG;
        listN2.addAll(r.l(enumIoTCategory15.value(), enumIoTCategory16.value(), enumIoTCategory17.value(), enumIoTCategory18.value(), enumIoTCategory19.value()));
        DeviceTriggerCategoryList = listN2;
        SortedDeviceTriggerCategoryList = r.l(enumIoTCategory8.value(), enumIoTCategory7.value(), enumIoTCategory9.value(), enumIoTCategory10.value(), enumIoTCategory11.value(), enumIoTCategory.value(), enumIoTCategory2.value(), enumIoTCategory6.value(), enumIoTCategory13.value(), enumIoTCategory16.value(), enumIoTCategory17.value(), enumIoTCategory15.value(), enumIoTCategory12.value(), enumIoTCategory3.value(), enumIoTCategory14.value());
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType = EnumDeviceSmartClassifyType.CONTACT_SENSOR;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType2 = EnumDeviceSmartClassifyType.MOTION_SENSOR;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType3 = EnumDeviceSmartClassifyType.WATER_LEAK_SENSOR;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType4 = EnumDeviceSmartClassifyType.TEMP_HMDT_SENSOR;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType5 = EnumDeviceSmartClassifyType.BUTTON;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType6 = EnumDeviceSmartClassifyType.HUB;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType7 = EnumDeviceSmartClassifyType.TRV;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType8 = EnumDeviceSmartClassifyType.LIGHT;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType9 = EnumDeviceSmartClassifyType.LIGHT_STRIP;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType10 = EnumDeviceSmartClassifyType.PLUG;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType11 = EnumDeviceSmartClassifyType.SWITCH;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType12 = EnumDeviceSmartClassifyType.CAMERA;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType13 = EnumDeviceSmartClassifyType.DOORBELL;
        EnumDeviceSmartClassifyType enumDeviceSmartClassifyType14 = EnumDeviceSmartClassifyType.ROBOT_VAC;
        SortedDeviceTriggerClassifyTypeList = r.l(enumDeviceSmartClassifyType, enumDeviceSmartClassifyType2, enumDeviceSmartClassifyType3, enumDeviceSmartClassifyType4, enumDeviceSmartClassifyType5, enumDeviceSmartClassifyType6, enumDeviceSmartClassifyType7, enumDeviceSmartClassifyType8, enumDeviceSmartClassifyType9, enumDeviceSmartClassifyType10, enumDeviceSmartClassifyType11, enumDeviceSmartClassifyType12, enumDeviceSmartClassifyType13, enumDeviceSmartClassifyType14);
        SortedDeviceTriggerClassifyTypeListKasaBuild = r.l(enumDeviceSmartClassifyType, enumDeviceSmartClassifyType2, enumDeviceSmartClassifyType3, enumDeviceSmartClassifyType4, enumDeviceSmartClassifyType5, enumDeviceSmartClassifyType12, enumDeviceSmartClassifyType13, enumDeviceSmartClassifyType6, enumDeviceSmartClassifyType7, enumDeviceSmartClassifyType8, enumDeviceSmartClassifyType9, enumDeviceSmartClassifyType10, enumDeviceSmartClassifyType11, enumDeviceSmartClassifyType14);
        AutoOffTimerDeviceTypeList = r.l(enumDeviceType3, enumDeviceType12, enumDeviceType10);
        DeviceActionDeviceTypeList = r.n(enumDeviceType11, enumDeviceType12, enumDeviceType13, enumDeviceType, enumDeviceType2, enumDeviceType6, enumDeviceType7, enumDeviceType8, enumDeviceType9, enumDeviceType4, enumDeviceType5, enumDeviceType3, enumDeviceType10);
        EnumIoTCategory enumIoTCategory20 = EnumIoTCategory.PLUG_POWER_STRIP_SUB_BULB;
        DeviceActionCategoryList = r.n(enumIoTCategory15.value(), enumIoTCategory18.value(), enumIoTCategory19.value(), enumIoTCategory20.value(), enumIoTCategory16.value(), enumIoTCategory17.value(), enumIoTCategory.value(), enumIoTCategory2.value(), enumIoTCategory3.value(), enumIoTCategory4.value(), enumIoTCategory5.value(), enumIoTCategory6.value(), enumIoTCategory12.value(), enumIoTCategory14.value(), enumIoTCategory13.value());
        SortedDeviceActionCategoryList = r.l(enumIoTCategory16.value(), enumIoTCategory20.value(), enumIoTCategory17.value(), enumIoTCategory15.value(), enumIoTCategory18.value(), enumIoTCategory19.value(), enumIoTCategory6.value(), enumIoTCategory12.value(), enumIoTCategory3.value(), enumIoTCategory4.value(), enumIoTCategory5.value(), enumIoTCategory13.value(), enumIoTCategory.value(), enumIoTCategory2.value(), enumIoTCategory14.value());
        SortedDeviceActionClassifyTypeList = r.l(enumDeviceSmartClassifyType8, enumDeviceSmartClassifyType9, enumDeviceSmartClassifyType10, enumDeviceSmartClassifyType6, enumDeviceSmartClassifyType11, enumDeviceSmartClassifyType7, enumDeviceSmartClassifyType12, enumDeviceSmartClassifyType13, enumDeviceSmartClassifyType14);
    }

    private b() {
    }
}
