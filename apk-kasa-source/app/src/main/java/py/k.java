package py;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.PlayBackRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import ec0.m;
import ec0.n;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: VideoDownloadManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f86802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f86803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<m, qt.a> f86804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MediatorLiveData<qt.a> f86805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private qt.c f86806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MutableLiveData<p20.a<qt.b>> f86807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final cc0.a f86808g;

    /* JADX INFO: compiled from: VideoDownloadManager.java */
    class a implements df0.g<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f86809a;

        a(String str) {
            this.f86809a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) throws Exception {
            if (num.intValue() > 0) {
                k.this.f86802a.a(this.f86809a, num.intValue());
            }
        }
    }

    /* JADX INFO: compiled from: VideoDownloadManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f86811a = new k(null);
    }

    /* synthetic */ k(a aVar) {
        this();
    }

    private m g(qt.a aVar) {
        m mVar = new m(aVar.d(), aVar.p(), aVar.l(), aVar.f());
        mVar.i(aVar.g());
        return mVar;
    }

    private void h(qt.b bVar) {
        if (bVar.c() != null) {
            u(bVar.a(), bVar.c());
        }
    }

    public static k k() {
        return b.f86811a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(qt.b bVar) {
        if (bVar.d()) {
            h(bVar);
        } else {
            u(bVar.a(), bVar.c());
        }
        this.f86807f.postValue(new p20.a<>(bVar));
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() throws Exception {
        synchronized (this.f86803b) {
            this.f86803b.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str) {
        ((PlayBackRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(str), PlayBackRepository.class)).S0().R0(jf0.a.c()).G(new a(str)).A(new df0.a() { // from class: py.j
            @Override // df0.a
            public final void run() throws Exception {
                this.f86801a.o();
            }
        }).L0();
        try {
            synchronized (this.f86803b) {
                this.f86803b.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void q() {
        Iterator<m> it = this.f86804c.keySet().iterator();
        HashMap map = new HashMap();
        while (it.hasNext()) {
            map.put(it.next().b(), Boolean.TRUE);
        }
        if (map.isEmpty()) {
            return;
        }
        for (Map.Entry<m, qt.a> entry : this.f86804c.entrySet()) {
            if (4 != entry.getValue().m()) {
                map.put(entry.getKey().b(), Boolean.FALSE);
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (x40.c.a((Boolean) entry2.getValue())) {
                this.f86802a.b((String) entry2.getKey());
            }
        }
    }

    private void r(m mVar) {
        boolean z11;
        Iterator<m> it = this.f86804c.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = true;
                break;
            } else if (it.next().b().equals(mVar.b())) {
                z11 = false;
                break;
            }
        }
        if (z11) {
            this.f86802a.b(mVar.b());
        }
    }

    private void u(String str, String str2) {
        if (str == null || str2 == null || !a80.d.g(str2)) {
            return;
        }
        if (str2.startsWith(a80.d.l())) {
            str2 = a80.d.C(str2, a80.d.k());
            if (TextUtils.isEmpty(str2)) {
                return;
            }
        }
        a80.d.D(TPIoTClientManager.Y0(str).getCameraDevice(), "" + System.currentTimeMillis(), str2, a80.d.w(str2) / 1000);
    }

    public void e(qt.a aVar) {
        m mVarQ = aVar.q();
        if (mVarQ != null) {
            this.f86802a.f(mVarQ);
            qt.a aVarRemove = this.f86804c.remove(mVarQ);
            if (aVarRemove != null) {
                aVarRemove.t();
            }
            r(mVarQ);
        }
    }

    public boolean f(qt.a aVar) {
        m mVarG = g(aVar);
        if (this.f86804c.get(mVarG) != null) {
            return false;
        }
        aVar.v(this.f86805d);
        aVar.w(this.f86806e);
        aVar.y(mVarG);
        this.f86802a.e(mVarG, aVar);
        this.f86804c.put(mVarG, aVar);
        return true;
    }

    public List<qt.a> i() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<m, qt.a>> it = this.f86804c.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public List<qt.a> j(String str) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<m, qt.a> entry : this.f86804c.entrySet()) {
            if (str.equals(entry.getValue().d())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    public MediatorLiveData<qt.a> l() {
        return this.f86805d;
    }

    public LiveData<p20.a<qt.b>> m() {
        return this.f86807f;
    }

    public void s(qt.a aVar) {
        m mVarQ = aVar.q();
        if (mVarQ != null) {
            this.f86802a.g(mVarQ);
            qt.a aVarRemove = this.f86804c.remove(mVarQ);
            if (aVarRemove != null) {
                aVarRemove.t();
            }
        }
    }

    public void t(qt.a aVar) {
        m mVarQ = aVar.q();
        if (mVarQ != null) {
            this.f86802a.d(mVarQ);
        }
    }

    private k() {
        this.f86803b = new Object();
        this.f86805d = new MediatorLiveData<>();
        this.f86807f = new MutableLiveData<>();
        cc0.a aVar = new cc0.a() { // from class: py.h
            @Override // cc0.a
            public final void c(String str) {
                this.f86799a.p(str);
            }
        };
        this.f86808g = aVar;
        ec0.k kVar = new ec0.k();
        this.f86802a = kVar;
        kVar.h(aVar);
        this.f86804c = new ConcurrentHashMap();
        this.f86806e = new qt.c() { // from class: py.i
            @Override // qt.c
            public final void a(qt.b bVar) {
                this.f86800a.n(bVar);
            }
        };
    }
}
