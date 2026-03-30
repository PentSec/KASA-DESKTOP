package mg0;

import android.annotation.TargetApi;
import java.util.List;

/* JADX INFO: compiled from: FragmentContainerHelper.java */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(11)
public class a {
    public static qg0.a a(List<qg0.a> list, int i11) {
        qg0.a aVar;
        if (i11 >= 0 && i11 <= list.size() - 1) {
            return list.get(i11);
        }
        qg0.a aVar2 = new qg0.a();
        if (i11 < 0) {
            aVar = list.get(0);
        } else {
            i11 = (i11 - list.size()) + 1;
            aVar = list.get(list.size() - 1);
        }
        aVar2.f87146a = aVar.f87146a + (aVar.b() * i11);
        aVar2.f87147b = aVar.f87147b;
        aVar2.f87148c = aVar.f87148c + (aVar.b() * i11);
        aVar2.f87149d = aVar.f87149d;
        aVar2.f87150e = aVar.f87150e + (aVar.b() * i11);
        aVar2.f87151f = aVar.f87151f;
        aVar2.f87152g = aVar.f87152g + (i11 * aVar.b());
        aVar2.f87153h = aVar.f87153h;
        return aVar2;
    }
}
