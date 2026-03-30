package com.tplinkra.network.transport.email;

import com.tplinkra.common.pii.PII;

/* JADX INFO: loaded from: classes7.dex */
public class EmailAddress {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @PII
    private String f73366b;

    public String getEmail() {
        return this.f73366b;
    }

    public String getTitle() {
        return this.f73365a;
    }

    public void setEmail(String str) {
        this.f73366b = str;
    }

    public void setTitle(String str) {
        this.f73365a = str;
    }
}
