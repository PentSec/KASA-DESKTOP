package com.google.common.collect;

import com.google.common.collect.j0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Serialization.java */
/* JADX INFO: loaded from: classes2.dex */
final class u0 {

    /* JADX INFO: compiled from: Serialization.java */
    static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f7845a;

        void a(T instance, int value) {
            try {
                this.f7845a.set(instance, Integer.valueOf(value));
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }

        void b(T instance, Object value) {
            try {
                this.f7845a.set(instance, value);
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }

        private b(Field field) {
            this.f7845a = field;
            field.setAccessible(true);
        }
    }

    static <T> b<T> a(Class<T> clazz, String fieldName) {
        try {
            return new b<>(clazz.getDeclaredField(fieldName));
        } catch (NoSuchFieldException e11) {
            throw new AssertionError(e11);
        }
    }

    static <K, V> void b(Map<K, V> map, ObjectInputStream stream) throws IOException, ClassNotFoundException {
        c(map, stream, stream.readInt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> void c(Map<K, V> map, ObjectInputStream stream, int size) throws IOException, ClassNotFoundException {
        for (int i11 = 0; i11 < size; i11++) {
            map.put(stream.readObject(), stream.readObject());
        }
    }

    static <K, V> void d(h0<K, V> multimap, ObjectInputStream stream) throws IOException, ClassNotFoundException {
        e(multimap, stream, stream.readInt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> void e(h0<K, V> multimap, ObjectInputStream stream, int distinctKeys) throws IOException, ClassNotFoundException {
        for (int i11 = 0; i11 < distinctKeys; i11++) {
            Collection collection = multimap.get(stream.readObject());
            int i12 = stream.readInt();
            for (int i13 = 0; i13 < i12; i13++) {
                collection.add(stream.readObject());
            }
        }
    }

    static <E> void f(j0<E> multiset, ObjectInputStream stream) throws IOException, ClassNotFoundException {
        g(multiset, stream, stream.readInt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <E> void g(j0<E> multiset, ObjectInputStream stream, int distinctElements) throws IOException, ClassNotFoundException {
        for (int i11 = 0; i11 < distinctElements; i11++) {
            multiset.add(stream.readObject(), stream.readInt());
        }
    }

    static int h(ObjectInputStream stream) throws IOException {
        return stream.readInt();
    }

    static <K, V> void i(Map<K, V> map, ObjectOutputStream stream) throws IOException {
        stream.writeInt(map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
        }
    }

    static <K, V> void j(h0<K, V> multimap, ObjectOutputStream stream) throws IOException {
        stream.writeInt(multimap.asMap().size());
        for (Map.Entry<K, Collection<V>> entry : multimap.asMap().entrySet()) {
            stream.writeObject(entry.getKey());
            stream.writeInt(entry.getValue().size());
            Iterator<V> it = entry.getValue().iterator();
            while (it.hasNext()) {
                stream.writeObject(it.next());
            }
        }
    }

    static <E> void k(j0<E> multiset, ObjectOutputStream stream) throws IOException {
        stream.writeInt(multiset.entrySet().size());
        for (j0.a<E> aVar : multiset.entrySet()) {
            stream.writeObject(aVar.getElement());
            stream.writeInt(aVar.getCount());
        }
    }
}
