package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideItemWithFourImages extends AbstractInstallItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView f20711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f20712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f20713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ImageView f20714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ImageView f20715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ImageView f20716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ImageView f20717g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f20718i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f20719k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f20720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f20721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Button f20722q;

    public InstallGuideItemWithFourImages(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(a aVar) {
        this.f20711a.setText(aVar.a());
        this.f20712b.setText(aVar.f());
        this.f20722q.setText(aVar.e());
        this.f20714d.setImageDrawable(getContext().getResources().getDrawable(aVar.b()));
        if (aVar instanceof f) {
            f fVar = (f) aVar;
            Drawable drawable = getContext().getResources().getDrawable(fVar.o());
            Drawable drawable2 = getContext().getResources().getDrawable(fVar.m());
            Drawable drawable3 = getContext().getResources().getDrawable(fVar.i());
            this.f20715e.setImageDrawable(drawable);
            this.f20716f.setImageDrawable(drawable2);
            this.f20717g.setImageDrawable(drawable3);
            this.f20718i.setText(fVar.l());
            this.f20719k.setText(fVar.p());
            this.f20720o.setText(fVar.n());
            this.f20721p.setText(fVar.j());
            this.f20713c.setText(fVar.q());
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20711a = (TextView) findViewById(u7.i.guide_title);
        this.f20712b = (TextView) findViewById(u7.i.guide_text);
        this.f20713c = (TextView) findViewById(u7.i.sub_text);
        this.f20714d = (ImageView) findViewById(u7.i.guide_image);
        this.f20715e = (ImageView) findViewById(u7.i.guide_image_two);
        this.f20716f = (ImageView) findViewById(u7.i.guide_image_three);
        this.f20717g = (ImageView) findViewById(u7.i.guide_image_four);
        this.f20718i = (TextView) findViewById(u7.i.image_one_desc);
        this.f20719k = (TextView) findViewById(u7.i.image_two_desc);
        this.f20720o = (TextView) findViewById(u7.i.image_three_desc);
        this.f20721p = (TextView) findViewById(u7.i.image_four_desc);
        this.f20722q = (Button) findViewById(u7.i.install_guide_next_button);
    }

    public InstallGuideItemWithFourImages(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstallGuideItemWithFourImages(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
