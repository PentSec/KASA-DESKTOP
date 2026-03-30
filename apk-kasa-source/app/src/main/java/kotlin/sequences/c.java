package kotlin.sequences;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096\u0002R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/sequences/c;", ExifInterface.GPS_DIRECTION_TRUE, "K", "Lkotlin/sequences/g;", "", "iterator", "a", "Lkotlin/sequences/g;", "source", "Lkotlin/Function1;", "b", "Lyf0/l;", "keySelector", "<init>", "(Lkotlin/sequences/g;Lyf0/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class c<T, K> implements g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g<T> source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final yf0.l<T, K> keySelector;

    /* JADX WARN: Multi-variable type inference failed */
    public c(g<? extends T> source, yf0.l<? super T, ? extends K> keySelector) {
        kotlin.jvm.internal.j.h(source, "source");
        kotlin.jvm.internal.j.h(keySelector, "keySelector");
        this.source = source;
        this.keySelector = keySelector;
    }

    @Override // kotlin.sequences.g
    public Iterator<T> iterator() {
        return new b(this.source.iterator(), this.keySelector);
    }
}
