package com.tplink.hellotp.features.activitycenterold.list.items.camerabatteryitem;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.activitycenterold.list.ActivityNoMvpItemView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import h9.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: CameraBatteryItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012B\u001d\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0011\u0010\u0015B%\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0011\u0010\u0018J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0014J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/items/camerabatteryitem/CameraBatteryItemView;", "Lcom/tplink/hellotp/features/activitycenterold/list/ActivityNoMvpItemView;", "Lcom/tplink/hellotp/features/activitycenterold/list/items/camerabatteryitem/a;", "viewModel", "Lpf0/j;", "setupMessage", "onFinishInflate", "w", "Landroid/widget/ImageView;", "iconView", "setupIcon", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "messageTextView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraBatteryItemView extends ActivityNoMvpItemView<CameraBatteryItemViewModel> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TextView messageTextView;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f11849p = new LinkedHashMap();

    public CameraBatteryItemView(Context context) {
        super(context);
    }

    private final void setupMessage(CameraBatteryItemViewModel cameraBatteryItemViewModel) {
        String string = getResources().getString(p.low_battery_activity_text, cameraBatteryItemViewModel.getDeviceContext().getDeviceAlias(), String.valueOf(cameraBatteryItemViewModel.getBatteryLevel()));
        j.g(string, "resources.getString(R.st….batteryLevel.toString())");
        SpannableStringBuilder spannableStringBuilderE = b.e(getResources().getAssets(), string, cameraBatteryItemViewModel.getDeviceContext().getDeviceAlias());
        TextView textView = this.messageTextView;
        if (textView == null) {
            j.y("messageTextView");
            textView = null;
        }
        textView.setText(spannableStringBuilderE);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        TextViewPlus message_text = (TextViewPlus) p(i.message_text);
        j.g(message_text, "message_text");
        this.messageTextView = message_text;
    }

    public View p(int i11) {
        Map<Integer, View> map = this.f11849p;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView
    protected void setupIcon(ImageView imageView) {
        DeviceContext deviceContextZ = x7.i.u().c().z(((CameraBatteryItemViewModel) this.f11847k).getDeviceContext().getDeviceId());
        if (imageView != null) {
            imageView.setActivated(true);
        }
        if (deviceContextZ != null) {
            DeviceImageResolver deviceImageResolver = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext());
            if (imageView != null) {
                imageView.setImageDrawable(deviceImageResolver.a(deviceContextZ));
                return;
            }
            return;
        }
        if (imageView != null) {
            imageView.setActivated(true);
        }
        if (imageView != null) {
            imageView.setImageResource(h.icon_battery_camera);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, com.tplink.hellotp.features.activitycenterold.list.items.base.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(CameraBatteryItemViewModel cameraBatteryItemViewModel) {
        super.c(cameraBatteryItemViewModel);
        if (cameraBatteryItemViewModel != null) {
            setupMessage(cameraBatteryItemViewModel);
        }
    }

    public CameraBatteryItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraBatteryItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
