package com.tplinkra.iot.compliance.model;

/* JADX INFO: loaded from: classes7.dex */
public enum ReportComplianceStatus {
    SUCCESS(0),
    FAILED(1),
    INPROGRESS(2),
    EXCEPTION(3);


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final Integer f72791id;

    ReportComplianceStatus(Integer num) {
        this.f72791id = num;
    }

    public Integer id() {
        return this.f72791id;
    }

    public static ReportComplianceStatus valueOf(Integer num) {
        for (ReportComplianceStatus reportComplianceStatus : values()) {
            if (reportComplianceStatus.f72791id.equals(num)) {
                return reportComplianceStatus;
            }
        }
        throw new IllegalArgumentException(String.valueOf(num));
    }
}
