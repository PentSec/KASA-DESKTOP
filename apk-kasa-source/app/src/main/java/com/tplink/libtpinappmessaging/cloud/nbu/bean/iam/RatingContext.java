package com.tplink.libtpinappmessaging.cloud.nbu.bean.iam;

import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RatingContext {
    private SatisfiedContent satisfiedContent;
    private String template;
    private String title;
    private SatisfiedContent unsatisfiedContent;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RatingTemplate {
        public static final String SATISFIED_MODAL = "satisfiedModal";
        public static final String SCORE_CARD = "scoreCard";
    }

    public static class SatisfiedContent implements Serializable {
        private boolean enableCustomEditing;
        private boolean hasSubTitle;
        private String placeHolder;
        private List<String> ratingOptions;
        private String subTitle;
        private String userAttitude;

        public SatisfiedContent(String str, boolean z11, List<String> list, String str2, boolean z12, String str3) {
            this.subTitle = str;
            this.hasSubTitle = z11;
            this.ratingOptions = list;
            this.userAttitude = str2;
            this.enableCustomEditing = z12;
            this.placeHolder = str3;
        }

        public String getPlaceHolder() {
            return this.placeHolder;
        }

        public List<String> getRatingOptions() {
            return this.ratingOptions;
        }

        public String getSubTitle() {
            return this.subTitle;
        }

        public String getUserAttitude() {
            return this.userAttitude;
        }

        public boolean isEnableCustomEditing() {
            return this.enableCustomEditing;
        }

        public boolean isHasSubTitle() {
            return this.hasSubTitle;
        }

        public void setEnableCustomEditing(boolean z11) {
            this.enableCustomEditing = z11;
        }

        public void setHasSubTitle(boolean z11) {
            this.hasSubTitle = z11;
        }

        public void setPlaceHolder(String str) {
            this.placeHolder = str;
        }

        public void setRatingOptions(List<String> list) {
            this.ratingOptions = list;
        }

        public void setSubTitle(String str) {
            this.subTitle = str;
        }

        public void setUserAttitude(String str) {
            this.userAttitude = str;
        }
    }

    public SatisfiedContent getSatisfiedContent() {
        return this.satisfiedContent;
    }

    public String getTemplate() {
        return this.template;
    }

    public String getTitle() {
        return this.title;
    }

    public SatisfiedContent getUnsatisfiedContent() {
        return this.unsatisfiedContent;
    }

    public void setSatisfiedContent(SatisfiedContent satisfiedContent) {
        this.satisfiedContent = satisfiedContent;
    }

    public void setTemplate(String str) {
        this.template = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUnsatisfiedContent(SatisfiedContent satisfiedContent) {
        this.unsatisfiedContent = satisfiedContent;
    }
}
