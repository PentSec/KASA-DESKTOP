package wg0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ArraysMapper.java */
/* JADX INFO: loaded from: classes8.dex */
public class a<T> extends wg0.f<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static wg0.f<int[]> f92090c = new h(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static wg0.f<Integer[]> f92091d = new i(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static wg0.f<short[]> f92092e = new j(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static wg0.f<Short[]> f92093f = new k(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static wg0.f<byte[]> f92094g = new l(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static wg0.f<Byte[]> f92095h = new m(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static wg0.f<char[]> f92096i = new n(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static wg0.f<Character[]> f92097j = new o(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static wg0.f<long[]> f92098k = new p(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static wg0.f<Long[]> f92099l = new C0786a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static wg0.f<float[]> f92100m = new b(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static wg0.f<Float[]> f92101n = new c(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static wg0.f<double[]> f92102o = new d(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static wg0.f<Double[]> f92103p = new e(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static wg0.f<boolean[]> f92104q = new f(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static wg0.f<Boolean[]> f92105r = new g(null);

    /* JADX INFO: renamed from: wg0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArraysMapper.java */
    static class C0786a extends a<Long[]> {
        C0786a(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Long[] b(Object obj) {
            List list = (List) obj;
            Long[] lArr = new Long[list.size()];
            int i11 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Float) {
                        lArr[i11] = (Long) obj2;
                    } else {
                        lArr[i11] = Long.valueOf(((Number) obj2).longValue());
                    }
                    i11++;
                }
            }
            return lArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class b extends a<float[]> {
        b(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public float[] b(Object obj) {
            List list = (List) obj;
            float[] fArr = new float[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                fArr[i11] = ((Number) it.next()).floatValue();
                i11++;
            }
            return fArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class c extends a<Float[]> {
        c(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Float[] b(Object obj) {
            List list = (List) obj;
            Float[] fArr = new Float[list.size()];
            int i11 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Float) {
                        fArr[i11] = (Float) obj2;
                    } else {
                        fArr[i11] = Float.valueOf(((Number) obj2).floatValue());
                    }
                    i11++;
                }
            }
            return fArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class d extends a<double[]> {
        d(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public double[] b(Object obj) {
            List list = (List) obj;
            double[] dArr = new double[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                dArr[i11] = ((Number) it.next()).doubleValue();
                i11++;
            }
            return dArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class e extends a<Double[]> {
        e(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Double[] b(Object obj) {
            List list = (List) obj;
            Double[] dArr = new Double[list.size()];
            int i11 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Double) {
                        dArr[i11] = (Double) obj2;
                    } else {
                        dArr[i11] = Double.valueOf(((Number) obj2).doubleValue());
                    }
                    i11++;
                }
            }
            return dArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class f extends a<boolean[]> {
        f(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean[] b(Object obj) {
            List list = (List) obj;
            boolean[] zArr = new boolean[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                zArr[i11] = ((Boolean) it.next()).booleanValue();
                i11++;
            }
            return zArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class g extends a<Boolean[]> {
        g(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean[] b(Object obj) {
            List list = (List) obj;
            Boolean[] boolArr = new Boolean[list.size()];
            int i11 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Boolean) {
                        boolArr[i11] = Boolean.valueOf(((Boolean) obj2).booleanValue());
                    } else {
                        if (!(obj2 instanceof Number)) {
                            throw new RuntimeException("can not convert " + obj2 + " toBoolean");
                        }
                        boolArr[i11] = Boolean.valueOf(((Number) obj2).intValue() != 0);
                    }
                    i11++;
                }
            }
            return boolArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class h extends a<int[]> {
        h(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int[] b(Object obj) {
            List list = (List) obj;
            int[] iArr = new int[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                iArr[i11] = ((Number) it.next()).intValue();
                i11++;
            }
            return iArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class i extends a<Integer[]> {
        i(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer[] b(Object obj) {
            List list = (List) obj;
            Integer[] numArr = new Integer[list.size()];
            int i11 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Integer) {
                        numArr[i11] = (Integer) obj2;
                    } else {
                        numArr[i11] = Integer.valueOf(((Number) obj2).intValue());
                    }
                    i11++;
                }
            }
            return numArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class j extends a<short[]> {
        j(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public short[] b(Object obj) {
            List list = (List) obj;
            short[] sArr = new short[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                sArr[i11] = ((Number) it.next()).shortValue();
                i11++;
            }
            return sArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class k extends a<Short[]> {
        k(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Short[] b(Object obj) {
            List list = (List) obj;
            Short[] shArr = new Short[list.size()];
            int i11 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Short) {
                        shArr[i11] = (Short) obj2;
                    } else {
                        shArr[i11] = Short.valueOf(((Number) obj2).shortValue());
                    }
                    i11++;
                }
            }
            return shArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class l extends a<byte[]> {
        l(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public byte[] b(Object obj) {
            List list = (List) obj;
            byte[] bArr = new byte[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                bArr[i11] = ((Number) it.next()).byteValue();
                i11++;
            }
            return bArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class m extends a<Byte[]> {
        m(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Byte[] b(Object obj) {
            List list = (List) obj;
            Byte[] bArr = new Byte[list.size()];
            int i11 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Byte) {
                        bArr[i11] = (Byte) obj2;
                    } else {
                        bArr[i11] = Byte.valueOf(((Number) obj2).byteValue());
                    }
                    i11++;
                }
            }
            return bArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class n extends a<char[]> {
        n(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public char[] b(Object obj) {
            List list = (List) obj;
            char[] cArr = new char[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                cArr[i11] = it.next().toString().charAt(0);
                i11++;
            }
            return cArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class o extends a<Character[]> {
        o(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Character[] b(Object obj) {
            List list = (List) obj;
            Character[] chArr = new Character[list.size()];
            int i11 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    chArr[i11] = Character.valueOf(obj2.toString().charAt(0));
                    i11++;
                }
            }
            return chArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    static class p extends a<long[]> {
        p(wg0.e eVar) {
            super(eVar);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] b(Object obj) {
            List list = (List) obj;
            long[] jArr = new long[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                jArr[i11] = ((Number) it.next()).intValue();
                i11++;
            }
            return jArr;
        }
    }

    public a(wg0.e eVar) {
        super(eVar);
    }

    @Override // wg0.f
    public void a(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }

    @Override // wg0.f
    public Object c() {
        return new ArrayList();
    }
}
