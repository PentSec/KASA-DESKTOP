package com.tplink.hellotp.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class SettingRowView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f22166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f22167b;

    public SettingRowView(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f22166a = (TextView) findViewById(u7.i.rowLabel);
        this.f22167b = (TextView) findViewById(u7.i.rowSubtext);
    }

    public void setRowLabel(String str) {
        this.f22166a.setText(str);
    }

    public void setRowSubText(String str) {
        this.f22167b.setVisibility(TextUtils.isEmpty(str) ^ true ? 0 : 4);
        this.f22167b.setText(str);
    }

    public SettingRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SettingRowView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
