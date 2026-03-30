package com.tplink.iot.cloud.bean.group.params;

import com.tplink.iot.cloud.bean.group.common.GroupThingsInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GroupThingGroupListParams {
    private List<String> groupIds;
    private List<GroupThingsInfo> things;

    public GroupThingGroupListParams() {
    }

    public List<String> getGroupIds() {
        return this.groupIds;
    }

    public List<GroupThingsInfo> getThings() {
        return this.things;
    }

    public void setGroupIds(List<String> list) {
        this.groupIds = list;
    }

    public void setThings(List<GroupThingsInfo> list) {
        this.things = list;
    }

    public GroupThingGroupListParams(List<GroupThingsInfo> list, List<String> list2) {
        this.things = list;
        this.groupIds = list2;
    }
}
