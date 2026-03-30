package g;

import android.graphics.Path;
import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MaskKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<k.g, Path>> f76231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a<Integer, Integer>> f76232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Mask> f76233c;

    public g(List<Mask> list) {
        this.f76233c = list;
        this.f76231a = new ArrayList(list.size());
        this.f76232b = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f76231a.add(list.get(i11).b().a());
            this.f76232b.add(list.get(i11).c().a());
        }
    }

    public List<a<k.g, Path>> a() {
        return this.f76231a;
    }

    public List<Mask> b() {
        return this.f76233c;
    }

    public List<a<Integer, Integer>> c() {
        return this.f76232b;
    }
}
