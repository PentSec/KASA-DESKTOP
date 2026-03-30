package kotlin.sequences;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.v;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Sequences.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u001c\n\u0002\b\u0002\u001a%\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a9\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a0\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0006\u001a0\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0006\u001a\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001\u001a8\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010\u0014\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000\u0012j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`\u0013\u001a7\u0010\u0019\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0017*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0016*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0018\u001a\u00028\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001\u001a\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001\u001a6\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u001f*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u001a<\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u001f*\u00020\u0010*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0006\u001a6\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010#*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u001a\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006("}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/sequences/g;", "", FirebaseAnalytics.Param.INDEX, "i", "(Lkotlin/sequences/g;I)Ljava/lang/Object;", "Lkotlin/Function1;", "defaultValue", "j", "(Lkotlin/sequences/g;ILyf0/l;)Ljava/lang/Object;", "n", "(Lkotlin/sequences/g;)Ljava/lang/Object;", "", "predicate", "k", "l", "", "m", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "q", "", "C", "destination", "r", "(Lkotlin/sequences/g;Ljava/util/Collection;)Ljava/util/Collection;", "", "s", "", "t", "R", "transform", "o", "p", "K", "selector", "h", "", "g", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/sequences/SequencesKt")
public class SequencesKt___SequencesKt extends m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¨\u0006\u0004"}, d2 = {"kotlin/sequences/SequencesKt___SequencesKt$a", "", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a<T> implements Iterable<T>, zf0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f81179a;

        public a(g gVar) {
            this.f81179a = gVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f81179a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¨\u0006\u0004"}, d2 = {"kotlin/sequences/SequencesKt___SequencesKt$b", "Lkotlin/sequences/g;", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class b<T> implements g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g<T> f81180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator<? super T> f81181b;

        /* JADX WARN: Multi-variable type inference failed */
        b(g<? extends T> gVar, Comparator<? super T> comparator) {
            this.f81180a = gVar;
            this.f81181b = comparator;
        }

        @Override // kotlin.sequences.g
        public Iterator<T> iterator() {
            List listT = SequencesKt___SequencesKt.t(this.f81180a);
            v.w(listT, this.f81181b);
            return listT.iterator();
        }
    }

    public static <T> Iterable<T> g(g<? extends T> gVar) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        return new a(gVar);
    }

    public static <T, K> g<T> h(g<? extends T> gVar, yf0.l<? super T, ? extends K> selector) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        kotlin.jvm.internal.j.h(selector, "selector");
        return new c(gVar, selector);
    }

    public static <T> T i(g<? extends T> gVar, final int i11) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        return (T) j(gVar, i11, new yf0.l<Integer, T>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$elementAt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final T invoke(int i12) {
                throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + i11 + '.');
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }
        });
    }

    public static final <T> T j(g<? extends T> gVar, int i11, yf0.l<? super Integer, ? extends T> defaultValue) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        kotlin.jvm.internal.j.h(defaultValue, "defaultValue");
        if (i11 < 0) {
            return defaultValue.invoke(Integer.valueOf(i11));
        }
        int i12 = 0;
        for (T t11 : gVar) {
            int i13 = i12 + 1;
            if (i11 == i12) {
                return t11;
            }
            i12 = i13;
        }
        return defaultValue.invoke(Integer.valueOf(i11));
    }

    public static <T> g<T> k(g<? extends T> gVar, yf0.l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        kotlin.jvm.internal.j.h(predicate, "predicate");
        return new e(gVar, true, predicate);
    }

    public static <T> g<T> l(g<? extends T> gVar, yf0.l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        kotlin.jvm.internal.j.h(predicate, "predicate");
        return new e(gVar, false, predicate);
    }

    public static final <T> g<T> m(g<? extends T> gVar) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        g<T> gVarL = l(gVar, new yf0.l<T, Boolean>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$filterNotNull$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.l
            public final Boolean invoke(T t11) {
                return Boolean.valueOf(t11 == null);
            }
        });
        kotlin.jvm.internal.j.f(gVarL, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return gVarL;
    }

    public static <T> T n(g<? extends T> gVar) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        Iterator<? extends T> it = gVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static <T, R> g<R> o(g<? extends T> gVar, yf0.l<? super T, ? extends R> transform) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        kotlin.jvm.internal.j.h(transform, "transform");
        return new n(gVar, transform);
    }

    public static <T, R> g<R> p(g<? extends T> gVar, yf0.l<? super T, ? extends R> transform) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        kotlin.jvm.internal.j.h(transform, "transform");
        return m(new n(gVar, transform));
    }

    public static <T> g<T> q(g<? extends T> gVar, Comparator<? super T> comparator) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        kotlin.jvm.internal.j.h(comparator, "comparator");
        return new b(gVar, comparator);
    }

    public static final <T, C extends Collection<? super T>> C r(g<? extends T> gVar, C destination) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        kotlin.jvm.internal.j.h(destination, "destination");
        Iterator<? extends T> it = gVar.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static <T> List<T> s(g<? extends T> gVar) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        return r.o(t(gVar));
    }

    public static final <T> List<T> t(g<? extends T> gVar) {
        kotlin.jvm.internal.j.h(gVar, "<this>");
        return (List) r(gVar, new ArrayList());
    }
}
