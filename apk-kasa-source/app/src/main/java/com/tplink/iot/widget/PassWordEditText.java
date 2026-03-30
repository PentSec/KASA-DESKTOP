package com.tplink.iot.widget;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.iot.Utils.y0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes6.dex */
public class PassWordEditText extends DrawableEditText {
    private String I;
    private d L;

    class b implements InputFilter {
        b() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
            if (!y0.e(PassWordEditText.this.I) || PassWordEditText.this.k()) {
                return null;
            }
            PassWordEditText.this.setHelpText((CharSequence) null);
            PassWordEditText.this.setErrorText(R.string.account_password_illegal_character);
            return "";
        }
    }

    class c implements View.OnFocusChangeListener {
        c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (z11) {
                return;
            }
            if (y0.f(PassWordEditText.this.I)) {
                PassWordEditText.this.setHelpText((CharSequence) null);
                PassWordEditText.this.setErrorText((CharSequence) null);
            } else {
                PassWordEditText.this.setHelpText((CharSequence) null);
                PassWordEditText.this.setErrorText(R.string.account_password_length_and_letter_limit);
            }
        }
    }

    public interface d {
        void P6(String str);
    }

    public PassWordEditText(Context context) {
        super(context);
        this.I = "";
        setEditTextListener();
    }

    public void setEditTextListener() {
        f(new a());
        setFilters(new InputFilter[]{new b(), new InputFilter.LengthFilter(32)});
        setOnFocusChangeListener(new c());
    }

    public void setOnTextChangeListener(d dVar) {
        this.L = dVar;
    }

    public PassWordEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = "";
        setEditTextListener();
    }

    public PassWordEditText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.I = "";
        setEditTextListener();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PassWordEditText passWordEditText = PassWordEditText.this;
            passWordEditText.I = passWordEditText.getText().toString();
            if (y0.e(PassWordEditText.this.I)) {
                PassWordEditText.this.setHelpText((CharSequence) null);
                PassWordEditText.this.setErrorText(R.string.account_password_illegal_character);
            } else {
                PassWordEditText.this.setHelpText((CharSequence) null);
                PassWordEditText.this.setErrorText((CharSequence) null);
            }
            if (PassWordEditText.this.L != null) {
                PassWordEditText.this.L.P6(PassWordEditText.this.I);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
