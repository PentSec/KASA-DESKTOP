package com.tplink.hellotp.features.device.devicepicker;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.ErrorStateCheckableImageView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.TriggeredStateContainerView;
import de.hdodenhof.circleimageview.CircleImageView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DevicePickerListViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected View f15254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ErrorStateCheckableImageView f15255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextViewPlus f15256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CircleImageView f15257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextViewPlus f15258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TriggeredStateContainerView f15259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f15260g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f15261i;

    public DevicePickerListViewHolder(View view) {
        super(view);
        this.f15255b = (ErrorStateCheckableImageView) view.findViewById(i.device_checkbox);
        this.f15256c = (TextViewPlus) view.findViewById(i.device_name);
        this.f15257d = (CircleImageView) view.findViewById(i.device_image);
        this.f15258e = (TextViewPlus) view.findViewById(i.tv_device_state);
        this.f15259f = (TriggeredStateContainerView) view.findViewById(i.triggered_container_view);
        this.f15260g = (LinearLayout) view.findViewById(i.layout_device_state_on);
        this.f15261i = (TextView) view.findViewById(i.tv_detail);
        this.f15254a = view;
    }

    public CircleImageView k() {
        return this.f15257d;
    }

    public LinearLayout l() {
        return this.f15260g;
    }

    public ErrorStateCheckableImageView m() {
        return this.f15255b;
    }

    public View n() {
        return this.f15254a;
    }

    public TriggeredStateContainerView o() {
        return this.f15259f;
    }

    public TextView p() {
        return this.f15261i;
    }

    public TextViewPlus q() {
        return this.f15256c;
    }

    public TextViewPlus r() {
        return this.f15258e;
    }
}
