package com.tplink.libtpnetwork.TPCloudNetwork.bean.familymanager;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FamilyRoomSortBean {
    public static final String PREFIX_DEVICE = "Device-";
    public static final String PREFIX_GROUP = "Group-";
    public static final String ROOM_ID_FAVORITE = "favorite-order";
    private String familyId;
    private long recordTimestamp;
    private String roomId;
    private List<String> sortList;

    public FamilyRoomSortBean() {
    }

    private void addSortId(@Nullable String str, boolean z11) {
        List<String> list;
        if (TextUtils.isEmpty(str) || (list = this.sortList) == null) {
            return;
        }
        list.remove(str);
        if (z11) {
            this.sortList.add(0, str);
        } else {
            this.sortList.add(str);
        }
    }

    private boolean removeSortId(@Nullable String str) {
        List<String> list;
        if (TextUtils.isEmpty(str) || (list = this.sortList) == null) {
            return false;
        }
        return list.remove(str);
    }

    public void addDevice(@Nullable String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        addSortId("Device-" + str, z11);
    }

    public void addGroup(@Nullable String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        addSortId("Device-" + str, z11);
    }

    public String getFamilyId() {
        return this.familyId;
    }

    public long getRecordTimestamp() {
        return this.recordTimestamp;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public List<String> getSortList() {
        return this.sortList;
    }

    public boolean isSortListEmpty() {
        List<String> list = this.sortList;
        return list == null || list.isEmpty();
    }

    public boolean removeDevice(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return removeSortId("Device-" + str);
    }

    public boolean removeGroup(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        removeSortId("Group-" + str);
        return false;
    }

    public void setFamilyId(String str) {
        this.familyId = str;
    }

    public void setRecordTimestamp(long j11) {
        this.recordTimestamp = j11;
    }

    public void setRoomId(String str) {
        this.roomId = str;
    }

    public void setSortList(List<String> list) {
        this.sortList = list;
    }

    public void updateRecordTimestampNow() {
        this.recordTimestamp = System.currentTimeMillis();
    }

    public FamilyRoomSortBean(String str, String str2, List<String> list, long j11) {
        this.familyId = str;
        this.sortList = list;
        this.roomId = str2;
        this.recordTimestamp = j11;
    }
}
