package com.tplink.iot.cloud.bean.group.common;

import android.text.TextUtils;
import com.google.gson.h;
import com.tplink.iot.cloud.bean.common.MapJsonAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import z3.b;

/* JADX INFO: loaded from: classes4.dex */
public class GroupInfo {
    private String avatarUrl;
    private Long ctime;
    private h defaultStates;
    private String familyId;
    private String groupType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24849id;
    private Boolean isCommon;
    private String name;
    private Boolean onOffGradually;
    private h presets;
    private String roomId;

    @b(MapJsonAdapter.class)
    private Map<String, Object> stateDesired;
    private SyncSmartControl syncSmartControl;
    private List<GroupThingsInfo> things;

    public GroupInfo() {
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public Boolean getCommon() {
        return this.isCommon;
    }

    public Long getCtime() {
        return this.ctime;
    }

    public h getDefaultStates() {
        return this.defaultStates;
    }

    public String getFamilyId() {
        return this.familyId;
    }

    public String getGroupType() {
        return this.groupType;
    }

    public String getId() {
        return this.f24849id;
    }

    public String getName() {
        return this.name;
    }

    public Boolean getOnOffGradually() {
        return this.onOffGradually;
    }

    public h getPresets() {
        return this.presets;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public Map<String, Object> getStateDesired() {
        return this.stateDesired;
    }

    public SyncSmartControl getSyncSmartControl() {
        return this.syncSmartControl;
    }

    public List<String> getThingNames() {
        ArrayList arrayList = new ArrayList();
        List<GroupThingsInfo> list = this.things;
        if (list != null) {
            for (GroupThingsInfo groupThingsInfo : list) {
                if (!TextUtils.isEmpty(groupThingsInfo.getThingName())) {
                    arrayList.add(groupThingsInfo.getThingName());
                }
            }
        }
        return arrayList;
    }

    public List<GroupThingsInfo> getThings() {
        return this.things;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setCommon(Boolean bool) {
        this.isCommon = bool;
    }

    public void setCtime(Long l11) {
        this.ctime = l11;
    }

    public void setDefaultStates(h hVar) {
        this.defaultStates = hVar;
    }

    public void setFamilyId(String str) {
        this.familyId = str;
    }

    public void setGroupType(String str) {
        this.groupType = str;
    }

    public void setId(String str) {
        this.f24849id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOnOffGradually(Boolean bool) {
        this.onOffGradually = bool;
    }

    public void setPresets(h hVar) {
        this.presets = hVar;
    }

    public void setRoomId(String str) {
        this.roomId = str;
    }

    public void setStateDesired(Map<String, Object> map) {
        this.stateDesired = map;
    }

    public void setSyncSmartControl(SyncSmartControl syncSmartControl) {
        this.syncSmartControl = syncSmartControl;
    }

    public void setThings(List<GroupThingsInfo> list) {
        this.things = list;
    }

    public GroupInfo(String str, String str2, String str3, String str4, String str5, List<GroupThingsInfo> list, Map<String, Object> map, h hVar, Boolean bool, h hVar2, Boolean bool2, Long l11, String str6, SyncSmartControl syncSmartControl) {
        this.f24849id = str;
        this.name = str2;
        this.avatarUrl = str3;
        this.familyId = str4;
        this.roomId = str5;
        this.things = list;
        this.stateDesired = map;
        this.presets = hVar;
        this.isCommon = bool;
        this.defaultStates = hVar2;
        this.onOffGradually = bool2;
        this.ctime = l11;
        this.groupType = str6;
        this.syncSmartControl = syncSmartControl;
    }
}
