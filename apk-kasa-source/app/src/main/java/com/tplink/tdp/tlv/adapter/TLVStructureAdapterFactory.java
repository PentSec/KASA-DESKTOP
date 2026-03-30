package com.tplink.tdp.tlv.adapter;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TLVStructureAdapterFactory implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.tplink.tdp.tlv.adapter.a f71932a;

    static final class Adapter<T> extends c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.tplink.tdp.tlv.adapter.b<T> f71933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Short, b> f71934b;

        Adapter(com.tplink.tdp.tlv.adapter.b<T> bVar, Map<Short, b> map) {
            this.f71933a = bVar;
            this.f71934b = map;
        }

        @Override // com.tplink.tdp.tlv.adapter.c
        public T a(he0.a aVar) {
            try {
                T tA = this.f71933a.a();
                while (aVar.b()) {
                    b bVar = this.f71934b.get(Short.valueOf(aVar.n()));
                    if (bVar == null) {
                        aVar.o();
                    } else {
                        bVar.a(aVar, tA);
                    }
                }
                return tA;
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return null;
            }
        }
    }

    class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f71935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Field f71936d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(short s11, boolean z11, c cVar, Field field) {
            super(s11, z11);
            this.f71935c = cVar;
            this.f71936d = field;
        }

        @Override // com.tplink.tdp.tlv.adapter.TLVStructureAdapterFactory.b
        public void a(he0.a aVar, Object obj) throws IllegalAccessException {
            c cVar = this.f71935c;
            if (cVar == null) {
                return;
            }
            if (!this.f71939b) {
                this.f71936d.set(obj, cVar.a(aVar));
            } else {
                this.f71936d.set(obj, this.f71935c.a(new he0.a(aVar.o())));
            }
        }
    }

    static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final short f71938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f71939b;

        b(short s11, boolean z11) {
            this.f71938a = s11;
            this.f71939b = z11;
        }

        public abstract void a(he0.a aVar, Object obj) throws IllegalAccessException;
    }

    public TLVStructureAdapterFactory(com.tplink.tdp.tlv.adapter.a aVar) {
        this.f71932a = aVar;
    }

    private b b(fe0.a aVar, short s11, Field field) {
        Class<?> type = field.getType();
        return new a(s11, type.isAnnotationPresent(ge0.b.class), c(aVar, new e<>(type, field.getGenericType()), field.isAnnotationPresent(ge0.a.class) ? (ge0.a) field.getAnnotation(ge0.a.class) : null), field);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.tplink.tdp.tlv.adapter.c<?> c(fe0.a r3, com.tplink.tdp.tlv.adapter.e<?> r4, ge0.a r5) {
        /*
            r2 = this;
            if (r5 == 0) goto L27
            com.tplink.tdp.tlv.adapter.a r0 = r2.f71932a
            com.tplink.tdp.tlv.adapter.e r1 = new com.tplink.tdp.tlv.adapter.e
            java.lang.Class r5 = r5.value()
            r1.<init>(r5)
            com.tplink.tdp.tlv.adapter.b r5 = r0.a(r1)
            java.lang.Object r5 = r5.a()
            boolean r0 = r5 instanceof com.tplink.tdp.tlv.adapter.c
            if (r0 == 0) goto L1c
            com.tplink.tdp.tlv.adapter.c r5 = (com.tplink.tdp.tlv.adapter.c) r5
            goto L28
        L1c:
            boolean r0 = r5 instanceof com.tplink.tdp.tlv.adapter.d
            if (r0 == 0) goto L27
            com.tplink.tdp.tlv.adapter.d r5 = (com.tplink.tdp.tlv.adapter.d) r5
            com.tplink.tdp.tlv.adapter.c r5 = r5.a(r3, r4)
            goto L28
        L27:
            r5 = 0
        L28:
            if (r5 != 0) goto L2e
            com.tplink.tdp.tlv.adapter.c r5 = r3.b(r4)
        L2e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tdp.tlv.adapter.TLVStructureAdapterFactory.c(fe0.a, com.tplink.tdp.tlv.adapter.e, ge0.a):com.tplink.tdp.tlv.adapter.c");
    }

    private Map<Short, b> d(fe0.a aVar, e eVar) {
        HashMap map = new HashMap();
        for (Class<?> clsA = eVar.a(); clsA != Object.class; clsA = f.c(clsA)) {
            Field[] declaredFields = clsA.getDeclaredFields();
            short[] sArrC = aVar.c();
            boolean z11 = sArrC != null && sArrC.length > 0;
            for (Field field : declaredFields) {
                if (field.isAnnotationPresent(ge0.c.class)) {
                    field.setAccessible(true);
                    short sValue = ((ge0.c) field.getAnnotation(ge0.c.class)).value();
                    if (!z11 || !e(sArrC, sValue)) {
                        map.put(Short.valueOf(sValue), b(aVar, sValue, field));
                    }
                }
            }
        }
        return map;
    }

    private boolean e(short[] sArr, short s11) {
        for (short s12 : sArr) {
            if (s12 == s11) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tplink.tdp.tlv.adapter.d
    public <T> c<T> a(fe0.a aVar, e<T> eVar) {
        if (Object.class.isAssignableFrom(eVar.a())) {
            return new Adapter(this.f71932a.a(eVar), d(aVar, eVar));
        }
        return null;
    }
}
