package nb0;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: DateUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(long j11) {
        return ((SimpleDateFormat) DateFormat.getInstance()).format(Long.valueOf(j11));
    }

    public static boolean b(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static boolean c(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        return b(calendar2, calendar);
    }
}
