package com.tplink.iot.robot.tab.banner.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import eg0.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CircleIndicator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0014R\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/tab/banner/indicator/CircleIndicator;", "Lcom/tplink/iot/robot/tab/banner/indicator/BaseIndicator;", "", "widthMeasureSpec", "heightMeasureSpec", "Lpf0/j;", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "e", "I", "mNormalRadius", "f", "mSelectedRadius", "g", "maxRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CircleIndicator extends BaseIndicator {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mNormalRadius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mSelectedRadius;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int maxRadius;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f48805i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleIndicator(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        super.onDraw(canvas);
        int iC = getConfig().c();
        if (iC <= 1) {
            return;
        }
        float fD = 0.0f;
        int i11 = 0;
        while (i11 < iC) {
            getMPaint().setColor(getConfig().a() == i11 ? getConfig().h() : getConfig().f());
            getMPaint().setStyle(getConfig().a() == i11 ? Paint.Style.STROKE : Paint.Style.FILL);
            int i12 = getConfig().a() == i11 ? getConfig().i() : getConfig().g();
            float f11 = getConfig().a() == i11 ? this.mSelectedRadius : this.mNormalRadius;
            canvas.drawCircle(fD + f11, this.maxRadius, f11, getMPaint());
            fD += i12 + getConfig().d();
            i11++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int iC = getConfig().c();
        if (iC <= 1) {
            return;
        }
        this.maxRadius = g.b(this.mSelectedRadius, this.mNormalRadius);
        int i13 = iC - 1;
        setMeasuredDimension((getConfig().d() * i13) + getConfig().i() + (getConfig().g() * i13), g.b(getConfig().g(), getConfig().i()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f48805i = new LinkedHashMap();
        this.mNormalRadius = getConfig().g() / 2;
        this.mSelectedRadius = getConfig().i() / 2;
    }

    public /* synthetic */ CircleIndicator(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
