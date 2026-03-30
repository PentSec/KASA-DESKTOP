package z9;

import com.tplinkra.common.listing.Filter;
import java.util.List;

/* JADX INFO: compiled from: ActivitySearchContextImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Filter> f93688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f93689b;

    public b(List<Filter> list, String str) {
        this.f93688a = list;
        this.f93689b = str;
    }

    @Override // z9.a
    public List<Filter> a() {
        return this.f93688a;
    }

    @Override // z9.a
    public String b() {
        return this.f93689b;
    }
}
