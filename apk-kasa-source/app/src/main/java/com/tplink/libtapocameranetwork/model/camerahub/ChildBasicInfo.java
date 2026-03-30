package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\bV\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010 \u001a\u00020\u001a\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010#\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010$J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0012HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0015HÆ\u0003J\t\u0010U\u001a\u00020\u0015HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u001aHÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0015HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00109J\t\u0010_\u001a\u00020\u001aHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010a\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010(J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003JÊ\u0002\u0010j\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00152\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010 \u001a\u00020\u001a2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010kJ\u0013\u0010l\u001a\u00020\u00152\b\u0010m\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010n\u001a\u00020\u001aHÖ\u0001J\t\u0010o\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\"\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0016\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0016\u0010\u001c\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\u0019\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0011\u00106\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b6\u0010-R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u001a\u0010#\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b=\u0010(R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010&R\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b?\u0010-R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010&R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010&R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010&R\u0011\u0010 \u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bE\u0010/R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010&R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010&R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010&R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bK\u0010-¨\u0006p"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/ChildBasicInfo;", "", "deviceId", "", "parentDeviceId", "parentLinkType", "type", "model", "alias", "avatar", Device.DEVICE_NAME, "softwareVer", "hardwareVer", "mac", "category", Device.HARDWARE_ID, Device.OEM_ID, "systemTime", "", "ledStatus", "updating", "", IoTSubDevice.STATUS_ONLINE, "firmwareStatus", "power", "batteryPercent", "", "batteryCharging", "batteryOverheated", "powerSaveMode", "powerSaveStatus", "lowBattery", "rssi", "status", "antiTheftStatus", "noRtspConstrain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAlias", "()Ljava/lang/String;", "getAntiTheftStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAvatar", "getBatteryCharging", "getBatteryOverheated", "()Z", "getBatteryPercent", "()I", "getCategory", "getDeviceId", "getDeviceName", "getFirmwareStatus", "getHardwareId", "getHardwareVer", "isCamera", "getLedStatus", "getLowBattery", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMac", "getModel", "getNoRtspConstrain", "getOemId", "getOnline", "getParentDeviceId", "getParentLinkType", "getPower", AbstractCamera.getPowerSaveMode, "getPowerSaveStatus", "getRssi", "getSoftwareVer", "getStatus", "getSystemTime", "()J", "getType", "getUpdating", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/camerahub/ChildBasicInfo;", "equals", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ChildBasicInfo {
    private final String alias;

    @c("anti_theft_status")
    private final Integer antiTheftStatus;
    private final String avatar;

    @c("battery_charging")
    private final String batteryCharging;

    @c("battery_overheated")
    private final boolean batteryOverheated;

    @c("battery_percent")
    private final int batteryPercent;
    private final String category;

    @c("device_id")
    private final String deviceId;

    @c("device_name")
    private final String deviceName;

    @c("firmware_status")
    private final String firmwareStatus;

    @c("hw_id")
    private final String hardwareId;

    @c("hw_ver")
    private final String hardwareVer;

    @c("led_status")
    private final String ledStatus;

    @c(EnumTRVState.TRV_LOW_BATTERY)
    private final Boolean lowBattery;
    private final String mac;

    @c("device_model")
    private final String model;

    @c("no_rtsp_constrain")
    private final Integer noRtspConstrain;

    @c("oem_id")
    private final String oemId;
    private final boolean online;

    @c("parent_device_id")
    private final String parentDeviceId;

    @c("parent_link_type")
    private final String parentLinkType;
    private final String power;

    @c("power_save_mode")
    private final String powerSaveMode;

    @c("power_save_status")
    private final String powerSaveStatus;
    private final int rssi;

    @c("sw_ver")
    private final String softwareVer;
    private final String status;

    @c("system_time")
    private final long systemTime;

    @c("device_type")
    private final String type;
    private final boolean updating;

    public ChildBasicInfo(String deviceId, String parentDeviceId, String str, String type, String model, String alias, String avatar, String str2, String softwareVer, String hardwareVer, String mac, String category, String hardwareId, String oemId, long j11, String ledStatus, boolean z11, boolean z12, String firmwareStatus, String power, int i11, String batteryCharging, boolean z13, String str3, String str4, Boolean bool, int i12, String str5, Integer num, Integer num2) {
        j.h(deviceId, "deviceId");
        j.h(parentDeviceId, "parentDeviceId");
        j.h(type, "type");
        j.h(model, "model");
        j.h(alias, "alias");
        j.h(avatar, "avatar");
        j.h(softwareVer, "softwareVer");
        j.h(hardwareVer, "hardwareVer");
        j.h(mac, "mac");
        j.h(category, "category");
        j.h(hardwareId, "hardwareId");
        j.h(oemId, "oemId");
        j.h(ledStatus, "ledStatus");
        j.h(firmwareStatus, "firmwareStatus");
        j.h(power, "power");
        j.h(batteryCharging, "batteryCharging");
        this.deviceId = deviceId;
        this.parentDeviceId = parentDeviceId;
        this.parentLinkType = str;
        this.type = type;
        this.model = model;
        this.alias = alias;
        this.avatar = avatar;
        this.deviceName = str2;
        this.softwareVer = softwareVer;
        this.hardwareVer = hardwareVer;
        this.mac = mac;
        this.category = category;
        this.hardwareId = hardwareId;
        this.oemId = oemId;
        this.systemTime = j11;
        this.ledStatus = ledStatus;
        this.updating = z11;
        this.online = z12;
        this.firmwareStatus = firmwareStatus;
        this.power = power;
        this.batteryPercent = i11;
        this.batteryCharging = batteryCharging;
        this.batteryOverheated = z13;
        this.powerSaveMode = str3;
        this.powerSaveStatus = str4;
        this.lowBattery = bool;
        this.rssi = i12;
        this.status = str5;
        this.antiTheftStatus = num;
        this.noRtspConstrain = num2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getHardwareId() {
        return this.hardwareId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOemId() {
        return this.oemId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getSystemTime() {
        return this.systemTime;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLedStatus() {
        return this.ledStatus;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getUpdating() {
        return this.updating;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getOnline() {
        return this.online;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getFirmwareStatus() {
        return this.firmwareStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentDeviceId() {
        return this.parentDeviceId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPower() {
        return this.power;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getBatteryPercent() {
        return this.batteryPercent;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getBatteryCharging() {
        return this.batteryCharging;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getBatteryOverheated() {
        return this.batteryOverheated;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPowerSaveMode() {
        return this.powerSaveMode;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getPowerSaveStatus() {
        return this.powerSaveStatus;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Boolean getLowBattery() {
        return this.lowBattery;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getRssi() {
        return this.rssi;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Integer getAntiTheftStatus() {
        return this.antiTheftStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParentLinkType() {
        return this.parentLinkType;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Integer getNoRtspConstrain() {
        return this.noRtspConstrain;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSoftwareVer() {
        return this.softwareVer;
    }

    public final ChildBasicInfo copy(String deviceId, String parentDeviceId, String parentLinkType, String type, String model, String alias, String avatar, String deviceName, String softwareVer, String hardwareVer, String mac, String category, String hardwareId, String oemId, long systemTime, String ledStatus, boolean updating, boolean online, String firmwareStatus, String power, int batteryPercent, String batteryCharging, boolean batteryOverheated, String powerSaveMode, String powerSaveStatus, Boolean lowBattery, int rssi, String status, Integer antiTheftStatus, Integer noRtspConstrain) {
        j.h(deviceId, "deviceId");
        j.h(parentDeviceId, "parentDeviceId");
        j.h(type, "type");
        j.h(model, "model");
        j.h(alias, "alias");
        j.h(avatar, "avatar");
        j.h(softwareVer, "softwareVer");
        j.h(hardwareVer, "hardwareVer");
        j.h(mac, "mac");
        j.h(category, "category");
        j.h(hardwareId, "hardwareId");
        j.h(oemId, "oemId");
        j.h(ledStatus, "ledStatus");
        j.h(firmwareStatus, "firmwareStatus");
        j.h(power, "power");
        j.h(batteryCharging, "batteryCharging");
        return new ChildBasicInfo(deviceId, parentDeviceId, parentLinkType, type, model, alias, avatar, deviceName, softwareVer, hardwareVer, mac, category, hardwareId, oemId, systemTime, ledStatus, updating, online, firmwareStatus, power, batteryPercent, batteryCharging, batteryOverheated, powerSaveMode, powerSaveStatus, lowBattery, rssi, status, antiTheftStatus, noRtspConstrain);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildBasicInfo)) {
            return false;
        }
        ChildBasicInfo childBasicInfo = (ChildBasicInfo) other;
        return j.c(this.deviceId, childBasicInfo.deviceId) && j.c(this.parentDeviceId, childBasicInfo.parentDeviceId) && j.c(this.parentLinkType, childBasicInfo.parentLinkType) && j.c(this.type, childBasicInfo.type) && j.c(this.model, childBasicInfo.model) && j.c(this.alias, childBasicInfo.alias) && j.c(this.avatar, childBasicInfo.avatar) && j.c(this.deviceName, childBasicInfo.deviceName) && j.c(this.softwareVer, childBasicInfo.softwareVer) && j.c(this.hardwareVer, childBasicInfo.hardwareVer) && j.c(this.mac, childBasicInfo.mac) && j.c(this.category, childBasicInfo.category) && j.c(this.hardwareId, childBasicInfo.hardwareId) && j.c(this.oemId, childBasicInfo.oemId) && this.systemTime == childBasicInfo.systemTime && j.c(this.ledStatus, childBasicInfo.ledStatus) && this.updating == childBasicInfo.updating && this.online == childBasicInfo.online && j.c(this.firmwareStatus, childBasicInfo.firmwareStatus) && j.c(this.power, childBasicInfo.power) && this.batteryPercent == childBasicInfo.batteryPercent && j.c(this.batteryCharging, childBasicInfo.batteryCharging) && this.batteryOverheated == childBasicInfo.batteryOverheated && j.c(this.powerSaveMode, childBasicInfo.powerSaveMode) && j.c(this.powerSaveStatus, childBasicInfo.powerSaveStatus) && j.c(this.lowBattery, childBasicInfo.lowBattery) && this.rssi == childBasicInfo.rssi && j.c(this.status, childBasicInfo.status) && j.c(this.antiTheftStatus, childBasicInfo.antiTheftStatus) && j.c(this.noRtspConstrain, childBasicInfo.noRtspConstrain);
    }

    public final String getAlias() {
        return this.alias;
    }

    public final Integer getAntiTheftStatus() {
        return this.antiTheftStatus;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBatteryCharging() {
        return this.batteryCharging;
    }

    public final boolean getBatteryOverheated() {
        return this.batteryOverheated;
    }

    public final int getBatteryPercent() {
        return this.batteryPercent;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getFirmwareStatus() {
        return this.firmwareStatus;
    }

    public final String getHardwareId() {
        return this.hardwareId;
    }

    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    public final String getLedStatus() {
        return this.ledStatus;
    }

    public final Boolean getLowBattery() {
        return this.lowBattery;
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getModel() {
        return this.model;
    }

    public final Integer getNoRtspConstrain() {
        return this.noRtspConstrain;
    }

    public final String getOemId() {
        return this.oemId;
    }

    public final boolean getOnline() {
        return this.online;
    }

    public final String getParentDeviceId() {
        return this.parentDeviceId;
    }

    public final String getParentLinkType() {
        return this.parentLinkType;
    }

    public final String getPower() {
        return this.power;
    }

    public final String getPowerSaveMode() {
        return this.powerSaveMode;
    }

    public final String getPowerSaveStatus() {
        return this.powerSaveStatus;
    }

    public final int getRssi() {
        return this.rssi;
    }

    public final String getSoftwareVer() {
        return this.softwareVer;
    }

    public final String getStatus() {
        return this.status;
    }

    public final long getSystemTime() {
        return this.systemTime;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean getUpdating() {
        return this.updating;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v32, types: [int] */
    /* JADX WARN: Type inference failed for: r1v34, types: [int] */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public int hashCode() {
        int iHashCode = ((this.deviceId.hashCode() * 31) + this.parentDeviceId.hashCode()) * 31;
        String str = this.parentLinkType;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31) + this.model.hashCode()) * 31) + this.alias.hashCode()) * 31) + this.avatar.hashCode()) * 31;
        String str2 = this.deviceName;
        int iHashCode3 = (((((((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.softwareVer.hashCode()) * 31) + this.hardwareVer.hashCode()) * 31) + this.mac.hashCode()) * 31) + this.category.hashCode()) * 31) + this.hardwareId.hashCode()) * 31) + this.oemId.hashCode()) * 31) + Long.hashCode(this.systemTime)) * 31) + this.ledStatus.hashCode()) * 31;
        boolean z11 = this.updating;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode3 + r12) * 31;
        boolean z12 = this.online;
        ?? r13 = z12;
        if (z12) {
            r13 = 1;
        }
        int iHashCode4 = (((((((((i11 + r13) * 31) + this.firmwareStatus.hashCode()) * 31) + this.power.hashCode()) * 31) + Integer.hashCode(this.batteryPercent)) * 31) + this.batteryCharging.hashCode()) * 31;
        boolean z13 = this.batteryOverheated;
        int i12 = (iHashCode4 + (z13 ? 1 : z13)) * 31;
        String str3 = this.powerSaveMode;
        int iHashCode5 = (i12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.powerSaveStatus;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.lowBattery;
        int iHashCode7 = (((iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31) + Integer.hashCode(this.rssi)) * 31;
        String str5 = this.status;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.antiTheftStatus;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.noRtspConstrain;
        return iHashCode9 + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean isCamera() {
        return yc0.c.j(this.type);
    }

    public String toString() {
        return "ChildBasicInfo(deviceId=" + this.deviceId + ", parentDeviceId=" + this.parentDeviceId + ", parentLinkType=" + this.parentLinkType + ", type=" + this.type + ", model=" + this.model + ", alias=" + this.alias + ", avatar=" + this.avatar + ", deviceName=" + this.deviceName + ", softwareVer=" + this.softwareVer + ", hardwareVer=" + this.hardwareVer + ", mac=" + this.mac + ", category=" + this.category + ", hardwareId=" + this.hardwareId + ", oemId=" + this.oemId + ", systemTime=" + this.systemTime + ", ledStatus=" + this.ledStatus + ", updating=" + this.updating + ", online=" + this.online + ", firmwareStatus=" + this.firmwareStatus + ", power=" + this.power + ", batteryPercent=" + this.batteryPercent + ", batteryCharging=" + this.batteryCharging + ", batteryOverheated=" + this.batteryOverheated + ", powerSaveMode=" + this.powerSaveMode + ", powerSaveStatus=" + this.powerSaveStatus + ", lowBattery=" + this.lowBattery + ", rssi=" + this.rssi + ", status=" + this.status + ", antiTheftStatus=" + this.antiTheftStatus + ", noRtspConstrain=" + this.noRtspConstrain + ')';
    }
}
