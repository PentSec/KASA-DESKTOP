package t9;

import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DeviceFilterPickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Boolean> f90019a = new HashMap();

    public a(List<String> list) {
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f90019a.put(it.next(), Boolean.FALSE);
            }
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e
    public void a(z9.a aVar) {
        Iterator<String> it = ((StringSetFilter) aVar.a().get(0)).getIn().iterator();
        while (it.hasNext()) {
            this.f90019a.put(it.next(), Boolean.TRUE);
        }
    }

    public List<String> b() {
        return new ArrayList(this.f90019a.keySet());
    }

    public List<String> c() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f90019a.keySet()) {
            if (Utils.O(this.f90019a.get(str), false)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public boolean d(String str) {
        return Utils.O(this.f90019a.get(str), false);
    }
}
