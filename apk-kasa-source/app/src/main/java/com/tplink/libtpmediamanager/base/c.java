package com.tplink.libtpmediamanager.base;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpmediastatistics.SSLClient;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: MediaRepositoryProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f69928c = c.class.getSimpleName() + ".DefaultKey";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f69929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f69930b;

    /* JADX INFO: compiled from: MediaRepositoryProvider.java */
    public interface a {
        @NonNull
        <T extends com.tplink.libtpmediamanager.base.b> T a(@NonNull TPMediaDeviceContext context, @NonNull Class<T> repositoryClass);
    }

    /* JADX INFO: compiled from: MediaRepositoryProvider.java */
    public static class b implements a {
        @Override // com.tplink.libtpmediamanager.base.c.a
        @NonNull
        public <T extends com.tplink.libtpmediamanager.base.b> T a(@NonNull TPMediaDeviceContext ioTDeviceContext, @NonNull Class<T> repositoryClass) {
            try {
                Constructor<T> declaredConstructor = repositoryClass.getDeclaredConstructor(ioTDeviceContext.getClass());
                declaredConstructor.setAccessible(true);
                T tNewInstance = declaredConstructor.newInstance(ioTDeviceContext);
                tNewInstance.loadCacheData();
                return tNewInstance;
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + repositoryClass, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + repositoryClass, e12);
            } catch (NoSuchMethodException e13) {
                throw new RuntimeException("Cannot create an instance of " + repositoryClass, e13);
            } catch (InvocationTargetException e14) {
                throw new RuntimeException("Cannot create an instance of " + repositoryClass, e14);
            }
        }
    }

    public c(@NonNull a factory, @NonNull e mediaRepositoryStore) {
        this.f69929a = factory;
        this.f69930b = mediaRepositoryStore;
    }

    @NonNull
    public <T extends com.tplink.libtpmediamanager.base.b> T a(@NonNull TPMediaDeviceContext tPMediaDeviceContext, @NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) b(f69928c + SSLClient.COLON + canonicalName, tPMediaDeviceContext, cls);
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
    public <T extends com.tplink.libtpmediamanager.base.b> T b(@NonNull String str, @NonNull TPMediaDeviceContext tPMediaDeviceContext, @NonNull Class<T> cls) {
        T t11 = (T) this.f69930b.b(str);
        if (cls.isInstance(t11)) {
            return t11;
        }
        T t12 = (T) this.f69929a.a(tPMediaDeviceContext, cls);
        this.f69930b.c(str, t12);
        return t12;
    }
}
