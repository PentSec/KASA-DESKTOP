package com.tplink.libtapocameranetwork.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0016\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BitwiseWeekDayUtils;", "", "()V", "allDays", "", "Lcom/tplink/libtapocameranetwork/model/BitwiseWeekDay;", "getAllDays$annotations", "getAllDays", "()Ljava/util/List;", "daysFromRawSet", "rawSet", "", "daysToRawSet", "days", "isEveryday", "", "isWeekend", "isWorkday", "normalize", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BitwiseWeekDayUtils {
    public static final BitwiseWeekDayUtils INSTANCE = new BitwiseWeekDayUtils();
    private static final List<BitwiseWeekDay> allDays = daysFromRawSet(BitwiseWeekDay.INSTANCE.getEveryday());

    private BitwiseWeekDayUtils() {
    }

    public static final List<BitwiseWeekDay> daysFromRawSet(int rawSet) {
        BitwiseWeekDay[] bitwiseWeekDayArrValues = BitwiseWeekDay.values();
        ArrayList arrayList = new ArrayList();
        for (BitwiseWeekDay bitwiseWeekDay : bitwiseWeekDayArrValues) {
            if (bitwiseWeekDay.isIn(rawSet)) {
                arrayList.add(bitwiseWeekDay);
            }
        }
        return arrayList;
    }

    public static final int daysToRawSet(List<? extends BitwiseWeekDay> days) {
        j.h(days, "days");
        Iterator<T> it = days.iterator();
        int iOr = 0;
        while (it.hasNext()) {
            iOr = ((BitwiseWeekDay) it.next()).or(iOr);
        }
        return iOr;
    }

    public static final List<BitwiseWeekDay> getAllDays() {
        return allDays;
    }

    public static final boolean isEveryday(int rawSet) {
        return normalize(rawSet) == BitwiseWeekDay.INSTANCE.getEveryday();
    }

    public static final boolean isWeekend(int rawSet) {
        return normalize(rawSet) == BitwiseWeekDay.INSTANCE.getWeekend();
    }

    public static final boolean isWorkday(int rawSet) {
        return normalize(rawSet) == BitwiseWeekDay.INSTANCE.getWorkday();
    }

    public static final int normalize(int rawSet) {
        return rawSet & BitwiseWeekDay.INSTANCE.getEveryday();
    }

    public static /* synthetic */ void getAllDays$annotations() {
    }
}
