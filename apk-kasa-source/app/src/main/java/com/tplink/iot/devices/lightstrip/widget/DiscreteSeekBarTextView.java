package com.tplink.iot.devices.lightstrip.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.SeekBar;
import androidx.annotation.ColorInt;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.m;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.w;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: DiscreteSeekBarTextView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001*B'\b\u0007\u0012\u0006\u0010N\u001a\u00020M\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010O\u0012\b\b\u0002\u0010Q\u001a\u00020\u0005¢\u0006\u0004\bR\u0010SJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0014J0\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0014J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0014J\"\u0010\u001a\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\fH\u0016J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\fH\u0007J\u000e\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001fJ\u001a\u0010!\u001a\u00020\u00032\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\"J\u000e\u0010$\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0002J\u000e\u0010'\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%J\u0010\u0010)\u001a\u00020\u00032\b\b\u0001\u0010(\u001a\u00020\u0005R\u0016\u0010,\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0016\u0010/\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0005008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020%048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0007088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00102R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010.R\u0016\u0010B\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010+R\u0016\u0010D\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010.R\u0018\u0010G\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u00020%*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010K¨\u0006T"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/DiscreteSeekBarTextView;", "Landroid/view/View;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Lpf0/j;", "b", "", "value", "", "c", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/widget/SeekBar;", "seekBar", NotificationCompat.CATEGORY_PROGRESS, "fromUser", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "adjustPadding", "setupWithSeekBar", "Lcom/tplink/iot/devices/lightstrip/widget/DiscreteSeekBarTextView$a;", "formatter", "setValueFormatter", "Lkotlin/Function1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSeekBarChangeListener", "", RetrieveActivityRequest.DATA_TYPE_TS, "setTextSize", "color", "setTextColor", "a", "I", "mTextColor", "mHighlightTextColor", "F", "mTextSize", "", "d", "Ljava/util/List;", "mDrawNumbers", "", "e", "[Ljava/lang/Float;", "mTextWidths", "", "f", "mDrawTexts", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "mTextPaint", "i", "mBaseline", "k", "mHighlightIdx", "o", "mGap", "p", "Lcom/tplink/iot/devices/lightstrip/widget/DiscreteSeekBarTextView$a;", "mValueFormatter", "q", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "mSeekBarListener", "(I)F", "sp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DiscreteSeekBarTextView extends View implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mTextColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mHighlightTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float mTextSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> mDrawNumbers;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Float[] mTextWidths;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<String> mDrawTexts;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Paint mTextPaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private float mBaseline;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mHighlightIdx;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float mGap;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private a mValueFormatter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private SeekBar.OnSeekBarChangeListener mSeekBarListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f40637r;

    /* JADX INFO: compiled from: DiscreteSeekBarTextView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/DiscreteSeekBarTextView$a;", "", "", NotificationCompat.CATEGORY_PROGRESS, "", "format", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        String format(int progress);
    }

    /* JADX INFO: compiled from: DiscreteSeekBarTextView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/lightstrip/widget/DiscreteSeekBarTextView$b", "Lcom/tplink/iot/devices/lightstrip/widget/DiscreteSeekBarTextView$a;", "", NotificationCompat.CATEGORY_PROGRESS, "", "format", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l<Integer, String> f40638a;

        /* JADX WARN: Multi-variable type inference failed */
        b(l<? super Integer, String> lVar) {
            this.f40638a = lVar;
        }

        @Override // com.tplink.iot.devices.lightstrip.widget.DiscreteSeekBarTextView.a
        public String format(int progress) {
            return this.f40638a.invoke(Integer.valueOf(progress));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscreteSeekBarTextView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void b() {
        this.mTextPaint.setTextSize(this.mTextSize);
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        this.mBaseline = (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f;
    }

    private final String c(int value) {
        String str;
        a aVar = this.mValueFormatter;
        return (aVar == null || (str = aVar.format(value)) == null) ? String.valueOf(value) : str;
    }

    private final float d(int i11) {
        return TypedValue.applyDimension(2, i11, getContext().getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(DiscreteSeekBarTextView this$0, SeekBar seekBar) {
        j.h(this$0, "this$0");
        j.h(seekBar, "$seekBar");
        this$0.mHighlightIdx = seekBar.getProgress();
        this$0.invalidate();
    }

    public static /* synthetic */ void setupWithSeekBar$default(DiscreteSeekBarTextView discreteSeekBarTextView, SeekBar seekBar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        discreteSeekBarTextView.setupWithSeekBar(seekBar, z11);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        float paddingTop = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2.0f;
        float paddingLeft = getPaddingLeft();
        int size = this.mDrawNumbers.size();
        int i11 = 0;
        while (i11 < size) {
            this.mTextPaint.setColor(i11 == this.mHighlightIdx ? this.mHighlightTextColor : this.mTextColor);
            canvas.drawText(this.mDrawTexts.get(i11), paddingLeft, this.mBaseline + paddingTop, this.mTextPaint);
            paddingLeft += this.mTextWidths[i11].floatValue() + this.mGap;
            i11++;
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        List<Integer> list = this.mDrawNumbers;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c(((Number) it.next()).intValue()));
        }
        this.mDrawTexts = arrayList;
        int size = this.mDrawNumbers.size();
        for (int i15 = 0; i15 < size; i15++) {
            this.mTextWidths[i15] = Float.valueOf(this.mTextPaint.measureText(this.mDrawTexts.get(i15)));
        }
        this.mGap = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - m.H(this.mTextWidths)) / Math.max(this.mDrawNumbers.size() - 1, 1);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        setMeasuredDimension(View.MeasureSpec.getSize(i11), View.resolveSize(((int) ((-fontMetrics.top) + fontMetrics.bottom + 16.0f)) + getPaddingTop() + getPaddingBottom(), i12));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        this.mHighlightIdx = i11;
        invalidate();
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.mSeekBarListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(seekBar, i11, z11);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.mSeekBarListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStartTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.mSeekBarListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(seekBar);
        }
    }

    public final void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener listener) {
        j.h(listener, "listener");
        this.mSeekBarListener = listener;
    }

    public final void setTextColor(@ColorInt int i11) {
        this.mTextPaint.setColor(i11);
        invalidate();
    }

    public final void setTextSize(float f11) {
        this.mTextSize = f11;
        b();
        requestLayout();
    }

    public final void setValueFormatter(a formatter) {
        j.h(formatter, "formatter");
        this.mValueFormatter = formatter;
        invalidate();
    }

    public final void setupWithSeekBar(SeekBar seekBar) {
        j.h(seekBar, "seekBar");
        setupWithSeekBar$default(this, seekBar, false, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscreteSeekBarTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    public final void setupWithSeekBar(final SeekBar seekBar, boolean z11) {
        j.h(seekBar, "seekBar");
        this.mDrawNumbers.clear();
        w.x(this.mDrawNumbers, new eg0.d(0, seekBar.getMax()));
        int size = this.mDrawNumbers.size();
        Float[] fArr = new Float[size];
        for (int i11 = 0; i11 < size; i11++) {
            fArr[i11] = Float.valueOf(0.0f);
        }
        this.mTextWidths = fArr;
        seekBar.setOnSeekBarChangeListener(this);
        if (this.mDrawNumbers.size() < 2 || !z11) {
            setPadding((seekBar.getPaddingLeft() + getPaddingLeft()) - 8, getPaddingTop(), (seekBar.getPaddingRight() + getPaddingRight()) - 8, getPaddingBottom());
        } else {
            setPadding((int) (seekBar.getPaddingLeft() - (this.mTextPaint.measureText(c(((Number) CollectionsKt___CollectionsKt.L(this.mDrawNumbers)).intValue())) / 2.0f)), getPaddingTop(), (int) (seekBar.getPaddingRight() - (this.mTextPaint.measureText(c(((Number) CollectionsKt___CollectionsKt.V(this.mDrawNumbers)).intValue())) / 2.0f)), getPaddingBottom());
        }
        invalidate();
        seekBar.post(new Runnable() { // from class: com.tplink.iot.devices.lightstrip.widget.a
            @Override // java.lang.Runnable
            public final void run() {
                DiscreteSeekBarTextView.e(this.f40671a, seekBar);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscreteSeekBarTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f40637r = new LinkedHashMap();
        this.mTextColor = -12303292;
        this.mHighlightTextColor = ViewCompat.MEASURED_STATE_MASK;
        this.mTextSize = d(16);
        List<Integer> listN = r.n(0, 1, 2);
        this.mDrawNumbers = listN;
        int size = listN.size();
        Float[] fArr = new Float[size];
        for (int i12 = 0; i12 < size; i12++) {
            fArr[i12] = Float.valueOf(0.0f);
        }
        this.mTextWidths = fArr;
        List<Integer> list = this.mDrawNumbers;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c(((Number) it.next()).intValue()));
        }
        this.mDrawTexts = arrayList;
        Paint paint = new Paint(1);
        paint.setFakeBoldText(true);
        this.mTextPaint = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.DiscreteSeekBarTextView);
        this.mTextColor = typedArrayObtainStyledAttributes.getColor(1, this.mTextColor);
        this.mHighlightTextColor = typedArrayObtainStyledAttributes.getColor(0, this.mHighlightTextColor);
        this.mTextSize = typedArrayObtainStyledAttributes.getDimension(2, this.mTextSize);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(this.mTextColor);
        b();
    }

    public final void setValueFormatter(l<? super Integer, String> formatter) {
        j.h(formatter, "formatter");
        this.mValueFormatter = new b(formatter);
        invalidate();
    }

    public /* synthetic */ DiscreteSeekBarTextView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
