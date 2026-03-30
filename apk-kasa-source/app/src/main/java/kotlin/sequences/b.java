package kotlin.sequences;

import androidx.exifinterface.media.ExifInterface;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0014R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u000ej\b\u0012\u0004\u0012\u00028\u0001`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lkotlin/sequences/b;", ExifInterface.GPS_DIRECTION_TRUE, "K", "Lkotlin/collections/a;", "Lpf0/j;", "a", "", "c", "Ljava/util/Iterator;", "source", "Lkotlin/Function1;", "d", "Lyf0/l;", "keySelector", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "e", "Ljava/util/HashSet;", "observed", "<init>", "(Ljava/util/Iterator;Lyf0/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class b<T, K> extends kotlin.collections.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Iterator<T> source;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final yf0.l<T, K> keySelector;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final HashSet<K> observed;

    /* JADX WARN: Multi-variable type inference failed */
    public b(Iterator<? extends T> source, yf0.l<? super T, ? extends K> keySelector) {
        kotlin.jvm.internal.j.h(source, "source");
        kotlin.jvm.internal.j.h(keySelector, "keySelector");
        this.source = source;
        this.keySelector = keySelector;
        this.observed = new HashSet<>();
    }

    @Override // kotlin.collections.a
    protected void a() {
        while (this.source.hasNext()) {
            T next = this.source.next();
            if (this.observed.add(this.keySelector.invoke(next))) {
                c(next);
                return;
            }
        }
        b();
    }
}
