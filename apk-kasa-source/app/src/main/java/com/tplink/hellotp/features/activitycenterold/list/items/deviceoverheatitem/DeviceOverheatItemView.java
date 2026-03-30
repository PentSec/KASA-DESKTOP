package com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.activitycenterold.list.ActivityNoMvpItemView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import h9.b;
import u7.f;
import u7.h;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceOverheatItemView extends ActivityNoMvpItemView<com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f11912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f11913p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f11914q;

    class a extends ClickableSpan {
        a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            DeviceOverheatItemView.this.y();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(ContextCompat.getColor(DeviceOverheatItemView.this.getContext(), f.text_device_overheat_event_activity_center));
        }
    }

    public DeviceOverheatItemView(Context context) {
        super(context);
    }

    private void A() {
        this.f11914q.setTextColor(ContextCompat.getColor(getContext(), f.text_device_back_to_normal_event_activity_center));
        if (getBackToNormalMessage() != null) {
            this.f11914q.setText(getBackToNormalMessage());
        }
    }

    private void B() {
        if (((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).h()) {
            this.f11913p.setVisibility(0);
        } else {
            this.f11913p.setVisibility(8);
        }
    }

    private void E() {
        this.f11914q.setTextColor(ContextCompat.getColor(getContext(), f.text_device_overheat_event_activity_center));
        this.f11914q.setMovementMethod(LinkMovementMethod.getInstance());
        if (getOverheatMessage() != null) {
            this.f11914q.setText(getOverheatMessage());
        }
    }

    private void G() {
        if (getResources() == null) {
            return;
        }
        int paddingLeft = this.f11912o.getPaddingLeft();
        int paddingTop = this.f11912o.getPaddingTop();
        int paddingRight = this.f11912o.getPaddingRight();
        int paddingBottom = this.f11912o.getPaddingBottom();
        if (((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).h()) {
            this.f11912o.setBackgroundResource(h.nine_patch_yellow);
        } else {
            this.f11912o.setBackgroundResource(h.nine_patch_grey);
        }
        this.f11912o.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    private void K() {
        if (((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).h()) {
            E();
        } else {
            A();
        }
    }

    private SpannableStringBuilder getBackToNormalMessage() {
        return b.e(getResources().getAssets(), getResources().getString(p.activity_center_device_overheat_normal_text, ((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).a().getDeviceAlias()), ((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).a().getDeviceAlias());
    }

    private SpannableStringBuilder getOverheatMessage() {
        Resources resources = getResources();
        String string = resources.getString(p.button_learn_more);
        SpannableStringBuilder spannableStringBuilderE = b.e(getResources().getAssets(), resources.getString(p.activity_center_device_overheat_detected_text_v2, ((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).a().getDeviceAlias(), string), ((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).a().getDeviceAlias());
        w(spannableStringBuilderE, string);
        return spannableStringBuilderE;
    }

    private void setDeviceIcon(ImageView imageView) {
        if (((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).a() == null) {
            return;
        }
        DeviceContext deviceContextZ = i.u().c().z(((com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a) this.f11847k).a().getDeviceId());
        imageView.setActivated(true);
        if (deviceContextZ != null) {
            imageView.setImageDrawable(new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()).a(deviceContextZ));
        } else {
            imageView.setActivated(true);
            imageView.setImageResource(h.icon_sp);
        }
    }

    private void w(SpannableStringBuilder spannableStringBuilder, String str) {
        int iIndexOf = spannableStringBuilder.toString().indexOf(str);
        if (iIndexOf != -1) {
            spannableStringBuilder.setSpan(new a(), iIndexOf, str.length() + iIndexOf, 33);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.tp-link.com/en/support/faq/2461/")));
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11912o = findViewById(u7.i.message_background);
        this.f11913p = findViewById(u7.i.overheat_warning_icon);
        this.f11914q = (TextView) findViewById(u7.i.message_text);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView
    protected void setupIcon(ImageView imageView) {
        B();
        setDeviceIcon(imageView);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, com.tplink.hellotp.features.activitycenterold.list.items.base.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void c(com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a aVar) {
        super.c(aVar);
        K();
        G();
    }

    public DeviceOverheatItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeviceOverheatItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
