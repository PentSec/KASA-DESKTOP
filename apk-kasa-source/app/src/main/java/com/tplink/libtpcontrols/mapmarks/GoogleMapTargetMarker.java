package com.tplink.libtpcontrols.mapmarks;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpcontrols.h;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;

/* JADX INFO: loaded from: classes6.dex */
public class GoogleMapTargetMarker extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f68856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CustomCircleView f68857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f68858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f68859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EditText f68860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f68861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68862g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68863i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68864k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f68865o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f68866p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f68867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68868r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f68869s;

    public GoogleMapTargetMarker(@NonNull Context context) {
        super(context);
        this.f68861f = 0.0f;
        this.f68862g = 0.0f;
        this.f68863i = 0;
        this.f68864k = 0;
        this.f68865o = 0.0f;
        this.f68866p = 0.0f;
        this.f68867q = false;
        this.f68868r = 1000;
        this.f68869s = 10;
        this.f68856a = context;
    }

    private void e(View view, Context context) {
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    private void f(Context context) {
        LayoutInflater.from(context).inflate(j.layout_map_target_marker, (ViewGroup) this, true);
        this.f68857b = (CustomCircleView) findViewById(i.home_yard);
        this.f68858c = findViewById(i.decrease_yard);
        this.f68859d = findViewById(i.increase_yard);
        this.f68860e = (EditText) findViewById(i.edit_yard);
        this.f68858c.setOnClickListener(new View.OnClickListener() { // from class: u50.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f90640a.g(view);
            }
        });
        this.f68859d.setOnClickListener(new View.OnClickListener() { // from class: u50.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f90641a.h(view);
            }
        });
        this.f68860e.setOnClickListener(new View.OnClickListener() { // from class: u50.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f90642a.i(view);
            }
        });
        this.f68860e.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: u50.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return this.f90643a.j(textView, i11, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        try {
            setYard(Integer.parseInt(this.f68860e.getText().toString()) - 1);
        } catch (NumberFormatException unused) {
            setYard(this.f68866p);
        }
        setEditYardMode(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        try {
            setYard(Integer.parseInt(this.f68860e.getText().toString()) + 1);
        } catch (NumberFormatException unused) {
            setYard(this.f68866p);
        }
        setEditYardMode(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        setEditYardMode(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean j(TextView textView, int i11, KeyEvent keyEvent) {
        if (6 == i11) {
            try {
                setYard(Integer.parseInt(this.f68860e.getText().toString()));
            } catch (NumberFormatException unused) {
                setYard(this.f68866p);
            }
            setEditYardMode(false);
        }
        return false;
    }

    private void k() {
        float f11;
        float f12 = this.f68865o;
        if (f12 > 0.0f) {
            float f13 = this.f68861f;
            if (f13 > 0.0f) {
                float f14 = this.f68862g;
                if (f14 > 0.0f) {
                    if (f13 > f14) {
                        f11 = this.f68864k;
                        f13 = f14;
                    } else {
                        f11 = this.f68863i;
                    }
                    float f15 = (f12 * f11) / f13;
                    CustomCircleView customCircleView = this.f68857b;
                    if (customCircleView != null) {
                        customCircleView.setCircleRadius(f15 / 2.0f);
                    }
                }
            }
        }
    }

    private void l(View view, Context context) {
        ((InputMethodManager) context.getSystemService("input_method")).showSoftInput(view, 2);
    }

    private void setEditYardMode(boolean z11) {
        if (!z11) {
            this.f68860e.setBackgroundResource(h.shape_full_dark_button);
            this.f68860e.setFocusable(false);
            this.f68860e.setFocusableInTouchMode(false);
            e(this.f68860e, this.f68856a);
            return;
        }
        this.f68860e.setBackgroundResource(h.shape_round_circle_button);
        this.f68860e.setFocusable(true);
        this.f68860e.setFocusableInTouchMode(true);
        this.f68860e.requestFocus();
        l(this.f68860e, this.f68856a);
    }

    private void setYard(float f11) {
        this.f68866p = this.f68865o;
        int i11 = this.f68869s;
        if (f11 < i11) {
            f11 = i11;
        }
        int i12 = this.f68868r;
        if (f11 > i12) {
            f11 = i12;
        }
        this.f68860e.setText(String.valueOf((int) f11));
        this.f68865o = f11;
        if (this.f68866p != f11) {
            k();
        }
    }

    public float getRangeYard() {
        return this.f68865o;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f68867q) {
            return;
        }
        this.f68867q = true;
        k();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        setMeasuredDimension(size, size2);
        this.f68863i = size;
        this.f68864k = size2;
    }

    public void setupValidateYardRange(int i11, int i12) {
        this.f68868r = i11;
        this.f68869s = i12;
    }

    public GoogleMapTargetMarker(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68861f = 0.0f;
        this.f68862g = 0.0f;
        this.f68863i = 0;
        this.f68864k = 0;
        this.f68865o = 0.0f;
        this.f68866p = 0.0f;
        this.f68867q = false;
        this.f68868r = 1000;
        this.f68869s = 10;
        this.f68856a = context;
        f(context);
    }

    public GoogleMapTargetMarker(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        this.f68861f = 0.0f;
        this.f68862g = 0.0f;
        this.f68863i = 0;
        this.f68864k = 0;
        this.f68865o = 0.0f;
        this.f68866p = 0.0f;
        this.f68867q = false;
        this.f68868r = 1000;
        this.f68869s = 10;
        this.f68856a = context;
        f(context);
    }
}
