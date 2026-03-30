package com.tplink.hellotp.features.activitycenterold.list.items.appinformationitem;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import u7.i;
import u7.l;

/* JADX INFO: loaded from: classes3.dex */
public class AppInformationNotificationItemView extends AbstractEventNotificationItemView<c, b<c>, fa.a> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f11841o;

    public AppInformationNotificationItemView(Context context) {
        super(context);
    }

    private void w() {
        TextView textView;
        VM vm2 = this.f11847k;
        if (vm2 == 0 || (textView = this.f11841o) == null) {
            return;
        }
        textView.setText(((fa.a) vm2).a());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: d */
    public b<c> i1() {
        return new a();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        this.f11841o = (TextView) findViewById(i.message_text);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, com.tplink.hellotp.features.activitycenterold.list.items.base.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void c(fa.a aVar) {
        super.c(aVar);
        w();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView
    protected void setupIcon(ImageView imageView) {
        imageView.setImageResource(l.ic_launcher_2_0);
    }

    public AppInformationNotificationItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AppInformationNotificationItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    class a implements b<c> {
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
