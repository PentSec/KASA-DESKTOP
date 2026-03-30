package com.tplink.hellotp.features.clientlist.smartrouter.itemview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tplink.hellotp.features.clientlist.AbstractClientItemView;
import ma.a;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SRBlockedClientItemView extends AbstractClientItemView<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f12404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f12405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f12406c;

    public SRBlockedClientItemView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.clientlist.AbstractClientItemView
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(a aVar) {
        this.f12404a.setText(aVar.d());
        this.f12405b.setText(aVar.c());
        this.f12406c.setVisibility(0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f12404a = (TextView) findViewById(i.client_name);
        this.f12405b = (TextView) findViewById(i.device_mac);
        this.f12406c = findViewById(i.divider);
    }

    public SRBlockedClientItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SRBlockedClientItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
