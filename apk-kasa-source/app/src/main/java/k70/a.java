package k70;

import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: BannerMessage.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f80657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<BannerMaterial> f80658g;

    public a() {
        this.f80672a = "Banner Message";
    }

    public boolean equals(Object obj) {
        List<BannerMaterial> list;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        List<String> list2 = this.f80657f;
        return list2 != null && list2.equals(aVar.f80657f) && (list = this.f80658g) != null && list.equals(aVar.f80658g);
    }

    public List<BannerMaterial> h() {
        return this.f80658g;
    }

    public int hashCode() {
        return Objects.hash(this.f80657f, this.f80658g);
    }

    public void i(List<BannerMaterial> list) {
        this.f80658g = list;
    }

    public void j(List<String> list) {
        this.f80657f = list;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (CollectionUtils.isEmpty(this.f80658g)) {
            return "BannerMessage{}";
        }
        Iterator<BannerMaterial> it = this.f80658g.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
        }
        return "BannerMessage{materialList=" + sb2.toString() + ", description='" + this.f80672a + "'}";
    }
}
