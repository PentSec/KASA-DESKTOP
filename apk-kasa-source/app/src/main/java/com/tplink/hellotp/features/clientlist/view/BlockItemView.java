package com.tplink.hellotp.features.clientlist.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import oa.a;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class BlockItemView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView f12443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f12444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f12445c;

    public BlockItemView(Context context) {
        super(context);
    }

    public void a(a aVar) {
        this.f12443a.setText(aVar.c());
        this.f12444b.setText(": " + aVar.b());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f12443a = (TextView) findViewById(i.device_name);
        this.f12444b = (TextView) findViewById(i.device_mac);
        this.f12445c = findViewById(i.root_view);
    }

    public BlockItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BlockItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
