package yr;

import com.tplink.iot.kasadevices.common.utils.EnumToolType;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;

/* JADX INFO: compiled from: ToolUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static String a(EnumToolType enumToolType) {
        String strB = q.b(R.string.schedule_event_conflict);
        EnumToolType enumToolType2 = EnumToolType.SCHEDULE;
        if (enumToolType == enumToolType2) {
            return q.c(R.string.event_conflict, EnumToolType.AWAYMODE.getTypeName(), EnumToolType.TIMER.getTypeName());
        }
        EnumToolType enumToolType3 = EnumToolType.AWAYMODE;
        return enumToolType == enumToolType3 ? q.c(R.string.event_conflict, enumToolType2.getTypeName(), EnumToolType.TIMER.getTypeName()) : enumToolType == EnumToolType.TIMER ? q.c(R.string.event_conflict, enumToolType2.getTypeName(), enumToolType3.getTypeName()) : strB;
    }
}
