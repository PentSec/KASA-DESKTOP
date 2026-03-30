package com.tplink.hellotp.features.device.detail.camera.livetimestamp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.text.SimpleDateFormat;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LiveTimestampView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SimpleDateFormat f13109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f13110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f13111c;

    public LiveTimestampView(Context context) {
        super(context);
    }

    private void w() {
        this.f13109a = new SimpleDateFormat("hh:mm", this.f13110b.getTextLocale());
    }

    public void A() {
        this.f13110b.setText(getResources().getString(p.kc_detail_live));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13110b = (TextView) findViewById(i.timestamp_text_view);
        View viewFindViewById = findViewById(i.background_view);
        this.f13111c = viewFindViewById;
        viewFindViewById.setLayoutParams(this.f13110b.getLayoutParams());
        w();
    }

    public void y(@Nullable String str) {
        this.f13110b.setText(str);
    }

    public LiveTimestampView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LiveTimestampView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
