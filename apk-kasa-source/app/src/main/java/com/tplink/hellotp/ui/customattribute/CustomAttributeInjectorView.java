package com.tplink.hellotp.ui.customattribute;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class CustomAttributeInjectorView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f22408a;

    public CustomAttributeInjectorView(Context context) {
        super(context);
    }

    private void b() {
        setOnHierarchyChangeListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setCustomAttributeDrawable(View view) {
        ((in.a) view).setImageDrawable(this.f22408a);
    }

    private void setupAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, r.CustomAttributeInjectorView, 0, 0);
        try {
            this.f22408a = typedArrayObtainStyledAttributes.getDrawable(r.CustomAttributeInjectorView_ca_drawable);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public CustomAttributeInjectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupAttributes(attributeSet);
        b();
    }

    public CustomAttributeInjectorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setupAttributes(attributeSet);
        b();
    }

    class a implements ViewGroup.OnHierarchyChangeListener {
        a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view2 instanceof in.a) {
                CustomAttributeInjectorView.this.setCustomAttributeDrawable(view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
        }
    }
}
