package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WeekdayPickerView extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f64779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f64781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f64782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f64783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f64784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f64785g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f64786i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f64787k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f64788o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f64789p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64790q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f64791r;

    public interface a {
        void a(int i11);
    }

    public WeekdayPickerView(@NonNull Context context) {
        super(context);
        this.f64779a = 0;
        this.f64780b = 0;
        this.f64791r = true;
    }

    private int a(int i11, int i12) {
        int i13 = 7 - i12;
        int i14 = (~b(i13)) & i11;
        int iB = i11 & b(i13);
        int iB2 = i14 & b(7);
        return ((iB & b(7)) << i12) | (iB2 >> (i13 % 7));
    }

    private int b(int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 |= 1 << i13;
        }
        return i12;
    }

    private int c(int i11, int i12) {
        int i13 = (~b(i12)) & i11;
        int iB = i11 & b(i12);
        int iB2 = i13 & b(7);
        return ((iB & b(7)) << ((7 - i12) % 7)) | (iB2 >> i12);
    }

    private void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.WeekdayPickerView);
        this.f64779a = typedArrayObtainStyledAttributes.getInt(rz.k.WeekdayPickerView_picker_style, 0);
        this.f64780b = typedArrayObtainStyledAttributes.getInt(rz.k.WeekdayPickerView_picker_first_day, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f64779a == 0) {
            if (com.tplink.libbaseui.base.core.m.i()) {
                LayoutInflater.from(context).inflate(rz.g.layout_parental_time_control_week_white_style_kasa, (ViewGroup) this, true);
            } else {
                LayoutInflater.from(context).inflate(rz.g.layout_parental_time_control_week_white_style, (ViewGroup) this, true);
            }
        } else if (com.tplink.libbaseui.base.core.m.i()) {
            LayoutInflater.from(context).inflate(rz.g.layout_parental_time_control_week_blue_style_kasa, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(context).inflate(rz.g.layout_parental_time_control_week_blue_style, (ViewGroup) this, true);
        }
        f();
        g();
        setDescriptionVisibility(true);
        k();
    }

    private void f() {
        this.f64781c = (TextView) findViewById(rz.f.tv_week1);
        this.f64782d = (TextView) findViewById(rz.f.tv_week2);
        this.f64783e = (TextView) findViewById(rz.f.tv_week3);
        this.f64784f = (TextView) findViewById(rz.f.tv_week4);
        this.f64785g = (TextView) findViewById(rz.f.tv_week5);
        this.f64786i = (TextView) findViewById(rz.f.tv_week6);
        this.f64787k = (TextView) findViewById(rz.f.tv_week7);
        this.f64781c.setOnClickListener(this);
        this.f64782d.setOnClickListener(this);
        this.f64783e.setOnClickListener(this);
        this.f64784f.setOnClickListener(this);
        this.f64785g.setOnClickListener(this);
        this.f64786i.setOnClickListener(this);
        this.f64787k.setOnClickListener(this);
        this.f64788o = (TextView) findViewById(rz.f.tv_description);
    }

    private void g() {
        List listAsList = Arrays.asList(this.f64781c, this.f64782d, this.f64783e, this.f64784f, this.f64785g, this.f64786i, this.f64787k);
        List listAsList2 = Arrays.asList(Integer.valueOf(rz.i.week_abbreviation_sunday), Integer.valueOf(rz.i.week_abbreviation_monday), Integer.valueOf(rz.i.week_abbreviation_tuesday), Integer.valueOf(rz.i.week_abbreviation_wednesday), Integer.valueOf(rz.i.week_abbreviation_thursday), Integer.valueOf(rz.i.week_abbreviation_friday), Integer.valueOf(rz.i.week_abbreviation_saturday));
        if (listAsList.size() == 7 && listAsList2.size() == 7) {
            for (int i11 = 0; i11 < 7; i11++) {
                ((TextView) listAsList.get(i11)).setText(((Integer) listAsList2.get((this.f64780b + i11) % 7)).intValue());
            }
        }
    }

    private void h(int i11) {
        int i12 = this.f64790q;
        boolean z11 = true;
        int i13 = 1 << i11;
        if ((i12 & i13) > 0) {
            this.f64790q = i12 ^ i13;
            z11 = false;
        } else {
            this.f64790q = i12 | i13;
        }
        i(i11, z11);
        k();
    }

    private void i(int i11, boolean z11) {
        switch (i11) {
            case 0:
                this.f64781c.setSelected(z11);
                break;
            case 1:
                this.f64782d.setSelected(z11);
                break;
            case 2:
                this.f64783e.setSelected(z11);
                break;
            case 3:
                this.f64784f.setSelected(z11);
                break;
            case 4:
                this.f64785g.setSelected(z11);
                break;
            case 5:
                this.f64786i.setSelected(z11);
                break;
            case 6:
                this.f64787k.setSelected(z11);
                break;
        }
    }

    private void j(int i11, boolean z11) {
        switch (i11) {
            case 0:
                this.f64781c.setClickable(z11);
                break;
            case 1:
                this.f64782d.setClickable(z11);
                break;
            case 2:
                this.f64783e.setClickable(z11);
                break;
            case 3:
                this.f64784f.setClickable(z11);
                break;
            case 4:
                this.f64785g.setClickable(z11);
                break;
            case 5:
                this.f64786i.setClickable(z11);
                break;
            case 6:
                this.f64787k.setClickable(z11);
                break;
        }
    }

    private void k() {
        if (this.f64791r) {
            this.f64788o.setText(zz.a.c(getContext(), getWeekDay()));
        }
    }

    private void setWeekdayTime(int i11) {
        for (int i12 = 0; i12 < 7; i12++) {
            boolean z11 = true;
            if (((1 << i12) & i11) <= 0) {
                z11 = false;
            }
            i(i12, z11);
        }
        this.f64790q = i11;
        k();
    }

    public int d(int i11) {
        int i12 = this.f64780b;
        return i11 - i12 > 0 ? c(this.f64790q, i11 - i12) : i11 - i12 < 0 ? a(this.f64790q, i12 - i11) : this.f64790q;
    }

    public int getWeekDay() {
        return d(this.f64780b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == rz.f.tv_week1) {
            h(0);
            a aVar = this.f64789p;
            if (aVar != null) {
                aVar.a(0);
                return;
            }
            return;
        }
        if (id2 == rz.f.tv_week2) {
            h(1);
            a aVar2 = this.f64789p;
            if (aVar2 != null) {
                aVar2.a(1);
                return;
            }
            return;
        }
        if (id2 == rz.f.tv_week3) {
            h(2);
            a aVar3 = this.f64789p;
            if (aVar3 != null) {
                aVar3.a(2);
                return;
            }
            return;
        }
        if (id2 == rz.f.tv_week4) {
            h(3);
            a aVar4 = this.f64789p;
            if (aVar4 != null) {
                aVar4.a(3);
                return;
            }
            return;
        }
        if (id2 == rz.f.tv_week5) {
            h(4);
            a aVar5 = this.f64789p;
            if (aVar5 != null) {
                aVar5.a(4);
                return;
            }
            return;
        }
        if (id2 == rz.f.tv_week6) {
            h(5);
            a aVar6 = this.f64789p;
            if (aVar6 != null) {
                aVar6.a(5);
                return;
            }
            return;
        }
        if (id2 == rz.f.tv_week7) {
            h(6);
            a aVar7 = this.f64789p;
            if (aVar7 != null) {
                aVar7.a(6);
            }
        }
    }

    public void setClickDisabled() {
        this.f64781c.setClickable(false);
        this.f64782d.setClickable(false);
        this.f64783e.setClickable(false);
        this.f64784f.setClickable(false);
        this.f64785g.setClickable(false);
        this.f64786i.setClickable(false);
        this.f64787k.setClickable(false);
    }

    public void setDescriptionVisibility(boolean z11) {
        this.f64791r = z11;
        this.f64788o.setVisibility(z11 ? 0 : 8);
    }

    public void setEnable(boolean z11, int i11) {
        setEnable(z11, i11, this.f64780b);
    }

    public void setEnableWeekDayTime(int i11, boolean z11) {
        for (int i12 = 0; i12 < 7; i12++) {
            if (((1 << i12) & i11) > 0) {
                j(i12, z11);
            }
        }
    }

    public void setOnWeekPickClick(a aVar) {
        this.f64789p = aVar;
    }

    public void setWeekDay(int i11) {
        setWeekDay(i11, this.f64780b);
    }

    public void setEnable(boolean z11, int i11, int i12) {
        int i13 = this.f64780b;
        if (i12 - i13 > 0) {
            i11 = a(i11, i12 - i13);
        } else if (i12 - i13 < 0) {
            i11 = c(i11, i13 - i12);
        }
        setEnableWeekDayTime(i11, z11);
    }

    public void setWeekDay(int i11, int i12) {
        int i13 = this.f64780b;
        if (i12 - i13 > 0) {
            i11 = a(i11, i12 - i13);
        } else if (i12 - i13 < 0) {
            i11 = c(i11, i13 - i12);
        }
        setWeekdayTime(i11);
    }

    public WeekdayPickerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64779a = 0;
        this.f64780b = 0;
        this.f64791r = true;
        e(context, attributeSet);
    }

    public WeekdayPickerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64779a = 0;
        this.f64780b = 0;
        this.f64791r = true;
        e(context, attributeSet);
    }
}
