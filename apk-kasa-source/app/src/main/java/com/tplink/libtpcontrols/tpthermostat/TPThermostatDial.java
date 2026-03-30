package com.tplink.libtpcontrols.tpthermostat;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.k;
import i60.b;

/* JADX INFO: loaded from: classes6.dex */
public class TPThermostatDial extends FrameLayout implements View.OnClickListener {
    private TextView A;
    private ImageView B;
    private ImageView H;
    private boolean I;
    private TextView L;
    private TextView M;
    private String M1;
    private TextView P;
    private TextView Q;
    private String V1;
    private TextView W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f69327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69328b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private TextView f69329b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private String f69330b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f69331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f69333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f69334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f69335g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f69336i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TextView f69337i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f69338i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f69339k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f69340o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f69341p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f69342p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private String f69343p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f69344q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f69345r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f69346s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f69347v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private String f69348v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f69349w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f69350x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private String f69351x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f69352y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private String f69353y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f69354z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f69355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f69356b;

        static {
            int[] iArr = new int[ThermostatHvacMode.values().length];
            f69356b = iArr;
            try {
                iArr[ThermostatHvacMode.HVAC_MODE_COOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69356b[ThermostatHvacMode.HVAC_MODE_ECO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69356b[ThermostatHvacMode.HVAC_MODE_HEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69356b[ThermostatHvacMode.HVAC_MODE_HEAT_COOL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69356b[ThermostatHvacMode.HVAC_MODE_OFF.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[TempScaleType.values().length];
            f69355a = iArr2;
            try {
                iArr2[TempScaleType.SCALE_TYPE_C.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f69355a[TempScaleType.SCALE_TYPE_F.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public TPThermostatDial(Context context) {
        super(context);
        this.f69331c = null;
        this.f69333e = 0.0f;
        this.f69341p = -13220789;
        this.f69346s = false;
        this.f69347v = -13220789;
        this.f69349w = -5789268;
        this.f69350x = -2136495700;
        this.f69354z = 288.0f;
        this.I = false;
        this.f69338i2 = -1;
    }

    private void a() {
        this.f69345r = (ImageView) findViewById(i.energy_saving_state_icon);
        this.A = (TextView) findViewById(i.havc_heat_target_temp);
        this.B = (ImageView) findViewById(i.increase_btn);
        this.H = (ImageView) findViewById(i.decrease_btn);
        this.L = (TextView) findViewById(i.havcmode_notice);
        this.M = (TextView) findViewById(i.havc_heatcool_tempreature_max);
        this.P = (TextView) findViewById(i.havc_heatcool_tempreature_min);
        this.Q = (TextView) findViewById(i.havc_heatcoolmode_select_notice);
        this.W = (TextView) findViewById(i.havc_heatcoolmode_heat_title);
        this.f69342p0 = (TextView) findViewById(i.havc_heatcoolmode_cool_title);
        this.f69329b1 = (TextView) findViewById(i.havc_off_title);
        this.f69337i1 = (TextView) findViewById(i.havc_eco_title);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float b(android.graphics.Point r12) {
        /*
            r11 = this;
            int r0 = r12.x
            float r0 = (float) r0
            float r1 = r11.f69335g
            float r0 = r0 - r1
            double r0 = (double) r0
            int r12 = r12.y
            float r12 = (float) r12
            float r2 = r11.f69336i
            float r12 = r12 - r2
            double r2 = (double) r12
            r4 = 0
            int r12 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r6 = 1127481344(0x43340000, float:180.0)
            if (r12 <= 0) goto L2a
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L2a
            double r2 = java.lang.Math.abs(r2)
            double r0 = r0 / r2
            double r0 = java.lang.Math.atan(r0)
            double r0 = java.lang.Math.toDegrees(r0)
            float r12 = (float) r0
            goto L8a
        L2a:
            r7 = 1119092736(0x42b40000, float:90.0)
            if (r12 <= 0) goto L3e
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 <= 0) goto L3e
            double r2 = r2 / r0
            double r0 = java.lang.Math.atan(r2)
            double r0 = java.lang.Math.toDegrees(r0)
            float r12 = (float) r0
            float r12 = r12 + r7
            goto L8a
        L3e:
            int r8 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r8 >= 0) goto L56
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 <= 0) goto L56
            double r0 = java.lang.Math.abs(r0)
            double r0 = r0 / r2
            double r0 = java.lang.Math.atan(r0)
            double r0 = java.lang.Math.toDegrees(r0)
            float r12 = (float) r0
            float r12 = r12 + r6
            goto L8a
        L56:
            r9 = 1132920832(0x43870000, float:270.0)
            if (r8 >= 0) goto L6a
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 >= 0) goto L6a
            double r2 = r2 / r0
            double r0 = java.lang.Math.atan(r2)
            double r0 = java.lang.Math.toDegrees(r0)
            float r12 = (float) r0
            float r12 = r12 + r9
            goto L8a
        L6a:
            r0 = 0
            if (r12 != 0) goto L73
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 >= 0) goto L73
        L71:
            r12 = r0
            goto L8a
        L73:
            if (r12 <= 0) goto L7b
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 != 0) goto L7b
            r12 = r7
            goto L8a
        L7b:
            if (r12 != 0) goto L83
            int r12 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r12 <= 0) goto L83
            r12 = r6
            goto L8a
        L83:
            if (r8 >= 0) goto L71
            int r12 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r12 != 0) goto L71
            r12 = r9
        L8a:
            float r0 = r11.f69354z
            r1 = 1135869952(0x43b40000, float:360.0)
            float r0 = r1 - r0
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            float r0 = r0 + r6
            float r12 = r12 - r0
            float r12 = r12 + r1
            float r12 = r12 % r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "11111 Finger Degree = "
            r0.append(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "aaaaa"
            android.util.Log.e(r1, r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.tpthermostat.TPThermostatDial.b(android.graphics.Point):float");
    }

    private int c(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void f(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(false);
        if (this.f69346s) {
            b(new Point((int) motionEvent.getX(), (int) motionEvent.getY()));
            int[] iArr = a.f69355a;
            throw null;
        }
    }

    private void g() {
        int[] iArr = a.f69355a;
        throw null;
    }

    private void h() {
        int[] iArr = a.f69355a;
        throw null;
    }

    private void i(Context context) {
        LayoutInflater.from(context).inflate(j.thermostat_dial_main, (ViewGroup) this, true);
        this.f69344q = findViewById(i.thermostat_dial_inner_view);
        this.f69331c = new Paint(1);
        this.f69334f = ((BitmapDrawable) ContextCompat.getDrawable(context, k.ic_current_temperature_bubble)).getBitmap();
        j();
        a();
        k();
    }

    private void j() {
        this.f69328b = c(20.0f);
        this.f69327a = c(2.0f);
        this.f69332d = c(30.0f);
        this.f69352y = c(2.0f);
        this.f69340o = c(3.0f);
    }

    private void k() {
        this.B.setOnClickListener(this);
        this.H.setOnClickListener(this);
        this.M.setOnClickListener(this);
        this.P.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (i.increase_btn == id2) {
            h();
        } else if (i.decrease_btn == id2) {
            g();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f69335g = getWidth() / 2.0f;
        this.f69336i = ((getHeight() + this.f69334f.getHeight()) - this.f69328b) / 2.0f;
        this.f69339k = ((getHeight() - this.f69334f.getHeight()) + this.f69328b) / 2.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r3) {
        /*
            r2 = this;
            boolean r0 = r2.isEnabled()
            if (r0 != 0) goto L8
            r3 = 0
            return r3
        L8:
            int r0 = r3.getAction()
            if (r0 == 0) goto L20
            r1 = 1
            if (r0 == r1) goto L1c
            r1 = 2
            if (r0 == r1) goto L18
            r1 = 3
            if (r0 == r1) goto L1c
            goto L23
        L18:
            r2.e(r3)
            goto L23
        L1c:
            r2.f(r3)
            goto L23
        L20:
            r2.d(r3)
        L23:
            boolean r3 = r2.f69346s
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.tpthermostat.TPThermostatDial.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAdapter(i60.a aVar) {
        this.f69344q.setVisibility(8);
    }

    public void setCoolModeTitle(String str) {
        this.f69348v1 = str;
    }

    public void setEcoModeTitle(String str) {
        this.f69351x1 = str;
    }

    public void setHeatCoolModeCoolTitle(String str) {
        this.f69330b2 = str;
    }

    public void setHeatCoolModeHeatTitle(String str) {
        this.V1 = str;
    }

    public void setHeatCoolModeTitle(String str) {
        this.M1 = str;
    }

    public void setHeatModeTitle(String str) {
        this.f69343p1 = str;
    }

    public void setOffModeTitle(String str) {
        this.f69353y1 = str;
    }

    public TPThermostatDial(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69331c = null;
        this.f69333e = 0.0f;
        this.f69341p = -13220789;
        this.f69346s = false;
        this.f69347v = -13220789;
        this.f69349w = -5789268;
        this.f69350x = -2136495700;
        this.f69354z = 288.0f;
        this.I = false;
        this.f69338i2 = -1;
        setWillNotDraw(false);
        i(context);
    }

    private void d(MotionEvent motionEvent) {
    }

    private void e(MotionEvent motionEvent) {
    }

    public void setListener(b bVar) {
    }

    public TPThermostatDial(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69331c = null;
        this.f69333e = 0.0f;
        this.f69341p = -13220789;
        this.f69346s = false;
        this.f69347v = -13220789;
        this.f69349w = -5789268;
        this.f69350x = -2136495700;
        this.f69354z = 288.0f;
        this.I = false;
        this.f69338i2 = -1;
    }
}
