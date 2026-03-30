package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import pg0.b;
import pg0.d;
import rg0.a;

/* JADX INFO: loaded from: classes8.dex */
public class BadgePagerTitleView extends FrameLayout implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f83430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f83431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f83432c;

    public BadgePagerTitleView(Context context) {
        super(context);
        this.f83432c = true;
    }

    @Override // pg0.d
    public void a(int i11, int i12, float f11, boolean z11) {
        d dVar = this.f83430a;
        if (dVar != null) {
            dVar.a(i11, i12, f11, z11);
        }
    }

    @Override // pg0.d
    public void b(int i11, int i12) {
        d dVar = this.f83430a;
        if (dVar != null) {
            dVar.b(i11, i12);
        }
    }

    @Override // pg0.d
    public void c(int i11, int i12) {
        d dVar = this.f83430a;
        if (dVar != null) {
            dVar.c(i11, i12);
        }
        if (this.f83432c) {
            setBadgeView(null);
        }
    }

    @Override // pg0.d
    public void d(int i11, int i12, float f11, boolean z11) {
        d dVar = this.f83430a;
        if (dVar != null) {
            dVar.d(i11, i12, f11, z11);
        }
    }

    public View getBadgeView() {
        return this.f83431b;
    }

    @Override // pg0.b
    public int getContentBottom() {
        d dVar = this.f83430a;
        return dVar instanceof b ? ((b) dVar).getContentBottom() : getBottom();
    }

    @Override // pg0.b
    public int getContentLeft() {
        return this.f83430a instanceof b ? getLeft() + ((b) this.f83430a).getContentLeft() : getLeft();
    }

    @Override // pg0.b
    public int getContentRight() {
        return this.f83430a instanceof b ? getLeft() + ((b) this.f83430a).getContentRight() : getRight();
    }

    @Override // pg0.b
    public int getContentTop() {
        d dVar = this.f83430a;
        return dVar instanceof b ? ((b) dVar).getContentTop() : getTop();
    }

    public d getInnerPagerTitleView() {
        return this.f83430a;
    }

    public a getXBadgeRule() {
        return null;
    }

    public a getYBadgeRule() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        Object obj = this.f83430a;
        if (!(obj instanceof View) || this.f83431b == null) {
            return;
        }
        int[] iArr = new int[14];
        View view = (View) obj;
        iArr[0] = view.getLeft();
        iArr[1] = view.getTop();
        iArr[2] = view.getRight();
        iArr[3] = view.getBottom();
        d dVar = this.f83430a;
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            iArr[4] = bVar.getContentLeft();
            iArr[5] = bVar.getContentTop();
            iArr[6] = bVar.getContentRight();
            iArr[7] = bVar.getContentBottom();
        } else {
            for (int i15 = 4; i15 < 8; i15++) {
                iArr[i15] = iArr[i15 - 4];
            }
        }
        iArr[8] = view.getWidth() / 2;
        iArr[9] = view.getHeight() / 2;
        iArr[10] = iArr[4] / 2;
        iArr[11] = iArr[5] / 2;
        int i16 = iArr[6];
        iArr[12] = i16 + ((iArr[2] - i16) / 2);
        int i17 = iArr[7];
        iArr[13] = i17 + ((iArr[3] - i17) / 2);
    }

    public void setAutoCancelBadge(boolean z11) {
        this.f83432c = z11;
    }

    public void setBadgeView(View view) {
        if (this.f83431b == view) {
            return;
        }
        this.f83431b = view;
        removeAllViews();
        if (this.f83430a instanceof View) {
            addView((View) this.f83430a, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.f83431b != null) {
            addView(this.f83431b, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public void setInnerPagerTitleView(d dVar) {
        if (this.f83430a == dVar) {
            return;
        }
        this.f83430a = dVar;
        removeAllViews();
        if (this.f83430a instanceof View) {
            addView((View) this.f83430a, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.f83431b != null) {
            addView(this.f83431b, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public void setXBadgeRule(a aVar) {
    }

    public void setYBadgeRule(a aVar) {
    }
}
