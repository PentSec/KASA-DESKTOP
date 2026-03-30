package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import java.util.List;
import pg0.c;
import qg0.a;

/* JADX INFO: loaded from: classes8.dex */
public class TestPagerIndicator extends View implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f83393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f83396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f83397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<a> f83398f;

    public TestPagerIndicator(Context context) {
        super(context);
        this.f83396d = new RectF();
        this.f83397e = new RectF();
        b(context);
    }

    private void b(Context context) {
        Paint paint = new Paint(1);
        this.f83393a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f83394b = SupportMenu.CATEGORY_MASK;
        this.f83395c = -16711936;
    }

    @Override // pg0.c
    public void a(List<a> list) {
        this.f83398f = list;
    }

    public int getInnerRectColor() {
        return this.f83395c;
    }

    public int getOutRectColor() {
        return this.f83394b;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f83393a.setColor(this.f83394b);
        canvas.drawRect(this.f83396d, this.f83393a);
        this.f83393a.setColor(this.f83395c);
        canvas.drawRect(this.f83397e, this.f83393a);
    }

    @Override // pg0.c
    public void onPageScrolled(int i11, float f11, int i12) {
        List<a> list = this.f83398f;
        if (list == null || list.isEmpty()) {
            return;
        }
        a aVarA = mg0.a.a(this.f83398f, i11);
        a aVarA2 = mg0.a.a(this.f83398f, i11 + 1);
        RectF rectF = this.f83396d;
        rectF.left = aVarA.f87146a + ((aVarA2.f87146a - r1) * f11);
        rectF.top = aVarA.f87147b + ((aVarA2.f87147b - r1) * f11);
        rectF.right = aVarA.f87148c + ((aVarA2.f87148c - r1) * f11);
        rectF.bottom = aVarA.f87149d + ((aVarA2.f87149d - r1) * f11);
        RectF rectF2 = this.f83397e;
        rectF2.left = aVarA.f87150e + ((aVarA2.f87150e - r1) * f11);
        rectF2.top = aVarA.f87151f + ((aVarA2.f87151f - r1) * f11);
        rectF2.right = aVarA.f87152g + ((aVarA2.f87152g - r1) * f11);
        rectF2.bottom = aVarA.f87153h + ((aVarA2.f87153h - r7) * f11);
        invalidate();
    }

    public void setInnerRectColor(int i11) {
        this.f83395c = i11;
    }

    public void setOutRectColor(int i11) {
        this.f83394b = i11;
    }

    @Override // pg0.c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // pg0.c
    public void onPageSelected(int i11) {
    }
}
