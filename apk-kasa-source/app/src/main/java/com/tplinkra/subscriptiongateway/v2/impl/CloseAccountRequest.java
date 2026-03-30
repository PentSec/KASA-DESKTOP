package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class CloseAccountRequest extends SubscriptionGatewayRequest {
    private Boolean closeAccount;
    private String email;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73596id;
    private Boolean terminateAccountSubscriptions;

    public Boolean getCloseAccount() {
        return this.closeAccount;
    }

    public String getEmail() {
        return this.email;
    }

    public Long getId() {
        return this.f73596id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "closeAccount";
    }

    public Boolean getTerminateAccountSubscriptions() {
        return this.terminateAccountSubscriptions;
    }

    public void setCloseAccount(Boolean bool) {
        this.closeAccount = bool;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setId(Long l11) {
        this.f73596id = l11;
    }

    public void setTerminateAccountSubscriptions(Boolean bool) {
        this.terminateAccountSubscriptions = bool;
    }
}
