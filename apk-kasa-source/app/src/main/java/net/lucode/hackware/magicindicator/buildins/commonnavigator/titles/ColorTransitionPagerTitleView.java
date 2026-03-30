package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import og0.a;

/* JADX INFO: loaded from: classes8.dex */
public class ColorTransitionPagerTitleView extends SimplePagerTitleView {
    public ColorTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, pg0.d
    public void a(int i11, int i12, float f11, boolean z11) {
        setTextColor(a.a(f11, this.f83429b, this.f83428a));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, pg0.d
    public void d(int i11, int i12, float f11, boolean z11) {
        setTextColor(a.a(f11, this.f83428a, this.f83429b));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, pg0.d
    public void b(int i11, int i12) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, pg0.d
    public void c(int i11, int i12) {
    }
}
