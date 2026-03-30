package com.tplink.iot.cloud.bean.aclauth.result;

/* JADX INFO: loaded from: classes4.dex */
public class AclAuthStatusResult {

    @Status
    private int status;
    private Long timestamp;

    public @interface Status {
        public static final int AUTHORIZED = 1;
        public static final int UNAUTHORIZED = 0;
    }

    public AclAuthStatusResult(int i11) {
        this.status = i11;
    }

    @Status
    public int getStatus() {
        return this.status;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public void setStatus(@Status int i11) {
        this.status = i11;
    }

    public void setTimestamp(Long l11) {
        this.timestamp = l11;
    }

    public AclAuthStatusResult(int i11, Long l11) {
        this.status = i11;
        this.timestamp = l11;
    }
}
