package com.tplink.iot.widget.plug;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ElectricityPricesCircleView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00106\u001a\u000205\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00109\u001a\u00020\u0005¢\u0006\u0004\b:\u0010;J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bJ\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0014J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0014R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u001b\u0010(\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001b\u0010+\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!R\u0014\u0010/\u001a\u00020,8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u00103¨\u0006<"}, d2 = {"Lcom/tplink/iot/widget/plug/ElectricityPricesCircleView;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "c", "Lpf0/j;", "", "spec", "d", "", "config", "e", "canvas", "onDraw", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "a", "Ljava/util/List;", "mDataList", "", "b", "[Ljava/lang/Integer;", "mHours", "", "F", "innerRadius", "outerRadius", "textRadius", "Landroid/graphics/Paint;", "f", "Lpf0/f;", "getRedPaint", "()Landroid/graphics/Paint;", "redPaint", "g", "getBluePaint", "bluePaint", "i", "getGreenPaint", "greenPaint", "k", "getTextPaint", "textPaint", "", "o", "D", "degreeRadianRatio", "Landroid/graphics/RectF;", "p", "getRectF", "()Landroid/graphics/RectF;", "rectF", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ElectricityPricesCircleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> mDataList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Integer[] mHours;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float innerRadius;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float outerRadius;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float textRadius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f redPaint;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f bluePaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f greenPaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f textPaint;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final double degreeRadianRatio;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f rectF;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f63407q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ElectricityPricesCircleView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void c(Canvas canvas) {
        int length = this.mHours.length;
        for (int i11 = 0; i11 < length; i11++) {
            double d11 = 90 - (i11 * 30.0f);
            canvas.drawText(String.valueOf(this.mHours[i11].intValue()), (float) (((double) this.outerRadius) + (Math.cos(this.degreeRadianRatio * d11) * ((double) this.textRadius))), ((float) (((double) this.outerRadius) - (Math.sin(d11 * this.degreeRadianRatio) * ((double) this.textRadius)))) + (getTextPaint().getTextSize() / 3), getTextPaint());
        }
    }

    private final int d(int spec) {
        int mode = View.MeasureSpec.getMode(spec);
        int size = View.MeasureSpec.getSize(spec);
        if (mode == Integer.MIN_VALUE || mode != 1073741824) {
            return 0;
        }
        return size;
    }

    private final Paint getBluePaint() {
        return (Paint) this.bluePaint.getValue();
    }

    private final Paint getGreenPaint() {
        return (Paint) this.greenPaint.getValue();
    }

    private final RectF getRectF() {
        return (RectF) this.rectF.getValue();
    }

    private final Paint getRedPaint() {
        return (Paint) this.redPaint.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.textPaint.getValue();
    }

    public final void e(List<Integer> config) {
        kotlin.jvm.internal.j.h(config, "config");
        this.mDataList.clear();
        this.mDataList.addAll(config);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        int size = this.mDataList.size();
        int i11 = 0;
        while (i11 < size) {
            RectF rectF = getRectF();
            float f11 = (-90.0f) + (i11 * 15);
            float f12 = i11 == 23 ? 15.0f : 16.0f;
            int iIntValue = this.mDataList.get(i11).intValue();
            canvas.drawArc(rectF, f11, f12, false, iIntValue != 0 ? iIntValue != 1 ? getRedPaint() : getBluePaint() : getGreenPaint());
            i11++;
        }
        c(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int iD = d(i11);
        int iD2 = d(i12);
        if (iD <= iD2) {
            iD = iD2;
        }
        float f11 = 2;
        float f12 = iD / f11;
        this.outerRadius = f12;
        float f13 = 0.75f * f12;
        this.innerRadius = f13;
        this.textRadius = (f13 - ((f12 - f13) / f11)) - getTextPaint().getTextSize();
        setMeasuredDimension(iD, iD);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ElectricityPricesCircleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElectricityPricesCircleView(final Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63407q = new LinkedHashMap();
        this.mDataList = new ArrayList();
        Integer[] numArr = new Integer[12];
        for (int i12 = 0; i12 < 12; i12++) {
            numArr[i12] = Integer.valueOf(i12 * 2);
        }
        this.mHours = numArr;
        this.redPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.iot.widget.plug.ElectricityPricesCircleView$redPaint$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                Context context2 = context;
                ElectricityPricesCircleView electricityPricesCircleView = this;
                paint.setColor(ContextCompat.getColor(context2, R.color.color_on_peak));
                paint.setFlags(1);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(electricityPricesCircleView.outerRadius - electricityPricesCircleView.innerRadius);
                return paint;
            }
        });
        this.bluePaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.iot.widget.plug.ElectricityPricesCircleView$bluePaint$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                Context context2 = context;
                ElectricityPricesCircleView electricityPricesCircleView = this;
                paint.setColor(ContextCompat.getColor(context2, R.color.color_mid_peak));
                paint.setFlags(1);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(electricityPricesCircleView.outerRadius - electricityPricesCircleView.innerRadius);
                return paint;
            }
        });
        this.greenPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.iot.widget.plug.ElectricityPricesCircleView$greenPaint$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                Context context2 = context;
                ElectricityPricesCircleView electricityPricesCircleView = this;
                paint.setColor(ContextCompat.getColor(context2, R.color.color_off_peak));
                paint.setFlags(1);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(electricityPricesCircleView.outerRadius - electricityPricesCircleView.innerRadius);
                return paint;
            }
        });
        this.textPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.iot.widget.plug.ElectricityPricesCircleView$textPaint$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(context, R.color.color_7C7C7C));
                paint.setFlags(1);
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTextSize(a30.d.a(8, r1));
                return paint;
            }
        });
        this.degreeRadianRatio = 0.017453292519943295d;
        this.rectF = kotlin.b.b(new yf0.a<RectF>() { // from class: com.tplink.iot.widget.plug.ElectricityPricesCircleView$rectF$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RectF invoke() {
                return new RectF(this.this$0.outerRadius - this.this$0.innerRadius, this.this$0.outerRadius - this.this$0.innerRadius, this.this$0.innerRadius + this.this$0.outerRadius, this.this$0.innerRadius + this.this$0.outerRadius);
            }
        });
    }

    public /* synthetic */ ElectricityPricesCircleView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
