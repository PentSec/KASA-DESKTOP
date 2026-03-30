package com.tplink.libcloud.bean;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CloudConfigMFA {
    private DetailBean detail;
    private RollbackBean rollback;
    private SummaryBean summary;

    public static class DetailBean {

        @c("2fa_entrance_status")
        private String _$2fa_entrance_status;

        @c("2fa_guide_interval")
        private Long mfa_guide_interval;

        public Long get2faGuideInterval() {
            return this.mfa_guide_interval;
        }

        public String get_$2fa_entrance_status() {
            return this._$2fa_entrance_status;
        }

        public void set2faGuideInterval(Long l11) {
            this.mfa_guide_interval = l11;
        }

        public void set_$2fa_entrance_status(String str) {
            this._$2fa_entrance_status = str;
        }
    }

    public static class RollbackBean {

        @c("2fa_entrance_status")
        private String _$2fa_entrance_status;

        public String get_$2fa_entrance_status() {
            return this._$2fa_entrance_status;
        }

        public void set_$2fa_entrance_status(String str) {
            this._$2fa_entrance_status = str;
        }
    }

    public static class SummaryBean {
        private Boolean rollback;

        public Boolean getRollback() {
            return this.rollback;
        }

        public void setRollback(Boolean bool) {
            this.rollback = bool;
        }
    }

    public DetailBean getDetail() {
        return this.detail;
    }

    public RollbackBean getRollback() {
        return this.rollback;
    }

    public SummaryBean getSummary() {
        return this.summary;
    }

    public void setDetail(DetailBean detailBean) {
        this.detail = detailBean;
    }

    public void setRollback(RollbackBean rollbackBean) {
        this.rollback = rollbackBean;
    }

    public void setSummary(SummaryBean summaryBean) {
        this.summary = summaryBean;
    }
}
