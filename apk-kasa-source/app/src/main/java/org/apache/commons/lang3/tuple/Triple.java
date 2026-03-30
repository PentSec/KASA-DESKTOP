package org.apache.commons.lang3.tuple;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.Serializable;
import java.util.Objects;
import org.apache.commons.lang3.builder.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Triple<L, M, R> implements Comparable<Triple<L, M, R>>, Serializable {
    private static final long serialVersionUID = 1;

    public static <L, M, R> Triple<L, M, R> of(L l11, M m11, R r11) {
        return new ImmutableTriple(l11, m11, r11);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        return Objects.equals(getLeft(), triple.getLeft()) && Objects.equals(getMiddle(), triple.getMiddle()) && Objects.equals(getRight(), triple.getRight());
    }

    public abstract L getLeft();

    public abstract M getMiddle();

    public abstract R getRight();

    public int hashCode() {
        return ((getLeft() == null ? 0 : getLeft().hashCode()) ^ (getMiddle() == null ? 0 : getMiddle().hashCode())) ^ (getRight() != null ? getRight().hashCode() : 0);
    }

    public String toString() {
        return "(" + getLeft() + SSLClient.COMMA + getMiddle() + SSLClient.COMMA + getRight() + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(Triple<L, M, R> triple) {
        return new a().g(getLeft(), triple.getLeft()).g(getMiddle(), triple.getMiddle()).g(getRight(), triple.getRight()).u();
    }

    public String toString(String str) {
        return String.format(str, getLeft(), getMiddle(), getRight());
    }
}
