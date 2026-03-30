package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DrawableEditText extends FrameLayout implements View.OnClickListener, TextWatcher {
    private Drawable A;
    private Drawable B;
    private Drawable H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f64505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppCompatAutoCompleteTextView f64506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f64507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f64508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f64509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f64510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f64511g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f64512i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64513k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f64514o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f64515p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnFocusChangeListener f64516q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AdapterView.OnItemClickListener f64517r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<TextWatcher> f64518s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f64519v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f64520w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f64521x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f64522y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f64523z;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (DrawableEditText.this.f64517r != null) {
                DrawableEditText.this.f64517r.onItemClick(adapterView, DrawableEditText.this.f64505a, i11, j11);
            }
        }
    }

    class b implements View.OnFocusChangeListener {
        b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            DrawableEditText.this.i(z11);
            if (DrawableEditText.this.f64516q != null) {
                DrawableEditText.this.f64516q.onFocusChange(DrawableEditText.this.f64505a, z11);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DrawableEditText.this.f64508d.setVisibility(0);
        }
    }

    public DrawableEditText(Context context) {
        this(context, null);
    }

    private void g() {
        if (!this.f64522y || this.f64508d.getVisibility() == 0) {
            return;
        }
        this.f64508d.post(new c());
    }

    private void h() {
        this.f64519v = true;
        int selectionStart = this.f64506b.getSelectionStart();
        if (this.f64515p) {
            this.f64506b.setInputType(1);
            this.f64506b.setTypeface(Typeface.DEFAULT);
            this.f64507c.setImageResource(rz.h.text_visibility_on);
        } else {
            this.f64506b.setInputType(BR.location);
            this.f64506b.setTypeface(Typeface.DEFAULT);
            this.f64507c.setImageResource(rz.h.text_visibility_off);
        }
        Selection.setSelection(this.f64506b.getText(), selectionStart);
        this.f64519v = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(boolean z11) {
        if (z11) {
            setLineColor(rz.d.common_iot_main_blue);
            setHintDrawable(this.B);
            if (this.f64506b.getText().length() > 0) {
                g();
                return;
            }
            return;
        }
        setLineColor(rz.d.common_divider_gray_color);
        setHintDrawable(this.A);
        if (this.f64522y) {
            this.f64508d.setVisibility(4);
        }
    }

    private void j(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        this.f64505a = LayoutInflater.from(context).inflate(rz.g.layout_common_edit_text, (ViewGroup) this, true);
        this.f64506b = (AppCompatAutoCompleteTextView) findViewById(rz.f.edit_text);
        this.f64512i = (ImageView) findViewById(rz.f.edit_text_drawable);
        this.f64507c = (ImageView) findViewById(rz.f.edit_text_password_toggle);
        this.f64508d = (ImageView) findViewById(rz.f.edit_text_clear);
        this.f64509e = findViewById(rz.f.edit_text_line);
        this.f64510f = (TextView) findViewById(rz.f.edit_text_error);
        this.f64511g = (TextView) findViewById(rz.f.edit_text_help);
        boolean zD = n00.a.d(getContext());
        this.f64520w = zD;
        setRtlGravity(zD);
        this.f64507c.setOnClickListener(this);
        this.f64508d.setOnClickListener(this);
        this.f64506b.setOnItemClickListener(new a());
        this.f64506b.setOnFocusChangeListener(new b());
        f(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.DrawableEditText);
        this.f64506b.setTextAppearance(getContext(), typedArrayObtainStyledAttributes.getResourceId(rz.k.DrawableEditText_textAppearance, rz.j.common_text_main_dark_regular_16dp));
        float dimension = typedArrayObtainStyledAttributes.getDimension(rz.k.DrawableEditText_textSize, -1.0f);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(rz.k.DrawableEditText_textColor);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(rz.k.DrawableEditText_hintTextColor);
        String string = typedArrayObtainStyledAttributes.getString(rz.k.DrawableEditText_text);
        String string2 = typedArrayObtainStyledAttributes.getString(rz.k.DrawableEditText_hint);
        if (dimension != -1.0f) {
            this.f64506b.setTextSize(dimension);
        }
        if (colorStateList != null) {
            this.f64506b.setTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            this.f64506b.setHintTextColor(colorStateList2);
        }
        if (string != null) {
            this.f64506b.setText(string);
            this.f64506b.setSelection(string.length());
        }
        if (string2 != null) {
            this.f64506b.setHint(string2);
        }
        this.A = typedArrayObtainStyledAttributes.getDrawable(rz.k.DrawableEditText_hintDrawable);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(rz.k.DrawableEditText_hintHighlightDrawable);
        this.B = drawable2;
        if (drawable2 == null) {
            this.B = this.A;
        }
        int color = typedArrayObtainStyledAttributes.getColor(rz.k.DrawableEditText_tintHighlightDrawable, 0);
        if (color != 0 && (drawable = this.B) != null) {
            drawable.setTint(color);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(rz.k.DrawableEditText_hintErrorDrawable);
        this.H = drawable3;
        if (drawable3 == null) {
            Drawable drawable4 = this.B;
            if (drawable4 != null) {
                this.H = drawable4;
            } else {
                this.H = this.A;
            }
        }
        Drawable drawable5 = this.A;
        if (drawable5 != null) {
            this.f64512i.setImageDrawable(drawable5);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.DrawableEditText_textPaddingLeft, wb0.a.a(getContext(), 14.0f));
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.DrawableEditText_textPaddingRight, wb0.a.a(getContext(), 14.0f));
            AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = this.f64506b;
            appCompatAutoCompleteTextView.setPadding(dimensionPixelSize, appCompatAutoCompleteTextView.getPaddingTop(), dimensionPixelSize2, this.f64506b.getPaddingBottom());
        } else {
            this.f64512i.setImageDrawable(null);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.DrawableEditText_textPaddingLeft, 0);
            int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.DrawableEditText_textPaddingRight, 0);
            AppCompatAutoCompleteTextView appCompatAutoCompleteTextView2 = this.f64506b;
            appCompatAutoCompleteTextView2.setPadding(dimensionPixelSize3, appCompatAutoCompleteTextView2.getPaddingTop(), dimensionPixelSize4, this.f64506b.getPaddingBottom());
        }
        Drawable drawable6 = typedArrayObtainStyledAttributes.getDrawable(rz.k.DrawableEditText_clearDrawable);
        if (drawable6 != null) {
            this.f64508d.setImageDrawable(drawable6);
        }
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(rz.k.DrawableEditText_clearEnabled, true);
        this.f64522y = z11;
        if (z11) {
            this.f64508d.setVisibility(4);
        } else {
            this.f64508d.setVisibility(8);
        }
        Drawable drawable7 = typedArrayObtainStyledAttributes.getDrawable(rz.k.DrawableEditText_passwordToggleDrawable);
        if (drawable7 != null) {
            this.f64507c.setImageDrawable(drawable7);
        }
        int i11 = typedArrayObtainStyledAttributes.getInt(rz.k.DrawableEditText_android_inputType, 1);
        this.f64506b.setInputType(i11);
        this.f64506b.setTypeface(Typeface.DEFAULT);
        if (i11 == 129 || i11 == 18 || i11 == 145 || i11 == 225) {
            this.f64507c.setVisibility(0);
        } else {
            this.f64507c.setVisibility(8);
        }
        this.f64510f.setTextAppearance(getContext(), typedArrayObtainStyledAttributes.getResourceId(rz.k.DrawableEditText_errorTextAppearance, rz.j.common_text_red_regular_12dp));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(rz.k.DrawableEditText_errorTextSize, -1.0f);
        ColorStateList colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(rz.k.DrawableEditText_errorTextColor);
        Drawable drawable8 = typedArrayObtainStyledAttributes.getDrawable(rz.k.DrawableEditText_errorDrawable);
        this.f64521x = typedArrayObtainStyledAttributes.getBoolean(rz.k.DrawableEditText_errorEnabled, true);
        if (dimension2 != -1.0f) {
            this.f64510f.setTextSize(dimension2);
        }
        if (colorStateList3 != null) {
            this.f64510f.setTextColor(colorStateList3);
        }
        if (drawable8 != null) {
            this.f64510f.setCompoundDrawables(null, null, drawable8, null);
        }
        if (this.f64521x) {
            this.f64510f.setVisibility(4);
        } else {
            this.f64510f.setVisibility(8);
        }
        this.f64511g.setTextAppearance(getContext(), typedArrayObtainStyledAttributes.getResourceId(rz.k.DrawableEditText_helpTextAppearance, rz.j.common_text_annotation_regular_12dp));
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(rz.k.DrawableEditText_helpTextSize, -1.0f);
        ColorStateList colorStateList4 = typedArrayObtainStyledAttributes.getColorStateList(rz.k.DrawableEditText_helpTextColor);
        Drawable drawable9 = typedArrayObtainStyledAttributes.getDrawable(rz.k.DrawableEditText_helpDrawable);
        this.f64523z = typedArrayObtainStyledAttributes.getBoolean(rz.k.DrawableEditText_helpEnabled, true);
        if (dimension3 != -1.0f) {
            this.f64511g.setTextSize(dimension3);
        }
        if (colorStateList4 != null) {
            this.f64511g.setTextColor(colorStateList4);
        }
        if (drawable9 != null) {
            this.f64511g.setCompoundDrawables(null, null, drawable9, null);
        }
        if (this.f64523z) {
            this.f64511g.setVisibility(4);
        } else {
            this.f64511g.setVisibility(8);
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(rz.k.DrawableEditText_android_imeOptions, 0);
        this.f64513k = i12;
        this.f64506b.setImeOptions(i12);
        CharSequence text = typedArrayObtainStyledAttributes.getText(rz.k.DrawableEditText_android_imeActionLabel);
        this.f64514o = text;
        if (!TextUtils.isEmpty(text)) {
            this.f64506b.setImeActionLabel(this.f64514o, this.f64513k);
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(rz.k.DrawableEditText_android_maxLength, -1);
        if (i13 != -1) {
            this.f64506b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i13)});
        }
        if (this.f64507c.getVisibility() == 0) {
            this.f64515p = typedArrayObtainStyledAttributes.getBoolean(rz.k.DrawableEditText_passwordVisible, false);
            h();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setHintDrawable(Drawable drawable) {
        this.f64512i.setImageDrawable(drawable);
    }

    private void setRtlGravity(boolean z11) {
        if (z11) {
            this.f64506b.setGravity(5);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().length() > 0) {
            g();
        } else if (this.f64522y) {
            this.f64508d.setVisibility(4);
        }
    }

    public void f(TextWatcher textWatcher) {
        if (this.f64518s.contains(textWatcher)) {
            return;
        }
        this.f64518s.add(textWatcher);
        this.f64506b.addTextChangedListener(textWatcher);
    }

    public EditText getEditText() {
        return this.f64506b;
    }

    @Override // android.view.View
    public View.OnFocusChangeListener getOnFocusChangeListener() {
        return this.f64516q;
    }

    public Editable getText() {
        return this.f64506b.getText();
    }

    public boolean k() {
        return this.f64519v;
    }

    public void l(TextWatcher textWatcher) {
        this.f64518s.remove(textWatcher);
        this.f64506b.removeTextChangedListener(textWatcher);
    }

    public void m() {
        this.f64506b.setFocusable(true);
        this.f64506b.setFocusableInTouchMode(true);
        this.f64506b.requestFocus();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == rz.f.edit_text_password_toggle) {
            this.f64515p = !this.f64515p;
            h();
        } else if (id2 == rz.f.edit_text_clear) {
            this.f64506b.setText("");
        }
    }

    public <T extends ListAdapter & Filterable> void setAdapter(T t11) {
        this.f64506b.setAdapter(t11);
    }

    public void setEmailList(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f64506b.setAdapter(new n50.a(getContext(), list));
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f64506b.setEnabled(z11);
        this.f64508d.setEnabled(z11);
        this.f64507c.setEnabled(z11);
    }

    public void setErrorText(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            if (this.f64521x) {
                this.f64510f.setVisibility(4);
            } else {
                this.f64510f.setVisibility(8);
            }
            i(this.f64506b.isFocused());
        } else {
            this.f64510f.setVisibility(0);
            setLineColor(rz.d.common_iot_red);
            setHintDrawable(this.H);
        }
        this.f64510f.setText(charSequence);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        this.f64506b.setFilters(inputFilterArr);
    }

    public void setHelpText(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            this.f64511g.setVisibility(0);
        } else if (this.f64523z) {
            this.f64511g.setVisibility(4);
        } else {
            this.f64511g.setVisibility(8);
        }
        this.f64511g.setText(charSequence);
    }

    public void setHint(int i11) {
        this.f64506b.setHint(i11);
    }

    public void setLineColor(@ColorRes int i11) {
        this.f64509e.setBackground(ContextCompat.getDrawable(getContext(), i11));
    }

    public void setLineEnable(Boolean bool) {
        this.f64509e.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    public void setMaxLength(int i11) {
        this.f64506b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i11)});
    }

    public void setNormalList(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f64506b.setAdapter(new ArrayAdapter(getContext(), rz.g.auto_complete_normal_adapter, list));
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.f64506b.setOnEditorActionListener(onEditorActionListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f64516q = onFocusChangeListener;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f64517r = onItemClickListener;
    }

    public void setSelectAllOnFocus(boolean z11) {
        this.f64506b.setSelectAllOnFocus(z11);
    }

    public void setSelection(int i11) {
        Editable text = this.f64506b.getText();
        int length = text != null ? text.length() : 0;
        if (i11 < 0 || i11 > length) {
            return;
        }
        this.f64506b.setSelection(i11);
    }

    public void setText(CharSequence charSequence) {
        this.f64506b.setText(charSequence);
    }

    public void setThreshold(int i11) {
        this.f64506b.setThreshold(i11);
    }

    public DrawableEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setHint(CharSequence charSequence) {
        this.f64506b.setHint(charSequence);
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f64506b.setText(charSequence, bufferType);
    }

    public DrawableEditText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64505a = null;
        this.f64506b = null;
        this.f64507c = null;
        this.f64508d = null;
        this.f64509e = null;
        this.f64510f = null;
        this.f64511g = null;
        this.f64512i = null;
        this.f64513k = -1;
        this.f64514o = null;
        this.f64515p = false;
        this.f64516q = null;
        this.f64517r = null;
        this.f64518s = new ArrayList();
        this.f64521x = false;
        this.f64522y = false;
        this.f64523z = false;
        this.A = null;
        this.B = null;
        this.H = null;
        j(context, attributeSet);
    }

    public void setText(char[] cArr, int i11, int i12) {
        this.f64506b.setText(cArr, i11, i12);
    }

    public void setText(int i11) {
        this.f64506b.setText(i11);
    }

    public void setHelpText(int i11) {
        setHelpText(getContext().getResources().getText(i11));
    }

    public void setErrorText(int i11) {
        setErrorText(getContext().getResources().getText(i11));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
