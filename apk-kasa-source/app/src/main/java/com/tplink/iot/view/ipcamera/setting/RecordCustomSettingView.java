package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.iot.view.ipcamera.setting.rb;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameranetwork.model.RecordPlanBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class RecordCustomSettingView extends View implements View.OnTouchListener {
    private Paint A;
    private SparseIntArray B;
    private SparseIntArray H;
    private GestureDetector I;
    private Map<Integer, d> L;
    private ArrayList<c> M;
    private int M1;
    private ArrayList<Integer> P;
    private Map<Integer, TreeSet<RecordPlanBean>> Q;
    private int V1;
    private Rect W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53570b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f53571b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53576g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f53577i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f53578i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f53579k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f53580o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String[] f53581p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f53582p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f53583p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String[] f53584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f53585r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f53586s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f53587v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f53588v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Paint f53589w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Paint f53590x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f53591x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Paint f53592y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private RecordPlanBean f53593y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Paint f53594z;

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f53604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecordPlanBean f53605b;

        public c(Rect rect, RecordPlanBean recordPlanBean) {
            this.f53604a = rect;
            this.f53605b = recordPlanBean;
        }
    }

    private class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f53607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Rect f53608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f53609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f53610d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f53611e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f53612f;

        public d(int i11, int i12, int i13, int i14, int i15) {
            this.f53607a = i11;
            this.f53609c = i14;
            this.f53610d = i12;
            this.f53611e = i13;
            this.f53608b = RecordCustomSettingView.this.z(RecordCustomSettingView.this.J(i12), RecordCustomSettingView.this.J(i13), i14);
            this.f53612f = i15;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f53607a != dVar.f53607a || this.f53609c != dVar.f53609c || this.f53610d != dVar.f53610d || this.f53611e != dVar.f53611e || this.f53612f != dVar.f53612f) {
                return false;
            }
            Rect rect = this.f53608b;
            Rect rect2 = dVar.f53608b;
            return rect != null ? rect.equals(rect2) : rect2 == null;
        }

        public int hashCode() {
            int i11 = this.f53607a * 31;
            Rect rect = this.f53608b;
            return ((((((((i11 + (rect != null ? rect.hashCode() : 0)) * 31) + this.f53609c) * 31) + this.f53610d) * 31) + this.f53611e) * 31) + this.f53612f;
        }
    }

    public RecordCustomSettingView(Context context) {
        super(context);
        this.f53578i1 = false;
        this.f53583p1 = true;
        this.f53588v1 = n00.a.d(AppContext.f64084c);
        K(context);
    }

    private void A(Canvas canvas) {
        int commonLeftDistance = getCommonLeftDistance();
        int commonTopDistance = getCommonTopDistance();
        int width = getWidth();
        int i11 = width - ((this.f53574e * 3) + this.f53585r);
        B(canvas);
        this.f53587v.setColor(ContextCompat.getColor(getContext(), R.color.schedule_week_color));
        int i12 = 0;
        while (true) {
            String[] strArr = this.f53584q;
            if (i12 >= strArr.length) {
                break;
            }
            String str = strArr[i12];
            int i13 = this.f53573d;
            float f11 = i12 * i13;
            if (this.f53588v1) {
                f11 = ((7 - i12) - 1) * i13;
            }
            F(canvas, str, this.f53570b, ((commonLeftDistance + f11) + (i13 / 2)) - a30.d.a(6, getContext()), (this.f53579k / 2) + (this.f53586s / 4.0f));
            i12++;
        }
        D(canvas, 0.0f, this.f53579k, width);
        this.f53587v.setColor(ContextCompat.getColor(getContext(), R.color.schedule_time_color));
        int i14 = 0;
        while (true) {
            String[] strArr2 = this.f53581p;
            if (i14 >= strArr2.length) {
                break;
            }
            String strB = strArr2[i14];
            float f12 = (this.f53572c * i14) + commonTopDistance;
            if (this.f53588v1) {
                strB = n00.a.b(strB);
            }
            F(canvas, strB, this.f53569a, this.f53574e, f12 + (this.f53586s / 4.0f));
            float f13 = commonLeftDistance;
            D(canvas, f13, f12, i11);
            if (i14 != this.f53581p.length - 1) {
                this.f53592y.setColor(ContextCompat.getColor(getContext(), i14 % 2 == 0 ? R.color.schedule_table_background_even : R.color.schedule_table_background_odd));
                int i15 = this.f53580o;
                canvas.drawRect(f13, i15 + f12, i11 + commonLeftDistance, (f12 + this.f53572c) - i15, this.f53592y);
            }
            i14++;
        }
        for (int i16 = 0; i16 <= this.f53584q.length; i16++) {
            G(canvas, getCommonLeftDistance() + (this.f53573d * i16), getCommonTopDistance(), this.f53572c * 24);
        }
    }

    private void B(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), this.f53579k, this.f53590x);
    }

    private void C(Canvas canvas) {
        if (this.W != null) {
            this.A.setColor(this.H.get(this.f53593y1.getRecordType()));
            canvas.drawRect(this.W, this.A);
        }
    }

    private void D(Canvas canvas, float f11, float f12, float f13) {
        canvas.drawLine(f11, f12, f11 + f13, f12, this.f53589w);
    }

    private void E(Canvas canvas) {
        this.M.clear();
        Iterator<Map.Entry<Integer, TreeSet<RecordPlanBean>>> it = this.Q.entrySet().iterator();
        while (it.hasNext()) {
            for (RecordPlanBean recordPlanBean : it.next().getValue()) {
                this.f53594z.setColor(this.B.get(recordPlanBean.getRecordType()));
                Rect rectZ = z(J(recordPlanBean.getStartTime()), J(recordPlanBean.getEndTime()), recordPlanBean.getDayIndex());
                this.M.add(new c(rectZ, recordPlanBean));
                canvas.drawRect(rectZ, this.f53594z);
            }
        }
    }

    private void F(Canvas canvas, String str, int i11, float f11, float f12) {
        this.f53587v.setTextSize(i11);
        canvas.drawText(str, f11, f12, this.f53587v);
    }

    private void G(Canvas canvas, float f11, float f12, float f13) {
        canvas.drawLine(f11, f12, f11, f12 + f13, this.f53589w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int I(float f11, float f12) {
        if (f11 - getCommonLeftDistance() < 0.0f || f11 - getCommonLeftDistance() > this.f53573d * 7 || f12 - getCommonTopDistance() < 0.0f || f12 - getCommonTopDistance() > this.f53572c * 24) {
            return -1;
        }
        int commonLeftDistance = (int) ((f11 - getCommonLeftDistance()) / this.f53573d);
        int commonTopDistance = ((int) ((f12 - getCommonTopDistance()) / this.f53572c)) + 1;
        if (this.f53588v1) {
            commonLeftDistance = (7 - commonLeftDistance) - 1;
        }
        return (commonLeftDistance * 24) + commonTopDistance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int J(int i11) {
        return ((int) (((((double) i11) * 1.0d) / 60.0d) * ((double) this.f53572c))) + getCommonTopDistance();
    }

    private void K(Context context) {
        this.f53569a = a30.d.a(12, context);
        this.f53570b = a30.d.a(14, context);
        this.f53574e = a30.d.a(9, context);
        this.f53575f = a30.d.a(8, context);
        this.f53585r = a30.d.a(28, context);
        this.f53576g = a30.d.a(56, context);
        this.f53577i = a30.d.a(88, context);
        this.f53579k = a30.d.a(28, context);
        this.f53580o = context.getResources().getDimensionPixelSize(R.dimen.common_divide_line_height);
        this.f53581p = context.getResources().getStringArray(R.array.hour_time);
        this.f53584q = context.getResources().getStringArray(R.array.week_day);
        Paint paint = new Paint();
        this.f53587v = paint;
        paint.setTextSize(this.f53569a);
        this.f53587v.setAntiAlias(true);
        this.f53586s = this.f53587v.getFontMetrics().bottom - this.f53587v.getFontMetrics().top;
        Paint paint2 = new Paint();
        this.f53589w = paint2;
        paint2.setColor(ContextCompat.getColor(context, R.color.schedule_divide_line_color));
        this.f53589w.setStrokeWidth(this.f53580o);
        Paint paint3 = new Paint();
        this.A = paint3;
        paint3.setStrokeWidth(a30.d.a(3, getContext()));
        this.A.setStyle(Paint.Style.STROKE);
        Paint paint4 = new Paint();
        this.f53590x = paint4;
        paint4.setColor(ContextCompat.getColor(context, R.color.pure_white));
        this.f53594z = new Paint();
        this.f53592y = new Paint();
        M();
    }

    private void L() {
        this.L.clear();
        int i11 = 1;
        for (int i12 = 0; i12 < 7; i12++) {
            for (int i13 = 0; i13 < 24; i13++) {
                int i14 = i13 * 60;
                this.L.put(Integer.valueOf(i11), new d(0, i14, i14 + 60, i12, 0));
                i11++;
            }
        }
    }

    private void M() {
        this.I = new GestureDetector(getContext(), new b());
        this.B = new SparseIntArray();
        this.H = new SparseIntArray();
        this.P = new ArrayList<>();
        this.M = new ArrayList<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.Q = linkedHashMap;
        linkedHashMap.put(1, new TreeSet());
        this.Q.put(2, new TreeSet<>());
        this.Q.put(3, new TreeSet<>());
        this.Q.put(4, new TreeSet<>());
        this.Q.put(5, new TreeSet<>());
        this.Q.put(6, new TreeSet<>());
        this.Q.put(0, new TreeSet<>());
        this.L = new HashMap();
        this.M1 = -1;
        this.f53582p0 = -1;
        this.f53591x1 = -1;
        this.f53571b1 = 1;
        this.W = null;
        this.B.put(1, ContextCompat.getColor(getContext(), R.color.playback_calender_mark_day));
        this.B.put(2, ContextCompat.getColor(getContext(), R.color.color_FF9419));
        this.H.put(1, ContextCompat.getColor(getContext(), R.color.record_plan_custom_timing_checked_bg));
        this.H.put(2, ContextCompat.getColor(getContext(), R.color.record_plan_custom_move_checked_bg));
    }

    private int N(int i11) {
        View.MeasureSpec.getMode(i11);
        return getSuggestedHeight();
    }

    private int O(int i11) {
        View.MeasureSpec.getMode(i11);
        View.MeasureSpec.getSize(i11);
        return View.MeasureSpec.getSize(Integer.MIN_VALUE);
    }

    private int getCommonLeftDistance() {
        return (this.f53574e * 2) + this.f53585r;
    }

    private int getCommonTopDistance() {
        return this.f53575f + this.f53579k;
    }

    private int getSuggestedHeight() {
        return View.MeasureSpec.getSize(Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(int i11, int i12, int i13, int i14, int i15, TreeSet<RecordPlanBean> treeSet) {
        boolean z11;
        RecordPlanBean next;
        TreeSet treeSet2 = new TreeSet();
        if (i15 == 0) {
            Iterator<RecordPlanBean> it = treeSet.iterator();
            while (it.hasNext()) {
                RecordPlanBean next2 = it.next();
                if (next2.getEndTime() > i11) {
                    if (next2.getStartTime() >= i12) {
                        break;
                    }
                    if (next2.getStartTime() >= i11 && next2.getEndTime() <= i12) {
                        it.remove();
                    } else if (next2.getStartTime() >= i11 && next2.contains(i12)) {
                        next2.setStartTime(i12);
                    } else {
                        if (!next2.contains(i11) || next2.getEndTime() > i12) {
                            it.remove();
                            treeSet2.add(new RecordPlanBean(next2.getRecordType(), next2.getDayIndex(), next2.getStartTime(), i11));
                            treeSet2.add(new RecordPlanBean(next2.getRecordType(), next2.getDayIndex(), i12, next2.getEndTime()));
                            break;
                        }
                        next2.setEndTime(i11);
                    }
                }
            }
        } else {
            RecordPlanBean recordPlanBean = new RecordPlanBean(i13, i14, i11, i12);
            Iterator<RecordPlanBean> it2 = treeSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                RecordPlanBean next3 = it2.next();
                if (next3.equals(recordPlanBean)) {
                    treeSet.remove(next3);
                    break;
                }
            }
            Iterator<RecordPlanBean> it3 = treeSet.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                next = it3.next();
                if (next.getRecordType() == i13) {
                    if (recordPlanBean.contains(next.getStartTime()) && recordPlanBean.contains(next.getEndTime())) {
                        it3.remove();
                    } else if (next.containsWithEqual(i11) && next.getEndTime() < i12) {
                        recordPlanBean.setStartTime(next.getStartTime());
                        it3.remove();
                    } else if (next.getStartTime() > i11 && next.containsWithEqual(i12)) {
                        recordPlanBean.setEndTime(next.getEndTime());
                        it3.remove();
                    } else if (next.containsWithEqual(i11) && next.containsWithEqual(i12)) {
                        z11 = next.equals(recordPlanBean);
                    } else if (!next.contains(i11)) {
                        next.contains(i12);
                    }
                } else if (recordPlanBean.containsWithEqual(next.getStartTime()) && recordPlanBean.containsWithEqual(next.getEndTime())) {
                    it3.remove();
                } else if (next.contains(i11) && !next.contains(i12)) {
                    it3.remove();
                    treeSet2.add(new RecordPlanBean(next.getRecordType(), next.getDayIndex(), next.getStartTime(), i11));
                } else if (!next.contains(i11) && next.contains(i12)) {
                    it3.remove();
                    treeSet2.add(new RecordPlanBean(next.getRecordType(), next.getDayIndex(), i12, next.getEndTime()));
                } else if (next.containsWithEqual(i11) && next.containsWithEqual(i12)) {
                    if (next.getStartTime() == i11 && next.getEndTime() == i12) {
                        it3.remove();
                    } else if (next.getStartTime() == i11 && next.getEndTime() != i12) {
                        next.setStartTime(i12);
                    } else if (next.getStartTime() == i11 || next.getEndTime() != i12) {
                        break;
                    } else {
                        next.setEndTime(i11);
                    }
                } else if (!next.contains(i11)) {
                    next.contains(i12);
                }
            }
            it3.remove();
            treeSet2.add(new RecordPlanBean(next.getRecordType(), next.getDayIndex(), next.getStartTime(), i11));
            treeSet2.add(new RecordPlanBean(next.getRecordType(), next.getDayIndex(), i12, next.getEndTime()));
            if (z11) {
                treeSet.add(recordPlanBean);
            }
        }
        if (treeSet2.size() != 0) {
            treeSet.addAll(treeSet2);
        }
        w();
    }

    private void w() {
        L();
        Iterator<Map.Entry<Integer, TreeSet<RecordPlanBean>>> it = this.Q.entrySet().iterator();
        while (it.hasNext()) {
            for (RecordPlanBean recordPlanBean : it.next().getValue()) {
                if (recordPlanBean.getStartTime() % 60 != 0 && recordPlanBean.getEndTime() % 60 != 0 && recordPlanBean.getStartTime() / 60 == recordPlanBean.getEndTime() / 60) {
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53607a |= 8;
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53612f = recordPlanBean.getRecordType() | this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53612f;
                } else if (recordPlanBean.getStartTime() % 60 == 0 && recordPlanBean.getEndTime() % 60 == 0) {
                    for (int startTime = recordPlanBean.getStartTime() / 60; startTime < recordPlanBean.getEndTime() / 60; startTime++) {
                        this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + startTime + 1)).f53607a |= 1;
                        this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + startTime + 1)).f53612f |= recordPlanBean.getRecordType();
                    }
                } else if (recordPlanBean.getStartTime() % 60 == 0 && recordPlanBean.getEndTime() % 60 != 0 && recordPlanBean.getStartTime() / 60 == recordPlanBean.getEndTime() / 60) {
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53607a |= 2;
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53612f = recordPlanBean.getRecordType() | this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53612f;
                } else if (recordPlanBean.getStartTime() % 60 == 0 && recordPlanBean.getEndTime() % 60 != 0 && recordPlanBean.getStartTime() / 60 != recordPlanBean.getEndTime() / 60) {
                    for (int startTime2 = recordPlanBean.getStartTime() / 60; startTime2 < recordPlanBean.getEndTime() / 60; startTime2++) {
                        this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + startTime2 + 1)).f53607a |= 1;
                        this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + startTime2 + 1)).f53612f |= recordPlanBean.getRecordType();
                    }
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getEndTime() / 60) + 1)).f53607a |= 2;
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getEndTime() / 60) + 1)).f53612f = recordPlanBean.getRecordType() | this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getEndTime() / 60) + 1)).f53612f;
                } else if (recordPlanBean.getStartTime() % 60 == 0 || recordPlanBean.getEndTime() % 60 != 0) {
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53607a |= 4;
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53612f |= recordPlanBean.getRecordType();
                    int startTime3 = recordPlanBean.getStartTime() / 60;
                    while (true) {
                        startTime3++;
                        if (startTime3 >= recordPlanBean.getEndTime() / 60) {
                            break;
                        }
                        this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + startTime3 + 1)).f53607a |= 1;
                        this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + startTime3 + 1)).f53612f |= recordPlanBean.getRecordType();
                    }
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getEndTime() / 60) + 1)).f53607a |= 2;
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getEndTime() / 60) + 1)).f53612f = recordPlanBean.getRecordType() | this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getEndTime() / 60) + 1)).f53612f;
                } else {
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53607a |= 4;
                    this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + (recordPlanBean.getStartTime() / 60) + 1)).f53612f |= recordPlanBean.getRecordType();
                    int startTime4 = recordPlanBean.getStartTime() / 60;
                    while (true) {
                        startTime4++;
                        if (startTime4 < recordPlanBean.getEndTime() / 60) {
                            this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + startTime4 + 1)).f53607a |= 1;
                            this.L.get(Integer.valueOf((recordPlanBean.getDayIndex() * 24) + startTime4 + 1)).f53612f |= recordPlanBean.getRecordType();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(boolean z11, int i11, d dVar) {
        if (dVar == null) {
            return;
        }
        if (dVar.f53607a != 0 && dVar.f53612f == this.f53571b1) {
            dVar.f53607a = 0;
        } else {
            dVar.f53607a = 1;
        }
        if (z11) {
            return;
        }
        y(i11, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(int i11, d dVar) {
        int i12 = dVar.f53607a;
        if (i12 == 0) {
            v(dVar.f53610d, dVar.f53611e, this.f53571b1, dVar.f53609c, 0, this.Q.get(Integer.valueOf(dVar.f53609c)));
        } else {
            if (i12 != 1) {
                return;
            }
            v(dVar.f53610d, dVar.f53611e, this.f53571b1, dVar.f53609c, 1, this.Q.get(Integer.valueOf(dVar.f53609c)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect z(int i11, int i12, int i13) {
        if (!this.f53588v1) {
            int commonLeftDistance = getCommonLeftDistance() + (this.f53573d * i13);
            int commonLeftDistance2 = getCommonLeftDistance();
            int i14 = this.f53573d;
            return new Rect(commonLeftDistance, i11, commonLeftDistance2 + (i13 * i14) + i14, i12);
        }
        int i15 = (7 - i13) - 1;
        int commonLeftDistance3 = getCommonLeftDistance() + (this.f53573d * i15);
        int commonLeftDistance4 = getCommonLeftDistance();
        int i16 = this.f53573d;
        return new Rect(commonLeftDistance3, i11, commonLeftDistance4 + (i15 * i16) + i16, i12);
    }

    public void H(boolean z11) {
        if (z11) {
            setOnTouchListener(this);
            setFocusable(true);
            setClickable(true);
            setLongClickable(true);
            return;
        }
        setOnTouchListener(null);
        setFocusable(false);
        setClickable(false);
        setLongClickable(false);
    }

    public ArrayList<RecordPlanBean> getAllRecordPlanBeans() {
        ArrayList<RecordPlanBean> arrayList = new ArrayList<>();
        Iterator<TreeSet<RecordPlanBean>> it = this.Q.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next());
        }
        return arrayList;
    }

    public int getCurrentRecordType() {
        return this.f53571b1;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        E(canvas);
        C(canvas);
        A(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            this.f53573d = ((viewGroup.getWidth() - (this.f53574e * 3)) - this.f53585r) / 7;
            this.f53572c = ((((viewGroup.getHeight() - (this.f53575f * 2)) - this.f53576g) - this.f53577i) - this.f53579k) / 24;
        }
        L();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(O(i11), N(i12));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.I.onTouchEvent(motionEvent);
    }

    public void setAllWeekRecordPlanByType(int i11) {
        int i12 = 1;
        if (i11 != 1 && i11 == 2) {
            i12 = 2;
        }
        ArrayList<RecordPlanBean> arrayList = new ArrayList<>();
        for (int i13 = 0; i13 < 7; i13++) {
            arrayList.add(new RecordPlanBean(i12, i13, 0, 1440));
        }
        setRecordPlanCustomBeans(arrayList);
    }

    public void setBatCam(boolean z11) {
        this.f53578i1 = z11;
    }

    public void setCurrentRecordType(int i11) {
        if (i11 == 1 || i11 == 2) {
            this.f53571b1 = i11;
        } else {
            this.f53571b1 = 1;
        }
    }

    public void setEnableLongClick(boolean z11) {
        this.f53583p1 = z11;
    }

    public void setMaxPeriodsNumOneDay(int i11) {
        this.M1 = i11;
    }

    public void setRecordPlanCustomBeans(ArrayList<RecordPlanBean> arrayList) {
        this.Q.get(0).clear();
        this.Q.get(1).clear();
        this.Q.get(2).clear();
        this.Q.get(3).clear();
        this.Q.get(4).clear();
        this.Q.get(5).clear();
        this.Q.get(6).clear();
        if (arrayList != null) {
            for (RecordPlanBean recordPlanBean : arrayList) {
                this.Q.get(Integer.valueOf(recordPlanBean.getDayIndex())).add(recordPlanBean);
            }
        }
        w();
        invalidate();
    }

    public RecordCustomSettingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f53578i1 = false;
        this.f53583p1 = true;
        this.f53588v1 = n00.a.d(AppContext.f64084c);
        K(context);
    }

    public RecordCustomSettingView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f53578i1 = false;
        this.f53583p1 = true;
        this.f53588v1 = n00.a.d(AppContext.f64084c);
        K(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b implements GestureDetector.OnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f53595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f53596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f53597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f53598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f53599e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f53600f;

        class a implements rb.i {
            a() {
            }

            @Override // com.tplink.iot.view.ipcamera.setting.rb.i
            public void a(String... strArr) {
                int iIntValue = (Integer.valueOf(strArr[0]).intValue() * 60) + Integer.valueOf(strArr[1]).intValue();
                int iIntValue2 = (Integer.valueOf(strArr[2]).intValue() * 60) + Integer.valueOf(strArr[3]).intValue();
                if (iIntValue >= iIntValue2) {
                    com.tplink.libbaseui.base.utils.f0.A((Activity) RecordCustomSettingView.this.getContext(), R.string.Mode_edit_time_pick_later);
                    return;
                }
                if (iIntValue <= RecordCustomSettingView.this.f53593y1.getStartTime() || iIntValue2 >= RecordCustomSettingView.this.f53593y1.getEndTime()) {
                    RecordCustomSettingView recordCustomSettingView = RecordCustomSettingView.this;
                    recordCustomSettingView.f53591x1 = recordCustomSettingView.f53593y1.getRecordType();
                    ((TreeSet) RecordCustomSettingView.this.Q.get(Integer.valueOf(RecordCustomSettingView.this.f53593y1.getDayIndex()))).remove(RecordCustomSettingView.this.f53593y1);
                    RecordCustomSettingView recordCustomSettingView2 = RecordCustomSettingView.this;
                    recordCustomSettingView2.v(iIntValue, iIntValue2, recordCustomSettingView2.f53591x1, RecordCustomSettingView.this.f53593y1.getDayIndex(), 1, (TreeSet) RecordCustomSettingView.this.Q.get(Integer.valueOf(RecordCustomSettingView.this.f53593y1.getDayIndex())));
                    RecordCustomSettingView.this.f53591x1 = -1;
                } else {
                    RecordCustomSettingView.this.f53593y1.setStartTime(iIntValue);
                    RecordCustomSettingView.this.f53593y1.setEndTime(iIntValue2);
                }
                RecordCustomSettingView.this.invalidate();
                RecordCustomSettingView.this.W = null;
            }

            @Override // com.tplink.iot.view.ipcamera.setting.rb.i
            public void b() {
                RecordCustomSettingView.this.W = null;
                RecordCustomSettingView.this.invalidate();
            }
        }

        /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.RecordCustomSettingView$b$b, reason: collision with other inner class name */
        class C0393b implements rb.j {
            C0393b() {
            }

            @Override // com.tplink.iot.view.ipcamera.setting.rb.j
            public void a(int i11) {
                RecordCustomSettingView.this.f53593y1.setRecordType(i11);
            }
        }

        private b() {
        }

        private void b() {
            if (this.f53597c) {
                RecordCustomSettingView recordCustomSettingView = RecordCustomSettingView.this;
                recordCustomSettingView.V1 = g(recordCustomSettingView.f53582p0, this.f53595a);
                this.f53597c = false;
            } else {
                this.f53596b = g(RecordCustomSettingView.this.f53582p0, this.f53595a);
                if ((RecordCustomSettingView.this.V1 & this.f53596b) == 4 || (RecordCustomSettingView.this.V1 & this.f53596b) == 8) {
                    this.f53599e = true;
                    RecordCustomSettingView.this.V1 = this.f53596b;
                }
            }
            if (this.f53599e) {
                RecordCustomSettingView recordCustomSettingView2 = RecordCustomSettingView.this;
                recordCustomSettingView2.x(false, recordCustomSettingView2.f53582p0, (d) RecordCustomSettingView.this.L.get(Integer.valueOf(RecordCustomSettingView.this.f53582p0)));
                this.f53599e = false;
            }
        }

        private void c(int i11, int i12) {
            RecordCustomSettingView.this.P.clear();
            int i13 = i11 - i12;
            int i14 = i13 > 0 ? i12 : i11;
            int i15 = i13 > 0 ? i11 : i12;
            if (i14 / 24 == i15 / 24) {
                if (i11 > i12) {
                    for (int i16 = i15 - 1; i16 >= i14; i16--) {
                        RecordCustomSettingView.this.P.add(Integer.valueOf(i16));
                    }
                    return;
                }
                while (true) {
                    i14++;
                    if (i14 > i15) {
                        return;
                    } else {
                        RecordCustomSettingView.this.P.add(Integer.valueOf(i14));
                    }
                }
            } else if ((i15 - i14) % 24 == 0) {
                if (i11 > i12) {
                    while (true) {
                        i15 -= 24;
                        if (i15 < i14) {
                            return;
                        } else {
                            RecordCustomSettingView.this.P.add(Integer.valueOf(i15));
                        }
                    }
                } else {
                    while (true) {
                        i14 += 24;
                        if (i14 > i15) {
                            return;
                        } else {
                            RecordCustomSettingView.this.P.add(Integer.valueOf(i14));
                        }
                    }
                }
            } else if (i11 > i12) {
                while (true) {
                    i15 -= 24;
                    if (i15 < i14) {
                        return;
                    }
                    if (i15 != i14) {
                        RecordCustomSettingView.this.P.add(Integer.valueOf(i15 - 1));
                    } else {
                        RecordCustomSettingView.this.P.add(Integer.valueOf(i15));
                    }
                }
            } else {
                while (true) {
                    i14 += 24;
                    if (i14 > i15) {
                        return;
                    }
                    if (i14 != i15) {
                        RecordCustomSettingView.this.P.add(Integer.valueOf(i14 + 1));
                    } else {
                        RecordCustomSettingView.this.P.add(Integer.valueOf(i14));
                    }
                }
            }
        }

        private String d(int i11) {
            return RecordCustomSettingView.this.getContext().getString(R.string.record_plan_custom_time_format, Integer.valueOf(i11));
        }

        private boolean e(int i11, int i12) {
            int i13 = i11 - i12;
            return (Math.abs(i13) == 1 || Math.abs(i13) == 24 || Math.abs(i13) == 23 || Math.abs(i13) == 25) ? false : true;
        }

        private int g(int i11, int i12) {
            if (i11 / 24 == i12 / 24) {
                return i12 - i11 > 0 ? 6 : 5;
            }
            if (i11 % 24 == i12 % 24) {
                return i12 - i11 > 0 ? 10 : 9;
            }
            return -1;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            this.f53599e = false;
            this.f53597c = true;
            this.f53598d = false;
            this.f53600f = false;
            int I = RecordCustomSettingView.this.I(motionEvent.getX(), motionEvent.getY());
            this.f53595a = I;
            if (I > -1) {
                RecordCustomSettingView.this.f53582p0 = I;
                this.f53598d = true;
                RecordCustomSettingView recordCustomSettingView = RecordCustomSettingView.this;
                recordCustomSettingView.x(true, recordCustomSettingView.f53582p0, (d) RecordCustomSettingView.this.L.get(Integer.valueOf(RecordCustomSettingView.this.f53582p0)));
            } else {
                RecordCustomSettingView.this.f53582p0 = -1;
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (RecordCustomSettingView.this.f53583p1) {
                if (this.f53598d) {
                    RecordCustomSettingView recordCustomSettingView = RecordCustomSettingView.this;
                    recordCustomSettingView.x(true, recordCustomSettingView.f53582p0, (d) RecordCustomSettingView.this.L.get(Integer.valueOf(RecordCustomSettingView.this.f53582p0)));
                    this.f53598d = false;
                }
                for (int i11 = 0; i11 < RecordCustomSettingView.this.M.size(); i11++) {
                    if (((c) RecordCustomSettingView.this.M.get(i11)).f53604a.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        RecordCustomSettingView recordCustomSettingView2 = RecordCustomSettingView.this;
                        recordCustomSettingView2.f53593y1 = ((c) recordCustomSettingView2.M.get(i11)).f53605b;
                        RecordCustomSettingView recordCustomSettingView3 = RecordCustomSettingView.this;
                        recordCustomSettingView3.W = ((c) recordCustomSettingView3.M.get(i11)).f53604a;
                        RecordCustomSettingView.this.invalidate();
                        rb rbVarK = new rb.h(RecordCustomSettingView.this.getContext()).j(rb.f54635y, 0, true, true).j(rb.A, 0, true, true).n(true).l(RecordCustomSettingView.this.f53593y1.getRecordType() == 1 ? 1 : 2, new C0393b()).m(new a()).k();
                        rbVarK.w(1, d(RecordCustomSettingView.this.f53593y1.getStartTime() / 60), d(RecordCustomSettingView.this.f53593y1.getStartTime() % 60));
                        rbVarK.w(2, d(RecordCustomSettingView.this.f53593y1.getEndTime() / 60), d(RecordCustomSettingView.this.f53593y1.getEndTime() % 60));
                        if (RecordCustomSettingView.this.f53578i1) {
                            rbVarK.s();
                        }
                        rbVarK.v();
                        rbVarK.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.setting.ba
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                com.tplink.libbaseui.base.utils.f0.m();
                            }
                        });
                    }
                }
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (this.f53598d && RecordCustomSettingView.this.f53582p0 > -1) {
                d dVar = (d) RecordCustomSettingView.this.L.get(Integer.valueOf(RecordCustomSettingView.this.f53582p0));
                if (dVar == null) {
                    return true;
                }
                RecordCustomSettingView recordCustomSettingView = RecordCustomSettingView.this;
                recordCustomSettingView.y(recordCustomSettingView.f53582p0, dVar);
                this.f53598d = false;
                this.f53600f = true;
            }
            int I = RecordCustomSettingView.this.I(motionEvent2.getX(), motionEvent2.getY());
            this.f53595a = I;
            if (I > -1 && I != RecordCustomSettingView.this.f53582p0) {
                if (RecordCustomSettingView.this.f53582p0 <= -1 || !e(RecordCustomSettingView.this.f53582p0, this.f53595a)) {
                    b();
                    RecordCustomSettingView recordCustomSettingView2 = RecordCustomSettingView.this;
                    recordCustomSettingView2.x(false, this.f53595a, (d) recordCustomSettingView2.L.get(Integer.valueOf(this.f53595a)));
                } else {
                    c(RecordCustomSettingView.this.f53582p0, this.f53595a);
                    for (int i11 = 0; i11 < RecordCustomSettingView.this.P.size(); i11++) {
                        RecordCustomSettingView recordCustomSettingView3 = RecordCustomSettingView.this;
                        recordCustomSettingView3.x(false, ((Integer) recordCustomSettingView3.P.get(i11)).intValue(), (d) RecordCustomSettingView.this.L.get(RecordCustomSettingView.this.P.get(i11)));
                    }
                    b();
                }
                RecordCustomSettingView.this.f53582p0 = this.f53595a;
                RecordCustomSettingView.this.invalidate();
                this.f53600f = false;
            }
            if (this.f53600f) {
                RecordCustomSettingView.this.invalidate();
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            d dVar;
            if (RecordCustomSettingView.this.I(motionEvent.getX(), motionEvent.getY()) <= -1 || RecordCustomSettingView.this.f53582p0 <= -1 || (dVar = (d) RecordCustomSettingView.this.L.get(Integer.valueOf(RecordCustomSettingView.this.f53582p0))) == null) {
                return true;
            }
            RecordCustomSettingView recordCustomSettingView = RecordCustomSettingView.this;
            recordCustomSettingView.y(recordCustomSettingView.f53582p0, dVar);
            RecordCustomSettingView.this.invalidate();
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }
    }
}
