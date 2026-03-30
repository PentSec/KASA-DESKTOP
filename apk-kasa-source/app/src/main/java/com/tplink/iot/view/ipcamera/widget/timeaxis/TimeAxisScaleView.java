package com.tplink.iot.view.ipcamera.widget.timeaxis;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class TimeAxisScaleView extends View {
    private int A;
    private ArrayList<int[]> A4;
    private int B;
    private ArrayList<int[]> B4;
    private ArrayList<int[]> C4;
    private ArrayList<int[]> D4;
    private ArrayList<int[]> E4;
    private ArrayList<int[]> F4;
    private ArrayList<int[]> G4;
    private int H;
    private ArrayList<int[]> H4;
    private a I;
    private ArrayList<int[]> I4;
    private int J4;
    private int K4;
    private float L;
    private Paint L4;
    private float M;
    private Date M1;
    private Paint M4;
    private Paint N4;
    private Paint O4;
    private int P;
    private boolean P4;
    private long Q;
    private boolean Q4;
    private boolean R4;
    private int S4;
    private int T4;
    private int V1;
    private Paint V2;
    private boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f55111b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f55112b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private float f55113b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f55115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f55116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f55117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f55118g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f55119i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f55120i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f55121i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f55122k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private Paint f55123m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private Paint f55124n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f55125o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private Paint f55126o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f55127p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f55128p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Paint f55129p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private float f55130p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private Paint f55131p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private int f55132p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f55133q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private ArrayList<int[]> f55134q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f55135r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private ArrayList<int[]> f55136r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String[] f55137s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private ArrayList<int[]> f55138s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private ArrayList<int[]> f55139t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private ArrayList<int[]> f55140u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int[] f55141v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private Paint f55142v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f55143v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private Paint f55144v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private ArrayList<int[]> f55145v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int[] f55146w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private ArrayList<int[]> f55147w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f55148x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Paint f55149x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f55150x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private ArrayList<int[]> f55151x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f55152y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private SimpleDateFormat f55153y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private ArrayList<String> f55154y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private ArrayList<int[]> f55155y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f55156z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private ArrayList<int[]> f55157z4;

    protected interface a {
        void a();
    }

    public TimeAxisScaleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55110a = TimeAxisScaleView.class.getSimpleName();
        this.f55111b = 1;
        this.f55114c = c.a(4.0f, getContext());
        this.f55115d = c.b(getContext())[0] - c.a(48.0f, getContext());
        this.f55116e = c.a(4.0f, getContext());
        this.f55117f = 14;
        this.f55118g = n00.a.d(AppContext.f64084c);
        this.I = null;
        this.R4 = false;
        this.S4 = 0;
        this.T4 = 0;
        j(context, attributeSet);
    }

    private void c(Canvas canvas, float f11, float f12, float f13, float f14, Paint paint) {
        canvas.drawRect(f11, f12, f13, f14, paint);
    }

    private void d(Canvas canvas, String str, float f11, float f12, Paint paint) {
        if (this.f55118g) {
            canvas.drawText(str, (this.f55156z - f11) - paint.measureText(str), f12, paint);
        } else {
            canvas.drawText(str, f11, f12, paint);
        }
    }

    private int getSuggestedHeight() {
        return Math.min(getMinimumHeight(), (int) (((double) (this.f55132p4 + this.f55142v1.getTextSize() + (this.P > 1 ? this.f55149x1.getTextSize() + this.f55114c : 0.0f))) + 0.5d));
    }

    private void j(Context context, AttributeSet attributeSet) {
        Resources resources;
        int i11;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.TimeAxisScaleView);
        this.f55119i = context.getResources().getIntArray(R.array.time_axis_line_num);
        this.f55122k = context.getResources().getIntArray(R.array.time_axis_line_num);
        this.f55125o = context.getResources().getIntArray(R.array.time_axis_line_num_25);
        this.f55127p = context.getResources().getIntArray(R.array.time_axis_ratio);
        if (c.c(context)) {
            resources = context.getResources();
            i11 = R.array.time_axis_vertical_line_height_land;
        } else {
            resources = context.getResources();
            i11 = R.array.time_axis_vertical_line_height_port;
        }
        this.f55133q = resources.getIntArray(i11);
        this.f55135r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(10, c.c(context) ? c.a(4.0f, context) : c.a(12.0f, context));
        this.f55137s = context.getResources().getStringArray(R.array.time_axis_hour_text);
        this.f55141v = context.getResources().getIntArray(R.array.time_axis_text_num);
        this.f55146w = context.getResources().getIntArray(R.array.time_axis_text_num);
        this.f55148x = context.getResources().getIntArray(R.array.time_axis_text_num_25);
        float f11 = typedArrayObtainStyledAttributes.getFloat(7, 4.0f);
        float f12 = typedArrayObtainStyledAttributes.getFloat(11, 64.0f);
        this.L = Math.max(4.0f, f11);
        this.M = Math.min(72.0f, f12);
        this.f55129p1 = new Paint();
        this.f55128p0 = typedArrayObtainStyledAttributes.getColor(20, ContextCompat.getColor(context, R.color.color_333333));
        this.f55112b1 = typedArrayObtainStyledAttributes.getColor(22, ContextCompat.getColor(context, R.color.color_999999));
        this.f55129p1.setColor(this.f55128p0);
        this.f55129p1.setStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(23, c.a(1.0f, context)));
        this.f55142v1 = new Paint();
        int color = typedArrayObtainStyledAttributes.getColor(24, ContextCompat.getColor(context, R.color.color_333333));
        this.f55120i1 = color;
        this.f55142v1.setColor(color);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(27, c.a(9.0f, context));
        this.f55121i2 = dimensionPixelOffset;
        this.f55142v1.setTextSize(dimensionPixelOffset);
        this.f55142v1.setAntiAlias(true);
        this.f55130p2 = this.f55142v1.getFontMetrics().descent - this.f55142v1.getFontMetrics().ascent;
        this.f55153y1 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        this.M1 = new Date();
        this.f55149x1 = new Paint();
        this.f55149x1.setColor(typedArrayObtainStyledAttributes.getColor(5, ContextCompat.getColor(context, R.color.color_333333)));
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, c.a(14.0f, context));
        this.V1 = dimensionPixelOffset2;
        this.f55149x1.setTextSize(dimensionPixelOffset2);
        this.f55149x1.setAntiAlias(true);
        this.f55113b2 = this.f55149x1.getFontMetrics().descent - this.f55149x1.getFontMetrics().ascent;
        this.J4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(17, 0);
        this.K4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(16, 0);
        this.V2 = new Paint();
        this.V2.setColor(typedArrayObtainStyledAttributes.getColor(14, ContextCompat.getColor(context, R.color.playback_time_axis_record)));
        this.f55144v3 = new Paint();
        this.f55144v3.setColor(typedArrayObtainStyledAttributes.getColor(12, ContextCompat.getColor(context, R.color.playback_time_axis_detect)));
        this.f55126o4 = new Paint();
        this.f55126o4.setColor(typedArrayObtainStyledAttributes.getColor(19, ContextCompat.getColor(context, R.color.playback_time_axis_ring_event)));
        this.f55131p3 = new Paint();
        this.f55131p3.setColor(typedArrayObtainStyledAttributes.getColor(28, ContextCompat.getColor(context, R.color.playback_time_axis_sound_detect)));
        this.f55123m4 = new Paint();
        this.f55123m4.setColor(typedArrayObtainStyledAttributes.getColor(8, ContextCompat.getColor(context, R.color.playback_time_axis_event_detect)));
        this.f55124n4 = new Paint();
        this.f55124n4.setColor(typedArrayObtainStyledAttributes.getColor(29, ContextCompat.getColor(context, R.color.playback_time_axis_user_behavior_detect)));
        this.f55143v2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, c.a(2.0f, context));
        this.f55150x2 = typedArrayObtainStyledAttributes.getBoolean(25, false);
        this.f55132p4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(15, c.d(56, context));
        int i12 = typedArrayObtainStyledAttributes.getInt(18, 1);
        this.P = i12;
        if (i12 > 1) {
            this.A = this.f55115d * i12;
        } else {
            this.A = c.a(600.0f, context);
        }
        Paint paint = new Paint();
        this.L4 = paint;
        paint.setColor(ContextCompat.getColor(context, R.color.pure_white));
        this.L4.setShadowLayer(c.a(3.0f, context), 0.0f, 0.0f, ContextCompat.getColor(context, R.color.pure_black));
        Paint paint2 = new Paint();
        this.M4 = paint2;
        paint2.setColor(ContextCompat.getColor(context, R.color.pure_white));
        this.M4.setShadowLayer(c.a(3.0f, context), 0.0f, 0.0f, ContextCompat.getColor(context, R.color.pure_black));
        this.N4 = new Paint();
        this.N4.setColor(typedArrayObtainStyledAttributes.getColor(2, ContextCompat.getColor(context, R.color.pure_white)));
        this.N4.setStyle(Paint.Style.FILL);
        this.O4 = new Paint();
        this.O4.setColor(typedArrayObtainStyledAttributes.getColor(3, ContextCompat.getColor(context, R.color.playback_time_axis_background)));
        this.O4.setStyle(Paint.Style.FILL);
        this.P4 = true;
        this.Q4 = true;
        this.f55154y2 = new ArrayList<>();
        this.f55134q4 = new ArrayList<>();
        this.f55136r4 = new ArrayList<>();
        this.f55138s4 = new ArrayList<>();
        this.f55139t4 = new ArrayList<>();
        this.f55140u4 = new ArrayList<>();
        this.f55145v4 = new ArrayList<>();
        this.f55147w4 = new ArrayList<>();
        this.f55151x4 = new ArrayList<>();
        this.f55155y4 = new ArrayList<>();
        this.f55157z4 = new ArrayList<>();
        this.A4 = new ArrayList<>();
        this.B4 = new ArrayList<>();
        this.C4 = new ArrayList<>();
        this.D4 = new ArrayList<>();
        this.E4 = new ArrayList<>();
        this.F4 = new ArrayList<>();
        this.G4 = new ArrayList<>();
        this.I4 = new ArrayList<>();
        this.H4 = new ArrayList<>();
        setZoomRatio(this.L);
        typedArrayObtainStyledAttributes.recycle();
    }

    private int m(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            qb0.a.f(this.f55110a, "UNSPECIFIED! please check axis view height mode!");
        } else if (mode == 1073741824) {
            return size;
        }
        return Math.min(size, getSuggestedHeight());
    }

    private int n(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            qb0.a.f(this.f55110a, "UNSPECIFIED! please check axis view width mode!");
            size = this.A;
        } else if (mode != 1073741824) {
            size = Math.min(size, this.A);
        }
        return (int) (((double) (this.L * size)) + 0.5d + ((double) (this.B * 2)));
    }

    private void o() {
        this.f55154y2.clear();
        int iH = h(this.L) - 1;
        int i11 = (((this.R4 ? 25 : 24) * 60) * this.P) / iH;
        int i12 = 0;
        int i13 = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < iH; i14++) {
            Formatter formatter = new Formatter();
            if (i12 >= 0) {
                formatter.format("%02d:%02d", Integer.valueOf(i12), Integer.valueOf(i13));
            } else {
                formatter.format("%02d:%02d", 0, Integer.valueOf(i13));
            }
            this.f55154y2.add(formatter.toString());
            formatter.close();
            float f11 = i11;
            i12 = (int) (i12 + (f11 / 60.0f));
            i13 = (int) (i13 + (f11 % 60.0f));
            if (i13 >= 60) {
                i12++;
                i13 -= 60;
            }
            if (this.R4 && !z11 && i12 == this.S4 + 1 && i13 == this.T4) {
                i12--;
                z11 = true;
            }
            if (this.P > 1 && i12 >= 24) {
                i12 = 0;
            }
        }
        if (this.f55118g) {
            this.f55154y2.add("٢٤:٠٠");
        } else {
            this.f55154y2.add("24:00");
        }
    }

    public void a() {
        this.f55151x4.clear();
        this.f55138s4.clear();
        this.f55139t4.clear();
        this.f55140u4.clear();
        this.f55145v4.clear();
        this.f55147w4.clear();
        this.f55157z4.clear();
        this.f55155y4.clear();
        this.A4.clear();
        this.B4.clear();
        this.C4.clear();
        this.D4.clear();
        this.E4.clear();
        this.I4.clear();
        this.H4.clear();
        this.F4.clear();
        this.G4.clear();
        invalidate();
    }

    public void b() {
        this.f55134q4.clear();
        this.f55136r4.clear();
        invalidate();
    }

    public int e(float f11, int i11) {
        int[] iArr = this.f55127p;
        int i12 = f11 < ((float) iArr[2]) ? i11 % 4 == 0 ? this.f55133q[0] : i11 % 2 == 0 ? this.f55133q[1] : this.f55133q[2] : f11 < ((float) iArr[3]) ? i11 % 12 == 0 ? this.f55133q[0] : i11 % 6 == 0 ? this.f55133q[1] : this.f55133q[2] : f11 < ((float) iArr[4]) ? i11 % 12 == 0 ? this.f55133q[0] : i11 % 6 == 0 ? this.f55133q[1] : this.f55133q[2] : f11 < ((float) iArr[5]) ? i11 % 12 == 0 ? this.f55133q[0] : i11 % 6 == 0 ? this.f55133q[1] : i11 % 3 == 0 ? this.f55133q[2] : this.f55133q[3] : (i11 % 60 == 0 || i11 % 30 == 0) ? this.f55133q[0] : (i11 % 15 == 0 || i11 % 5 == 0) ? this.f55133q[1] : this.f55133q[2];
        return c.a(i12, getContext());
    }

    public int f(float f11) {
        int i11 = 1;
        while (true) {
            if (i11 >= this.f55127p.length || f11 < r2[i11]) {
                break;
            }
            i11++;
        }
        return this.f55119i[i11 - 1] * this.P;
    }

    public int g(int i11) {
        int i12 = this.R4 ? 90000 : 86400;
        int i13 = this.H;
        if (i13 <= 0) {
            return 0;
        }
        long j11 = i12;
        int i14 = this.P;
        int i15 = (int) (((((long) i11) * j11) * ((long) i14)) / ((long) i13));
        if (this.f55118g) {
            i15 = (int) (((((long) (i13 - i11)) * j11) * ((long) i14)) / ((long) i13));
        }
        int iMin = Math.min(Math.max(i15, 0), i12 * this.P);
        if (iMin == 0) {
            return 0;
        }
        return iMin;
    }

    public ArrayList<int[]> getAntiTheftAlarmTimes() {
        return this.E4;
    }

    public ArrayList<int[]> getAreaIntrusionDetectTimes() {
        return this.f55140u4;
    }

    public ArrayList<int[]> getBabyCryDetectTimes() {
        return this.f55138s4;
    }

    public ArrayList<int[]> getBarkDetectTimes() {
        return this.A4;
    }

    public ArrayList<int[]> getCameraTamperDetectTimes() {
        return this.f55147w4;
    }

    public ArrayList<int[]> getGlassDetectTimes() {
        return this.C4;
    }

    public ArrayList<int[]> getLineCrossingDetectTimes() {
        return this.f55145v4;
    }

    public ArrayList<int[]> getMeowDetectTimes() {
        return this.B4;
    }

    public ArrayList<int[]> getMissRingEventTimes() {
        return this.G4;
    }

    public ArrayList<int[]> getMotionDetectTimes() {
        return this.f55136r4;
    }

    public ArrayList<int[]> getMotionDetectTimesV2() {
        return this.f55151x4;
    }

    public ArrayList<int[]> getPackageDeliverDetectTimes() {
        return this.I4;
    }

    public ArrayList<int[]> getPackagePickupDetectTimes() {
        return this.H4;
    }

    public ArrayList<int[]> getPersonDetectTimes() {
        return this.f55139t4;
    }

    public ArrayList<int[]> getPetDetectTimes() {
        return this.f55157z4;
    }

    public int getRecordAreaBottom() {
        return (this.f55152y - getPaddingBottom()) - this.K4;
    }

    public int getRecordAreaTop() {
        return getPaddingTop() + this.J4;
    }

    public ArrayList<int[]> getRecordTimes() {
        return this.f55134q4;
    }

    public long getReferenceDayInSeconds() {
        return this.Q;
    }

    public ArrayList<int[]> getRingEventTimes() {
        return this.F4;
    }

    public ArrayList<int[]> getSmokeDetectTimes() {
        return this.D4;
    }

    public int getValidLength() {
        return this.H;
    }

    public ArrayList<int[]> getVehicleDetectTimes() {
        return this.f55155y4;
    }

    public float getZoomRatio() {
        return this.L;
    }

    public int h(float f11) {
        int i11 = 1;
        while (true) {
            if (i11 >= this.f55127p.length || f11 < r2[i11]) {
                break;
            }
            i11++;
        }
        return ((this.f55141v[i11 - 1] - 1) * this.P) + 1;
    }

    public int i(int i11) {
        int i12 = this.R4 ? 90000 : 86400;
        long j11 = i11;
        int i13 = this.H;
        int i14 = (int) (((j11 * ((long) i13)) / ((long) i12)) / ((long) this.P));
        if (this.f55118g) {
            i14 = i13 - i14;
        }
        return Math.min(Math.max(i14, 0), this.H);
    }

    public boolean k(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public boolean l() {
        return this.W;
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x0afa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r30) {
        /*
            Method dump skipped, instruction units count: 2817
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisScaleView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        a aVar = this.I;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(n(i11), m(i12));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f55156z = i11;
        this.f55152y = i12;
        this.H = i11 - (this.B * 2);
    }

    public void setAntiTheftAlarmTimes(ArrayList<int[]> arrayList) {
        this.E4.clear();
        if (arrayList != null) {
            this.E4 = arrayList;
        }
        invalidate();
    }

    public void setAreaIntrusionDetectTimes(ArrayList<int[]> arrayList) {
        this.f55140u4.clear();
        if (arrayList != null) {
            this.f55140u4 = arrayList;
        }
        invalidate();
    }

    public void setBabyCryDetectTimes(ArrayList<int[]> arrayList) {
        this.f55138s4.clear();
        if (arrayList != null) {
            this.f55138s4 = arrayList;
        }
        invalidate();
    }

    public void setBarkDetectTimes(ArrayList<int[]> arrayList) {
        this.A4.clear();
        if (arrayList != null) {
            this.A4 = arrayList;
        }
        invalidate();
    }

    public void setBlankWidth(int i11) {
        this.B = i11;
    }

    public void setCameraTamperDetectTimes(ArrayList<int[]> arrayList) {
        this.f55147w4.clear();
        if (arrayList != null) {
            this.f55147w4 = arrayList;
        }
        invalidate();
    }

    public void setExitDst(boolean z11, int i11, int i12) {
        this.R4 = z11;
        this.S4 = i11;
        this.T4 = i12;
        this.f55119i = z11 ? this.f55125o : this.f55122k;
        this.f55141v = z11 ? this.f55148x : this.f55146w;
        o();
        requestLayout();
    }

    public void setGlassDetectTimes(ArrayList<int[]> arrayList) {
        this.C4.clear();
        if (arrayList != null) {
            this.C4 = arrayList;
        }
        invalidate();
    }

    public void setLineCrossingDetectTimes(ArrayList<int[]> arrayList) {
        this.f55145v4.clear();
        if (arrayList != null) {
            this.f55145v4 = arrayList;
        }
        invalidate();
    }

    public void setMaxZoomRatio(float f11) {
        if (f11 < 4.0f) {
            this.M = 4.0f;
        } else {
            this.M = Math.min(f11, 72.0f);
        }
    }

    public void setMeowDetectTimes(ArrayList<int[]> arrayList) {
        this.B4.clear();
        if (arrayList != null) {
            this.B4 = arrayList;
        }
        invalidate();
    }

    public void setMissRingEventTimes(ArrayList<int[]> arrayList) {
        this.G4.clear();
        if (arrayList != null) {
            this.G4 = arrayList;
        }
        invalidate();
    }

    public void setMotionDetectTimes(ArrayList<int[]> arrayList) {
        this.f55136r4.clear();
        if (arrayList != null) {
            this.f55136r4 = arrayList;
        }
        invalidate();
    }

    public void setMotionDetectTimesV2(ArrayList<int[]> arrayList) {
        this.f55151x4.clear();
        if (arrayList != null) {
            this.f55151x4 = arrayList;
        }
        invalidate();
    }

    public void setPackageDeliverDetectTimes(ArrayList<int[]> arrayList) {
        this.I4.clear();
        if (arrayList != null) {
            this.I4 = arrayList;
        }
        invalidate();
    }

    public void setPackagePickupDetectTimes(ArrayList<int[]> arrayList) {
        this.H4.clear();
        if (arrayList != null) {
            this.H4 = arrayList;
        }
        invalidate();
    }

    public void setPersonDetectTimes(ArrayList<int[]> arrayList) {
        this.f55139t4.clear();
        if (arrayList != null) {
            this.f55139t4 = arrayList;
        }
        invalidate();
    }

    public void setPetDetectTimes(ArrayList<int[]> arrayList) {
        this.f55157z4.clear();
        if (arrayList != null) {
            this.f55157z4 = arrayList;
        }
        invalidate();
    }

    public void setRecordDays(int i11) {
        if (this.P == i11) {
            return;
        }
        this.P = i11;
        if (i11 > 1) {
            this.A = this.f55115d * i11;
        } else {
            this.A = c.a(600.0f, getContext());
        }
        o();
        requestLayout();
    }

    public void setRecordTimes(ArrayList<int[]> arrayList) {
        this.f55134q4.clear();
        if (arrayList != null) {
            this.f55134q4 = arrayList;
        }
        invalidate();
    }

    public void setReferenceDayInSeconds(long j11) {
        this.Q = j11;
    }

    public void setRingEventTimes(ArrayList<int[]> arrayList) {
        this.F4.clear();
        if (arrayList != null) {
            this.F4 = arrayList;
        }
        invalidate();
    }

    public void setScaleViewListener(a aVar) {
        this.I = aVar;
    }

    public void setShowTimeAxis(boolean z11) {
        if (this.W != z11) {
            this.W = z11;
            invalidate();
        }
    }

    public void setSmokeDetectTimes(ArrayList<int[]> arrayList) {
        this.D4.clear();
        if (arrayList != null) {
            this.D4 = arrayList;
        }
        invalidate();
    }

    public void setVehicleDetectTimes(ArrayList<int[]> arrayList) {
        this.f55155y4.clear();
        if (arrayList != null) {
            this.f55155y4 = arrayList;
        }
        invalidate();
    }

    public void setZoomRatio(float f11) {
        float fMax = Math.max(4.0f, f11);
        this.L = fMax;
        this.L = Math.min(this.M, fMax);
        o();
        requestLayout();
    }

    public void setZoomScale(float f11) {
        setZoomRatio(this.L * f11);
    }

    public TimeAxisScaleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f55110a = TimeAxisScaleView.class.getSimpleName();
        this.f55111b = 1;
        this.f55114c = c.a(4.0f, getContext());
        this.f55115d = c.b(getContext())[0] - c.a(48.0f, getContext());
        this.f55116e = c.a(4.0f, getContext());
        this.f55117f = 14;
        this.f55118g = n00.a.d(AppContext.f64084c);
        this.I = null;
        this.R4 = false;
        this.S4 = 0;
        this.T4 = 0;
        j(context, attributeSet);
    }
}
