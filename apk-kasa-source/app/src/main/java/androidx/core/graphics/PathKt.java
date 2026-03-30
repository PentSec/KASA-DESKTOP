package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Path;
import androidx.annotation.RequiresApi;
import com.tplinkra.common.listing.OrFilter;
import java.util.Collection;
import kotlin.Metadata;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\u0015\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\u000b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f¨\u0006\f"}, d2 = {"and", "Landroid/graphics/Path;", "p", "flatten", "", "Landroidx/core/graphics/PathSegment;", "error", "", "minus", OrFilter.FILTER_TYPE, "plus", "xor", "core-ktx_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ClassVerificationFailure"})
public final class PathKt {
    @RequiresApi(19)
    public static final Path and(Path path, Path p11) {
        kotlin.jvm.internal.j.h(path, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        Path path2 = new Path();
        path2.op(path, p11, Path.Op.INTERSECT);
        return path2;
    }

    @RequiresApi(26)
    public static final Iterable<PathSegment> flatten(Path path, float f11) {
        kotlin.jvm.internal.j.h(path, "<this>");
        Collection<PathSegment> collectionFlatten = PathUtils.flatten(path, f11);
        kotlin.jvm.internal.j.g(collectionFlatten, "flatten(this, error)");
        return collectionFlatten;
    }

    public static /* synthetic */ Iterable flatten$default(Path path, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.5f;
        }
        return flatten(path, f11);
    }

    @RequiresApi(19)
    public static final Path minus(Path path, Path p11) {
        kotlin.jvm.internal.j.h(path, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        Path path2 = new Path(path);
        path2.op(p11, Path.Op.DIFFERENCE);
        return path2;
    }

    @RequiresApi(19)
    public static final Path or(Path path, Path p11) {
        kotlin.jvm.internal.j.h(path, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        Path path2 = new Path(path);
        path2.op(p11, Path.Op.UNION);
        return path2;
    }

    @RequiresApi(19)
    public static final Path plus(Path path, Path p11) {
        kotlin.jvm.internal.j.h(path, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        Path path2 = new Path(path);
        path2.op(p11, Path.Op.UNION);
        return path2;
    }

    @RequiresApi(19)
    public static final Path xor(Path path, Path p11) {
        kotlin.jvm.internal.j.h(path, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        Path path2 = new Path(path);
        path2.op(p11, Path.Op.XOR);
        return path2;
    }
}
