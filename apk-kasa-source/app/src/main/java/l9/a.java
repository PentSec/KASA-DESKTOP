package l9;

import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DeviceFilterPickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Boolean> f81762a = new HashMap();

    public a(List<String> list) {
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f81762a.put(it.next(), Boolean.FALSE);
            }
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c
    public void a(z9.a aVar) {
        Iterator<String> it = ((StringSetFilter) aVar.a().get(0)).getIn().iterator();
        while (it.hasNext()) {
            this.f81762a.put(it.next(), Boolean.TRUE);
        }
    }

    public List<String> b() {
        return new ArrayList(this.f81762a.keySet());
    }

    public boolean c(String str) {
        return Utils.O(this.f81762a.get(str), false);
    }
}
