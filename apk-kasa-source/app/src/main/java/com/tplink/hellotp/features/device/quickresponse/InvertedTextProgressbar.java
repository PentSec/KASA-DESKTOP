package com.tplink.hellotp.features.device.quickresponse;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.util.a0;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import u7.h;
import u7.r;

/* JADX INFO: compiled from: InvertedTextProgressbar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\"\u0018\u0000 V2\u00020\u0001:\u0003\u0018\u0019WB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\bR\u0010SB'\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010T\u001a\u00020\u0006¢\u0006\u0004\bR\u0010UJ*\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J \u0010\u0018\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J(\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0014J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J\u000e\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0006J\u0010\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 J\u0010\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010 J\u0006\u0010&\u001a\u00020%J\u000e\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020%J\u0010\u0010+\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010)R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020,0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00103R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00105R\u0016\u00108\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00107R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00109R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00107R\u0016\u0010=\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00107R\u0014\u0010@\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010D\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010?R\u0014\u0010F\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010?R\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR(\u0010M\u001a\u0004\u0018\u00010,2\b\u0010M\u001a\u0004\u0018\u00010,8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006X"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar;", "Landroid/widget/ImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lpf0/j;", "e", "widthMeasureSpec", "heightMeasureSpec", "d", "lineWidth", "", "f", "Landroid/graphics/Canvas;", "canvas", "", "isNormal", "c", MotorDirection.LEFT, "rectBtnSize", "a", "b", "onMeasure", "onDraw", "mDurationMs", "setDurationMs", "size", "setTextSize", "Landroid/graphics/Paint;", "mTextPaint", "setTextPaint", "mTextInvertedPaint", "setTextInvertedPaint", "Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar$State;", "getState", DefaultStatesBean.KEY_STATE, "setState", "Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar$a;", "callback", "setCallback", "", "Ljava/lang/String;", "mText", "", "Ljava/util/List;", "multiLinesText", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "mRect", "Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar$State;", "", "J", "mStartTime", "I", "g", "endTime", "i", "completeTime", "k", "F", "mTextMarginStart", "o", "mTextMarginEnd", "p", "mTextMarginTop", "q", "mTextMarginBottom", "r", "Landroid/graphics/Paint;", "s", "v", "Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar$a;", "mCallback", "text", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "x", "State", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class InvertedTextProgressbar extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<String> multiLinesText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Rect mRect;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private State state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long mStartTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mDurationMs;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long endTime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long completeTime;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final float mTextMarginStart;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final float mTextMarginEnd;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final float mTextMarginTop;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final float mTextMarginBottom;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Paint mTextPaint;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Paint mTextInvertedPaint;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f15437w;

    /* JADX INFO: compiled from: InvertedTextProgressbar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar$State;", "", "(Ljava/lang/String;I)V", "Normal", "Start", "Playing", "Stop", "Complete", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum State {
        Normal,
        Start,
        Playing,
        Stop,
        Complete
    }

    /* JADX INFO: compiled from: InvertedTextProgressbar.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar$a;", "", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: InvertedTextProgressbar.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15438a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.Start.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.Playing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.Stop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[State.Complete.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f15438a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InvertedTextProgressbar(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void a(Canvas canvas, float f11, float f12) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        float f13 = f12 / 2;
        path.moveTo(f11, (getHeight() / 2) - f13);
        path.lineTo(f11, (getHeight() / 2) + f13);
        path.lineTo(f12 + f11, getHeight() / 2.0f);
        path.lineTo(f11, (getHeight() / 2) - f13);
        path.close();
        Paint paint = this.mTextPaint;
        j.e(paint);
        canvas.drawPath(path, paint);
    }

    private final void b(Canvas canvas, boolean z11, float f11, float f12) {
        float f13 = f12 / 2;
        float height = (getHeight() / 2) - f13;
        float f14 = f11 + f12;
        float height2 = (getHeight() / 2) + f13;
        Paint paint = z11 ? this.mTextPaint : this.mTextInvertedPaint;
        j.e(paint);
        canvas.drawRect(f11, height, f14, height2, paint);
    }

    private final void c(Canvas canvas, boolean z11) {
        if (!this.multiLinesText.isEmpty()) {
            Paint paint = this.mTextPaint;
            j.e(paint);
            float fDescent = paint.descent();
            Paint paint2 = this.mTextPaint;
            j.e(paint2);
            float fAscent = fDescent - paint2.ascent();
            float height = (getHeight() - (this.multiLinesText.size() * fAscent)) / 2;
            int size = this.multiLinesText.size();
            for (int i11 = 0; i11 < size; i11++) {
                String str = this.multiLinesText.get(i11);
                float f11 = this.mTextMarginStart;
                Paint paint3 = this.mTextPaint;
                j.e(paint3);
                float fAscent2 = ((i11 * fAscent) + height) - paint3.ascent();
                Paint paint4 = z11 ? this.mTextPaint : this.mTextInvertedPaint;
                j.e(paint4);
                canvas.drawText(str, f11, fAscent2, paint4);
            }
        }
    }

    private final int d(int widthMeasureSpec, int heightMeasureSpec) {
        return View.MeasureSpec.getMode(heightMeasureSpec) != 0 ? View.MeasureSpec.getSize(heightMeasureSpec) : (int) f(View.MeasureSpec.getSize(widthMeasureSpec));
    }

    private final void e(Context context, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.InvertedTextProgressbar, i11, i12);
        j.g(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
        Paint paint = new Paint();
        this.mTextPaint = paint;
        j.e(paint);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(r.InvertedTextProgressbar_text_color, -16776961));
        Paint paint2 = this.mTextPaint;
        j.e(paint2);
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = this.mTextPaint;
        j.e(paint3);
        paint3.setTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(r.InvertedTextProgressbar_text_size, (int) a0.a(14.0f, getContext())));
        Paint paint4 = this.mTextPaint;
        j.e(paint4);
        paint4.setTypeface(Typeface.defaultFromStyle(typedArrayObtainStyledAttributes.getInteger(r.InvertedTextProgressbar_text_typeface, Typeface.defaultFromStyle(0).getStyle())));
        Paint paint5 = this.mTextPaint;
        j.e(paint5);
        paint5.setTextAlign(Paint.Align.CENTER);
        Paint paint6 = this.mTextPaint;
        j.e(paint6);
        paint6.setLinearText(true);
        Paint paint7 = this.mTextPaint;
        j.e(paint7);
        paint7.setAntiAlias(true);
        Paint paint8 = this.mTextPaint;
        j.e(paint8);
        paint8.setTextAlign(Paint.Align.LEFT);
        Paint paint9 = new Paint(this.mTextPaint);
        this.mTextInvertedPaint = paint9;
        j.e(paint9);
        paint9.setColor(typedArrayObtainStyledAttributes.getColor(r.InvertedTextProgressbar_text_inverted_color, -1));
        Paint paint10 = this.mTextInvertedPaint;
        j.e(paint10);
        paint10.setTextAlign(Paint.Align.LEFT);
        String string = typedArrayObtainStyledAttributes.getString(r.InvertedTextProgressbar_text_str);
        this.mText = string;
        if (string == null) {
            this.mText = "Loading...";
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final float f(int lineWidth) {
        this.multiLinesText.clear();
        float f11 = lineWidth - (this.mTextMarginStart + this.mTextMarginEnd);
        String str = this.mText;
        j.e(str);
        String[] strArr = (String[]) new Regex(SSLClient.WHITE_SPACE).split(str, 0).toArray(new String[0]);
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArr) {
            Paint paint = this.mTextPaint;
            j.e(paint);
            if (paint.measureText(sb2.toString() + str2) < f11) {
                sb2.append(str2);
                sb2.append(SSLClient.WHITE_SPACE);
            } else {
                List<String> list = this.multiLinesText;
                String string = sb2.toString();
                j.g(string, "sb.toString()");
                int length = string.length() - 1;
                int i11 = 0;
                boolean z11 = false;
                while (i11 <= length) {
                    boolean z12 = j.j(string.charAt(!z11 ? i11 : length), 32) <= 0;
                    if (z11) {
                        if (!z12) {
                            break;
                        }
                        length--;
                    } else if (z12) {
                        i11++;
                    } else {
                        z11 = true;
                    }
                }
                list.add(string.subSequence(i11, length + 1).toString());
                sb2 = new StringBuilder(str2);
                sb2.append(SSLClient.WHITE_SPACE);
                j.g(sb2, "StringBuilder(word).append(\" \")");
            }
        }
        if (sb2.length() > 0) {
            List<String> list2 = this.multiLinesText;
            String string2 = sb2.toString();
            j.g(string2, "sb.toString()");
            int length2 = string2.length() - 1;
            int i12 = 0;
            boolean z13 = false;
            while (i12 <= length2) {
                boolean z14 = j.j(string2.charAt(!z13 ? i12 : length2), 32) <= 0;
                if (z13) {
                    if (!z14) {
                        break;
                    }
                    length2--;
                } else if (z14) {
                    i12++;
                } else {
                    z13 = true;
                }
            }
            list2.add(string2.subSequence(i12, length2 + 1).toString());
        }
        if (this.multiLinesText.isEmpty()) {
            return 0.0f;
        }
        Paint paint2 = this.mTextPaint;
        j.e(paint2);
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        return Math.max((this.multiLinesText.size() * (fontMetrics.descent - fontMetrics.ascent)) + this.mTextMarginTop + this.mTextMarginBottom, a0.a(32.0f, getContext()));
    }

    public final State getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: getText, reason: from getter */
    public final String getMText() {
        return this.mText;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        canvas.getClipBounds(this.mRect);
        c(canvas, true);
        float fA = a0.a(17.0f, getContext());
        float fA2 = a0.a(12.0f, getContext());
        int i11 = c.f15438a[this.state.ordinal()];
        if (i11 == 1) {
            a(canvas, fA, fA2);
            Rect rect = this.mRect;
            rect.right = rect.left;
            canvas.clipRect(rect);
        } else if (i11 == 2) {
            Rect rect2 = this.mRect;
            rect2.right = rect2.left;
            canvas.clipRect(rect2);
        } else if (i11 == 3) {
            b(canvas, true, fA, fA2);
            if (this.mStartTime == -1) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                this.mStartTime = jUptimeMillis;
                this.endTime = jUptimeMillis + ((long) this.mDurationMs);
            }
            if (SystemClock.uptimeMillis() < this.endTime) {
                int iB = ag0.c.b(this.mRect.width() * ((r8 - this.mStartTime) / (this.mDurationMs * 1.0f)));
                Rect rect3 = this.mRect;
                rect3.right = rect3.left + iB;
                canvas.clipRect(rect3);
            } else {
                this.state = State.Complete;
                this.completeTime = -1L;
                invalidate();
            }
            c(canvas, false);
            b(canvas, false, fA, fA2);
        } else if (i11 == 4) {
            Rect rect4 = this.mRect;
            rect4.right = rect4.left + 0;
            canvas.clipRect(rect4);
            c(canvas, false);
        }
        super.onDraw(canvas);
        if (this.state == State.Complete) {
            if (this.completeTime == -1) {
                this.completeTime = SystemClock.uptimeMillis();
            }
            Drawable drawable = ContextCompat.getDrawable(getContext(), h.ic_quick_response_complete);
            j.e(drawable);
            drawable.setBounds((getWidth() / 2) - (drawable.getIntrinsicWidth() / 2), (getHeight() / 2) - (drawable.getIntrinsicHeight() / 2), (getWidth() / 2) + (drawable.getIntrinsicWidth() / 2), (getHeight() / 2) + (drawable.getIntrinsicHeight() / 2));
            drawable.draw(canvas);
            if (SystemClock.uptimeMillis() < ((long) 200) + this.completeTime) {
                invalidate();
            } else {
                a aVar = this.mCallback;
                if (aVar != null) {
                    j.e(aVar);
                    aVar.a();
                }
            }
        } else {
            c(canvas, false);
        }
        if (this.state == State.Playing) {
            b(canvas, false, fA, fA2);
            invalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(View.MeasureSpec.getSize(i11), d(i11, i12));
    }

    public final void setCallback(a aVar) {
        this.mCallback = aVar;
    }

    public final void setDurationMs(int i11) {
        this.mDurationMs = i11;
    }

    public final void setState(State state) {
        j.h(state, "state");
        this.state = state;
        if (c.f15438a[state.ordinal()] == 3) {
            this.mStartTime = -1L;
        }
        invalidate();
    }

    public final void setText(String str) {
        this.mText = str;
        invalidate();
    }

    public final void setTextInvertedPaint(Paint paint) {
        this.mTextInvertedPaint = paint;
    }

    public final void setTextPaint(Paint paint) {
        this.mTextPaint = paint;
    }

    public final void setTextSize(int i11) {
        Paint paint = this.mTextPaint;
        if (paint == null || this.mTextInvertedPaint == null) {
            return;
        }
        j.e(paint);
        float f11 = i11;
        paint.setTextSize(f11);
        Paint paint2 = this.mTextInvertedPaint;
        j.e(paint2);
        paint2.setTextSize(f11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InvertedTextProgressbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvertedTextProgressbar(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        j.h(context, "context");
        this.f15437w = new LinkedHashMap();
        this.mText = "";
        this.multiLinesText = new ArrayList();
        this.mRect = new Rect();
        this.state = State.Normal;
        this.mTextMarginStart = a0.a(45.0f, getContext());
        this.mTextMarginEnd = a0.a(9.0f, getContext());
        this.mTextMarginTop = a0.a(5.0f, getContext());
        this.mTextMarginBottom = a0.a(5.0f, getContext());
        e(context, attributeSet, i11, i12);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InvertedTextProgressbar(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
        j.h(context, "context");
    }

    public /* synthetic */ InvertedTextProgressbar(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
