package com.tplink.libtprobotmapcommon.model;

import android.graphics.Point;
import kotlin.Metadata;
import pf0.f;

/* JADX INFO: compiled from: Robot.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tR\u001b\u0010\u0010\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/Robot;", "", "Lcom/tplink/libtprobotmapcommon/model/a;", "c", "", "x", "y", "Lpf0/j;", "e", "", "a", "degree", "d", "Lpf0/f;", "b", "()Lcom/tplink/libtprobotmapcommon/model/a;", "mPosition", "I", "mDirectionDegree", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class Robot {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f mPosition = kotlin.b.b(new yf0.a<a>() { // from class: com.tplink.libtprobotmapcommon.model.Robot$mPosition$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final a invoke() {
            return new a(new Point());
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mDirectionDegree;

    private final a b() {
        return (a) this.mPosition.getValue();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getMDirectionDegree() {
        return this.mDirectionDegree;
    }

    public final a c() {
        return b();
    }

    public final void d(int i11) {
        this.mDirectionDegree = i11;
    }

    public final void e(float f11, float f12) {
        a.g(b(), f11, f12, null, 4, null);
    }
}
