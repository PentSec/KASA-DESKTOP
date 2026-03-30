package w3;

import com.google.common.base.l;
import com.google.common.base.r;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.g1;
import com.google.common.collect.h0;
import com.google.common.reflect.TypeToken;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: SubscriberRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.common.cache.g<Class<?>, ImmutableList<Method>> f91944c = CacheBuilder.A().G().c(new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.common.cache.g<Class<?>, ImmutableSet<Class<?>>> f91945d = CacheBuilder.A().G().c(new b());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, CopyOnWriteArraySet<h>> f91946a = Maps.o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f91947b;

    /* JADX INFO: compiled from: SubscriberRegistry.java */
    class a extends CacheLoader<Class<?>, ImmutableList<Method>> {
        a() {
        }

        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ImmutableList<Method> a(Class<?> concreteClass) throws Exception {
            return k.e(concreteClass);
        }
    }

    /* JADX INFO: compiled from: SubscriberRegistry.java */
    class b extends CacheLoader<Class<?>, ImmutableSet<Class<?>>> {
        b() {
        }

        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ImmutableSet<Class<?>> a(Class<?> concreteClass) {
            return ImmutableSet.copyOf((Collection) TypeToken.of((Class) concreteClass).getTypes().rawTypes());
        }
    }

    /* JADX INFO: compiled from: SubscriberRegistry.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f91948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<Class<?>> f91949b;

        c(Method method) {
            this.f91948a = method.getName();
            this.f91949b = Arrays.asList(method.getParameterTypes());
        }

        public boolean equals(Object o11) {
            if (!(o11 instanceof c)) {
                return false;
            }
            c cVar = (c) o11;
            return this.f91948a.equals(cVar.f91948a) && this.f91949b.equals(cVar.f91949b);
        }

        public int hashCode() {
            return com.google.common.base.i.b(this.f91948a, this.f91949b);
        }
    }

    k(e bus) {
        this.f91947b = (e) l.r(bus);
    }

    private h0<Class<?>, h> b(Object listener) {
        HashMultimap hashMultimapCreate = HashMultimap.create();
        g1<Method> it = d(listener.getClass()).iterator();
        while (it.hasNext()) {
            Method next = it.next();
            hashMultimapCreate.put(next.getParameterTypes()[0], h.c(this.f91947b, listener, next));
        }
        return hashMultimapCreate;
    }

    static ImmutableSet<Class<?>> c(Class<?> concreteClass) {
        try {
            return f91945d.getUnchecked(concreteClass);
        } catch (UncheckedExecutionException e11) {
            throw r.e(e11.getCause());
        }
    }

    private static ImmutableList<Method> d(Class<?> clazz) {
        try {
            return f91944c.getUnchecked(clazz);
        } catch (UncheckedExecutionException e11) {
            r.f(e11.getCause());
            throw e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImmutableList<Method> e(Class<?> clazz) {
        Set setRawTypes = TypeToken.of((Class) clazz).getTypes().rawTypes();
        HashMap mapP = Maps.p();
        Iterator it = setRawTypes.iterator();
        while (it.hasNext()) {
            for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                if (method.isAnnotationPresent(f.class) && !method.isSynthetic()) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    l.l(parameterTypes.length == 1, "Method %s has @Subscribe annotation but has %s parameters. Subscriber methods must have exactly 1 parameter.", method, parameterTypes.length);
                    l.n(!parameterTypes[0].isPrimitive(), "@Subscribe method %s's parameter is %s. Subscriber methods cannot accept primitives. Consider changing the parameter to %s.", method, parameterTypes[0].getName(), com.google.common.primitives.f.d(parameterTypes[0]).getSimpleName());
                    c cVar = new c(method);
                    if (!mapP.containsKey(cVar)) {
                        mapP.put(cVar, method);
                    }
                }
            }
        }
        return ImmutableList.copyOf(mapP.values());
    }

    Iterator<h> f(Object event) {
        ImmutableSet<Class<?>> immutableSetC = c(event.getClass());
        ArrayList arrayListL = Lists.l(immutableSetC.size());
        g1<Class<?>> it = immutableSetC.iterator();
        while (it.hasNext()) {
            CopyOnWriteArraySet<h> copyOnWriteArraySet = this.f91946a.get(it.next());
            if (copyOnWriteArraySet != null) {
                arrayListL.add(copyOnWriteArraySet.iterator());
            }
        }
        return Iterators.e(arrayListL.iterator());
    }

    void g(Object listener) {
        for (Map.Entry<Class<?>, Collection<h>> entry : b(listener).asMap().entrySet()) {
            Class<?> key = entry.getKey();
            Collection<h> value = entry.getValue();
            CopyOnWriteArraySet<h> copyOnWriteArraySet = this.f91946a.get(key);
            if (copyOnWriteArraySet == null) {
                CopyOnWriteArraySet<h> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
                copyOnWriteArraySet = (CopyOnWriteArraySet) com.google.common.base.g.a(this.f91946a.putIfAbsent(key, copyOnWriteArraySet2), copyOnWriteArraySet2);
            }
            copyOnWriteArraySet.addAll(value);
        }
    }

    void h(Object listener) {
        for (Map.Entry<Class<?>, Collection<h>> entry : b(listener).asMap().entrySet()) {
            Class<?> key = entry.getKey();
            Collection<h> value = entry.getValue();
            CopyOnWriteArraySet<h> copyOnWriteArraySet = this.f91946a.get(key);
            if (copyOnWriteArraySet == null || !copyOnWriteArraySet.removeAll(value)) {
                throw new IllegalArgumentException("missing event subscriber for an annotated method. Is " + listener + " registered?");
            }
        }
    }
}
