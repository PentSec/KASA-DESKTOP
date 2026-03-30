package io.netty.util;

import io.netty.util.AbstractConstant;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractConstant<T extends AbstractConstant<T>> implements Constant<T> {
    private static final AtomicLong uniqueIdGenerator = new AtomicLong();

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f78772id;
    private final String name;
    private final long uniquifier = uniqueIdGenerator.getAndIncrement();

    protected AbstractConstant(int i11, String str) {
        this.f78772id = i11;
        this.name = str;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // io.netty.util.Constant
    public final int id() {
        return this.f78772id;
    }

    @Override // io.netty.util.Constant
    public final String name() {
        return this.name;
    }

    public final String toString() {
        return name();
    }

    @Override // java.lang.Comparable
    public final int compareTo(T t11) {
        if (this == t11) {
            return 0;
        }
        int iHashCode = hashCode() - t11.hashCode();
        if (iHashCode != 0) {
            return iHashCode;
        }
        long j11 = this.uniquifier;
        long j12 = t11.uniquifier;
        if (j11 < j12) {
            return -1;
        }
        if (j11 > j12) {
            return 1;
        }
        throw new Error("failed to compare two different constants");
    }
}
