package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: compiled from: StackTraceRecovery.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001c\u0010\b\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007\"\u001c\u0010\n\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007*\f\b\u0000\u0010\f\"\u00020\u000b2\u00020\u000b*\f\b\u0000\u0010\u000e\"\u00020\r2\u00020\r¨\u0006\u000f"}, d2 = {"", ExifInterface.LONGITUDE_EAST, "exception", "a", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "baseContinuationImplClassName", "b", "stackTraceRecoveryClassName", "Lkotlin/coroutines/jvm/internal/c;", "CoroutineStackFrame", "Ljava/lang/StackTraceElement;", "StackTraceElement", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f81463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f81464b;

    static {
        Object objM139constructorimpl;
        Object objM139constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM139constructorimpl = Result.m139constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM139constructorimpl = Result.m139constructorimpl(pf0.g.a(th2));
        }
        if (Result.m142exceptionOrNullimpl(objM139constructorimpl) != null) {
            objM139constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f81463a = (String) objM139constructorimpl;
        try {
            objM139constructorimpl2 = Result.m139constructorimpl(x.class.getCanonicalName());
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM139constructorimpl2 = Result.m139constructorimpl(pf0.g.a(th3));
        }
        if (Result.m142exceptionOrNullimpl(objM139constructorimpl2) != null) {
            objM139constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f81464b = (String) objM139constructorimpl2;
    }

    public static final <E extends Throwable> E a(E e11) {
        return e11;
    }
}
