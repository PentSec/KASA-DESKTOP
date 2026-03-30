package com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.Size;
import com.tplink.hellotp.ui.adapter.SimpleSwappingHolder;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import u7.h;
import u7.i;
import u7.p;
import un.d;

/* JADX INFO: compiled from: SmartBulbLightStatePickerAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B#\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbLightStatePickerAdapter;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/a;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbLightStatePickerAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "Lcom/tplinkra/iot/devices/DeviceContext;", "g", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Landroid/content/Context;", "context", "", "isSingleSelectionMode", "<init>", "(Landroid/content/Context;ZLcom/tplinkra/iot/devices/DeviceContext;)V", "i", "a", "ViewHolder", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartBulbLightStatePickerAdapter extends AbstractPickerListAdapter<LightStatePickerViewModel, ViewHolder> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f17038k = SmartBulbLightStatePickerAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: compiled from: SmartBulbLightStatePickerAdapter.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B!\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000eH\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010'\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b!\u0010&¨\u0006."}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbLightStatePickerAdapter$ViewHolder;", "Lcom/tplink/hellotp/ui/adapter/SimpleSwappingHolder;", "Lun/d;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/a;", "viewModel", "Lpf0/j;", "t", "s", "pickerViewModel", "", "q", "p", "r", "n", "", "c", "selected", "b", "Lcom/tplinkra/iot/devices/DeviceContext;", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/ui/CheckableImageView;", "g", "Lcom/tplink/hellotp/ui/CheckableImageView;", "checkableImageView", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "titleText", "k", "subText", "Landroid/widget/ImageView;", "o", "Landroid/widget/ImageView;", "iconImageView", "Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "Lpf0/f;", "()Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "lightPresetImageViewRenderer", "Landroid/view/View;", "view", "Lwn/a;", "multiSelector", "<init>", "(Landroid/view/View;Lwn/a;Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends SimpleSwappingHolder implements d<LightStatePickerViewModel> {

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private DeviceContext deviceContext;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private CheckableImageView checkableImageView;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private TextView titleText;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private TextView subText;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final ImageView iconImageView;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final f lightPresetImageViewRenderer;

        /* JADX INFO: compiled from: SmartBulbLightStatePickerAdapter.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f17046a;

            static {
                int[] iArr = new int[LightMode.values().length];
                try {
                    iArr[LightMode.CIRCADIAN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LightMode.LAST_STATUS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f17046a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view, wn.a multiSelector, DeviceContext deviceContext) {
            super(view, multiSelector);
            j.h(view, "view");
            j.h(multiSelector, "multiSelector");
            this.deviceContext = deviceContext;
            View viewFindViewById = this.itemView.findViewById(i.checkable);
            j.g(viewFindViewById, "itemView.findViewById(R.id.checkable)");
            this.checkableImageView = (CheckableImageView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(i.item_smartbulb_default_state_name);
            j.g(viewFindViewById2, "itemView.findViewById(R.…tbulb_default_state_name)");
            this.titleText = (TextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(i.item_smartbulb_default_state_desc);
            j.g(viewFindViewById3, "itemView.findViewById(R.…tbulb_default_state_desc)");
            this.subText = (TextView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(i.item_smartbulb_default_state_icon);
            j.g(viewFindViewById4, "itemView.findViewById(R.…tbulb_default_state_icon)");
            this.iconImageView = (ImageView) viewFindViewById4;
            this.lightPresetImageViewRenderer = kotlin.b.b(new yf0.a<com.tplink.hellotp.features.device.detail.light.preset.a>() { // from class: com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.SmartBulbLightStatePickerAdapter$ViewHolder$lightPresetImageViewRenderer$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // yf0.a
                public final com.tplink.hellotp.features.device.detail.light.preset.a invoke() {
                    return new com.tplink.hellotp.features.device.detail.light.preset.a();
                }
            });
        }

        private final com.tplink.hellotp.features.device.detail.light.preset.a o() {
            return (com.tplink.hellotp.features.device.detail.light.preset.a) this.lightPresetImageViewRenderer.getValue();
        }

        private final String p(LightStatePickerViewModel pickerViewModel) {
            LightState lightState = pickerViewModel.getLightState();
            if (lightState == null) {
                return "";
            }
            LightMode mode = lightState.getMode();
            int i11 = mode == null ? -1 : a.f17046a[mode.ordinal()];
            if (i11 == 1) {
                String string = this.itemView.getContext().getString(p.bulb_circadian_default_states_desc);
                j.g(string, "itemView.context.getStri…dian_default_states_desc)");
                return string;
            }
            if (i11 != 2) {
                String string2 = this.itemView.getContext().getString(p.bulb_preset, Integer.valueOf(lightState.getIndex().intValue() + 1));
                j.g(string2, "{\n                    it…dex +1)\n                }");
                return string2;
            }
            String string3 = this.itemView.getContext().getString(p.bulb_last_on_state_message);
            j.g(string3, "itemView.context.getStri…lb_last_on_state_message)");
            return string3;
        }

        private final String q(LightStatePickerViewModel pickerViewModel) {
            LightState lightState = pickerViewModel.getLightState();
            if (lightState == null) {
                return "";
            }
            LightMode mode = lightState.getMode();
            int i11 = mode == null ? -1 : a.f17046a[mode.ordinal()];
            if (i11 == 1) {
                String string = this.itemView.getContext().getString(p.bulb_circadian_mode);
                j.g(string, "itemView.context.getStri…ring.bulb_circadian_mode)");
                return string;
            }
            if (i11 == 2) {
                String string2 = this.itemView.getContext().getString(p.bulb_last_on_state);
                j.g(string2, "itemView.context.getStri…tring.bulb_last_on_state)");
                return string2;
            }
            if (ae.d.e(lightState)) {
                return lightState.getLightingEffectState().getName() + ' ' + lightState.getBrightness() + '%';
            }
            Integer hue = lightState.getHue();
            int iIntValue = hue == null ? 0 : hue.intValue();
            Integer saturation = lightState.getSaturation();
            int iIntValue2 = saturation == null ? 0 : saturation.intValue();
            Integer colorTemperature = lightState.getColorTemperature();
            return ae.a.c(this.itemView.getContext(), iIntValue, iIntValue2, colorTemperature != null ? colorTemperature.intValue() : 0) + ' ' + lightState.getBrightness() + '%';
        }

        private final void r(LightStatePickerViewModel lightStatePickerViewModel) {
            LightState lightState = lightStatePickerViewModel.getLightState();
            if (lightState == null) {
                this.iconImageView.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), h.shape_preset_circle));
                return;
            }
            LightMode mode = lightState.getMode();
            int i11 = mode == null ? -1 : a.f17046a[mode.ordinal()];
            if (i11 == 1) {
                this.iconImageView.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), h.ic_auto_white_button));
            } else if (i11 == 2) {
                this.iconImageView.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), h.icon_last_state));
            } else {
                this.iconImageView.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), h.shape_preset_circle));
                o().d(this.iconImageView, this.deviceContext, lightState, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : new Size(28, 28, 0));
            }
        }

        private final void s(LightStatePickerViewModel lightStatePickerViewModel) {
            String strP = p(lightStatePickerViewModel);
            if (TextUtils.isEmpty(strP)) {
                this.subText.setVisibility(8);
            } else {
                this.subText.setText(strP);
                this.subText.setVisibility(0);
            }
        }

        private final void t(LightStatePickerViewModel lightStatePickerViewModel) {
            String strQ = q(lightStatePickerViewModel);
            if (TextUtils.isEmpty(strQ)) {
                this.titleText.setText(this.itemView.getContext().getString(p.smart_light_empty_preset));
                this.titleText.setTextSize(2, 13.0f);
                this.titleText.setTextColor(ContextCompat.getColor(this.itemView.getContext(), u7.f.sb_default_states_empty_preset));
            } else {
                this.titleText.setText(strQ);
                this.titleText.setTextSize(2, 17.0f);
                this.titleText.setTextColor(ContextCompat.getColor(this.itemView.getContext(), u7.f.sb_default_states_title_color));
            }
        }

        @Override // un.d
        public void b(boolean z11) {
            this.checkableImageView.setSelected(z11);
        }

        @Override // un.d
        public boolean c() {
            return this.checkableImageView.isSelected();
        }

        @Override // un.d
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void g(LightStatePickerViewModel viewModel) {
            j.h(viewModel, "viewModel");
            this.checkableImageView.setVisibility(!viewModel.getIsSelectable() ? 8 : 0);
            this.checkableImageView.setChecked(viewModel.getIsSelected());
            t(viewModel);
            s(viewModel);
            r(viewModel);
        }
    }

    public SmartBulbLightStatePickerAdapter(Context context, boolean z11, DeviceContext deviceContext) {
        super(context, z11);
        this.deviceContext = deviceContext;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_sb_default_light_state, parent, false);
        j.g(itemView, "itemView");
        wn.a multiSelector = this.f22663b;
        j.g(multiSelector, "multiSelector");
        return new ViewHolder(itemView, multiSelector, this.deviceContext);
    }
}
