package com.tplink.hellotp.ui;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.util.r;

/* JADX INFO: loaded from: classes3.dex */
public class ToolbarPlus extends Toolbar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f22214d = "ToolbarPlus";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22217c;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Context context = ToolbarPlus.this.getContext();
                if (context instanceof ContextWrapper) {
                    ((Activity) ((ContextWrapper) context).getBaseContext()).onBackPressed();
                } else if (context instanceof Activity) {
                    ((Activity) context).onBackPressed();
                }
            } catch (ClassCastException e11) {
                r.b(ToolbarPlus.f22214d, Log.getStackTraceString(e11));
            }
        }
    }

    public ToolbarPlus(Context context) {
        super(context);
        b();
    }

    private void b() {
        if (!TextUtils.isEmpty(this.f22215a)) {
            setTitle(this.f22215a);
        }
        int i11 = this.f22216b;
        if (i11 > 0) {
            setNavigationIcon(i11);
        }
        if (this.f22216b <= 0 || !this.f22217c) {
            return;
        }
        setNavigationOnClickListener(new a());
    }

    private void setupAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, u7.r.ToolbarPlus, 0, 0);
        try {
            this.f22215a = typedArrayObtainStyledAttributes.getString(u7.r.ToolbarPlus_tbp_title);
            this.f22216b = typedArrayObtainStyledAttributes.getResourceId(u7.r.ToolbarPlus_tbp_nav_icon, 0);
            this.f22217c = typedArrayObtainStyledAttributes.getBoolean(u7.r.ToolbarPlus_tbp_nav_icon_enable_exit_on_click, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public ToolbarPlus(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setupAttributes(attributeSet);
        b();
    }

    public ToolbarPlus(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setupAttributes(attributeSet);
        b();
    }
}
