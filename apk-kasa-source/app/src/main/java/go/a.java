package go;

import com.tplinkra.camera.impl.RetrieveActivityRequest;
import com.tplinkra.common.utils.Utils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import v4.a;

/* JADX INFO: compiled from: DiskLruCacheStorage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00022\f\u0010\u0007\u001a\b\u0018\u00010\u0005R\u00020\u0006H\u0002J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0016"}, d2 = {"Lgo/a;", "Leo/a;", "", "originalKey", "f", "Lv4/a$f;", "Lv4/a;", RetrieveActivityRequest.DATA_TYPE_SNAPSHOT, "e", "key", "item", "Lpf0/j;", "c", "get", "", "getAll", "a", "b", "Lv4/a;", "cache", "<init>", "(Lv4/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements eo.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v4.a cache;

    public a(v4.a cache) {
        j.h(cache, "cache");
        this.cache = cache;
    }

    private final String e(a.f snapshot) throws IOException {
        if (snapshot == null) {
            return null;
        }
        String string = snapshot.getString(0);
        snapshot.close();
        return string;
    }

    private final String f(String originalKey) {
        return Utils.Y(originalKey);
    }

    @Override // eo.a, fo.a
    public void a(String key) throws IOException {
        j.h(key, "key");
        String strF = f(key);
        if (strF != null) {
            this.cache.H(strF);
        }
    }

    @Override // eo.a
    public void b() throws IOException {
        long jW = this.cache.w();
        this.cache.J(0L);
        this.cache.flush();
        this.cache.J(jW);
    }

    @Override // fo.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d(String key, String item) throws Throwable {
        j.h(key, "key");
        j.h(item, "item");
        String strF = f(key);
        if (strF != null) {
            a.d dVarR = this.cache.r(strF);
            dVarR.g(0, item);
            dVarR.e();
        }
    }

    @Override // eo.a, fo.a
    public List<String> getAll() throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<a.f> iterator = this.cache.K();
        j.g(iterator, "iterator");
        while (iterator.hasNext()) {
            String strE = e(iterator.next());
            if (strE != null) {
                arrayList.add(strE);
            }
        }
        return arrayList;
    }

    @Override // fo.a
    public String get(String key) throws IOException {
        String strE;
        j.h(key, "key");
        a.f fVarT = this.cache.t(f(key));
        if (fVarT == null || (strE = e(fVarT)) == null) {
            return null;
        }
        return strE;
    }
}
