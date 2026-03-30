package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.tplink.libbaseui.base.widget.colorbulb.ColorListView;
import com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView;
import java.util.Arrays;
import java.util.List;
import rz.f;
import rz.g;
import rz.i;
import t00.b;
import t00.c;

/* JADX INFO: loaded from: classes6.dex */
public class ColorPlateWrapView extends LinearLayout implements TPCircleColorView.b, ColorListView.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final List<Integer> f64933v = Arrays.asList(-11710977, -16719865, -11008, -378067, -640772);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPCircleColorView f64934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f64935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorListView f64936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f64937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64940g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64941i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64942k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f64943o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f64944p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f64945q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t00.a f64946r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f64947s;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ColorPlateWrapView.this.f64937d.isActivated()) {
                ColorPlateWrapView.this.setSelectedStatus(true);
                ColorPlateWrapView colorPlateWrapView = ColorPlateWrapView.this;
                colorPlateWrapView.setColor(colorPlateWrapView.f64940g);
            } else {
                ColorPlateWrapView.this.f64937d.setActivated(true);
                ColorPlateWrapView.this.setSelectedStatus(false);
                if (ColorPlateWrapView.this.f64946r != null) {
                    ColorPlateWrapView.this.f64946r.A6();
                }
            }
        }
    }

    public ColorPlateWrapView(Context context) {
        this(context, null);
    }

    private void setColorValueText(int i11) {
        if (this.f64934a.n()) {
            this.f64935b.setText(com.tplink.libbaseui.base.utils.b.l(i11));
        } else if (e()) {
            this.f64935b.setText(getContext().getString(i.common_off));
        } else {
            this.f64935b.setText("");
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void H8(int i11) {
        float[] fArr = new float[3];
        Color.colorToHSV(i11 | ViewCompat.MEASURED_STATE_MASK, fArr);
        int i12 = (int) fArr[0];
        int i13 = (int) (fArr[1] * 100.0f);
        c cVar = this.f64944p;
        if (cVar != null) {
            cVar.a(0, i12, i13);
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorListView.a
    public void a(int i11, int i12) {
        this.f64940g = i12;
        setColor(i12);
        if (this.f64944p != null) {
            H8(i12);
        }
        this.f64937d.setActivated(false);
    }

    public boolean e() {
        return this.f64937d.isActivated();
    }

    public int getHue() {
        if (this.f64937d.isActivated()) {
            return 0;
        }
        return this.f64943o ? this.f64938e : this.f64941i;
    }

    public int getSat() {
        if (this.f64937d.isActivated()) {
            return 0;
        }
        return this.f64943o ? this.f64939f : this.f64942k;
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void o3() {
        b bVar = this.f64945q;
        if (bVar != null) {
            bVar.ra(1, true);
        }
    }

    public void setButtonOffVisible(boolean z11) {
        this.f64937d.setVisibility(z11 ? 0 : 8);
    }

    public void setColor(int i11) {
        this.f64934a.setColor(i11 & 16777215);
        this.f64943o = true;
    }

    public void setOnColorUpdateListener(t00.a aVar) {
        this.f64946r = aVar;
    }

    public void setOnLightTypeSelectListener(b bVar) {
        this.f64945q = bVar;
    }

    public void setOnSampleLightStateCallback(c cVar) {
        this.f64944p = cVar;
    }

    public void setSelectedStatus(boolean z11) {
        this.f64934a.setSelectedStatus(z11);
        if (z11) {
            return;
        }
        setColorValueText(0);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void u5(int i11, boolean z11) {
        this.f64940g = i11;
        this.f64943o = z11;
        float[] fArr = new float[3];
        Color.colorToHSV((-16777216) | i11, fArr);
        int i12 = (int) fArr[0];
        this.f64938e = i12;
        int i13 = (int) (fArr[1] * 100.0f);
        this.f64939f = i13;
        setColorValueText(com.tplink.libbaseui.base.utils.b.a(i12, i13));
        t00.a aVar = this.f64946r;
        if (aVar != null) {
            aVar.F5(i11, z11);
        }
        this.f64937d.setActivated(false);
    }

    public ColorPlateWrapView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPlateWrapView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64943o = false;
        this.f64947s = new a();
        LayoutInflater.from(context).inflate(g.view_color_plate_wrap, (ViewGroup) this, true);
        TPCircleColorView tPCircleColorView = (TPCircleColorView) findViewById(f.color_picker_view);
        this.f64934a = tPCircleColorView;
        tPCircleColorView.setOnColorListener(this);
        ColorListView colorListView = (ColorListView) findViewById(f.color_list_view);
        this.f64936c = colorListView;
        colorListView.setOnColorListCheckedListener(this);
        this.f64936c.setColorPresets(f64933v);
        this.f64935b = (TextView) findViewById(f.tv_color_value);
        View viewFindViewById = findViewById(f.button_off);
        this.f64937d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f64947s);
    }

    public void setColor(int i11, int i12, int i13) {
        this.f64934a.setColor(i11 & 16777215);
        this.f64943o = false;
        this.f64941i = i12;
        this.f64942k = i13;
    }
}
