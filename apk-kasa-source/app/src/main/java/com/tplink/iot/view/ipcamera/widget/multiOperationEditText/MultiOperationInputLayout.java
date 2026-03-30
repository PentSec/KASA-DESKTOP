package com.tplink.iot.view.ipcamera.widget.multiOperationEditText;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AccelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.legacy.widget.Space;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.kasa_android.R;
import rw.e;
import rw.g;
import rw.i;

/* JADX INFO: loaded from: classes5.dex */
public class MultiOperationInputLayout extends LinearLayout {
    private boolean A;
    private TextView B;
    private int H;
    private ColorStateList I;
    private CharSequence L;
    private View.OnClickListener M;
    private boolean M1;
    private boolean P;
    private Drawable Q;
    private View.OnClickListener V1;
    final rw.b V2;
    private CharSequence W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f54967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    EditText f54968b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private Drawable f54969b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private ColorStateList f54970b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f54972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f54973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f54974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f54975g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54976i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Drawable f54977i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private ColorStateList f54978i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Typeface f54979k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f54980m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f54981n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f54982o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private int f54983o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f54984p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private CheckableImageButton f54985p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f54986p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private ColorStateList f54987p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f54988p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private int f54989p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f54990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f54991r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f54992s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f54993v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private ColorStateList f54994v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f54995v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private rw.e f54996v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f54997w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f54998x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f54999x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f55000x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f55001y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private PorterDuff.Mode f55002y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f55003y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f55004z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f55005a;

        class a implements ParcelableCompatCreatorCallbacks<SavedState> {
            a() {
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f55005a) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            TextUtils.writeToParcel(this.f55005a, parcel, i11);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f55005a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }
    }

    class b extends ViewPropertyAnimatorListenerAdapter {
        b() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationStart(View view) {
            view.setVisibility(0);
        }
    }

    class c extends ViewPropertyAnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f55008a;

        c(CharSequence charSequence) {
            this.f55008a = charSequence;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationEnd(View view) {
            MultiOperationInputLayout.this.f54984p.setText(this.f55008a);
            view.setVisibility(4);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MultiOperationInputLayout.this.m();
        }
    }

    class e implements e.b {
        e() {
        }

        @Override // rw.e.b
        public void a(rw.e eVar) {
            MultiOperationInputLayout.this.V2.G(eVar.c());
        }
    }

    private class f extends AccessibilityDelegateCompat {
        f() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(MultiOperationInputLayout.class.getSimpleName());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(MultiOperationInputLayout.class.getSimpleName());
            CharSequence charSequenceO = MultiOperationInputLayout.this.V2.o();
            if (!TextUtils.isEmpty(charSequenceO)) {
                accessibilityNodeInfoCompat.setText(charSequenceO);
            }
            EditText editText = MultiOperationInputLayout.this.f54968b;
            if (editText != null) {
                accessibilityNodeInfoCompat.setLabelFor(editText);
            }
            TextView textView = MultiOperationInputLayout.this.f54984p;
            CharSequence text = textView != null ? textView.getText() : null;
            if (TextUtils.isEmpty(text)) {
                return;
            }
            accessibilityNodeInfoCompat.setContentInvalid(true);
            accessibilityNodeInfoCompat.setError(text);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            CharSequence charSequenceO = MultiOperationInputLayout.this.V2.o();
            if (TextUtils.isEmpty(charSequenceO)) {
                return;
            }
            accessibilityEvent.getText().add(charSequenceO);
        }
    }

    public MultiOperationInputLayout(Context context) {
        this(context, null);
    }

    private void b(TextView textView, int i11) {
        if (this.f54975g == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f54975g = linearLayout;
            linearLayout.setOrientation(0);
            addView(this.f54975g, -1, -2);
            this.f54975g.addView(new Space(getContext()), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (this.f54968b != null) {
                c();
            }
        }
        this.f54975g.setVisibility(0);
        this.f54975g.addView(textView, i11);
        this.f54976i++;
    }

    private void c() {
        ViewCompat.setPaddingRelative(this.f54975g, ViewCompat.getPaddingStart(this.f54968b), 0, ViewCompat.getPaddingEnd(this.f54968b), this.f54968b.getPaddingBottom());
    }

    private void e() {
        Drawable drawable;
        if (!this.f54986p1 || (drawable = this.Q) == null) {
            return;
        }
        if (this.f54999x1 || this.M1) {
            Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
            this.Q = drawableMutate;
            if (this.f54999x1) {
                DrawableCompat.setTintList(drawableMutate, this.f54994v1);
            }
            if (this.M1) {
                DrawableCompat.setTintMode(this.Q, this.f55002y1);
            }
            CheckableImageButton checkableImageButton = this.f54985p0;
            if (checkableImageButton != null) {
                Drawable drawable2 = checkableImageButton.getDrawable();
                Drawable drawable3 = this.Q;
                if (drawable2 != drawable3) {
                    this.f54985p0.setImageDrawable(drawable3);
                }
            }
        }
    }

    private static boolean f(int[] iArr, int i11) {
        for (int i12 : iArr) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    private void g(boolean z11) {
        rw.e eVar = this.f54996v3;
        if (eVar != null && eVar.d()) {
            this.f54996v3.b();
        }
        if (z11 && this.f54988p3) {
            d(1.0f);
        } else {
            this.V2.G(1.0f);
        }
        this.f55003y2 = false;
    }

    private void i(boolean z11) {
        rw.e eVar = this.f54996v3;
        if (eVar != null && eVar.d()) {
            this.f54996v3.b();
        }
        if (z11 && this.f54988p3) {
            d(0.0f);
        } else {
            this.V2.G(0.0f);
        }
        this.f55003y2 = true;
    }

    private boolean j() {
        EditText editText = this.f54968b;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private boolean k() {
        return this.f54983o4 == 3;
    }

    private boolean l() {
        return this.f54989p4 == 1;
    }

    private static void n(ViewGroup viewGroup, boolean z11) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            childAt.setEnabled(z11);
            if (childAt instanceof ViewGroup) {
                n((ViewGroup) childAt, z11);
            }
        }
    }

    private void o(TextView textView) {
        LinearLayout linearLayout = this.f54975g;
        if (linearLayout != null) {
            linearLayout.removeView(textView);
            int i11 = this.f54976i - 1;
            this.f54976i = i11;
            if (i11 == 0) {
                this.f54975g.setVisibility(8);
            }
        }
    }

    private void p(@Nullable CharSequence charSequence, boolean z11) {
        if (!this.f54982o) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        boolean z12 = !TextUtils.isEmpty(charSequence);
        this.f54991r = z12;
        if (this.f54992s == charSequence) {
            if (z12 && this.f54984p.getVisibility() == 0) {
                return;
            }
            if (!this.f54991r && this.f54984p.getVisibility() != 0) {
                return;
            }
        }
        this.f54992s = charSequence;
        ViewCompat.animate(this.f54984p).cancel();
        setShowErrorWithoutErrorText(this.f54991r);
        if (this.f54991r) {
            this.f54984p.setText(charSequence);
            this.f54984p.setVisibility(0);
            if (z11) {
                if (ViewCompat.getAlpha(this.f54984p) == 1.0f) {
                    ViewCompat.setAlpha(this.f54984p, 0.0f);
                }
                ViewCompat.animate(this.f54984p).alpha(1.0f).setDuration(200L).setInterpolator(rw.a.f88461d).setListener(new b()).start();
            } else {
                ViewCompat.setAlpha(this.f54984p, 1.0f);
            }
        } else if (this.f54984p.getVisibility() == 0) {
            if (z11) {
                ViewCompat.animate(this.f54984p).alpha(0.0f).setDuration(200L).setInterpolator(rw.a.f88460c).setListener(new c(charSequence)).start();
            } else {
                this.f54984p.setText(charSequence);
                this.f54984p.setVisibility(4);
            }
        }
        t();
        v(z11);
    }

    private boolean q() {
        return this.f54983o4 == 2;
    }

    private boolean r() {
        return k();
    }

    private void setEditText(EditText editText) {
        if (this.f54968b != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        this.f54968b = editText;
        if (!j()) {
            this.V2.M(this.f54968b.getTypeface());
        }
        this.V2.F(this.f54968b.getTextSize());
        int gravity = this.f54968b.getGravity();
        this.V2.A((gravity & (-113)) | 48);
        this.V2.E(gravity);
        this.f54968b.addTextChangedListener(new a());
        if (this.f54970b2 == null) {
            this.f54970b2 = this.f54968b.getHintTextColors();
        }
        if (this.f54971c && TextUtils.isEmpty(this.f54972d)) {
            setHint(this.f54968b.getHint());
            this.f54968b.setHint((CharSequence) null);
        }
        if (this.f54997w != null) {
            s(this.f54968b.getText().length());
        }
        if (this.f54975g != null) {
            c();
        }
        if (k()) {
            y();
        } else {
            x();
        }
        w(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        this.f54972d = charSequence;
        this.V2.K(charSequence);
    }

    @SuppressLint({"RestrictedApi"})
    private void t() {
        Drawable background;
        TextView textView;
        TextView textView2;
        EditText editText = this.f54968b;
        if (editText == null || (background = editText.getBackground()) == null) {
            return;
        }
        h();
        if (DrawableUtils.canSafelyMutateDrawable(background)) {
            background = background.mutate();
        }
        if (this.f54995v2) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(this.V2.i().getDefaultColor(), PorterDuff.Mode.SRC_IN));
            return;
        }
        if (this.f54991r && (textView2 = this.f54984p) != null) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(textView2.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            return;
        }
        if (this.A && (textView = this.f54997w) != null) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else if (this.f55000x2) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(this.V2.i().getDefaultColor(), PorterDuff.Mode.SRC_IN));
        } else {
            DrawableCompat.clearColorFilter(background);
            this.f54968b.refreshDrawableState();
        }
    }

    private void u() {
        int i11;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f54967a.getLayoutParams();
        if (this.f54971c) {
            if (this.f54973e == null) {
                this.f54973e = new Paint();
            }
            this.f54973e.setTypeface(this.V2.k());
            this.f54973e.setTextSize(this.V2.j());
            i11 = (int) (-this.f54973e.ascent());
        } else {
            i11 = 0;
        }
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        if (i11 != layoutParams.topMargin) {
            layoutParams.topMargin = i11;
            this.f54967a.requestLayout();
        }
    }

    private void x() {
        if (this.f54968b == null) {
            return;
        }
        if (!q()) {
            TextView textView = this.B;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.B == null) {
            TextView textView2 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.multi_operation_text_input_other_operation_text, (ViewGroup) this.f54967a, false);
            this.B = textView2;
            textView2.setTextColor(this.I);
            this.B.setText(this.L);
            this.B.setTextSize(this.H);
            this.B.setOnClickListener(this.M);
            this.f54967a.addView(this.B);
        }
        EditText editText = this.f54968b;
        if (editText != null && ViewCompat.getMinimumHeight(editText) <= 0) {
            this.f54968b.setMinimumHeight(ViewCompat.getMinimumHeight(this.B));
        }
        if (this.f54969b1 == null) {
            this.f54969b1 = new ColorDrawable();
        }
        this.f54969b1.setBounds(0, 0, this.B.getMeasuredWidth(), 1);
        Drawable[] compoundDrawablesRelative = TextViewCompat.getCompoundDrawablesRelative(this.f54968b);
        Drawable drawable = compoundDrawablesRelative[2];
        Drawable drawable2 = this.f54969b1;
        if (drawable != drawable2) {
            this.f54977i1 = drawable;
        }
        TextViewCompat.setCompoundDrawablesRelative(this.f54968b, compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable2, compoundDrawablesRelative[3]);
        this.B.setPadding(this.f54968b.getPaddingLeft(), this.f54968b.getPaddingTop(), this.f54968b.getPaddingRight(), this.f54968b.getPaddingBottom());
        this.B.setVisibility(0);
    }

    private void y() {
        if (this.f54968b == null) {
            return;
        }
        if (!r()) {
            CheckableImageButton checkableImageButton = this.f54985p0;
            if (checkableImageButton != null && checkableImageButton.getVisibility() == 0) {
                this.f54985p0.setVisibility(8);
            }
            if (this.f54969b1 != null) {
                Drawable[] compoundDrawablesRelative = TextViewCompat.getCompoundDrawablesRelative(this.f54968b);
                if (compoundDrawablesRelative[2] == this.f54969b1) {
                    TextViewCompat.setCompoundDrawablesRelative(this.f54968b, compoundDrawablesRelative[0], compoundDrawablesRelative[1], this.f54977i1, compoundDrawablesRelative[3]);
                    this.f54969b1 = null;
                    return;
                }
                return;
            }
            return;
        }
        if (this.f54985p0 == null) {
            CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.multi_operation_text_input_password_btn, (ViewGroup) this.f54967a, false);
            this.f54985p0 = checkableImageButton2;
            checkableImageButton2.setImageDrawable(this.Q);
            this.f54985p0.setContentDescription(this.W);
            this.f54967a.addView(this.f54985p0);
            setOperationToggleChecked(this.P);
            if (l()) {
                this.f54985p0.setOnClickListener(new d());
            } else {
                this.f54985p0.setOnClickListener(this.V1);
            }
        }
        EditText editText = this.f54968b;
        if (editText != null && ViewCompat.getMinimumHeight(editText) <= 0) {
            this.f54968b.setMinimumHeight(ViewCompat.getMinimumHeight(this.f54985p0));
        }
        this.f54985p0.setVisibility(0);
        if (this.f54969b1 == null) {
            this.f54969b1 = new ColorDrawable();
        }
        this.f54969b1.setBounds(0, 0, this.f54985p0.getMeasuredWidth(), 1);
        Drawable[] compoundDrawablesRelative2 = TextViewCompat.getCompoundDrawablesRelative(this.f54968b);
        Drawable drawable = compoundDrawablesRelative2[2];
        Drawable drawable2 = this.f54969b1;
        if (drawable != drawable2) {
            this.f54977i1 = drawable;
        }
        TextViewCompat.setCompoundDrawablesRelative(this.f54968b, compoundDrawablesRelative2[0], compoundDrawablesRelative2[1], drawable2, compoundDrawablesRelative2[3]);
        this.f54985p0.setPadding(this.f54968b.getPaddingLeft(), this.f54968b.getPaddingTop(), this.f54968b.getPaddingRight(), this.f54968b.getPaddingBottom());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i11, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f54967a.addView(view, layoutParams2);
        this.f54967a.setLayoutParams(layoutParams);
        u();
        setEditText((EditText) view);
    }

    @VisibleForTesting
    void d(float f11) {
        if (this.V2.n() == f11) {
            return;
        }
        if (this.f54996v3 == null) {
            rw.e eVarA = i.a();
            this.f54996v3 = eVarA;
            eVarA.g(rw.a.f88458a);
            this.f54996v3.e(200L);
            this.f54996v3.a(new e());
        }
        this.f54996v3.f(this.V2.n(), f11);
        this.f54996v3.h();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f54981n4 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f54981n4 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f54971c) {
            this.V2.h(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f54980m4) {
            return;
        }
        this.f54980m4 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        v(ViewCompat.isLaidOut(this) && isEnabled());
        t();
        rw.b bVar = this.V2;
        if (bVar != null ? bVar.J(drawableState) | false : false) {
            invalidate();
        }
        this.f54980m4 = false;
    }

    public int getCounterMaxLength() {
        return this.f54998x;
    }

    @Nullable
    public EditText getEditText() {
        return this.f54968b;
    }

    @Nullable
    public CharSequence getError() {
        if (this.f54982o) {
            return this.f54992s;
        }
        return null;
    }

    @Nullable
    public CharSequence getHint() {
        if (this.f54971c) {
            return this.f54972d;
        }
        return null;
    }

    public TextView getOperationTextView() {
        return this.B;
    }

    public CheckableImageButton getOperationToggleView() {
        return this.f54985p0;
    }

    public String getText() {
        EditText editText = this.f54968b;
        return editText == null ? "" : editText.getText().toString();
    }

    public String getTrimText() {
        EditText editText = this.f54968b;
        return editText == null ? "" : editText.getText().toString().trim();
    }

    @NonNull
    public Typeface getTypeface() {
        return this.f54979k;
    }

    void m() {
        int selectionEnd = this.f54968b.getSelectionEnd();
        if (j()) {
            this.f54968b.setTransformationMethod(null);
            this.f54985p0.setChecked(true);
        } else {
            this.f54968b.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.f54985p0.setChecked(false);
        }
        this.f54968b.setSelection(selectionEnd);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        EditText editText;
        super.onLayout(z11, i11, i12, i13, i14);
        if (!this.f54971c || (editText = this.f54968b) == null) {
            return;
        }
        Rect rect = this.f54974f;
        g.a(this, editText, rect);
        int compoundPaddingLeft = rect.left + this.f54968b.getCompoundPaddingLeft();
        int compoundPaddingRight = rect.right - this.f54968b.getCompoundPaddingRight();
        this.V2.C(compoundPaddingLeft, rect.top + this.f54968b.getCompoundPaddingTop(), compoundPaddingRight, rect.bottom - this.f54968b.getCompoundPaddingBottom());
        this.V2.x(compoundPaddingLeft, getPaddingTop(), compoundPaddingRight, (i14 - i12) - getPaddingBottom());
        this.V2.v();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        y();
        x();
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.f55005a);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f54991r) {
            savedState.f55005a = getError();
        }
        return savedState;
    }

    void s(int i11) {
        boolean z11 = this.A;
        int i12 = this.f54998x;
        if (i12 == -1) {
            this.f54997w.setText(String.valueOf(i11));
            this.A = false;
        } else {
            boolean z12 = i11 > i12;
            this.A = z12;
            if (z11 != z12) {
                TextViewCompat.setTextAppearance(this.f54997w, z12 ? this.f55004z : this.f55001y);
            }
            this.f54997w.setText(getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i11), Integer.valueOf(this.f54998x)));
        }
        if (this.f54968b == null || z11 == this.A) {
            return;
        }
        v(false);
        t();
    }

    public void setCollapsingTextSize(int i11) {
        this.V2.B(i11);
    }

    public void setCounterEnabled(boolean z11) {
        if (this.f54993v != z11) {
            if (z11) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f54997w = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface = this.f54979k;
                if (typeface != null) {
                    this.f54997w.setTypeface(typeface);
                }
                this.f54997w.setMaxLines(1);
                try {
                    TextViewCompat.setTextAppearance(this.f54997w, this.f55001y);
                } catch (Exception unused) {
                    TextViewCompat.setTextAppearance(this.f54997w, 2132017676);
                    this.f54997w.setTextColor(ContextCompat.getColor(getContext(), R.color.text_input_error_color_light));
                }
                b(this.f54997w, -1);
                EditText editText = this.f54968b;
                if (editText == null) {
                    s(0);
                } else {
                    s(editText.getText().length());
                }
            } else {
                o(this.f54997w);
                this.f54997w = null;
            }
            this.f54993v = z11;
        }
    }

    public void setCounterMaxLength(int i11) {
        if (this.f54998x != i11) {
            if (i11 > 0) {
                this.f54998x = i11;
            } else {
                this.f54998x = -1;
            }
            if (this.f54993v) {
                EditText editText = this.f54968b;
                s(editText == null ? 0 : editText.getText().length());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        n(this, z11);
        super.setEnabled(z11);
    }

    public void setError(@Nullable CharSequence charSequence) {
        TextView textView;
        p(charSequence, ViewCompat.isLaidOut(this) && isEnabled() && ((textView = this.f54984p) == null || !TextUtils.equals(textView.getText(), charSequence)));
    }

    public void setErrorEnabled(boolean z11) {
        if (this.f54982o != z11) {
            TextView textView = this.f54984p;
            if (textView != null) {
                ViewCompat.animate(textView).cancel();
            }
            if (z11) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f54984p = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_error);
                Typeface typeface = this.f54979k;
                if (typeface != null) {
                    this.f54984p.setTypeface(typeface);
                }
                try {
                    TextViewCompat.setTextAppearance(this.f54984p, this.f54990q);
                } catch (Exception unused) {
                }
                boolean z12 = this.f54984p.getTextColors().getDefaultColor() == -65281;
                if (z12) {
                    TextViewCompat.setTextAppearance(this.f54984p, 2132017676);
                    this.f54984p.setTextColor(ContextCompat.getColor(getContext(), R.color.text_input_error_color_light));
                }
                this.f54984p.setVisibility(4);
                ViewCompat.setAccessibilityLiveRegion(this.f54984p, 1);
                b(this.f54984p, 0);
            } else {
                this.f54991r = false;
                t();
                o(this.f54984p);
                this.f54984p = null;
            }
            this.f54982o = z11;
        }
    }

    public void setErrorTextAppearance(@StyleRes int i11) {
        this.f54990q = i11;
        TextView textView = this.f54984p;
        if (textView != null) {
            TextViewCompat.setTextAppearance(textView, i11);
        }
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.f54971c) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z11) {
        this.f54988p3 = z11;
    }

    public void setHintEnabled(boolean z11) {
        if (z11 != this.f54971c) {
            this.f54971c = z11;
            CharSequence hint = this.f54968b.getHint();
            if (!this.f54971c) {
                if (!TextUtils.isEmpty(this.f54972d) && TextUtils.isEmpty(hint)) {
                    this.f54968b.setHint(this.f54972d);
                }
                setHintInternal(null);
            } else if (!TextUtils.isEmpty(hint)) {
                if (TextUtils.isEmpty(this.f54972d)) {
                    setHint(hint);
                }
                this.f54968b.setHint((CharSequence) null);
            }
            if (this.f54968b != null) {
                u();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i11) {
        this.V2.y(i11);
        this.f54978i2 = this.V2.i();
        if (this.f54968b != null) {
            v(false);
            u();
        }
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        EditText editText = this.f54968b;
        if (editText != null) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
    }

    public void setOperationTextViewOnclickListener(View.OnClickListener onClickListener) {
        this.M = onClickListener;
        TextView textView = this.B;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    public void setOperationToggleChecked(boolean z11) {
        CheckableImageButton checkableImageButton = this.f54985p0;
        if (checkableImageButton != null) {
            checkableImageButton.setChecked(z11);
            if (!l()) {
                this.f54968b.setTransformationMethod(null);
            } else if (z11 && j()) {
                this.f54968b.setTransformationMethod(null);
            } else {
                this.f54968b.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    public void setOperationToggleOnclickListener(View.OnClickListener onClickListener) {
        if (l()) {
            return;
        }
        this.V1 = onClickListener;
        CheckableImageButton checkableImageButton = this.f54985p0;
        if (checkableImageButton != null) {
            checkableImageButton.setOnClickListener(onClickListener);
        }
    }

    public void setSelection(int i11) {
        EditText editText = this.f54968b;
        if (editText != null) {
            editText.setSelection(i11);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void setShowErrorWithoutErrorText(boolean z11) {
        if (this.f54995v2 == z11) {
            return;
        }
        this.f54995v2 = z11;
        if (z11) {
            this.V2.z(this.f54987p2);
        } else if (f(getDrawableState(), android.R.attr.state_focused)) {
            this.V2.z(this.f54978i2);
        } else {
            this.V2.z(this.f54970b2);
        }
        Drawable background = this.f54968b.getBackground();
        if (background == null) {
            return;
        }
        h();
        if (DrawableUtils.canSafelyMutateDrawable(background)) {
            background = background.mutate();
        }
        background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(this.V2.i().getDefaultColor(), PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    public void setText(@StringRes int i11) {
        setText(getResources().getString(i11));
    }

    public void setTransformationMethod(TransformationMethod transformationMethod) {
        EditText editText = this.f54968b;
        if (editText != null) {
            editText.setTransformationMethod(transformationMethod);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f54979k) {
            this.f54979k = typeface;
            this.V2.M(typeface);
            TextView textView = this.f54997w;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
            TextView textView2 = this.f54984p;
            if (textView2 != null) {
                textView2.setTypeface(typeface);
            }
        }
    }

    void v(boolean z11) {
        w(z11, false);
    }

    void w(boolean z11, boolean z12) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f54968b;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        boolean zF = f(getDrawableState(), android.R.attr.state_focused);
        boolean zIsEmpty = true ^ TextUtils.isEmpty(getError());
        ColorStateList colorStateList2 = this.f54970b2;
        if (colorStateList2 != null) {
            this.V2.D(colorStateList2);
        }
        if (zIsEnabled && this.f54995v2) {
            this.V2.z(this.f54987p2);
        } else if (zIsEnabled && this.A && (textView = this.f54997w) != null) {
            this.V2.z(textView.getTextColors());
        } else if (zIsEnabled && zF && (colorStateList = this.f54978i2) != null) {
            this.V2.z(colorStateList);
        } else {
            ColorStateList colorStateList3 = this.f54970b2;
            if (colorStateList3 != null) {
                this.V2.z(colorStateList3);
            }
        }
        if (z13 || (isEnabled() && (zF || zIsEmpty))) {
            if (z12 || this.f55003y2) {
                g(z11);
                return;
            }
            return;
        }
        if (z12 || !this.f55003y2) {
            i(z11);
        }
    }

    public MultiOperationInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setText(String str) {
        EditText editText = this.f54968b;
        if (editText != null) {
            editText.setText(str);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public MultiOperationInputLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        this.f54974f = new Rect();
        this.H = 15;
        rw.b bVar = new rw.b(this);
        this.V2 = bVar;
        rw.d.a(context);
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f54967a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        bVar.L(rw.a.f88459b);
        bVar.I(new AccelerateInterpolator());
        bVar.A(BadgeDrawable.TOP_START);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, oo.b.MultiOperationInputLayout, i11, R.style.MultiOperationInputLayout);
        this.f54971c = tintTypedArrayObtainStyledAttributes.getBoolean(9, true);
        setHint(tintTypedArrayObtainStyledAttributes.getText(1));
        this.f54988p3 = tintTypedArrayObtainStyledAttributes.getBoolean(8, true);
        if (tintTypedArrayObtainStyledAttributes.hasValue(0)) {
            ColorStateList colorStateList = tintTypedArrayObtainStyledAttributes.getColorStateList(0);
            this.f54978i2 = colorStateList;
            this.f54970b2 = colorStateList;
        }
        if (tintTypedArrayObtainStyledAttributes.getResourceId(10, -1) != -1) {
            setHintTextAppearance(tintTypedArrayObtainStyledAttributes.getResourceId(10, 0));
        }
        this.f54986p1 = tintTypedArrayObtainStyledAttributes.getBoolean(17, false);
        this.f54990q = tintTypedArrayObtainStyledAttributes.getResourceId(7, 0);
        boolean z11 = tintTypedArrayObtainStyledAttributes.getBoolean(6, false);
        boolean z12 = tintTypedArrayObtainStyledAttributes.getBoolean(2, false);
        setCounterMaxLength(tintTypedArrayObtainStyledAttributes.getInt(3, -1));
        this.f55001y = tintTypedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f55004z = tintTypedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (tintTypedArrayObtainStyledAttributes.hasValue(20)) {
            this.Q = tintTypedArrayObtainStyledAttributes.getDrawable(20);
        } else {
            this.Q = getResources().getDrawable(R.drawable.password_eye_bg);
        }
        this.P = tintTypedArrayObtainStyledAttributes.getBoolean(18, false);
        if (tintTypedArrayObtainStyledAttributes.hasValue(19)) {
            this.W = tintTypedArrayObtainStyledAttributes.getText(19);
        } else {
            this.W = "";
        }
        this.f55000x2 = tintTypedArrayObtainStyledAttributes.getBoolean(25, false);
        if (tintTypedArrayObtainStyledAttributes.hasValue(21)) {
            this.f54999x1 = true;
            this.f54994v1 = tintTypedArrayObtainStyledAttributes.getColorStateList(21);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(22)) {
            this.M1 = true;
            this.f55002y1 = i.b(tintTypedArrayObtainStyledAttributes.getInt(22, -1), null);
        }
        this.f54983o4 = tintTypedArrayObtainStyledAttributes.getInt(24, 1);
        this.f54989p4 = tintTypedArrayObtainStyledAttributes.getInt(23, 2);
        if (tintTypedArrayObtainStyledAttributes.hasValue(12)) {
            this.f54987p2 = tintTypedArrayObtainStyledAttributes.getColorStateList(12);
        } else {
            this.f54987p2 = this.f54970b2;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(13)) {
            this.I = tintTypedArrayObtainStyledAttributes.getColorStateList(13);
        } else {
            this.I = this.f54970b2;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(15)) {
            this.H = tintTypedArrayObtainStyledAttributes.getInteger(15, this.H);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(16)) {
            this.L = tintTypedArrayObtainStyledAttributes.getText(16);
        } else {
            this.L = "";
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        setErrorEnabled(z11);
        setCounterEnabled(z12);
        e();
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setAccessibilityDelegate(this, new f());
    }

    private void h() {
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            MultiOperationInputLayout.this.v(!r0.f54981n4);
            MultiOperationInputLayout multiOperationInputLayout = MultiOperationInputLayout.this;
            if (multiOperationInputLayout.f54993v) {
                multiOperationInputLayout.s(editable.length());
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
