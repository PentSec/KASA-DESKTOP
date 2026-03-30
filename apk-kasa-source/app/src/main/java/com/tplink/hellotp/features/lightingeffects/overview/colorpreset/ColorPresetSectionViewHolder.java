package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: ColorPresetSectionViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u000b\u001a\u0004\u0018\u00010\nR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionViewHolder;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerViewHolder;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "", "c", "selected", "Lpf0/j;", "b", "viewModel", "n", "Landroid/animation/Animator;", "o", "Lwn/a;", "f", "Lwn/a;", "getMultiSelector", "()Lwn/a;", "multiSelector", "Landroid/widget/ImageView;", "g", "Landroid/widget/ImageView;", "iconBorderImageView", "i", "colorView", "k", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "imageViewRenderer", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;Lwn/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPresetSectionViewHolder extends AbstractPickerViewHolder<ColorPresetItemViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final wn.a multiSelector;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ImageView iconBorderImageView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImageView colorView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ColorPresetItemViewModel viewModel;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.device.detail.light.preset.a imageViewRenderer;

    /* JADX INFO: compiled from: ColorPresetSectionViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionViewHolder$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationStart", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f18198a;

        a(ImageView imageView) {
            this.f18198a = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationStart(animation);
            this.f18198a.setAlpha(1.0f);
        }
    }

    public ColorPresetSectionViewHolder(View view, wn.a aVar) {
        super(view, aVar);
        this.multiSelector = aVar;
        this.imageViewRenderer = new com.tplink.hellotp.features.device.detail.light.preset.a();
        this.iconBorderImageView = view != null ? (ImageView) view.findViewById(i.image_icon_border) : null;
        this.colorView = view != null ? (ImageView) view.findViewById(i.color_view) : null;
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    public void b(boolean z11) {
        ColorPresetItemViewModel colorPresetItemViewModel = this.viewModel;
        if (colorPresetItemViewModel == null) {
            return;
        }
        colorPresetItemViewModel.b(z11);
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    public boolean c() {
        ColorPresetItemViewModel colorPresetItemViewModel = this.viewModel;
        return colorPresetItemViewModel != null && colorPresetItemViewModel.getIsSelected();
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void g(ColorPresetItemViewModel colorPresetItemViewModel) {
        int color;
        Integer saturation;
        Integer hue;
        Integer saturation2;
        Integer hue2;
        if (colorPresetItemViewModel != null) {
            LightState lightState = colorPresetItemViewModel.getColorPreset().getLightState();
            if (((lightState == null || (hue2 = lightState.getHue()) == null || hue2.intValue() != 0) ? false : true) && (saturation2 = lightState.getSaturation()) != null && saturation2.intValue() == 0) {
                color = j.c(DeviceRegistry.Light.KL420L5, colorPresetItemViewModel.getDeviceContext().getModel()) ? -1 : ContextCompat.getColor(this.itemView.getContext(), u7.f.preset_white_for_algorithm);
            } else {
                color = (((lightState == null || (hue = lightState.getHue()) == null || hue.intValue() != 0) ? false : true) && (saturation = lightState.getSaturation()) != null && saturation.intValue() == 100) ? ContextCompat.getColor(this.itemView.getContext(), u7.f.preset_white_for_device) : ae.a.g(colorPresetItemViewModel.getDeviceContext(), colorPresetItemViewModel.getColorPreset().getLightState());
            }
            ImageView imageView = this.colorView;
            if (imageView != null) {
                this.imageViewRenderer.b(imageView, color);
            }
        }
    }

    public final Animator o() {
        ImageView imageView = this.iconBorderImageView;
        if (imageView != null) {
            return gn.c.c(imageView).b(0.0f).i(new DecelerateInterpolator()).h(1000L).a(new a(imageView)).d();
        }
        return null;
    }
}
