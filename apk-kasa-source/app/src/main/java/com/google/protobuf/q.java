package com.google.protobuf;

import com.google.protobuf.Descriptors;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public class q extends s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final q f9117i = new q(true);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f9118j = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, b> f9119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, b> f9120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<a, b> f9121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<a, b> f9122h;

    /* JADX INFO: compiled from: ExtensionRegistry.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Descriptors.b f9123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9124b;

        a(Descriptors.b bVar, int i11) {
            this.f9123a = bVar;
            this.f9124b = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9123a == aVar.f9123a && this.f9124b == aVar.f9124b;
        }

        public int hashCode() {
            return (this.f9123a.hashCode() * 65535) + this.f9124b;
        }
    }

    /* JADX INFO: compiled from: ExtensionRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Descriptors.FieldDescriptor f9125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e0 f9126b;
    }

    private q() {
        this.f9119e = new HashMap();
        this.f9120f = new HashMap();
        this.f9121g = new HashMap();
        this.f9122h = new HashMap();
    }

    public static q e() {
        return f9117i;
    }

    public b d(Descriptors.b bVar, int i11) {
        return this.f9121g.get(new a(bVar, i11));
    }

    q(boolean z11) {
        super(s.f9139d);
        this.f9119e = Collections.emptyMap();
        this.f9120f = Collections.emptyMap();
        this.f9121g = Collections.emptyMap();
        this.f9122h = Collections.emptyMap();
    }
}
