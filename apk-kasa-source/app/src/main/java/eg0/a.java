package eg0;

import androidx.exifinterface.media.ExifInterface;
import java.lang.Comparable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Range.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\bf\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003R\u0014\u0010\u0006\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Leg0/a;", "", ExifInterface.GPS_DIRECTION_TRUE, "", "getStart", "()Ljava/lang/Comparable;", "start", "getEndInclusive", "endInclusive", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public interface a<T extends Comparable<? super T>> {

    /* JADX INFO: renamed from: eg0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Range.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C0467a {
        public static <T extends Comparable<? super T>> boolean a(a<T> aVar, T value) {
            j.h(value, "value");
            return value.compareTo(aVar.getStart()) >= 0 && value.compareTo(aVar.getEndInclusive()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean b(a<T> aVar) {
            return aVar.getStart().compareTo(aVar.getEndInclusive()) > 0;
        }
    }

    T getEndInclusive();

    T getStart();
}
