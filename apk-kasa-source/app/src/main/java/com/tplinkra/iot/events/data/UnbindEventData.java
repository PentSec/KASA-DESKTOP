package com.tplinkra.iot.events.data;

/* JADX INFO: loaded from: classes7.dex */
public class UnbindEventData extends EventData {
    private Long accountId;
    private String email;
    private Long transferredTo;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getEmail() {
        return this.email;
    }

    public Long getTransferredTo() {
        return this.transferredTo;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setTransferredTo(Long l11) {
        this.transferredTo = l11;
    }
}
