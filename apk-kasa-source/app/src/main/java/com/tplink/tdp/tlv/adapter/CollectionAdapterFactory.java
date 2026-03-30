package com.tplink.tdp.tlv.adapter;

import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public class CollectionAdapterFactory implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f71903a;

    static final class Adapter<E> extends c<Collection<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b<? extends Collection> f71904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c<E> f71905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f71906c;

        Adapter(b<? extends Collection> bVar, c<E> cVar, boolean z11) {
            this.f71904a = bVar;
            this.f71905b = cVar;
            this.f71906c = z11;
        }

        @Override // com.tplink.tdp.tlv.adapter.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Collection<E> a(he0.a aVar) {
            Collection<E> collectionA = this.f71904a.a();
            do {
                if (this.f71906c) {
                    collectionA.add(this.f71905b.a(new he0.a(aVar.o())));
                } else {
                    collectionA.add(this.f71905b.a(aVar));
                }
                if (!aVar.b()) {
                    break;
                }
            } while (aVar.a() == aVar.c());
            return collectionA;
        }
    }

    public CollectionAdapterFactory(a aVar) {
        this.f71903a = aVar;
    }

    @Override // com.tplink.tdp.tlv.adapter.d
    public <T> c<T> a(fe0.a aVar, e<T> eVar) {
        Type[] typeArrB;
        if (!Collection.class.isAssignableFrom(eVar.a()) || (typeArrB = eVar.b()) == null || typeArrB.length < 1) {
            return null;
        }
        Type type = typeArrB[0];
        if (type instanceof Class) {
            return new Adapter(this.f71903a.a(eVar), aVar.b(new e<>(type)), ((Class) type).isAnnotationPresent(ge0.b.class));
        }
        return null;
    }
}
