package com.tplink.hellotp.features.accountmanagement.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.google.android.material.textfield.TextInputLayout;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class UserLocationInputView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextInputLayout f11497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditText f11498b;

    public UserLocationInputView(Context context) {
        super(context);
    }

    public String getLocationName() {
        return this.f11498b.getText().toString();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f11497a = (TextInputLayout) findViewById(i.layout_location);
        this.f11498b = (EditText) findViewById(i.et_location);
    }

    public void setLocationName(String str) {
        this.f11498b.setText(str);
        this.f11498b.setEllipsize(TextUtils.TruncateAt.END);
        this.f11497a.setHint(getContext().getString(p.cloud_country));
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f11498b.setOnClickListener(onClickListener);
    }

    public UserLocationInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public UserLocationInputView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
