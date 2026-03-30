package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.o1;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001f\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096Aø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/flow/c1;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/f1;", "", "Lkotlinx/coroutines/flow/c;", "collector", "", "a", "(Lkotlinx/coroutines/flow/c;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/o1;", "Lkotlinx/coroutines/o1;", "job", "flow", "<init>", "(Lkotlinx/coroutines/flow/f1;Lkotlinx/coroutines/o1;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
final class c1<T> implements f1<T>, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o1 job;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ f1<T> f81374b;

    /* JADX WARN: Multi-variable type inference failed */
    public c1(f1<? extends T> f1Var, o1 o1Var) {
        this.job = o1Var;
        this.f81374b = f1Var;
    }

    @Override // kotlinx.coroutines.flow.e1, kotlinx.coroutines.flow.b
    public Object a(c<? super T> cVar, kotlin.coroutines.c<?> cVar2) {
        return this.f81374b.a(cVar, cVar2);
    }
}
