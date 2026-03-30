package com.tplink.iot.devices.switches.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.solver.widgets.Optimizer;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import bg0.e;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.ui.o;
import com.tplink.hellotp.util.a0;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.events.EventConstants;
import fg0.j;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: GroupOnOffView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0004B'\b\u0007\u0012\u0006\u0010i\u001a\u00020h\u0012\n\b\u0002\u0010k\u001a\u0004\u0018\u00010j\u0012\b\b\u0002\u0010l\u001a\u00020\u0002¢\u0006\u0004\bm\u0010nJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0014J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u001e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R+\u0010!\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010$\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R+\u0010*\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R+\u0010.\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R+\u00102\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R+\u00106\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\u001c\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R+\u0010:\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\u001c\u001a\u0004\b8\u0010'\"\u0004\b9\u0010)R+\u0010>\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\u001c\u001a\u0004\b<\u0010'\"\u0004\b=\u0010)R+\u0010B\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010\u001c\u001a\u0004\b@\u0010'\"\u0004\bA\u0010)R\u0017\u0010H\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010K\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010NR\u0014\u0010S\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010NR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082D¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010]\u001a\u00020X8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0014\u0010_\u001a\u00020X8\u0002X\u0082D¢\u0006\u0006\n\u0004\b^\u0010ZR\u0016\u0010a\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010ZR\u0016\u0010d\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0019¨\u0006o"}, d2 = {"Lcom/tplink/iot/devices/switches/widget/GroupOnOffView;", "Landroid/view/View;", "", "dp", "a", "b", "Lpf0/j;", "c", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "on", "off", "failed", "d", "Lcom/tplink/iot/devices/switches/widget/GroupOnOffView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setGroupOnOffSelectedListener", "I", "roundRadius", "<set-?>", "Lbg0/e;", "getMWidth", "()I", "setMWidth", "(I)V", "mWidth", "getMHeight", "setMHeight", "mHeight", "", "getButtonMargins", "()F", "setButtonMargins", "(F)V", "buttonMargins", "e", "getButtonWidth", "setButtonWidth", "buttonWidth", "f", "getButtonHeight", "setButtonHeight", "buttonHeight", "g", "getTextOnStartX", "setTextOnStartX", "textOnStartX", "i", "getTextOffStartX", "setTextOffStartX", "textOffStartX", "k", "getTextTopY", "setTextTopY", "textTopY", "o", "getTextBottomY", "setTextBottomY", "textBottomY", "Landroid/graphics/Rect;", "p", "Landroid/graphics/Rect;", "getTextOnRect", "()Landroid/graphics/Rect;", "textOnRect", "q", "getTextOffRect", "textOffRect", "Landroid/graphics/Paint;", "r", "Landroid/graphics/Paint;", "bgPaint", "s", "whiteButtonPaint", "v", "textPaint", "Landroid/graphics/RectF;", "w", "Landroid/graphics/RectF;", "buttonRect", "", "x", "Ljava/lang/String;", "STATE_ON", "y", "STATE_OFF", "z", "STATE_MID", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "lastState", "B", "Z", "inited", "H", "Lcom/tplink/iot/devices/switches/widget/GroupOnOffView$a;", "downY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupOnOffView extends View {
    static final /* synthetic */ j<Object>[] M = {m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "mWidth", "getMWidth()I", 0)), m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "mHeight", "getMHeight()I", 0)), m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "buttonMargins", "getButtonMargins()F", 0)), m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "buttonWidth", "getButtonWidth()F", 0)), m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "buttonHeight", "getButtonHeight()F", 0)), m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "textOnStartX", "getTextOnStartX()F", 0)), m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "textOffStartX", "getTextOffStartX()F", 0)), m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "textTopY", "getTextTopY()F", 0)), m.e(new MutablePropertyReference1Impl(GroupOnOffView.class, "textBottomY", "getTextBottomY()F", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private String lastState;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean inited;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private int downY;
    public Map<Integer, View> L;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int roundRadius;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e mWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e mHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final e buttonMargins;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e buttonWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final e buttonHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final e textOnStartX;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final e textOffStartX;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final e textTopY;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final e textBottomY;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Rect textOnRect;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Rect textOffRect;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Paint bgPaint;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Paint whiteButtonPaint;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Paint textPaint;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private RectF buttonRect;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final String STATE_ON;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final String STATE_OFF;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final String STATE_MID;

    /* JADX INFO: compiled from: GroupOnOffView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/devices/switches/widget/GroupOnOffView$a;", "", "Lpf0/j;", "uc", "", "on", "p4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void p4(boolean z11);

        void uc();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupOnOffView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final int a(int dp2) {
        return (int) ((dp2 / BR.maybeLater) * getMWidth());
    }

    private final int b(int dp2) {
        return (int) ((dp2 / Optimizer.OPTIMIZATION_STANDARD) * getMHeight());
    }

    private final void c() {
        String str = this.lastState;
        if (kotlin.jvm.internal.j.c(str, this.STATE_ON)) {
            this.buttonRect.top = getButtonMargins();
            RectF rectF = this.buttonRect;
            rectF.bottom = rectF.top + ((int) getButtonHeight());
            return;
        }
        if (kotlin.jvm.internal.j.c(str, this.STATE_OFF)) {
            this.buttonRect.bottom = getMHeight() - ((int) getButtonMargins());
            RectF rectF2 = this.buttonRect;
            rectF2.top = rectF2.bottom - ((int) getButtonHeight());
            return;
        }
        float f11 = 2;
        this.buttonRect.top = (getMHeight() / 2) - (getButtonHeight() / f11);
        this.buttonRect.bottom = (getMHeight() / 2) + (getButtonHeight() / f11);
    }

    private final float getButtonHeight() {
        return ((Number) this.buttonHeight.getValue(this, M[4])).floatValue();
    }

    private final float getButtonMargins() {
        return ((Number) this.buttonMargins.getValue(this, M[2])).floatValue();
    }

    private final float getButtonWidth() {
        return ((Number) this.buttonWidth.getValue(this, M[3])).floatValue();
    }

    private final int getMHeight() {
        return ((Number) this.mHeight.getValue(this, M[1])).intValue();
    }

    private final int getMWidth() {
        return ((Number) this.mWidth.getValue(this, M[0])).intValue();
    }

    private final float getTextBottomY() {
        return ((Number) this.textBottomY.getValue(this, M[8])).floatValue();
    }

    private final float getTextOffStartX() {
        return ((Number) this.textOffStartX.getValue(this, M[6])).floatValue();
    }

    private final float getTextOnStartX() {
        return ((Number) this.textOnStartX.getValue(this, M[5])).floatValue();
    }

    private final float getTextTopY() {
        return ((Number) this.textTopY.getValue(this, M[7])).floatValue();
    }

    private final void setButtonHeight(float f11) {
        this.buttonHeight.a(this, M[4], Float.valueOf(f11));
    }

    private final void setButtonMargins(float f11) {
        this.buttonMargins.a(this, M[2], Float.valueOf(f11));
    }

    private final void setButtonWidth(float f11) {
        this.buttonWidth.a(this, M[3], Float.valueOf(f11));
    }

    private final void setMHeight(int i11) {
        this.mHeight.a(this, M[1], Integer.valueOf(i11));
    }

    private final void setMWidth(int i11) {
        this.mWidth.a(this, M[0], Integer.valueOf(i11));
    }

    private final void setTextBottomY(float f11) {
        this.textBottomY.a(this, M[8], Float.valueOf(f11));
    }

    private final void setTextOffStartX(float f11) {
        this.textOffStartX.a(this, M[6], Float.valueOf(f11));
    }

    private final void setTextOnStartX(float f11) {
        this.textOnStartX.a(this, M[5], Float.valueOf(f11));
    }

    private final void setTextTopY(float f11) {
        this.textTopY.a(this, M[7], Float.valueOf(f11));
    }

    public final void d(boolean z11, boolean z12, boolean z13) {
        if (z11 && !z12 && !z13) {
            this.lastState = this.STATE_ON;
        } else if (z11 || !z12 || z13) {
            this.lastState = this.STATE_MID;
        } else {
            this.lastState = this.STATE_OFF;
        }
        if (this.inited) {
            c();
            invalidate();
        }
        setEnabled(z11 || z12 || z13);
    }

    public final Rect getTextOffRect() {
        return this.textOffRect;
    }

    public final Rect getTextOnRect() {
        return this.textOnRect;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        String string = getContext().getString(R.string.common_on);
        kotlin.jvm.internal.j.g(string, "context.getString(R.string.common_on)");
        this.textPaint.getTextBounds(string, 0, string.length(), this.textOnRect);
        float f11 = 2;
        setTextOnStartX((getMWidth() - this.textOnRect.width()) / f11);
        String string2 = getContext().getString(R.string.common_off);
        kotlin.jvm.internal.j.g(string2, "context.getString(R.string.common_off)");
        this.textPaint.getTextBounds(string2, 0, string2.length(), this.textOffRect);
        setTextOffStartX((getMWidth() - this.textOffRect.width()) / f11);
        if (kotlin.jvm.internal.j.c(this.STATE_ON, this.lastState)) {
            this.bgPaint.setColor(ContextCompat.getColor(getContext(), R.color.teal_200));
            float width = getWidth();
            float height = getHeight();
            int i11 = this.roundRadius;
            canvas.drawRoundRect(0.0f, 0.0f, width, height, i11, i11, this.bgPaint);
            RectF rectF = this.buttonRect;
            int i12 = this.roundRadius;
            canvas.drawRoundRect(rectF, i12, i12, this.whiteButtonPaint);
            this.textPaint.setColor(ContextCompat.getColor(getContext(), R.color.teal_200));
            canvas.drawText(string, getTextOnStartX(), getTextTopY(), this.textPaint);
            this.textPaint.setColor(ContextCompat.getColor(getContext(), R.color.white));
            canvas.drawText(string2, getTextOffStartX(), getTextBottomY(), this.textPaint);
            return;
        }
        if (!kotlin.jvm.internal.j.c(this.STATE_OFF, this.lastState)) {
            this.bgPaint.setColor(ContextCompat.getColor(getContext(), R.color.color_E6E6E6));
            float width2 = getWidth();
            float height2 = getHeight();
            int i13 = this.roundRadius;
            canvas.drawRoundRect(0.0f, 0.0f, width2, height2, i13, i13, this.bgPaint);
            RectF rectF2 = this.buttonRect;
            int i14 = this.roundRadius;
            canvas.drawRoundRect(rectF2, i14, i14, this.whiteButtonPaint);
            this.textPaint.setColor(ContextCompat.getColor(getContext(), R.color.color_B4B4B4));
            canvas.drawText(string, getTextOnStartX(), getTextTopY(), this.textPaint);
            canvas.drawText(string2, getTextOffStartX(), getTextBottomY(), this.textPaint);
            return;
        }
        this.bgPaint.setColor(ContextCompat.getColor(getContext(), R.color.color_A8A8A8));
        float width3 = getWidth();
        float height3 = getHeight();
        int i15 = this.roundRadius;
        canvas.drawRoundRect(0.0f, 0.0f, width3, height3, i15, i15, this.bgPaint);
        RectF rectF3 = this.buttonRect;
        int i16 = this.roundRadius;
        canvas.drawRoundRect(rectF3, i16, i16, this.whiteButtonPaint);
        this.textPaint.setColor(ContextCompat.getColor(getContext(), R.color.white));
        canvas.drawText(string, getTextOnStartX(), getTextTopY(), this.textPaint);
        this.textPaint.setColor(ContextCompat.getColor(getContext(), R.color.greyish_50));
        canvas.drawText(string2, getTextOffStartX(), getTextBottomY(), this.textPaint);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode == 1073741824) {
            setMWidth(size);
        } else {
            setMWidth(a0.e(BR.nightModeSetting));
            if (mode == Integer.MIN_VALUE) {
                setMWidth(Math.min(size, getMWidth()));
            }
        }
        if (mode2 == 1073741824) {
            setMHeight(size2);
        } else {
            setMHeight(a0.e(Optimizer.OPTIMIZATION_STANDARD));
            if (mode2 == Integer.MIN_VALUE) {
                setMHeight(Math.min(size2, getMHeight()));
            }
        }
        setMeasuredDimension(getMWidth(), getMHeight());
        setButtonMargins(a(8));
        float f11 = 2;
        setButtonWidth(getMWidth() - (getButtonMargins() * f11));
        setButtonHeight(b(106));
        setTextTopY(b(54));
        setTextBottomY(b(238));
        this.buttonRect.top = (getMHeight() / 2) - (getButtonHeight() / f11);
        this.buttonRect.left = getButtonMargins();
        this.buttonRect.right = getButtonWidth() + getButtonMargins();
        this.buttonRect.bottom = (getMHeight() / 2) + (getButtonHeight() / f11);
        this.inited = true;
        c();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.j.h(event, "event");
        if (!isEnabled()) {
            return super.onTouchEvent(event);
        }
        int action = event.getAction();
        if (action == 0) {
            if (event.getY() < getButtonMargins() || event.getY() > getHeight() - (getButtonMargins() * 2)) {
                return false;
            }
            a aVar = this.listener;
            if (aVar != null) {
                aVar.uc();
            }
            this.downY = (int) event.getY();
            if (event.getY() < this.buttonRect.top || event.getY() > this.buttonRect.bottom) {
                if (this.downY > getHeight() / 2) {
                    this.buttonRect.bottom = getHeight() - ((int) getButtonMargins());
                    RectF rectF = this.buttonRect;
                    rectF.top = rectF.bottom - ((int) getButtonHeight());
                    this.lastState = this.STATE_OFF;
                } else {
                    this.buttonRect.top = (int) getButtonMargins();
                    RectF rectF2 = this.buttonRect;
                    rectF2.bottom = rectF2.top + ((int) getButtonHeight());
                    this.lastState = this.STATE_ON;
                }
                invalidate();
            }
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float y11 = event.getY() - this.downY;
                this.downY = (int) event.getY();
                float f11 = this.buttonRect.top + y11;
                if (f11 <= getButtonMargins()) {
                    this.buttonRect.top = (int) getButtonMargins();
                    RectF rectF3 = this.buttonRect;
                    rectF3.bottom = rectF3.top + ((int) getButtonHeight());
                    this.lastState = this.STATE_ON;
                } else if (f11 >= (getHeight() - getButtonMargins()) - getButtonHeight()) {
                    this.buttonRect.bottom = getHeight() - ((int) getButtonMargins());
                    RectF rectF4 = this.buttonRect;
                    rectF4.top = rectF4.bottom - ((int) getButtonHeight());
                    this.lastState = this.STATE_OFF;
                } else {
                    RectF rectF5 = this.buttonRect;
                    float f12 = (int) f11;
                    rectF5.top = f12;
                    rectF5.bottom = f12 + ((int) getButtonHeight());
                    this.lastState = this.STATE_MID;
                }
                invalidate();
                return true;
            }
            if (action != 3) {
                return super.onTouchEvent(event);
            }
        }
        RectF rectF6 = this.buttonRect;
        if ((rectF6.top + rectF6.bottom) / 2 > getHeight() / 2) {
            this.buttonRect.bottom = getHeight() - ((int) getButtonMargins());
            RectF rectF7 = this.buttonRect;
            rectF7.top = rectF7.bottom - ((int) getButtonHeight());
            a aVar2 = this.listener;
            if (aVar2 != null) {
                aVar2.p4(false);
            }
            this.lastState = this.STATE_OFF;
        } else {
            this.buttonRect.top = (int) getButtonMargins();
            RectF rectF8 = this.buttonRect;
            rectF8.bottom = rectF8.top + ((int) getButtonHeight());
            a aVar3 = this.listener;
            if (aVar3 != null) {
                aVar3.p4(true);
            }
            this.lastState = this.STATE_ON;
        }
        invalidate();
        return false;
    }

    public final void setGroupOnOffSelectedListener(a listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.listener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupOnOffView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupOnOffView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.L = new LinkedHashMap();
        this.roundRadius = a0.e(20);
        bg0.a aVar = bg0.a.f1272a;
        this.mWidth = aVar.a();
        this.mHeight = aVar.a();
        this.buttonMargins = aVar.a();
        this.buttonWidth = aVar.a();
        this.buttonHeight = aVar.a();
        this.textOnStartX = aVar.a();
        this.textOffStartX = aVar.a();
        this.textTopY = aVar.a();
        this.textBottomY = aVar.a();
        this.textOnRect = new Rect();
        this.textOffRect = new Rect();
        Paint paint = new Paint();
        this.bgPaint = paint;
        Paint paint2 = new Paint();
        this.whiteButtonPaint = paint2;
        Paint paint3 = new Paint();
        this.textPaint = paint3;
        this.buttonRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.STATE_ON = EventConstants.Device.NAME_ON;
        this.STATE_OFF = EventConstants.Device.NAME_OFF;
        this.STATE_MID = "MID";
        this.lastState = "MID";
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(ContextCompat.getColor(context, R.color.white));
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setTextSize(a0.e(20));
        paint3.setTypeface(o.a(context, "Roboto/Roboto-Regular.ttf"));
        setEnabled(false);
    }

    public /* synthetic */ GroupOnOffView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
