package org.joda.time.chrono;

import org.joda.time.DateTimeZone;
import org.joda.time.Instant;

/* JADX INFO: compiled from: GJCacheKey.java */
/* JADX INFO: loaded from: classes8.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateTimeZone f85578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Instant f85579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85580c;

    h(DateTimeZone dateTimeZone, Instant instant, int i11) {
        this.f85578a = dateTimeZone;
        this.f85579b = instant;
        this.f85580c = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        Instant instant = this.f85579b;
        if (instant == null) {
            if (hVar.f85579b != null) {
                return false;
            }
        } else if (!instant.equals(hVar.f85579b)) {
            return false;
        }
        if (this.f85580c != hVar.f85580c) {
            return false;
        }
        DateTimeZone dateTimeZone = this.f85578a;
        if (dateTimeZone == null) {
            if (hVar.f85578a != null) {
                return false;
            }
        } else if (!dateTimeZone.equals(hVar.f85578a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Instant instant = this.f85579b;
        int iHashCode = ((((instant == null ? 0 : instant.hashCode()) + 31) * 31) + this.f85580c) * 31;
        DateTimeZone dateTimeZone = this.f85578a;
        return iHashCode + (dateTimeZone != null ? dateTimeZone.hashCode() : 0);
    }
}
