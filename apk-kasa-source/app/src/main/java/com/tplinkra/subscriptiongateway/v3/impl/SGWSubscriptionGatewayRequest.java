package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SGWSubscriptionGatewayRequest extends SGWRequest {
    private Boolean calculateTax;
    private String program;

    public Boolean getCalculateTax() {
        return this.calculateTax;
    }

    public String getProgram() {
        return this.program;
    }

    public void setCalculateTax(Boolean bool) {
        this.calculateTax = bool;
    }

    public void setProgram(String str) {
        this.program = str;
    }
}
