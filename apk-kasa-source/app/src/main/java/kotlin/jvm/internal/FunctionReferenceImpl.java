package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes8.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i11, fg0.d dVar, String str, String str2) {
        super(i11, CallableReference.NO_RECEIVER, ((c) dVar).a(), str, str2, !(dVar instanceof fg0.c) ? 1 : 0);
    }

    public FunctionReferenceImpl(int i11, Class cls, String str, String str2, int i12) {
        super(i11, CallableReference.NO_RECEIVER, cls, str, str2, i12);
    }

    public FunctionReferenceImpl(int i11, Object obj, Class cls, String str, String str2, int i12) {
        super(i11, obj, cls, str, str2, i12);
    }
}
