package com.tplink.hellotp.ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.tplink.hellotp.ui.l;

/* JADX INFO: loaded from: classes3.dex */
public class ClearableEditTextPlus extends EditTextPlus implements View.OnTouchListener, View.OnFocusChangeListener, l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f22034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnTouchListener f22035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnFocusChangeListener f22036c;

    public interface a {
    }

    public ClearableEditTextPlus(Context context) {
        super(context);
        e();
    }

    private void e() {
        Drawable drawable = getCompoundDrawables()[2];
        this.f22034a = drawable;
        if (drawable == null) {
            this.f22034a = getResources().getDrawable(R.drawable.presence_offline);
        }
        Drawable drawable2 = this.f22034a;
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f22034a.getIntrinsicHeight());
        setClearIconVisible(false);
        super.setOnTouchListener(this);
        super.setOnFocusChangeListener(this);
        addTextChangedListener(new l(this, this));
    }

    private boolean f(CharSequence charSequence) {
        return !TextUtils.isEmpty(charSequence);
    }

    @Override // com.tplink.hellotp.ui.l.a
    public void a(EditText editText, String str) {
        if (isFocused()) {
            setClearIconVisible(f(str));
        }
    }

    public void d() {
        this.f22034a = null;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        if (z11) {
            setClearIconVisible(f(getText()));
        } else {
            setClearIconVisible(false);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f22036c;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z11);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (getCompoundDrawables()[2] != null) {
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            if (x11 >= (getWidth() - getPaddingRight()) - this.f22034a.getIntrinsicWidth() && x11 <= getWidth() && y11 >= 0 && y11 <= getBottom() - getTop()) {
                if (motionEvent.getAction() == 1) {
                    setText("");
                }
                return true;
            }
        }
        View.OnTouchListener onTouchListener = this.f22035b;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    protected void setClearIconVisible(boolean z11) {
        if (z11 != (getCompoundDrawables()[2] != null)) {
            setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], z11 ? this.f22034a : null, getCompoundDrawables()[3]);
        }
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f22036c = onFocusChangeListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f22035b = onTouchListener;
    }

    public ClearableEditTextPlus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    public ClearableEditTextPlus(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        e();
    }

    public void setListener(a aVar) {
    }
}
