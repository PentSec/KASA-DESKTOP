package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Editable;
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
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TPEyeballEditText extends FrameLayout implements View.OnClickListener {
    private View A;
    private AdapterView.OnItemClickListener B;
    private int H;
    private float I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f68337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppCompatAutoCompleteTextView f68338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f68339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f68340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f68341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f68342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f68343g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f68344i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f68345k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f68347p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68348q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f68349r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextWatcher f68350s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Typeface f68351v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f68352w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f68353x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f68354y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnFocusChangeListener f68355z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TPEyeballEditText.this.f68340d.setVisibility(0);
            if (TPEyeballEditText.this.H == 1) {
                TPEyeballEditText.this.f68338b.setPadding((int) TPEyeballEditText.this.I, 0, wb0.a.a(TPEyeballEditText.this.f68344i, 51.0f), 0);
            } else {
                TPEyeballEditText.this.f68338b.setPadding(wb0.a.a(TPEyeballEditText.this.f68344i, 51.0f), 0, wb0.a.a(TPEyeballEditText.this.f68344i, 51.0f), 0);
            }
        }
    }

    public interface b {
    }

    public TPEyeballEditText(Context context) {
        this(context, null);
    }

    private void h() {
        this.f68338b.setText("");
    }

    private void i() {
        int selectionStart = this.f68338b.getSelectionStart();
        if (this.f68342f) {
            this.f68338b.setInputType(1);
            this.f68338b.setTypeface(this.f68351v);
            this.f68339c.setImageResource(k.ic_eye_open_normal);
        } else {
            this.f68338b.setInputType(BR.location);
            this.f68338b.setTypeface(this.f68351v);
            this.f68339c.setImageResource(h.common_eye_closed_selector);
        }
        Selection.setSelection(this.f68338b.getText(), selectionStart);
    }

    private void j(View view, boolean z11) {
        if (z11) {
            setSublineColor(f.common_tplink_teal);
            this.f68340d.post(new a());
            return;
        }
        setSublineColor(f.common_tplink_light_gray);
        this.f68340d.setVisibility(8);
        if (this.H == 1) {
            this.f68338b.setPadding((int) this.I, 0, wb0.a.a(this.f68344i, 26.0f), 0);
        } else {
            this.f68338b.setPadding(wb0.a.a(this.f68344i, 26.0f), 0, wb0.a.a(this.f68344i, 26.0f), 0);
        }
    }

    private void k(Context context, AttributeSet attributeSet) {
        this.A = LayoutInflater.from(context).inflate(j.eyeball_edittext_main, (ViewGroup) this, true);
        this.f68338b = (AppCompatAutoCompleteTextView) findViewById(i.edittext);
        this.f68339c = (ImageView) findViewById(i.ic_eyeball_iv);
        this.f68340d = (ImageView) findViewById(i.ic_clear_iv);
        this.f68341e = findViewById(i.subline_view);
        this.f68338b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tplink.libtpcontrols.j0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                this.f68846a.l(view, z11);
            }
        });
        this.f68339c.setOnClickListener(this);
        this.f68340d.setOnClickListener(this);
        this.f68339c.setVisibility(8);
        this.f68351v = this.f68338b.getTypeface();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPEyeballEditText);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(n.TPEyeballEditText_hasEyeball, false);
        this.f68343g = z11;
        if (z11) {
            this.f68339c.setVisibility(0);
            this.f68338b.setPadding(wb0.a.a(this.f68344i, 51.0f), 0, wb0.a.a(this.f68344i, 51.0f), 0);
            this.f68338b.setInputType(BR.location);
            this.f68338b.setTypeface(this.f68351v);
        } else {
            this.f68339c.setVisibility(8);
            ((RelativeLayout.LayoutParams) this.f68340d.getLayoutParams()).rightMargin = wb0.a.a(this.f68344i, 3.0f);
            this.f68338b.setPadding(wb0.a.a(this.f68344i, 26.0f), 0, wb0.a.a(this.f68344i, 26.0f), 0);
            this.f68338b.setInputType(1);
        }
        this.H = typedArrayObtainStyledAttributes.getInteger(n.TPEyeballEditText_textGravity, 0);
        this.I = typedArrayObtainStyledAttributes.getDimension(n.TPEyeballEditText_textPaddingLeft, wb0.a.a(this.f68344i, 7.0f));
        if (this.H == 1) {
            this.f68338b.setGravity(3);
            if (this.f68343g) {
                this.f68338b.setPadding((int) this.I, 0, wb0.a.a(this.f68344i, 51.0f), 0);
            } else {
                this.f68338b.setPadding((int) this.I, 0, wb0.a.a(this.f68344i, 26.0f), 0);
            }
        }
        String string = typedArrayObtainStyledAttributes.getString(n.TPEyeballEditText_hint);
        this.f68345k = string;
        this.f68338b.setHint(string);
        String string2 = typedArrayObtainStyledAttributes.getString(n.TPEyeballEditText_text);
        this.f68349r = string2;
        this.f68338b.setText(string2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.TPEyeballEditText_textSize, this.f68337a);
        this.f68346o = dimensionPixelSize;
        this.f68338b.setTextSize(0, dimensionPixelSize);
        int color = typedArrayObtainStyledAttributes.getColor(n.TPEyeballEditText_textColor, ContextCompat.getColor(this.f68344i, f.common_tplink_dark_gray));
        this.f68347p = color;
        this.f68338b.setTextColor(color);
        int color2 = typedArrayObtainStyledAttributes.getColor(n.TPEyeballEditText_textColorHint, -1);
        this.f68348q = color2;
        if (color2 != -1) {
            this.f68338b.setHintTextColor(color2);
        }
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(n.TPEyeballEditText_password, false);
        this.f68352w = z12;
        if (z12) {
            this.f68338b.setInputType(BR.location);
            this.f68338b.setTypeface(this.f68351v);
            this.f68338b.setTextColor(this.f68347p);
            this.f68338b.setTextSize(0, this.f68346o);
            int i11 = this.f68348q;
            if (i11 != -1) {
                this.f68338b.setHintTextColor(i11);
            }
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(n.TPEyeballEditText_android_imeOptions, 0);
        this.f68353x = i12;
        this.f68338b.setImeOptions(i12);
        CharSequence text = typedArrayObtainStyledAttributes.getText(n.TPEyeballEditText_android_imeActionLabel);
        this.f68354y = text;
        if (!TextUtils.isEmpty(text)) {
            this.f68338b.setImeActionLabel(this.f68354y, this.f68353x);
        }
        this.f68338b.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.tplink.libtpcontrols.k0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i13, long j11) {
                this.f68847a.m(adapterView, view, i13, j11);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view, boolean z11) {
        j(view, z11);
        View.OnFocusChangeListener onFocusChangeListener = this.f68355z;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this.A, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(AdapterView adapterView, View view, int i11, long j11) {
        AdapterView.OnItemClickListener onItemClickListener = this.B;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, this.A, i11, j11);
        }
    }

    public EditText getEditText() {
        return this.f68338b;
    }

    public Editable getText() {
        return this.f68338b.getText();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (i.ic_eyeball_iv == view.getId()) {
            this.f68342f = !this.f68342f;
            i();
        }
        if (i.ic_clear_iv == view.getId()) {
            h();
        }
    }

    public void setEmailList(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f68338b.setAdapter(new n50.a(this.f68344i, list));
    }

    public void setNormalList(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f68338b.setAdapter(new ArrayAdapter(this.f68344i, j.auto_complete_normal_adapter, list));
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.f68338b.setOnEditorActionListener(onEditorActionListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f68355z = onFocusChangeListener;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.B = onItemClickListener;
    }

    public void setSublineColor(@ColorRes int i11) {
        this.f68341e.setBackground(getResources().getDrawable(i11));
    }

    public void setText(CharSequence charSequence) {
        this.f68338b.setText(charSequence);
    }

    public TPEyeballEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f68338b.setText(charSequence, bufferType);
    }

    public TPEyeballEditText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68337a = (int) (getResources().getDisplayMetrics().density * 15.0f);
        this.f68338b = null;
        this.f68339c = null;
        this.f68340d = null;
        this.f68341e = null;
        this.f68342f = false;
        this.f68343g = false;
        this.f68345k = "";
        this.f68346o = 15;
        this.f68347p = -1;
        this.f68348q = -1;
        this.f68349r = "";
        this.f68350s = null;
        this.f68352w = false;
        this.f68353x = -1;
        this.f68354y = null;
        this.f68355z = null;
        this.A = null;
        this.B = null;
        this.H = -1;
        this.I = 0.0f;
        this.f68344i = context;
        k(context, attributeSet);
    }

    public void setText(char[] cArr, int i11, int i12) {
        this.f68338b.setText(cArr, i11, i12);
    }

    public void setText(int i11) {
        this.f68338b.setText(i11);
    }

    public void setOnEyeballVisibleChangedListener(b bVar) {
    }
}
