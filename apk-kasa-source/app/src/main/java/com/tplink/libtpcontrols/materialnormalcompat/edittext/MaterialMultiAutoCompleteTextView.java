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
import android.widget.MultiAutoCompleteTextView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpcontrols.g;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.k;
import com.tplink.libtpcontrols.n;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MaterialMultiAutoCompleteTextView extends AppCompatMultiAutoCompleteTextView {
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
    private int f68993a;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private int f68994a5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68995b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f68996b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f68997b2;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private boolean f68998b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68999c;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    private boolean f69000c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69001d;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    private boolean f69002d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f69003e;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    private int f69004e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f69005f;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    private String f69006f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69007g;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    private int f69008g5;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    private boolean f69009h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f69010i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private String f69011i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f69012i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f69013k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f69014m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f69015n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f69016o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f69017o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f69018p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String f69019p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f69020p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f69021p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private Bitmap[] f69022p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private int f69023p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f69024q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private int f69025q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f69026r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private boolean f69027r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f69028s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private boolean f69029s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private ColorStateList f69030t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private ColorStateList f69031u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f69032v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f69033v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f69034v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private Bitmap[] f69035v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private ArgbEvaluator f69036v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f69037w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    Paint f69038w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f69039x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private float f69040x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f69041x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    TextPaint f69042x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f69043y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private Typeface f69044y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f69045y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    StaticLayout f69046y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f69047z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    ObjectAnimator f69048z4;

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (MaterialMultiAutoCompleteTextView.this.f69016o && MaterialMultiAutoCompleteTextView.this.f69018p) {
                if (z11) {
                    MaterialMultiAutoCompleteTextView.this.getLabelFocusAnimator().start();
                } else {
                    MaterialMultiAutoCompleteTextView.this.getLabelFocusAnimator().reverse();
                }
            }
            if (MaterialMultiAutoCompleteTextView.this.f69016o) {
                if (z11) {
                    if (!MaterialMultiAutoCompleteTextView.this.f69033v1) {
                        MaterialMultiAutoCompleteTextView.this.f69033v1 = true;
                        MaterialMultiAutoCompleteTextView.this.getLabelAnimator().start();
                        MaterialMultiAutoCompleteTextView materialMultiAutoCompleteTextView = MaterialMultiAutoCompleteTextView.this;
                        materialMultiAutoCompleteTextView.G4 = materialMultiAutoCompleteTextView.getHint();
                        MaterialMultiAutoCompleteTextView.this.setHint("");
                    }
                    Log.i("material_debug", "focus != 0 fs: " + MaterialMultiAutoCompleteTextView.this.f69033v1);
                    Log.i("material_debug", "focus != 0 hint:" + ((Object) MaterialMultiAutoCompleteTextView.this.G4));
                } else {
                    if (MaterialMultiAutoCompleteTextView.this.f69033v1 && TextUtils.isEmpty(MaterialMultiAutoCompleteTextView.this.getText())) {
                        MaterialMultiAutoCompleteTextView.this.f69033v1 = false;
                        MaterialMultiAutoCompleteTextView.this.getLabelAnimator().reverse();
                    }
                    Log.i("material_debug", "focus = 0 fs: " + MaterialMultiAutoCompleteTextView.this.f69033v1);
                    Log.i("material_debug", "focus = 0 hint:" + ((Object) MaterialMultiAutoCompleteTextView.this.G4));
                }
            }
            if (MaterialMultiAutoCompleteTextView.this.f69014m4 && !z11) {
                MaterialMultiAutoCompleteTextView.this.h0();
            }
            View.OnFocusChangeListener onFocusChangeListener = MaterialMultiAutoCompleteTextView.this.D4;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view, z11);
            }
        }
    }

    public interface e {
    }

    public MaterialMultiAutoCompleteTextView(Context context) {
        super(context);
        this.f68996b1 = -1;
        this.f69036v4 = new ArgbEvaluator();
        this.f69038w4 = new Paint(1);
        this.f69042x4 = new TextPaint(1);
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
        this.f68994a5 = 0;
        this.f68998b5 = false;
        this.f69000c5 = false;
        this.f69002d5 = false;
        N(context, null);
    }

    @TargetApi(16)
    private void B() {
        int width = (e0() ? this.f69035v3[0].getWidth() : 0) + (c0() ? this.U4[0].getWidth() : 0);
        int i11 = this.X4 + this.Y4;
        if (this.T4) {
            i11 += this.Z4 + this.f68994a5;
        }
        if (d0()) {
            super.setPaddingRelative(this.f69032v + this.f68999c + 0, this.f69026r + this.f68993a, this.f69037w + this.f69001d + width + this.N4 + i11, this.f69028s + this.f68995b);
        } else {
            super.setPadding(this.f69032v + this.f68999c + 0, this.f69026r + this.f68993a, this.f69037w + this.f69001d + width + this.N4 + i11, this.f69028s + this.f68995b);
        }
    }

    private StaticLayout C(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return null;
        }
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        TextPaint textPaint = this.f69042x4;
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
        int i12 = this.f69023p4;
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
        int i12 = this.f69023p4;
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
        int i11 = this.f69024q;
        canvas.drawColor((w50.a.a(i11) ? ViewCompat.MEASURED_STATE_MASK : -1979711488) | (i11 & 16777215), PorterDuff.Mode.SRC_IN);
        bitmapArr[1] = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        new Canvas(bitmapArr[1]).drawColor(this.f69039x, PorterDuff.Mode.SRC_IN);
        bitmapArr[2] = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas2 = new Canvas(bitmapArr[2]);
        int i12 = this.f69024q;
        canvas2.drawColor((w50.a.a(i12) ? 1275068416 : 1107296256) | (16777215 & i12), PorterDuff.Mode.SRC_IN);
        bitmapArr[3] = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        new Canvas(bitmapArr[3]).drawColor(this.f69043y, PorterDuff.Mode.SRC_IN);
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
        int i11 = this.f69023p4;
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
        int i12 = this.f69023p4;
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
        return this.f69047z > 0 || this.A > 0;
    }

    private void N(Context context, AttributeSet attributeSet) {
        int i11;
        this.F4 = context;
        this.f69023p4 = getResources().getDimensionPixelSize(g.icon_max_size);
        this.f69013k = getResources().getDimensionPixelSize(g.inner_components_spacing);
        this.L = getResources().getDimensionPixelSize(g.bottom_ellipsis_height);
        this.K4 = getResources().getDimensionPixelSize(g.error_icon_width);
        this.L4 = getResources().getDimensionPixelSize(g.error_icon_height);
        this.O4 = getResources().getDimensionPixelSize(g.postfix_max_length);
        this.P4 = getResources().getDimensionPixelSize(g.postfix_min_length);
        this.X4 = L(3);
        this.Y4 = L(3);
        this.Z4 = L(3);
        this.f68994a5 = L(3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.MaterialEditText);
        this.f69030t4 = typedArrayObtainStyledAttributes.getColorStateList(n.MaterialEditText_met_textColor);
        this.f69031u4 = typedArrayObtainStyledAttributes.getColorStateList(n.MaterialEditText_met_textColorHint);
        this.f69024q = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_baseColor, ViewCompat.MEASURED_STATE_MASK);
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
            i11 = this.f69024q;
        }
        this.f69039x = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_primaryColor, i11);
        setFloatingLabelInternal(typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_floatingLabel, 0));
        this.f69043y = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_errorColor, Color.parseColor("#e7492E"));
        this.f69047z = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_minCharacters, 0);
        this.A = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_maxCharacters, 0);
        this.B = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_singleLineEllipsis, false);
        this.f69019p0 = typedArrayObtainStyledAttributes.getString(n.MaterialEditText_met_helperText);
        this.f68996b1 = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_helperTextColor, -1);
        this.P = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_minBottomTextLines, 0);
        String string = typedArrayObtainStyledAttributes.getString(n.MaterialEditText_met_accentTypeface);
        if (string != null && !isInEditMode()) {
            Typeface typefaceK = K(string);
            this.f69044y1 = typefaceK;
            this.f69042x4.setTypeface(typefaceK);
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
        this.f69010i = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_floatingLabelPadding, this.f69013k);
        this.f69003e = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_floatingLabelTextSize, getResources().getDimensionPixelSize(g.floating_label_text_size));
        this.f69005f = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_floatingLabelTextColor, -1);
        this.f69041x2 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_floatingLabelAnimating, true);
        this.f69007g = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_bottomTextSize, getResources().getDimensionPixelSize(g.bottom_text_size));
        this.f68997b2 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_hideUnderline, false);
        this.f69012i2 = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_underlineColor, -1);
        this.f69021p2 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_autoValidate, false);
        this.V2 = E(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconLeft, -1));
        this.f69022p3 = E(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconRight, -1));
        this.f69015n4 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_clearButton, true);
        this.f69025q4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.MaterialEditText_met_iconPadding, L(16));
        this.H = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_floatingLabelAlwaysShown, false);
        this.I = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_helperTextAlwaysShown, false);
        this.f69014m4 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_validateOnFocusLost, false);
        this.f69045y2 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_checkCharactersCountAtBeginning, true);
        this.M4 = typedArrayObtainStyledAttributes.getString(n.MaterialEditText_met_postfix_text);
        this.Q4 = typedArrayObtainStyledAttributes.getColor(n.MaterialEditText_met_postfix_textColor, -1);
        this.f69008g5 = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_disable_underline_style, 0);
        this.f69009h5 = typedArrayObtainStyledAttributes.getBoolean(n.MaterialEditText_met_enable_error_icon, true);
        this.R4 = (int) getTextSize();
        if (this.Q4 < 0) {
            this.Q4 = this.f69024q;
        }
        this.J4 = D(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconError, k.alert_triangle_met));
        if (!this.f69009h5) {
            this.J4 = null;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(n.MaterialEditText_met_icon_color_mode, 0);
        this.f69004e5 = i12;
        if (i12 == 0) {
            this.f69035v3 = I(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconClear, k.clear_cross_met));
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
            this.f69035v3 = E(typedArrayObtainStyledAttributes.getResourceId(n.MaterialEditText_met_iconClear, k.ic_clear));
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
            this.f68994a5 = dimensionPixelSize4;
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom});
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
        this.f69032v = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, dimensionPixelSize5);
        this.f69026r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, dimensionPixelSize5);
        this.f69037w = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, dimensionPixelSize5);
        this.f69028s = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, dimensionPixelSize5);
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
        if (this.A > 0 || this.f69047z > 0) {
            this.f69002d5 = true;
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
        boolean z11 = this.f69047z > 0 || this.A > 0 || this.B || this.f69011i1 != null || this.f69019p0 != null || this.f69006f5 != null;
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
        this.f68993a = this.f69016o ? this.f69003e + this.f69010i : this.f69010i;
        this.f69042x4.setTextSize(this.f69007g);
        Paint.FontMetrics fontMetrics = this.f69042x4.getFontMetrics();
        int i11 = ((int) ((fontMetrics.descent - fontMetrics.ascent) * this.Q)) + (this.f68997b2 ? this.f69013k : this.f69013k * 2);
        this.f68995b = i11;
        Bitmap bitmap = this.J4;
        if (bitmap != null) {
            this.f68995b = i11 + (bitmap.getHeight() / 3);
        }
        this.f68999c = this.V2 == null ? 0 : this.f69025q4;
        this.f69001d = this.f69022p3 != null ? this.f69025q4 : 0;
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
            this.f69020p1 = 1.0f;
            this.f69033v1 = true;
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
        int scrollX = getScrollX() + (this.V2 == null ? 0 : this.f69025q4);
        int scrollX2 = getScrollX() + (this.f69022p3 == null ? getWidth() : getWidth() - this.f69025q4);
        int iR = r();
        int width = this.f69035v3[0].getWidth() + this.X4 + this.Y4;
        int iT = d0() ? ((scrollX + t()) + this.N4) - getScrollX() : ((scrollX2 - iR) - this.N4) - getScrollX();
        int iS = s() - L(3);
        return x11 >= ((float) iT) && x11 < ((float) (iT + width)) && y11 >= ((float) iS) && y11 < ((float) ((iS + this.f69035v3[0].getHeight()) + L(3)));
    }

    private boolean Z(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        int scrollX = getScrollX() + (this.V2 == null ? 0 : this.f69025q4);
        int scrollX2 = getScrollX() + (this.f69022p3 == null ? getWidth() : getWidth() - this.f69025q4);
        int iT = t();
        int width = this.U4[0].getWidth() + this.Z4 + this.f68994a5;
        int scrollX3 = d0() ? (scrollX + this.N4) - getScrollX() : ((scrollX2 - iT) - this.N4) - getScrollX();
        int iU = u() - L(3);
        return x11 >= ((float) scrollX3) && x11 < ((float) (scrollX3 + width)) && y11 >= ((float) iU) && y11 < ((float) ((iU + this.f69035v3[0].getHeight()) + L(3)));
    }

    private boolean b0() {
        return this.f69011i1 == null && this.f69006f5 == null && a0();
    }

    @TargetApi(17)
    private boolean d0() {
        return getResources().getConfiguration().getLayoutDirection() == 1;
    }

    private void f0() {
        ColorStateList colorStateList = this.f69031u4;
        if (colorStateList == null) {
            setHintTextColor((this.f69024q & 16777215) | 1140850688);
        } else {
            setHintTextColor(colorStateList);
        }
    }

    private void g0() {
        ColorStateList colorStateList = this.f69030t4;
        if (colorStateList != null) {
            setTextColor(colorStateList);
            return;
        }
        int[][] iArr = {new int[]{R.attr.state_enabled}, MultiAutoCompleteTextView.EMPTY_STATE_SET};
        int i11 = this.f69024q;
        ColorStateList colorStateList2 = new ColorStateList(iArr, new int[]{(i11 & 16777215) | (-553648128), (i11 & 16777215) | 1140850688});
        this.f69030t4 = colorStateList2;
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
        int iY;
        StringBuilder sb3;
        StringBuilder sb4;
        int iY2;
        if (this.f69047z <= 0) {
            if (d0()) {
                sb4 = new StringBuilder();
                sb4.append(this.A);
                sb4.append(" / ");
                iY2 = y(getText());
            } else {
                sb4 = new StringBuilder();
                sb4.append(y(getText()));
                sb4.append(" / ");
                iY2 = this.A;
            }
            sb4.append(iY2);
            return sb4.toString();
        }
        if (this.A <= 0) {
            if (d0()) {
                sb3 = new StringBuilder();
                sb3.append("+");
                sb3.append(this.f69047z);
                sb3.append(" / ");
                sb3.append(y(getText()));
            } else {
                sb3 = new StringBuilder();
                sb3.append(y(getText()));
                sb3.append(" / ");
                sb3.append(this.f69047z);
                sb3.append("+");
            }
            return sb3.toString();
        }
        if (d0()) {
            sb2 = new StringBuilder();
            sb2.append(this.A);
            sb2.append("-");
            sb2.append(this.f69047z);
            sb2.append(" / ");
            iY = y(getText());
        } else {
            sb2 = new StringBuilder();
            sb2.append(y(getText()));
            sb2.append(" / ");
            sb2.append(this.f69047z);
            sb2.append("-");
            iY = this.A;
        }
        sb2.append(iY);
        return sb2.toString();
    }

    private int getCharactersCounterWidth() {
        if (M()) {
            return (int) this.f69042x4.measureText(getCharactersCounterText());
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator getLabelAnimator() {
        if (this.f69048z4 == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "floatingLabelFraction", 0.0f, 1.0f);
            this.f69048z4 = objectAnimatorOfFloat;
            Animator.AnimatorListener animatorListener = this.I4;
            if (animatorListener != null) {
                objectAnimatorOfFloat.addListener(animatorListener);
            }
        }
        this.f69048z4.setDuration(this.f69041x2 ? 300L : 0L);
        return this.f69048z4;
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
        Bitmap[] bitmapArr = this.f69035v3;
        if (bitmapArr == null || this.U4 == null) {
            width = 0;
            width2 = 0;
        } else {
            width = this.f69015n4 ? bitmapArr[0].getWidth() + this.X4 + this.Y4 : 0;
            width2 = this.T4 ? this.U4[0].getWidth() + this.Z4 + this.f68994a5 : 0;
        }
        Bitmap bitmap = this.J4;
        int width3 = ((width + width2) + (this.N4 / 2)) - (bitmap != null ? bitmap.getWidth() : 0);
        this.f69042x4.setTextSize(this.f69007g);
        if (this.f69011i1 == null && this.f69019p0 == null) {
            iMax = this.M;
        } else {
            Layout.Alignment alignment = ((getGravity() & 5) == 5 || d0()) ? Layout.Alignment.ALIGN_OPPOSITE : (getGravity() & 3) == 3 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
            if (d0() && !z(this.f69011i1)) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            String str = this.f69011i1;
            if (str == null) {
                str = this.f69019p0;
            }
            StaticLayout staticLayout = new StaticLayout(str, this.f69042x4, ((((getWidth() - getBottomTextLeftOffset()) - getBottomTextRightOffset()) - getPaddingStart()) - getPaddingEnd()) + width3, alignment2, 1.0f, 0.0f, true);
            this.f69046y4 = staticLayout;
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
        this.f69042x4.setTextSize(this.R4);
        this.f69042x4.setColor(this.Q4);
        if (TextUtils.isEmpty(this.M4)) {
            return true;
        }
        this.S4 = new StaticLayout(this.M4, this.f69042x4, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        return true;
    }

    private float q() {
        this.f69042x4.setTextSize(this.f69007g);
        Paint.FontMetrics fontMetrics = this.f69042x4.getFontMetrics();
        return this.f69007g + fontMetrics.ascent + fontMetrics.descent;
    }

    private int r() {
        int width = this.f69035v3[0].getWidth() + this.X4 + this.Y4;
        return this.T4 ? width + this.U4[0].getWidth() + this.Z4 + this.f68994a5 : width;
    }

    private int s() {
        int scrollY = getScrollY() + getPaddingTop();
        int iV = v();
        return scrollY + ((getLineCount() - 1) * iV) + ((iV - this.f69035v3[0].getHeight()) / 2);
    }

    private void setFloatingLabelInternal(int i11) {
        if (i11 == 1) {
            this.f69016o = true;
            this.f69018p = false;
        } else if (i11 != 2) {
            this.f69016o = false;
            this.f69018p = false;
        } else {
            this.f69016o = true;
            this.f69018p = true;
        }
        this.G4 = getHint();
    }

    private int t() {
        if (!this.T4) {
            return 0;
        }
        return this.f68994a5 + this.U4[0].getWidth() + this.Z4;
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
        if ((!this.f69017o4 && !this.f69045y2) || !M()) {
            this.f69034v2 = true;
            return;
        }
        Editable text = getText();
        int iY = text == null ? 0 : y(text);
        if (iY < this.f69047z || ((i11 = this.A) > 0 && iY > i11)) {
            z11 = false;
        }
        this.f69034v2 = z11;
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
        this.f69006f5 = null;
        postInvalidate();
    }

    public boolean a0() {
        return this.f69034v2;
    }

    public boolean c0() {
        return this.T4;
    }

    public boolean e0() {
        return this.f69015n4;
    }

    @Nullable
    public Typeface getAccentTypeface() {
        return this.f69044y1;
    }

    public int getBottomTextSize() {
        return this.f69007g;
    }

    public float getCurrentBottomLines() {
        return this.Q;
    }

    public int getDisableUnderlineStyle() {
        return this.f69008g5;
    }

    @Override // android.widget.TextView
    public CharSequence getError() {
        return this.f69011i1;
    }

    public int getErrorColor() {
        return this.f69043y;
    }

    public float getFloatingLabelFraction() {
        return this.f69020p1;
    }

    public int getFloatingLabelPadding() {
        return this.f69010i;
    }

    public CharSequence getFloatingLabelText() {
        return this.V1;
    }

    public int getFloatingLabelTextColor() {
        return this.f69005f;
    }

    public int getFloatingLabelTextSize() {
        return this.f69003e;
    }

    public float getFocusFraction() {
        return this.f69040x1;
    }

    public String getHelperText() {
        return this.f69019p0;
    }

    public int getHelperTextColor() {
        return this.f68996b1;
    }

    public int getInnerPaddingBottom() {
        return this.f69028s;
    }

    public int getInnerPaddingLeft() {
        return this.f69032v;
    }

    public int getInnerPaddingRight() {
        return this.f69037w;
    }

    public int getInnerPaddingTop() {
        return this.f69026r;
    }

    public int getMaxCharacters() {
        return this.A;
    }

    public int getMinBottomTextLines() {
        return this.P;
    }

    public int getMinCharacters() {
        return this.f69047z;
    }

    public CharSequence getPostfixText() {
        return this.M4;
    }

    public int getUnderlineColor() {
        return this.f69012i2;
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
        if (this.f69017o4) {
            return;
        }
        this.f69017o4 = true;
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
        int scrollX = getScrollX() + (this.V2 == null ? 0 : this.f69025q4) + getPaddingStart();
        int scrollX2 = (getScrollX() + (this.f69022p3 == null ? getWidth() : getWidth() - this.f69025q4)) - this.N4;
        int scrollY = (getScrollY() + getHeight()) - getPaddingBottom();
        int scrollY2 = getScrollY() + getPaddingTop();
        this.f69038w4.setAlpha(255);
        Bitmap[] bitmapArr = this.V2;
        if (bitmapArr != null) {
            canvas.drawBitmap(bitmapArr[!b0() ? (char) 3 : !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0], (scrollX - this.f69025q4) - r2.getWidth(), (this.f69013k + scrollY) - r2.getHeight(), this.f69038w4);
        }
        Bitmap[] bitmapArr2 = this.f69022p3;
        if (bitmapArr2 != null) {
            canvas.drawBitmap(bitmapArr2[!b0() ? (char) 3 : !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0], (this.f69025q4 + scrollX2) - r2.getWidth(), (this.f69013k + scrollY) - r2.getHeight(), this.f69038w4);
        }
        int iR = r();
        int iT = t();
        if (hasFocus() && this.f69015n4 && !TextUtils.isEmpty(getText()) && isEnabled()) {
            this.f69038w4.setAlpha(255);
            canvas.drawBitmap(this.f69035v3[!b0() ? (char) 3 : !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0], d0() ? this.N4 + iT + scrollX : (-iR) + scrollX2, s(), this.f69038w4);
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
            canvas.drawBitmap(bitmap, i16, u(), this.f69038w4);
        }
        if (this.f68997b2) {
            i11 = -1;
        } else {
            int i17 = scrollY + this.f69013k;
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
                        this.f69038w4.setColor(this.f69039x);
                        canvas.drawRect(i21, i15, i14, L(2) + i15, this.f69038w4);
                    } else {
                        Paint paint = this.f69038w4;
                        int i22 = this.f69012i2;
                        if (i22 == -1) {
                            i22 = this.f69024q;
                        }
                        paint.setColor(i22);
                        canvas.drawRect(i21, i15 + (L(1) / 2), i14, ((L(1) * 3) / 2) + i15, this.f69038w4);
                    }
                } else {
                    Paint paint2 = this.f69038w4;
                    int i23 = this.f69012i2;
                    if (i23 == -1) {
                        i23 = (this.f69024q & 16777215) | 1140850688;
                    }
                    paint2.setColor(i23);
                    if (this.f69008g5 == 1) {
                        float fL = L(1);
                        float f11 = 0.0f;
                        while (f11 < getWidth()) {
                            float f12 = i13 + f11;
                            float f13 = fL;
                            canvas.drawRect(f12, i15, f12 + fL, L(1) + i15, this.f69038w4);
                            f11 += f13 * 3.0f;
                            i13 = i13;
                            fL = f13;
                        }
                    } else {
                        canvas.drawRect(i13, i15 + (L(1) / 2), i14, ((L(1) * 3) / 2) + i15, this.f69038w4);
                    }
                }
            } else {
                this.f69038w4.setColor(this.f69043y);
                i15 = i17;
                i11 = -1;
                canvas.drawRect(i13, i17, i14, L(2) + i17, this.f69038w4);
            }
            scrollY = i15;
        }
        if (this.S4 != null && !TextUtils.isEmpty(this.M4)) {
            int lineCount = scrollY2 + ((getLineCount() - 1) * v());
            this.f69042x4.setColor(this.Q4);
            this.f69042x4.setTextSize(this.R4);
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
        if (((hasFocus() && M()) || !a0()) && this.f69011i1 == null) {
            this.f69042x4.setTextSize(this.f69007g);
            this.f69042x4.setColor(a0() ? this.f69024q : this.f69043y);
            String charactersCounterText = getCharactersCounterText();
            StaticLayout staticLayoutC = C(charactersCounterText);
            if (staticLayoutC != null) {
                canvas.save();
                if (d0()) {
                    canvas.translate(this.N4 + scrollX, (this.f69013k + scrollY) - fQ);
                } else {
                    canvas.translate(scrollX2 - this.f69042x4.measureText(charactersCounterText), (this.f69013k + scrollY) - fQ);
                }
                staticLayoutC.draw(canvas);
                canvas.restore();
            }
        }
        if (this.f69046y4 != null && (this.f69011i1 != null || ((this.I || hasFocus()) && !TextUtils.isEmpty(this.f69019p0)))) {
            TextPaint textPaint = this.f69042x4;
            if (this.f69011i1 != null) {
                i12 = this.f69043y;
            } else {
                i12 = this.f68996b1;
                if (i12 == i11) {
                    i12 = (this.f69024q & 16777215) | 1140850688;
                }
            }
            textPaint.setColor(i12);
            this.f69042x4.setTextSize(this.f69007g);
            canvas.save();
            if (d0()) {
                canvas.translate((scrollX2 - this.f69046y4.getWidth()) + this.N4, (this.f69013k + scrollY) - fQ);
            } else {
                canvas.translate(getBottomTextLeftOffset() + scrollX, (this.f69013k + scrollY) - fQ);
            }
            this.f69046y4.draw(canvas);
            canvas.restore();
            if (this.J4 != null && !TextUtils.isEmpty(this.f69011i1)) {
                Bitmap bitmap2 = this.J4;
                int width = ((scrollX2 - bitmap2.getWidth()) + this.N4) - L(1);
                int iL = L(1) + scrollX;
                int height = this.f69013k + scrollY + ((this.f69046y4.getHeight() - this.J4.getHeight()) / 2);
                this.f69038w4.setFlags(1);
                if (d0()) {
                    canvas.drawBitmap(bitmap2, iL, height, this.f69038w4);
                } else {
                    canvas.drawBitmap(bitmap2, width, height, this.f69038w4);
                }
            }
        }
        if (this.f69016o && !TextUtils.isEmpty(this.V1)) {
            this.f69042x4.setTextSize(this.f69003e);
            TextPaint textPaint2 = this.f69042x4;
            ArgbEvaluator argbEvaluator = this.f69036v4;
            float f14 = this.f69040x1 * (isEnabled() ? 1.0f : 0.0f);
            int i24 = this.f69005f;
            if (i24 == i11) {
                i24 = (this.f69024q & 16777215) | 1140850688;
            }
            textPaint2.setColor(((Integer) argbEvaluator.evaluate(f14, Integer.valueOf(i24), Integer.valueOf(this.f69039x))).intValue());
            if (this.f69011i1 != null || !a0() || this.f69006f5 != null) {
                TextPaint textPaint3 = this.f69042x4;
                ArgbEvaluator argbEvaluator2 = this.f69036v4;
                float f15 = this.f69040x1 * (isEnabled() ? 1.0f : 0.0f);
                int i25 = this.f69043y;
                if (i25 == i11) {
                    i25 = (this.f69024q & 16777215) | 1140850688;
                }
                Integer numValueOf = Integer.valueOf(i25);
                int i26 = this.f69043y;
                if (i26 == i11) {
                    i26 = this.f69039x;
                }
                textPaint3.setColor(((Integer) argbEvaluator2.evaluate(f15, numValueOf, Integer.valueOf(i26))).intValue());
            }
            float fMeasureText = this.f69042x4.measureText(this.V1.toString());
            int innerPaddingLeft = ((getGravity() & 5) == 5 || d0()) ? (int) (scrollX2 - fMeasureText) : (getGravity() & 3) == 3 ? scrollX : ((int) (getInnerPaddingLeft() + ((((getWidth() - getInnerPaddingLeft()) - getInnerPaddingRight()) - fMeasureText) / 2.0f))) + scrollX;
            if (d0()) {
                innerPaddingLeft += this.N4;
            }
            int textSize = (int) (((this.H ? 1.0f : this.f69020p1) * ((this.f69026r + this.f69003e) - r4)) + this.f69026r + this.f69003e + this.f69010i + ((int) getTextSize()) + getScrollY());
            this.f69042x4.setAlpha((int) ((this.H ? 1.0f : this.f69020p1) * 255.0f * (this.f69005f != i11 ? 1.0f : Color.alpha(r11) / 255.0f)));
            this.f69042x4.setTextSize(((this.f69003e - getTextSize()) * (this.H ? 1.0f : this.f69020p1)) + getTextSize());
            canvas.drawText(this.V1.toString(), innerPaddingLeft, textSize, this.f69042x4);
        }
        if (hasFocus() && this.B && getScrollX() != 0) {
            this.f69038w4.setColor(b0() ? this.f69039x : this.f69043y);
            float f16 = scrollY + this.f69013k;
            if (d0()) {
                scrollX = scrollX2;
            }
            int i27 = d0() ? i11 : 1;
            int i28 = this.L;
            canvas.drawCircle(((i27 * i28) / 2) + scrollX, (i28 / 2) + f16, i28 / 2, this.f69038w4);
            int i29 = this.L;
            canvas.drawCircle((((i27 * i29) * 5) / 2) + scrollX, (i29 / 2) + f16, i29 / 2, this.f69038w4);
            int i31 = this.L;
            canvas.drawCircle(scrollX + (((i27 * i31) * 9) / 2), f16 + (i31 / 2), i31 / 2, this.f69038w4);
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
        if (this.B && getScrollX() > 0 && motionEvent.getAction() == 0 && motionEvent.getX() < L(20) && motionEvent.getY() > (getHeight() - this.f68995b) - this.f69028s && motionEvent.getY() < getHeight() - this.f69028s) {
            setSelection(0);
            return false;
        }
        if (hasFocus() && this.f69015n4 && isEnabled()) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    if (this.f69029s4) {
                        if (!TextUtils.isEmpty(getText())) {
                            setText((CharSequence) null);
                        }
                        this.f69029s4 = false;
                    }
                    if (this.f69027r4) {
                        this.f69027r4 = false;
                        return true;
                    }
                    this.f69027r4 = false;
                } else if (action == 2) {
                    if (this.f69029s4 && !Y(motionEvent)) {
                        this.f69029s4 = false;
                    }
                    if (this.f69027r4) {
                        return true;
                    }
                } else if (action == 3) {
                    this.f69027r4 = false;
                    this.f69029s4 = false;
                }
            } else if (Y(motionEvent)) {
                this.f69027r4 = true;
                this.f69029s4 = true;
                return true;
            }
        }
        if (this.T4 && isEnabled()) {
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                if (action2 == 1) {
                    if (this.f69000c5) {
                        this.W4 = !this.W4;
                        w();
                        this.f69000c5 = false;
                        postInvalidate();
                    }
                    if (this.f68998b5) {
                        this.f68998b5 = false;
                        return true;
                    }
                    this.f68998b5 = false;
                } else if (action2 != 2) {
                    if (action2 == 3) {
                        this.f68998b5 = false;
                        this.f69000c5 = false;
                    }
                }
            } else if (Z(motionEvent)) {
                this.f68998b5 = true;
                this.f69000c5 = true;
                return true;
            }
            if (this.f69000c5 && !Z(motionEvent)) {
                this.f69000c5 = false;
            }
            if (this.f68998b5) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentTypeface(Typeface typeface) {
        this.f69044y1 = typeface;
        this.f69042x4.setTypeface(typeface);
        postInvalidate();
    }

    public void setAutoValidate(boolean z11) {
        this.f69021p2 = z11;
        if (z11) {
            h0();
        }
    }

    public void setBaseColor(int i11) {
        if (this.f69024q != i11) {
            this.f69024q = i11;
        }
        W();
        postInvalidate();
    }

    public void setBottomTextSize(int i11) {
        this.f69007g = i11;
        T();
    }

    public void setCurrentBottomLines(float f11) {
        this.Q = f11;
        T();
    }

    public void setDisableUnderlineStyle(int i11) {
        this.f69008g5 = i11;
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
        this.f69011i1 = charSequence == null ? null : charSequence.toString();
        if (o()) {
            T();
            postInvalidate();
        }
    }

    public void setErrorColor(int i11) {
        this.f69043y = i11;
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
        this.f69041x2 = z11;
    }

    public void setFloatingLabelFraction(float f11) {
        this.f69020p1 = f11;
        invalidate();
    }

    public void setFloatingLabelPadding(int i11) {
        this.f69010i = i11;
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
        this.f69005f = i11;
        postInvalidate();
    }

    public void setFloatingLabelTextSize(int i11) {
        this.f69003e = i11;
        T();
    }

    public void setFocusFraction(float f11) {
        this.f69040x1 = f11;
        invalidate();
    }

    public void setHelperText(CharSequence charSequence) {
        this.f69019p0 = charSequence == null ? null : charSequence.toString();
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
        this.f68996b1 = i11;
        postInvalidate();
    }

    public void setHideUnderline(boolean z11) {
        this.f68997b2 = z11;
        T();
        postInvalidate();
    }

    public void setIconLeft(@DrawableRes int i11) {
        this.V2 = E(i11);
        T();
    }

    public void setIconRight(@DrawableRes int i11) {
        this.f69022p3 = E(i11);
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
        this.f69031u4 = ColorStateList.valueOf(i11);
        f0();
    }

    public void setMetTextColor(int i11) {
        this.f69030t4 = ColorStateList.valueOf(i11);
        g0();
    }

    public void setMinBottomTextLines(int i11) {
        this.P = i11;
        S();
        T();
        postInvalidate();
    }

    public void setMinCharacters(int i11) {
        this.f69047z = i11;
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
        this.f69028s = i11;
        B();
    }

    public void setPaddingLeft(int i11) {
        this.f69032v = i11;
        B();
    }

    public void setPaddingRight(int i11) {
        this.f69037w = i11;
        B();
    }

    public void setPaddingTop(int i11) {
        this.f69026r = i11;
        B();
    }

    public void setPaddings(int i11, int i12, int i13, int i14) {
        this.f69026r = i12;
        this.f69028s = i14;
        this.f69032v = i11;
        this.f69037w = i13;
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
        this.f69039x = i11;
        postInvalidate();
    }

    public void setShowClearButton(boolean z11) {
        this.f69015n4 = z11;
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
        this.f69012i2 = i11;
        postInvalidate();
    }

    public void setValidateOnFocusLost(boolean z11) {
        this.f69014m4 = z11;
    }

    public void setWarning() {
        this.f69006f5 = "warning";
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
        this.f69022p3 = G(drawable);
        T();
    }

    public void setMetHintTextColor(ColorStateList colorStateList) {
        this.f69031u4 = colorStateList;
        f0();
    }

    public void setMetTextColor(ColorStateList colorStateList) {
        this.f69030t4 = colorStateList;
        g0();
    }

    public void setIconLeft(Bitmap bitmap) {
        this.V2 = F(bitmap);
        T();
    }

    public void setIconRight(Bitmap bitmap) {
        this.f69022p3 = F(bitmap);
        T();
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (MaterialMultiAutoCompleteTextView.this.f69016o && MaterialMultiAutoCompleteTextView.this.f69020p1 == 0.0f) {
                if (TextUtils.isEmpty(MaterialMultiAutoCompleteTextView.this.G4)) {
                    MaterialMultiAutoCompleteTextView materialMultiAutoCompleteTextView = MaterialMultiAutoCompleteTextView.this;
                    materialMultiAutoCompleteTextView.G4 = materialMultiAutoCompleteTextView.H4;
                }
                MaterialMultiAutoCompleteTextView materialMultiAutoCompleteTextView2 = MaterialMultiAutoCompleteTextView.this;
                materialMultiAutoCompleteTextView2.setHint(materialMultiAutoCompleteTextView2.G4);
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

    public MaterialMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68996b1 = -1;
        this.f69036v4 = new ArgbEvaluator();
        this.f69038w4 = new Paint(1);
        this.f69042x4 = new TextPaint(1);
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
        this.f68994a5 = 0;
        this.f68998b5 = false;
        this.f69000c5 = false;
        this.f69002d5 = false;
        N(context, attributeSet);
    }

    @TargetApi(21)
    public MaterialMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68996b1 = -1;
        this.f69036v4 = new ArgbEvaluator();
        this.f69038w4 = new Paint(1);
        this.f69042x4 = new TextPaint(1);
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
        this.f68994a5 = 0;
        this.f68998b5 = false;
        this.f69000c5 = false;
        this.f69002d5 = false;
        N(context, attributeSet);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() != 0 && !MaterialMultiAutoCompleteTextView.this.hasFocus()) {
                Selection.setSelection(MaterialMultiAutoCompleteTextView.this.getText(), editable.length());
            }
            MaterialMultiAutoCompleteTextView.this.x();
            if (MaterialMultiAutoCompleteTextView.this.f69021p2) {
                MaterialMultiAutoCompleteTextView.this.h0();
            } else {
                MaterialMultiAutoCompleteTextView.this.setError(null);
                MaterialMultiAutoCompleteTextView.this.A();
            }
            MaterialMultiAutoCompleteTextView.this.postInvalidate();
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
            if (!MaterialMultiAutoCompleteTextView.this.f69016o || editable.length() == 0 || MaterialMultiAutoCompleteTextView.this.f69033v1) {
                return;
            }
            MaterialMultiAutoCompleteTextView.this.f69033v1 = true;
            MaterialMultiAutoCompleteTextView.this.f69020p1 = 1.0f;
            MaterialMultiAutoCompleteTextView materialMultiAutoCompleteTextView = MaterialMultiAutoCompleteTextView.this;
            materialMultiAutoCompleteTextView.G4 = materialMultiAutoCompleteTextView.getHint();
            MaterialMultiAutoCompleteTextView.this.setHint("");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
