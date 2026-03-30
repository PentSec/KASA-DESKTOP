package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.util.h;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import org.simpleframework.xml.strategy.Name;
import u7.f;
import u7.i;

/* JADX INFO: compiled from: ColorPaintingSelectorViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0003J\b\u0010\f\u001a\u00020\u0004H\u0003J\u0016\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;", "item", "", Name.LENGTH, "Lpf0/j;", "o", "n", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "l", "m", "k", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "contentImageView", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingSelectorViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ImageView contentImageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPaintingSelectorViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        this.contentImageView = (ImageView) itemView.findViewById(i.image_content);
    }

    @ColorInt
    private final int l(LightState lightState) {
        Integer hue = lightState.getHue();
        j.g(hue, "lightState.hue");
        int iIntValue = hue.intValue();
        Integer saturation = lightState.getSaturation();
        j.g(saturation, "lightState.saturation");
        return h.a(iIntValue, saturation.intValue(), 100);
    }

    @ColorInt
    private final int m() {
        return ContextCompat.getColor(this.itemView.getContext(), f.color_painting_off_paint_tool_background);
    }

    private final void n(ColorPaintingSegment colorPaintingSegment) {
        int iM = colorPaintingSegment.f() ? m() : l(colorPaintingSegment.getLightState());
        ImageView imageView = this.contentImageView;
        if (imageView != null) {
            ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(iM));
        }
        ImageView imageView2 = this.contentImageView;
        if (imageView2 == null) {
            return;
        }
        imageView2.setAlpha(colorPaintingSegment.getEnabled() ? 1.0f : 0.2f);
    }

    private final void o(ColorPaintingSegment colorPaintingSegment, int i11) {
        int index = colorPaintingSegment.getIndex();
        if (index == 0) {
            ImageView imageView = this.contentImageView;
            if (imageView != null) {
                imageView.setImageResource(u7.h.shape_color_painting_segment_start);
                return;
            }
            return;
        }
        if (index == i11 - 1) {
            ImageView imageView2 = this.contentImageView;
            if (imageView2 != null) {
                imageView2.setImageResource(u7.h.shape_color_painting_segment_end);
                return;
            }
            return;
        }
        ImageView imageView3 = this.contentImageView;
        if (imageView3 != null) {
            imageView3.setImageResource(u7.h.shape_color_painting_segment);
        }
    }

    public final void k(ColorPaintingSegment item, int i11) {
        j.h(item, "item");
        o(item, i11);
        n(item);
    }
}
