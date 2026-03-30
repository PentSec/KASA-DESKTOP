package com.tplink.libtpnetwork.IoTNetwork.bean.group;

import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libtpnetwork.enumerate.EnumGroupState;
import g80.e;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class GroupBean implements Serializable {
    private GroupInfo groupInfo;
    private EnumGroupState groupState;

    public GroupBean(GroupInfo groupInfo) {
        this.groupState = EnumGroupState.LOADING;
        this.groupInfo = groupInfo;
    }

    public String getAvatarUrl() {
        GroupInfo groupInfo = this.groupInfo;
        if (groupInfo != null) {
            return groupInfo.getAvatarUrl();
        }
        return null;
    }

    public int getBrightness() {
        return e.b(this.groupInfo);
    }

    public long getCreateTime() {
        GroupInfo groupInfo = this.groupInfo;
        if (groupInfo == null || groupInfo.getCtime() == null) {
            return 0L;
        }
        return this.groupInfo.getCtime().longValue();
    }

    public String getFamilyId() {
        GroupInfo groupInfo = this.groupInfo;
        if (groupInfo != null) {
            return groupInfo.getFamilyId();
        }
        return null;
    }

    public String getGroupId() {
        GroupInfo groupInfo = this.groupInfo;
        return groupInfo != null ? groupInfo.getId() : "";
    }

    public GroupInfo getGroupInfo() {
        return this.groupInfo;
    }

    public EnumGroupState getGroupState() {
        return this.groupState;
    }

    public String getName() {
        GroupInfo groupInfo = this.groupInfo;
        return groupInfo != null ? groupInfo.getName() : "";
    }

    public String getRoomId() {
        GroupInfo groupInfo = this.groupInfo;
        if (groupInfo != null) {
            return groupInfo.getRoomId();
        }
        return null;
    }

    public List<String> getThingNames() {
        GroupInfo groupInfo = this.groupInfo;
        if (groupInfo != null) {
            return groupInfo.getThingNames();
        }
        return null;
    }

    public boolean isBulbGroup() {
        return true;
    }

    public boolean isCommon() {
        GroupInfo groupInfo = this.groupInfo;
        if (groupInfo == null || groupInfo.getCommon() == null) {
            return false;
        }
        return this.groupInfo.getCommon().booleanValue();
    }

    public boolean isDeviceOn() {
        return e.x(this.groupInfo);
    }

    public boolean isEmpty() {
        return this.groupState == EnumGroupState.EMPTY;
    }

    public boolean isOffLine() {
        return this.groupState == EnumGroupState.OFFLINE;
    }

    public boolean isOnline() {
        return this.groupState == EnumGroupState.ONLINE;
    }

    public boolean isPartOffline() {
        return this.groupState == EnumGroupState.PART_OFFLINE;
    }

    public void setGroupInfo(GroupInfo groupInfo) {
        this.groupInfo = groupInfo;
    }

    public void setGroupState(EnumGroupState enumGroupState) {
        this.groupState = enumGroupState;
    }

    public GroupBean(GroupInfo groupInfo, EnumGroupState enumGroupState) {
        EnumGroupState enumGroupState2 = EnumGroupState.LOADING;
        this.groupInfo = groupInfo;
        this.groupState = enumGroupState;
    }
}
