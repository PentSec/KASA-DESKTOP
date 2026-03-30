package com.tplink.hellotp.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ClientList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ClientInfo> f21606a;

    public ClientList() {
        this.f21606a = new ArrayList();
    }

    public List<ClientInfo> getClients() {
        return this.f21606a;
    }

    public void setClients(List<ClientInfo> list) {
        this.f21606a = list;
    }

    public ClientList(List<ClientInfo> list) {
        this.f21606a = list;
    }
}
