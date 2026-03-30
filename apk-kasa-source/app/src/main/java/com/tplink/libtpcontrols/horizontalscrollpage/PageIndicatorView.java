package com.tplink.libtpcontrols.horizontalscrollpage;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.List;
import wb0.a;

/* JADX INFO: loaded from: classes6.dex */
public class PageIndicatorView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f68781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<View> f68784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68787g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f68788i;

    public PageIndicatorView(Context context) {
        this(context, null);
    }

    private void a(Context context) {
        this.f68781a = context;
        setGravity(17);
        setOrientation(0);
        this.f68782b = a.a(context, this.f68782b);
        this.f68783c = a.a(context, this.f68783c);
    }

    public void setIndexOfIndicator(int i11) {
        this.f68785e = i11;
    }

    public void setIndicatorMargin(int i11) {
        this.f68783c = i11;
    }

    public void setIndicatorSize(int i11) {
        this.f68782b = i11;
    }

    public void setIndicatorVisible(boolean z11) {
        this.f68788i = z11;
    }

    public void setInvisibleResource(int i11) {
        if (this.f68781a.getResources().getDrawable(i11) != null) {
            this.f68786f = i11;
        }
    }

    public void setOnlineResource(int i11) {
        if (this.f68781a.getResources().getDrawable(i11) != null) {
            this.f68787g = i11;
        }
    }

    public void setSelectedPage(int i11) {
        if (this.f68784d != null) {
            for (int i12 = 0; i12 < this.f68784d.size(); i12++) {
                this.f68785e = i11;
                if (i12 == i11) {
                    this.f68784d.get(i12).setBackgroundResource(this.f68787g);
                } else {
                    this.f68784d.get(i12).setBackgroundResource(this.f68786f);
                }
            }
        }
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68781a = null;
        this.f68782b = 7;
        this.f68783c = 3;
        this.f68784d = null;
        this.f68785e = -1;
        this.f68786f = R.drawable.presence_invisible;
        this.f68787g = R.drawable.presence_online;
        this.f68788i = true;
        a(context);
    }
}
