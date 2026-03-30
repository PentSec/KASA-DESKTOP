package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;

/* JADX INFO: loaded from: classes3.dex */
public class ButtonWithProgressView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f21963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f21964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CircularProgressView f21965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnTouchListener f21966d;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                ButtonWithProgressView.this.setPressedState(true);
            } else {
                if (action != 3 && action != 4 && action != 1) {
                    return zOnTouchEvent;
                }
                ButtonWithProgressView.this.setPressedState(false);
            }
            return true;
        }
    }

    public ButtonWithProgressView(Context context) {
        super(context);
        this.f21966d = new a();
    }

    private void b() {
        this.f21963a.setAlpha(1.0f);
        this.f21965c.setVisibility(8);
        this.f21964b.setVisibility(0);
        this.f21964b.setEnabled(true);
    }

    public void a() {
        b();
    }

    public void c() {
        b();
        this.f21963a.setAlpha(1.0f);
        this.f21965c.setVisibility(0);
        this.f21964b.setVisibility(8);
        this.f21964b.setEnabled(false);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f21963a = getRootView();
        TextView textView = (TextView) findViewById(u7.i.button_view);
        this.f21964b = textView;
        textView.setOnTouchListener(this.f21966d);
        this.f21965c = (CircularProgressView) findViewById(u7.i.progress_indicator);
    }

    public void setButtonText(String str) {
        this.f21964b.setText(str);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        this.f21964b.setEnabled(z11);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f21964b.setOnClickListener(onClickListener);
    }

    public void setPressedState(boolean z11) {
        this.f21963a.setAlpha(z11 ? 0.5f : 1.0f);
    }

    public final void setText(CharSequence charSequence) {
        this.f21964b.setText(charSequence);
    }

    public final void setText(int i11) {
        this.f21964b.setText(i11);
    }

    public ButtonWithProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21966d = new a();
    }

    public ButtonWithProgressView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21966d = new a();
    }
}
