package com.tplinkra.common.service;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IPDiscovery implements Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ConcurrentLinkedQueue<String> f72448a = new ConcurrentLinkedQueue<>();

    public enum AddressType {
        EXTERNAL_IP("ExternalIP"),
        INTERNAL_IP("InternalIP");

        private String name;

        AddressType(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    public IPDiscovery() {
        ServiceRegistry.b(this);
    }

    public ConcurrentLinkedQueue<String> getQueue() {
        return this.f72448a;
    }
}
