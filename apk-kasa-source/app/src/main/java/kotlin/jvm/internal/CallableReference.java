package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KVisibility;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CallableReference implements fg0.b, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.f81156a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient fg0.b reflected;
    private final String signature;

    private static class NoReceiver implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final NoReceiver f81156a = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() throws ObjectStreamException {
            return f81156a;
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    @Override // fg0.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // fg0.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public fg0.b compute() {
        fg0.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        fg0.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    protected abstract fg0.b computeReflected();

    @Override // fg0.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // fg0.b
    public String getName() {
        return this.name;
    }

    public fg0.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? m.c(cls) : m.b(cls);
    }

    @Override // fg0.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    protected fg0.b getReflected() {
        fg0.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // fg0.b
    public fg0.n getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // fg0.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // fg0.b
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // fg0.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // fg0.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // fg0.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // fg0.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    protected CallableReference(Object obj, Class cls, String str, String str2, boolean z11) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z11;
    }
}
