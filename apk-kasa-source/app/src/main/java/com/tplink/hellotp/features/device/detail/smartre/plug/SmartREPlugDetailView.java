package com.tplink.hellotp.features.device.detail.smartre.plug;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.hellotp.features.countdown.DeviceCountDownActivity;
import com.tplink.hellotp.features.powerstats.smartextender.RunTimeActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.smarthome.ScheduleActivity;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.NextAction;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import le.a;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREPlugDetailView extends AbstractMvpLinearLayout<com.tplink.hellotp.features.device.detail.smartre.plug.b, com.tplink.hellotp.features.device.detail.smartre.plug.a> implements com.tplink.hellotp.features.device.detail.smartre.plug.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f14608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f14609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f14610g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f14611i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f14612k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f14613o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f14614p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f14615q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private NextAction f14616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private le.a f14617s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private id.a f14618v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a.b f14619w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f14620x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f14621y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f14622z;

    class a implements a.b {
        a() {
        }

        @Override // le.a.b
        public void O(String str, long j11) {
            SmartREPlugDetailView.this.setNextActionTimeText(str);
            if (TextUtils.isEmpty(str) || j11 <= 0) {
                SmartREPlugDetailView.this.A();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = SmartREPlugDetailView.this.getContext();
            context.startActivity(RunTimeActivity.ph(context, SmartREPlugDetailView.this.f14612k.getDeviceId()));
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = SmartREPlugDetailView.this.getContext();
            Intent intent = new Intent(context, (Class<?>) ScheduleActivity.class);
            intent.putExtra("ScheduleActivity.ARG_DEVICE_ID ", SmartREPlugDetailView.this.f14612k.getDeviceId());
            context.startActivity(intent);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = SmartREPlugDetailView.this.getContext();
            context.startActivity(DeviceCountDownActivity.ph(context, SmartREPlugDetailView.this.f14612k.getDeviceId()));
        }
    }

    public SmartREPlugDetailView(Context context) {
        super(context);
        this.f14619w = new a();
        this.f14620x = new b();
        this.f14621y = new c();
        this.f14622z = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        this.f14616r = null;
        setNextActionTitleText("");
        setNextActionTimeText("");
        setNextActionText("");
    }

    private void setNextActionText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f14615q.setText("");
        } else {
            this.f14615q.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextActionTimeText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f14614p.setText("");
        } else {
            this.f14614p.setText(str);
        }
    }

    private void setNextActionTitleText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f14613o.setText(p.device_detail_no_event_remain);
        } else {
            this.f14613o.setText(str);
        }
    }

    private String x(@NonNull Double d11) {
        DecimalFormat decimalFormat = d11.doubleValue() >= 100.0d ? new DecimalFormat("000") : d11.doubleValue() >= 10.0d ? new DecimalFormat(IdManager.DEFAULT_VERSION_NAME) : new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(d11);
    }

    private boolean y() {
        NextAction nextAction = this.f14616r;
        return nextAction != null && nextAction.resolveType() == NextAction.Type.TIMER;
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.plug.b
    public void R(IOTResponse iOTResponse) {
        id.a aVar = this.f14618v;
        if (aVar != null) {
            aVar.a(iOTResponse);
        }
    }

    public void X() {
        if (getPresenter() != null) {
            getPresenter().o(this.f14612k);
            getPresenter().k2();
            getPresenter().w4();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.plug.b
    public void c6(NextAction nextAction, Long l11) {
        this.f14616r = nextAction;
        if (l11 != null) {
            this.f14617s.q(l11.longValue());
        }
        String strH = this.f14617s.h(nextAction);
        String strG = this.f14617s.g(nextAction);
        String strF = this.f14617s.f(nextAction);
        setNextActionTitleText(strH);
        if (y()) {
            this.f14617s.k(this.f14619w, nextAction);
        } else {
            this.f14617s.r();
        }
        setNextActionTimeText(strG);
        setNextActionText(strF);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        getPresenter().e();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14617s.r();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(i.device_runtime_panel);
        this.f14610g = viewFindViewById;
        this.f14611i = (TextView) viewFindViewById.findViewById(i.device_runtime);
        View viewFindViewById2 = findViewById(i.scheduleAndTimerContainer);
        this.f14608e = viewFindViewById2.findViewById(i.device_schedule);
        this.f14609f = viewFindViewById2.findViewById(i.device_timer);
        this.f14613o = (TextView) findViewById(i.action_title_text_view);
        this.f14614p = (TextView) findViewById(i.action_time_text_view);
        this.f14615q = (TextView) findViewById(i.action_on_and_off_text_view);
        this.f14610g.setOnClickListener(this.f14620x);
        this.f14608e.setOnClickListener(this.f14621y);
        this.f14609f.setOnClickListener(this.f14622z);
        this.f14617s = new le.a(getContext());
    }

    public void setDeviceContext(DeviceContext deviceContext) {
        this.f14612k = deviceContext;
        if (getPresenter() != null) {
            getPresenter().o(this.f14612k);
        }
    }

    public void setSmartREErrorDialog(id.a aVar) {
        this.f14618v = aVar;
    }

    public void tc() {
        if (y()) {
            A();
            this.f14617s.r();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.smartre.plug.a i1() {
        return new com.tplink.hellotp.features.device.detail.smartre.plug.c(this.f14612k, zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.plug.b
    public void zf(Double d11) {
        String string = getResources().getString(p.statistics_not_available);
        if (d11 != null) {
            string = x(d11);
        }
        this.f14611i.setText(string);
    }

    public SmartREPlugDetailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14619w = new a();
        this.f14620x = new b();
        this.f14621y = new c();
        this.f14622z = new d();
    }

    public SmartREPlugDetailView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14619w = new a();
        this.f14620x = new b();
        this.f14621y = new c();
        this.f14622z = new d();
    }
}
