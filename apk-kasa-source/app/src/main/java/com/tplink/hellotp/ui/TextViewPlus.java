package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.util.Pair;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class TextViewPlus extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Pair<Integer, Integer> f22193a;

    public TextViewPlus(Context context) {
        super(context);
    }

    private void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.TextViewPlus);
        c(context, typedArrayObtainStyledAttributes.getString(r.TextViewPlus_customFont));
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean c(Context context, String str) {
        try {
            Typeface typefaceA = o.a(context, str);
            if (typefaceA == null) {
                return false;
            }
            setTypeface(typefaceA);
            return true;
        } catch (Exception unused) {
            qb0.a.f("TextViewPlus", "setCustomFont error...");
            return false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f22193a != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                setBackgroundResource(this.f22193a.first.intValue());
                ((AnimationDrawable) getBackground()).start();
            } else if (action == 1) {
                setBackgroundResource(this.f22193a.second.intValue());
                ((AnimationDrawable) getBackground()).start();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAnimationRes(Pair<Integer, Integer> pair) {
        this.f22193a = pair;
    }

    public TextViewPlus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    public TextViewPlus(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b(context, attributeSet);
    }
}
