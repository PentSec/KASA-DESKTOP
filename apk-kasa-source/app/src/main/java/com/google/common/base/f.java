package com.google.common.base;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: Joiner.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7135a;

    /* JADX INFO: compiled from: Joiner.java */
    class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7136b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f prototype, final String val$nullText) {
            super(prototype, null);
            this.f7136b = val$nullText;
        }

        @Override // com.google.common.base.f
        CharSequence h(Object part) {
            return part == null ? this.f7136b : f.this.h(part);
        }

        @Override // com.google.common.base.f
        public f i(String nullText) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    /* synthetic */ f(f fVar, a aVar) {
        this(fVar);
    }

    public static f f(char separator) {
        return new f(String.valueOf(separator));
    }

    public static f g(String separator) {
        return new f(separator);
    }

    public <A extends Appendable> A a(A appendable, Iterator<? extends Object> parts) throws IOException {
        l.r(appendable);
        if (parts.hasNext()) {
            appendable.append(h(parts.next()));
            while (parts.hasNext()) {
                appendable.append(this.f7135a);
                appendable.append(h(parts.next()));
            }
        }
        return appendable;
    }

    public final StringBuilder b(StringBuilder builder, Iterator<? extends Object> parts) {
        try {
            a(builder, parts);
            return builder;
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    public final String c(Iterable<? extends Object> parts) {
        return d(parts.iterator());
    }

    public final String d(Iterator<? extends Object> parts) {
        return b(new StringBuilder(), parts).toString();
    }

    public final String e(Object[] parts) {
        return c(Arrays.asList(parts));
    }

    CharSequence h(Object part) {
        Objects.requireNonNull(part);
        return part instanceof CharSequence ? (CharSequence) part : part.toString();
    }

    public f i(String nullText) {
        l.r(nullText);
        return new a(this, nullText);
    }

    private f(String separator) {
        this.f7135a = (String) l.r(separator);
    }

    private f(f prototype) {
        this.f7135a = prototype.f7135a;
    }
}
