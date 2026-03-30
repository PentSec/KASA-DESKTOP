package io.techery.properratingbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ProperRatingBar extends LinearLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f79567w = c.prb_default_symbolic_string;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f79568x = io.techery.properratingbar.a.prb_symbolic_tick_default_text_size;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f79569y = io.techery.properratingbar.a.prb_drawable_tick_default_spacing;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f79573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79576g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f79577i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f79578k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f79579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f79580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f79581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f79582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f79583s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f79584v;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79585a;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f79585a);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f79585a = parcel.readInt();
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ProperRatingBar.this.f79571b = ((Integer) view.getTag(b.prb_child_tag_id)).intValue();
            ProperRatingBar properRatingBar = ProperRatingBar.this;
            properRatingBar.f79582r = properRatingBar.f79571b + 1;
            ProperRatingBar.this.n();
            if (ProperRatingBar.this.f79583s != null) {
                ProperRatingBar.this.f79583s.a(ProperRatingBar.this);
            }
        }
    }

    public ProperRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f79581q = false;
        this.f79583s = null;
        this.f79584v = new a();
        k(context, attributeSet);
    }

    private void f(Context context, int i11) {
        if (this.f79581q) {
            i(context, i11);
        } else {
            h(context, i11);
        }
    }

    private void g(Context context) {
        removeAllViews();
        for (int i11 = 0; i11 < this.f79570a; i11++) {
            f(context, i11);
        }
        n();
    }

    private void h(Context context, int i11) {
        ImageView imageView = new ImageView(context);
        int i12 = this.f79580p;
        imageView.setPadding(i12, i12, i12, i12);
        if (this.f79572c) {
            imageView.setTag(b.prb_child_tag_id, Integer.valueOf(i11));
            imageView.setOnClickListener(this.f79584v);
        }
        addView(imageView);
    }

    private void i(Context context, int i11) {
        TextView textView = new TextView(context);
        textView.setText(this.f79573d);
        textView.setTextSize(0, this.f79574e);
        int i12 = this.f79575f;
        if (i12 != 0) {
            textView.setTypeface(Typeface.DEFAULT, i12);
        }
        if (this.f79572c) {
            textView.setTag(b.prb_child_tag_id, Integer.valueOf(i11));
            textView.setOnClickListener(this.f79584v);
        }
        addView(textView);
    }

    private void j() {
        int i11 = this.f79582r;
        int i12 = this.f79570a;
        if (i11 > i12) {
            this.f79582r = i12;
        }
        this.f79571b = this.f79582r - 1;
        if (this.f79578k == null || this.f79579o == null) {
            this.f79581q = true;
        }
        g(getContext());
    }

    private void k(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.ProperRatingBar);
        this.f79570a = typedArrayObtainStyledAttributes.getInt(d.ProperRatingBar_prb_totalTicks, 5);
        this.f79582r = typedArrayObtainStyledAttributes.getInt(d.ProperRatingBar_prb_defaultRating, 3);
        this.f79572c = typedArrayObtainStyledAttributes.getBoolean(d.ProperRatingBar_prb_clickable, false);
        String string = typedArrayObtainStyledAttributes.getString(d.ProperRatingBar_prb_symbolicTick);
        this.f79573d = string;
        if (string == null) {
            this.f79573d = context.getString(f79567w);
        }
        this.f79574e = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.ProperRatingBar_android_textSize, context.getResources().getDimensionPixelOffset(f79568x));
        this.f79575f = typedArrayObtainStyledAttributes.getInt(d.ProperRatingBar_android_textStyle, 0);
        this.f79576g = typedArrayObtainStyledAttributes.getColor(d.ProperRatingBar_prb_symbolicTickNormalColor, ViewCompat.MEASURED_STATE_MASK);
        this.f79577i = typedArrayObtainStyledAttributes.getColor(d.ProperRatingBar_prb_symbolicTickSelectedColor, -7829368);
        this.f79578k = typedArrayObtainStyledAttributes.getDrawable(d.ProperRatingBar_prb_tickNormalDrawable);
        this.f79579o = typedArrayObtainStyledAttributes.getDrawable(d.ProperRatingBar_prb_tickSelectedDrawable);
        this.f79580p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.ProperRatingBar_prb_tickSpacing, context.getResources().getDimensionPixelOffset(f79569y));
        j();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void l(ImageView imageView, boolean z11) {
        if (z11) {
            imageView.setImageDrawable(this.f79579o);
        } else {
            imageView.setImageDrawable(this.f79578k);
        }
    }

    private void m(TextView textView, boolean z11) {
        if (z11) {
            textView.setTextColor(this.f79577i);
        } else {
            textView.setTextColor(this.f79576g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        int i11 = 0;
        while (i11 < this.f79570a) {
            if (this.f79581q) {
                m((TextView) getChildAt(i11), i11 <= this.f79571b);
            } else {
                l((ImageView) getChildAt(i11), i11 <= this.f79571b);
            }
            i11++;
        }
    }

    @Nullable
    public e getListener() {
        return this.f79583s;
    }

    public int getRating() {
        return this.f79582r;
    }

    public String getSymbolicTick() {
        return this.f79573d;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRating(savedState.f79585a);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f79585a = this.f79582r;
        return savedState;
    }

    public void setListener(e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("listener cannot be null!");
        }
        this.f79583s = eVar;
        this.f79572c = true;
    }

    public void setRating(int i11) {
        int i12 = this.f79570a;
        if (i11 > i12) {
            i11 = i12;
        }
        this.f79582r = i11;
        this.f79571b = i11 - 1;
        n();
    }

    public void setSymbolicTick(String str) {
        this.f79573d = str;
        j();
    }
}
