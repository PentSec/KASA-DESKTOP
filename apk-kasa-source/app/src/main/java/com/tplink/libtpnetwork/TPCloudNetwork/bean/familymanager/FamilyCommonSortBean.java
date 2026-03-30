package com.tplink.libtpnetwork.TPCloudNetwork.bean.familymanager;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.family.result.FamilyCommonOrderResult;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FamilyCommonSortBean {
    public static final String PREFIX_DEVICE = "Device-";
    public static final String PREFIX_GROUP = "Group-";
    private String familyId;
    private long recordTimestamp;
    private List<String> sortList;

    public FamilyCommonSortBean() {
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

    public void setSortList(List<String> list) {
        this.sortList = list;
    }

    public void updateRecordTimestampNow() {
        this.recordTimestamp = System.currentTimeMillis();
    }

    public FamilyCommonSortBean(String str, List<String> list) {
        this.familyId = str;
        this.sortList = list;
    }

    public FamilyCommonSortBean(String str, List<String> list, long j11) {
        this.familyId = str;
        this.sortList = list;
        this.recordTimestamp = j11;
    }

    public FamilyCommonSortBean(String str, FamilyCommonOrderResult familyCommonOrderResult) {
        this.familyId = str;
        this.sortList = familyCommonOrderResult.getCommonOrders();
        this.recordTimestamp = familyCommonOrderResult.getRecordTimestamp() != null ? familyCommonOrderResult.getRecordTimestamp().longValue() : 0L;
    }
}
