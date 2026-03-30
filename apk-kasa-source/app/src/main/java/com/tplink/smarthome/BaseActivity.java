package com.tplink.smarthome;

import android.view.View;
import com.tplink.hellotp.activity.TPActivity;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseActivity extends TPActivity implements View.OnClickListener {
    public abstract void handleClick(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        handleClick(view);
    }
}
