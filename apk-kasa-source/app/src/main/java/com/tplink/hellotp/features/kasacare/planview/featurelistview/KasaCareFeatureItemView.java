package com.tplink.hellotp.features.kasacare.planview.featurelistview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.c;
import oh.a;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareFeatureItemView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView f17905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ImageView f17906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f17907c;

    public KasaCareFeatureItemView(Context context) {
        super(context);
    }

    private void y(ImageView imageView, String str) {
        c.u(imageView.getContext().getApplicationContext()).v(str).I0(imageView);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17905a = (TextView) findViewById(i.feature_title);
        this.f17906b = (ImageView) findViewById(i.feature_icon);
        this.f17907c = (TextView) findViewById(i.feature_description);
    }

    public void w(a aVar, boolean z11) {
        this.f17905a.setText(aVar.c());
        y(this.f17906b, aVar.b());
        if (z11) {
            if (aVar.a() == null) {
                this.f17907c.setVisibility(8);
            } else {
                this.f17907c.setVisibility(0);
                this.f17907c.setText(aVar.a());
            }
        }
    }

    public KasaCareFeatureItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KasaCareFeatureItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
