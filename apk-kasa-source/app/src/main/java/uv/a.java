package uv;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: TimeUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static int a() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    public static int b() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        return (calendar.get(11) + 1) * 60;
    }

    public static String c(long j11) {
        return new SimpleDateFormat("dd/MM/yyyy").format(new Date(j11));
    }
}
