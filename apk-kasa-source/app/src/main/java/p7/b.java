package p7;

import androidx.annotation.NonNull;
import com.tplink.libtpmediastatistics.SSLClient;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: CloudRepositoryProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f86318c = b.class.getSimpleName() + ".DefaultKey";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f86319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p7.c f86320b;

    /* JADX INFO: compiled from: CloudRepositoryProvider.java */
    public interface a {
        @NonNull
        <T extends p7.a> T create(@NonNull Class<T> cls);
    }

    /* JADX INFO: renamed from: p7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloudRepositoryProvider.java */
    public static class C0675b implements a {
        @Override // p7.b.a
        @NonNull
        public <T extends p7.a> T create(@NonNull Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            }
        }
    }

    /* JADX INFO: compiled from: CloudRepositoryProvider.java */
    public static class c extends C0675b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final o7.b f86321a;

        public c(o7.b bVar) {
            this.f86321a = bVar;
        }

        @Override // p7.b.C0675b, p7.b.a
        @NonNull
        public <T extends p7.a> T create(@NonNull Class<T> cls) {
            if (!p7.a.class.isAssignableFrom(cls)) {
                return (T) super.create(cls);
            }
            try {
                return cls.getConstructor(o7.b.class).newInstance(this.f86321a);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (NoSuchMethodException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            } catch (InvocationTargetException e14) {
                throw new RuntimeException("Cannot create an instance of " + cls, e14);
            }
        }
    }

    public b(@NonNull a aVar, @NonNull p7.c cVar) {
        this.f86319a = aVar;
        this.f86320b = cVar;
    }

    @NonNull
    public <T extends p7.a> T a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) b(f86318c + SSLClient.COLON + canonicalName, cls);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NonNull
    public <T extends p7.a> T b(@NonNull String str, @NonNull Class<T> cls) {
        T t11 = (T) this.f86320b.b(str);
        if (cls.isInstance(t11)) {
            return t11;
        }
        T t12 = (T) this.f86319a.create(cls);
        this.f86320b.c(str, t12);
        return t12;
    }
}
