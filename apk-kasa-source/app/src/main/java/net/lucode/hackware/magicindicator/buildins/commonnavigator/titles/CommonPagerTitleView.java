package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public class CommonPagerTitleView extends FrameLayout implements pg0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f83427a;

    public interface a {
    }

    public interface b {
        void a(int i11, int i12, float f11, boolean z11);

        void b(int i11, int i12);

        void c(int i11, int i12);

        void d(int i11, int i12, float f11, boolean z11);
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    @Override // pg0.d
    public void a(int i11, int i12, float f11, boolean z11) {
        b bVar = this.f83427a;
        if (bVar != null) {
            bVar.a(i11, i12, f11, z11);
        }
    }

    @Override // pg0.d
    public void b(int i11, int i12) {
        b bVar = this.f83427a;
        if (bVar != null) {
            bVar.b(i11, i12);
        }
    }

    @Override // pg0.d
    public void c(int i11, int i12) {
        b bVar = this.f83427a;
        if (bVar != null) {
            bVar.c(i11, i12);
        }
    }

    @Override // pg0.d
    public void d(int i11, int i12, float f11, boolean z11) {
        b bVar = this.f83427a;
        if (bVar != null) {
            bVar.d(i11, i12, f11, z11);
        }
    }

    @Override // pg0.b
    public int getContentBottom() {
        return getBottom();
    }

    @Override // pg0.b
    public int getContentLeft() {
        return getLeft();
    }

    public a getContentPositionDataProvider() {
        return null;
    }

    @Override // pg0.b
    public int getContentRight() {
        return getRight();
    }

    @Override // pg0.b
    public int getContentTop() {
        return getTop();
    }

    public b getOnPagerTitleChangeListener() {
        return this.f83427a;
    }

    public void setContentView(View view) {
        setContentView(view, null);
    }

    public void setOnPagerTitleChangeListener(b bVar) {
        this.f83427a = bVar;
    }

    public void setContentView(View view, FrameLayout.LayoutParams layoutParams) {
        removeAllViews();
        if (view != null) {
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            addView(view, layoutParams);
        }
    }

    public void setContentView(int i11) {
        setContentView(LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) null), null);
    }

    public void setContentPositionDataProvider(a aVar) {
    }
}
