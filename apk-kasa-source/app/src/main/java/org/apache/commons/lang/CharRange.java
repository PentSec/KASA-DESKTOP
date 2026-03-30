package org.apache.commons.lang;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class CharRange implements Serializable {
    private static final long serialVersionUID = 8270183163158333422L;
    private final char end;
    private transient String iToString;
    private final boolean negated;
    private final char start;

    private static class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private char f84575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharRange f84576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f84577c;

        private void a() {
            if (!this.f84576b.negated) {
                if (this.f84575a < this.f84576b.end) {
                    this.f84575a = (char) (this.f84575a + 1);
                    return;
                } else {
                    this.f84577c = false;
                    return;
                }
            }
            char c11 = this.f84575a;
            if (c11 == 65535) {
                this.f84577c = false;
                return;
            }
            if (c11 + 1 != this.f84576b.start) {
                this.f84575a = (char) (this.f84575a + 1);
            } else if (this.f84576b.end == 65535) {
                this.f84577c = false;
            } else {
                this.f84575a = (char) (this.f84576b.end + 1);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84577c;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f84577c) {
                throw new NoSuchElementException();
            }
            char c11 = this.f84575a;
            a();
            return new Character(c11);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private a(CharRange charRange) {
            this.f84576b = charRange;
            this.f84577c = true;
            if (!charRange.negated) {
                this.f84575a = charRange.start;
                return;
            }
            if (charRange.start != 0) {
                this.f84575a = (char) 0;
            } else if (charRange.end == 65535) {
                this.f84577c = false;
            } else {
                this.f84575a = (char) (charRange.end + 1);
            }
        }
    }

    public CharRange(char c11) {
        this(c11, c11, false);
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

    public Iterator iterator() {
        return new a();
    }

    public String toString() {
        if (this.iToString == null) {
            fh0.b bVar = new fh0.b(4);
            if (isNegated()) {
                bVar.d('^');
            }
            bVar.d(this.start);
            if (this.start != this.end) {
                bVar.d('-');
                bVar.d(this.end);
            }
            this.iToString = bVar.toString();
        }
        return this.iToString;
    }

    public CharRange(char c11, boolean z11) {
        this(c11, c11, z11);
    }

    public boolean contains(CharRange charRange) {
        if (charRange != null) {
            return this.negated ? charRange.negated ? this.start >= charRange.start && this.end <= charRange.end : charRange.end < this.start || charRange.start > this.end : charRange.negated ? this.start == 0 && this.end == 65535 : this.start <= charRange.start && this.end >= charRange.end;
        }
        throw new IllegalArgumentException("The Range must not be null");
    }

    public CharRange(char c11, char c12) {
        this(c11, c12, false);
    }

    public CharRange(char c11, char c12, boolean z11) {
        if (c11 > c12) {
            c12 = c11;
            c11 = c12;
        }
        this.start = c11;
        this.end = c12;
        this.negated = z11;
    }
}
