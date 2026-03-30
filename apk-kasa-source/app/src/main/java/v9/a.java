package v9;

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
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.timedatepicker.LoopView;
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
    private g A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoopView f91256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LoopView f91257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LoopView f91258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LoopView f91259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f91260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f91261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f91262g;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f91267q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f91268r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f91269s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f91263i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f91264k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f91265o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f91266p = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<String> f91270v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<String> f91271w = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<String> f91272x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<String> f91273y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    DateFormat f91274z = new SimpleDateFormat("d MMM", Locale.ENGLISH);

    /* JADX INFO: renamed from: v9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class C0765a implements v9.b {
        C0765a() {
        }

        @Override // v9.b
        public void M(int i11) {
            a.this.f91263i = i11;
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class b implements v9.b {
        b() {
        }

        @Override // v9.b
        public void M(int i11) {
            a.this.f91264k = i11;
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class c implements v9.b {
        c() {
        }

        @Override // v9.b
        public void M(int i11) {
            a.this.f91265o = i11;
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    class d implements v9.b {
        d() {
        }

        @Override // v9.b
        public void M(int i11) {
            a.this.f91266p = i11;
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f91280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g f91281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f91282c = 25;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f91283d = 2;

        public f(Context context, g gVar) {
            this.f91280a = context;
            this.f91281b = gVar;
        }

        public a e() {
            return new a(this);
        }

        public f f(int i11) {
            this.f91283d = i11;
            return this;
        }
    }

    /* JADX INFO: compiled from: DateTimePickerPopWindow.java */
    public interface g {
        void a(Date date);
    }

    public a(f fVar) {
        this.f91267q = fVar.f91280a;
        this.A = fVar.f91281b;
        this.f91268r = fVar.f91282c;
        this.f91269s = fVar.f91283d;
        i();
    }

    private String e(Date date) {
        return this.f91274z.format(date);
    }

    public static String g(int i11) {
        if (i11 >= 10) {
            return String.valueOf(i11);
        }
        return "0" + i11;
    }

    private void h() {
        this.f91263i = Calendar.getInstance().get(10) - 1;
        this.f91264k = Calendar.getInstance().get(12);
        this.f91265o = Calendar.getInstance().get(9);
        for (int i11 = 1; i11 <= 12; i11++) {
            this.f91270v.add(g(i11));
        }
        for (int i12 = 0; i12 < 60; i12++) {
            this.f91271w.add(g(i12));
        }
        for (int i13 = 0; i13 < this.f91269s; i13++) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, i13 * (-1));
            this.f91273y.add(e(calendar.getTime()));
        }
        this.f91272x.add("AM");
        this.f91272x.add("PM");
        this.f91256a.setDataList(this.f91270v);
        this.f91256a.setInitPosition(this.f91263i);
        this.f91257b.setDataList(this.f91271w);
        this.f91257b.setInitPosition(this.f91264k);
        this.f91258c.setDataList(this.f91272x);
        this.f91258c.setInitPosition(this.f91265o);
        this.f91259d.setDataList(this.f91273y);
        this.f91259d.setInitPosition(this.f91266p);
    }

    private void i() {
        View viewInflate = LayoutInflater.from(this.f91267q).inflate(j.layout_date_time_picker_new, (ViewGroup) null);
        this.f91261f = viewInflate;
        this.f91256a = (LoopView) viewInflate.findViewById(i.picker_hour);
        this.f91257b = (LoopView) this.f91261f.findViewById(i.picker_minute);
        this.f91258c = (LoopView) this.f91261f.findViewById(i.picker_meridian);
        this.f91259d = (LoopView) this.f91261f.findViewById(i.picker_date);
        this.f91256a.setTextSize(this.f91268r);
        this.f91257b.setTextSize(this.f91268r);
        this.f91258c.setTextSize(this.f91268r);
        this.f91259d.setTextSize(this.f91268r);
        this.f91260e = this.f91261f.findViewById(i.container_picker);
        this.f91262g = this.f91261f.findViewById(i.button_done);
        this.f91256a.setLoopListener(new C0765a());
        this.f91257b.setLoopListener(new b());
        this.f91258c.setLoopListener(new c());
        this.f91259d.setLoopListener(new d());
        h();
        this.f91261f.setOnClickListener(this);
        this.f91262g.setOnClickListener(this);
        setTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setAnimationStyle(q.FadeInPopWindow);
        setContentView(this.f91261f);
        setWidth(-1);
        setHeight(-1);
    }

    public void f() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(400L);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        translateAnimation.setAnimationListener(new e());
        this.f91260e.startAnimation(translateAnimation);
    }

    public void j(Activity activity) {
        if (activity != null) {
            setSoftInputMode(16);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            showAtLocation(activity.getWindow().getDecorView(), 80, 0, 0);
            translateAnimation.setDuration(400L);
            translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f91260e.startAnimation(translateAnimation);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != this.f91262g) {
            if (view == this.f91261f) {
                f();
                return;
            }
            return;
        }
        if (this.A != null) {
            try {
                String str = this.f91272x.get(this.f91265o);
                Calendar calendar = Calendar.getInstance();
                calendar.add(5, this.f91266p * (-1));
                int i11 = this.f91263i;
                int i12 = 0;
                calendar.set(10, i11 + 1 == 12 ? 0 : i11 + 1);
                calendar.set(12, this.f91264k);
                if (!"AM".equalsIgnoreCase(str)) {
                    i12 = 1;
                }
                calendar.set(9, i12);
                this.A.a(calendar.getTime());
            } catch (Exception e11) {
                r.c(a.class.getSimpleName(), e11.getMessage(), e11);
            }
        }
        f();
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
