package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: Zip.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/c;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@kotlin.coroutines.jvm.internal.d(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1", f = "Zip.kt", l = {273}, m = "invokeSuspend")
public final class FlowKt__ZipKt$combineTransformUnsafe$1 extends SuspendLambda implements yf0.p<c<Object>, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ b<Object>[] $flows;
    final /* synthetic */ yf0.q<c<Object>, Object[], kotlin.coroutines.c<? super pf0.j>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Zip.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/c;", "", "it", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    @kotlin.coroutines.jvm.internal.d(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1$1", f = "Zip.kt", l = {273}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements yf0.q<c<Object>, Object[], kotlin.coroutines.c<? super pf0.j>, Object> {
        final /* synthetic */ yf0.q<c<Object>, Object[], kotlin.coroutines.c<? super pf0.j>, Object> $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(yf0.q<? super c<Object>, ? super Object[], ? super kotlin.coroutines.c<? super pf0.j>, ? extends Object> qVar, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(3, cVar);
            this.$transform = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            if (i11 == 0) {
                pf0.g.b(obj);
                c<Object> cVar = (c) this.L$0;
                Object[] objArr = (Object[]) this.L$1;
                yf0.q<c<Object>, Object[], kotlin.coroutines.c<? super pf0.j>, Object> qVar = this.$transform;
                this.L$0 = null;
                this.label = 1;
                if (qVar.invoke(cVar, objArr, this) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            return pf0.j.f86523a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$transform.invoke((c) this.L$0, (Object[]) this.L$1, this);
            return pf0.j.f86523a;
        }

        @Override // yf0.q
        public final Object invoke(c<Object> cVar, Object[] objArr, kotlin.coroutines.c<? super pf0.j> cVar2) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, cVar2);
            anonymousClass1.L$0 = cVar;
            anonymousClass1.L$1 = objArr;
            return anonymousClass1.invokeSuspend(pf0.j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ZipKt$combineTransformUnsafe$1(b<Object>[] bVarArr, yf0.q<? super c<Object>, ? super Object[], ? super kotlin.coroutines.c<? super pf0.j>, ? extends Object> qVar, kotlin.coroutines.c<? super FlowKt__ZipKt$combineTransformUnsafe$1> cVar) {
        super(2, cVar);
        this.$flows = bVarArr;
        this.$transform = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        FlowKt__ZipKt$combineTransformUnsafe$1 flowKt__ZipKt$combineTransformUnsafe$1 = new FlowKt__ZipKt$combineTransformUnsafe$1(this.$flows, this.$transform, cVar);
        flowKt__ZipKt$combineTransformUnsafe$1.L$0 = obj;
        return flowKt__ZipKt$combineTransformUnsafe$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            pf0.g.b(obj);
            c cVar = (c) this.L$0;
            b<Object>[] bVarArr = this.$flows;
            yf0.a aVarB = FlowKt__ZipKt.b();
            kotlin.jvm.internal.j.l();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, null);
            this.label = 1;
            if (CombineKt.a(cVar, bVarArr, aVarB, anonymousClass1, this) == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pf0.g.b(obj);
        }
        return pf0.j.f86523a;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        c cVar = (c) this.L$0;
        b<Object>[] bVarArr = this.$flows;
        yf0.a aVarB = FlowKt__ZipKt.b();
        kotlin.jvm.internal.j.l();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, null);
        kotlin.jvm.internal.i.c(0);
        CombineKt.a(cVar, bVarArr, aVarB, anonymousClass1, this);
        kotlin.jvm.internal.i.c(1);
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(c<Object> cVar, kotlin.coroutines.c<? super pf0.j> cVar2) {
        return ((FlowKt__ZipKt$combineTransformUnsafe$1) create(cVar, cVar2)).invokeSuspend(pf0.j.f86523a);
    }
}
