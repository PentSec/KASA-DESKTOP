package com.tplinkra.iot.discovery;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceMappingKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f72868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f72869b;

    public DeviceMappingKey(String str, String str2) {
        this.f72868a = str.trim();
        this.f72869b = str2.trim();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DeviceMappingKey deviceMappingKey = (DeviceMappingKey) obj;
        if (this.f72868a.equals(deviceMappingKey.f72868a)) {
            return this.f72869b.equals(deviceMappingKey.f72869b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f72868a.hashCode() * 31) + this.f72869b.hashCode();
    }
}
