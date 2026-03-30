package fe0;

import com.tplink.tdp.tlv.adapter.CollectionAdapterFactory;
import com.tplink.tdp.tlv.adapter.TLVAdapters;
import com.tplink.tdp.tlv.adapter.TLVStructureAdapterFactory;
import com.tplink.tdp.tlv.adapter.d;
import com.tplink.tdp.tlv.adapter.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: TLV.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<e<?>, com.tplink.tdp.tlv.adapter.c<?>> f76004a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<d> f76005b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short[] f76006c;

    public a() {
        com.tplink.tdp.tlv.adapter.a aVar = new com.tplink.tdp.tlv.adapter.a();
        this.f76005b.add(TLVAdapters.f71908b);
        this.f76005b.add(TLVAdapters.f71910d);
        this.f76005b.add(TLVAdapters.f71920n);
        this.f76005b.add(TLVAdapters.f71922p);
        this.f76005b.add(TLVAdapters.f71916j);
        this.f76005b.add(TLVAdapters.f71918l);
        this.f76005b.add(TLVAdapters.f71912f);
        this.f76005b.add(TLVAdapters.f71914h);
        this.f76005b.add(TLVAdapters.f71924r);
        this.f76005b.add(TLVAdapters.f71926t);
        this.f76005b.add(new CollectionAdapterFactory(aVar));
        this.f76005b.add(new TLVStructureAdapterFactory(aVar));
    }

    public <T> T a(byte[] bArr, Class<T> cls) {
        if (bArr != null && bArr.length != 0) {
            he0.a aVar = new he0.a(bArr);
            com.tplink.tdp.tlv.adapter.c<T> cVarB = b(new e<>(cls));
            if (cVarB != null) {
                return cVarB.a(aVar);
            }
        }
        return null;
    }

    public <T> com.tplink.tdp.tlv.adapter.c<T> b(e<T> eVar) {
        com.tplink.tdp.tlv.adapter.c<T> cVar = (com.tplink.tdp.tlv.adapter.c) this.f76004a.get(eVar);
        if (cVar != null) {
            return cVar;
        }
        Iterator<d> it = this.f76005b.iterator();
        while (it.hasNext()) {
            com.tplink.tdp.tlv.adapter.c<T> cVarA = it.next().a(this, eVar);
            if (cVarA != null) {
                this.f76004a.put(eVar, cVarA);
                return cVarA;
            }
        }
        return null;
    }

    public short[] c() {
        return this.f76006c;
    }
}
