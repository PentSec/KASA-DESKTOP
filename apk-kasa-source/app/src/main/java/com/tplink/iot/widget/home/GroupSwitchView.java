package com.tplink.iot.widget.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class GroupSwitchView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f63339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f63340b;

    public GroupSwitchView(Context context) {
        this(context, null);
    }

    public void setOffButtonClickListener(View.OnClickListener onClickListener) {
        this.f63340b.setOnClickListener(onClickListener);
    }

    public void setOnButtonClickListener(View.OnClickListener onClickListener) {
        this.f63339a.setOnClickListener(onClickListener);
    }

    public GroupSwitchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GroupSwitchView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.home_group_item_switch_view, (ViewGroup) this, true);
        this.f63339a = (TextView) findViewById(R.id.power_button_on);
        this.f63340b = (TextView) findViewById(R.id.power_button_off);
    }
}
