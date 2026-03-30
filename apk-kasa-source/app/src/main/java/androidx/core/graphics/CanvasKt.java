package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import kotlin.Metadata;

/* JADX INFO: compiled from: Canvas.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a8\u0010\b\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001aB\u0010\f\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001aL\u0010\r\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a8\u0010\u000e\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a.\u0010\u0011\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a,\u0010\u0014\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a,\u0010\u0014\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00152\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001aD\u0010\u0014\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001aD\u0010\u0014\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a,\u0010\u0014\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001d"}, d2 = {"Landroid/graphics/Canvas;", "Lkotlin/Function1;", "Lpf0/j;", "block", "withSave", "", "x", "y", "withTranslation", "degrees", "pivotX", "pivotY", "withRotation", "withScale", "withSkew", "Landroid/graphics/Matrix;", "matrix", "withMatrix", "Landroid/graphics/Rect;", "clipRect", "withClip", "Landroid/graphics/RectF;", "", MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "Landroid/graphics/Path;", "clipPath", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class CanvasKt {
    public static final void withClip(Canvas canvas, Rect clipRect, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(clipRect, "clipRect");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.clipRect(clipRect);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withMatrix(Canvas canvas, Matrix matrix, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(matrix, "matrix");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static /* synthetic */ void withMatrix$default(Canvas canvas, Matrix matrix, yf0.l block, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            matrix = new Matrix();
        }
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(matrix, "matrix");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withRotation(Canvas canvas, float f11, float f12, float f13, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.rotate(f11, f12, f13);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static /* synthetic */ void withRotation$default(Canvas canvas, float f11, float f12, float f13, yf0.l block, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f13 = 0.0f;
        }
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.rotate(f11, f12, f13);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withSave(Canvas canvas, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withScale(Canvas canvas, float f11, float f12, float f13, float f14, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.scale(f11, f12, f13, f14);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static /* synthetic */ void withScale$default(Canvas canvas, float f11, float f12, float f13, float f14, yf0.l block, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 1.0f;
        }
        if ((i11 & 4) != 0) {
            f13 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            f14 = 0.0f;
        }
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.scale(f11, f12, f13, f14);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withSkew(Canvas canvas, float f11, float f12, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.skew(f11, f12);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static /* synthetic */ void withSkew$default(Canvas canvas, float f11, float f12, yf0.l block, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.skew(f11, f12);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withTranslation(Canvas canvas, float f11, float f12, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.translate(f11, f12);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static /* synthetic */ void withTranslation$default(Canvas canvas, float f11, float f12, yf0.l block, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.translate(f11, f12);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withClip(Canvas canvas, RectF clipRect, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(clipRect, "clipRect");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.clipRect(clipRect);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withClip(Canvas canvas, int i11, int i12, int i13, int i14, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.clipRect(i11, i12, i13, i14);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withClip(Canvas canvas, float f11, float f12, float f13, float f14, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.clipRect(f11, f12, f13, f14);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }

    public static final void withClip(Canvas canvas, Path clipPath, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(canvas, "<this>");
        kotlin.jvm.internal.j.h(clipPath, "clipPath");
        kotlin.jvm.internal.j.h(block, "block");
        int iSave = canvas.save();
        canvas.clipPath(clipPath);
        try {
            block.invoke(canvas);
        } finally {
            kotlin.jvm.internal.i.b(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.i.a(1);
        }
    }
}
