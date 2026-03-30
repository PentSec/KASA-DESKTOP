package com.tplinkra.iot.compliance.impl;

import com.google.gson.j;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.compliance.AbstractCompliance;
import com.tplinkra.iot.compliance.model.S3Config;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveUserAccountDataRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f72776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private S3Config f72778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f72779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Integer f72781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f72782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72783j;

    public Long getAccountId() {
        return this.f72776c;
    }

    public String getComplianceRecordId() {
        return this.f72780g;
    }

    public String getCorrelationId() {
        return this.f72774a;
    }

    public String getEmail() {
        return this.f72775b;
    }

    public j getMetadata() {
        return this.f72779f;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCompliance.retrieveUserAccountData;
    }

    public S3Config getS3Config() {
        return this.f72778e;
    }

    public String getSource() {
        return this.f72782i;
    }

    public String getTargetRegion() {
        return this.f72783j;
    }

    public Integer getTimeoutInSecs() {
        return this.f72781h;
    }

    public String getUrl() {
        return this.f72777d;
    }

    public void setAccountId(Long l11) {
        this.f72776c = l11;
    }

    public void setComplianceRecordId(String str) {
        this.f72780g = str;
    }

    public void setCorrelationId(String str) {
        this.f72774a = str;
    }

    public void setEmail(String str) {
        this.f72775b = str;
    }

    public void setMetadata(j jVar) {
        this.f72779f = jVar;
    }

    public void setS3Config(S3Config s3Config) {
        this.f72778e = s3Config;
    }

    public void setSource(String str) {
        this.f72782i = str;
    }

    public void setTargetRegion(String str) {
        this.f72783j = str;
    }

    public void setTimeoutInSecs(Integer num) {
        this.f72781h = num;
    }

    public void setUrl(String str) {
        this.f72777d = str;
    }
}
