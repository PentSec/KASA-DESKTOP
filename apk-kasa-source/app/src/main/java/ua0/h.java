package ua0;

import android.graphics.Point;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanErrorType;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotShowErrorPointListener.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\b\u0010\t\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lua0/h;", "Lua0/c;", "Landroid/graphics/Point;", "showPos", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanErrorType;", "errorList", "Lpf0/j;", "ya", "i5", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface h extends c {
    void i5();

    void ya(Point point, List<? extends RobotCleanErrorType> list);
}
