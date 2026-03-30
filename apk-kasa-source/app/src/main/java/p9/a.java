package p9;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.PopupWindow;
import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.timerangepicker.timedatepicker.LoopView;
import com.tplink.hellotp.util.r;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import u7.i;
import u7.j;
import u7.q;

/* JADX INFO: compiled from: DateTimePickerPopWindow.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends PopupWindow implements View.OnClickListener {
    private boolean A;
    private g H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoopView f86325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LoopView f86326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LoopView f86327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LoopView f86328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f86329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f86330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f86331g;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f86336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f86337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f86338s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f86339v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f86332i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f86333k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f86334o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f86335p = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<String> f86340w = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<String> f86341x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<String> f86342y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<String> f86343z = new ArrayList();
    DateFormat B = new SimpleDateFormat("d MMM", Locale.ENGLISH);

    /* JADX INFO: renamed from: p9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class C0676a implements p9.b {
        C0676a() {
        }

        @Override // p9.b
        public void M(int i11) {
            Calendar calendarJ = a.this.j();
            Calendar calendar = Calendar.getInstance();
            if (calendarJ.getTimeInMillis() > calendar.getTimeInMillis()) {
                a.this.n(calendar);
            } else {
                a.this.f86332i = i11;
            }
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class b implements p9.b {
        b() {
        }

        @Override // p9.b
        public void M(int i11) {
            Calendar calendarJ = a.this.j();
            Calendar calendar = Calendar.getInstance();
            if (calendarJ.getTimeInMillis() > calendar.getTimeInMillis()) {
                a.this.n(calendar);
            } else {
                a.this.f86333k = i11;
            }
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class c implements p9.b {
        c() {
        }

        @Override // p9.b
        public void M(int i11) {
            Calendar calendarJ = a.this.j();
            Calendar calendar = Calendar.getInstance();
            if (calendarJ.getTimeInMillis() > calendar.getTimeInMillis()) {
                a.this.n(calendar);
            } else {
                a.this.f86334o = i11;
            }
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class d implements p9.b {
        d() {
        }

        @Override // p9.b
        public void M(int i11) {
            a.this.f86335p = i11;
            Calendar calendarJ = a.this.j();
            Calendar calendar = Calendar.getInstance();
            if (calendarJ.getTimeInMillis() > calendar.getTimeInMillis()) {
                a.this.n(calendar);
            }
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f86349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g f86350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f86351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f86352d = 25;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f86353e = 2;

        public f(Context context, g gVar) {
            this.f86349a = context;
            this.f86350b = gVar;
        }

        public a f() {
            return new a(this);
        }

        public f g(int i11) {
            this.f86353e = i11;
            return this;
        }

        public f h(long j11) {
            this.f86351c = j11;
            return this;
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    public interface g {
        void a(Date date);
    }

    public a(f fVar) {
        this.f86336q = fVar.f86349a;
        this.H = fVar.f86350b;
        this.f86337r = fVar.f86352d;
        this.f86338s = fVar.f86353e;
        this.f86339v = fVar.f86351c;
        m();
    }

    private String g(Date date) {
        return this.B.format(date);
    }

    public static String i(int i11) {
        if (i11 >= 10) {
            return String.valueOf(i11);
        }
        return "0" + i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Calendar j() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, this.f86335p * (-1));
        if (this.A) {
            calendar.set(11, this.f86325a.getSelectedItem());
        } else {
            String str = this.f86342y.get(this.f86327c.getSelectedItem());
            calendar.set(10, this.f86325a.getSelectedItem() + 1 == 12 ? 0 : this.f86325a.getSelectedItem() + 1);
            calendar.set(9, !"AM".equalsIgnoreCase(str) ? 1 : 0);
        }
        calendar.set(12, this.f86326b.getSelectedItem());
        return calendar;
    }

    private void k() {
        if (this.A) {
            for (int i11 = 0; i11 <= 23; i11++) {
                this.f86340w.add(i(i11));
            }
            return;
        }
        for (int i12 = 1; i12 <= 12; i12++) {
            this.f86340w.add(i(i12));
        }
    }

    private void l() {
        this.A = android.text.format.DateFormat.is24HourFormat(this.f86336q);
        Calendar calendar = Calendar.getInstance();
        long j11 = this.f86339v;
        if (j11 != 0) {
            calendar.setTimeInMillis(j11);
        }
        if (this.A) {
            this.f86332i = calendar.get(11);
        } else {
            this.f86332i = calendar.get(10) - 1;
        }
        this.f86333k = calendar.get(12);
        this.f86334o = calendar.get(9);
        k();
        for (int i11 = 0; i11 < 60; i11++) {
            this.f86341x.add(i(i11));
        }
        for (int i12 = 0; i12 < this.f86338s; i12++) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(5, i12 * (-1));
            this.f86343z.add(g(calendar2.getTime()));
        }
        this.f86335p = Calendar.getInstance().get(6) - calendar.get(6);
        this.f86342y.add("AM");
        this.f86342y.add("PM");
        this.f86325a.setDataList(this.f86340w);
        this.f86325a.setInitPosition(this.f86332i);
        this.f86326b.setDataList(this.f86341x);
        this.f86326b.setInitPosition(this.f86333k);
        this.f86327c.setDataList(this.f86342y);
        this.f86327c.setInitPosition(this.f86334o);
        if (this.A) {
            this.f86327c.setVisibility(8);
        }
        this.f86328d.setDataList(this.f86343z);
        this.f86328d.setInitPosition(this.f86335p);
    }

    private void m() {
        View viewInflate = LayoutInflater.from(this.f86336q).inflate(j.layout_date_time_picker, (ViewGroup) null);
        this.f86330f = viewInflate;
        this.f86325a = (LoopView) viewInflate.findViewById(i.picker_hour);
        this.f86326b = (LoopView) this.f86330f.findViewById(i.picker_minute);
        this.f86327c = (LoopView) this.f86330f.findViewById(i.picker_meridian);
        this.f86328d = (LoopView) this.f86330f.findViewById(i.picker_date);
        this.f86325a.setTextSize(this.f86337r);
        this.f86326b.setTextSize(this.f86337r);
        this.f86327c.setTextSize(this.f86337r);
        this.f86328d.setTextSize(this.f86337r);
        this.f86329e = this.f86330f.findViewById(i.container_picker);
        this.f86331g = this.f86330f.findViewById(i.button_done);
        this.f86325a.setLoopListener(new C0676a());
        this.f86326b.setLoopListener(new b());
        this.f86327c.setLoopListener(new c());
        this.f86328d.setLoopListener(new d());
        l();
        this.f86330f.setOnClickListener(this);
        this.f86331g.setOnClickListener(this);
        setTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setAnimationStyle(q.FadeInPopWindow);
        setContentView(this.f86330f);
        setWidth(-1);
        setHeight(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(Calendar calendar) {
        if (this.A) {
            this.f86332i = calendar.get(11);
        } else {
            this.f86332i = calendar.get(10) != 0 ? calendar.get(10) - 1 : 11;
            int i11 = calendar.get(9);
            this.f86334o = i11;
            this.f86327c.setSelectedItem(i11);
        }
        this.f86325a.setSelectedItem(this.f86332i);
        int i12 = calendar.get(12);
        this.f86333k = i12;
        this.f86326b.setSelectedItem(i12);
    }

    public void h() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(400L);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        translateAnimation.setAnimationListener(new e());
        this.f86329e.startAnimation(translateAnimation);
    }

    public void o(Activity activity) {
        if (activity != null) {
            setSoftInputMode(16);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            showAtLocation(activity.getWindow().getDecorView(), 80, 0, 0);
            translateAnimation.setDuration(400L);
            translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f86329e.startAnimation(translateAnimation);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != this.f86331g) {
            if (view == this.f86330f) {
                h();
            }
        } else {
            g gVar = this.H;
            if (gVar != null) {
                try {
                    gVar.a(j().getTime());
                } catch (Exception e11) {
                    r.c(a.class.getSimpleName(), e11.getMessage(), e11);
                }
            }
            h();
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            a.this.dismiss();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
