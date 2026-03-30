package com.tplink.libtpinappmessaging.cloud.nbu.bean.iam;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class Task {
    private String businessType;
    private long endTime;
    private Material material;
    private String materialId;
    private List<BannerMaterial> materialList;
    private List<String> pageList;
    private int priority;
    private RatingContext ratingContext;
    private boolean show;
    private long startTime;
    private String taskId;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BusinessType {
        public static final String ANNOUNCEMENT = "announcement";
        public static final String BRAND_PROMOTION = "brandPromotion";
        public static final String MARKET_PROMOTION = "marketPromotion";
        public static final String OTHER = "other";
        public static final String USER_RESEARCH = "userResearch";
    }

    public String getBusinessType() {
        return this.businessType;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public Material getMaterial() {
        return this.material;
    }

    public String getMaterialId() {
        return this.materialId;
    }

    public List<BannerMaterial> getMaterialList() {
        return this.materialList;
    }

    public List<String> getPageList() {
        return this.pageList;
    }

    public int getPriority() {
        return this.priority;
    }

    public RatingContext getRatingContext() {
        return this.ratingContext;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public boolean isShow() {
        return this.show;
    }

    public void setBusinessType(String str) {
        this.businessType = str;
    }

    public void setEndTime(long j11) {
        this.endTime = j11;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    public void setMaterialId(String str) {
        this.materialId = str;
    }

    public void setMaterialList(List<BannerMaterial> list) {
        this.materialList = list;
    }

    public void setPageList(List<String> list) {
        this.pageList = list;
    }

    public void setPriority(int i11) {
        this.priority = i11;
    }

    public void setRatingContext(RatingContext ratingContext) {
        this.ratingContext = ratingContext;
    }

    public void setShow(boolean z11) {
        this.show = z11;
    }

    public void setStartTime(long j11) {
        this.startTime = j11;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }
}
