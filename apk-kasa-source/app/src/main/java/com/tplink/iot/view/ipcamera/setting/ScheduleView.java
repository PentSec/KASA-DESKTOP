package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.databinding.LayoutScheduleViewBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleView extends LinearLayout {
    private b A;
    private final View.OnClickListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f53647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutScheduleViewBinding f53648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ObservableBoolean f53650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ObservableBoolean f53651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ObservableBoolean f53652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ObservableBoolean f53653g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f53654i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f53655k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ObservableField<String> f53656o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ObservableField<String> f53657p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ObservableInt f53658q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ObservableBoolean f53659r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f53660s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f53661v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f53662w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f53663x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f53664y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f53665z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.rl_schedule_always /* 2131367674 */:
                    if (ScheduleView.this.A != null) {
                        ScheduleView.this.A.A9();
                    }
                    break;
                case R.id.rl_schedule_custom /* 2131367675 */:
                    if (ScheduleView.this.A != null) {
                        ScheduleView.this.A.a3();
                    }
                    break;
                case R.id.rl_schedule_custom_option /* 2131367676 */:
                    if (ScheduleView.this.A != null) {
                        ScheduleView.this.A.Xa();
                    }
                    break;
                case R.id.rl_schedule_day /* 2131367677 */:
                    if (ScheduleView.this.A != null) {
                        ScheduleView.this.A.bc();
                    }
                    break;
                case R.id.rl_schedule_night /* 2131367678 */:
                    if (ScheduleView.this.A != null) {
                        ScheduleView.this.A.zc();
                    }
                    break;
            }
        }
    }

    interface b {
        void A9();

        void Xa();

        void a3();

        void bc();

        void zc();
    }

    public ScheduleView(Context context) {
        this(context, null);
    }

    private void d() {
        this.f53650d.set(false);
        this.f53651e.set(false);
        this.f53652f.set(false);
        this.f53653g.set(false);
    }

    private void e() {
        LayoutScheduleViewBinding layoutScheduleViewBinding = this.f53648b;
        if (layoutScheduleViewBinding != null) {
            layoutScheduleViewBinding.i(this.B);
            this.f53648b.d(this.f53650d);
            this.f53648b.f(this.f53651e);
            this.f53648b.h(this.f53652f);
            this.f53648b.e(this.f53653g);
            this.f53648b.o(this.f53656o);
            this.f53648b.m(this.f53657p);
            this.f53648b.j(this.f53658q);
            this.f53648b.l(this.f53659r);
            this.f53648b.f38035s.setText(this.f53665z);
            if (!this.f53661v) {
                this.f53648b.f38028i.setVisibility(8);
            }
            if (!this.f53662w) {
                this.f53648b.f38031p.setVisibility(8);
            }
            if (!this.f53663x) {
                this.f53648b.f38033q.setVisibility(8);
            }
            if (!this.f53664y) {
                this.f53653g.set(false);
                this.f53648b.f38029k.setVisibility(8);
            }
            String strA = com.tplink.libbaseui.base.utils.y.a(getContext(), 480);
            String strA2 = com.tplink.libbaseui.base.utils.y.a(getContext(), 1200);
            this.f53648b.f38039y.setText(getContext().getResources().getString(R.string.patrol_schedule_time, strA, strA2));
            this.f53648b.B.setText(getContext().getResources().getString(R.string.patrol_schedule_time, strA2, strA));
        }
    }

    private void f(String str) {
        String[] strArrSplit = str.split(SSLClient.COMMA);
        int i11 = Integer.parseInt(strArrSplit[1]);
        String[] strArrSplit2 = strArrSplit[0].split("-");
        int i12 = (Integer.parseInt(strArrSplit2[0].substring(0, 2)) * 60) + Integer.parseInt(strArrSplit2[0].substring(2, 4));
        int i13 = (Integer.parseInt(strArrSplit2[1].substring(0, 2)) * 60) + Integer.parseInt(strArrSplit2[1].substring(2, 4));
        this.f53654i = i12;
        this.f53655k = i13;
        String strA = com.tplink.libbaseui.base.utils.y.a(getContext(), i12);
        String strA2 = com.tplink.libbaseui.base.utils.y.a(getContext(), i13);
        this.f53656o.set(strA);
        this.f53657p.set(strA2);
        this.f53659r.set(i13 <= i12);
        this.f53658q.set(i11);
    }

    public void b() {
        d();
        this.f53650d.set(true);
    }

    public void c(String str) {
        d();
        this.f53649c = str;
        f(str);
        this.f53653g.set(true);
    }

    public String getCustomScheduleTime() {
        return this.f53649c;
    }

    public int getEndTime() {
        return this.f53655k;
    }

    public int getScheduleDays() {
        return this.f53658q.get();
    }

    public b getScheduleListener() {
        return this.A;
    }

    public int getStartTime() {
        return this.f53654i;
    }

    public void setCustomScheduleTime(String str) {
        this.f53649c = str;
    }

    public void setEnableStartTimeEqualEndTime(boolean z11) {
        this.f53660s = z11;
    }

    public void setScheduleListener(b bVar) {
        this.A = bVar;
    }

    public ScheduleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScheduleView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f53647a = "0900-1800,127";
        this.f53649c = "0900-1800,127";
        this.f53650d = new ObservableBoolean(false);
        this.f53651e = new ObservableBoolean(false);
        this.f53652f = new ObservableBoolean(false);
        this.f53653g = new ObservableBoolean(false);
        this.f53654i = 540;
        this.f53655k = 1080;
        this.f53656o = new ObservableField<>();
        this.f53657p = new ObservableField<>();
        this.f53658q = new ObservableInt(BR.liveTagVisible);
        this.f53659r = new ObservableBoolean(false);
        this.B = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ScheduleView);
        this.f53660s = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f53661v = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.f53662w = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f53663x = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.f53664y = typedArrayObtainStyledAttributes.getBoolean(1, true);
        this.f53665z = typedArrayObtainStyledAttributes.getResourceId(5, R.string.camera_alarm_when_motion_detected);
        typedArrayObtainStyledAttributes.recycle();
        this.f53648b = (LayoutScheduleViewBinding) DataBindingUtil.inflate((LayoutInflater) getContext().getSystemService("layout_inflater"), R.layout.layout_schedule_view, this, true);
        e();
    }
}
