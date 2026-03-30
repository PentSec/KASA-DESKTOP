package org.apache.commons.lang3.time;

import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
class GmtTimeZone extends TimeZone {
    static final long serialVersionUID = 1;
    private final int offset;
    private final String zoneId;

    GmtTimeZone(boolean z11, int i11, int i12) {
        if (i11 >= 24) {
            throw new IllegalArgumentException(i11 + " hours out of range");
        }
        if (i12 >= 60) {
            throw new IllegalArgumentException(i12 + " minutes out of range");
        }
        int i13 = ((i11 * 60) + i12) * 60000;
        this.offset = z11 ? -i13 : i13;
        StringBuilder sb2 = new StringBuilder(9);
        sb2.append("GMT");
        sb2.append(z11 ? '-' : '+');
        StringBuilder sbD = d(sb2, i11);
        sbD.append(':');
        this.zoneId = d(sbD, i12).toString();
    }

    private static StringBuilder d(StringBuilder sb2, int i11) {
        sb2.append((char) ((i11 / 10) + 48));
        sb2.append((char) ((i11 % 10) + 48));
        return sb2;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GmtTimeZone) && this.zoneId == ((GmtTimeZone) obj).zoneId;
    }

    @Override // java.util.TimeZone
    public String getID() {
        return this.zoneId;
    }

    @Override // java.util.TimeZone
    public int getOffset(int i11, int i12, int i13, int i14, int i15, int i16) {
        return this.offset;
    }

    @Override // java.util.TimeZone
    public int getRawOffset() {
        return this.offset;
    }

    public int hashCode() {
        return this.offset;
    }

    @Override // java.util.TimeZone
    public boolean inDaylightTime(Date date) {
        return false;
    }

    @Override // java.util.TimeZone
    public void setRawOffset(int i11) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return "[GmtTimeZone id=\"" + this.zoneId + "\",offset=" + this.offset + ']';
    }

    @Override // java.util.TimeZone
    public boolean useDaylightTime() {
        return false;
    }
}
