package com.tplink.hellotp.features.device.detail.common.nextscheduledevent;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.common.NextAction;
import le.a;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class NextScheduledEventComponentView extends AbstractMvpLinearLayout<Object, lc.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private le.a f13458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f13459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f13460g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f13461i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private NextAction f13462k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a.b f13463o;

    class a implements a.b {
        a() {
        }

        @Override // le.a.b
        public void O(String str, long j11) {
            NextScheduledEventComponentView.this.setNextActionTimeText(str);
            if (TextUtils.isEmpty(str) || j11 <= 0) {
                NextScheduledEventComponentView.this.x();
            }
        }
    }

    public NextScheduledEventComponentView(Context context) {
        super(context);
        this.f13463o = new a();
        w();
    }

    private void setNextActionText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f13461i.setText("");
        } else {
            this.f13461i.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextActionTimeText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f13460g.setText("");
        } else {
            this.f13460g.setText(str);
        }
    }

    private void setNextActionTitleText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f13459f.setText(p.device_detail_no_event_remain);
        } else {
            this.f13459f.setText(str);
        }
    }

    private void w() {
        this.f13458e = new le.a(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        this.f13462k = null;
        setNextActionTitleText("");
        setNextActionTimeText("");
        setNextActionText("");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13459f = (TextView) findViewById(i.action_title_text_view);
        this.f13460g = (TextView) findViewById(i.action_time_text_view);
        this.f13461i = (TextView) findViewById(i.action_on_and_off_text_view);
        setPresenter(td());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public lc.a td() {
        return new com.tplink.hellotp.features.device.detail.common.nextscheduledevent.a(zd0.a.s(getContext()), x7.i.u().c());
    }

    public NextScheduledEventComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13463o = new a();
        w();
    }

    public NextScheduledEventComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13463o = new a();
        w();
    }
}
