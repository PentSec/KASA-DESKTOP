package f;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public class l implements m, j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f75547d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MergePaths f75549f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f75544a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f75545b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f75546c = new Path();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<m> f75548e = new ArrayList();

    /* JADX INFO: compiled from: MergePathsContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75550a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f75550a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75550a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75550a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f75550a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f75550a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(MergePaths mergePaths) {
        this.f75547d = mergePaths.c();
        this.f75549f = mergePaths;
    }

    private void a() {
        for (int i11 = 0; i11 < this.f75548e.size(); i11++) {
            this.f75546c.addPath(this.f75548e.get(i11).getPath());
        }
    }

    @TargetApi(19)
    private void e(Path.Op op2) {
        this.f75545b.reset();
        this.f75544a.reset();
        for (int size = this.f75548e.size() - 1; size >= 1; size--) {
            m mVar = this.f75548e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List<m> listI = dVar.i();
                for (int size2 = listI.size() - 1; size2 >= 0; size2--) {
                    Path path = listI.get(size2).getPath();
                    path.transform(dVar.j());
                    this.f75545b.addPath(path);
                }
            } else {
                this.f75545b.addPath(mVar.getPath());
            }
        }
        m mVar2 = this.f75548e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List<m> listI2 = dVar2.i();
            for (int i11 = 0; i11 < listI2.size(); i11++) {
                Path path2 = listI2.get(i11).getPath();
                path2.transform(dVar2.j());
                this.f75544a.addPath(path2);
            }
        } else {
            this.f75544a.set(mVar2.getPath());
        }
        this.f75546c.op(this.f75544a, this.f75545b, op2);
    }

    @Override // f.j
    public void c(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof m) {
                this.f75548e.add((m) cVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < this.f75548e.size(); i11++) {
            this.f75548e.get(i11).f(list, list2);
        }
    }

    @Override // f.m
    public Path getPath() {
        this.f75546c.reset();
        if (this.f75549f.d()) {
            return this.f75546c;
        }
        int i11 = a.f75550a[this.f75549f.b().ordinal()];
        if (i11 == 1) {
            a();
        } else if (i11 == 2) {
            e(Path.Op.UNION);
        } else if (i11 == 3) {
            e(Path.Op.REVERSE_DIFFERENCE);
        } else if (i11 == 4) {
            e(Path.Op.INTERSECT);
        } else if (i11 == 5) {
            e(Path.Op.XOR);
        }
        return this.f75546c;
    }
}
