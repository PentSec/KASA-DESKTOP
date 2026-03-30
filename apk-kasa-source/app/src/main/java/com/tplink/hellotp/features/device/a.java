package com.tplink.hellotp.features.device;

/* JADX INFO: compiled from: DeviceDisplayCriteria.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12575b;

    public a(String str, String str2) {
        this.f12574a = str;
        this.f12575b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f12574a;
        if (str == null ? aVar.f12574a != null : !str.equals(aVar.f12574a)) {
            return false;
        }
        String str2 = this.f12575b;
        String str3 = aVar.f12575b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.f12574a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f12575b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
