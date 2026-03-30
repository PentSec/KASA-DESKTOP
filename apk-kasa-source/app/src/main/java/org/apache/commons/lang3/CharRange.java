package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
final class CharRange implements Iterable<Character>, Serializable {
    private static final long serialVersionUID = 8270183163158333422L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient String f84700a;
    private final char end;
    private final boolean negated;
    private final char start;

    private static class b implements Iterator<Character> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private char f84701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharRange f84702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f84703c;

        private void b() {
            if (!this.f84702b.negated) {
                if (this.f84701a < this.f84702b.end) {
                    this.f84701a = (char) (this.f84701a + 1);
                    return;
                } else {
                    this.f84703c = false;
                    return;
                }
            }
            char c11 = this.f84701a;
            if (c11 == 65535) {
                this.f84703c = false;
                return;
            }
            if (c11 + 1 != this.f84702b.start) {
                this.f84701a = (char) (this.f84701a + 1);
            } else if (this.f84702b.end == 65535) {
                this.f84703c = false;
            } else {
                this.f84701a = (char) (this.f84702b.end + 1);
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character next() {
            if (!this.f84703c) {
                throw new NoSuchElementException();
            }
            char c11 = this.f84701a;
            b();
            return Character.valueOf(c11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84703c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b(CharRange charRange) {
            this.f84702b = charRange;
            this.f84703c = true;
            if (!charRange.negated) {
                this.f84701a = charRange.start;
                return;
            }
            if (charRange.start != 0) {
                this.f84701a = (char) 0;
            } else if (charRange.end == 65535) {
                this.f84703c = false;
            } else {
                this.f84701a = (char) (charRange.end + 1);
            }
        }
    }

    private CharRange(char c11, char c12, boolean z11) {
        if (c11 > c12) {
            c12 = c11;
            c11 = c12;
        }
        this.start = c11;
        this.end = c12;
        this.negated = z11;
    }

    public static CharRange is(char c11) {
        return new CharRange(c11, c11, false);
    }

    public static CharRange isIn(char c11, char c12) {
        return new CharRange(c11, c12, false);
    }

    public static CharRange isNot(char c11) {
        return new CharRange(c11, c11, true);
    }

    public static CharRange isNotIn(char c11, char c12) {
        return new CharRange(c11, c12, true);
    }

    public boolean contains(char c11) {
        return (c11 >= this.start && c11 <= this.end) != this.negated;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CharRange)) {
            return false;
        }
        CharRange charRange = (CharRange) obj;
        return this.start == charRange.start && this.end == charRange.end && this.negated == charRange.negated;
    }

    public char getEnd() {
        return this.end;
    }

    public char getStart() {
        return this.start;
    }

    public int hashCode() {
        return this.start + 'S' + (this.end * 7) + (this.negated ? 1 : 0);
    }

    public boolean isNegated() {
        return this.negated;
    }

    @Override // java.lang.Iterable
    public Iterator<Character> iterator() {
        return new b();
    }

    public String toString() {
        if (this.f84700a == null) {
            StringBuilder sb2 = new StringBuilder(4);
            if (isNegated()) {
                sb2.append('^');
            }
            sb2.append(this.start);
            if (this.start != this.end) {
                sb2.append('-');
                sb2.append(this.end);
            }
            this.f84700a = sb2.toString();
        }
        return this.f84700a;
    }

    public boolean contains(CharRange charRange) {
        f.b(charRange != null, "The Range must not be null", new Object[0]);
        return this.negated ? charRange.negated ? this.start >= charRange.start && this.end <= charRange.end : charRange.end < this.start || charRange.start > this.end : charRange.negated ? this.start == 0 && this.end == 65535 : this.start <= charRange.start && this.end >= charRange.end;
    }
}
