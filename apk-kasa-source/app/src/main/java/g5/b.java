package g5;

import com.jayway.jsonpath.spi.mapper.MappingException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: JsonSmartMappingProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements g5.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static wg0.e f76367b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Callable<wg0.e> f76368a;

    /* JADX INFO: compiled from: JsonSmartMappingProvider.java */
    class a implements Callable<wg0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wg0.e f76369a;

        a(wg0.e eVar) {
            this.f76369a = eVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public wg0.e call() {
            return this.f76369a;
        }
    }

    /* JADX INFO: renamed from: g5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonSmartMappingProvider.java */
    private static class C0496b extends wg0.f<BigDecimal> {
        public C0496b() {
            super(null);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(Object obj) {
            if (obj == null) {
                return null;
            }
            return new BigDecimal(obj.toString());
        }
    }

    /* JADX INFO: compiled from: JsonSmartMappingProvider.java */
    private static class c extends wg0.f<Date> {
        public c() {
            super(null);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Date b(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Date.class.isAssignableFrom(obj.getClass())) {
                return (Date) obj;
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return new Date(((Long) obj).longValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                try {
                    return DateFormat.getInstance().parse(obj.toString());
                } catch (ParseException e11) {
                    throw new MappingException(e11);
                }
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Date.class.getName());
        }
    }

    /* JADX INFO: compiled from: JsonSmartMappingProvider.java */
    private static class d extends wg0.f<Double> {
        public d() {
            super(null);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Double b(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Double.class.isAssignableFrom(obj.getClass())) {
                return (Double) obj;
            }
            if (Integer.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(((Integer) obj).doubleValue());
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(((Long) obj).doubleValue());
            }
            if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(((BigDecimal) obj).doubleValue());
            }
            if (Float.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(((Float) obj).doubleValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(obj.toString());
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Double.class.getName());
        }
    }

    /* JADX INFO: compiled from: JsonSmartMappingProvider.java */
    private static class e extends wg0.f<Float> {
        public e() {
            super(null);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Float b(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Float.class.isAssignableFrom(obj.getClass())) {
                return (Float) obj;
            }
            if (Integer.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(((Integer) obj).floatValue());
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(((Long) obj).floatValue());
            }
            if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(((BigDecimal) obj).floatValue());
            }
            if (Double.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(((Double) obj).floatValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(obj.toString());
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Float.class.getName());
        }
    }

    /* JADX INFO: compiled from: JsonSmartMappingProvider.java */
    private static class f extends wg0.f<Integer> {
        public f() {
            super(null);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer b(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Integer.class.isAssignableFrom(obj.getClass())) {
                return (Integer) obj;
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
            if (Double.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(((Double) obj).intValue());
            }
            if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(((BigDecimal) obj).intValue());
            }
            if (Float.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(((Float) obj).intValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(obj.toString());
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Integer.class.getName());
        }
    }

    /* JADX INFO: compiled from: JsonSmartMappingProvider.java */
    private static class g extends wg0.f<Long> {
        public g() {
            super(null);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Long b(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return (Long) obj;
            }
            if (Integer.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(((Integer) obj).longValue());
            }
            if (Double.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(((Double) obj).longValue());
            }
            if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(((BigDecimal) obj).longValue());
            }
            if (Float.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(((Float) obj).longValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(obj.toString());
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Long.class.getName());
        }
    }

    /* JADX INFO: compiled from: JsonSmartMappingProvider.java */
    private static class h extends wg0.f<String> {
        public h() {
            super(null);
        }

        @Override // wg0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public String b(Object obj) {
            if (obj == null) {
                return null;
            }
            return obj.toString();
        }
    }

    static {
        wg0.e eVar = new wg0.e();
        f76367b = eVar;
        eVar.a(Long.class, new g());
        f76367b.a(Long.TYPE, new g());
        f76367b.a(Integer.class, new f());
        f76367b.a(Integer.TYPE, new f());
        f76367b.a(Double.class, new d());
        f76367b.a(Double.TYPE, new d());
        f76367b.a(Float.class, new e());
        f76367b.a(Float.TYPE, new e());
        f76367b.a(BigDecimal.class, new C0496b());
        f76367b.a(String.class, new h());
        f76367b.a(Date.class, new c());
    }

    public b(wg0.e eVar) {
        this(new a(eVar));
    }

    public b(Callable<wg0.e> callable) {
        this.f76368a = callable;
    }

    public b() {
        this(f76367b);
    }
}
