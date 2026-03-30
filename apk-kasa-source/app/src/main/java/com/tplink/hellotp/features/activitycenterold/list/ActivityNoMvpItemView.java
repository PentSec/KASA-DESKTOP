package com.tplink.hellotp.features.activitycenterold.list;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView;
import com.tplink.hellotp.ui.mvp.c;
import fa.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityNoMvpItemView<VM extends b> extends AbstractEventNotificationItemView<c, com.tplink.hellotp.ui.mvp.b<c>, VM> {
    public ActivityNoMvpItemView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: d */
    public com.tplink.hellotp.ui.mvp.b<c> i1() {
        return new a();
    }

    public ActivityNoMvpItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ActivityNoMvpItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    class a implements com.tplink.hellotp.ui.mvp.b<c> {
        a() {
        }

        @Override // p4.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public void D1(c cVar) {
        }

        @Override // p4.a
        public void s4(boolean z11) {
        }
    }
}
