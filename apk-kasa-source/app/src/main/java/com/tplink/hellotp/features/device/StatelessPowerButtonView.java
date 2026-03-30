package com.tplink.hellotp.features.device;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class StatelessPowerButtonView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f12564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f12565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f12566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f12567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f12568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f12569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f12570g;

    public enum PowerState {
        ON,
        OFF,
        STATELESS
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StatelessPowerButtonView.this.setPowerState(PowerState.ON);
            StatelessPowerButtonView.a(StatelessPowerButtonView.this);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StatelessPowerButtonView.this.setPowerState(PowerState.OFF);
            StatelessPowerButtonView.a(StatelessPowerButtonView.this);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12573a;

        static {
            int[] iArr = new int[PowerState.values().length];
            f12573a = iArr;
            try {
                iArr[PowerState.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12573a[PowerState.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface d {
    }

    public StatelessPowerButtonView(Context context) {
        super(context);
        this.f12569f = new a();
        this.f12570g = new b();
    }

    static /* synthetic */ d a(StatelessPowerButtonView statelessPowerButtonView) {
        statelessPowerButtonView.getClass();
        return null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f12564a = findViewById(i.view_power_button_stateless);
        this.f12565b = findViewById(i.view_power_button_on);
        this.f12566c = findViewById(i.view_power_button_off);
        View viewFindViewById = findViewById(i.view_on_tap_area);
        this.f12567d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f12569f);
        View viewFindViewById2 = findViewById(i.view_off_tap_area);
        this.f12568e = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f12570g);
    }

    public void setPowerState(PowerState powerState) {
        int i11 = c.f12573a[powerState.ordinal()];
        if (i11 == 1) {
            this.f12564a.setVisibility(4);
            this.f12565b.setVisibility(0);
            this.f12566c.setVisibility(4);
        } else if (i11 != 2) {
            this.f12564a.setVisibility(0);
            this.f12565b.setVisibility(4);
            this.f12566c.setVisibility(4);
        } else {
            this.f12564a.setVisibility(4);
            this.f12565b.setVisibility(4);
            this.f12566c.setVisibility(0);
        }
    }

    public StatelessPowerButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12569f = new a();
        this.f12570g = new b();
    }

    public StatelessPowerButtonView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f12569f = new a();
        this.f12570g = new b();
    }

    public void setStatelessPowerButtonListener(d dVar) {
    }
}
