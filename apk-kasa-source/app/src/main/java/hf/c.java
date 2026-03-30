package hf;

import java.util.List;

/* JADX INFO: compiled from: ViewPort.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f77248a;

    public c(List<a> list) {
        this.f77248a = list;
    }

    public List<a> a() {
        return this.f77248a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        List<a> list = this.f77248a;
        List<a> list2 = ((c) obj).f77248a;
        return list != null ? list.equals(list2) : list2 == null;
    }

    public int hashCode() {
        List<a> list = this.f77248a;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }
}
