package jn;

import android.content.res.Resources;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Date;
import org.joda.time.DateTime;
import u7.p;

/* JADX INFO: compiled from: DatePickerHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static boolean a(DateTime dateTime, DateTime dateTime2) {
        return dateTime.withTimeAtStartOfDay().isEqual(dateTime2.withTimeAtStartOfDay());
    }

    public static String b(Resources resources, Date date) {
        DateTime dateTimeWithMillis = DateTime.now().withMillis(date.getTime());
        if (a(dateTimeWithMillis, DateTime.now())) {
            return resources.getString(p.text_today);
        }
        return c(resources, date) + SSLClient.WHITE_SPACE + dateTimeWithMillis.getDayOfMonth();
    }

    public static String c(Resources resources, Date date) {
        switch (DateTime.now().withMillis(date.getTime()).getMonthOfYear()) {
            case 1:
                return resources.getString(p.video_summary_january);
            case 2:
                return resources.getString(p.video_summary_february);
            case 3:
                return resources.getString(p.video_summary_march);
            case 4:
                return resources.getString(p.video_summary_april);
            case 5:
                return resources.getString(p.video_summary_may);
            case 6:
                return resources.getString(p.video_summary_june);
            case 7:
                return resources.getString(p.video_summary_july);
            case 8:
                return resources.getString(p.video_summary_august);
            case 9:
                return resources.getString(p.video_summary_september);
            case 10:
                return resources.getString(p.video_summary_october);
            case 11:
                return resources.getString(p.video_summary_november);
            case 12:
                return resources.getString(p.video_summary_december);
            default:
                return "";
        }
    }
}
