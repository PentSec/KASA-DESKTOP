package com.tplink.hellotp.features.rules.builder.schedulepickers.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.rules.builder.schedulepickers.TimePagerAdapter;
import com.tplink.smarthome.ScheduleTimePickerFragment;
import com.tplink.smarthome.model.TpTime;
import com.viewpagerindicator.CirclePageIndicator;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ScheduleTimePicker extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ImageView f20400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ImageView f20401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ViewPager f20402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TimePagerAdapter f20403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    FragmentActivity f20404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TpTime f20405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    CirclePageIndicator f20406g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f20407i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20408k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TimePagerAdapter.b f20409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f20410p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f20411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f20412r;

    public enum TimeEnum {
        SUNRISE,
        SUNSET,
        TIME
    }

    class a implements TimePagerAdapter.b {
        a() {
        }

        @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.TimePagerAdapter.b
        public void a() {
            if (ScheduleTimePicker.this.f20407i != null) {
                ScheduleTimePicker.this.f20407i.a();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ScheduleTimePicker.this.d() && ScheduleTimePicker.this.f20402c.getCurrentItem() > 0) {
                ScheduleTimePicker.this.h(r2.f20402c.getCurrentItem() - 1);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ScheduleTimePicker.this.d() && ScheduleTimePicker.this.f20402c.getCurrentItem() < 2) {
                ScheduleTimePicker scheduleTimePicker = ScheduleTimePicker.this;
                scheduleTimePicker.h(scheduleTimePicker.f20402c.getCurrentItem() + 1);
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20417a;

        static {
            int[] iArr = new int[TimeEnum.values().length];
            f20417a = iArr;
            try {
                iArr[TimeEnum.SUNRISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20417a[TimeEnum.SUNSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20417a[TimeEnum.TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface f {
        void a();

        void b();
    }

    public ScheduleTimePicker(Context context) {
        super(context);
        this.f20409o = new a();
        this.f20410p = new b();
        this.f20411q = new c();
        this.f20412r = new d();
        e(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        if (this.f20408k || this.f20402c.getCurrentItem() != 1) {
            return true;
        }
        f fVar = this.f20407i;
        if (fVar == null) {
            return false;
        }
        fVar.b();
        return false;
    }

    private void e(Context context) {
        if (context instanceof FragmentActivity) {
            this.f20404e = (FragmentActivity) context;
        }
    }

    private void f() {
        FragmentActivity fragmentActivity = this.f20404e;
        if (fragmentActivity == null) {
            return;
        }
        if (this.f20405f == null) {
            this.f20405f = TpTime.c(720L, fragmentActivity);
        }
        TimePagerAdapter timePagerAdapter = new TimePagerAdapter(this.f20404e, this.f20405f, "ScheduleTimePicker");
        this.f20403d = timePagerAdapter;
        this.f20402c.setAdapter(timePagerAdapter);
        this.f20402c.addOnPageChangeListener(this.f20410p);
        this.f20403d.f(this.f20409o);
        this.f20406g.setViewPager(this.f20402c);
        h(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i11) {
        this.f20402c.setCurrentItem(i11, false);
    }

    public void g(boolean z11) {
        this.f20408k = z11;
    }

    public ScheduleTimePickerFragment getScheduleTimeFragment() {
        return (ScheduleTimePickerFragment) this.f20403d.getItem(1);
    }

    public TpTime getTime() {
        TpTime tpTimeD = this.f20403d.d();
        this.f20405f = tpTimeD;
        return tpTimeD;
    }

    public TimeEnum getTimeType() {
        int currentItem = this.f20402c.getCurrentItem();
        return currentItem != 0 ? currentItem != 1 ? currentItem != 2 ? TimeEnum.TIME : TimeEnum.SUNSET : TimeEnum.TIME : TimeEnum.SUNRISE;
    }

    public void i(TimeEnum timeEnum, @Nullable TpTime tpTime) {
        int i11 = e.f20417a[timeEnum.ordinal()];
        if (i11 == 1) {
            h(0);
            return;
        }
        if (i11 == 2) {
            h(2);
            return;
        }
        if (i11 != 3) {
            h(1);
            return;
        }
        h(1);
        if (tpTime != null) {
            this.f20405f = tpTime;
            this.f20403d.g(tpTime);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20400a = (ImageView) findViewById(i.right_arrow);
        this.f20401b = (ImageView) findViewById(i.left_arrow);
        this.f20402c = (ViewPager) findViewById(i.time_pager);
        this.f20406g = (CirclePageIndicator) findViewById(i.indicator);
        this.f20400a.setOnClickListener(this.f20412r);
        this.f20401b.setOnClickListener(this.f20411q);
        f();
    }

    public void setListener(f fVar) {
        this.f20407i = fVar;
    }

    public void setViewPagerId(int i11) {
        this.f20402c.setId(i11);
        f();
    }

    public ScheduleTimePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20409o = new a();
        this.f20410p = new b();
        this.f20411q = new c();
        this.f20412r = new d();
        e(context);
    }

    public ScheduleTimePicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f20409o = new a();
        this.f20410p = new b();
        this.f20411q = new c();
        this.f20412r = new d();
        e(context);
    }

    class b implements ViewPager.OnPageChangeListener {
        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            int currentItem = ScheduleTimePicker.this.f20402c.getCurrentItem();
            if (currentItem == 0) {
                ScheduleTimePicker.this.f20401b.setVisibility(4);
                ScheduleTimePicker.this.f20400a.setVisibility(0);
            } else if (currentItem == 1) {
                ScheduleTimePicker.this.f20401b.setVisibility(0);
                ScheduleTimePicker.this.f20400a.setVisibility(0);
            } else {
                if (currentItem != 2) {
                    return;
                }
                ScheduleTimePicker.this.f20401b.setVisibility(0);
                ScheduleTimePicker.this.f20400a.setVisibility(4);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (i11 == 0) {
                ScheduleTimePicker.this.f20401b.setVisibility(4);
                ScheduleTimePicker.this.f20400a.setVisibility(0);
            } else if (i11 == 1) {
                ScheduleTimePicker.this.f20401b.setVisibility(0);
                ScheduleTimePicker.this.f20400a.setVisibility(0);
            } else if (i11 == 2) {
                ScheduleTimePicker.this.f20401b.setVisibility(0);
                ScheduleTimePicker.this.f20400a.setVisibility(4);
            }
            if (ScheduleTimePicker.this.f20407i != null) {
                ScheduleTimePicker.this.f20407i.a();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
