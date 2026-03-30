package l5;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.TimeZone;
import k5.b;

/* JADX INFO: compiled from: SolarEventCalculator.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m5.a f81727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f81728b;

    public a(m5.a aVar, String str) {
        this.f81727a = aVar;
        this.f81728b = TimeZone.getTimeZone(str);
    }

    private BigDecimal a(BigDecimal bigDecimal, Calendar calendar) {
        if (this.f81728b.inDaylightTime(calendar.getTime())) {
            bigDecimal = bigDecimal.add(BigDecimal.ONE);
        }
        return bigDecimal.doubleValue() > 24.0d ? bigDecimal.subtract(BigDecimal.valueOf(24L)) : bigDecimal;
    }

    private BigDecimal b(b bVar, Calendar calendar, boolean z11) {
        calendar.setTimeZone(this.f81728b);
        BigDecimal bigDecimalP = p(calendar, Boolean.valueOf(z11));
        BigDecimal bigDecimalU = u(q(bigDecimalP));
        BigDecimal bigDecimalK = k(bigDecimalU, bVar);
        if (bigDecimalK.doubleValue() < -1.0d || bigDecimalK.doubleValue() > 1.0d) {
            return null;
        }
        return n(m(bigDecimalU, bigDecimalP, t(bigDecimalK, Boolean.valueOf(z11))), calendar);
    }

    private BigDecimal e(BigDecimal bigDecimal) {
        return w(bigDecimal, BigDecimal.valueOf(0.017453292519943295d));
    }

    private BigDecimal f(BigDecimal bigDecimal) {
        return w(bigDecimal, new BigDecimal(57.29577951308232d));
    }

    private BigDecimal g(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        return bigDecimal.divide(bigDecimal2, 4, RoundingMode.HALF_EVEN);
    }

    private BigDecimal h(BigDecimal bigDecimal) {
        return x(BigDecimal.valueOf(Math.acos(bigDecimal.doubleValue())));
    }

    private BigDecimal i() {
        return g(this.f81727a.b(), BigDecimal.valueOf(15L));
    }

    private BigDecimal j(BigDecimal bigDecimal) {
        return x(BigDecimal.valueOf(Math.cos(BigDecimal.valueOf(Math.asin(bigDecimal.doubleValue())).doubleValue())));
    }

    private BigDecimal k(BigDecimal bigDecimal, b bVar) {
        BigDecimal bigDecimalS = s(bigDecimal);
        BigDecimal bigDecimalJ = j(bigDecimalS);
        return x(g(BigDecimal.valueOf(Math.cos(e(bVar.a()).doubleValue())).subtract(bigDecimalS.multiply(BigDecimal.valueOf(Math.sin(e(this.f81727a.a()).doubleValue())))), bigDecimalJ.multiply(BigDecimal.valueOf(Math.cos(e(this.f81727a.a()).doubleValue())))));
    }

    private BigDecimal l(Calendar calendar) {
        return new BigDecimal(calendar.get(6));
    }

    private BigDecimal m(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        BigDecimal bigDecimalR = r(bigDecimal);
        BigDecimal bigDecimalSubtract = bigDecimal3.add(bigDecimalR).subtract(bigDecimal2.multiply(new BigDecimal("0.06571"))).subtract(new BigDecimal("6.622"));
        if (bigDecimalSubtract.doubleValue() < 0.0d) {
            bigDecimalSubtract = bigDecimalSubtract.add(BigDecimal.valueOf(24L));
        } else if (bigDecimalSubtract.doubleValue() > 24.0d) {
            bigDecimalSubtract = bigDecimalSubtract.subtract(BigDecimal.valueOf(24L));
        }
        return x(bigDecimalSubtract);
    }

    private BigDecimal n(BigDecimal bigDecimal, Calendar calendar) {
        return a(bigDecimal.subtract(i()).add(v(calendar)), calendar);
    }

    private BigDecimal p(Calendar calendar, Boolean bool) {
        return x(l(calendar).add(g(BigDecimal.valueOf(bool.booleanValue() ? 6 : 18).subtract(i()), BigDecimal.valueOf(24L))));
    }

    private BigDecimal q(BigDecimal bigDecimal) {
        return x(w(new BigDecimal("0.9856"), bigDecimal).subtract(new BigDecimal("3.289")));
    }

    private BigDecimal r(BigDecimal bigDecimal) {
        BigDecimal bigDecimalX = x(f(new BigDecimal(Math.atan(e(w(f(new BigDecimal(Math.tan(e(bigDecimal).doubleValue()))), new BigDecimal("0.91764"))).doubleValue()))));
        if (bigDecimalX.doubleValue() < 0.0d) {
            bigDecimalX = bigDecimalX.add(BigDecimal.valueOf(360L));
        } else if (bigDecimalX.doubleValue() > 360.0d) {
            bigDecimalX = bigDecimalX.subtract(BigDecimal.valueOf(360L));
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(90L);
        return g(bigDecimalX.add(bigDecimal.divide(bigDecimalValueOf, 0, RoundingMode.FLOOR).multiply(bigDecimalValueOf).subtract(bigDecimalX.divide(bigDecimalValueOf, 0, RoundingMode.FLOOR).multiply(bigDecimalValueOf))), BigDecimal.valueOf(15L));
    }

    private BigDecimal s(BigDecimal bigDecimal) {
        return x(BigDecimal.valueOf(Math.sin(e(bigDecimal).doubleValue())).multiply(new BigDecimal("0.39782")));
    }

    private BigDecimal t(BigDecimal bigDecimal, Boolean bool) {
        BigDecimal bigDecimalF = f(h(bigDecimal));
        if (bool.booleanValue()) {
            bigDecimalF = BigDecimal.valueOf(360L).subtract(bigDecimalF);
        }
        return g(bigDecimalF, BigDecimal.valueOf(15L));
    }

    private BigDecimal u(BigDecimal bigDecimal) {
        BigDecimal bigDecimalAdd = bigDecimal.add(w(new BigDecimal(Math.sin(e(bigDecimal).doubleValue())), new BigDecimal("1.916"))).add(w(new BigDecimal(Math.sin(w(e(bigDecimal), BigDecimal.valueOf(2L)).doubleValue())), new BigDecimal("0.020")).add(new BigDecimal("282.634")));
        if (bigDecimalAdd.doubleValue() > 360.0d) {
            bigDecimalAdd = bigDecimalAdd.subtract(BigDecimal.valueOf(360L));
        }
        return x(bigDecimalAdd);
    }

    private BigDecimal v(Calendar calendar) {
        return new BigDecimal(calendar.get(15)).divide(new BigDecimal(3600000), new MathContext(2));
    }

    private BigDecimal w(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        return x(bigDecimal.multiply(bigDecimal2));
    }

    private BigDecimal x(BigDecimal bigDecimal) {
        return bigDecimal.setScale(4, RoundingMode.HALF_EVEN);
    }

    public Calendar c(b bVar, Calendar calendar) {
        return o(b(bVar, calendar, true), calendar);
    }

    public Calendar d(b bVar, Calendar calendar) {
        return o(b(bVar, calendar, false), calendar);
    }

    protected Calendar o(BigDecimal bigDecimal, Calendar calendar) {
        if (bigDecimal == null) {
            return null;
        }
        Calendar calendar2 = (Calendar) calendar.clone();
        if (bigDecimal.compareTo(BigDecimal.ZERO) == -1) {
            bigDecimal = bigDecimal.add(BigDecimal.valueOf(24.0d));
            calendar2.add(11, -24);
        }
        String[] strArrSplit = bigDecimal.toPlainString().split("\\.");
        int i11 = Integer.parseInt(strArrSplit[0]);
        BigDecimal scale = new BigDecimal("0." + strArrSplit[1]).multiply(BigDecimal.valueOf(60L)).setScale(0, RoundingMode.HALF_EVEN);
        if (scale.intValue() == 60) {
            scale = BigDecimal.ZERO;
            i11++;
        }
        if (i11 == 24) {
            i11 = 0;
        }
        calendar2.set(11, i11);
        calendar2.set(12, scale.intValue());
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        calendar2.setTimeZone(calendar.getTimeZone());
        return calendar2;
    }
}
