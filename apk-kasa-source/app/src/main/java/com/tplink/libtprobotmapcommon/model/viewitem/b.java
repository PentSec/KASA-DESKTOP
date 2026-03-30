package com.tplink.libtprobotmapcommon.model.viewitem;

import android.graphics.Path;
import android.graphics.PointF;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PathDrawableBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tJ \u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tR(\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/viewitem/b;", "", "", "d", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "Landroid/graphics/Path;", "a", "c", "", "Lkotlin/Pair;", "Landroid/graphics/PointF;", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType;", "b", "pointList", "Lpf0/j;", "e", "Lcom/tplink/libtprobotmapcommon/model/a;", "Ljava/util/List;", "mPointList", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<? extends Pair<com.tplink.libtprobotmapcommon.model.a, ? extends RobotPathPointType>> mPointList = r.i();

    public final Path a(RobotMapAngle angle) {
        j.h(angle, "angle");
        Path path = new Path();
        int i11 = 0;
        for (Object obj : this.mPointList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            Pair pair = (Pair) obj;
            PointF pointFA = ((com.tplink.libtprobotmapcommon.model.a) pair.getFirst()).a(angle);
            if (i11 == 0 || pair.getSecond() == RobotPathPointType.TYPE_BREAK) {
                path.moveTo(pointFA.x, pointFA.y);
            } else {
                path.lineTo(pointFA.x, pointFA.y);
            }
            i11 = i12;
        }
        return path;
    }

    public final List<Pair<PointF, RobotPathPointType>> b() {
        List<? extends Pair<com.tplink.libtprobotmapcommon.model.a, ? extends RobotPathPointType>> list = this.mPointList;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new Pair(((com.tplink.libtprobotmapcommon.model.a) pair.getFirst()).getMPosition(), pair.getSecond()));
        }
        return arrayList;
    }

    public final Path c(RobotMapAngle angle) {
        j.h(angle, "angle");
        Path path = new Path();
        Iterator<T> it = this.mPointList.iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                Pair pair = (Pair) next2;
                Pair pair2 = (Pair) next;
                PointF pointFA = ((com.tplink.libtprobotmapcommon.model.a) pair2.getFirst()).a(angle);
                PointF pointFA2 = ((com.tplink.libtprobotmapcommon.model.a) pair.getFirst()).a(angle);
                Object second = pair2.getSecond();
                RobotPathPointType robotPathPointType = RobotPathPointType.TYPE_CLEAN;
                if (second == robotPathPointType) {
                    path.moveTo(pointFA.x, pointFA.y);
                    if (pair.getSecond() == robotPathPointType) {
                        path.lineTo(pointFA2.x, pointFA2.y);
                    }
                }
                arrayList.add(pf0.j.f86523a);
                next = next2;
            }
        } else {
            r.i();
        }
        return path;
    }

    public final boolean d() {
        return this.mPointList.isEmpty();
    }

    public final void e(List<? extends Pair<? extends PointF, ? extends RobotPathPointType>> pointList) {
        j.h(pointList, "pointList");
        ArrayList arrayList = new ArrayList();
        List<? extends Pair<? extends PointF, ? extends RobotPathPointType>> list = pointList;
        ArrayList arrayList2 = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList2.add(new Pair(new com.tplink.libtprobotmapcommon.model.a((PointF) pair.getFirst()), pair.getSecond()));
        }
        arrayList.addAll(arrayList2);
        this.mPointList = arrayList;
    }
}
