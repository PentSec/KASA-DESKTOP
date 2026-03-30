package com.tplinkra.iotclient;

/* JADX INFO: loaded from: classes7.dex */
public class MultiRegionCloudClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CloudClient f73030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudClient f73031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CloudClient f73032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CloudClient f73033d;

    public static final class MultiRegionCloudClientBuilder {
        private MultiRegionCloudClientBuilder() {
        }
    }

    public CloudClient getAps1() {
        return this.f73032c;
    }

    public CloudClient getDefault() {
        return this.f73033d;
    }

    public CloudClient getEuw1() {
        return this.f73031b;
    }

    public CloudClient getUse1() {
        return this.f73030a;
    }
}
