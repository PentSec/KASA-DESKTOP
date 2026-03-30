package t10;

import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplinkra.common.utils.TextUtils;
import df0.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ze0.q;

/* JADX INFO: compiled from: ShortcutAppWidgetApi.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static q<AsyncResult> c(@Nullable String str) {
        if (!TextUtils.a(str)) {
            return g().d0(str);
        }
        qb0.a.b("execShortcut execShortcut empty!!");
        return q.K();
    }

    @Nullable
    public static SmartInfo d(@Nullable String str) {
        return g().h0(str);
    }

    public static List<SmartInfo> e() {
        return l(g().C0());
    }

    public static LiveData<List<SmartInfo>> f() {
        return Transformations.map(g().l0(), new Function() { // from class: t10.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return c.j((List) obj);
            }
        });
    }

    private static SmartRepository g() {
        return (SmartRepository) s7.b.a(u10.a.g(), SmartRepository.class);
    }

    private static boolean h(@Nullable SmartInfo smartInfo) {
        return (smartInfo == null || smartInfo.getTriggerSetting() == null || !smartInfo.getTriggerSetting().isManual()) ? false : true;
    }

    public static boolean i() {
        return g().Q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List j(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SmartInfo smartInfo = (SmartInfo) it.next();
                if (h(smartInfo)) {
                    arrayList.add(smartInfo);
                }
            }
        }
        return arrayList;
    }

    public static q<List<SmartInfo>> k() {
        return g().p0().i0(new l() { // from class: t10.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return c.l((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<SmartInfo> l(List<SmartInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (SmartInfo smartInfo : list) {
            if (h(smartInfo)) {
                arrayList.add(smartInfo);
            }
        }
        return arrayList;
    }
}
