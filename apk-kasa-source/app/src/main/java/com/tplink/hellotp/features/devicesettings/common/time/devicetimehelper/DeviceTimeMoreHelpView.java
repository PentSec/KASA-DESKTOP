package com.tplink.hellotp.features.devicesettings.common.time.devicetimehelper;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTimeMoreHelpView extends TextViewPlus {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceTimeMoreHelpView.this.getContext() != null) {
                Context context = DeviceTimeMoreHelpView.this.getContext();
                context.startActivity(new Intent(context, (Class<?>) DeviceTimeHelperActivity.class));
            }
        }
    }

    public DeviceTimeMoreHelpView(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setOnClickListener(new a());
    }

    public DeviceTimeMoreHelpView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeviceTimeMoreHelpView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
