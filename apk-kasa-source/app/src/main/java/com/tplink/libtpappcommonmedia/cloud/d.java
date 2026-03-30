package com.tplink.libtpappcommonmedia.cloud;

import androidx.annotation.NonNull;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: MediaCloudRepositoryProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f68047c = d.class.getSimpleName() + ".DefaultKey";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f68048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f68049b;

    /* JADX INFO: compiled from: MediaCloudRepositoryProvider.java */
    public interface a {
        @NonNull
        <T extends com.tplink.libtpappcommonmedia.cloud.a> T create(@NonNull Class<T> repositoryClass);
    }

    public d(@NonNull a factory, @NonNull f mediaCloudRepositoryStore) {
        this.f68048a = factory;
        this.f68049b = mediaCloudRepositoryStore;
    }

    @NonNull
    public <T extends com.tplink.libtpappcommonmedia.cloud.a> T a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) b(f68047c + SSLClient.COLON + canonicalName, cls);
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
    public <T extends com.tplink.libtpappcommonmedia.cloud.a> T b(@NonNull String str, @NonNull Class<T> cls) {
        T t11 = (T) this.f68049b.a(str);
        if (cls.isInstance(t11)) {
            return t11;
        }
        T t12 = (T) this.f68048a.create(cls);
        this.f68049b.b(str, t12);
        return t12;
    }
}
