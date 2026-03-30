package com.tplink.hellotp.ui;

import android.content.Context;
import android.text.Selection;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.hellotp.ui.l;
import com.tplink.hellotp.util.r;

/* JADX INFO: loaded from: classes3.dex */
public class SetNameView extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f22156f = "SetNameView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ClearableEditTextPlus f22157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ButtonWithProgressView f22158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f22159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f22160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView.OnEditorActionListener f22161e;

    class a implements View.OnFocusChangeListener {
        a() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (view.isShown()) {
                SetNameView.this.setImeVisibility(z11);
            }
        }
    }

    class b implements l.a {
        b() {
        }

        @Override // com.tplink.hellotp.ui.l.a
        public void a(EditText editText, String str) {
            if (str == null) {
                SetNameView.this.d(false);
            } else {
                SetNameView.this.d(!TextUtils.isEmpty(str.trim()));
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager inputMethodManager = (InputMethodManager) SetNameView.this.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(SetNameView.this.f22157a, 0);
            }
        }
    }

    class d implements TextView.OnEditorActionListener {
        d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if ((keyEvent != null && keyEvent.getKeyCode() == 66) || i11 == 6) {
                SetNameView.this.setImeVisibility(false);
            }
            return false;
        }
    }

    public SetNameView(Context context) {
        super(context);
        this.f22160d = new c();
        this.f22161e = new d();
    }

    private void c() {
        try {
            Selection.setSelection(this.f22157a.getText(), this.f22157a.length());
        } catch (IndexOutOfBoundsException e11) {
            r.g(f22156f, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z11) {
        this.f22158b.setAlpha(z11 ? 1.0f : 0.5f);
        this.f22158b.setEnabled(z11);
    }

    public String getNameText() {
        return this.f22157a.getText().toString();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        ClearableEditTextPlus clearableEditTextPlus = (ClearableEditTextPlus) findViewById(u7.i.name_edit_text);
        this.f22157a = clearableEditTextPlus;
        clearableEditTextPlus.setOnEditorActionListener(this.f22161e);
        this.f22157a.setOnFocusChangeListener(new a());
        ClearableEditTextPlus clearableEditTextPlus2 = this.f22157a;
        clearableEditTextPlus2.addTextChangedListener(new l(clearableEditTextPlus2, new b()));
        this.f22158b = (ButtonWithProgressView) findViewById(u7.i.action_button);
    }

    public void setActionButtonClickListener(View.OnClickListener onClickListener) {
        this.f22159c = onClickListener;
        this.f22158b.setOnClickListener(onClickListener);
    }

    public void setActionButtonText(String str) {
        this.f22158b.setButtonText(str);
    }

    public void setImeVisibility(boolean z11) {
        if (z11 && this.f22157a != null) {
            removeCallbacks(this.f22160d);
            if (!this.f22157a.hasFocus()) {
                this.f22157a.requestFocus();
            }
            this.f22157a.post(this.f22160d);
            return;
        }
        removeCallbacks(this.f22160d);
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    public void setNameView(String str) {
        this.f22157a.setText(str);
        this.f22157a.setSelectAllOnFocus(true);
        c();
    }

    public SetNameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22160d = new c();
        this.f22161e = new d();
    }

    public SetNameView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22160d = new c();
        this.f22161e = new d();
    }
}
