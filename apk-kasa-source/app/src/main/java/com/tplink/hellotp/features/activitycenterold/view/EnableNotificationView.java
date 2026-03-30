package com.tplink.hellotp.features.activitycenterold.view;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.features.onboarding.presetupvalidation.d;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class EnableNotificationView extends LinearLayout {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EnableNotificationView.this.d()) {
                EnableNotificationView.this.c();
            }
        }
    }

    public EnableNotificationView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (getContext() == null) {
            return;
        }
        Context context = getContext();
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            context.startActivity(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        if (!(getContext() instanceof AppCompatActivity)) {
            return false;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) getContext();
        return d.g(getContext(), appCompatActivity.getSupportFragmentManager(), getResources().getString(p.enable_notification_login_require_text));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        findViewById(i.enable_notification_button).setOnClickListener(new a());
    }

    public EnableNotificationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EnableNotificationView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
