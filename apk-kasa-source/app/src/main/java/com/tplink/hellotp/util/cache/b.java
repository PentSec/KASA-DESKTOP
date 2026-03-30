package com.tplink.hellotp.util.cache;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import org.joda.time.LocalDateTime;

/* JADX INFO: compiled from: DateExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001a\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0007"}, d2 = {"Ljava/util/Date;", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Ljava/util/concurrent/TimeUnit;", "timeUnit", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: compiled from: DateExt.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22997a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f22997a = iArr;
        }
    }

    public static final boolean a(Date date, int i11, TimeUnit timeUnit) throws Exception {
        j.h(date, "<this>");
        j.h(timeUnit, "timeUnit");
        LocalDateTime localDateTime = new LocalDateTime();
        LocalDateTime localDateTime2 = new LocalDateTime(date);
        switch (a.f22997a[timeUnit.ordinal()]) {
            case 1:
                throw new Exception("NANOSECONDS is not supported from cache");
            case 2:
                throw new Exception("MICROSECONDS is not supported from cache");
            case 3:
                localDateTime2.plusMillis(i11);
                break;
            case 4:
                localDateTime2.plusSeconds(i11);
                break;
            case 5:
                localDateTime2.plusMinutes(i11);
                break;
            case 6:
                localDateTime2.plusHours(i11);
                break;
            case 7:
                localDateTime2.plusDays(i11);
                break;
        }
        return localDateTime.isBefore(localDateTime2);
    }
}
