package com.tplink.libtprobotmapcommon.model.viewitem;

import android.graphics.Point;
import android.graphics.PointF;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AreaDrawableBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 '2\u00020\u0001:\u00017BC\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010(\u0012\u0006\u0010.\u001a\u00020\u001c\u0012\b\b\u0002\u00100\u001a\u00020\u0002\u0012\b\b\u0002\u00101\u001a\u00020\u0002\u0012\b\b\u0002\u00102\u001a\u00020\u0002\u0012\b\b\u0002\u00103\u001a\u00020\u0002¢\u0006\u0004\b4\u00105BE\b\u0016\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010(\u0012\u0006\u0010.\u001a\u00020\u001c\u0012\b\b\u0002\u00100\u001a\u00020\u000b\u0012\b\b\u0002\u00101\u001a\u00020\u000b\u0012\b\b\u0002\u00102\u001a\u00020\u000b\u0012\b\b\u0002\u00103\u001a\u00020\u000b¢\u0006\u0004\b4\u00106J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J0\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u0007J0\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J@\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\tJ\u0016\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bJ\u0006\u0010\u001b\u001a\u00020\u0000J\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u0002J\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010 \u001a\u00020\u0002J\u000e\u0010!\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\"\u001a\u00020\u0002J\u000e\u0010#\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010$\u001a\u00020\u0002J\u000e\u0010%\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010'\u001a\u00020&R\u0019\u0010,\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b\u001a\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010/R\u0016\u00101\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010/R\u0016\u00103\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010/¨\u00068"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean;", "", "", "f", "e", "dx", "dy", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "Lpf0/j;", "s", "", "startXOffset", "startYOffset", "endXOffset", "endYOffset", "t", "r", "minSize", "maxSize", "", "b", "q", "Landroid/graphics/Point;", "point", "minDistance", "a", "c", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean$Companion$RobotAreaCategory;", "d", "m", "n", "o", "p", "h", "i", "j", "k", "Landroid/graphics/PointF;", "g", "", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "id", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean$Companion$RobotAreaCategory;", "mCategory", "F", "mStartX", "mStartY", "mEndX", "mEndY", "<init>", "(Ljava/lang/String;Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean$Companion$RobotAreaCategory;FFFF)V", "(Ljava/lang/String;Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean$Companion$RobotAreaCategory;IIII)V", "Companion", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AreaDrawableBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Companion.RobotAreaCategory mCategory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float mStartX;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float mStartY;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float mEndX;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float mEndY;

    /* JADX INFO: compiled from: AreaDrawableBean.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71237a;

        static {
            int[] iArr = new int[RobotMapAngle.values().length];
            try {
                iArr[RobotMapAngle.ANGLE_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_90.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_180.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_270.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f71237a = iArr;
        }
    }

    public AreaDrawableBean(String str, Companion.RobotAreaCategory mCategory, float f11, float f12, float f13, float f14) {
        j.h(mCategory, "mCategory");
        this.id = str;
        this.mCategory = mCategory;
        this.mStartX = f11;
        this.mStartY = f12;
        this.mEndX = f13;
        this.mEndY = f14;
    }

    public static /* synthetic */ void u(AreaDrawableBean areaDrawableBean, int i11, int i12, int i13, int i14, RobotMapAngle robotMapAngle, int i15, Object obj) {
        if ((i15 & 16) != 0) {
            robotMapAngle = RobotMapAngle.ANGLE_0;
        }
        areaDrawableBean.t(i11, i12, i13, i14, robotMapAngle);
    }

    public final boolean a(Point point, int minDistance) {
        j.h(point, "point");
        return va0.a.m(point, new Point((int) this.mStartX, (int) this.mStartY), new Point((int) this.mEndX, (int) this.mEndY), minDistance);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(float r3, float r4, float r5, float r6, int r7, int r8, com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle r9) {
        /*
            r2 = this;
            java.lang.String r0 = "angle"
            kotlin.jvm.internal.j.h(r9, r0)
            int[] r0 = com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean.a.f71237a
            int r9 = r9.ordinal()
            r9 = r0[r9]
            r0 = 1
            if (r9 == r0) goto L4b
            r1 = 2
            if (r9 == r1) goto L3c
            r1 = 3
            if (r9 == r1) goto L2e
            r1 = 4
            if (r9 != r1) goto L28
            float r9 = r2.mEndX
            float r9 = r9 - r4
            float r4 = r2.mStartX
            float r4 = r4 - r6
            float r9 = r9 - r4
            float r4 = r2.mEndY
            float r4 = r4 + r5
            float r5 = r2.mStartY
            float r5 = r5 + r3
            float r4 = r4 - r5
            goto L5a
        L28:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L2e:
            float r9 = r2.mEndX
            float r9 = r9 - r3
            float r3 = r2.mStartX
            float r3 = r3 - r5
            float r9 = r9 - r3
            float r3 = r2.mEndY
            float r3 = r3 - r6
            float r5 = r2.mStartY
            float r5 = r5 - r4
            goto L58
        L3c:
            float r9 = r2.mEndX
            float r9 = r9 + r6
            float r6 = r2.mStartX
            float r6 = r6 + r4
            float r9 = r9 - r6
            float r4 = r2.mEndY
            float r4 = r4 - r3
            float r3 = r2.mStartY
            float r3 = r3 - r5
            float r4 = r4 - r3
            goto L5a
        L4b:
            float r9 = r2.mEndX
            float r9 = r9 + r5
            float r5 = r2.mStartX
            float r5 = r5 + r3
            float r9 = r9 - r5
            float r3 = r2.mEndY
            float r3 = r3 + r6
            float r5 = r2.mStartY
            float r5 = r5 + r4
        L58:
            float r4 = r3 - r5
        L5a:
            float r3 = (float) r8
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 >= 0) goto L6d
            float r5 = (float) r7
            int r6 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r6 <= 0) goto L6d
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L6d
            int r3 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r3 <= 0) goto L6d
            goto L6e
        L6d:
            r0 = 0
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean.b(float, float, float, float, int, int, com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle):boolean");
    }

    public final AreaDrawableBean c() {
        return new AreaDrawableBean(this.id, this.mCategory, this.mStartX, this.mStartY, this.mEndX, this.mEndY);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Companion.RobotAreaCategory getMCategory() {
        return this.mCategory;
    }

    public final float e() {
        return this.mEndY - this.mStartY;
    }

    public final float f() {
        return this.mEndX - this.mStartX;
    }

    public final PointF g() {
        float f11 = 2;
        return new PointF((this.mStartX + this.mEndX) / f11, (this.mStartY + this.mEndY) / f11);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getMEndX() {
        return this.mEndX;
    }

    public final float i(RobotMapAngle angle) {
        float f11;
        j.h(angle, "angle");
        int i11 = a.f71237a[angle.ordinal()];
        if (i11 == 1) {
            return this.mEndX;
        }
        if (i11 == 2) {
            f11 = this.mStartY;
        } else {
            if (i11 != 3) {
                if (i11 == 4) {
                    return this.mEndY;
                }
                throw new NoWhenBranchMatchedException();
            }
            f11 = this.mStartX;
        }
        return -f11;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final float getMEndY() {
        return this.mEndY;
    }

    public final float k(RobotMapAngle angle) {
        float f11;
        j.h(angle, "angle");
        int i11 = a.f71237a[angle.ordinal()];
        if (i11 == 1) {
            return this.mEndY;
        }
        if (i11 == 2) {
            return this.mEndX;
        }
        if (i11 == 3) {
            f11 = this.mStartY;
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            f11 = this.mStartX;
        }
        return -f11;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final float getMStartX() {
        return this.mStartX;
    }

    public final float n(RobotMapAngle angle) {
        float f11;
        j.h(angle, "angle");
        int i11 = a.f71237a[angle.ordinal()];
        if (i11 == 1) {
            return this.mStartX;
        }
        if (i11 == 2) {
            f11 = this.mEndY;
        } else {
            if (i11 != 3) {
                if (i11 == 4) {
                    return this.mStartY;
                }
                throw new NoWhenBranchMatchedException();
            }
            f11 = this.mEndX;
        }
        return -f11;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final float getMStartY() {
        return this.mStartY;
    }

    public final float p(RobotMapAngle angle) {
        float f11;
        j.h(angle, "angle");
        int i11 = a.f71237a[angle.ordinal()];
        if (i11 == 1) {
            return this.mStartY;
        }
        if (i11 == 2) {
            return this.mStartX;
        }
        if (i11 == 3) {
            f11 = this.mEndY;
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            f11 = this.mEndX;
        }
        return -f11;
    }

    public final void q() {
        this.mStartX = (int) this.mStartX;
        this.mStartY = (int) this.mStartY;
        this.mEndX = (int) this.mEndX;
        this.mEndY = (int) this.mEndY;
    }

    public final void r(float f11, float f12, float f13, float f14, RobotMapAngle angle) {
        j.h(angle, "angle");
        int i11 = a.f71237a[angle.ordinal()];
        if (i11 == 1) {
            this.mStartX += f11;
            this.mStartY += f12;
            this.mEndX += f13;
            this.mEndY += f14;
            return;
        }
        if (i11 == 2) {
            this.mStartX += f12;
            this.mStartY -= f13;
            this.mEndX += f14;
            this.mEndY -= f11;
            return;
        }
        if (i11 == 3) {
            this.mStartX -= f13;
            this.mStartY -= f14;
            this.mEndX -= f11;
            this.mEndY -= f12;
            return;
        }
        if (i11 != 4) {
            return;
        }
        this.mStartX -= f14;
        this.mStartY += f11;
        this.mEndX -= f12;
        this.mEndY += f13;
    }

    public final void s(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        r(f11, f12, f11, f12, angle);
    }

    public final void t(int i11, int i12, int i13, int i14, RobotMapAngle angle) {
        j.h(angle, "angle");
        r(i11, i12, i13, i14, angle);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AreaDrawableBean(String str, Companion.RobotAreaCategory mCategory, int i11, int i12, int i13, int i14) {
        this(str, mCategory, i11, i12, i13, i14);
        j.h(mCategory, "mCategory");
    }
}
