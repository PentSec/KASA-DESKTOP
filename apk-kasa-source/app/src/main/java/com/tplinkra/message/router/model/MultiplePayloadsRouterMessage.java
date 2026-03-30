package com.tplinkra.message.router.model;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MultiplePayloadsRouterMessage extends RouterMessage {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f73303f;

    public List<String> getPayloads() {
        return this.f73303f;
    }

    public void setPayloads(List<String> list) {
        this.f73303f = list;
    }
}
