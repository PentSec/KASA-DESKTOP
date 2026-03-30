package com.tplink.iot.widget.trv;

import android.content.Context;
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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.h0;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CircleScheduleEditView extends View {
    private Paint A;
    private Paint B;
    private Paint H;
    private Paint I;
    private Paint L;
    private Paint M;
    private Rect M1;
    private Paint P;
    private Paint Q;
    private Rect V1;
    private final int V2;
    private Paint W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f63649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63650b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private Paint f63651b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private Rect f63652b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f63654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f63655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f63656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63657g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f63658i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Paint f63659i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private RectF f63660i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f63661k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private Bitmap f63662m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private Bitmap f63663n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float[] f63664o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private a f63665o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float[] f63666p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Paint f63667p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Rect f63668p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final Context f63669p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private Bitmap f63670p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f63671p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String[] f63672q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private float f63673q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f63674r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private float f63675r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f63676s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private float f63677s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int f63678t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private boolean f63679u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f63680v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final Rect f63681v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f63682v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private Bitmap f63683v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f63684v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f63685w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private boolean f63686w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f63687x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Rect f63688x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f63689x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f63690y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private Rect f63691y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private final int f63692y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f63693z;

    public interface a {
        void a(int i11, int i12, int i13);

        void b(int i11, int i12, int i13, int i14);

        void e0(int i11);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f63694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f63695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f63696c;

        public b(int i11, int i12, String str) {
            this.f63695b = i11;
            this.f63696c = i12;
            this.f63694a = str;
        }

        public int a() {
            return this.f63696c;
        }

        public int b() {
            return this.f63695b;
        }

        public String c() {
            return this.f63694a;
        }
    }

    public CircleScheduleEditView(Context context) {
        this(context, null);
    }

    private boolean A(float f11, float f12) {
        if (Math.abs((Math.hypot(Math.abs(f11) - this.f63650b, Math.abs(f12) - this.f63653c) - ((double) this.f63654d)) - ((double) this.f63657g)) > this.f63657g) {
            return false;
        }
        double degrees = Math.toDegrees(Math.atan2(this.f63650b - f11, f12 - this.f63653c)) + 180.0d;
        int i11 = this.f63674r;
        if (i11 >= 0 && i11 < this.f63676s && C(i11, degrees)) {
            this.f63678t4 = 2;
            H();
            this.f63671p4 = true;
            return true;
        }
        for (int i12 = 0; i12 < this.f63676s; i12++) {
            if (i12 != this.f63674r && C(i12, degrees)) {
                this.f63678t4 = 2;
                H();
                this.f63679u4 = this.f63674r == -1;
                this.f63684v4 = true;
                this.f63674r = i12;
                c(f11, f12);
                this.f63671p4 = true;
                return true;
            }
        }
        return false;
    }

    private boolean B(float f11, float f12, float f13, float f14) {
        return (f11 == f13 && f12 == f14) ? false : true;
    }

    private boolean C(int i11, double d11) {
        if (i11 >= this.f63676s) {
            return false;
        }
        float f11 = this.f63664o[i11];
        float f12 = this.f63666p[i11];
        if (f11 == f12) {
            return true;
        }
        if (f12 <= f11 || d11 <= f11 || d11 >= f12) {
            return f12 < f11 && (d11 <= ((double) f12) || d11 >= ((double) f11));
        }
        return true;
    }

    private boolean D(float f11, float f12) {
        double dHypot = Math.hypot(f11 - this.f63650b, f12 - this.f63653c);
        int i11 = this.f63654d;
        return dHypot >= ((double) i11) && dHypot <= ((double) (i11 + (this.f63657g * 2)));
    }

    private boolean E(float f11, float f12, int i11) {
        return Math.hypot(((double) f11) - (((double) this.f63650b) + (((double) (this.f63654d + this.f63657g)) * Math.sin(Math.toRadians((double) this.f63666p[i11])))), ((double) f12) - (((double) this.f63653c) - (((double) (this.f63654d + this.f63657g)) * Math.cos(Math.toRadians((double) this.f63666p[i11]))))) <= ((double) this.f63657g);
    }

    private boolean F(float f11, float f12, int i11) {
        return Math.hypot(((double) f11) - (((double) this.f63650b) + (((double) (this.f63654d + this.f63657g)) * Math.sin(Math.toRadians((double) this.f63664o[i11])))), ((double) f12) - (((double) this.f63653c) - (((double) (this.f63654d + this.f63657g)) * Math.cos(Math.toRadians((double) this.f63664o[i11]))))) <= ((double) this.f63657g);
    }

    private float G(int i11) {
        if (i11 >= 1440) {
            i11 -= 1440;
        }
        return i11 / 4.0f;
    }

    private void H() {
        h0.a(this.f63669p2, 50L);
    }

    private void I() {
        h0.a(this.f63669p2, 30L);
        h0.a(this.f63669p2, 30L);
        h0.a(this.f63669p2, 30L);
    }

    private float J(float f11) {
        return (f11 / 95.0f) * this.f63654d;
    }

    private float K(float f11, int i11) {
        return (f11 / i11) * this.f63657g * 2.0f;
    }

    private float L(int i11) {
        return (this.f63654d / f(95.0f)) * N(i11);
    }

    private void O(float f11, float f12, boolean z11) {
        float degrees = (float) Math.toDegrees(Math.atan2(f11 - this.f63650b, this.f63653c - f12));
        float f13 = 0.0f;
        if (degrees < 0.0f) {
            degrees += 360.0f;
        }
        float f14 = degrees - this.f63677s4;
        float[] fArr = this.f63664o;
        int i11 = this.f63674r;
        float fB = b(fArr[i11], this.f63666p[i11], true);
        if (z11) {
            float[] fArr2 = this.f63664o;
            int i12 = this.f63674r;
            float f15 = ((fArr2[i12] + f14) + 360.0f) % 360.0f;
            fArr2[i12] = f15;
            float f16 = this.f63677s4;
            if ((f16 <= 270.0f || degrees > 90.0f) && (f14 <= 0.0f || ((f16 < 90.0f && degrees > 270.0f) || f16 == 0.0f))) {
                float f17 = this.f63666p[i12];
                if (f15 >= f17 || f16 == 0.0f || (f16 >= 0.0f && f16 < 90.0f && f17 > 270.0f && f17 < 360.0f && degrees > 270.0f && degrees < 360.0f)) {
                    fArr2[i12] = 0.0f;
                    I();
                } else {
                    f13 = degrees;
                }
                int i13 = this.f63676s;
                if (i13 > 1) {
                    float[] fArr3 = this.f63666p;
                    int i14 = this.f63674r;
                    float f18 = fArr3[((i14 - 1) + i13) % i13];
                    if (z(this.f63664o[i14], fArr3[i14], f18)) {
                        this.f63664o[this.f63674r] = f18 + this.f63661k;
                    }
                }
                degrees = f13;
            } else if (fB - ((f14 + 360.0f) % 360.0f) <= 15.0f) {
                fArr2[i12] = (((this.f63666p[i12] - 15.0f) + this.f63661k) + 360.0f) % 360.0f;
            }
        } else {
            float[] fArr4 = this.f63666p;
            int i15 = this.f63674r;
            float f19 = fArr4[i15] + f14;
            float f21 = this.f63661k;
            float f22 = ((f19 - f21) + 360.0f) % 360.0f;
            fArr4[i15] = f22;
            float f23 = this.f63677s4;
            if ((f23 > 270.0f && degrees <= 90.0f) || ((f14 > 0.0f && (f23 >= 90.0f || degrees <= 270.0f)) || f23 == 360.0f - f21)) {
                float f24 = this.f63664o[i15];
                if (f24 > f22 || f23 == 360.0f - f21 || (f23 > 270.0f && f23 <= 360.0f - f21 && f24 >= 0.0f && f24 < 90.0f && degrees >= 0.0f && degrees < 90.0f)) {
                    fArr4[i15] = 360.0f - f21;
                    I();
                    degrees = 360.0f - f21;
                }
                int i16 = this.f63676s;
                if (i16 > 1) {
                    float[] fArr5 = this.f63664o;
                    int i17 = this.f63674r;
                    if (z(fArr5[i17], this.f63666p[i17], fArr5[((i17 + 1) + i16) % i16])) {
                        float[] fArr6 = this.f63666p;
                        int i18 = this.f63674r;
                        float[] fArr7 = this.f63664o;
                        int i19 = this.f63676s;
                        fArr6[i18] = fArr7[((i18 + 1) + i19) % i19] - this.f63661k;
                    }
                }
            } else if (fB + f14 <= 15.0f) {
                fArr4[i15] = ((this.f63664o[i15] - f21) + 15.0f) % 360.0f;
            }
        }
        this.f63677s4 = degrees;
    }

    private int a(float f11) {
        return (int) (f11 * 4.0f);
    }

    private float b(float f11, float f12, boolean z11) {
        return f11 == f12 ? z11 ? 360.0f : 0.0f : (f11 <= 180.0f || f12 >= f11) ? f11 > f12 ? 360.0f - (f11 - f12) : f12 - f11 : Math.abs(360.0f - f11) + f12;
    }

    private void c(float f11, float f12) {
        if (!this.f63693z) {
            this.f63678t4 = -1;
            return;
        }
        int i11 = this.f63674r;
        if (i11 >= 0 && i11 < this.f63676s) {
            if (F(f11, f12, i11)) {
                this.f63678t4 = 0;
                H();
                return;
            } else if (E(f11, f12, this.f63674r)) {
                this.f63678t4 = 1;
                H();
                return;
            }
        }
        A(f11, f12);
        if (this.f63678t4 < 0 && D(f11, f12)) {
            if (this.f63693z) {
                this.f63678t4 = -1;
            } else {
                this.f63674r = -1;
                this.f63678t4 = -2;
            }
        }
    }

    private double d(Date date) {
        return (((double) ((date.getHours() * 60) + date.getMinutes())) / 1440.0d) * 360.0d;
    }

    private int f(float f11) {
        return (int) ((f11 * this.f63669p2.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void g(Canvas canvas) {
        double d11 = d(new Date());
        this.L.setColor(getResources().getColor(R.color.white_smoke));
        canvas.save();
        canvas.rotate(((float) d11) + 180.0f, this.f63650b, this.f63653c);
        int iJ = (int) (J(73.0f) + 0.5f);
        int iJ2 = (int) (J(4.0f) + 0.5f);
        int iJ3 = (int) (J(82.0f) + 0.5f);
        Rect rect = this.f63668p1;
        int i11 = this.f63650b;
        int i12 = iJ2 / 2;
        rect.left = i11 - i12;
        int i13 = this.f63653c;
        int i14 = this.f63654d;
        rect.top = (i13 - i14) + iJ3;
        rect.right = i11 + i12;
        rect.bottom = (i13 - i14) + iJ3 + iJ;
        canvas.drawBitmap(this.f63663n4, (Rect) null, rect, this.L);
        canvas.restore();
    }

    private boolean get24HourMode() {
        return DateFormat.is24HourFormat(getContext());
    }

    private void h(Canvas canvas) {
        canvas.drawCircle(this.f63650b, this.f63653c, J(5.0f), this.H);
        g(canvas);
    }

    private void i(Canvas canvas) {
        this.A.setShadowLayer(J(4.0f), 0.0f, 0.0f, -2105377);
        canvas.drawCircle(this.f63650b, this.f63653c, this.f63654d, this.A);
    }

    private void j(Canvas canvas) {
        this.I.setColor(this.f63689x2);
        this.I.setStrokeWidth(this.f63657g * 2);
        canvas.drawArc(this.f63660i2, 0.0f, 360.0f, false, this.I);
    }

    private void k(Canvas canvas) {
        for (int i11 = 1; i11 <= 48; i11++) {
            canvas.rotate(7.5f, this.f63650b, this.f63653c);
            if (i11 % 2 == 0) {
                this.f63651b1.setColor(getResources().getColor(R.color.clock_not_main_scale_color));
                if (i11 % 12 == 0) {
                    this.f63651b1.setColor(getResources().getColor(R.color.gray_dark));
                }
                canvas.drawLine(this.f63650b, (this.f63653c - this.f63654d) + J(2.0f), this.f63650b, (this.f63653c - this.f63654d) + J(8.0f), this.f63651b1);
            } else {
                this.f63651b1.setColor(getResources().getColor(R.color.clock_not_main_scale_color));
                canvas.drawLine(this.f63650b, (this.f63653c - this.f63654d) + J(2.0f), this.f63650b, (this.f63653c - this.f63654d) + J(6.0f), this.f63651b1);
            }
        }
    }

    private void l(Canvas canvas) {
        int iHeight;
        int iWidth;
        int i11 = 12;
        this.M.setTextSize(L(12));
        this.P.setTextSize(L(8));
        float fJ = J(12.0f);
        String[] strArr = get24HourMode() ? this.f63655e : this.f63656f;
        int i12 = 0;
        while (i12 < i11) {
            String str = strArr[i12];
            float f11 = i12 * 30;
            Paint paint = i12 % 3 == 0 ? this.M : this.P;
            paint.getTextBounds(str, 0, str.length(), this.f63681v1);
            double d11 = f11;
            double dSin = ((double) this.f63650b) + (((double) (this.f63654d - fJ)) * Math.sin(Math.toRadians(d11)));
            String[] strArr2 = strArr;
            double dCos = ((double) this.f63653c) - (((double) (this.f63654d - fJ)) * Math.cos(Math.toRadians(d11)));
            if (i12 == 0) {
                dSin -= (double) (this.f63681v1.width() / 2);
                iHeight = this.f63681v1.height();
            } else if (i12 < 3) {
                dSin -= (double) this.f63681v1.width();
                iHeight = this.f63681v1.height();
            } else if (i12 == 3) {
                dSin -= (double) this.f63681v1.width();
                iHeight = this.f63681v1.height() / 2;
            } else {
                if (i12 < 6) {
                    iWidth = this.f63681v1.width();
                } else if (i12 == 6) {
                    iWidth = this.f63681v1.width() / 2;
                } else if (i12 == 9) {
                    iHeight = this.f63681v1.height() / 2;
                } else {
                    if (i12 > 9) {
                        i11 = 12;
                        if (i12 < 12) {
                            dCos += (double) this.f63681v1.height();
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

    private void m(Canvas canvas, int i11) {
        float fU = u(i11);
        float fV = v(i11);
        float f11 = this.f63658i;
        canvas.drawArc(this.f63660i2, (fU + f11) % 360.0f, ((fV - (f11 * 2.0f)) + 360.0f) % 360.0f, false, this.I);
    }

    private void n(Canvas canvas) {
        this.I.setColor(getResources().getColor(R.color.grey_athens));
        this.I.setStrokeWidth(this.f63657g);
        for (int i11 = 0; i11 < this.f63676s; i11++) {
            m(canvas, i11);
        }
    }

    private void o(Canvas canvas) {
        int iJ = (int) (J(12.0f) + 0.5f);
        int iJ2 = (int) (J(13.0f) + 0.5f);
        int iJ3 = (int) (J(29.0f) + 0.5f);
        this.L.setColor(getResources().getColor(R.color.grey_athens));
        Rect rect = this.f63688x1;
        int i11 = this.f63650b;
        int i12 = iJ / 2;
        rect.left = i11 - i12;
        int i13 = this.f63653c;
        int i14 = this.f63654d;
        rect.top = (i13 - i14) + iJ3;
        rect.right = i12 + i11;
        rect.bottom = (i13 - i14) + iJ3 + iJ;
        Rect rect2 = this.f63691y1;
        int i15 = iJ2 / 2;
        rect2.left = i11 - i15;
        rect2.top = ((i13 + i14) - iJ3) - iJ;
        rect2.right = i11 + i15;
        rect2.bottom = (i13 + i14) - iJ3;
        canvas.drawBitmap(this.f63683v3, (Rect) null, rect2, this.L);
        canvas.drawBitmap(this.f63662m4, (Rect) null, this.f63688x1, this.L);
    }

    private void p(Canvas canvas) {
        canvas.save();
        canvas.rotate(this.f63664o[this.f63674r], this.f63650b, this.f63653c);
        float[] fArr = this.f63664o;
        int i11 = this.f63674r;
        float fB = b(fArr[i11], this.f63666p[i11], true);
        for (float f11 = 0.0f; f11 < fB; f11 += 7.5f) {
            canvas.rotate(7.5f, this.f63650b, this.f63653c);
            canvas.drawLine(this.f63650b, ((this.f63653c - this.f63654d) - (this.f63657g * 2)) + J(10.0f), this.f63650b, (this.f63653c - this.f63654d) - J(12.0f), this.W);
        }
        canvas.restore();
    }

    private void q(Canvas canvas, int i11) {
        this.I.setColor(this.V2);
        this.I.setStrokeWidth(this.f63657g * 2);
        float fU = u(i11);
        float fV = v(i11);
        canvas.drawArc(this.f63660i2, fU, fV, false, this.I);
        if (i11 == this.f63674r) {
            p(canvas);
            canvas.save();
            canvas.rotate(fU, this.f63650b, this.f63653c);
            int i12 = this.f63650b + this.f63654d;
            canvas.drawCircle(i12 + r0, this.f63653c, this.f63657g, this.f63667p0);
            canvas.rotate(fV, this.f63650b, this.f63653c);
            int i13 = this.f63650b + this.f63654d;
            canvas.drawCircle(i13 + r0, this.f63653c, this.f63657g, this.f63667p0);
            canvas.restore();
            int iK = (int) K(20.0f, 38);
            int iSin = (int) (((double) this.f63650b) + (((double) (this.f63654d + this.f63657g)) * Math.sin(Math.toRadians(this.f63664o[this.f63674r]))) + 0.5d);
            int iCos = (int) ((((double) this.f63653c) - (((double) (this.f63654d + this.f63657g)) * Math.cos(Math.toRadians(this.f63664o[this.f63674r])))) + 0.5d);
            int iSin2 = (int) (((double) this.f63650b) + (((double) (this.f63654d + this.f63657g)) * Math.sin(Math.toRadians(this.f63666p[this.f63674r]))) + 0.5d);
            int iCos2 = (int) ((((double) this.f63653c) - (((double) (this.f63654d + this.f63657g)) * Math.cos(Math.toRadians(this.f63666p[this.f63674r])))) + 0.5d);
            this.Q.setColor(this.V2);
            Rect rect = this.M1;
            int i14 = iK / 2;
            rect.left = iSin - i14;
            rect.top = iCos - i14;
            rect.right = iSin + i14;
            rect.bottom = iCos + i14;
            Rect rect2 = this.V1;
            rect2.left = iSin2 - i14;
            rect2.top = iCos2 - i14;
            rect2.right = iSin2 + i14;
            rect2.bottom = iCos2 + i14;
            canvas.drawBitmap(this.f63670p3, (Rect) null, rect, this.Q);
            canvas.drawBitmap(this.f63670p3, (Rect) null, this.V1, this.Q);
        }
    }

    private void r(Canvas canvas) {
        int i11;
        int i12 = 0;
        while (true) {
            i11 = this.f63676s;
            if (i12 >= i11) {
                break;
            }
            if (i12 != this.f63674r) {
                s(canvas, i12);
            }
            i12++;
        }
        int i13 = this.f63674r;
        if (i13 < 0 || i13 >= i11) {
            return;
        }
        q(canvas, i13);
        if (this.f63665o4 == null || !this.f63687x) {
            return;
        }
        int iA = a(this.f63664o[this.f63674r]);
        int iA2 = a(this.f63666p[this.f63674r]);
        float[] fArr = this.f63664o;
        int i14 = this.f63674r;
        if (fArr[i14] >= this.f63666p[i14]) {
            iA2 += 1440;
        }
        this.f63665o4.b(iA, iA2, i14, -1);
    }

    private void s(Canvas canvas, int i11) {
        this.I.setColor(this.f63692y2);
        this.I.setStrokeWidth(this.f63657g * 2 * 0.7f);
        float fU = u(i11);
        float fV = v(i11);
        float f11 = this.f63658i;
        canvas.drawArc(this.f63660i2, (fU + f11) % 360.0f, ((fV - (f11 * 2.0f)) + 360.0f) % 360.0f, false, this.I);
        double d11 = this.f63664o[i11] + (this.f63658i * 2.0f);
        int iSin = (int) (((double) this.f63650b) + (((double) (this.f63654d + this.f63657g)) * Math.sin(Math.toRadians(d11))) + 0.5d);
        int iCos = (int) ((((double) this.f63653c) - (((double) (this.f63654d + this.f63657g)) * Math.cos(Math.toRadians(d11)))) + 0.5d);
        String str = this.f63672q[i11];
        this.f63659i1.getTextBounds(str, 0, str.length(), this.f63652b2);
        Rect rect = this.f63652b2;
        canvas.drawText(str, iSin - (this.f63659i1.measureText(str) / 2.0f), iCos + ((rect.bottom - rect.top) / 2.0f), this.f63659i1);
    }

    private Bitmap t(int i11) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ALPHA_8);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private float u(int i11) {
        float f11 = this.f63664o[i11];
        float f12 = this.f63666p[i11];
        return (f11 != f12 && f11 > 180.0f && f11 > f12) ? (-Math.abs(f11 - 360.0f)) - 90.0f : f11 - 90.0f;
    }

    private float v(int i11) {
        float f11 = this.f63664o[i11];
        float f12 = this.f63666p[i11];
        if (f11 == f12) {
            return 360.0f;
        }
        return (f11 <= 180.0f || f11 <= f12) ? f11 > f12 ? 360.0f - (f11 - f12) : Math.abs(f11 - f12) : Math.abs(Math.abs(f11 - 360.0f) + f12);
    }

    private void w(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u7.r.Circle_Time_Picker, i11, 0);
        this.f63682v2 = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.white));
        this.f63689x2 = typedArrayObtainStyledAttributes.getColor(2, getResources().getColor(R.color.white_smoke));
        this.f63680v = typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void x() {
        Paint paint = new Paint();
        this.A = paint;
        paint.setAntiAlias(true);
        this.A.setColor(this.f63682v2);
        Paint paint2 = new Paint();
        this.B = paint2;
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.B.setAntiAlias(true);
        this.B.setColor(getResources().getColor(R.color.white_smoke));
        Paint paint3 = new Paint();
        this.H = paint3;
        paint3.setColor(getResources().getColor(R.color.white_smoke));
        this.H.setAntiAlias(true);
        this.H.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint();
        this.I = paint4;
        paint4.setAntiAlias(true);
        this.I.setColor(this.f63689x2);
        this.I.setStyle(Paint.Style.STROKE);
        this.I.setStrokeWidth(this.f63657g * 2);
        this.I.setStrokeCap(Paint.Cap.ROUND);
        Paint paint5 = new Paint();
        this.L = paint5;
        paint5.setAntiAlias(true);
        this.L.setColor(getResources().getColor(R.color.grey_athens));
        Paint paint6 = new Paint();
        this.M = paint6;
        paint6.setAntiAlias(true);
        this.M.setTextSize(L(14));
        this.M.setColor(getResources().getColor(R.color.grey));
        this.M.setTypeface(Typeface.createFromAsset(getResources().getAssets(), "Roboto/Roboto-Bold.ttf"));
        Paint paint7 = new Paint();
        this.P = paint7;
        paint7.setAntiAlias(true);
        this.P.setTextSize(L(10));
        this.P.setColor(getResources().getColor(R.color.grey));
        this.P.setTypeface(Typeface.createFromAsset(getResources().getAssets(), "Roboto/Roboto-Medium.ttf"));
        Paint paint8 = new Paint(1);
        this.Q = paint8;
        paint8.setAntiAlias(true);
        Paint paint9 = new Paint();
        this.W = paint9;
        paint9.setColor(getResources().getColor(R.color.white));
        this.W.setStrokeWidth(J(2.0f));
        this.W.setAntiAlias(true);
        Paint paint10 = new Paint();
        this.f63667p0 = paint10;
        paint10.setColor(getResources().getColor(R.color.white));
        this.f63667p0.setAntiAlias(true);
        Paint paint11 = new Paint();
        this.f63651b1 = paint11;
        paint11.setAntiAlias(true);
        this.f63651b1.setStrokeWidth(J(1.0f));
        Paint paint12 = new Paint();
        this.f63659i1 = paint12;
        paint12.setAntiAlias(true);
        this.f63659i1.setColor(getResources().getColor(R.color.white));
        this.f63659i1.setTextSize(N(12));
        this.f63659i1.setTextAlign(Paint.Align.LEFT);
    }

    private void y() {
        this.f63674r = -1;
        this.f63676s = 0;
        this.f63670p3 = t(R.drawable.ic_star);
        this.f63683v3 = t(R.drawable.ic_sun);
        this.f63662m4 = t(R.drawable.ic_moon);
        this.f63663n4 = t(R.drawable.ic_clock_pointer);
        this.f63661k = 0.25f;
    }

    private boolean z(float f11, float f12, float f13) {
        return ((f11 <= 180.0f || f12 > 180.0f) && f11 < f12) ? f13 >= f11 && f13 <= f12 : f13 < f12 || f13 > f11;
    }

    public void M(int i11) {
        if (i11 == this.f63674r || i11 < 0 || i11 >= this.f63676s) {
            return;
        }
        this.f63674r = i11;
        invalidate();
    }

    public int N(int i11) {
        return (int) TypedValue.applyDimension(2, i11, this.f63669p2.getResources().getDisplayMetrics());
    }

    public void e() {
        this.f63674r = -1;
        this.f63676s = 0;
        invalidate();
    }

    public int getCurrentTimeNumbers() {
        return this.f63676s;
    }

    public int getSelectedCirqueEndTime() {
        int i11 = this.f63674r;
        if (i11 < 0 || i11 >= this.f63676s) {
            return 0;
        }
        float f11 = this.f63664o[i11];
        float f12 = this.f63666p[i11];
        return f11 > f12 ? a(f12) + 1440 : a(f12);
    }

    public int getSelectedCirqueStartTime() {
        int i11 = this.f63674r;
        if (i11 < 0 || i11 >= this.f63676s) {
            return 0;
        }
        return a(this.f63664o[i11]);
    }

    public int getSelectedPos() {
        return this.f63674r;
    }

    public List<b> getTimeCirques() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f63676s; i11++) {
            arrayList.add(new b(a(this.f63664o[i11]), a(this.f63666p[i11]), ""));
        }
        return arrayList;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        j(canvas);
        i(canvas);
        o(canvas);
        k(canvas);
        l(canvas);
        h(canvas);
        if (this.f63690y) {
            n(canvas);
        } else {
            r(canvas);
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
            int iF = f(260.0f);
            size = mode == Integer.MIN_VALUE ? Math.min(size, iF) : iF;
        }
        if (mode2 != 1073741824) {
            int iF2 = f(260.0f);
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(size2, iF2) : iF2;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f63650b = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        this.f63653c = measuredHeight;
        int iMin = Math.min(this.f63650b, measuredHeight);
        int i15 = (int) (iMin * 0.7307692f);
        this.f63654d = i15;
        this.f63657g = (iMin - i15) / 2;
        RectF rectF = this.f63660i2;
        int i16 = this.f63650b;
        int i17 = this.f63653c;
        rectF.set((i16 - i15) - r4, (i17 - i15) - r4, i16 + i15 + r4, i17 + i15 + r4);
        int i18 = this.f63657g;
        this.f63658i = (float) Math.toDegrees((i18 * 0.7f) / (this.f63654d + i18));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f11;
        int i11;
        boolean z11 = false;
        if (!this.f63680v || this.f63676s == 0) {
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
            if (!this.f63684v4 && !this.f63686w4 && !this.f63693z) {
                this.f63674r = -1;
            }
            if (this.f63665o4 != null && this.f63678t4 >= 0 && (i11 = this.f63674r) != -1) {
                int iA = a(this.f63664o[i11]);
                int iA2 = a(this.f63666p[this.f63674r]);
                float[] fArr = this.f63664o;
                int i12 = this.f63674r;
                if (fArr[i12] >= this.f63666p[i12]) {
                    iA2 += 1440;
                }
                this.f63665o4.a(iA, iA2, i12);
                this.f63665o4.e0(this.f63674r);
            }
            this.f63679u4 = false;
            this.f63684v4 = false;
            this.f63678t4 = -1;
            invalidate();
            return true;
        }
        this.f63673q4 = x11;
        this.f63675r4 = y11;
        double degrees = Math.toDegrees(Math.atan2(x11 - this.f63650b, this.f63653c - y11));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        }
        this.f63677s4 = Math.round(degrees);
        c(x11, y11);
        if (this.f63665o4 != null) {
            if (this.f63678t4 >= 0) {
                int iA3 = a(this.f63664o[this.f63674r]);
                int iA4 = a(this.f63666p[this.f63674r]);
                float[] fArr2 = this.f63664o;
                int i13 = this.f63674r;
                if (fArr2[i13] >= this.f63666p[i13]) {
                    iA4 += 1440;
                }
                this.f63665o4.b(iA3, iA4, i13, this.f63678t4);
            }
            if (this.f63678t4 != -1) {
                this.f63665o4.e0(this.f63674r);
            }
        }
        if (this.f63678t4 == -2 || this.f63684v4) {
            invalidate();
        }
        if (this.f63678t4 < 0) {
            return false;
        }
        this.f63686w4 = false;
        getParent().requestDisallowInterceptTouchEvent(true);
        if (B(this.f63673q4, this.f63675r4, x11, y11)) {
            this.f63686w4 = true;
            if (!this.f63685w) {
                return true;
            }
            if (this.f63679u4) {
                this.f63673q4 = x11;
                this.f63675r4 = y11;
                this.f63679u4 = false;
                this.f63684v4 = false;
                return true;
            }
            int i14 = this.f63678t4;
            if (i14 == 0) {
                O(x11, y11, true);
            } else if (i14 == 1) {
                O(x11, y11, false);
            } else {
                if (i14 == 2 && !this.f63671p4) {
                    int i15 = this.f63653c;
                    float f12 = this.f63675r4;
                    float f13 = i15 - f12;
                    float f14 = this.f63673q4;
                    int i16 = this.f63650b;
                    float f15 = f14 - i16;
                    double d11 = (f13 * x11) + (f15 * y11) + ((f12 * i16) - (i15 * f14));
                    float f16 = f15 * f15;
                    float f17 = -f13;
                    f11 = y11;
                    double degrees2 = Math.toDegrees(Math.atan2(d11 / Math.sqrt((f13 * f13) + f16), ((double) (((f15 * x11) + (f17 * y11)) + (((-f15) * this.f63650b) - (this.f63653c * f17)))) / Math.sqrt(f16 + (f17 * f17))));
                    float[] fArr3 = this.f63664o;
                    int i17 = this.f63674r;
                    float f18 = fArr3[i17];
                    float f19 = this.f63666p[i17];
                    float fB = b(f18, f19, true);
                    if (((double) f18) + degrees2 > 0.0d && ((double) f19) + degrees2 < 360.0d) {
                        float[] fArr4 = this.f63664o;
                        int i18 = this.f63674r;
                        float f21 = (float) (((double) fArr4[i18]) + degrees2);
                        fArr4[i18] = f21;
                        fArr4[i18] = (f21 + 360.0f) % 360.0f;
                        float[] fArr5 = this.f63666p;
                        float f22 = (float) (((double) fArr5[i18]) + degrees2);
                        fArr5[i18] = f22;
                        float f23 = (f22 + 360.0f) % 360.0f;
                        fArr5[i18] = f23;
                        int i19 = this.f63676s;
                        if (i19 > 1) {
                            if (degrees2 < 0.0d) {
                                float f24 = fArr5[((i18 - 1) + i19) % i19];
                                if (f18 == f24 || z(fArr4[i18], f18, f24)) {
                                    float[] fArr6 = this.f63664o;
                                    int i21 = this.f63674r;
                                    float f25 = this.f63661k;
                                    fArr6[i21] = f24 + f25;
                                    this.f63666p[i21] = ((f24 + f25) + fB) % 360.0f;
                                }
                            } else {
                                float f26 = fArr4[((i18 + 1) + i19) % i19];
                                if (f19 == f26 || z(f19, f23, f26)) {
                                    float[] fArr7 = this.f63666p;
                                    int i22 = this.f63674r;
                                    float f27 = this.f63661k;
                                    fArr7[i22] = f26 - f27;
                                    this.f63664o[i22] = (((f26 - f27) - fB) + 360.0f) % 360.0f;
                                }
                            }
                        }
                    } else {
                        I();
                    }
                    z11 = false;
                }
                this.f63671p4 = z11;
                this.f63673q4 = x11;
                this.f63675r4 = f11;
                invalidate();
            }
            f11 = y11;
            this.f63671p4 = z11;
            this.f63673q4 = x11;
            this.f63675r4 = f11;
            invalidate();
        }
        return true;
    }

    public void setDragAble(boolean z11) {
        this.f63685w = z11;
    }

    public void setEditMode(boolean z11) {
        this.f63693z = z11;
    }

    public void setEnable(boolean z11) {
        this.f63680v = z11;
    }

    public void setGreyMode(boolean z11) {
        this.f63680v = !z11;
        this.f63690y = z11;
        invalidate();
    }

    public void setOnTimeChanged(a aVar) {
        this.f63665o4 = aVar;
    }

    public void setRefreshOnCirqueChanged(boolean z11) {
        this.f63687x = z11;
    }

    public void setTimeCirques(List<b> list, int i11) {
        if (list == null || list.size() == 0) {
            return;
        }
        if (list.size() > 6) {
            list = list.subList(0, 6);
        }
        int size = list.size();
        this.f63676s = size;
        b bVar = (i11 < 0 || i11 >= size) ? null : list.get(i11);
        ArrayList arrayList = new ArrayList();
        arrayList.add(list.get(0));
        list.remove(0);
        for (int i12 = 0; i12 < this.f63676s - 1; i12++) {
            float fG = G(((b) arrayList.get(i12)).f63696c);
            float f11 = 360.0f;
            int i13 = -1;
            for (int i14 = 0; i14 < list.size(); i14++) {
                float fB = b(fG, G(list.get(i14).f63695b), false);
                if (f11 > fB) {
                    i13 = i14;
                    f11 = fB;
                }
            }
            arrayList.add(list.get(i13));
            list.remove(i13);
        }
        if (bVar != null) {
            int i15 = 0;
            while (true) {
                if (i15 >= this.f63676s) {
                    break;
                }
                if (((b) arrayList.get(i15)).equals(bVar)) {
                    i11 = i15;
                    break;
                }
                i15++;
            }
        }
        for (int i16 = 0; i16 < this.f63676s; i16++) {
            b bVar2 = (b) arrayList.get(i16);
            this.f63664o[i16] = G(bVar2.f63695b);
            this.f63666p[i16] = G(bVar2.f63696c);
            this.f63672q[i16] = bVar2.f63694a;
        }
        if (i11 >= 0 && i11 < arrayList.size()) {
            this.f63674r = i11;
        }
        invalidate();
    }

    public CircleScheduleEditView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleScheduleEditView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63649a = 95.0f;
        this.f63655e = new String[]{"00", "02", "04", "06", "08", "10", "12", "14", "16", "18", "20", "22", "24"};
        this.f63656f = new String[]{"12AM", ExifInterface.GPS_MEASUREMENT_2D, "4", "6AM", "8", "10", "12PM", ExifInterface.GPS_MEASUREMENT_2D, "4", "6PM", "8", "10"};
        this.f63664o = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.f63666p = new float[]{90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f};
        this.f63672q = new String[]{"", "", "", "", "", ""};
        this.f63674r = -1;
        this.f63676s = 0;
        this.f63680v = true;
        this.f63685w = true;
        this.f63687x = false;
        this.f63690y = false;
        this.f63693z = false;
        this.f63668p1 = new Rect();
        this.f63681v1 = new Rect();
        this.f63688x1 = new Rect();
        this.f63691y1 = new Rect();
        this.M1 = new Rect();
        this.V1 = new Rect();
        this.f63652b2 = new Rect();
        this.f63660i2 = new RectF();
        this.f63692y2 = getResources().getColor(R.color.schedule_yellow);
        this.V2 = getResources().getColor(R.color.camera_clip_manually_deleted_color);
        this.f63678t4 = -1;
        this.f63669p2 = context;
        w(attributeSet, i11);
        y();
        x();
    }

    public void setTimeCirque(b bVar, int i11) {
    }
}
