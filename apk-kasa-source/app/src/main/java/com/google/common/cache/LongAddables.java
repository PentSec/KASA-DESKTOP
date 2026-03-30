package com.google.common.cache;

import com.google.common.base.q;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
final class LongAddables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q<j> f7277a;

    private static final class PureJavaLongAddable extends AtomicLong implements j {
        private PureJavaLongAddable() {
        }

        @Override // com.google.common.cache.j
        public void add(long x11) {
            getAndAdd(x11);
        }

        @Override // com.google.common.cache.j
        public void increment() {
            getAndIncrement();
        }

        @Override // com.google.common.cache.j
        public long sum() {
            return get();
        }

        /* synthetic */ PureJavaLongAddable(a aVar) {
            this();
        }
    }

    class a implements q<j> {
        a() {
        }

        @Override // com.google.common.base.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j get() {
            return new LongAdder();
        }
    }

    class b implements q<j> {
        b() {
        }

        @Override // com.google.common.base.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j get() {
            return new PureJavaLongAddable(null);
        }
    }

    static {
        q<j> bVar;
        try {
            new LongAdder();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        f7277a = bVar;
    }

    public static j a() {
        return f7277a.get();
    }
}
