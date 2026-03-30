package com.tplink.hellotp.ui.titlebar;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.util.r;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class TitleBarView extends ConstraintLayout {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f22939o = "TitleBarView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private ImageView f22945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private ImageView f22946g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f22947i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f22948k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Context context = TitleBarView.this.getContext();
                if (context instanceof Activity) {
                    ((Activity) context).onBackPressed();
                } else if (context instanceof ContextWrapper) {
                    ((Activity) ((ContextWrapper) context).getBaseContext()).onBackPressed();
                }
            } catch (ClassCastException e11) {
                r.b(TitleBarView.f22939o, r.d(e11));
            }
        }
    }

    public TitleBarView(Context context) {
        super(context);
    }

    private void A() {
        if (this.f22948k == null || TextUtils.isEmpty(this.f22944e)) {
            return;
        }
        this.f22948k.setVisibility(0);
        this.f22948k.setText(this.f22944e);
    }

    private void B() {
        ImageView imageView = this.f22945f;
        if (imageView == null) {
            return;
        }
        int i11 = this.f22941b;
        if (i11 != 0) {
            imageView.setImageResource(i11);
        }
        if (this.f22943d) {
            this.f22945f.setOnClickListener(new a());
        }
    }

    private void E() {
        if (TextUtils.isEmpty(this.f22940a)) {
            return;
        }
        this.f22947i.setText(this.f22940a);
    }

    private void setupAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, u7.r.TitleBarView, 0, 0);
        try {
            this.f22940a = typedArrayObtainStyledAttributes.getString(u7.r.TitleBarView_tbv_title);
            this.f22941b = typedArrayObtainStyledAttributes.getResourceId(u7.r.TitleBarView_tbv_nav_icon, 0);
            this.f22942c = typedArrayObtainStyledAttributes.getResourceId(u7.r.TitleBarView_tbv_nav_action_icon, 0);
            this.f22943d = typedArrayObtainStyledAttributes.getBoolean(u7.r.TitleBarView_tbv_nav_icon_enable_exit_on_click, false);
            this.f22944e = typedArrayObtainStyledAttributes.getString(u7.r.TitleBarView_tbv_nav_action_text);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void y() {
        ImageView imageView = this.f22946g;
        if (imageView == null || this.f22942c == 0) {
            return;
        }
        imageView.setVisibility(0);
        this.f22946g.setImageResource(this.f22942c);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f22947i = (TextView) findViewById(i.text_title);
        ImageView imageView = (ImageView) findViewById(i.image_nav_icon);
        this.f22945f = imageView;
        if (imageView == null) {
            this.f22945f = (ImageView) findViewById(i.image_nav_back);
        }
        this.f22946g = (ImageView) findViewById(i.image_nav_action_icon);
        this.f22948k = (TextView) findViewById(i.text_nav_action);
        E();
        B();
        y();
        A();
    }

    public void setTitleText(String str) {
        if (TextUtils.isEmpty(this.f22940a)) {
            return;
        }
        this.f22947i.setText(str);
    }

    public void settitleIconDescription(String str, String str2) {
        ImageView imageView = this.f22945f;
        if (imageView != null) {
            imageView.setImportantForAccessibility(1);
            this.f22945f.setContentDescription(str);
        }
        ImageView imageView2 = this.f22946g;
        if (imageView2 != null) {
            imageView2.setImportantForAccessibility(1);
            this.f22946g.setContentDescription(str2);
        }
    }

    public TitleBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupAttributes(attributeSet);
    }

    public TitleBarView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setupAttributes(attributeSet);
    }
}
