package nk0;

import io.netty.util.internal.StringUtil;
import org.joda.time.DateTime;
import org.joda.time.Period;

/* JADX INFO: compiled from: StringConverter.java */
/* JADX INFO: loaded from: classes8.dex */
class s extends a implements h, l, g, m, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final s f83591a = new s();

    protected s() {
    }

    @Override // nk0.m
    public void d(org.joda.time.f fVar, Object obj, org.joda.time.a aVar) {
        String str = (String) obj;
        org.joda.time.format.n nVarA = org.joda.time.format.j.a();
        fVar.clear();
        int iF = nVarA.f(fVar, str, 0);
        if (iF < str.length()) {
            if (iF < 0) {
                nVarA.j(fVar.getPeriodType()).g(str);
            }
            throw new IllegalArgumentException("Invalid format: \"" + str + StringUtil.DOUBLE_QUOTE);
        }
    }

    @Override // nk0.c
    public Class<?> e() {
        return String.class;
    }

    @Override // nk0.a, nk0.l
    public int[] f(org.joda.time.k kVar, Object obj, org.joda.time.a aVar, org.joda.time.format.b bVar) {
        if (bVar.e() != null) {
            aVar = aVar.withZone(bVar.e());
        }
        return aVar.get(kVar, bVar.u(aVar).j((String) obj));
    }

    @Override // nk0.g
    public long g(Object obj) {
        long j11;
        long j12;
        String str = (String) obj;
        int length = str.length();
        if (length >= 4 && ((str.charAt(0) == 'P' || str.charAt(0) == 'p') && (str.charAt(1) == 'T' || str.charAt(1) == 't'))) {
            int i11 = length - 1;
            if (str.charAt(i11) == 'S' || str.charAt(i11) == 's') {
                String strSubstring = str.substring(2, i11);
                int i12 = 0;
                int i13 = -1;
                for (int i14 = 0; i14 < strSubstring.length(); i14++) {
                    if (strSubstring.charAt(i14) < '0' || strSubstring.charAt(i14) > '9') {
                        if (i14 == 0 && strSubstring.charAt(0) == '-') {
                            i12 = 1;
                        } else {
                            if (i14 <= i12 || strSubstring.charAt(i14) != '.' || i13 != -1) {
                                throw new IllegalArgumentException("Invalid format: \"" + str + StringUtil.DOUBLE_QUOTE);
                            }
                            i13 = i14;
                        }
                    }
                }
                if (i13 > 0) {
                    j12 = Long.parseLong(strSubstring.substring(i12, i13));
                    String strSubstring2 = strSubstring.substring(i13 + 1);
                    if (strSubstring2.length() != 3) {
                        strSubstring2 = (strSubstring2 + "000").substring(0, 3);
                    }
                    j11 = Integer.parseInt(strSubstring2);
                } else {
                    long j13 = i12 != 0 ? Long.parseLong(strSubstring.substring(i12, strSubstring.length())) : Long.parseLong(strSubstring);
                    j11 = 0;
                    j12 = j13;
                }
                return i12 != 0 ? org.joda.time.field.e.e(org.joda.time.field.e.i(-j12, 1000), -j11) : org.joda.time.field.e.e(org.joda.time.field.e.i(j12, 1000), j11);
            }
        }
        throw new IllegalArgumentException("Invalid format: \"" + str + StringUtil.DOUBLE_QUOTE);
    }

    @Override // nk0.i
    public void j(org.joda.time.e eVar, Object obj, org.joda.time.a aVar) {
        Period periodH;
        long jAdd;
        long jAdd2;
        String str = (String) obj;
        int iIndexOf = str.indexOf(47);
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("Format requires a '/' separator: " + str);
        }
        String strSubstring = str.substring(0, iIndexOf);
        if (strSubstring.length() <= 0) {
            throw new IllegalArgumentException("Format invalid: " + str);
        }
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() <= 0) {
            throw new IllegalArgumentException("Format invalid: " + str);
        }
        org.joda.time.format.b bVarU = org.joda.time.format.i.i().u(aVar);
        org.joda.time.format.n nVarA = org.joda.time.format.j.a();
        char cCharAt = strSubstring.charAt(0);
        org.joda.time.a chronology = null;
        if (cCharAt == 'P' || cCharAt == 'p') {
            periodH = nVarA.j(h(strSubstring)).h(strSubstring);
            jAdd = 0;
        } else {
            DateTime dateTimeF = bVarU.f(strSubstring);
            jAdd = dateTimeF.getMillis();
            chronology = dateTimeF.getChronology();
            periodH = null;
        }
        char cCharAt2 = strSubstring2.charAt(0);
        if (cCharAt2 != 'P' && cCharAt2 != 'p') {
            DateTime dateTimeF2 = bVarU.f(strSubstring2);
            jAdd2 = dateTimeF2.getMillis();
            if (chronology == null) {
                chronology = dateTimeF2.getChronology();
            }
            if (aVar != null) {
                chronology = aVar;
            }
            if (periodH != null) {
                jAdd = chronology.add(periodH, jAdd2, -1);
            }
        } else {
            if (periodH != null) {
                throw new IllegalArgumentException("Interval composed of two durations: " + str);
            }
            Period periodH2 = nVarA.j(h(strSubstring2)).h(strSubstring2);
            if (aVar != null) {
                chronology = aVar;
            }
            jAdd2 = chronology.add(periodH2, jAdd, 1);
        }
        eVar.setInterval(jAdd, jAdd2);
        eVar.setChronology(chronology);
    }

    @Override // nk0.a, nk0.h
    public long k(Object obj, org.joda.time.a aVar) {
        return org.joda.time.format.i.i().u(aVar).j((String) obj);
    }
}
