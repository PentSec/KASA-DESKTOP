package com.tplink.hellotp.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.shaneui.wheelview.WheelView;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TimerTimePicker extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WheelView f22202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WheelView f22203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WheelView f22204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WheelView f22205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f22206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f22207f;

    class c implements View.OnTouchListener {
        c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class e implements View.OnTouchListener {
        e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class f implements View.OnTouchListener {
        f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public TimerTimePicker(Context context) {
        super(context);
        this.f22206e = null;
        this.f22207f = null;
    }

    private String f(String str) {
        return str == null ? "" : str.replaceAll(SSLClient.WHITE_SPACE, "");
    }

    @SuppressLint({"DefaultLocale"})
    private String[] g(int i11) {
        String[] strArr = new String[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = String.valueOf(i12);
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getRootViewDesc() {
        return String.format("%s, %s", String.format("%s %s", f(this.f22202a.getCurrentValue()), getContext().getString(p.text_hours)), String.format("%s %s", f(this.f22203b.getCurrentValue()), getContext().getString(p.text_minutes)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(WheelView wheelView, int i11, int i12) {
        this.f22202a.setContentDescription(String.format("%s %s", getContext().getString(p.talkback_time_picker_hour, f(this.f22202a.getCurrentValue())), getContext().getString(p.talkback_double_tap_scroll_tip)));
        setContentDescription(getRootViewDesc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(WheelView wheelView, int i11, int i12) {
        this.f22203b.setContentDescription(String.format("%s %s", getContext().getString(p.talkback_time_picker_minute, f(this.f22203b.getCurrentValue())), getContext().getString(p.talkback_double_tap_scroll_tip)));
        setContentDescription(getRootViewDesc());
    }

    public int getDelay() {
        return ((this.f22202a.getCurrentItem() * 60) + this.f22203b.getCurrentItem()) * 60;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.setImportantForAccessibility(this, 1);
        this.f22202a = (WheelView) findViewById(u7.i.timepicker_hour);
        this.f22203b = (WheelView) findViewById(u7.i.timepicker_min);
        this.f22205d = (WheelView) findViewById(u7.i.min_text);
        this.f22204c = (WheelView) findViewById(u7.i.hour_text);
        WheelView wheelView = (WheelView) findViewById(u7.i.filler_one);
        WheelView wheelView2 = (WheelView) findViewById(u7.i.filler_two);
        this.f22206e = g(24);
        this.f22207f = g(60);
        String[] strArr = {getResources().getString(p.text_min), "", "", "", ""};
        String[] strArr2 = {getResources().getString(p.runtime_unit_hours), "", "", ""};
        this.f22202a.setVisibleItems(5);
        this.f22203b.setVisibleItems(5);
        this.f22205d.setVisibleItems(5);
        this.f22204c.setVisibleItems(5);
        this.f22202a.setCyclic(true);
        this.f22203b.setCyclic(true);
        this.f22202a.setValueTextSize(24.0f);
        this.f22202a.setItemTextSize(24.0f);
        this.f22203b.setValueTextSize(24.0f);
        this.f22203b.setItemTextSize(24.0f);
        this.f22205d.setValueTextSize(20.0f);
        this.f22204c.setValueTextSize(20.0f);
        this.f22205d.setItemTextSize(24.0f);
        this.f22204c.setItemTextSize(24.0f);
        wheelView.setItemTextSize(24.0f);
        wheelView2.setItemTextSize(24.0f);
        this.f22203b.setDrawLeftTag(false);
        int[] iArr = {-1, -1996488705, 301989887};
        WheelView wheelView3 = this.f22202a;
        Resources resources = getResources();
        int i11 = u7.f.off_white;
        wheelView3.setShadowColor(resources.getColor(i11), iArr[1], getResources().getColor(i11));
        this.f22203b.setShadowColor(getResources().getColor(i11), iArr[1], getResources().getColor(i11));
        this.f22205d.setShadowColor(getResources().getColor(i11), iArr[1], getResources().getColor(i11));
        this.f22204c.setShadowColor(getResources().getColor(i11), iArr[1], getResources().getColor(i11));
        wheelView.setShadowColor(getResources().getColor(i11), iArr[1], getResources().getColor(i11));
        wheelView2.setShadowColor(getResources().getColor(i11), iArr[1], getResources().getColor(i11));
        WheelView wheelView4 = this.f22202a;
        Resources resources2 = getResources();
        int i12 = u7.h.timepicker_center_background;
        wheelView4.setCenterDrawable(resources2.getDrawable(i12));
        this.f22203b.setCenterDrawable(getResources().getDrawable(i12));
        this.f22205d.setCenterDrawable(getResources().getDrawable(i12));
        this.f22204c.setCenterDrawable(getResources().getDrawable(i12));
        wheelView.setCenterDrawable(getResources().getDrawable(i12));
        wheelView2.setCenterDrawable(getResources().getDrawable(i12));
        this.f22202a.setAdapter(new wd0.a(this.f22206e));
        this.f22202a.setImportantForAccessibility(1);
        this.f22203b.setAdapter(new wd0.a(this.f22207f));
        this.f22203b.setImportantForAccessibility(1);
        this.f22205d.setAdapter(new wd0.a(strArr));
        this.f22205d.setImportantForAccessibility(2);
        this.f22204c.setAdapter(new wd0.a(strArr2));
        this.f22204c.setImportantForAccessibility(2);
        wheelView.setImportantForAccessibility(2);
        wheelView2.setImportantForAccessibility(2);
        this.f22202a.p(new a());
        this.f22202a.o(new wd0.b() { // from class: com.tplink.hellotp.ui.m
            @Override // wd0.b
            public final void a(WheelView wheelView5, int i13, int i14) {
                this.f22601a.h(wheelView5, i13, i14);
            }
        });
        this.f22203b.p(new b());
        this.f22203b.o(new wd0.b() { // from class: com.tplink.hellotp.ui.n
            @Override // wd0.b
            public final void a(WheelView wheelView5, int i13, int i14) {
                this.f22626a.i(wheelView5, i13, i14);
            }
        });
        this.f22205d.setOnTouchListener(new c());
        this.f22204c.setOnTouchListener(new d());
        wheelView.setOnTouchListener(new e());
        wheelView2.setOnTouchListener(new f());
        setDelay(1800);
    }

    public void setDelay(int i11) {
        int i12 = i11 / 60;
        this.f22202a.setCurrentItem(i12 / 60);
        this.f22203b.setCurrentItem(i12 % 60);
    }

    public TimerTimePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22206e = null;
        this.f22207f = null;
    }

    public TimerTimePicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22206e = null;
        this.f22207f = null;
    }

    class a implements wd0.c {
        a() {
        }

        @Override // wd0.c
        public void b(WheelView wheelView) {
            TimerTimePicker.this.f22202a.announceForAccessibility(String.format("%s, %s %s", TimerTimePicker.this.getRootViewDesc(), TimerTimePicker.this.getContext().getString(p.talkback_time_picker_hour_only), TimerTimePicker.this.getContext().getString(p.talkback_double_tap_scroll_tip)));
        }

        @Override // wd0.c
        public void a(WheelView wheelView) {
        }
    }

    class b implements wd0.c {
        b() {
        }

        @Override // wd0.c
        public void b(WheelView wheelView) {
            TimerTimePicker.this.f22203b.announceForAccessibility(String.format("%s, %s %s", TimerTimePicker.this.getRootViewDesc(), TimerTimePicker.this.getContext().getString(p.talkback_time_picker_minute_only), TimerTimePicker.this.getContext().getString(p.talkback_double_tap_scroll_tip)));
        }

        @Override // wd0.c
        public void a(WheelView wheelView) {
        }
    }
}
