package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.bean.common.Base64TypeAdapter;
import z3.b;

/* JADX INFO: loaded from: classes4.dex */
public class ThingInfo {
    private String appServerUrl;
    private String avatarUrl;
    private String category;
    private String cloudGatewayUrl;
    private String cloudGatewayUrlV2;
    private boolean commonDevice;
    private boolean crossRegion;
    private String deviceName;
    private String deviceType;
    private String edgeThingName;
    private String familyId;
    private String fwId;
    private String fwVer;
    private String hwId;
    private String hwVer;
    private boolean isSubThing;
    private String mac;
    private String model;

    @b(Base64TypeAdapter.class)
    private String nickname;
    private String oemId;
    private int onboardingTime;
    private String originalThingName;
    private String pcAppServerUrl;
    private int position;
    private String region;
    private int role;
    private String roomId;
    private int slotNumber;
    private int status;
    private String thingModelId;
    private String thingName;

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getCategory() {
        return this.category;
    }

    public String getCloudGatewayUrl() {
        return this.cloudGatewayUrl;
    }

    public String getCloudGatewayUrlV2() {
        return this.cloudGatewayUrlV2;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getEdgeThingName() {
        return this.edgeThingName;
    }

    public String getFamilyId() {
        return this.familyId;
    }

    public String getFwId() {
        return this.fwId;
    }

    public String getFwVer() {
        return this.fwVer;
    }

    public String getHwId() {
        return this.hwId;
    }

    public String getHwVer() {
        return this.hwVer;
    }

    public String getMac() {
        return this.mac;
    }

    public String getModel() {
        return this.model;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getOemId() {
        return this.oemId;
    }

    public int getOnboardingTime() {
        return this.onboardingTime;
    }

    public String getOriginalThingName() {
        return this.originalThingName;
    }

    public String getPcAppServerUrl() {
        return this.pcAppServerUrl;
    }

    public int getPosition() {
        return this.position;
    }

    public String getRegion() {
        return this.region;
    }

    public int getRole() {
        return this.role;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public int getSlotNumber() {
        return this.slotNumber;
    }

    public int getStatus() {
        return this.status;
    }

    public String getThingModelId() {
        return this.thingModelId;
    }

    public String getThingName() {
        return this.thingName;
    }

    public boolean isCommonDevice() {
        return this.commonDevice;
    }

    public boolean isCrossRegion() {
        return this.crossRegion;
    }

    public boolean isSubThing() {
        return this.isSubThing;
    }

    public void setAppServerUrl(String str) {
        this.appServerUrl = str;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setCloudGatewayUrl(String str) {
        this.cloudGatewayUrl = str;
    }

    public void setCloudGatewayUrlV2(String str) {
        this.cloudGatewayUrlV2 = str;
    }

    public void setCommonDevice(boolean z11) {
        this.commonDevice = z11;
    }

    public void setCrossRegion(boolean z11) {
        this.crossRegion = z11;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setEdgeThingName(String str) {
        this.edgeThingName = str;
    }

    public void setFamilyId(String str) {
        this.familyId = str;
    }

    public void setFwId(String str) {
        this.fwId = str;
    }

    public void setFwVer(String str) {
        this.fwVer = str;
    }

    public void setHwId(String str) {
        this.hwId = str;
    }

    public void setHwVer(String str) {
        this.hwVer = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setOnboardingTime(int i11) {
        this.onboardingTime = i11;
    }

    public void setOriginalThingName(String str) {
        this.originalThingName = str;
    }

    public void setPcAppServerUrl(String str) {
        this.pcAppServerUrl = str;
    }

    public void setPosition(int i11) {
        this.position = i11;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setRole(int i11) {
        this.role = i11;
    }

    public void setRoomId(String str) {
        this.roomId = str;
    }

    public void setSlotNumber(int i11) {
        this.slotNumber = i11;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setSubThing(boolean z11) {
        this.isSubThing = z11;
    }

    public void setThingModelId(String str) {
        this.thingModelId = str;
    }

    public void setThingName(String str) {
        this.thingName = str;
    }
}
