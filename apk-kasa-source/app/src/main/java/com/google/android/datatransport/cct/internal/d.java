package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_BatchedLogRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<k> f3972a;

    d(List<k> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f3972a = list;
    }

    @Override // com.google.android.datatransport.cct.internal.i
    @NonNull
    @Encodable.Field(name = "logRequest")
    public List<k> c() {
        return this.f3972a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f3972a.equals(((i) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f3972a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f3972a + "}";
    }
}
