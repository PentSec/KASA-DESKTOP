package com.tplink.libtpnetwork.TPCloudNetwork.bean.familymanager;

import com.tplink.iot.cloud.bean.family.result.FamilyCategoryOrderResult;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FamilyClassifyBean {
    private List<String> classifyList;
    private String familyId;
    private long recordTimestamp;

    public FamilyClassifyBean() {
    }

    public List<String> getClassifyList() {
        return this.classifyList;
    }

    public String getFamilyId() {
        return this.familyId;
    }

    public long getRecordTimestamp() {
        return this.recordTimestamp;
    }

    public boolean isClassifyListEmpty() {
        List<String> list = this.classifyList;
        return list == null || list.isEmpty();
    }

    public void setClassifyList(List<String> list) {
        this.classifyList = list;
    }

    public void setFamilyId(String str) {
        this.familyId = str;
    }

    public void setRecordTimestamp(long j11) {
        this.recordTimestamp = j11;
    }

    public void updateRecordTimestampNow() {
        this.recordTimestamp = System.currentTimeMillis();
    }

    public FamilyClassifyBean(String str, List<String> list) {
        this.familyId = str;
        this.classifyList = list;
    }

    public FamilyClassifyBean(String str, List<String> list, long j11) {
        this.familyId = str;
        this.classifyList = list;
        this.recordTimestamp = j11;
    }

    public FamilyClassifyBean(String str, FamilyCategoryOrderResult familyCategoryOrderResult) {
        this.familyId = str;
        this.classifyList = familyCategoryOrderResult.getCategories();
        this.recordTimestamp = familyCategoryOrderResult.getRecordTimestamp() != null ? familyCategoryOrderResult.getRecordTimestamp().longValue() : 0L;
    }
}
