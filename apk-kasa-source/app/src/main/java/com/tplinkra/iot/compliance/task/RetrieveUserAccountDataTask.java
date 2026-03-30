package com.tplinkra.iot.compliance.task;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.AbstractCompliance;
import com.tplinkra.iot.compliance.impl.RetrieveUserAccountDataRequest;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveUserAccountDataTask extends AbstractComplianceTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RetrieveUserAccountDataRequest f72810d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractCompliance f72811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IOTRequest<RetrieveUserAccountDataRequest> f72812b;

        public RetrieveUserAccountDataTask a() {
            RetrieveUserAccountDataTask retrieveUserAccountDataTask = new RetrieveUserAccountDataTask();
            retrieveUserAccountDataTask.f72801b = this.f72811a;
            retrieveUserAccountDataTask.f72800a = this.f72812b;
            retrieveUserAccountDataTask.f72802c = ComplianceTaskHelper.c().c(this.f72812b).b(this.f72811a).a();
            retrieveUserAccountDataTask.f72810d = (RetrieveUserAccountDataRequest) this.f72812b.getData();
            return retrieveUserAccountDataTask;
        }

        public Builder b(AbstractCompliance abstractCompliance) {
            this.f72811a = abstractCompliance;
            return this;
        }

        public Builder c(IOTRequest<RetrieveUserAccountDataRequest> iOTRequest) {
            this.f72812b = iOTRequest;
            return this;
        }
    }

    public static Builder k() {
        return new Builder();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected Long d() {
        return this.f72810d.getAccountId();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected String e() {
        return this.f72810d.getComplianceRecordId();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected String f() {
        return this.f72810d.getCorrelationId();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected Integer g() {
        return this.f72810d.getTimeoutInSecs();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected IOTResponse h() {
        return this.f72801b.retrieveUserAccountData(this.f72800a);
    }
}
