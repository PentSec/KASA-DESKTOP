package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class CircleTimePickerView extends View {
    private boolean A;
    private boolean B;
    private Paint H;
    private Paint I;
    private Paint L;
    private Paint M;
    private float M1;
    private Paint P;
    private Paint Q;
    private float V1;
    private boolean V2;
    private Paint W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f21993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21994b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private a f21995b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private int f21996b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f21999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f22000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22001g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RectF f22002i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f22003i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private Bitmap f22004i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f22005k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float[] f22006o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float[] f22007p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Context f22008p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f22009p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private Bitmap f22010p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f22011p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int[] f22012q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int[] f22013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Rect f22014s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22015v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final int[] f22016v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private Bitmap f22017v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22018w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f22019x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f22020x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private Bitmap f22021x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22022y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private float f22023y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f22024y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f22025z;

    public interface a {
        void J6(int i11, int i12, int i13);

        void e0(int i11);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f22027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f22028c;

        public b(int i11, int i12, int i13) {
            this.f22027b = i11;
            this.f22028c = i12;
            this.f22026a = i13;
        }
    }

    public CircleTimePickerView(Context context) {
        this(context, null);
    }

    private void A(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.Circle_Time_Picker, i11, 0);
        this.f22003i1 = typedArrayObtainStyledAttributes.getColor(r.Circle_Time_Picker_Clock_BackGround, getResources().getColor(u7.f.white));
        this.f22009p1 = typedArrayObtainStyledAttributes.getColor(r.Circle_Time_Picker_Ring_BackGround, getResources().getColor(u7.f.white_smoke));
        this.f22019x = typedArrayObtainStyledAttributes.getBoolean(r.Circle_Time_Picker_DragAble, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void B() {
        Paint paint = new Paint();
        this.H = paint;
        paint.setAntiAlias(true);
        this.H.setColor(this.f22003i1);
        Paint paint2 = new Paint();
        this.I = paint2;
        paint2.setAntiAlias(true);
        this.I.setColor(this.f22009p1);
        this.I.setStyle(Paint.Style.STROKE);
        this.I.setStrokeWidth(this.f22001g * 2);
        this.I.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint();
        this.L = paint3;
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.L.setAntiAlias(true);
        this.L.setColor(getResources().getColor(u7.f.white_smoke));
        this.f22002i = new RectF();
        Paint paint4 = new Paint();
        this.M = paint4;
        paint4.setAntiAlias(true);
        this.M.setColor(getResources().getColor(u7.f.grey_athens));
        Paint paint5 = new Paint();
        this.P = paint5;
        paint5.setAntiAlias(true);
        this.P.setTextSize(O(14));
        Paint paint6 = this.P;
        Resources resources = getResources();
        int i11 = u7.f.grey;
        paint6.setColor(resources.getColor(i11));
        this.P.setTypeface(Typeface.createFromAsset(getResources().getAssets(), "Roboto/Roboto-Bold.ttf"));
        Paint paint7 = new Paint();
        this.Q = paint7;
        paint7.setAntiAlias(true);
        this.Q.setTextSize(O(10));
        this.Q.setColor(getResources().getColor(i11));
        this.Q.setTypeface(Typeface.createFromAsset(getResources().getAssets(), "Roboto/Roboto-Medium.ttf"));
        Paint paint8 = new Paint(1);
        this.W = paint8;
        paint8.setAntiAlias(true);
    }

    private void C() {
        this.f22015v = -1;
        this.f22018w = 0;
        this.f22004i2 = x(u7.h.ic_star);
        this.f22010p2 = x(u7.h.ic_sun);
        this.f22017v2 = x(u7.h.ic_moon);
        this.f22021x2 = x(u7.h.ic_clock_pointer);
    }

    private void D(float f11, float f12, int i11) {
        for (int i12 = this.f22018w - 1; i12 >= i11; i12--) {
            float[] fArr = this.f22006o;
            int i13 = i12 + 1;
            fArr[i13] = fArr[i12];
            float[] fArr2 = this.f22007p;
            fArr2[i13] = fArr2[i12];
            int[] iArr = this.f22012q;
            iArr[i13] = iArr[i12];
        }
        this.f22006o[i11] = f11;
        this.f22007p[i11] = f12;
        for (int i14 = 0; i14 < 4; i14++) {
            int[] iArr2 = this.f22013r;
            if (iArr2[i14] == 0) {
                this.f22012q[i11] = i14;
                iArr2[i14] = 1;
                return;
            }
        }
    }

    private boolean E(float f11, float f12, float f13) {
        return ((f11 <= 180.0f || f12 > 180.0f) && f11 < f12) ? f13 > f11 && f13 < f12 : f13 < f12 || f13 > f11;
    }

    private boolean F(float f11, float f12) {
        if (Math.abs((Math.hypot(Math.abs(f11) - this.f21994b, Math.abs(f12) - this.f21997c) - ((double) this.f21998d)) - ((double) this.f22001g)) > this.f22001g) {
            return false;
        }
        double degrees = Math.toDegrees(Math.atan2(this.f21994b - f11, f12 - this.f21997c)) + 180.0d;
        int i11 = this.f22015v;
        if (i11 >= 0 && i11 < this.f22018w && H(i11, degrees)) {
            this.f21996b2 = 2;
            this.f22020x1 = true;
            return true;
        }
        for (int i12 = 0; i12 < this.f22018w; i12++) {
            if (i12 != this.f22015v && H(i12, degrees)) {
                this.f21996b2 = 2;
                this.f22024y2 = this.f22015v == -1;
                this.V2 = true;
                this.f22015v = i12;
                e(f11, f12);
                this.f22020x1 = true;
                return true;
            }
        }
        return false;
    }

    private boolean G(float f11, float f12, float f13, float f14) {
        return (f11 == f13 && f12 == f14) ? false : true;
    }

    private boolean H(int i11, double d11) {
        if (i11 >= this.f22018w) {
            return false;
        }
        float f11 = this.f22006o[i11];
        float f12 = this.f22007p[i11];
        if (f11 == f12) {
            return true;
        }
        if (f12 <= f11 || d11 <= f11 || d11 >= f12) {
            return f12 < f11 && (d11 <= ((double) f12) || d11 >= ((double) f11));
        }
        return true;
    }

    private boolean I(float f11, float f12) {
        double dHypot = Math.hypot(f11 - this.f21994b, f12 - this.f21997c);
        int i11 = this.f21998d;
        return dHypot >= ((double) i11) && dHypot <= ((double) (i11 + (this.f22001g * 2)));
    }

    private boolean J(float f11, float f12, int i11) {
        return Math.hypot(((double) f11) - (((double) this.f21994b) + (((double) (this.f21998d + this.f22001g)) * Math.sin(Math.toRadians((double) this.f22007p[i11])))), ((double) f12) - (((double) this.f21997c) - (((double) (this.f21998d + this.f22001g)) * Math.cos(Math.toRadians((double) this.f22007p[i11]))))) <= ((double) this.f22001g);
    }

    private boolean K(float f11, float f12, int i11) {
        return Math.hypot(((double) f11) - (((double) this.f21994b) + (((double) (this.f21998d + this.f22001g)) * Math.sin(Math.toRadians((double) this.f22006o[i11])))), ((double) f12) - (((double) this.f21997c) - (((double) (this.f21998d + this.f22001g)) * Math.cos(Math.toRadians((double) this.f22006o[i11]))))) <= ((double) this.f22001g);
    }

    private float L(int i11) {
        if (i11 >= 1440) {
            i11 -= 1440;
        }
        return i11 / 4.0f;
    }

    private float M(float f11) {
        return (f11 / 95.0f) * this.f21998d;
    }

    private float N(float f11, int i11) {
        return (f11 / i11) * this.f22001g * 2.0f;
    }

    private float O(int i11) {
        return (this.f21998d / i(95.0f)) * S(i11);
    }

    private void T(float f11, float f12, boolean z11) {
        float degrees = (float) Math.toDegrees(Math.atan2(f11 - this.f21994b, this.f21997c - f12));
        if (degrees < 0.0f) {
            degrees += 360.0f;
        }
        float f13 = degrees - this.V1;
        float[] fArr = this.f22006o;
        int i11 = this.f22015v;
        float fD = d(fArr[i11], this.f22007p[i11], true);
        if (z11) {
            float[] fArr2 = this.f22006o;
            int i12 = this.f22015v;
            fArr2[i12] = ((fArr2[i12] + f13) + 360.0f) % 360.0f;
            float f14 = this.V1;
            if ((f14 <= 270.0f || degrees > 90.0f) && (f13 <= 0.0f || (f14 < 90.0f && degrees > 270.0f))) {
                if (fD + ((360.0f - f13) % 360.0f) >= 360.0f) {
                    fArr2[i12] = this.f22007p[i12];
                }
                int i13 = this.f22018w;
                if (i13 > 1) {
                    float[] fArr3 = this.f22007p;
                    float f15 = fArr3[((i12 - 1) + i13) % i13];
                    if (E(fArr2[i12], fArr3[i12], f15)) {
                        this.f22006o[this.f22015v] = f15;
                    }
                }
            } else {
                if (fD - ((f13 + 360.0f) % 360.0f) <= 15.0f) {
                    fArr2[i12] = ((this.f22007p[i12] - 15.0f) + 360.0f) % 360.0f;
                }
                int i14 = this.f22018w;
                if (i14 > 1) {
                    float f16 = fArr2[(i12 + 1) % i14];
                    if (E(fArr2[i12], this.f22007p[i12], f16)) {
                        float[] fArr4 = this.f22007p;
                        int i15 = this.f22015v;
                        fArr4[i15] = f16;
                        this.f22006o[i15] = ((f16 - 15.0f) + 360.0f) % 360.0f;
                    }
                }
            }
        } else {
            float[] fArr5 = this.f22007p;
            int i16 = this.f22015v;
            fArr5[i16] = ((fArr5[i16] + f13) + 360.0f) % 360.0f;
            float f17 = this.V1;
            if ((f17 > 270.0f && degrees <= 90.0f) || (f13 > 0.0f && (f17 >= 90.0f || degrees <= 270.0f))) {
                if (fD + ((f13 + 360.0f) % 360.0f) >= 360.0f) {
                    fArr5[i16] = this.f22006o[i16];
                }
                float[] fArr6 = this.f22006o;
                float f18 = fArr6[i16];
                float f19 = fArr5[i16];
                int i17 = this.f22018w;
                if (E(f18, f19, fArr6[((i16 + 1) + i17) % i17])) {
                    float[] fArr7 = this.f22007p;
                    int i18 = this.f22015v;
                    float[] fArr8 = this.f22006o;
                    int i19 = this.f22018w;
                    fArr7[i18] = fArr8[((i18 + 1) + i19) % i19];
                }
            } else if (fD + f13 <= 15.0f) {
                fArr5[i16] = (this.f22006o[i16] + 15.0f) % 360.0f;
            }
        }
        this.V1 = degrees;
    }

    private boolean a(float f11, float f12, int i11) {
        float fD = d(f11, f12, false);
        if (fD >= 90.0f) {
            D(f11, (90.0f + f11) % 360.0f, i11);
            this.f22018w++;
            return true;
        }
        if (fD < 15.0f) {
            return false;
        }
        D(f11, f12, i11);
        this.f22018w++;
        return true;
    }

    private int c(float f11) {
        return ((int) (((double) f11) / 1.25d)) * 5;
    }

    private float d(float f11, float f12, boolean z11) {
        return f11 == f12 ? z11 ? 360.0f : 0.0f : (f11 <= 180.0f || f12 >= f11) ? f11 > f12 ? 360.0f - (f11 - f12) : f12 - f11 : Math.abs(360.0f - f11) + f12;
    }

    private void e(float f11, float f12) {
        int i11 = this.f22015v;
        if (i11 >= 0 && i11 < this.f22018w) {
            if (K(f11, f12, i11)) {
                this.f21996b2 = 0;
                return;
            } else if (J(f11, f12, this.f22015v)) {
                this.f21996b2 = 1;
                return;
            }
        }
        F(f11, f12);
        if (this.f21996b2 < 0 && I(f11, f12)) {
            if (this.B) {
                this.f21996b2 = -1;
            } else {
                this.f22015v = -1;
                this.f21996b2 = -2;
            }
        }
    }

    private double g(Date date) {
        return (((double) ((date.getHours() * 60) + date.getMinutes())) / 1440.0d) * 360.0d;
    }

    private boolean get24HourMode() {
        return DateFormat.is24HourFormat(getContext());
    }

    private int getAvailableColor() {
        boolean z11;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = 0;
            while (true) {
                if (i12 >= this.f22018w) {
                    z11 = false;
                    break;
                }
                if (this.f22016v1[i11] == this.f22012q[i12]) {
                    z11 = true;
                    break;
                }
                i12++;
            }
            if (!z11) {
                return this.f22016v1[i11];
            }
        }
        return this.f22016v1[0];
    }

    private int i(float f11) {
        return (int) ((f11 * this.f22008p0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void j(Canvas canvas) {
        double dG = g(new Date());
        this.M.setColor(getResources().getColor(u7.f.white_smoke));
        canvas.save();
        canvas.rotate(((float) dG) + 180.0f, this.f21994b, this.f21997c);
        int iM = (int) (M(73.0f) + 0.5f);
        int iM2 = (int) (M(4.0f) + 0.5f);
        int iM3 = (int) (M(82.0f) + 0.5f);
        int i11 = this.f21994b;
        int i12 = iM2 / 2;
        int i13 = this.f21997c;
        int i14 = this.f21998d;
        canvas.drawBitmap(this.f22021x2, (Rect) null, new Rect(i11 - i12, (i13 - i14) + iM3, i11 + i12, (i13 - i14) + iM3 + iM), this.M);
        canvas.restore();
    }

    private void k(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(u7.f.white_smoke));
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(this.f21994b, this.f21997c, M(5.0f), paint);
        j(canvas);
    }

    private void l(Canvas canvas) {
        this.H.setShadowLayer(M(4.0f), 0.0f, 0.0f, -2105377);
        canvas.drawCircle(this.f21994b, this.f21997c, this.f21998d, this.H);
    }

    private void m(Canvas canvas) {
        this.I.setColor(this.f22009p1);
        this.I.setStrokeWidth(this.f22001g * 2);
        canvas.drawArc(this.f22002i, 0.0f, 360.0f, false, this.I);
    }

    private void n(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStrokeWidth(M(1.0f));
        for (int i11 = 1; i11 <= 48; i11++) {
            canvas.rotate(7.5f, this.f21994b, this.f21997c);
            if (i11 % 2 == 0) {
                paint.setColor(getResources().getColor(u7.f.clock_not_main_scale_color));
                if (i11 % 12 == 0) {
                    paint.setColor(getResources().getColor(u7.f.gray_dark));
                }
                canvas.drawLine(this.f21994b, (this.f21997c - this.f21998d) + M(2.0f), this.f21994b, (this.f21997c - this.f21998d) + M(8.0f), paint);
            } else {
                paint.setColor(getResources().getColor(u7.f.clock_not_main_scale_color));
                canvas.drawLine(this.f21994b, (this.f21997c - this.f21998d) + M(2.0f), this.f21994b, (this.f21997c - this.f21998d) + M(6.0f), paint);
            }
        }
    }

    private void o(Canvas canvas) {
        int iHeight;
        int iWidth;
        int i11 = 12;
        this.P.setTextSize(O(12));
        this.Q.setTextSize(O(8));
        float fM = M(12.0f);
        String[] strArr = get24HourMode() ? this.f21999e : this.f22000f;
        int i12 = 0;
        while (i12 < i11) {
            String str = strArr[i12];
            float f11 = i12 * 30;
            Paint paint = i12 % 3 == 0 ? this.P : this.Q;
            paint.getTextBounds(str, 0, str.length(), this.f22014s);
            double d11 = f11;
            double dSin = ((double) this.f21994b) + (((double) (this.f21998d - fM)) * Math.sin(Math.toRadians(d11)));
            String[] strArr2 = strArr;
            double dCos = ((double) this.f21997c) - (((double) (this.f21998d - fM)) * Math.cos(Math.toRadians(d11)));
            if (i12 == 0) {
                dSin -= (double) (this.f22014s.width() / 2);
                iHeight = this.f22014s.height();
            } else if (i12 < 3) {
                dSin -= (double) this.f22014s.width();
                iHeight = this.f22014s.height();
            } else if (i12 == 3) {
                dSin -= (double) this.f22014s.width();
                iHeight = this.f22014s.height() / 2;
            } else {
                if (i12 < 6) {
                    iWidth = this.f22014s.width();
                } else if (i12 == 6) {
                    iWidth = this.f22014s.width() / 2;
                } else if (i12 == 9) {
                    iHeight = this.f22014s.height() / 2;
                } else {
                    if (i12 > 9) {
                        i11 = 12;
                        if (i12 < 12) {
                            dCos += (double) this.f22014s.height();
                        }
                    } else {
                        i11 = 12;
                    }
                    canvas.drawText(str, (float) dSin, (float) dCos, paint);
                    i12++;
                    strArr = strArr2;
                }
                dSin -= (double) iWidth;
                i11 = 12;
                canvas.drawText(str, (float) dSin, (float) dCos, paint);
                i12++;
                strArr = strArr2;
            }
            dCos += (double) iHeight;
            i11 = 12;
            canvas.drawText(str, (float) dSin, (float) dCos, paint);
            i12++;
            strArr = strArr2;
        }
    }

    private void p(Canvas canvas, int i11) {
        float fY = y(i11);
        float fZ = z(i11);
        float f11 = this.f22005k;
        canvas.drawArc(this.f22002i, (fY + f11) % 360.0f, ((fZ - (f11 * 2.0f)) + 360.0f) % 360.0f, false, this.I);
    }

    private void q(Canvas canvas) {
        this.I.setColor(getResources().getColor(u7.f.grey_athens));
        this.I.setStrokeWidth(this.f22001g);
        for (int i11 = 0; i11 < this.f22018w; i11++) {
            p(canvas, i11);
        }
    }

    private void r(Canvas canvas) {
        int iM = (int) (M(12.0f) + 0.5f);
        int iM2 = (int) (M(13.0f) + 0.5f);
        int iM3 = (int) (M(29.0f) + 0.5f);
        this.M.setColor(getResources().getColor(u7.f.grey_athens));
        int i11 = this.f21994b;
        int i12 = iM / 2;
        int i13 = this.f21997c;
        int i14 = this.f21998d;
        Rect rect = new Rect(i11 - i12, (i13 - i14) + iM3, i11 + i12, (i13 - i14) + iM3 + iM);
        int i15 = this.f21994b;
        int i16 = iM2 / 2;
        int i17 = this.f21997c;
        int i18 = this.f21998d;
        canvas.drawBitmap(this.f22010p2, (Rect) null, new Rect(i15 - i16, ((i17 + i18) - iM3) - iM, i15 + i16, (i17 + i18) - iM3), this.M);
        canvas.drawBitmap(this.f22017v2, (Rect) null, rect, this.M);
    }

    private void s(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(u7.f.white));
        paint.setStrokeWidth(M(2.0f));
        paint.setAntiAlias(true);
        canvas.save();
        canvas.rotate(this.f22006o[this.f22015v], this.f21994b, this.f21997c);
        float[] fArr = this.f22006o;
        int i11 = this.f22015v;
        float fD = d(fArr[i11], this.f22007p[i11], true);
        for (float f11 = 0.0f; f11 < fD; f11 += 7.5f) {
            canvas.rotate(7.5f, this.f21994b, this.f21997c);
            canvas.drawLine(this.f21994b, M(10.0f) + ((this.f21997c - this.f21998d) - (this.f22001g * 2)), this.f21994b, (this.f21997c - this.f21998d) - M(12.0f), paint);
        }
        canvas.restore();
    }

    private void t(Canvas canvas, int i11) {
        this.I.setColor(this.f22016v1[this.f22012q[i11]]);
        this.I.setStrokeWidth(this.f22001g * 2);
        float fY = y(i11);
        float fZ = z(i11);
        canvas.drawArc(this.f22002i, fY, fZ, false, this.I);
        if (i11 == this.f22015v) {
            s(canvas);
            canvas.save();
            canvas.rotate(fY, this.f21994b, this.f21997c);
            Paint paint = new Paint();
            paint.setColor(getResources().getColor(u7.f.white));
            paint.setAntiAlias(true);
            int i12 = this.f21994b + this.f21998d;
            canvas.drawCircle(i12 + r3, this.f21997c, this.f22001g, paint);
            canvas.rotate(fZ, this.f21994b, this.f21997c);
            int i13 = this.f21994b + this.f21998d;
            canvas.drawCircle(i13 + r2, this.f21997c, this.f22001g, paint);
            canvas.restore();
            int iN = (int) N(20.0f, 38);
            int iSin = (int) (((double) this.f21994b) + (((double) (this.f21998d + this.f22001g)) * Math.sin(Math.toRadians(this.f22006o[this.f22015v]))) + 0.5d);
            int iCos = (int) ((((double) this.f21997c) - (((double) (this.f21998d + this.f22001g)) * Math.cos(Math.toRadians(this.f22006o[this.f22015v])))) + 0.5d);
            int iSin2 = (int) (((double) this.f21994b) + (((double) (this.f21998d + this.f22001g)) * Math.sin(Math.toRadians(this.f22007p[this.f22015v]))) + 0.5d);
            int iCos2 = (int) ((((double) this.f21997c) - (((double) (this.f21998d + this.f22001g)) * Math.cos(Math.toRadians(this.f22007p[this.f22015v])))) + 0.5d);
            this.W.setColor(this.f22016v1[this.f22012q[i11]]);
            int i14 = iN / 2;
            Rect rect = new Rect(iSin - i14, iCos - i14, iSin + i14, iCos + i14);
            Rect rect2 = new Rect(iSin2 - i14, iCos2 - i14, iSin2 + i14, iCos2 + i14);
            canvas.drawBitmap(this.f22004i2, (Rect) null, rect, this.W);
            canvas.drawBitmap(this.f22004i2, (Rect) null, rect2, this.W);
        }
    }

    private void u(Canvas canvas) {
        int i11;
        int i12 = 0;
        while (true) {
            i11 = this.f22018w;
            if (i12 >= i11) {
                break;
            }
            if (i12 != this.f22015v) {
                v(canvas, i12);
            }
            i12++;
        }
        int i13 = this.f22015v;
        if (i13 < 0 || i13 >= i11) {
            return;
        }
        t(canvas, i13);
        if (this.f21995b1 == null || !this.f22025z) {
            return;
        }
        int iC = c(this.f22006o[this.f22015v]);
        int iC2 = c(this.f22007p[this.f22015v]);
        float[] fArr = this.f22006o;
        int i14 = this.f22015v;
        if (fArr[i14] >= this.f22007p[i14]) {
            iC2 += 1440;
        }
        this.f21995b1.J6(iC, iC2, i14);
        this.f21995b1.e0(this.f22015v);
    }

    private void v(Canvas canvas, int i11) {
        this.I.setColor(this.f22016v1[this.f22012q[i11]]);
        this.I.setStrokeWidth(this.f22001g);
        float fY = y(i11);
        float fZ = z(i11);
        float f11 = this.f22005k;
        canvas.drawArc(this.f22002i, (fY + f11) % 360.0f, ((fZ - (f11 * 2.0f)) + 360.0f) % 360.0f, false, this.I);
    }

    private int w(int i11) {
        if (i11 >= 0 && i11 < this.f22018w) {
            int i12 = 0;
            while (true) {
                int i13 = this.f22018w;
                if (i12 >= i13) {
                    break;
                }
                float f11 = this.f22007p[i11];
                int i14 = i11 + 1;
                if (a(f11, this.f22006o[i14 % i13], i14)) {
                    this.f22015v = i14;
                    invalidate();
                    return this.f22015v;
                }
                i11 = i14 % this.f22018w;
                i12++;
            }
        }
        return -1;
    }

    private Bitmap x(int i11) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ALPHA_8);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private float y(int i11) {
        float f11 = this.f22006o[i11];
        float f12 = this.f22007p[i11];
        return (f11 != f12 && f11 > 180.0f && f11 > f12) ? (-Math.abs(f11 - 360.0f)) - 90.0f : f11 - 90.0f;
    }

    private float z(int i11) {
        float f11 = this.f22006o[i11];
        float f12 = this.f22007p[i11];
        if (f11 == f12) {
            return 360.0f;
        }
        return (f11 <= 180.0f || f11 <= f12) ? f11 > f12 ? 360.0f - (f11 - f12) : Math.abs(f11 - f12) : Math.abs(Math.abs(f11 - 360.0f) + f12);
    }

    public void P(int i11) {
        if (i11 == this.f22015v || i11 < 0 || i11 >= this.f22018w) {
            return;
        }
        this.f22015v = i11;
        invalidate();
    }

    public int Q(int i11) {
        int i12 = this.f22015v;
        if (i12 < 0 || i12 >= this.f22018w) {
            return -3;
        }
        float fL = L(i11);
        float[] fArr = this.f22006o;
        int i13 = this.f22015v;
        float f11 = (fArr[i13] + 15.0f) % 360.0f;
        float f12 = fArr[(i13 + 1) % this.f22018w];
        if (fL != f11 && fL != f12 && !E(f11, f12, fL)) {
            return E(this.f22006o[this.f22015v], f11, fL) ? -1 : -2;
        }
        this.f22007p[this.f22015v] = fL;
        invalidate();
        if (this.f21995b1 == null) {
            return 0;
        }
        int iC = c(this.f22006o[this.f22015v]);
        int iC2 = c(this.f22007p[this.f22015v]);
        float[] fArr2 = this.f22006o;
        int i14 = this.f22015v;
        if (fArr2[i14] >= this.f22007p[i14]) {
            iC2 += 1440;
        }
        this.f21995b1.J6(iC, iC2, i14);
        return 0;
    }

    public int R(int i11) {
        int i12 = this.f22015v;
        if (i12 < 0 || i12 >= this.f22018w) {
            return -3;
        }
        float fL = L(i11);
        float[] fArr = this.f22007p;
        int i13 = this.f22015v;
        int i14 = this.f22018w;
        float f11 = fArr[((i13 - 1) + i14) % i14];
        float f12 = ((fArr[i13] - 15.0f) + 360.0f) % 360.0f;
        if (fL != f11 && fL != f12 && !E(f11, f12, fL)) {
            return E(f12, this.f22007p[this.f22015v], fL) ? -1 : -2;
        }
        this.f22006o[this.f22015v] = fL;
        invalidate();
        if (this.f21995b1 == null) {
            return 0;
        }
        int iC = c(this.f22006o[this.f22015v]);
        int iC2 = c(this.f22007p[this.f22015v]);
        float[] fArr2 = this.f22006o;
        int i15 = this.f22015v;
        if (fArr2[i15] >= this.f22007p[i15]) {
            iC2 += 1440;
        }
        this.f21995b1.J6(iC, iC2, i15);
        return 0;
    }

    public int S(int i11) {
        return (int) TypedValue.applyDimension(2, i11, this.f22008p0.getResources().getDisplayMetrics());
    }

    public int b() {
        int i11 = this.f22018w;
        if (i11 >= 4) {
            return -4;
        }
        int i12 = this.f22015v;
        if (i12 >= 0 && i12 < i11) {
            return w(i12);
        }
        if (i11 == 0) {
            this.f22006o[0] = 0.0f;
            this.f22007p[0] = 90.0f;
            this.f22018w = i11 + 1;
            this.f22015v = 0;
            this.f22012q[0] = 0;
            this.f22013r[0] = 1;
            invalidate();
            return 0;
        }
        int i13 = 0;
        while (true) {
            if (i13 >= this.f22018w) {
                i13 = -1;
                break;
            }
            float f11 = this.f22006o[i13];
            if (f11 == 0.0f) {
                break;
            }
            float f12 = this.f22007p[i13];
            if (f12 == 0.0f || E(f11, f12, 0.0f)) {
                break;
            }
            i13++;
        }
        if (i13 != -1) {
            return w(i13);
        }
        float f13 = 360.0f;
        int i14 = 0;
        for (int i15 = 0; i15 < this.f22018w; i15++) {
            float f14 = this.f22006o[i15];
            if (f14 < f13) {
                i14 = i15;
                f13 = f14;
            }
        }
        if (!a(0.0f, f13, i14)) {
            return w(i14);
        }
        this.f22015v = i14;
        invalidate();
        return this.f22015v;
    }

    public void f() {
        this.f22015v = -1;
        invalidate();
    }

    public int getCurrentTimeNumbers() {
        return this.f22018w;
    }

    public int getSelectedCirqueColor() {
        int i11 = this.f22015v;
        if (i11 < 0 || i11 >= this.f22018w) {
            return 0;
        }
        return this.f22012q[i11];
    }

    public int getSelectedCirqueEndTime() {
        int i11 = this.f22015v;
        if (i11 < 0 || i11 >= this.f22018w) {
            return 0;
        }
        float f11 = this.f22006o[i11];
        float f12 = this.f22007p[i11];
        return f11 >= f12 ? c(f12) + 1440 : c(f12);
    }

    public int getSelectedCirqueRGBColor() {
        int i11 = this.f22015v;
        return (i11 < 0 || i11 >= this.f22018w) ? getResources().getColor(u7.f.grey_athens) : this.f22016v1[this.f22012q[i11]];
    }

    public int getSelectedCirqueStartTime() {
        int i11 = this.f22015v;
        if (i11 < 0 || i11 >= this.f22018w) {
            return 0;
        }
        return c(this.f22006o[i11]);
    }

    public int getSelectedPos() {
        return this.f22015v;
    }

    public List<b> getTimeCirques() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f22018w; i11++) {
            arrayList.add(new b(c(this.f22006o[i11]), c(this.f22007p[i11]), this.f22012q[i11]));
        }
        return arrayList;
    }

    public void h() {
        int i11;
        int i12 = this.f22018w;
        if (i12 <= 0) {
            return;
        }
        if (i12 == 1) {
            this.f22015v = -1;
            this.f22013r[this.f22012q[0]] = 0;
            this.f22018w = i12 - 1;
            invalidate();
            return;
        }
        int[] iArr = this.f22013r;
        int[] iArr2 = this.f22012q;
        int i13 = this.f22015v;
        iArr[iArr2[i13]] = 0;
        while (true) {
            i11 = this.f22018w;
            if (i13 >= i11 - 1) {
                break;
            }
            float[] fArr = this.f22006o;
            int i14 = i13 + 1;
            fArr[i13] = fArr[i14];
            float[] fArr2 = this.f22007p;
            fArr2[i13] = fArr2[i14];
            int[] iArr3 = this.f22012q;
            iArr3[i13] = iArr3[i14];
            i13 = i14;
        }
        int i15 = i11 - 1;
        this.f22018w = i15;
        if (i15 == 0) {
            this.f22015v = -1;
        } else {
            this.f22015v %= i15;
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m(canvas);
        l(canvas);
        r(canvas);
        n(canvas);
        o(canvas);
        k(canvas);
        if (this.A) {
            q(canvas);
        } else {
            u(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824) {
            int i13 = i(260.0f);
            size = mode == Integer.MIN_VALUE ? Math.min(size, i13) : i13;
        }
        if (mode2 != 1073741824) {
            int i14 = i(260.0f);
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(size2, i14) : i14;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f21994b = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        this.f21997c = measuredHeight;
        int iMin = Math.min(this.f21994b, measuredHeight);
        int i15 = (int) (iMin * 0.7307692f);
        this.f21998d = i15;
        this.f22001g = (iMin - i15) / 2;
        RectF rectF = this.f22002i;
        int i16 = this.f21994b;
        int i17 = this.f21997c;
        rectF.set((i16 - i15) - r4, (i17 - i15) - r4, i16 + i15 + r4, i17 + i15 + r4);
        int i18 = this.f22001g;
        this.f22005k = (float) Math.toDegrees((i18 / 2.0f) / (this.f21998d + i18));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z11 = false;
        if (!this.f22019x || this.f22018w == 0) {
            return false;
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                }
                return true;
            }
            if (!this.V2 && !this.f22011p3 && !this.B) {
                this.f22015v = -1;
            }
            if (this.f21995b1 != null && this.f21996b2 >= 0) {
                int i11 = this.f22015v;
                if (i11 != -1) {
                    int iC = c(this.f22006o[i11]);
                    int iC2 = c(this.f22007p[this.f22015v]);
                    float[] fArr = this.f22006o;
                    int i12 = this.f22015v;
                    if (fArr[i12] >= this.f22007p[i12]) {
                        iC2 += 1440;
                    }
                    this.f21995b1.J6(iC, iC2, i12);
                    this.f21995b1.e0(this.f22015v);
                }
                this.f21995b1.e0(this.f22015v);
            }
            this.f22024y2 = false;
            this.V2 = false;
            this.f21996b2 = -1;
            invalidate();
            return true;
        }
        this.f22023y1 = x11;
        this.M1 = y11;
        double degrees = Math.toDegrees(Math.atan2(x11 - this.f21994b, this.f21997c - y11));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        }
        this.V1 = Math.round(degrees);
        e(x11, y11);
        if (this.f21995b1 != null) {
            if (this.f21996b2 >= 0) {
                int iC3 = c(this.f22006o[this.f22015v]);
                int iC4 = c(this.f22007p[this.f22015v]);
                float[] fArr2 = this.f22006o;
                int i13 = this.f22015v;
                if (fArr2[i13] >= this.f22007p[i13]) {
                    iC4 += 1440;
                }
                this.f21995b1.J6(iC3, iC4, i13);
            }
            if (this.f21996b2 != -1) {
                this.f21995b1.e0(this.f22015v);
            }
        }
        if (this.f21996b2 == -2 || this.V2) {
            invalidate();
        }
        if (this.f21996b2 < 0) {
            return false;
        }
        this.f22011p3 = false;
        getParent().requestDisallowInterceptTouchEvent(true);
        if (G(this.f22023y1, this.M1, x11, y11)) {
            this.f22011p3 = true;
            if (!this.f22022y) {
                return true;
            }
            if (this.f22024y2) {
                this.f22023y1 = x11;
                this.M1 = y11;
                this.f22024y2 = false;
                this.V2 = false;
                return true;
            }
            int i14 = this.f21996b2;
            if (i14 == 0) {
                T(x11, y11, true);
            } else if (i14 == 1) {
                T(x11, y11, false);
            } else if (i14 == 2 && !this.f22020x1) {
                int i15 = this.f21997c;
                float f11 = this.M1;
                float f12 = i15 - f11;
                float f13 = this.f22023y1;
                int i16 = this.f21994b;
                float f14 = f13 - i16;
                double d11 = (f12 * x11) + (f14 * y11) + ((f11 * i16) - (i15 * f13));
                float f15 = f14 * f14;
                float f16 = -f12;
                double degrees2 = Math.toDegrees(Math.atan2(d11 / Math.sqrt((f12 * f12) + f15), ((double) (((f14 * x11) + (f16 * y11)) + (((-f14) * this.f21994b) - (this.f21997c * f16)))) / Math.sqrt(f15 + (f16 * f16))));
                float[] fArr3 = this.f22006o;
                int i17 = this.f22015v;
                float f17 = fArr3[i17];
                float f18 = this.f22007p[i17];
                float fD = d(f17, f18, true);
                float[] fArr4 = this.f22006o;
                int i18 = this.f22015v;
                float f19 = (float) (((double) fArr4[i18]) + degrees2);
                fArr4[i18] = f19;
                fArr4[i18] = (f19 + 360.0f) % 360.0f;
                float[] fArr5 = this.f22007p;
                float f21 = (float) (((double) fArr5[i18]) + degrees2);
                fArr5[i18] = f21;
                float f22 = (f21 + 360.0f) % 360.0f;
                fArr5[i18] = f22;
                int i19 = this.f22018w;
                if (i19 > 1) {
                    if (degrees2 < 0.0d) {
                        float f23 = fArr5[((i18 - 1) + i19) % i19];
                        if (f17 == f23 || E(fArr4[i18], f17, f23)) {
                            float[] fArr6 = this.f22006o;
                            int i21 = this.f22015v;
                            fArr6[i21] = f23;
                            this.f22007p[i21] = (f23 + fD) % 360.0f;
                        }
                    } else {
                        float f24 = fArr4[((i18 + 1) + i19) % i19];
                        if (f18 == f24 || E(f18, f22, f24)) {
                            float[] fArr7 = this.f22007p;
                            int i22 = this.f22015v;
                            fArr7[i22] = f24;
                            this.f22006o[i22] = ((f24 - fD) + 360.0f) % 360.0f;
                        }
                    }
                }
                z11 = false;
            }
            this.f22020x1 = z11;
            this.f22023y1 = x11;
            this.M1 = y11;
            invalidate();
        }
        return true;
    }

    public void setDragAble(boolean z11) {
        this.f22022y = z11;
    }

    public void setEditMode(boolean z11) {
        this.B = z11;
    }

    public void setEnable(boolean z11) {
        this.f22019x = z11;
    }

    public void setGreyMode(boolean z11) {
        this.f22019x = !z11;
        this.A = z11;
        invalidate();
    }

    public void setOnTimeChanged(a aVar) {
        this.f21995b1 = aVar;
    }

    public void setRefreshOnCirqueChanged(boolean z11) {
        this.f22025z = z11;
    }

    public void setTimeCirques(List<b> list, int i11) {
        if (list == null || list.size() == 0) {
            return;
        }
        int size = list.size();
        this.f22018w = size;
        b bVar = (i11 < 0 || i11 >= size) ? null : list.get(i11);
        ArrayList arrayList = new ArrayList();
        arrayList.add(list.get(0));
        list.remove(0);
        for (int i12 = 0; i12 < this.f22018w - 1; i12++) {
            float fL = L(((b) arrayList.get(i12)).f22028c);
            float f11 = 360.0f;
            int i13 = -1;
            for (int i14 = 0; i14 < list.size(); i14++) {
                float fD = d(fL, L(list.get(i14).f22027b), false);
                if (f11 > fD) {
                    i13 = i14;
                    f11 = fD;
                }
            }
            arrayList.add(list.get(i13));
            list.remove(i13);
        }
        if (bVar != null) {
            int i15 = 0;
            while (true) {
                if (i15 >= this.f22018w) {
                    break;
                }
                if (((b) arrayList.get(i15)).equals(bVar)) {
                    i11 = i15;
                    break;
                }
                i15++;
            }
        }
        for (int i16 = 0; i16 < this.f22018w; i16++) {
            b bVar2 = (b) arrayList.get(i16);
            this.f22006o[i16] = L(bVar2.f22027b);
            this.f22007p[i16] = L(bVar2.f22028c);
            int[] iArr = this.f22012q;
            int i17 = bVar2.f22026a;
            iArr[i16] = i17;
            this.f22013r[i17] = 1;
        }
        if (i11 >= 0 && i11 < arrayList.size()) {
            this.f22015v = i11;
        }
        invalidate();
    }

    public CircleTimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleTimePickerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21993a = 95.0f;
        this.f21999e = new String[]{"00", "02", "04", "06", "08", "10", "12", "14", "16", "18", "20", "22", "24"};
        this.f22000f = new String[]{"12AM", ExifInterface.GPS_MEASUREMENT_2D, "4", "6AM", "8", "10", "12PM", ExifInterface.GPS_MEASUREMENT_2D, "4", "6PM", "8", "10"};
        this.f22006o = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.f22007p = new float[]{90.0f, 90.0f, 90.0f, 90.0f};
        this.f22012q = new int[]{-1, -1, -1, -1};
        this.f22013r = new int[]{0, 0, 0, 0};
        this.f22014s = new Rect();
        this.f22015v = -1;
        this.f22018w = 0;
        this.f22019x = true;
        this.f22022y = true;
        this.f22025z = false;
        this.A = false;
        this.B = false;
        this.f22016v1 = new int[]{getResources().getColor(u7.f.blue_robins_egg), getResources().getColor(u7.f.camera_clip_manually_deleted_color), getResources().getColor(u7.f.camera_clip_expired_color), getResources().getColor(u7.f.blue_medium_slate)};
        this.f21996b2 = -1;
        this.f22008p0 = context;
        A(attributeSet, i11);
        C();
        B();
    }

    public void setTimeCirque(b bVar, int i11) {
    }
}
