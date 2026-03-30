package com.tplink.iot.mfa.login.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: VerifyCodeView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0016\u0012\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CB\u001b\b\u0016\u0012\u0006\u0010A\u001a\u00020@\u0012\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bB\u0010FB!\b\u0016\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020\u0017¢\u0006\u0004\bB\u0010HJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0014J\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006I"}, d2 = {"Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "code", "Lpf0/j;", "setCodeTextViewSelected", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LATITUDE_SOUTH, "onFinishInflate", "getCode", "setDefaultCode", "text", "setStateText", "errorMsg", "N", "K", "Lcom/tplink/iot/mfa/login/view/c;", "onTextChangeListener", "setOnTextChangeListener", "P", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView$a;", "onViewClickedListener", "setOnViewClickedListener", "", "a", "I", "MAX_NUM", "", "Landroid/widget/TextView;", "b", "[Landroid/widget/TextView;", "editTexts", "", "c", "Z", "isError", "Landroid/widget/EditText;", "d", "Landroid/widget/EditText;", "codeEditTextView", "e", "Landroid/widget/TextView;", "stateText", "Landroid/view/View;", "f", "Landroid/view/View;", "emptyView", "g", "Lcom/tplink/iot/mfa/login/view/c;", "onTextInputChangeListener", "i", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView$a;", "Landroid/text/TextWatcher;", "k", "Landroid/text/TextWatcher;", "mVerifyCodeTextWatcher", "Landroid/view/View$OnClickListener;", "o", "Landroid/view/View$OnClickListener;", "onViewClick", "Landroid/widget/TextView$OnEditorActionListener;", "p", "Landroid/widget/TextView$OnEditorActionListener;", "onDoneEditorActionListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerifyCodeView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int MAX_NUM;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView[] editTexts;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isError;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EditText codeEditTextView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TextView stateText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private View emptyView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private c onTextInputChangeListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private a onViewClickedListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher mVerifyCodeTextWatcher;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener onViewClick;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final TextView.OnEditorActionListener onDoneEditorActionListener;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f46479q;

    /* JADX INFO: compiled from: VerifyCodeView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/mfa/login/view/VerifyCodeView$a;", "", "Lpf0/j;", "T3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void T3();
    }

    /* JADX INFO: compiled from: VerifyCodeView.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/mfa/login/view/VerifyCodeView$b", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lpf0/j;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            kotlin.jvm.internal.j.h(editable, "editable");
            EditText editText = VerifyCodeView.this.codeEditTextView;
            if (editText == null) {
                kotlin.jvm.internal.j.y("codeEditTextView");
                editText = null;
            }
            VerifyCodeView.this.setCodeTextViewSelected(editText.getText().toString());
            VerifyCodeView.this.K();
            c cVar = VerifyCodeView.this.onTextInputChangeListener;
            if (cVar != null) {
                cVar.Aa(VerifyCodeView.this.getCode().length() == VerifyCodeView.this.MAX_NUM);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(charSequence, "charSequence");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(charSequence, "charSequence");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerifyCodeView(Context context) {
        this(context, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M(VerifyCodeView this$0, TextView textView, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.getCode().length() != this$0.MAX_NUM || i11 != 6) {
            return false;
        }
        bp.a.c(this$0, 0, 2, null);
        c cVar = this$0.onTextInputChangeListener;
        if (cVar == null) {
            return true;
        }
        cVar.S4(this$0.getCode());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(VerifyCodeView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        EditText editText = this$0.codeEditTextView;
        EditText editText2 = null;
        if (editText == null) {
            kotlin.jvm.internal.j.y("codeEditTextView");
            editText = null;
        }
        if (!editText.hasFocus()) {
            EditText editText3 = this$0.codeEditTextView;
            if (editText3 == null) {
                kotlin.jvm.internal.j.y("codeEditTextView");
                editText3 = null;
            }
            editText3.requestFocus();
            EditText editText4 = this$0.codeEditTextView;
            if (editText4 == null) {
                kotlin.jvm.internal.j.y("codeEditTextView");
                editText4 = null;
            }
            EditText editText5 = this$0.codeEditTextView;
            if (editText5 == null) {
                kotlin.jvm.internal.j.y("codeEditTextView");
            } else {
                editText2 = editText5;
            }
            editText4.setSelection(editText2.getText().toString().length());
        }
        a aVar = this$0.onViewClickedListener;
        if (aVar != null) {
            aVar.T3();
        }
    }

    private final void S() {
        int i11 = 0;
        if (this.isError) {
            int i12 = this.MAX_NUM;
            while (i11 < i12) {
                TextView textView = this.editTexts[i11];
                if (textView != null) {
                    textView.setBackgroundResource(R.drawable.shape_verify_code_text_error);
                }
                i11++;
            }
            return;
        }
        int i13 = this.MAX_NUM;
        while (i11 < i13) {
            TextView textView2 = this.editTexts[i11];
            if (textView2 != null) {
                textView2.setBackgroundResource(R.drawable.shape_verify_code_text);
            }
            i11++;
        }
    }

    private final void V() {
        TextView textView = null;
        if (this.isError) {
            TextView textView2 = this.stateText;
            if (textView2 == null) {
                kotlin.jvm.internal.j.y("stateText");
            } else {
                textView = textView2;
            }
            textView.setTextColor(getContext().getResources().getColor(R.color.common_iot_red));
            return;
        }
        TextView textView3 = this.stateText;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("stateText");
        } else {
            textView = textView3;
        }
        textView.setTextColor(getContext().getResources().getColor(R.color.black));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCodeTextViewSelected(String str) {
        int length = str.length();
        int i11 = this.MAX_NUM;
        if (length > i11) {
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            TextView textView = this.editTexts[i12];
            if (textView != null) {
                if (i12 < this.MAX_NUM) {
                    textView.setSelected(i12 == length);
                    if (length == this.MAX_NUM && i12 == length - 1) {
                        textView.setSelected(true);
                    }
                }
                if (i12 < length) {
                    int i13 = i12 + 1;
                    String strSubstring = str.substring(i12, i13);
                    kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    textView.setText(strSubstring);
                    String strSubstring2 = str.substring(i12, i13);
                    kotlin.jvm.internal.j.g(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    textView.setContentDescription(strSubstring2);
                } else {
                    textView.setText("");
                    textView.setContentDescription(getContext().getString(R.string.talkback_enter_code));
                }
            }
            i12++;
        }
    }

    public final void K() {
        if (this.isError) {
            this.isError = false;
            V();
            TextView textView = this.stateText;
            if (textView == null) {
                kotlin.jvm.internal.j.y("stateText");
                textView = null;
            }
            textView.setVisibility(8);
            S();
        }
    }

    public final void N(String errorMsg) {
        kotlin.jvm.internal.j.h(errorMsg, "errorMsg");
        this.isError = true;
        V();
        TextView textView = this.stateText;
        TextView textView2 = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("stateText");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView3 = this.stateText;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("stateText");
        } else {
            textView2 = textView3;
        }
        textView2.setText(errorMsg);
        S();
    }

    public final void P() {
        EditText editText = this.codeEditTextView;
        if (editText == null) {
            kotlin.jvm.internal.j.y("codeEditTextView");
            editText = null;
        }
        editText.requestFocus();
    }

    public final String getCode() {
        EditText editText = this.codeEditTextView;
        if (editText == null) {
            kotlin.jvm.internal.j.y("codeEditTextView");
            editText = null;
        }
        return editText.getText().toString();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        TextView textView = (TextView) findViewById(R.id.text_1);
        textView.setEnabled(true);
        this.editTexts[0] = textView;
        this.editTexts[1] = (TextView) findViewById(R.id.text_2);
        this.editTexts[2] = (TextView) findViewById(R.id.text_3);
        this.editTexts[3] = (TextView) findViewById(R.id.text_4);
        this.editTexts[4] = (TextView) findViewById(R.id.text_5);
        this.editTexts[5] = (TextView) findViewById(R.id.text_6);
        View viewFindViewById = findViewById(R.id.code_edit_text);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.code_edit_text)");
        EditText editText = (EditText) viewFindViewById;
        this.codeEditTextView = editText;
        View view = null;
        if (editText == null) {
            kotlin.jvm.internal.j.y("codeEditTextView");
            editText = null;
        }
        editText.addTextChangedListener(this.mVerifyCodeTextWatcher);
        EditText editText2 = this.codeEditTextView;
        if (editText2 == null) {
            kotlin.jvm.internal.j.y("codeEditTextView");
            editText2 = null;
        }
        editText2.setImeOptions(6);
        EditText editText3 = this.codeEditTextView;
        if (editText3 == null) {
            kotlin.jvm.internal.j.y("codeEditTextView");
            editText3 = null;
        }
        editText3.setOnEditorActionListener(this.onDoneEditorActionListener);
        setCodeTextViewSelected("");
        View viewFindViewById2 = findViewById(R.id.tv_state);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.tv_state)");
        this.stateText = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.emptyView);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.emptyView)");
        this.emptyView = viewFindViewById3;
        if (viewFindViewById3 == null) {
            kotlin.jvm.internal.j.y("emptyView");
        } else {
            view = viewFindViewById3;
        }
        view.setOnClickListener(this.onViewClick);
    }

    public final void setDefaultCode(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        setCodeTextViewSelected(code);
    }

    public final void setOnTextChangeListener(c onTextChangeListener) {
        kotlin.jvm.internal.j.h(onTextChangeListener, "onTextChangeListener");
        this.onTextInputChangeListener = onTextChangeListener;
    }

    public final void setOnViewClickedListener(a onViewClickedListener) {
        kotlin.jvm.internal.j.h(onViewClickedListener, "onViewClickedListener");
        this.onViewClickedListener = onViewClickedListener;
    }

    public final void setStateText(String text) {
        kotlin.jvm.internal.j.h(text, "text");
        if (this.isError) {
            return;
        }
        TextView textView = this.stateText;
        TextView textView2 = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("stateText");
            textView = null;
        }
        textView.setText(text);
        TextView textView3 = this.stateText;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("stateText");
        } else {
            textView2 = textView3;
        }
        textView2.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyCodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        kotlin.jvm.internal.j.h(context, "context");
        this.f46479q = new LinkedHashMap();
        this.MAX_NUM = 6;
        this.editTexts = new TextView[6];
        this.mVerifyCodeTextWatcher = new b();
        this.onViewClick = new View.OnClickListener() { // from class: com.tplink.iot.mfa.login.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerifyCodeView.O(this.f46496a, view);
            }
        };
        this.onDoneEditorActionListener = new TextView.OnEditorActionListener() { // from class: com.tplink.iot.mfa.login.view.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return VerifyCodeView.M(this.f46497a, textView, i11, keyEvent);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyCodeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(attributeSet, "attributeSet");
        this.f46479q = new LinkedHashMap();
        this.MAX_NUM = 6;
        this.editTexts = new TextView[6];
        this.mVerifyCodeTextWatcher = new b();
        this.onViewClick = new View.OnClickListener() { // from class: com.tplink.iot.mfa.login.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerifyCodeView.O(this.f46496a, view);
            }
        };
        this.onDoneEditorActionListener = new TextView.OnEditorActionListener() { // from class: com.tplink.iot.mfa.login.view.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i112, KeyEvent keyEvent) {
                return VerifyCodeView.M(this.f46497a, textView, i112, keyEvent);
            }
        };
    }
}
