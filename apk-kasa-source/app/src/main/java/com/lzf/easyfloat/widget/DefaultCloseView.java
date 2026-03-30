package com.lzf.easyfloat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import n5.b;
import q5.h;

/* JADX INFO: compiled from: DefaultCloseView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00109\u001a\u000208\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010:\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J(\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0014J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010%¨\u0006="}, d2 = {"Lcom/lzf/easyfloat/widget/DefaultCloseView;", "Lcom/lzf/easyfloat/widget/BaseSwitchView;", "Landroid/util/AttributeSet;", "attrs", "Lpf0/j;", "a", "b", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "c", "", "w", "h", "oldw", "oldh", "onSizeChanged", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Lq5/h;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setTouchRangeListener", "I", "normalColor", "inRangeColor", "shapeType", "Landroid/graphics/Paint;", "d", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Path;", "e", "Landroid/graphics/Path;", "path", "", "f", "F", "width", "g", "height", "Landroid/graphics/RectF;", "i", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Region;", "k", "Landroid/graphics/Region;", AuthenticationConstants.FACET_REGION, "o", "totalRegion", "p", "Z", "inRange", "q", "zoomSize", "Landroid/content/Context;", "context", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final class DefaultCloseView extends BaseSwitchView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int normalColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int inRangeColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int shapeType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Paint paint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Path path;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float width;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float height;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RectF rectF;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Region region;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Region totalRegion;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean inRange;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float zoomSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultCloseView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, b.DefaultCloseView, 0, 0);
        this.normalColor = typedArrayObtainStyledAttributes.getColor(b.DefaultCloseView_normalColor, this.normalColor);
        this.inRangeColor = typedArrayObtainStyledAttributes.getColor(b.DefaultCloseView_inRangeColor, this.inRangeColor);
        this.shapeType = typedArrayObtainStyledAttributes.getInt(b.DefaultCloseView_closeShapeType, this.shapeType);
        this.zoomSize = typedArrayObtainStyledAttributes.getDimension(b.DefaultCloseView_zoomSize, this.zoomSize);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void b() {
        Paint paint = new Paint();
        paint.setColor(this.normalColor);
        paint.setStrokeWidth(10.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        pf0.j jVar = pf0.j.f86523a;
        this.paint = paint;
    }

    private final boolean c(MotionEvent event) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        boolean zContains = this.region.contains(((int) event.getRawX()) - iArr[0], ((int) event.getRawY()) - iArr[1]);
        if (zContains != this.inRange) {
            this.inRange = zContains;
            invalidate();
        }
        event.getAction();
        return zContains;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.path.reset();
        Paint paint = null;
        if (this.inRange) {
            Paint paint2 = this.paint;
            if (paint2 == null) {
                j.y("paint");
                paint2 = null;
            }
            paint2.setColor(this.inRangeColor);
            int i11 = this.shapeType;
            if (i11 == 0) {
                this.rectF.set(getPaddingLeft(), 0.0f, this.width - getPaddingRight(), this.height * 2);
                this.path.addOval(this.rectF, Path.Direction.CW);
            } else if (i11 == 1) {
                this.rectF.set(getPaddingLeft(), 0.0f, this.width - getPaddingRight(), this.height);
                this.path.addRect(this.rectF, Path.Direction.CW);
            } else if (i11 == 2) {
                Path path = this.path;
                float f11 = this.width / 2;
                float f12 = this.height;
                path.addCircle(f11, f12, f12, Path.Direction.CW);
            }
        } else {
            Paint paint3 = this.paint;
            if (paint3 == null) {
                j.y("paint");
                paint3 = null;
            }
            paint3.setColor(this.normalColor);
            int i12 = this.shapeType;
            if (i12 == 0) {
                RectF rectF = this.rectF;
                float paddingLeft = getPaddingLeft();
                float f13 = this.zoomSize;
                float paddingRight = this.width - getPaddingRight();
                float f14 = this.zoomSize;
                rectF.set(paddingLeft + f13, f13, paddingRight - f14, (this.height - f14) * 2);
                this.path.addOval(this.rectF, Path.Direction.CW);
                Region region = this.totalRegion;
                int paddingLeft2 = getPaddingLeft();
                float f15 = this.zoomSize;
                region.set(paddingLeft2 + ((int) f15), (int) f15, (int) ((this.width - getPaddingRight()) - this.zoomSize), (int) this.height);
            } else if (i12 == 1) {
                this.rectF.set(getPaddingLeft(), this.zoomSize, this.width - getPaddingRight(), this.height);
                this.path.addRect(this.rectF, Path.Direction.CW);
                this.totalRegion.set(getPaddingLeft(), (int) this.zoomSize, ((int) this.width) - getPaddingRight(), (int) this.height);
            } else if (i12 == 2) {
                Path path2 = this.path;
                float f16 = this.width / 2;
                float f17 = this.height;
                path2.addCircle(f16, f17, f17 - this.zoomSize, Path.Direction.CW);
                this.totalRegion.set(0, (int) this.zoomSize, (int) this.width, (int) this.height);
            }
            this.region.setPath(this.path, this.totalRegion);
        }
        if (canvas != null) {
            Path path3 = this.path;
            Paint paint4 = this.paint;
            if (paint4 == null) {
                j.y("paint");
            } else {
                paint = paint4;
            }
            canvas.drawPath(path3, paint);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.width = i11;
        this.height = i12;
    }

    @Override // com.lzf.easyfloat.widget.BaseSwitchView
    public void setTouchRangeListener(MotionEvent event, h hVar) {
        j.h(event, "event");
        c(event);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultCloseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    public /* synthetic */ DefaultCloseView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultCloseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.normalColor = Color.parseColor("#99000000");
        this.inRangeColor = Color.parseColor("#99FF0000");
        this.path = new Path();
        this.rectF = new RectF();
        this.region = new Region();
        this.totalRegion = new Region();
        this.zoomSize = t5.b.f89912a.a(context, 4.0f);
        if (attributeSet != null) {
            a(attributeSet);
        }
        b();
        setWillNotDraw(false);
    }
}
