package com.tplinkra.iot.compliance.task;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.AbstractCompliance;
import com.tplinkra.iot.compliance.impl.DeleteUserAccountRequest;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteUserAccountTask extends AbstractComplianceTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeleteUserAccountRequest f72807d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractCompliance f72808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IOTRequest<DeleteUserAccountRequest> f72809b;

        public DeleteUserAccountTask a() {
            DeleteUserAccountTask deleteUserAccountTask = new DeleteUserAccountTask();
            deleteUserAccountTask.f72801b = this.f72808a;
            deleteUserAccountTask.f72800a = this.f72809b;
            deleteUserAccountTask.f72802c = ComplianceTaskHelper.c().c(this.f72809b).b(this.f72808a).a();
            deleteUserAccountTask.f72807d = (DeleteUserAccountRequest) this.f72809b.getData();
            return deleteUserAccountTask;
        }

        public Builder b(AbstractCompliance abstractCompliance) {
            this.f72808a = abstractCompliance;
            return this;
        }

        public Builder c(IOTRequest<DeleteUserAccountRequest> iOTRequest) {
            this.f72809b = iOTRequest;
            return this;
        }
    }

    public static Builder k() {
        return new Builder();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected Long d() {
        return this.f72807d.getAccountId();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected String e() {
        return this.f72807d.getComplianceRecordId();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected String f() {
        return this.f72807d.getCorrelationId();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected Integer g() {
        return this.f72807d.getTimeoutInSecs();
    }

    @Override // com.tplinkra.iot.compliance.task.AbstractComplianceTask
    protected IOTResponse h() {
        return this.f72801b.deleteUserAccount(this.f72800a);
    }
}
