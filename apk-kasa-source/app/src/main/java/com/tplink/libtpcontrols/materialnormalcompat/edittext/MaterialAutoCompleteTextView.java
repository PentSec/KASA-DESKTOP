package com.tplink.libtpcontrols.materialnormalcompat.edittext;

import android.R;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpcontrols.g;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.k;
import com.tplink.libtpcontrols.n;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {
    private int A;
    ObjectAnimator A4;
    private boolean B;
    ObjectAnimator B4;
    View.OnFocusChangeListener C4;
    View.OnFocusChangeListener D4;
    private List<x50.b> E4;
    private Context F4;
    private CharSequence G4;
    private boolean H;
    private CharSequence H4;
    private boolean I;
    private Animator.AnimatorListener I4;
    private Bitmap J4;
    private int K4;
    private int L;
    private int L4;
    private int M;
    private Typeface M1;
    private CharSequence M4;
    private int N4;
    private int O4;
    private int P;
    private int P4;
    private float Q;
    private int Q4;
    private int R4;
    private StaticLayout S4;
    private boolean T4;
    private Bitmap[] U4;
    private CharSequence V1;
    private Bitmap[] V2;
    private Bitmap[] V4;
    private float W;
    private boolean W4;
    private int X4;
    private int Y4;
    private int Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68873a;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private int f68874a5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68875b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f68876b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f68877b2;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private boolean f68878b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68879c;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    private boolean f68880c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68881d;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    private boolean f68882d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68883e;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    private int f68884e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68885f;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    private String f68886f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68887g;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    private int f68888g5;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    private boolean f68889h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68890i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private String f68891i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f68892i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68893k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f68894m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f68895n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68896o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f68897o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68898p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String f68899p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f68900p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f68901p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private Bitmap[] f68902p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private int f68903p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68904q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private int f68905q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68906r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private boolean f68907r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f68908s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private boolean f68909s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private ColorStateList f68910t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private ColorStateList f68911u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f68912v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f68913v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f68914v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private Bitmap[] f68915v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private ArgbEvaluator f68916v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f68917w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    Paint f68918w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f68919x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private float f68920x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f68921x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    TextPaint f68922x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f68923y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private Typeface f68924y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f68925y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    StaticLayout f68926y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f68927z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    ObjectAnimator f68928z4;

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (MaterialAutoCompleteTextView.this.f68896o && MaterialAutoCompleteTextView.this.f68898p) {
                if (z11) {
                    MaterialAutoCompleteTextView.this.getLabelFocusAnimator().start();
                } else {
                    MaterialAutoCompleteTextView.this.getLabelFocusAnimator().reverse();
                }
            }
            if (MaterialAutoCompleteTextView.this.f68896o) {
                if (z11) {
                    if (!MaterialAutoCompleteTextView.this.f68913v1) {
                        MaterialAutoCompleteTextView.this.f68913v1 = true;
                        MaterialAutoCompleteTextView.this.getLabelAnimator().start();
                        MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
                        materialAutoCompleteTextView.G4 = materialAutoCompleteTextView.getHint();
                        MaterialAutoCompleteTextView.this.setHint("");
                    }
                    Log.i("material_debug", "focus != 0 fs: " + MaterialAutoCompleteTextView.this.f68913v1);
                    Log.i("material_debug", "focus != 0 hint:" + ((Object) MaterialAutoCompleteTextView.this.G4));
                } else {
                    if (MaterialAutoCompleteTextView.this.f68913v1 && TextUtils.isEmpty(MaterialAutoCompleteTextView.this.getText())) {
                        MaterialAutoCompleteTextView.this.f68913v1 = false;
                        MaterialAutoCompleteTextView.this.getLabelAnimator().reverse();
                    }
                    Log.i("material_debug", "focus = 0 fs: " + MaterialAutoCompleteTextView.this.f68913v1);
                    Log.i("material_debug", "focus = 0 hint:" + ((Object) MaterialAutoCompleteTextView.this.G4));
                }
            }
            if (MaterialAutoCompleteTextView.this.f68894m4 && !z11) {
                MaterialAutoCompleteTextView.this.h0();
            }
            View.OnFocusChangeListener onFocusChangeListener = MaterialAutoCompleteTextView.this.D4;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view, z11);
            }
        }
    }

    public interface e {
    }

    public MaterialAutoCompleteTextView(Context context) {
        super(context);
        this.f68876b1 = -1;
        this.f68916v4 = new ArgbEvaluator();
        this.f68918w4 = new Paint(1);
        this.f68922x4 = new TextPaint(1);
        this.I4 = null;
        this.N4 = 0;
        this.O4 = 0;
        this.P4 = 0;
        this.Q4 = 0;
        this.R4 = 0;
        this.W4 = false;
        this.X4 = 0;
        this.Y4 = 0;
        this.Z4 = 0;
        this.f68874a5 = 0;
        this.f68878b5 = false;
        this.f68880c5 = false;
        this.f68882d5 = false;
        N(context, null);
    }

    @TargetApi(16)
    private void B() {
        int width = (e0() ? this.f68915v3[0].getWidth() : 0) + (c0() ? this.U4[0].getWidth() : 0);
        int i11 = this.X4 + this.Y4;
        if (this.T4) {
            i11 += this.Z4 + this.f68874a5;
        }
        if (d0()) {
            super.setPaddingRelative(this.f68912v + this.f68879c + 0, this.f68906r + this.f68873a, this.f68917w + this.f68881d + width + this.N4 + i11, this.f68908s + this.f68875b);
        } else {
            super.setPadding(this.f68912v + this.f68879c + 0, this.f68906r + this.f68873a, this.f68917w + this.f68881d + width + this.N4 + i11, this.f68908s + this.f68875b);
        }
    }

    private StaticLayout C(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return null;
        }
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        TextPaint textPaint = this.f68922x4;
        return new StaticLayout(charSequence, textPaint, (int) textPaint.measureText(charSequence.toString()), alignment, 1.0f, 0.0f, true);
    }

    private Bitmap D(@DrawableRes int i11) {
        if (i11 == -1) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(getResources(), i11, options);
        int iMax = Math.max(options.outWidth, options.outHeight);
        int i12 = this.f68903p4;
        options.inSampleSize = iMax > i12 ? iMax / i12 : 1;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(getResources(), i11, options);
    }

    private Bitmap[] E(@DrawableRes int i11) {
        if (i11 == -1) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(getResources(), i11, options);
        int iMax = Math.max(options.outWidth, options.outHeight);
        int i12 = this.f68903p4;
        options.inSampleSize = iMax > i12 ? iMax / i12 : 1;
        options.inJustDecodeBounds = false;
        return F(BitmapFactory.decodeResource(getResources(), i11, options));
    }

    private Bitmap[] F(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap[] bitmapArr = new Bitmap[4];
        bitmapArr[0] = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmapArr[0]);
        int i11 = this.f68904q;
        canvas.drawColor((w50.a.a(i11) ? ViewCompat.MEASURED_STATE_MASK : -1979711488) | (i11 & 16777215), PorterDuff.Mode.SRC_IN);
        bitmapArr[1] = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        new Canvas(bitmapArr[1]).drawColor(this.f68919x, PorterDuff.Mode.SRC_IN);
        bitmapArr[2] = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas2 = new Canvas(bitmapArr[2]);
        int i12 = this.f68904q;
        canvas2.drawColor((w50.a.a(i12) ? 1275068416 : 1107296256) | (16777215 & i12), PorterDuff.Mode.SRC_IN);
        bitmapArr[3] = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        new Canvas(bitmapArr[3]).drawColor(this.f68923y, PorterDuff.Mode.SRC_IN);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapArr;
    }

    private Bitmap[] G(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        int i11 = this.f68903p4;
        return F(Bitmap.createScaledBitmap(bitmapCreateBitmap, i11, i11, false));
    }

    private Bitmap[] H(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap[] bitmapArr = {bitmap.copy(Bitmap.Config.ARGB_8888, true), bitmap.copy(Bitmap.Config.ARGB_8888, true), bitmap.copy(Bitmap.Config.ARGB_8888, true), bitmap.copy(Bitmap.Config.ARGB_8888, true)};
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapArr;
    }

    private Bitmap[] I(@DrawableRes int i11) {
        if (i11 == -1) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(getResources(), i11, options);
        int iMax = Math.max(options.outWidth, options.outHeight);
        int i12 = this.f68903p4;
        options.inSampleSize = iMax > i12 ? iMax / i12 : 1;
        options.inJustDecodeBounds = false;
        return H(BitmapFactory.decodeResource(getResources(), i11, options));
    }

    private ObjectAnimator J(float f11) {
        ObjectAnimator objectAnimator = this.B4;
        if (objectAnimator == null) {
            this.B4 = ObjectAnimator.ofFloat(this, "currentBottomLines", f11);
        } else {
            objectAnimator.cancel();
            this.B4.setFloatValues(f11);
        }
        return this.B4;
    }

    private Typeface K(@NonNull String str) {
        return Typeface.createFromAsset(getContext().getAssets(), str);
    }

    private int L(int i11) {
        return com.tplink.libtpcontrols.materialnormalcompat.edittext.a.a(getContext(), i11);
    }

    private boolean M() {
        return this.f68927z > 0 || this.A > 0;
    }

    private void N(Context context, AttributeSet attributeSet) {
        int i11;
        this.F4 = context;
        this.f68903p4 = getResources().getDimensionPixelSize(g.icon_max_size);
        this.f68893k = getResources().getDimensionPixelSize(g.inner_components_spacing);
        this.L = getResources().getDimensionPixelSize(g.bottom_ellipsis_height);
        this.K4 = getResources().getDimensionPixelSize(g.error_icon_width);
        this.L4 = getResources().getDimensionPixelSize(g.error_icon_height);
        this.O4 = getResources().getDimensionPixelSize(g.postfix_max_length);
        this.P4 = getResources().getDimensionPixelSize(g.postfix_min_length);
        this.X4 = L(3);
        this.Y4 = L(3);
        this.Z4 = L(3);
        this.f68874a5 = L(3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.MaterialEditText);
        this.f68910t4 = typedArrayObtainStyledAttributes.getColorStateList(n.MaterialEditText_met_textColor);
        this.f68911u4 = typedArrayObtainStyledAttributes.getColorStateList(n.MaterialEditText_met_textColorHint);
        this.f68904q = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_baseColor, ViewCompat.MEASURED_STATE_MASK);
        TypedValue typedValue = new TypedValue();
        try {
            try {
                context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
                i11 = typedValue.data;
            } catch (Exception unused) {
                int identifier = getResources().getIdentifier("colorPrimary", "attr", getContext().getPackageName());
                if (identifier == 0) {
                    throw new RuntimeException("colorPrimary not found");
                }
                context.getTheme().resolveAttribute(identifier, typedValue, true);
                i11 = typedValue.data;
            }
        } catch (Exception unused2) {
            i11 = this.f68904q;
        }
        this.f68919x = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_primaryColor, i11);
        setFloatingLabelInternal(typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_floatingLabel, 0));
        this.f68923y = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_errorColor, Color.parseColor("#e7492E"));
        this.f68927z = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_minCharacters, 0);
        this.A = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_maxCharacters, 0);
        this.B = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_singleLineEllipsis, false);
        this.f68899p0 = typedArrayObtainStyledAttributes.getString(n.MaterialEditText_met_helperText);
        this.f68876b1 = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_helperTextColor, -1);
        this.P = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_minBottomTextLines, 0);
        String string = typedArrayObtainStyledAttributes.getString(n.MaterialEditText_met_accentTypeface);
        if (string != null && !isInEditMode()) {
            Typeface typefaceK = K(string);
            this.f68924y1 = typefaceK;
            this.f68922x4.setTypeface(typefaceK);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(n.MaterialEditText_met_typeface);
        if (string2 != null && !isInEditMode()) {
            Typeface typefaceK2 = K(string2);
            this.M1 = typefaceK2;
            setTypeface(typefaceK2);
        }
        String string3 = typedArrayObtainStyledAttributes.getString(n.MaterialEditText_met_floatingLabelText);
        this.V1 = string3;
        if (string3 == null) {
            this.V1 = getHint();
        }
        this.f68890i = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_floatingLabelPadding, this.f68893k);
        this.f68883e = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_floatingLabelTextSize, getResources().getDimensionPixelSize(g.floating_label_text_size));
        this.f68885f = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_floatingLabelTextColor, -1);
        this.f68921x2 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_floatingLabelAnimating, true);
        this.f68887g = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_bottomTextSize, getResources().getDimensionPixelSize(g.bottom_text_size));
        this.f68877b2 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_hideUnderline, false);
        this.f68892i2 = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_underlineColor, -1);
        this.f68901p2 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_autoValidate, false);
        this.V2 = E(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconLeft, -1));
        this.f68902p3 = E(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconRight, -1));
        this.f68895n4 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_clearButton, true);
        this.f68905q4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_iconPadding, L(16));
        this.H = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_floatingLabelAlwaysShown, false);
        this.I = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_helperTextAlwaysShown, false);
        this.f68894m4 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_validateOnFocusLost, false);
        this.f68925y2 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_checkCharactersCountAtBeginning, true);
        this.M4 = typedArrayObtainStyledAttributes.getString(n.MaterialEditText_met_postfix_text);
        this.Q4 = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_postfix_textColor, -1);
        this.f68888g5 = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_disable_underline_style, 0);
        this.f68889h5 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_enable_error_icon, true);
        this.R4 = (int) getTextSize();
        if (this.Q4 < 0) {
            this.Q4 = this.f68904q;
        }
        this.J4 = D(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconError, k.alert_triangle_met));
        if (!this.f68889h5) {
            this.J4 = null;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_icon_color_mode, 0);
        this.f68884e5 = i12;
        if (i12 == 0) {
            this.f68915v3 = I(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconClear, k.clear_cross_met));
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconEyeOn, -1);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconEyeOff, -1);
            if (resourceId <= 0 || resourceId2 <= 0) {
                this.U4 = I(k.eyeball_invisible_met);
                this.V4 = I(k.eyeball_visible_met);
            } else {
                this.U4 = I(resourceId2);
                this.V4 = I(resourceId);
            }
        } else {
            this.f68915v3 = E(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconClear, k.ic_clear));
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconEyeOn, -1);
            int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconEyeOff, -1);
            if (resourceId3 <= 0 || resourceId4 <= 0) {
                this.U4 = E(k.ic_visibility_off);
                this.V4 = E(k.ic_visibility);
            } else {
                this.U4 = E(resourceId4);
                this.V4 = E(resourceId3);
            }
        }
        this.T4 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_password, false);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_clear_left, 0);
        if (dimensionPixelSize > 0) {
            this.X4 = dimensionPixelSize;
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_clear_right, 0);
        if (dimensionPixelSize2 > 0) {
            this.Y4 = dimensionPixelSize2;
        }
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_eyeball_left, 0);
        if (dimensionPixelSize3 > 0) {
            this.Z4 = dimensionPixelSize3;
        }
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_eyeball_right, 0);
        if (dimensionPixelSize4 > 0) {
            this.f68874a5 = dimensionPixelSize4;
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom});
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
        this.f68912v = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, dimensionPixelSize5);
        this.f68906r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, dimensionPixelSize5);
        this.f68917w = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, dimensionPixelSize5);
        this.f68908s = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, dimensionPixelSize5);
        typedArrayObtainStyledAttributes2.recycle();
        setBackground(null);
        if (this.B) {
            TransformationMethod transformationMethod = getTransformationMethod();
            setSingleLine();
            setTransformationMethod(transformationMethod);
        }
        Q();
        S();
        V();
        U();
        T();
        W();
        P();
        X();
        x();
        R();
        O();
    }

    private void O() {
        o();
        if (this.A > 0 || this.f68927z > 0) {
            this.f68882d5 = true;
        }
    }

    private void P() {
        addTextChangedListener(new c());
        d dVar = new d();
        this.C4 = dVar;
        super.setOnFocusChangeListener(dVar);
    }

    private void Q() {
        if (d0()) {
            setGravity(5);
        }
    }

    private void R() {
        this.I4 = new b();
    }

    private void S() {
        int i11 = 0;
        boolean z11 = this.f68927z > 0 || this.A > 0 || this.B || this.f68891i1 != null || this.f68899p0 != null || this.f68886f5 != null;
        int i12 = this.P;
        if (i12 > 0) {
            i11 = i12;
        } else if (z11) {
            i11 = 1;
        }
        this.M = i11;
        this.Q = i11;
    }

    private void T() {
        this.f68873a = this.f68896o ? this.f68883e + this.f68890i : this.f68890i;
        this.f68922x4.setTextSize(this.f68887g);
        Paint.FontMetrics fontMetrics = this.f68922x4.getFontMetrics();
        int i11 = ((int) ((fontMetrics.descent - fontMetrics.ascent) * this.Q)) + (this.f68877b2 ? this.f68893k : this.f68893k * 2);
        this.f68875b = i11;
        Bitmap bitmap = this.J4;
        if (bitmap != null) {
            this.f68875b = i11 + (bitmap.getHeight() / 3);
        }
        this.f68879c = this.V2 == null ? 0 : this.f68905q4;
        this.f68881d = this.f68902p3 != null ? this.f68905q4 : 0;
        B();
    }

    private void U() {
        w();
    }

    private void V() {
        this.N4 = 0;
        if (TextUtils.isEmpty(this.M4)) {
            this.N4 = 0;
            return;
        }
        int iMeasureText = (int) getPaint().measureText(this.M4.toString());
        this.N4 = iMeasureText;
        int i11 = this.O4;
        if (iMeasureText > i11) {
            this.N4 = i11;
        }
        int i12 = this.N4;
        int i13 = this.P4;
        if (i12 < i13) {
            this.N4 = i13;
        }
    }

    private void W() {
        if (TextUtils.isEmpty(getText())) {
            f0();
            this.G4 = getHint();
            this.H4 = getHint();
        } else {
            f0();
            Selection.setSelection(getText(), getText().length());
            this.f68900p1 = 1.0f;
            this.f68913v1 = true;
            this.G4 = getHint();
            this.H4 = getHint();
            setHint("");
        }
        g0();
    }

    private void X() {
        addTextChangedListener(new a());
    }

    private boolean Y(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        int scrollX = getScrollX() + (this.V2 == null ? 0 : this.f68905q4);
        int scrollX2 = getScrollX() + (this.f68902p3 == null ? getWidth() : getWidth() - this.f68905q4);
        int iR = r();
        int width = this.f68915v3[0].getWidth() + this.X4 + this.Y4;
        int iT = d0() ? ((scrollX + t()) + this.N4) - getScrollX() : ((scrollX2 - iR) - this.N4) - getScrollX();
        int iS = s() - L(3);
        return x11 >= ((float) iT) && x11 < ((float) (iT + width)) && y11 >= ((float) iS) && y11 < ((float) ((iS + this.f68915v3[0].getHeight()) + L(3)));
    }

    private boolean Z(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        int scrollX = getScrollX() + (this.V2 == null ? 0 : this.f68905q4);
        int scrollX2 = getScrollX() + (this.f68902p3 == null ? getWidth() : getWidth() - this.f68905q4);
        int iT = t();
        int width = this.U4[0].getWidth() + this.Z4 + this.f68874a5;
        int scrollX3 = d0() ? (scrollX + this.N4) - getScrollX() : ((scrollX2 - iT) - this.N4) - getScrollX();
        int iU = u() - L(3);
        return x11 >= ((float) scrollX3) && x11 < ((float) (scrollX3 + width)) && y11 >= ((float) iU) && y11 < ((float) ((iU + this.f68915v3[0].getHeight()) + L(3)));
    }

    private boolean b0() {
        return this.f68891i1 == null && this.f68886f5 == null && a0();
    }

    @TargetApi(17)
    private boolean d0() {
        return getResources().getConfiguration().getLayoutDirection() == 1;
    }

    private void f0() {
        ColorStateList colorStateList = this.f68911u4;
        if (colorStateList == null) {
            setHintTextColor((this.f68904q & 16777215) | 1140850688);
        } else {
            setHintTextColor(colorStateList);
        }
    }

    private void g0() {
        ColorStateList colorStateList = this.f68910t4;
        if (colorStateList != null) {
            setTextColor(colorStateList);
            return;
        }
        int[][] iArr = {new int[]{R.attr.state_enabled}, AutoCompleteTextView.EMPTY_STATE_SET};
        int i11 = this.f68904q;
        ColorStateList colorStateList2 = new ColorStateList(iArr, new int[]{(i11 & 16777215) | (-553648128), (i11 & 16777215) | 1140850688});
        this.f68910t4 = colorStateList2;
        setTextColor(colorStateList2);
    }

    private int getBottomEllipsisWidth() {
        if (this.B) {
            return (this.L * 5) + L(4);
        }
        return 0;
    }

    private int getBottomTextLeftOffset() {
        return d0() ? getCharactersCounterWidth() : getBottomEllipsisWidth();
    }

    private int getBottomTextRightOffset() {
        return d0() ? getBottomEllipsisWidth() : getCharactersCounterWidth();
    }

    private int getButtonsCount() {
        return e0() ? 1 : 0;
    }

    private String getCharactersCounterText() {
        StringBuilder sb2;
        StringBuilder sb3;
        int iY;
        if (this.f68927z <= 0) {
            if (d0()) {
                sb3 = new StringBuilder();
                sb3.append(this.A);
                sb3.append(" / ");
                iY = y(getText());
            } else {
                sb3 = new StringBuilder();
                sb3.append(y(getText()));
                sb3.append(" / ");
                iY = this.A;
            }
            sb3.append(iY);
            return sb3.toString();
        }
        if (this.A <= 0) {
            if (d0()) {
                sb2 = new StringBuilder();
                sb2.append("+");
                sb2.append(this.f68927z);
                sb2.append(" / ");
                sb2.append(y(getText()));
            } else {
                sb2 = new StringBuilder();
                sb2.append(y(getText()));
                sb2.append(" / ");
                sb2.append(this.f68927z);
                sb2.append("+");
            }
            return sb2.toString();
        }
        if (d0()) {
            return this.A + "-" + this.f68927z + " / " + y(getText());
        }
        return y(getText()) + " / " + this.f68927z + "-" + this.A;
    }

    private int getCharactersCounterWidth() {
        if (M()) {
            return (int) this.f68922x4.measureText(getCharactersCounterText());
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator getLabelAnimator() {
        if (this.f68928z4 == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "floatingLabelFraction", 0.0f, 1.0f);
            this.f68928z4 = objectAnimatorOfFloat;
            Animator.AnimatorListener animatorListener = this.I4;
            if (animatorListener != null) {
                objectAnimatorOfFloat.addListener(animatorListener);
            }
        }
        this.f68928z4.setDuration(this.f68921x2 ? 300L : 0L);
        return this.f68928z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator getLabelFocusAnimator() {
        if (this.A4 == null) {
            this.A4 = ObjectAnimator.ofFloat(this, "focusFraction", 0.0f, 1.0f);
        }
        return this.A4;
    }

    private boolean o() {
        int width;
        int width2;
        int iMax;
        if (getWidth() == 0) {
            return false;
        }
        Bitmap[] bitmapArr = this.f68915v3;
        if (bitmapArr == null || this.U4 == null) {
            width = 0;
            width2 = 0;
        } else {
            width = this.f68895n4 ? bitmapArr[0].getWidth() + this.X4 + this.Y4 : 0;
            width2 = this.T4 ? this.U4[0].getWidth() + this.Z4 + this.f68874a5 : 0;
        }
        Bitmap bitmap = this.J4;
        int width3 = ((width + width2) + (this.N4 / 2)) - (bitmap != null ? bitmap.getWidth() : 0);
        this.f68922x4.setTextSize(this.f68887g);
        if (this.f68891i1 == null && this.f68899p0 == null) {
            iMax = this.M;
        } else {
            Layout.Alignment alignment = ((getGravity() & GravityCompat.END) == 8388613 || d0()) ? Layout.Alignment.ALIGN_OPPOSITE : (getGravity() & GravityCompat.START) == 8388611 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
            if (d0() && !z(this.f68891i1)) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            String str = this.f68891i1;
            if (str == null) {
                str = this.f68899p0;
            }
            StaticLayout staticLayout = new StaticLayout(str, this.f68922x4, ((((getWidth() - getBottomTextLeftOffset()) - getBottomTextRightOffset()) - getPaddingStart()) - getPaddingEnd()) + width3, alignment2, 1.0f, 0.0f, true);
            this.f68926y4 = staticLayout;
            iMax = Math.max(staticLayout.getLineCount(), this.P);
        }
        float f11 = iMax;
        if (this.W != f11) {
            J(f11).start();
        }
        this.W = f11;
        return true;
    }

    private boolean p() {
        if (TextUtils.isEmpty(this.M4)) {
            return false;
        }
        this.f68922x4.setTextSize(this.R4);
        this.f68922x4.setColor(this.Q4);
        if (TextUtils.isEmpty(this.M4)) {
            return true;
        }
        this.S4 = new StaticLayout(this.M4, this.f68922x4, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        return true;
    }

    private float q() {
        this.f68922x4.setTextSize(this.f68887g);
        Paint.FontMetrics fontMetrics = this.f68922x4.getFontMetrics();
        return this.f68887g + fontMetrics.ascent + fontMetrics.descent;
    }

    private int r() {
        int width = this.f68915v3[0].getWidth() + this.X4 + this.Y4;
        return this.T4 ? width + this.U4[0].getWidth() + this.Z4 + this.f68874a5 : width;
    }

    private int s() {
        int scrollY = getScrollY() + getPaddingTop();
        int iV = v();
        return scrollY + ((getLineCount() - 1) * iV) + ((iV - this.f68915v3[0].getHeight()) / 2);
    }

    private void setFloatingLabelInternal(int i11) {
        if (i11 == 1) {
            this.f68896o = true;
            this.f68898p = false;
        } else if (i11 != 2) {
            this.f68896o = false;
            this.f68898p = false;
        } else {
            this.f68896o = true;
            this.f68898p = true;
        }
        this.G4 = getHint();
    }

    private int t() {
        if (!this.T4) {
            return 0;
        }
        return this.f68874a5 + this.U4[0].getWidth() + this.Z4;
    }

    private int u() {
        int scrollY = getScrollY() + getPaddingTop();
        int iV = v();
        return scrollY + ((getLineCount() - 1) * iV) + ((iV - this.U4[0].getHeight()) / 2);
    }

    private int v() {
        return ((getHeight() - getPaddingTop()) - getPaddingBottom()) / (getLineCount() > 0 ? getLineCount() : 1);
    }

    private void w() {
        if (this.T4) {
            Typeface typeface = getTypeface();
            if (this.W4) {
                setInputType(1);
            } else {
                setInputType(BR.location);
                setTypeface(typeface);
            }
            Selection.setSelection(getText(), getText().length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        int i11;
        boolean z11 = true;
        if ((!this.f68897o4 && !this.f68925y2) || !M()) {
            this.f68914v2 = true;
            return;
        }
        Editable text = getText();
        int iY = text == null ? 0 : y(text);
        if (iY < this.f68927z || ((i11 = this.A) > 0 && iY > i11)) {
            z11 = false;
        }
        this.f68914v2 = z11;
    }

    private int y(CharSequence charSequence) {
        return charSequence.length();
    }

    private boolean z(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        char cCharAt = str.charAt(0);
        return (cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z');
    }

    public void A() {
        this.f68886f5 = null;
        postInvalidate();
    }

    public boolean a0() {
        return this.f68914v2;
    }

    public boolean c0() {
        return this.T4;
    }

    public boolean e0() {
        return this.f68895n4;
    }

    @Nullable
    public Typeface getAccentTypeface() {
        return this.f68924y1;
    }

    public int getBottomTextSize() {
        return this.f68887g;
    }

    public float getCurrentBottomLines() {
        return this.Q;
    }

    public int getDisableUnderlineStyle() {
        return this.f68888g5;
    }

    @Override // android.widget.TextView
    public CharSequence getError() {
        return this.f68891i1;
    }

    public int getErrorColor() {
        return this.f68923y;
    }

    public float getFloatingLabelFraction() {
        return this.f68900p1;
    }

    public int getFloatingLabelPadding() {
        return this.f68890i;
    }

    public CharSequence getFloatingLabelText() {
        return this.V1;
    }

    public int getFloatingLabelTextColor() {
        return this.f68885f;
    }

    public int getFloatingLabelTextSize() {
        return this.f68883e;
    }

    public float getFocusFraction() {
        return this.f68920x1;
    }

    public String getHelperText() {
        return this.f68899p0;
    }

    public int getHelperTextColor() {
        return this.f68876b1;
    }

    public int getInnerPaddingBottom() {
        return this.f68908s;
    }

    public int getInnerPaddingLeft() {
        return this.f68912v;
    }

    public int getInnerPaddingRight() {
        return this.f68917w;
    }

    public int getInnerPaddingTop() {
        return this.f68906r;
    }

    public int getMaxCharacters() {
        return this.A;
    }

    public int getMinBottomTextLines() {
        return this.P;
    }

    public int getMinCharacters() {
        return this.f68927z;
    }

    public CharSequence getPostfixText() {
        return this.M4;
    }

    public int getUnderlineColor() {
        return this.f68892i2;
    }

    @Nullable
    public List<x50.b> getValidators() {
        return this.E4;
    }

    public boolean h0() {
        List<x50.b> list = this.E4;
        if (list == null || list.isEmpty()) {
            return true;
        }
        Editable text = getText();
        boolean z11 = text.length() == 0;
        Iterator<x50.b> it = this.E4.iterator();
        boolean z12 = true;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            x50.b next = it.next();
            z12 = z12 && next.b(text, z11);
            if (!z12) {
                setError(next.a());
                break;
            }
        }
        if (z12) {
            setError(null);
        }
        postInvalidate();
        return z12;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f68897o4) {
            return;
        }
        this.f68897o4 = true;
    }

    @Override // android.widget.TextView, android.view.View
    @RequiresApi(api = 17)
    protected void onDraw(@NonNull Canvas canvas) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Bitmap bitmap;
        char c11 = 0;
        int scrollX = getScrollX() + (this.V2 == null ? 0 : this.f68905q4) + getPaddingStart();
        int scrollX2 = (getScrollX() + (this.f68902p3 == null ? getWidth() : getWidth() - this.f68905q4)) - this.N4;
        int scrollY = (getScrollY() + getHeight()) - getPaddingBottom();
        int scrollY2 = getScrollY() + getPaddingTop();
        this.f68918w4.setAlpha(255);
        Bitmap[] bitmapArr = this.V2;
        if (bitmapArr != null) {
            canvas.drawBitmap(bitmapArr[!b0() ? (char) 3 : !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0], (scrollX - this.f68905q4) - r2.getWidth(), (this.f68893k + scrollY) - r2.getHeight(), this.f68918w4);
        }
        Bitmap[] bitmapArr2 = this.f68902p3;
        if (bitmapArr2 != null) {
            canvas.drawBitmap(bitmapArr2[!b0() ? (char) 3 : !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0], (this.f68905q4 + scrollX2) - r2.getWidth(), (this.f68893k + scrollY) - r2.getHeight(), this.f68918w4);
        }
        int iR = r();
        int iT = t();
        if (hasFocus() && this.f68895n4 && !TextUtils.isEmpty(getText()) && isEnabled()) {
            this.f68918w4.setAlpha(255);
            canvas.drawBitmap(this.f68915v3[!b0() ? (char) 3 : !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0], d0() ? this.N4 + iT + scrollX : (-iR) + scrollX2, s(), this.f68918w4);
        }
        if (this.T4 && !TextUtils.isEmpty(getText()) && isEnabled()) {
            int i16 = d0() ? this.N4 + scrollX : (-iT) + scrollX2;
            if (this.W4) {
                Bitmap[] bitmapArr3 = this.V4;
                if (!b0()) {
                    c11 = 3;
                } else if (!isEnabled()) {
                    c11 = 2;
                } else if (hasFocus()) {
                    c11 = 1;
                }
                bitmap = bitmapArr3[c11];
            } else {
                Bitmap[] bitmapArr4 = this.U4;
                if (!b0()) {
                    c11 = 3;
                } else if (!isEnabled()) {
                    c11 = 2;
                } else if (hasFocus()) {
                    c11 = 1;
                }
                bitmap = bitmapArr4[c11];
            }
            canvas.drawBitmap(bitmap, i16, u(), this.f68918w4);
        }
        if (this.f68877b2) {
            i11 = -1;
        } else {
            int i17 = scrollY + this.f68893k;
            if (d0()) {
                int i18 = this.N4;
                int i19 = scrollX + i18;
                i14 = i18 + scrollX2;
                i13 = i19;
            } else {
                i13 = scrollX;
                i14 = scrollX2;
            }
            if (b0()) {
                i15 = i17;
                i11 = -1;
                if (isEnabled()) {
                    int i21 = i13;
                    if (hasFocus()) {
                        this.f68918w4.setColor(this.f68919x);
                        canvas.drawRect(i21, i15, i14, L(2) + i15, this.f68918w4);
                    } else {
                        Paint paint = this.f68918w4;
                        int i22 = this.f68892i2;
                        if (i22 == -1) {
                            i22 = this.f68904q;
                        }
                        paint.setColor(i22);
                        canvas.drawRect(i21, i15 + (L(1) / 2), i14, ((L(1) * 3) / 2) + i15, this.f68918w4);
                    }
                } else {
                    Paint paint2 = this.f68918w4;
                    int i23 = this.f68892i2;
                    if (i23 == -1) {
                        i23 = (this.f68904q & 16777215) | 1140850688;
                    }
                    paint2.setColor(i23);
                    if (this.f68888g5 == 1) {
                        float fL = L(1);
                        float f11 = 0.0f;
                        while (f11 < getWidth()) {
                            float f12 = i13 + f11;
                            float f13 = fL;
                            canvas.drawRect(f12, i15, f12 + fL, L(1) + i15, this.f68918w4);
                            f11 += f13 * 3.0f;
                            i13 = i13;
                            fL = f13;
                        }
                    } else {
                        canvas.drawRect(i13, i15 + (L(1) / 2), i14, ((L(1) * 3) / 2) + i15, this.f68918w4);
                    }
                }
            } else {
                this.f68918w4.setColor(this.f68923y);
                i15 = i17;
                i11 = -1;
                canvas.drawRect(i13, i17, i14, L(2) + i17, this.f68918w4);
            }
            scrollY = i15;
        }
        if (this.S4 != null && !TextUtils.isEmpty(this.M4)) {
            int lineCount = scrollY2 + ((getLineCount() - 1) * v());
            this.f68922x4.setColor(this.Q4);
            this.f68922x4.setTextSize(this.R4);
            canvas.save();
            if (d0()) {
                canvas.translate(scrollX, lineCount);
            } else {
                canvas.translate(scrollX2, lineCount);
            }
            this.S4.draw(canvas);
            canvas.restore();
        }
        float fQ = q();
        if (((hasFocus() && M()) || !a0()) && this.f68891i1 == null) {
            this.f68922x4.setTextSize(this.f68887g);
            this.f68922x4.setColor(a0() ? this.f68904q : this.f68923y);
            String charactersCounterText = getCharactersCounterText();
            StaticLayout staticLayoutC = C(charactersCounterText);
            if (staticLayoutC != null) {
                canvas.save();
                if (d0()) {
                    canvas.translate(this.N4 + scrollX, (this.f68893k + scrollY) - fQ);
                } else {
                    canvas.translate(scrollX2 - this.f68922x4.measureText(charactersCounterText), (this.f68893k + scrollY) - fQ);
                }
                staticLayoutC.draw(canvas);
                canvas.restore();
            }
        }
        if (this.f68926y4 != null && (this.f68891i1 != null || ((this.I || hasFocus()) && !TextUtils.isEmpty(this.f68899p0)))) {
            TextPaint textPaint = this.f68922x4;
            if (this.f68891i1 != null) {
                i12 = this.f68923y;
            } else {
                i12 = this.f68876b1;
                if (i12 == i11) {
                    i12 = (this.f68904q & 16777215) | 1140850688;
                }
            }
            textPaint.setColor(i12);
            this.f68922x4.setTextSize(this.f68887g);
            canvas.save();
            if (d0()) {
                canvas.translate((scrollX2 - this.f68926y4.getWidth()) + this.N4, (this.f68893k + scrollY) - fQ);
            } else {
                canvas.translate(getBottomTextLeftOffset() + scrollX, (this.f68893k + scrollY) - fQ);
            }
            this.f68926y4.draw(canvas);
            canvas.restore();
            if (this.J4 != null && !TextUtils.isEmpty(this.f68891i1)) {
                Bitmap bitmap2 = this.J4;
                int width = ((scrollX2 - bitmap2.getWidth()) + this.N4) - L(1);
                int iL = L(1) + scrollX;
                int height = this.f68893k + scrollY + ((this.f68926y4.getHeight() - this.J4.getHeight()) / 2);
                this.f68918w4.setFlags(1);
                if (d0()) {
                    canvas.drawBitmap(bitmap2, iL, height, this.f68918w4);
                } else {
                    canvas.drawBitmap(bitmap2, width, height, this.f68918w4);
                }
            }
        }
        if (this.f68896o && !TextUtils.isEmpty(this.V1)) {
            this.f68922x4.setTextSize(this.f68883e);
            TextPaint textPaint2 = this.f68922x4;
            ArgbEvaluator argbEvaluator = this.f68916v4;
            float f14 = this.f68920x1 * (isEnabled() ? 1.0f : 0.0f);
            int i24 = this.f68885f;
            if (i24 == i11) {
                i24 = (this.f68904q & 16777215) | 1140850688;
            }
            textPaint2.setColor(((Integer) argbEvaluator.evaluate(f14, Integer.valueOf(i24), Integer.valueOf(this.f68919x))).intValue());
            if (this.f68891i1 != null || !a0() || this.f68886f5 != null) {
                TextPaint textPaint3 = this.f68922x4;
                ArgbEvaluator argbEvaluator2 = this.f68916v4;
                float f15 = this.f68920x1 * (isEnabled() ? 1.0f : 0.0f);
                int i25 = this.f68923y;
                if (i25 == i11) {
                    i25 = (this.f68904q & 16777215) | 1140850688;
                }
                Integer numValueOf = Integer.valueOf(i25);
                int i26 = this.f68923y;
                if (i26 == i11) {
                    i26 = this.f68919x;
                }
                textPaint3.setColor(((Integer) argbEvaluator2.evaluate(f15, numValueOf, Integer.valueOf(i26))).intValue());
            }
            float fMeasureText = this.f68922x4.measureText(this.V1.toString());
            int innerPaddingLeft = ((getGravity() & 5) == 5 || d0()) ? (int) (scrollX2 - fMeasureText) : (getGravity() & 3) == 3 ? scrollX : ((int) (getInnerPaddingLeft() + ((((getWidth() - getInnerPaddingLeft()) - getInnerPaddingRight()) - fMeasureText) / 2.0f))) + scrollX;
            if (d0()) {
                innerPaddingLeft += this.N4;
            }
            int textSize = (int) (((this.H ? 1.0f : this.f68900p1) * ((this.f68906r + this.f68883e) - r4)) + this.f68906r + this.f68883e + this.f68890i + ((int) getTextSize()) + getScrollY());
            this.f68922x4.setAlpha((int) ((this.H ? 1.0f : this.f68900p1) * 255.0f * (this.f68885f != i11 ? 1.0f : Color.alpha(r11) / 255.0f)));
            this.f68922x4.setTextSize(((this.f68883e - getTextSize()) * (this.H ? 1.0f : this.f68900p1)) + getTextSize());
            canvas.drawText(this.V1.toString(), innerPaddingLeft, textSize, this.f68922x4);
        }
        if (hasFocus() && this.B && getScrollX() != 0) {
            this.f68918w4.setColor(b0() ? this.f68919x : this.f68923y);
            float f16 = scrollY + this.f68893k;
            if (d0()) {
                scrollX = scrollX2;
            }
            int i27 = d0() ? i11 : 1;
            int i28 = this.L;
            canvas.drawCircle(((i27 * i28) / 2) + scrollX, (i28 / 2) + f16, i28 / 2, this.f68918w4);
            int i29 = this.L;
            canvas.drawCircle((((i27 * i29) * 5) / 2) + scrollX, (i29 / 2) + f16, i29 / 2, this.f68918w4);
            int i31 = this.L;
            canvas.drawCircle(scrollX + (((i27 * i31) * 9) / 2), f16 + (i31 / 2), i31 / 2, this.f68918w4);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            o();
            p();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.B && getScrollX() > 0 && motionEvent.getAction() == 0 && motionEvent.getX() < L(20) && motionEvent.getY() > (getHeight() - this.f68875b) - this.f68908s && motionEvent.getY() < getHeight() - this.f68908s) {
            setSelection(0);
            return false;
        }
        if (hasFocus() && this.f68895n4 && isEnabled()) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    if (this.f68909s4) {
                        if (!TextUtils.isEmpty(getText())) {
                            setText((CharSequence) null);
                        }
                        this.f68909s4 = false;
                    }
                    if (this.f68907r4) {
                        this.f68907r4 = false;
                        return true;
                    }
                    this.f68907r4 = false;
                } else if (action == 2) {
                    if (this.f68909s4 && !Y(motionEvent)) {
                        this.f68909s4 = false;
                    }
                    if (this.f68907r4) {
                        return true;
                    }
                } else if (action == 3) {
                    this.f68907r4 = false;
                    this.f68909s4 = false;
                }
            } else if (Y(motionEvent)) {
                this.f68907r4 = true;
                this.f68909s4 = true;
                return true;
            }
        }
        if (this.T4 && isEnabled()) {
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                if (action2 == 1) {
                    if (this.f68880c5) {
                        this.W4 = !this.W4;
                        w();
                        this.f68880c5 = false;
                        postInvalidate();
                    }
                    if (this.f68878b5) {
                        this.f68878b5 = false;
                        return true;
                    }
                    this.f68878b5 = false;
                } else if (action2 != 2) {
                    if (action2 == 3) {
                        this.f68878b5 = false;
                        this.f68880c5 = false;
                    }
                }
            } else if (Z(motionEvent)) {
                this.f68878b5 = true;
                this.f68880c5 = true;
                return true;
            }
            if (this.f68880c5 && !Z(motionEvent)) {
                this.f68880c5 = false;
            }
            if (this.f68878b5) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentTypeface(Typeface typeface) {
        this.f68924y1 = typeface;
        this.f68922x4.setTypeface(typeface);
        postInvalidate();
    }

    public void setAutoValidate(boolean z11) {
        this.f68901p2 = z11;
        if (z11) {
            h0();
        }
    }

    public void setBaseColor(int i11) {
        if (this.f68904q != i11) {
            this.f68904q = i11;
        }
        W();
        postInvalidate();
    }

    public void setBottomTextSize(int i11) {
        this.f68887g = i11;
        T();
    }

    public void setCurrentBottomLines(float f11) {
        this.Q = f11;
        T();
    }

    public void setDisableUnderlineStyle(int i11) {
        this.f68888g5 = i11;
        postInvalidate();
    }

    public void setEmailList(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        setAdapter(new n50.a(getContext(), list));
    }

    @Override // android.widget.TextView
    public void setError(CharSequence charSequence) {
        this.f68891i1 = charSequence == null ? null : charSequence.toString();
        if (o()) {
            T();
            postInvalidate();
        }
    }

    public void setErrorColor(int i11) {
        this.f68923y = i11;
        postInvalidate();
    }

    public void setFloatingLabel(int i11) {
        setFloatingLabelInternal(i11);
        T();
    }

    public void setFloatingLabelAlwaysShown(boolean z11) {
        this.H = z11;
        invalidate();
    }

    public void setFloatingLabelAnimating(boolean z11) {
        this.f68921x2 = z11;
    }

    public void setFloatingLabelFraction(float f11) {
        this.f68900p1 = f11;
        invalidate();
    }

    public void setFloatingLabelPadding(int i11) {
        this.f68890i = i11;
        postInvalidate();
    }

    public void setFloatingLabelText(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getHint();
        }
        this.V1 = charSequence;
        postInvalidate();
    }

    public void setFloatingLabelTextColor(int i11) {
        this.f68885f = i11;
        postInvalidate();
    }

    public void setFloatingLabelTextSize(int i11) {
        this.f68883e = i11;
        T();
    }

    public void setFocusFraction(float f11) {
        this.f68920x1 = f11;
        invalidate();
    }

    public void setHelperText(CharSequence charSequence) {
        this.f68899p0 = charSequence == null ? null : charSequence.toString();
        if (o()) {
            T();
            postInvalidate();
        }
    }

    public void setHelperTextAlwaysShown(boolean z11) {
        this.I = z11;
        invalidate();
    }

    public void setHelperTextColor(int i11) {
        this.f68876b1 = i11;
        postInvalidate();
    }

    public void setHideUnderline(boolean z11) {
        this.f68877b2 = z11;
        T();
        postInvalidate();
    }

    public void setIconLeft(@DrawableRes int i11) {
        this.V2 = E(i11);
        T();
    }

    public void setIconRight(@DrawableRes int i11) {
        this.f68902p3 = E(i11);
        T();
    }

    public void setMaxCharacters(int i11) {
        this.A = i11;
        x();
        S();
        T();
        postInvalidate();
    }

    public void setMetHintTextColor(int i11) {
        this.f68911u4 = ColorStateList.valueOf(i11);
        f0();
    }

    public void setMetTextColor(int i11) {
        this.f68910t4 = ColorStateList.valueOf(i11);
        g0();
    }

    public void setMinBottomTextLines(int i11) {
        this.P = i11;
        S();
        T();
        postInvalidate();
    }

    public void setMinCharacters(int i11) {
        this.f68927z = i11;
        x();
        S();
        T();
        postInvalidate();
    }

    public void setNormalList(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        setAdapter(new ArrayAdapter(getContext(), j.auto_complete_normal_adapter, list));
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        if (this.C4 == null) {
            super.setOnFocusChangeListener(onFocusChangeListener);
        } else {
            this.D4 = onFocusChangeListener;
        }
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(16)
    @Deprecated
    public final void setPadding(int i11, int i12, int i13, int i14) {
        if (d0()) {
            super.setPadding(i11, i12, i13, i14);
        } else {
            super.setPaddingRelative(i11, i12, i13, i14);
        }
    }

    public void setPaddingBottom(int i11) {
        this.f68908s = i11;
        B();
    }

    public void setPaddingLeft(int i11) {
        this.f68912v = i11;
        B();
    }

    public void setPaddingRight(int i11) {
        this.f68917w = i11;
        B();
    }

    public void setPaddingTop(int i11) {
        this.f68906r = i11;
        B();
    }

    public void setPaddings(int i11, int i12, int i13, int i14) {
        this.f68906r = i12;
        this.f68908s = i14;
        this.f68912v = i11;
        this.f68917w = i13;
        B();
    }

    public void setPasswordMode(boolean z11) {
        this.T4 = z11;
        B();
        o();
        postInvalidate();
    }

    public void setPostfixText(CharSequence charSequence) {
        this.M4 = charSequence;
        V();
        B();
        o();
        p();
        postInvalidate();
    }

    public void setPrimaryColor(int i11) {
        this.f68919x = i11;
        postInvalidate();
    }

    public void setShowClearButton(boolean z11) {
        this.f68895n4 = z11;
        B();
        o();
    }

    public void setSingleLineEllipsis() {
        setSingleLineEllipsis(true);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public void setTextNormal(CharSequence charSequence) {
        setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        Selection.setSelection(getText(), charSequence.length());
    }

    public void setUnderlineColor(int i11) {
        this.f68892i2 = i11;
        postInvalidate();
    }

    public void setValidateOnFocusLost(boolean z11) {
        this.f68894m4 = z11;
    }

    public void setWarning() {
        this.f68886f5 = "warning";
        postInvalidate();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }

    public void setSingleLineEllipsis(boolean z11) {
        this.B = z11;
        S();
        T();
        postInvalidate();
    }

    public void setIconLeft(Drawable drawable) {
        this.V2 = G(drawable);
        T();
    }

    public void setIconRight(Drawable drawable) {
        this.f68902p3 = G(drawable);
        T();
    }

    public void setMetHintTextColor(ColorStateList colorStateList) {
        this.f68911u4 = colorStateList;
        f0();
    }

    public void setMetTextColor(ColorStateList colorStateList) {
        this.f68910t4 = colorStateList;
        g0();
    }

    public void setIconLeft(Bitmap bitmap) {
        this.V2 = F(bitmap);
        T();
    }

    public void setIconRight(Bitmap bitmap) {
        this.f68902p3 = F(bitmap);
        T();
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (MaterialAutoCompleteTextView.this.f68896o && MaterialAutoCompleteTextView.this.f68900p1 == 0.0f) {
                if (TextUtils.isEmpty(MaterialAutoCompleteTextView.this.G4)) {
                    MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
                    materialAutoCompleteTextView.G4 = materialAutoCompleteTextView.H4;
                }
                MaterialAutoCompleteTextView materialAutoCompleteTextView2 = MaterialAutoCompleteTextView.this;
                materialAutoCompleteTextView2.setHint(materialAutoCompleteTextView2.G4);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public void setLengthChecker(x50.a aVar) {
    }

    public void setOnEyeballVisibleChangedListener(e eVar) {
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68876b1 = -1;
        this.f68916v4 = new ArgbEvaluator();
        this.f68918w4 = new Paint(1);
        this.f68922x4 = new TextPaint(1);
        this.I4 = null;
        this.N4 = 0;
        this.O4 = 0;
        this.P4 = 0;
        this.Q4 = 0;
        this.R4 = 0;
        this.W4 = false;
        this.X4 = 0;
        this.Y4 = 0;
        this.Z4 = 0;
        this.f68874a5 = 0;
        this.f68878b5 = false;
        this.f68880c5 = false;
        this.f68882d5 = false;
        N(context, attributeSet);
    }

    @TargetApi(21)
    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68876b1 = -1;
        this.f68916v4 = new ArgbEvaluator();
        this.f68918w4 = new Paint(1);
        this.f68922x4 = new TextPaint(1);
        this.I4 = null;
        this.N4 = 0;
        this.O4 = 0;
        this.P4 = 0;
        this.Q4 = 0;
        this.R4 = 0;
        this.W4 = false;
        this.X4 = 0;
        this.Y4 = 0;
        this.Z4 = 0;
        this.f68874a5 = 0;
        this.f68878b5 = false;
        this.f68880c5 = false;
        this.f68882d5 = false;
        N(context, attributeSet);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() != 0 && !MaterialAutoCompleteTextView.this.hasFocus()) {
                Selection.setSelection(MaterialAutoCompleteTextView.this.getText(), editable.length());
            }
            MaterialAutoCompleteTextView.this.x();
            if (MaterialAutoCompleteTextView.this.f68901p2) {
                MaterialAutoCompleteTextView.this.h0();
            } else {
                MaterialAutoCompleteTextView.this.setError(null);
                MaterialAutoCompleteTextView.this.A();
            }
            MaterialAutoCompleteTextView.this.postInvalidate();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (!MaterialAutoCompleteTextView.this.f68896o || editable.length() == 0 || MaterialAutoCompleteTextView.this.f68913v1) {
                return;
            }
            MaterialAutoCompleteTextView.this.f68913v1 = true;
            MaterialAutoCompleteTextView.this.f68900p1 = 1.0f;
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            materialAutoCompleteTextView.G4 = materialAutoCompleteTextView.getHint();
            MaterialAutoCompleteTextView.this.setHint("");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
