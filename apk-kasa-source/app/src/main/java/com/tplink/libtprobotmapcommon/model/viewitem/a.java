package com.tplink.libtprobotmapcommon.model.viewitem;

import android.graphics.Point;
import android.graphics.PointF;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanErrorType;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CleanErrorPoint.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002J\u0010\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/viewitem/a;", "", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanErrorType;", "errorList", "Lpf0/j;", "c", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "mapAngle", "Landroid/graphics/Point;", "b", "a", "Lcom/tplink/libtprobotmapcommon/model/a;", "Lcom/tplink/libtprobotmapcommon/model/a;", "mPos", "", "Ljava/util/List;", "mErrorList", "Landroid/graphics/PointF;", "position", "<init>", "(Landroid/graphics/PointF;)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libtprobotmapcommon.model.a mPos;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<RobotCleanErrorType> mErrorList;

    public a(PointF position) {
        j.h(position, "position");
        this.mPos = new com.tplink.libtprobotmapcommon.model.a(position);
        this.mErrorList = new ArrayList();
    }

    public final List<RobotCleanErrorType> a() {
        return this.mErrorList;
    }

    public final Point b(RobotMapAngle mapAngle) {
        j.h(mapAngle, "mapAngle");
        return this.mPos.b(mapAngle);
    }

    public final void c(List<? extends RobotCleanErrorType> list) {
        List<RobotCleanErrorType> arrayList;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.q0(list)) == null) {
            arrayList = new ArrayList<>();
        }
        this.mErrorList = arrayList;
    }
}
