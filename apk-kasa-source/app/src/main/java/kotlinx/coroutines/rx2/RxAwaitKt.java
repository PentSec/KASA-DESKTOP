package kotlinx.coroutines.rx2;

import androidx.exifinterface.media.ExifInterface;
import io.netty.handler.codec.rtsp.RtspHeaders;
import io.reactivex.disposables.b;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.f;
import kotlinx.coroutines.p;
import kotlinx.coroutines.q;
import pf0.g;
import pf0.j;
import yf0.l;
import ze0.c;
import ze0.e;
import ze0.t;
import ze0.v;

/* JADX INFO: compiled from: RxAwait.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0018\u0010\f\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u000b\u001a\u00020\nH\u0000\u001a7\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lze0/e;", "Lpf0/j;", "a", "(Lze0/e;Lkotlin/coroutines/c;)Ljava/lang/Object;", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/t;", "b", "(Lze0/t;Lkotlin/coroutines/c;)Ljava/lang/Object;", "e", "Lkotlinx/coroutines/p;", "Lio/reactivex/disposables/b;", "d", "f", "Lkotlinx/coroutines/rx2/Mode;", RtspHeaders.Values.MODE, "default", "c", "(Lze0/t;Lkotlinx/coroutines/rx2/Mode;Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "kotlinx-coroutines-rx2"}, k = 2, mv = {1, 6, 0})
public final class RxAwaitKt {

    /* JADX INFO: compiled from: RxAwait.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"kotlinx/coroutines/rx2/RxAwaitKt$a", "Lze0/c;", "Lio/reactivex/disposables/b;", "d", "Lpf0/j;", "onSubscribe", "onComplete", "", "e", "onError", "kotlinx-coroutines-rx2"}, k = 1, mv = {1, 6, 0})
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<j> f81494a;

        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super j> pVar) {
            this.f81494a = pVar;
        }

        @Override // ze0.c
        public void onComplete() {
            p<j> pVar = this.f81494a;
            Result.Companion companion = Result.INSTANCE;
            pVar.resumeWith(Result.m139constructorimpl(j.f86523a));
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            p<j> pVar = this.f81494a;
            Result.Companion companion = Result.INSTANCE;
            pVar.resumeWith(Result.m139constructorimpl(g.a(th2)));
        }

        @Override // ze0.c
        public void onSubscribe(b bVar) {
            RxAwaitKt.f(this.f81494a, bVar);
        }
    }

    public static final Object a(e eVar, kotlin.coroutines.c<? super j> cVar) {
        q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.c(cVar), 1);
        qVar.A();
        eVar.a(new a(qVar));
        Object objV = qVar.v();
        if (objV == kotlin.coroutines.intrinsics.b.d()) {
            f.c(cVar);
        }
        return objV == kotlin.coroutines.intrinsics.b.d() ? objV : j.f86523a;
    }

    public static final <T> Object b(t<T> tVar, kotlin.coroutines.c<? super T> cVar) {
        return d(tVar, Mode.FIRST, null, cVar, 2, null);
    }

    private static final <T> Object c(t<T> tVar, final Mode mode, final T t11, kotlin.coroutines.c<? super T> cVar) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.c(cVar), 1);
        qVar.A();
        tVar.subscribe(new v<T>() { // from class: kotlinx.coroutines.rx2.RxAwaitKt$awaitOne$2$1

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private b subscription;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private T value;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private boolean seenValue;

            /* JADX INFO: compiled from: RxAwait.kt */
            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f81501a;

                static {
                    int[] iArr = new int[Mode.values().length];
                    iArr[Mode.FIRST.ordinal()] = 1;
                    iArr[Mode.FIRST_OR_DEFAULT.ordinal()] = 2;
                    iArr[Mode.LAST.ordinal()] = 3;
                    iArr[Mode.SINGLE.ordinal()] = 4;
                    f81501a = iArr;
                }
            }

            @Override // ze0.v
            public void onComplete() {
                if (this.seenValue) {
                    if (qVar.isActive()) {
                        p<T> pVar = qVar;
                        Result.Companion companion = Result.INSTANCE;
                        pVar.resumeWith(Result.m139constructorimpl(this.value));
                        return;
                    }
                    return;
                }
                if (mode == Mode.FIRST_OR_DEFAULT) {
                    p<T> pVar2 = qVar;
                    Result.Companion companion2 = Result.INSTANCE;
                    pVar2.resumeWith(Result.m139constructorimpl(t11));
                } else if (qVar.isActive()) {
                    p<T> pVar3 = qVar;
                    Result.Companion companion3 = Result.INSTANCE;
                    pVar3.resumeWith(Result.m139constructorimpl(g.a(new NoSuchElementException(kotlin.jvm.internal.j.p("No value received via onNext for ", mode)))));
                }
            }

            @Override // ze0.v
            public void onError(Throwable th2) {
                p<T> pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.m139constructorimpl(g.a(th2)));
            }

            @Override // ze0.v
            public void onNext(T t12) {
                int i11 = a.f81501a[mode.ordinal()];
                b bVar = null;
                if (i11 == 1 || i11 == 2) {
                    if (this.seenValue) {
                        return;
                    }
                    this.seenValue = true;
                    qVar.resumeWith(Result.m139constructorimpl(t12));
                    b bVar2 = this.subscription;
                    if (bVar2 == null) {
                        kotlin.jvm.internal.j.y("subscription");
                    } else {
                        bVar = bVar2;
                    }
                    bVar.dispose();
                    return;
                }
                if (i11 == 3 || i11 == 4) {
                    if (mode != Mode.SINGLE || !this.seenValue) {
                        this.value = t12;
                        this.seenValue = true;
                        return;
                    }
                    if (qVar.isActive()) {
                        p<T> pVar = qVar;
                        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(kotlin.jvm.internal.j.p("More than one onNext value for ", mode));
                        Result.Companion companion = Result.INSTANCE;
                        pVar.resumeWith(Result.m139constructorimpl(g.a(illegalArgumentException)));
                    }
                    b bVar3 = this.subscription;
                    if (bVar3 == null) {
                        kotlin.jvm.internal.j.y("subscription");
                    } else {
                        bVar = bVar3;
                    }
                    bVar.dispose();
                }
            }

            @Override // ze0.v
            public void onSubscribe(final b bVar) {
                this.subscription = bVar;
                qVar.m(new l<Throwable, j>() { // from class: kotlinx.coroutines.rx2.RxAwaitKt$awaitOne$2$1$onSubscribe$1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ j invoke(Throwable th2) {
                        invoke2(th2);
                        return j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable th2) {
                        bVar.dispose();
                    }
                });
            }
        });
        Object objV = qVar.v();
        if (objV == kotlin.coroutines.intrinsics.b.d()) {
            f.c(cVar);
        }
        return objV;
    }

    static /* synthetic */ Object d(t tVar, Mode mode, Object obj, kotlin.coroutines.c cVar, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = null;
        }
        return c(tVar, mode, obj, cVar);
    }

    public static final <T> Object e(t<T> tVar, kotlin.coroutines.c<? super T> cVar) {
        return d(tVar, Mode.SINGLE, null, cVar, 2, null);
    }

    public static final void f(p<?> pVar, final b bVar) {
        pVar.m(new l<Throwable, j>() { // from class: kotlinx.coroutines.rx2.RxAwaitKt$disposeOnCancellation$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(Throwable th2) {
                invoke2(th2);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                bVar.dispose();
            }
        });
    }
}
