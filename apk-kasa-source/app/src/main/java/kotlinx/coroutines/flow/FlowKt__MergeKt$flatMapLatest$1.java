package kotlinx.coroutines.flow;

import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/c;", "it", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@kotlin.coroutines.jvm.internal.d(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", f = "Merge.kt", l = {BR.specialFunctionVisiable, BR.specialFunctionVisiable}, m = "invokeSuspend")
public final class FlowKt__MergeKt$flatMapLatest$1 extends SuspendLambda implements yf0.q<c<Object>, Object, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ yf0.p<Object, kotlin.coroutines.c<? super b<Object>>, Object> $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__MergeKt$flatMapLatest$1(yf0.p<Object, ? super kotlin.coroutines.c<? super b<Object>>, ? extends Object> pVar, kotlin.coroutines.c<? super FlowKt__MergeKt$flatMapLatest$1> cVar) {
        super(3, cVar);
        this.$transform = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        c cVar;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            pf0.g.b(obj);
            cVar = (c) this.L$0;
            Object obj2 = this.L$1;
            yf0.p<Object, kotlin.coroutines.c<? super b<Object>>, Object> pVar = this.$transform;
            this.L$0 = cVar;
            this.label = 1;
            obj = pVar.mo6invoke(obj2, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
                return pf0.j.f86523a;
            }
            cVar = (c) this.L$0;
            pf0.g.b(obj);
        }
        this.L$0 = null;
        this.label = 2;
        if (d.d(cVar, (b) obj, this) == objD) {
            return objD;
        }
        return pf0.j.f86523a;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        c cVar = (c) this.L$0;
        b bVar = (b) this.$transform.mo6invoke(this.L$1, this);
        kotlin.jvm.internal.i.c(0);
        d.d(cVar, bVar, this);
        kotlin.jvm.internal.i.c(1);
        return pf0.j.f86523a;
    }

    @Override // yf0.q
    public final Object invoke(c<Object> cVar, Object obj, kotlin.coroutines.c<? super pf0.j> cVar2) {
        FlowKt__MergeKt$flatMapLatest$1 flowKt__MergeKt$flatMapLatest$1 = new FlowKt__MergeKt$flatMapLatest$1(this.$transform, cVar2);
        flowKt__MergeKt$flatMapLatest$1.L$0 = cVar;
        flowKt__MergeKt$flatMapLatest$1.L$1 = obj;
        return flowKt__MergeKt$flatMapLatest$1.invokeSuspend(pf0.j.f86523a);
    }
}
