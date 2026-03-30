package org.apache.commons.collections4.functors;

import java.io.Serializable;
import java.util.Comparator;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class ComparatorPredicate<T> implements x<T>, Serializable {
    private static final long serialVersionUID = -1863209236504077399L;
    private final Comparator<T> comparator;
    private final Criterion criterion;
    private final T object;

    public enum Criterion {
        EQUAL,
        GREATER,
        LESS,
        GREATER_OR_EQUAL,
        LESS_OR_EQUAL
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84351a;

        static {
            int[] iArr = new int[Criterion.values().length];
            f84351a = iArr;
            try {
                iArr[Criterion.EQUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84351a[Criterion.GREATER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84351a[Criterion.LESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84351a[Criterion.GREATER_OR_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f84351a[Criterion.LESS_OR_EQUAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ComparatorPredicate(T t11, Comparator<T> comparator, Criterion criterion) {
        this.object = t11;
        this.comparator = comparator;
        this.criterion = criterion;
    }

    public static <T> x<T> comparatorPredicate(T t11, Comparator<T> comparator) {
        return comparatorPredicate(t11, comparator, Criterion.EQUAL);
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        int iCompare = this.comparator.compare(this.object, t11);
        int i11 = a.f84351a[this.criterion.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            throw new IllegalStateException("The current criterion '" + this.criterion + "' is invalid.");
                        }
                        if (iCompare > 0) {
                            return false;
                        }
                    } else if (iCompare < 0) {
                        return false;
                    }
                } else if (iCompare >= 0) {
                    return false;
                }
            } else if (iCompare <= 0) {
                return false;
            }
        } else if (iCompare != 0) {
            return false;
        }
        return true;
    }

    public static <T> x<T> comparatorPredicate(T t11, Comparator<T> comparator, Criterion criterion) {
        if (comparator == null) {
            throw new NullPointerException("Comparator must not be null.");
        }
        if (criterion != null) {
            return new ComparatorPredicate(t11, comparator, criterion);
        }
        throw new NullPointerException("Criterion must not be null.");
    }
}
