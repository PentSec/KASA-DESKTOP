package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideItemWithTwoImages extends AbstractInstallItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView f20730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f20731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ImageView f20732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ImageView f20733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f20734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f20735f;

    public InstallGuideItemWithTwoImages(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(a aVar) {
        if (aVar == null || !(aVar instanceof g)) {
            return;
        }
        this.f20730a.setText(aVar.a());
        this.f20731b.setText(aVar.f());
        g gVar = (g) aVar;
        this.f20732c.setImageDrawable(ContextCompat.getDrawable(getContext(), gVar.g()));
        this.f20733d.setImageDrawable(ContextCompat.getDrawable(getContext(), gVar.i()));
        this.f20734e.setText(gVar.h());
        this.f20735f.setText(gVar.j());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20730a = (TextView) findViewById(u7.i.guide_title);
        this.f20731b = (TextView) findViewById(u7.i.guide_text);
        this.f20732c = (ImageView) findViewById(u7.i.guide_image_1);
        this.f20733d = (ImageView) findViewById(u7.i.guide_image_2);
        this.f20734e = (TextView) findViewById(u7.i.image_text_1);
        this.f20735f = (TextView) findViewById(u7.i.image_text_2);
    }

    public InstallGuideItemWithTwoImages(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstallGuideItemWithTwoImages(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
