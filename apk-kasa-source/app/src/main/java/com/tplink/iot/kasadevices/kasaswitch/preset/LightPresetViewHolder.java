package com.tplink.iot.kasadevices.kasaswitch.preset;

import ae.d;
import ae.f;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionViewHolder;
import com.tplink.hellotp.features.device.detail.common.preset.d;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.common.LightState;
import en.a;
import gn.c;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightPresetViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0019\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0010H\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%¨\u0006-"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetViewHolder;", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionViewHolder;", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "viewModel", "Lpf0/j;", "x", "w", "", "color", "t", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "u", "buttonColor", "v", "s", "Landroid/view/View;", "onClick", "Landroid/widget/ImageView;", "q", "Landroid/widget/ImageView;", "presetButton", "r", "presetStateIndicator", "Landroid/view/View;", "presetLoadingView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "presetButtonText", "Len/a$d;", "Len/a$d;", "getPresetStateIndicatorItemClickListener", "()Len/a$d;", "y", "(Len/a$d;)V", "presetStateIndicatorItemClickListener", "Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "imageViewRenderer", "itemView", "Lwn/a;", "multiSelector", "<init>", "(Landroid/view/View;Lwn/a;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightPresetViewHolder extends AbstractPresetSelectionViewHolder<LightPresetSelectionItemViewModel> {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f42877z = LightPresetViewHolder.class.getSimpleName();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ImageView presetButton;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private ImageView presetStateIndicator;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private View presetLoadingView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextView presetButtonText;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private a.d presetStateIndicatorItemClickListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.device.detail.light.preset.a imageViewRenderer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetViewHolder(View view, wn.a multiSelector) {
        super(view, multiSelector);
        j.h(multiSelector, "multiSelector");
        this.imageViewRenderer = new com.tplink.hellotp.features.device.detail.light.preset.a();
        this.presetButton = view != null ? (ImageView) view.findViewById(R.id.button_preset) : null;
        this.presetStateIndicator = view != null ? (ImageView) view.findViewById(R.id.image_preset_state_indicator) : null;
        this.presetButtonText = view != null ? (TextView) view.findViewById(R.id.text_preset_button) : null;
        ImageView imageView = this.presetStateIndicator;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        this.presetLoadingView = view != null ? view.findViewById(R.id.progress_view) : null;
    }

    private final void t(int i11) {
        ImageView imageView = this.presetButton;
        if (imageView != null) {
            this.imageViewRenderer.b(imageView, i11);
        }
    }

    private final void u(LightState lightState) {
        if (f.h(lightState)) {
            TextView textView = this.presetButtonText;
            if (textView == null) {
                return;
            }
            textView.setVisibility(4);
            return;
        }
        Integer brightness = lightState.getBrightness();
        if (brightness != null) {
            int iIntValue = brightness.intValue();
            TextView textView2 = this.presetButtonText;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (iIntValue <= 0) {
                iIntValue = 1;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iIntValue);
            sb2.append('%');
            String string = sb2.toString();
            TextView textView3 = this.presetButtonText;
            if (textView3 != null) {
                textView3.setText(string);
            }
        }
    }

    private final void v(@ColorInt int i11) {
        boolean zI = ae.a.i(i11);
        TextView textView = this.presetButtonText;
        if (textView != null) {
            textView.setTextColor(zI ? ContextCompat.getColor(this.itemView.getContext(), R.color.preset_circle_text_inverse) : ContextCompat.getColor(this.itemView.getContext(), R.color.preset_circle_text));
        }
    }

    private final void w(LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel) {
        c cVarA;
        ImageView imageView;
        if (lightPresetSelectionItemViewModel != null) {
            LightState lightState = lightPresetSelectionItemViewModel.getLightState();
            boolean zE = lightState != null ? d.e(lightState) : false;
            ImageView imageView2 = this.presetButton;
            if (imageView2 != null) {
                imageView2.setActivated(lightPresetSelectionItemViewModel.getIsSelected());
            }
            if ((lightPresetSelectionItemViewModel.getButtonImageRes() != 0 ? lightPresetSelectionItemViewModel : null) != null && (imageView = this.presetButton) != null) {
                imageView.setImageResource(lightPresetSelectionItemViewModel.getButtonImageRes());
            }
            if (zE || lightPresetSelectionItemViewModel.getIsLoading()) {
                TextView textView = this.presetButtonText;
                if (textView != null) {
                    textView.setVisibility(4);
                }
            } else if (lightPresetSelectionItemViewModel.getIsSelected() && lightPresetSelectionItemViewModel.getIsEditable()) {
                TextView textView2 = this.presetButtonText;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                if (lightPresetSelectionItemViewModel.getIsEditMode()) {
                    LightState editLightState = lightPresetSelectionItemViewModel.getEditLightState();
                    if (editLightState != null) {
                        u(editLightState);
                        Integer editButtonColor = lightPresetSelectionItemViewModel.getEditButtonColor();
                        if (editButtonColor != null) {
                            v(editButtonColor.intValue());
                        }
                    }
                } else {
                    LightState lightState2 = lightPresetSelectionItemViewModel.getLightState();
                    if (lightState2 != null) {
                        u(lightState2);
                        Integer buttonColor = lightPresetSelectionItemViewModel.getButtonColor();
                        if (buttonColor != null) {
                            v(buttonColor.intValue());
                        }
                    }
                }
            } else {
                TextView textView3 = this.presetButtonText;
                if (textView3 != null) {
                    textView3.setVisibility(4);
                }
            }
            if (lightPresetSelectionItemViewModel.getIsEditable() && !zE) {
                if (lightPresetSelectionItemViewModel.getIsEditMode()) {
                    Integer editButtonColor2 = lightPresetSelectionItemViewModel.getEditButtonColor();
                    if (editButtonColor2 != null) {
                        t(editButtonColor2.intValue());
                    }
                } else {
                    Integer buttonColor2 = lightPresetSelectionItemViewModel.getButtonColor();
                    if (buttonColor2 != null) {
                        t(buttonColor2.intValue());
                    }
                }
            }
            if ((lightPresetSelectionItemViewModel.getIsEditable() || f.h(lightPresetSelectionItemViewModel.getLightState())) && (cVarA = d.a.a(this, lightPresetSelectionItemViewModel.getIsSelected(), 0L, null, 6, null)) != null) {
                cVarA.j();
            }
        }
    }

    private final void x(LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel) {
        ImageView imageView;
        if (lightPresetSelectionItemViewModel != null) {
            if ((lightPresetSelectionItemViewModel.getIndicatorImageRes() != 0 ? lightPresetSelectionItemViewModel : null) != null && (imageView = this.presetStateIndicator) != null) {
                imageView.setImageResource(lightPresetSelectionItemViewModel.getIndicatorImageRes());
            }
            if (lightPresetSelectionItemViewModel.getIsLoading()) {
                View view = this.presetLoadingView;
                if (view == null) {
                    return;
                }
                view.setVisibility(0);
                return;
            }
            View view2 = this.presetLoadingView;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a.d dVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.image_preset_state_indicator || (dVar = this.presetStateIndicatorItemClickListener) == null) {
            return;
        }
        dVar.W9((RecyclerView) this.itemView.getParent(), getBindingAdapterPosition(), view);
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionViewHolder
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void g(LightPresetSelectionItemViewModel viewModel) {
        j.h(viewModel, "viewModel");
        super.g(viewModel);
        x(viewModel);
        w(viewModel);
    }

    public final void y(a.d dVar) {
        this.presetStateIndicatorItemClickListener = dVar;
    }
}
