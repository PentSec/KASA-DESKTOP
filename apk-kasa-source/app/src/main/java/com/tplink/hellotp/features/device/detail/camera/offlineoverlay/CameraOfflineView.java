package com.tplink.hellotp.features.device.detail.camera.offlineoverlay;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraOfflineView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f13155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f13156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CameraSnapshotBlurImageView f13157c;

    public CameraOfflineView(@NonNull Context context) {
        super(context);
    }

    public void a(DeviceContext deviceContext) {
        this.f13155a.setText(getResources().getString(p.kc_cameralist_camera_offline, deviceContext.getDeviceAlias()));
        this.f13157c.a(deviceContext.getDeviceId());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13155a = (TextView) findViewById(i.camera_offline_text_view);
        this.f13156b = (Button) findViewById(i.learn_more_button);
        this.f13157c = (CameraSnapshotBlurImageView) findViewById(i.blur_overlay_view);
    }

    public void setLearnMoreButtonOnClickListener(View.OnClickListener onClickListener) {
        Button button = this.f13156b;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public CameraOfflineView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraOfflineView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
    }
}
