package com.tplink.hellotp.features.activitycenterold.list.items.base;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import fa.b;
import java.util.Calendar;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractEventNotificationItemView<V extends c, P extends b<V>, VM extends fa.b> extends AbstractMvpFrameLayout<V, P> implements a<VM> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f11843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f11844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CheckableImageView f11845g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    protected i9.a f11846i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected VM f11847k;

    public AbstractEventNotificationItemView(Context context) {
        super(context);
    }

    private String getTimestampString() {
        if (getResources() == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f11847k.getViewModelTimeStamp() > 0 && jCurrentTimeMillis - this.f11847k.getViewModelTimeStamp() < 60000) {
            return getResources().getString(p.text_now);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.f11847k.getViewModelTimeStamp());
        return DateFormat.getTimeFormat(getContext()).format((Object) calendar.getTime());
    }

    private void k() {
        if (this.f11843e == null || getContext() == null) {
            return;
        }
        this.f11843e.setText(getTimestampString());
    }

    @CallSuper
    public void c(VM vm2) {
        this.f11847k = vm2;
        if (vm2 != null) {
            setupIcon(this.f11844f);
            k();
            if (this.f11845g != null) {
                f();
            }
        }
    }

    public void f() {
        if (this.f11847k.getIsSelectable()) {
            this.f11845g.setVisibility(0);
            if (this.f11847k.getIsSelected()) {
                setAlpha(1.0f);
            } else {
                setAlpha(0.5f);
            }
        } else {
            setAlpha(1.0f);
            this.f11845g.setVisibility(8);
        }
        this.f11845g.setChecked(this.f11847k.getIsSelected());
    }

    public VM getViewModel() {
        return this.f11847k;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11843e = (TextView) findViewById(i.message_timestamp);
        this.f11844f = (ImageView) findViewById(i.icon_view);
        this.f11845g = (CheckableImageView) findViewById(i.checkable);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.a
    public void setDelegate(i9.a aVar) {
        this.f11846i = aVar;
    }

    protected abstract void setupIcon(ImageView imageView);

    public AbstractEventNotificationItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractEventNotificationItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
