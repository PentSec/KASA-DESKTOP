package com.tplink.iot.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.iot.events.EventConstants;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RoundCornerImageView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00106\u001a\u000205\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00109\u001a\u00020\u0002¢\u0006\u0004\b:\u0010;J&\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002J0\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0014J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0014R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\"\u00100\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\"\"\u0004\b\b\u0010$R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u0006<"}, d2 = {"Lcom/tplink/iot/widget/RoundCornerImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "", "left_top", "right_top", "left_bottom", "right_bottom", "Lpf0/j;", "setRound", "", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", "", "a", "F", "getWidth", "()F", "setWidth", "(F)V", "width", "b", "getHeight", "setHeight", "height", "c", "I", "getLeft_top", "()I", "setLeft_top", "(I)V", "d", "getRight_top", "setRight_top", "e", "getLeft_bottom", "setLeft_bottom", "f", "getRight_bottom", "setRight_bottom", "g", "getRound", "round", "Landroid/graphics/Path;", "i", "Landroid/graphics/Path;", "mPath", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RoundCornerImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float width;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float height;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int left_top;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int right_top;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int left_bottom;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int right_bottom;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int round;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Path mPath;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f62754k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundCornerImageView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    @Override // android.view.View
    public final float getHeight() {
        return this.height;
    }

    public final int getLeft_bottom() {
        return this.left_bottom;
    }

    public final int getLeft_top() {
        return this.left_top;
    }

    public final int getRight_bottom() {
        return this.right_bottom;
    }

    public final int getRight_top() {
        return this.right_top;
    }

    public final int getRound() {
        return this.round;
    }

    @Override // android.view.View
    public final float getWidth() {
        return this.width;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        if (this.width > this.left_top && this.height > this.left_bottom) {
            this.mPath.reset();
            this.mPath.moveTo(this.left_top, 0.0f);
            this.mPath.lineTo(this.width - this.right_top, 0.0f);
            Path path = this.mPath;
            float f11 = this.width;
            path.quadTo(f11, 0.0f, f11, this.right_top);
            this.mPath.lineTo(this.width, this.height - this.right_bottom);
            Path path2 = this.mPath;
            float f12 = this.width;
            float f13 = this.height;
            path2.quadTo(f12, f13, f12 - this.right_bottom, f13);
            this.mPath.lineTo(this.left_bottom, this.height);
            Path path3 = this.mPath;
            float f14 = this.height;
            path3.quadTo(0.0f, f14, 0.0f, f14 - this.left_bottom);
            this.mPath.lineTo(0.0f, this.left_top);
            this.mPath.quadTo(0.0f, 0.0f, this.left_top, 0.0f);
            canvas.clipPath(this.mPath);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.width = getWidth();
        this.height = getHeight();
    }

    public final void setHeight(float f11) {
        this.height = f11;
    }

    public final void setLeft_bottom(int i11) {
        this.left_bottom = i11;
    }

    public final void setLeft_top(int i11) {
        this.left_top = i11;
    }

    public final void setRight_bottom(int i11) {
        this.right_bottom = i11;
    }

    public final void setRight_top(int i11) {
        this.right_top = i11;
    }

    public final void setRound(int i11) {
        this.round = i11;
    }

    public final void setWidth(float f11) {
        this.width = f11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundCornerImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void setRound(int i11, int i12, int i13, int i14) {
        this.left_top = i11;
        this.left_bottom = i13;
        this.right_top = i12;
        this.right_bottom = i14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RoundCornerImageView(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.j.h(r2, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f62754k = r0
            r1.<init>(r2, r3, r4)
            android.graphics.Path r4 = new android.graphics.Path
            r4.<init>()
            r1.mPath = r4
            r4 = 0
            int[] r0 = oo.b.RoundCornerImageView     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            android.content.res.TypedArray r4 = r2.obtainStyledAttributes(r3, r0)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r2 = 2
            r3 = 12
            int r2 = r4.getDimensionPixelSize(r2, r3)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r1.left_top = r2     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r2 = 4
            int r2 = r4.getDimensionPixelSize(r2, r3)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r1.right_top = r2     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r2 = 1
            int r2 = r4.getDimensionPixelSize(r2, r3)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r1.left_bottom = r2     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r2 = 3
            int r2 = r4.getDimensionPixelSize(r2, r3)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r1.right_bottom = r2     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r2 = 0
            int r2 = r4.getDimensionPixelSize(r2, r2)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r1.round = r2     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
        L42:
            r4.recycle()
            goto L4f
        L46:
            r2 = move-exception
            goto L5c
        L48:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L4f
            goto L42
        L4f:
            int r2 = r1.round
            if (r2 <= 0) goto L5b
            r1.right_bottom = r2
            r1.left_bottom = r2
            r1.right_top = r2
            r1.left_top = r2
        L5b:
            return
        L5c:
            if (r4 == 0) goto L61
            r4.recycle()
        L61:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.RoundCornerImageView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ RoundCornerImageView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
