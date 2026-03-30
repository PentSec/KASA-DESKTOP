package com.tplink.hellotp.features.clientlist.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ClientCountView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f12446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f12447b;

    public ClientCountView(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f12446a = (TextView) findViewById(i.band_title);
        this.f12447b = (TextView) findViewById(i.client_num);
    }

    public void setBandTextView(String str) {
        this.f12446a.setText(str);
    }

    public void setClientNum(int i11) {
        try {
            this.f12447b.setText(String.valueOf(i11));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public ClientCountView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ClientCountView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
