package com.tplink.hellotp.features.activitycenterold.list.items.noeventplaceholder;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tplink.hellotp.features.activitycenterold.list.items.base.a;

/* JADX INFO: loaded from: classes3.dex */
public class NoEventPlaceHolderItemView extends RelativeLayout implements a<y9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    y9.a f11943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected i9.a f11944b;

    public NoEventPlaceHolderItemView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void c(y9.a aVar) {
        this.f11943a = aVar;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.a
    public void setDelegate(i9.a aVar) {
        this.f11944b = aVar;
    }

    public NoEventPlaceHolderItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public y9.a getViewModel() {
        return this.f11943a;
    }

    public NoEventPlaceHolderItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
