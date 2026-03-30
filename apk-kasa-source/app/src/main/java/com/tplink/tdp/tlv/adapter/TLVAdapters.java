package com.tplink.tdp.tlv.adapter;

/* JADX INFO: loaded from: classes6.dex */
public class TLVAdapters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<String> f71907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f71908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<Integer> f71909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f71910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<Boolean> f71911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f71912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<Byte> f71913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f71914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<Double> f71915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f71916j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<Float> f71917k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f71918l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<Long> f71919m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f71920n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<Short> f71921o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f71922p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<Character> f71923q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f71924r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final com.tplink.tdp.tlv.adapter.c<fe0.c> f71925s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f71926t;

    static class a implements d {
        a() {
        }

        @Override // com.tplink.tdp.tlv.adapter.d
        public <T> com.tplink.tdp.tlv.adapter.c<T> a(fe0.a aVar, e<T> eVar) {
            if (fe0.c.class.isAssignableFrom(eVar.a())) {
                return TLVAdapters.f71925s;
            }
            return null;
        }
    }

    static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f71927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.tplink.tdp.tlv.adapter.c f71928b;

        b(Class cls, com.tplink.tdp.tlv.adapter.c cVar) {
            this.f71927a = cls;
            this.f71928b = cVar;
        }

        @Override // com.tplink.tdp.tlv.adapter.d
        public <T> com.tplink.tdp.tlv.adapter.c<T> a(fe0.a aVar, e<T> eVar) {
            if (eVar.a() == this.f71927a) {
                return this.f71928b;
            }
            return null;
        }
    }

    static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f71929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f71930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.tplink.tdp.tlv.adapter.c f71931c;

        c(Class cls, Class cls2, com.tplink.tdp.tlv.adapter.c cVar) {
            this.f71929a = cls;
            this.f71930b = cls2;
            this.f71931c = cVar;
        }

        @Override // com.tplink.tdp.tlv.adapter.d
        public <T> com.tplink.tdp.tlv.adapter.c<T> a(fe0.a aVar, e<T> eVar) {
            Class<? super T> clsA = eVar.a();
            if (clsA == this.f71929a || clsA == this.f71930b) {
                return this.f71931c;
            }
            return null;
        }
    }

    static {
        com.tplink.tdp.tlv.adapter.c<String> cVar = new com.tplink.tdp.tlv.adapter.c<String>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.1
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public String a(he0.a aVar) {
                return aVar.m();
            }
        };
        f71907a = cVar;
        f71908b = b(String.class, cVar);
        com.tplink.tdp.tlv.adapter.c<Integer> cVar2 = new com.tplink.tdp.tlv.adapter.c<Integer>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.2
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer a(he0.a aVar) {
                return aVar.i();
            }
        };
        f71909c = cVar2;
        f71910d = c(Integer.TYPE, Integer.class, cVar2);
        com.tplink.tdp.tlv.adapter.c<Boolean> cVar3 = new com.tplink.tdp.tlv.adapter.c<Boolean>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.3
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean a(he0.a aVar) {
                return aVar.d();
            }
        };
        f71911e = cVar3;
        f71912f = c(Boolean.TYPE, Boolean.class, cVar3);
        com.tplink.tdp.tlv.adapter.c<Byte> cVar4 = new com.tplink.tdp.tlv.adapter.c<Byte>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.4
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Byte a(he0.a aVar) {
                return aVar.e();
            }
        };
        f71913g = cVar4;
        f71914h = c(Byte.TYPE, Byte.class, cVar4);
        com.tplink.tdp.tlv.adapter.c<Double> cVar5 = new com.tplink.tdp.tlv.adapter.c<Double>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.5
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Double a(he0.a aVar) {
                return aVar.g();
            }
        };
        f71915i = cVar5;
        f71916j = c(Double.TYPE, Double.class, cVar5);
        com.tplink.tdp.tlv.adapter.c<Float> cVar6 = new com.tplink.tdp.tlv.adapter.c<Float>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.6
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Float a(he0.a aVar) {
                return aVar.h();
            }
        };
        f71917k = cVar6;
        f71918l = c(Float.TYPE, Float.class, cVar6);
        com.tplink.tdp.tlv.adapter.c<Long> cVar7 = new com.tplink.tdp.tlv.adapter.c<Long>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.7
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Long a(he0.a aVar) {
                return aVar.k();
            }
        };
        f71919m = cVar7;
        f71920n = c(Long.TYPE, Long.class, cVar7);
        com.tplink.tdp.tlv.adapter.c<Short> cVar8 = new com.tplink.tdp.tlv.adapter.c<Short>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.8
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Short a(he0.a aVar) {
                return aVar.l();
            }
        };
        f71921o = cVar8;
        f71922p = c(Short.TYPE, Short.class, cVar8);
        com.tplink.tdp.tlv.adapter.c<Character> cVar9 = new com.tplink.tdp.tlv.adapter.c<Character>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.9
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Character a(he0.a aVar) {
                return aVar.f();
            }
        };
        f71923q = cVar9;
        f71924r = c(Character.TYPE, Character.class, cVar9);
        f71925s = new com.tplink.tdp.tlv.adapter.c<fe0.c>() { // from class: com.tplink.tdp.tlv.adapter.TLVAdapters.10
            @Override // com.tplink.tdp.tlv.adapter.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public fe0.c a(he0.a aVar) {
                aVar.o();
                return new fe0.c();
            }
        };
        f71926t = new a();
    }

    private static <TT> d b(Class<TT> cls, com.tplink.tdp.tlv.adapter.c<TT> cVar) {
        return new b(cls, cVar);
    }

    private static <TT> d c(Class<TT> cls, Class<TT> cls2, com.tplink.tdp.tlv.adapter.c<TT> cVar) {
        return new c(cls, cls2, cVar);
    }
}
