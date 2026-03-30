package com.tplink.hellotp.ui.singlechoicelistitemview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.CheckableImageView;
import u7.i;
import xn.b;

/* JADX INFO: loaded from: classes3.dex */
public class ListItemViewWithCheckBox extends LinearLayout implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Checkable f22767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private TextView f22768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private TextView f22769c;

    public ListItemViewWithCheckBox(Context context) {
        super(context);
    }

    @Nullable
    private View b() {
        View viewFindViewById = findViewById(i.checkbox);
        if (viewFindViewById == null || !(viewFindViewById instanceof Checkable)) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof Checkable) {
                    viewFindViewById = childAt;
                }
            }
        }
        return viewFindViewById;
    }

    public void a(b bVar) {
        if (TextUtils.isEmpty(bVar.getTitle())) {
            return;
        }
        setItemTitle(bVar.getTitle());
    }

    public CharSequence getItemTitle() {
        TextView textView = this.f22768b;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        Checkable checkable = this.f22767a;
        return checkable != null && checkable.isChecked();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f22767a = (Checkable) b();
        this.f22768b = (TextView) findViewById(i.item_title);
        this.f22769c = (TextView) findViewById(i.item_subtext);
    }

    public void setCheckBoxImage(int i11) {
        Checkable checkable = this.f22767a;
        if (checkable instanceof CheckableImageView) {
            ((CheckableImageView) checkable).setImageResource(i11);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        Checkable checkable = this.f22767a;
        if (checkable != null) {
            checkable.setChecked(z11);
        }
    }

    public void setItemText(String str) {
        TextView textView = this.f22769c;
        if (textView != null) {
            textView.setVisibility(0);
            this.f22769c.setText(str);
        }
    }

    public void setItemTitle(String str) {
        TextView textView = this.f22768b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        Checkable checkable = this.f22767a;
        setChecked(!(checkable != null && checkable.isChecked()));
    }

    public ListItemViewWithCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ListItemViewWithCheckBox(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
