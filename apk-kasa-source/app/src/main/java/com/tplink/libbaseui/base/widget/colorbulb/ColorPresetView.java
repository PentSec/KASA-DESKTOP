package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.util.ArrayList;
import java.util.List;
import og0.b;
import rz.d;

/* JADX INFO: loaded from: classes6.dex */
public class ColorPresetView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<LightStateBean> f64976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorPointView f64977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ColorPointView> f64978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f64979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearLayout.LayoutParams f64980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f64982g;

    public interface a {
        void W();

        void a();

        void b(int i11, LightStateBean lightStateBean);

        void c(int i11, int i12, LightStateBean lightStateBean);
    }

    public ColorPresetView(Context context) {
        this(context, null);
    }

    private void c(Context context) {
        this.f64978c = new ArrayList();
        this.f64976a = new ArrayList();
        this.f64980e = new LinearLayout.LayoutParams(-2, -2);
    }

    public void a() {
        ColorPointView colorPointView = this.f64977b;
        if (colorPointView != null) {
            colorPointView.setSelectedStatus(false);
        }
        for (int i11 = 0; i11 < this.f64978c.size(); i11++) {
            this.f64978c.get(i11).setSelectedStatus(false);
        }
    }

    public void b() {
        if (getChildCount() > 2) {
            View childAt = getChildAt(2);
            if (childAt instanceof ColorPointView) {
                childAt.callOnClick();
            }
        }
    }

    public void d() {
        a();
        ColorPointView colorPointView = this.f64977b;
        if (colorPointView != null) {
            colorPointView.setSelectedStatus(true);
        }
        this.f64981f = -1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof ColorPointView) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            ColorPointView colorPointView = (ColorPointView) view;
            boolean zB = colorPointView.b();
            if (iIntValue == -1) {
                a aVar = this.f64979d;
                if (aVar != null) {
                    if (zB) {
                        aVar.a();
                        return;
                    } else {
                        aVar.W();
                        return;
                    }
                }
                return;
            }
            if (iIntValue < 0 || iIntValue >= this.f64978c.size()) {
                return;
            }
            a();
            colorPointView.setSelectedStatus(true);
            this.f64981f = iIntValue;
            a aVar2 = this.f64979d;
            if (aVar2 != null) {
                if (zB) {
                    aVar2.c(iIntValue, colorPointView.getInnerCircleColor(), this.f64976a.get(iIntValue));
                } else {
                    aVar2.b(iIntValue, this.f64976a.get(iIntValue));
                }
            }
        }
    }

    public synchronized void setColorPresets(List<LightStateBean> list, boolean z11) {
        int i11;
        ColorPointView colorPointView;
        removeAllViews();
        this.f64976a.clear();
        Context context = getContext();
        int iA = b.a(getContext(), 44.0d);
        Resources resources = getResources();
        int i12 = d.white;
        ColorPointView colorPointView2 = new ColorPointView(context, iA, resources.getColor(i12), getResources().getColor(i12));
        this.f64977b = colorPointView2;
        colorPointView2.setType(1);
        this.f64977b.setOnClickListener(this);
        this.f64977b.setTag(-1);
        if (z11) {
            addView(this.f64977b);
        }
        if (list != null && !list.isEmpty()) {
            this.f64976a.addAll(list);
            for (int i13 = 0; i13 < list.size(); i13++) {
                LightStateBean lightStateBean = list.get(i13);
                if (lightStateBean.getColorTemp() == 0) {
                    int iD = com.tplink.libbaseui.base.utils.b.d(lightStateBean);
                    Context context2 = getContext();
                    int iA2 = b.a(getContext(), 44.0d);
                    Resources resources2 = getResources();
                    int i14 = d.white;
                    colorPointView = new ColorPointView(context2, iA2, resources2.getColor(i14), getResources().getColor(i14), iD);
                } else {
                    colorPointView = new ColorPointView(getContext(), b.a(getContext(), 44.0d), getResources().getColor(d.white), com.tplink.libbaseui.base.utils.b.k(this.f64982g, lightStateBean.getColorTemp()));
                }
                colorPointView.setType(2);
                colorPointView.setOnClickListener(this);
                colorPointView.setTag(Integer.valueOf(i13));
                this.f64980e.leftMargin = b.a(getContext(), 10.0d);
                this.f64978c.add(colorPointView);
                addView(colorPointView, this.f64980e);
            }
            int i15 = this.f64981f;
            if (i15 != Integer.MAX_VALUE && (i11 = i15 + 1) >= 0 && i11 < getChildCount()) {
                View childAt = getChildAt(i11);
                if (childAt instanceof ColorPointView) {
                    ((ColorPointView) childAt).setSelectedStatus(true);
                }
            }
        }
    }

    public void setColorTempRange(int[] iArr) {
        this.f64982g = iArr;
    }

    public void setOnColorPresetCheckedListener(a aVar) {
        this.f64979d = aVar;
    }

    public ColorPresetView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPresetView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64981f = Integer.MAX_VALUE;
        this.f64982g = new int[]{2500, 6500};
        c(context);
    }
}
