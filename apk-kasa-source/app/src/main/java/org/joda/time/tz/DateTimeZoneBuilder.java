package org.joda.time.tz;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
public class DateTimeZoneBuilder {

    private static final class DSTZone extends DateTimeZone {
        private static final long serialVersionUID = 6941492635554961361L;
        final b iEndRecurrence;
        final int iStandardOffset;
        final b iStartRecurrence;

        DSTZone(String str, int i11, b bVar, b bVar2) {
            super(str);
            this.iStandardOffset = i11;
            this.iStartRecurrence = bVar;
            this.iEndRecurrence = bVar2;
        }

        private b a(long j11) {
            long jC;
            int i11 = this.iStandardOffset;
            b bVar = this.iStartRecurrence;
            b bVar2 = this.iEndRecurrence;
            try {
                jC = bVar.c(j11, i11, bVar2.b());
            } catch (ArithmeticException | IllegalArgumentException unused) {
                jC = j11;
            }
            try {
                j11 = bVar2.c(j11, i11, bVar.b());
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            return jC > j11 ? bVar : bVar2;
        }

        static DSTZone readFrom(DataInput dataInput, String str) throws IOException {
            return new DSTZone(str, (int) DateTimeZoneBuilder.c(dataInput), b.e(dataInput), b.e(dataInput));
        }

        @Override // org.joda.time.DateTimeZone
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DSTZone)) {
                return false;
            }
            DSTZone dSTZone = (DSTZone) obj;
            return getID().equals(dSTZone.getID()) && this.iStandardOffset == dSTZone.iStandardOffset && this.iStartRecurrence.equals(dSTZone.iStartRecurrence) && this.iEndRecurrence.equals(dSTZone.iEndRecurrence);
        }

        @Override // org.joda.time.DateTimeZone
        public String getNameKey(long j11) {
            return a(j11).a();
        }

        @Override // org.joda.time.DateTimeZone
        public int getOffset(long j11) {
            return this.iStandardOffset + a(j11).b();
        }

        @Override // org.joda.time.DateTimeZone
        public int getStandardOffset(long j11) {
            return this.iStandardOffset;
        }

        @Override // org.joda.time.DateTimeZone
        public boolean isFixed() {
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public long nextTransition(long j11) {
            long jC;
            int i11 = this.iStandardOffset;
            b bVar = this.iStartRecurrence;
            b bVar2 = this.iEndRecurrence;
            try {
                jC = bVar.c(j11, i11, bVar2.b());
            } catch (ArithmeticException | IllegalArgumentException unused) {
            }
            if (j11 > 0 && jC < 0) {
                jC = j11;
            }
            try {
                long jC2 = bVar2.c(j11, i11, bVar.b());
                if (j11 <= 0 || jC2 >= 0) {
                    j11 = jC2;
                }
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            return jC > j11 ? j11 : jC;
        }

        @Override // org.joda.time.DateTimeZone
        public long previousTransition(long j11) {
            long jD;
            long j12 = j11 + 1;
            int i11 = this.iStandardOffset;
            b bVar = this.iStartRecurrence;
            b bVar2 = this.iEndRecurrence;
            try {
                jD = bVar.d(j12, i11, bVar2.b());
            } catch (ArithmeticException | IllegalArgumentException unused) {
            }
            if (j12 < 0 && jD > 0) {
                jD = j12;
            }
            try {
                long jD2 = bVar2.d(j12, i11, bVar.b());
                if (j12 >= 0 || jD2 <= 0) {
                    j12 = jD2;
                }
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            if (jD <= j12) {
                jD = j12;
            }
            return jD - 1;
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            DateTimeZoneBuilder.d(dataOutput, this.iStandardOffset);
            this.iStartRecurrence.h(dataOutput);
            this.iEndRecurrence.h(dataOutput);
        }
    }

    private static final class PrecalculatedZone extends DateTimeZone {
        private static final long serialVersionUID = 7811976468055766265L;
        private final String[] iNameKeys;
        private final int[] iStandardOffsets;
        private final DSTZone iTailZone;
        private final long[] iTransitions;
        private final int[] iWallOffsets;

        private PrecalculatedZone(String str, long[] jArr, int[] iArr, int[] iArr2, String[] strArr, DSTZone dSTZone) {
            super(str);
            this.iTransitions = jArr;
            this.iWallOffsets = iArr;
            this.iStandardOffsets = iArr2;
            this.iNameKeys = strArr;
            this.iTailZone = dSTZone;
        }

        static PrecalculatedZone create(String str, boolean z11, ArrayList<c> arrayList, DSTZone dSTZone) {
            DSTZone dSTZone2;
            DSTZone dSTZone3 = dSTZone;
            int size = arrayList.size();
            if (size == 0) {
                throw new IllegalArgumentException();
            }
            long[] jArr = new long[size];
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            String[] strArr = new String[size];
            int i11 = 0;
            c cVar = null;
            int i12 = 0;
            while (i12 < size) {
                c cVar2 = arrayList.get(i12);
                if (!cVar2.e(cVar)) {
                    throw new IllegalArgumentException(str);
                }
                jArr[i12] = cVar2.a();
                iArr[i12] = cVar2.d();
                iArr2[i12] = cVar2.c();
                strArr[i12] = cVar2.b();
                i12++;
                cVar = cVar2;
            }
            String[] strArr2 = new String[5];
            for (String[] strArr3 : new DateFormatSymbols(Locale.ENGLISH).getZoneStrings()) {
                if (strArr3 != null && strArr3.length == 5 && str.equals(strArr3[0])) {
                    strArr2 = strArr3;
                }
            }
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            while (i11 < size - 1) {
                String str2 = strArr[i11];
                int i13 = i11 + 1;
                String str3 = strArr[i13];
                long j11 = iArr[i11];
                long j12 = iArr[i13];
                String[] strArr4 = strArr;
                String[] strArr5 = strArr2;
                long j13 = iArr2[i11];
                int[] iArr3 = iArr;
                int[] iArr4 = iArr2;
                long j14 = iArr2[i13];
                int i14 = size;
                Period period = new Period(jArr[i11], jArr[i13], PeriodType.yearMonthDay(), instanceUTC);
                if (j11 != j12 && j13 == j14 && str2.equals(str3) && period.getYears() == 0 && period.getMonths() > 4 && period.getMonths() < 8 && str2.equals(strArr5[2]) && str2.equals(strArr5[4])) {
                    if (e.a()) {
                        System.out.println("Fixing duplicate name key - " + str3);
                        System.out.println("     - " + new DateTime(jArr[i11], instanceUTC) + " - " + new DateTime(jArr[i13], instanceUTC));
                    }
                    if (j11 > j12) {
                        strArr4[i11] = (str2 + "-Summer").intern();
                    } else if (j11 < j12) {
                        strArr4[i13] = (str3 + "-Summer").intern();
                        i11 = i13;
                    }
                }
                i11++;
                strArr2 = strArr5;
                dSTZone3 = dSTZone;
                strArr = strArr4;
                iArr = iArr3;
                iArr2 = iArr4;
                size = i14;
            }
            DSTZone dSTZone4 = dSTZone3;
            int[] iArr5 = iArr;
            int[] iArr6 = iArr2;
            String[] strArr6 = strArr;
            if (dSTZone4 == null || !dSTZone4.iStartRecurrence.a().equals(dSTZone4.iEndRecurrence.a())) {
                dSTZone2 = dSTZone4;
            } else {
                if (e.a()) {
                    System.out.println("Fixing duplicate recurrent name key - " + dSTZone4.iStartRecurrence.a());
                }
                dSTZone2 = dSTZone4.iStartRecurrence.b() > 0 ? new DSTZone(dSTZone.getID(), dSTZone4.iStandardOffset, dSTZone4.iStartRecurrence.g("-Summer"), dSTZone4.iEndRecurrence) : new DSTZone(dSTZone.getID(), dSTZone4.iStandardOffset, dSTZone4.iStartRecurrence, dSTZone4.iEndRecurrence.g("-Summer"));
            }
            return new PrecalculatedZone(z11 ? str : "", jArr, iArr5, iArr6, strArr6, dSTZone2);
        }

        static PrecalculatedZone readFrom(DataInput dataInput, String str) throws IOException {
            int unsignedByte;
            int unsignedShort = dataInput.readUnsignedShort();
            String[] strArr = new String[unsignedShort];
            for (int i11 = 0; i11 < unsignedShort; i11++) {
                strArr[i11] = dataInput.readUTF();
            }
            int i12 = dataInput.readInt();
            long[] jArr = new long[i12];
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            String[] strArr2 = new String[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                jArr[i13] = DateTimeZoneBuilder.c(dataInput);
                iArr[i13] = (int) DateTimeZoneBuilder.c(dataInput);
                iArr2[i13] = (int) DateTimeZoneBuilder.c(dataInput);
                if (unsignedShort < 256) {
                    try {
                        unsignedByte = dataInput.readUnsignedByte();
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw new IOException("Invalid encoding");
                    }
                } else {
                    unsignedByte = dataInput.readUnsignedShort();
                }
                strArr2[i13] = strArr[unsignedByte];
            }
            return new PrecalculatedZone(str, jArr, iArr, iArr2, strArr2, dataInput.readBoolean() ? DSTZone.readFrom(dataInput, str) : null);
        }

        @Override // org.joda.time.DateTimeZone
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrecalculatedZone)) {
                return false;
            }
            PrecalculatedZone precalculatedZone = (PrecalculatedZone) obj;
            if (getID().equals(precalculatedZone.getID()) && Arrays.equals(this.iTransitions, precalculatedZone.iTransitions) && Arrays.equals(this.iNameKeys, precalculatedZone.iNameKeys) && Arrays.equals(this.iWallOffsets, precalculatedZone.iWallOffsets) && Arrays.equals(this.iStandardOffsets, precalculatedZone.iStandardOffsets)) {
                DSTZone dSTZone = this.iTailZone;
                DSTZone dSTZone2 = precalculatedZone.iTailZone;
                if (dSTZone == null) {
                    if (dSTZone2 == null) {
                        return true;
                    }
                } else if (dSTZone.equals(dSTZone2)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public String getNameKey(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            if (iBinarySearch >= 0) {
                return this.iNameKeys[iBinarySearch];
            }
            int i11 = ~iBinarySearch;
            if (i11 < jArr.length) {
                return i11 > 0 ? this.iNameKeys[i11 - 1] : "UTC";
            }
            DSTZone dSTZone = this.iTailZone;
            return dSTZone == null ? this.iNameKeys[i11 - 1] : dSTZone.getNameKey(j11);
        }

        @Override // org.joda.time.DateTimeZone
        public int getOffset(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            if (iBinarySearch >= 0) {
                return this.iWallOffsets[iBinarySearch];
            }
            int i11 = ~iBinarySearch;
            if (i11 >= jArr.length) {
                DSTZone dSTZone = this.iTailZone;
                return dSTZone == null ? this.iWallOffsets[i11 - 1] : dSTZone.getOffset(j11);
            }
            if (i11 > 0) {
                return this.iWallOffsets[i11 - 1];
            }
            return 0;
        }

        @Override // org.joda.time.DateTimeZone
        public int getStandardOffset(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            if (iBinarySearch >= 0) {
                return this.iStandardOffsets[iBinarySearch];
            }
            int i11 = ~iBinarySearch;
            if (i11 >= jArr.length) {
                DSTZone dSTZone = this.iTailZone;
                return dSTZone == null ? this.iStandardOffsets[i11 - 1] : dSTZone.getStandardOffset(j11);
            }
            if (i11 > 0) {
                return this.iStandardOffsets[i11 - 1];
            }
            return 0;
        }

        public boolean isCachable() {
            if (this.iTailZone != null) {
                return true;
            }
            long[] jArr = this.iTransitions;
            if (jArr.length <= 1) {
                return false;
            }
            double d11 = 0.0d;
            int i11 = 0;
            for (int i12 = 1; i12 < jArr.length; i12++) {
                long j11 = jArr[i12] - jArr[i12 - 1];
                if (j11 < 63158400000L) {
                    d11 += j11;
                    i11++;
                }
            }
            return i11 > 0 && (d11 / ((double) i11)) / 8.64E7d >= 25.0d;
        }

        @Override // org.joda.time.DateTimeZone
        public boolean isFixed() {
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public long nextTransition(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            int i11 = iBinarySearch >= 0 ? iBinarySearch + 1 : ~iBinarySearch;
            if (i11 < jArr.length) {
                return jArr[i11];
            }
            DSTZone dSTZone = this.iTailZone;
            if (dSTZone == null) {
                return j11;
            }
            long j12 = jArr[jArr.length - 1];
            if (j11 < j12) {
                j11 = j12;
            }
            return dSTZone.nextTransition(j11);
        }

        @Override // org.joda.time.DateTimeZone
        public long previousTransition(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            if (iBinarySearch >= 0) {
                return j11 > Long.MIN_VALUE ? j11 - 1 : j11;
            }
            int i11 = ~iBinarySearch;
            if (i11 < jArr.length) {
                if (i11 > 0) {
                    long j12 = jArr[i11 - 1];
                    if (j12 > Long.MIN_VALUE) {
                        return j12 - 1;
                    }
                }
                return j11;
            }
            DSTZone dSTZone = this.iTailZone;
            if (dSTZone != null) {
                long jPreviousTransition = dSTZone.previousTransition(j11);
                if (jPreviousTransition < j11) {
                    return jPreviousTransition;
                }
            }
            long j13 = jArr[i11 - 1];
            return j13 > Long.MIN_VALUE ? j13 - 1 : j11;
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            int length = this.iTransitions.length;
            HashSet hashSet = new HashSet();
            for (int i11 = 0; i11 < length; i11++) {
                hashSet.add(this.iNameKeys[i11]);
            }
            int size = hashSet.size();
            if (size > 65535) {
                throw new UnsupportedOperationException("String pool is too large");
            }
            String[] strArr = new String[size];
            Iterator it = hashSet.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                strArr[i12] = (String) it.next();
                i12++;
            }
            dataOutput.writeShort(size);
            for (int i13 = 0; i13 < size; i13++) {
                dataOutput.writeUTF(strArr[i13]);
            }
            dataOutput.writeInt(length);
            for (int i14 = 0; i14 < length; i14++) {
                DateTimeZoneBuilder.d(dataOutput, this.iTransitions[i14]);
                DateTimeZoneBuilder.d(dataOutput, this.iWallOffsets[i14]);
                DateTimeZoneBuilder.d(dataOutput, this.iStandardOffsets[i14]);
                String str = this.iNameKeys[i14];
                int i15 = 0;
                while (true) {
                    if (i15 >= size) {
                        break;
                    }
                    if (!strArr[i15].equals(str)) {
                        i15++;
                    } else if (size < 256) {
                        dataOutput.writeByte(i15);
                    } else {
                        dataOutput.writeShort(i15);
                    }
                }
            }
            dataOutput.writeBoolean(this.iTailZone != null);
            DSTZone dSTZone = this.iTailZone;
            if (dSTZone != null) {
                dSTZone.writeTo(dataOutput);
            }
        }
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final char f85775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f85776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f85777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f85778d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f85779e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f85780f;

        a(char c11, int i11, int i12, int i13, boolean z11, int i14) {
            if (c11 != 'u' && c11 != 'w' && c11 != 's') {
                throw new IllegalArgumentException("Unknown mode: " + c11);
            }
            this.f85775a = c11;
            this.f85776b = i11;
            this.f85777c = i12;
            this.f85778d = i13;
            this.f85779e = z11;
            this.f85780f = i14;
        }

        static a c(DataInput dataInput) throws IOException {
            return new a((char) dataInput.readUnsignedByte(), dataInput.readUnsignedByte(), dataInput.readByte(), dataInput.readUnsignedByte(), dataInput.readBoolean(), (int) DateTimeZoneBuilder.c(dataInput));
        }

        private long d(org.joda.time.a aVar, long j11) {
            if (this.f85777c >= 0) {
                return aVar.dayOfMonth().set(j11, this.f85777c);
            }
            return aVar.dayOfMonth().add(aVar.monthOfYear().add(aVar.dayOfMonth().set(j11, 1), 1), this.f85777c);
        }

        private long e(org.joda.time.a aVar, long j11) {
            try {
                return d(aVar, j11);
            } catch (IllegalArgumentException e11) {
                if (this.f85776b != 2 || this.f85777c != 29) {
                    throw e11;
                }
                while (!aVar.year().isLeap(j11)) {
                    j11 = aVar.year().add(j11, 1);
                }
                return d(aVar, j11);
            }
        }

        private long f(org.joda.time.a aVar, long j11) {
            try {
                return d(aVar, j11);
            } catch (IllegalArgumentException e11) {
                if (this.f85776b != 2 || this.f85777c != 29) {
                    throw e11;
                }
                while (!aVar.year().isLeap(j11)) {
                    j11 = aVar.year().add(j11, -1);
                }
                return d(aVar, j11);
            }
        }

        private long g(org.joda.time.a aVar, long j11) {
            int i11 = this.f85778d - aVar.dayOfWeek().get(j11);
            if (i11 == 0) {
                return j11;
            }
            if (this.f85779e) {
                if (i11 < 0) {
                    i11 += 7;
                }
            } else if (i11 > 0) {
                i11 -= 7;
            }
            return aVar.dayOfWeek().add(j11, i11);
        }

        public long a(long j11, int i11, int i12) {
            char c11 = this.f85775a;
            if (c11 == 'w') {
                i11 += i12;
            } else if (c11 != 's') {
                i11 = 0;
            }
            long j12 = i11;
            long j13 = j11 + j12;
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            long jE = e(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j13, this.f85776b), 0), this.f85780f));
            if (this.f85778d != 0) {
                jE = g(instanceUTC, jE);
                if (jE <= j13) {
                    jE = g(instanceUTC, e(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(jE, 1), this.f85776b)));
                }
            } else if (jE <= j13) {
                jE = e(instanceUTC, instanceUTC.year().add(jE, 1));
            }
            return instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(jE, 0), this.f85780f) - j12;
        }

        public long b(long j11, int i11, int i12) {
            char c11 = this.f85775a;
            if (c11 == 'w') {
                i11 += i12;
            } else if (c11 != 's') {
                i11 = 0;
            }
            long j12 = i11;
            long j13 = j11 + j12;
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            long jF = f(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j13, this.f85776b), 0), this.f85780f));
            if (this.f85778d != 0) {
                jF = g(instanceUTC, jF);
                if (jF >= j13) {
                    jF = g(instanceUTC, f(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(jF, -1), this.f85776b)));
                }
            } else if (jF >= j13) {
                jF = f(instanceUTC, instanceUTC.year().add(jF, -1));
            }
            return instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(jF, 0), this.f85780f) - j12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f85775a == aVar.f85775a && this.f85776b == aVar.f85776b && this.f85777c == aVar.f85777c && this.f85778d == aVar.f85778d && this.f85779e == aVar.f85779e && this.f85780f == aVar.f85780f;
        }

        public void h(DataOutput dataOutput) throws IOException {
            dataOutput.writeByte(this.f85775a);
            dataOutput.writeByte(this.f85776b);
            dataOutput.writeByte(this.f85777c);
            dataOutput.writeByte(this.f85778d);
            dataOutput.writeBoolean(this.f85779e);
            DateTimeZoneBuilder.d(dataOutput, this.f85780f);
        }

        public String toString() {
            return "[OfYear]\nMode: " + this.f85775a + "\nMonthOfYear: " + this.f85776b + "\nDayOfMonth: " + this.f85777c + "\nDayOfWeek: " + this.f85778d + "\nAdvanceDayOfWeek: " + this.f85779e + "\nMillisOfDay: " + this.f85780f + '\n';
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f85781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f85782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f85783c;

        b(a aVar, String str, int i11) {
            this.f85781a = aVar;
            this.f85782b = str;
            this.f85783c = i11;
        }

        static b e(DataInput dataInput) throws IOException {
            return new b(a.c(dataInput), dataInput.readUTF(), (int) DateTimeZoneBuilder.c(dataInput));
        }

        public String a() {
            return this.f85782b;
        }

        public int b() {
            return this.f85783c;
        }

        public long c(long j11, int i11, int i12) {
            return this.f85781a.a(j11, i11, i12);
        }

        public long d(long j11, int i11, int i12) {
            return this.f85781a.b(j11, i11, i12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f85783c == bVar.f85783c && this.f85782b.equals(bVar.f85782b) && this.f85781a.equals(bVar.f85781a);
        }

        b f(String str) {
            return new b(this.f85781a, str, this.f85783c);
        }

        b g(String str) {
            return f((this.f85782b + str).intern());
        }

        public void h(DataOutput dataOutput) throws IOException {
            this.f85781a.h(dataOutput);
            dataOutput.writeUTF(this.f85782b);
            DateTimeZoneBuilder.d(dataOutput, this.f85783c);
        }

        public String toString() {
            return this.f85781a + " named " + this.f85782b + " at " + this.f85783c;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f85784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f85785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f85786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f85787d;

        public long a() {
            return this.f85784a;
        }

        public String b() {
            return this.f85785b;
        }

        public int c() {
            return this.f85787d;
        }

        public int d() {
            return this.f85786c;
        }

        public boolean e(c cVar) {
            if (cVar == null) {
                return true;
            }
            return this.f85784a > cVar.f85784a && !(this.f85786c == cVar.f85786c && this.f85787d == cVar.f85787d && this.f85785b.equals(cVar.f85785b));
        }

        public String toString() {
            return new DateTime(this.f85784a, DateTimeZone.UTC) + SSLClient.WHITE_SPACE + this.f85787d + SSLClient.WHITE_SPACE + this.f85786c;
        }
    }

    public static DateTimeZone a(DataInput dataInput, String str) throws IOException {
        int unsignedByte = dataInput.readUnsignedByte();
        if (unsignedByte == 67) {
            return CachedDateTimeZone.forZone(PrecalculatedZone.readFrom(dataInput, str));
        }
        if (unsignedByte != 70) {
            if (unsignedByte == 80) {
                return PrecalculatedZone.readFrom(dataInput, str);
            }
            throw new IOException("Invalid encoding");
        }
        FixedDateTimeZone fixedDateTimeZone = new FixedDateTimeZone(str, dataInput.readUTF(), (int) c(dataInput), (int) c(dataInput));
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        return fixedDateTimeZone.equals(dateTimeZone) ? dateTimeZone : fixedDateTimeZone;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DateTimeZone b(InputStream inputStream, String str) throws IOException {
        return inputStream instanceof DataInput ? a((DataInput) inputStream, str) : a(new DataInputStream(inputStream), str);
    }

    static long c(DataInput dataInput) throws IOException {
        long unsignedByte;
        long j11;
        int unsignedByte2 = dataInput.readUnsignedByte();
        int i11 = unsignedByte2 >> 6;
        if (i11 == 1) {
            unsignedByte = dataInput.readUnsignedByte() | ((unsignedByte2 << 26) >> 2) | (dataInput.readUnsignedByte() << 16) | (dataInput.readUnsignedByte() << 8);
            j11 = 60000;
        } else if (i11 == 2) {
            unsignedByte = ((((long) unsignedByte2) << 58) >> 26) | ((long) (dataInput.readUnsignedByte() << 24)) | ((long) (dataInput.readUnsignedByte() << 16)) | ((long) (dataInput.readUnsignedByte() << 8)) | ((long) dataInput.readUnsignedByte());
            j11 = 1000;
        } else {
            if (i11 == 3) {
                return dataInput.readLong();
            }
            unsignedByte = (unsignedByte2 << 26) >> 26;
            j11 = 1800000;
        }
        return unsignedByte * j11;
    }

    static void d(DataOutput dataOutput, long j11) throws IOException {
        if (j11 % 1800000 == 0) {
            long j12 = j11 / 1800000;
            if (((j12 << 58) >> 58) == j12) {
                dataOutput.writeByte((int) (j12 & 63));
                return;
            }
        }
        if (j11 % 60000 == 0) {
            long j13 = j11 / 60000;
            if (((j13 << 34) >> 34) == j13) {
                dataOutput.writeInt(((int) (1073741823 & j13)) | 1073741824);
                return;
            }
        }
        if (j11 % 1000 == 0) {
            long j14 = j11 / 1000;
            if (((j14 << 26) >> 26) == j14) {
                dataOutput.writeByte(((int) ((j14 >> 32) & 63)) | 128);
                dataOutput.writeInt((int) ((-1) & j14));
                return;
            }
        }
        dataOutput.writeByte(j11 < 0 ? 255 : BR.speedTagValue);
        dataOutput.writeLong(j11);
    }
}
