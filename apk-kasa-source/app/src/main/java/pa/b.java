package pa;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.cloudlocalesetting.model.CloudLocaleModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CloudLocaleRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f86364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, CloudLocaleModel> f86365b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, CloudLocaleModel> f86366c = new HashMap();

    public b(c cVar) {
        this.f86364a = cVar;
        h();
    }

    private void a(CloudLocaleModel cloudLocaleModel) {
        if (TextUtils.isEmpty(cloudLocaleModel.getLanguageDefault())) {
            return;
        }
        this.f86366c.put(cloudLocaleModel.getLanguageDefault(), cloudLocaleModel);
    }

    private void b(CloudLocaleModel cloudLocaleModel) {
        this.f86365b.put(cloudLocaleModel.getLocaleId(), cloudLocaleModel);
    }

    private void h() {
        List<CloudLocaleModel> listB = this.f86364a.b();
        if (listB == null) {
            return;
        }
        for (CloudLocaleModel cloudLocaleModel : listB) {
            a(cloudLocaleModel);
            b(cloudLocaleModel);
        }
    }

    public int c() {
        return this.f86364a.a();
    }

    @Nullable
    public CloudLocaleModel d(String str) {
        if (j(str)) {
            return this.f86365b.get(str);
        }
        return null;
    }

    @Nullable
    public List<CloudLocaleModel> e() {
        return this.f86364a.b();
    }

    @Nullable
    public CloudLocaleModel f(String str) {
        if (i(str)) {
            return this.f86366c.get(str);
        }
        return null;
    }

    public String g(String str, String str2) {
        return j(str) ? str : i(str2) ? f(str2).getLocaleId() : "en-US";
    }

    public boolean i(String str) {
        return this.f86366c.containsKey(str);
    }

    public boolean j(String str) {
        return this.f86365b.containsKey(str);
    }

    public void k(int i11, List<CloudLocaleModel> list, String str) {
        this.f86364a.e(i11);
        this.f86364a.f(list);
        this.f86364a.d(str);
        this.f86365b.clear();
        this.f86366c.clear();
        h();
    }
}
