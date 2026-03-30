package org.joda.time.format;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: compiled from: ISOPeriodFormat.java */
/* JADX INFO: loaded from: classes8.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static n f85727a;

    public static n a() {
        if (f85727a == null) {
            f85727a = new o().f("P").o().l("Y").h().l("M").n().l(ExifInterface.LONGITUDE_WEST).b().l("D").k(ExifInterface.GPS_DIRECTION_TRUE).e().l("H").g().l("M").i().l(ExifInterface.LATITUDE_SOUTH).s();
        }
        return f85727a;
    }
}
