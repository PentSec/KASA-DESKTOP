package z70;

import com.tplink.libtpmediaother.database.model.d;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: KasaHomeAwayDataUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class q {
    public static List<d.a> a(List<DayOfWeek> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<DayOfWeek> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new d.a(it.next()));
        }
        return arrayList;
    }

    public static List<DayOfWeek> b(List<d.a> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<d.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        return arrayList;
    }

    public static List<DetectArea> c(List<d.b> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<d.b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        return arrayList;
    }
}
