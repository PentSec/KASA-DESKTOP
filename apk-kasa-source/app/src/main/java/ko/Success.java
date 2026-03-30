package ko;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: renamed from: ko.c, reason: from toString */
/* JADX INFO: compiled from: Outcome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0002\u0010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005H\u0016J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R\u0017\u0010\u0013\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lko/c;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "Lko/b;", "C", "Lkotlin/Function1;", "mapping", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "value", "<init>", "(Ljava/lang/Object;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class Success<A, B> extends b<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final A value;

    public Success(A a11) {
        super(null);
        this.value = a11;
    }

    @Override // ko.b
    public <C> b<C, B> a(l<? super A, ? extends C> mapping) {
        j.h(mapping, "mapping");
        return new Success(mapping.invoke(this.value));
    }

    public final A b() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Success) && j.c(this.value, ((Success) other).value);
    }

    public int hashCode() {
        A a11 = this.value;
        if (a11 == null) {
            return 0;
        }
        return a11.hashCode();
    }

    public String toString() {
        return "Success(value=" + this.value + ')';
    }
}
