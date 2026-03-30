package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes8.dex */
public class FunctionReference extends CallableReference implements h, fg0.e {
    private final int arity;
    private final int flags;

    public FunctionReference(int i11) {
        this(i11, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected fg0.b computeReflected() {
        return m.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && j.c(getBoundReceiver(), functionReference.getBoundReceiver()) && j.c(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof fg0.e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // fg0.e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // fg0.e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // fg0.e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // fg0.e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, fg0.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        fg0.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public FunctionReference(int i11, Object obj) {
        this(i11, obj, null, null, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.CallableReference
    public fg0.e getReflected() {
        return (fg0.e) super.getReflected();
    }

    public FunctionReference(int i11, Object obj, Class cls, String str, String str2, int i12) {
        super(obj, cls, str, str2, (i12 & 1) == 1);
        this.arity = i11;
        this.flags = i12 >> 1;
    }
}
