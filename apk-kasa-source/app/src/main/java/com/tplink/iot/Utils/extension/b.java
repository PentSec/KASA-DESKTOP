package com.tplink.iot.Utils.extension;

import android.content.res.ColorStateList;
import android.text.Editable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.core.widget.ImageViewCompat;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.InverseBindingListener;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import kotlin.Metadata;

/* JADX INFO: compiled from: BindingAdapterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u001a\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007\u001a\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007\u001a\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0007\u001a\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0007\u001a\u001a\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007\u001a\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0007\u001a\u0018\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007\u001a\u001a\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u001f"}, d2 = {"Landroid/view/View;", "view", "", "visible", "Lpf0/j;", "k", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "", "info", "h", "i", "Lcom/tplink/libtpcontrols/materialnormalcompat/swicth/TPSwitchCompat;", "switch", "checked", "j", "b", "Landroidx/databinding/InverseBindingListener;", "attrChanged", "c", "Lcom/tplink/libbaseui/base/widget/DrawableEditText;", "et", "text", "e", "Landroid/widget/ImageView;", "iv", "", "color", "f", "Lcom/tplink/iot/widget/viewgroup/ItemInfoLayout;", "infoLayout", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    @InverseBindingAdapter(attribute = "isChecked", event = "isCheckedAttrChanged")
    public static final boolean b(TPSwitchCompat tPSwitchCompat) {
        kotlin.jvm.internal.j.h(tPSwitchCompat, "switch");
        return tPSwitchCompat.isChecked();
    }

    @BindingAdapter({"isCheckedAttrChanged"})
    public static final void c(TPSwitchCompat tPSwitchCompat, final InverseBindingListener inverseBindingListener) {
        kotlin.jvm.internal.j.h(tPSwitchCompat, "switch");
        if (inverseBindingListener != null) {
            tPSwitchCompat.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.Utils.extension.a
                @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
                public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                    b.d(inverseBindingListener, compoundButton, z11, z12);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(InverseBindingListener inverseBindingListener, CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            inverseBindingListener.onChange();
        }
    }

    @BindingAdapter({"bind_text_end"})
    public static final void e(DrawableEditText et2, String str) {
        String string;
        kotlin.jvm.internal.j.h(et2, "et");
        Editable text = et2.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        if (str == null) {
            str = "";
        }
        if (kotlin.text.t.r(string, str, true)) {
            return;
        }
        et2.setText(str);
        if (str.length() > 0) {
            et2.setSelection(str.length());
        }
    }

    @BindingAdapter({"tint"})
    public static final void f(ImageView iv2, int i11) {
        kotlin.jvm.internal.j.h(iv2, "iv");
        ImageViewCompat.setImageTintList(iv2, ColorStateList.valueOf(i11));
    }

    @BindingAdapter({"info"})
    public static final void g(ItemInfoLayout infoLayout, String str) {
        kotlin.jvm.internal.j.h(infoLayout, "infoLayout");
        infoLayout.setInfoText(str);
    }

    @BindingAdapter({"item_set_info"})
    public static final void h(ItemSettingLayout view, String str) {
        kotlin.jvm.internal.j.h(view, "view");
        view.setItemInfo(str);
    }

    @BindingAdapter({"item_set_title_hint"})
    public static final void i(ItemSettingLayout view, String str) {
        kotlin.jvm.internal.j.h(view, "view");
        view.setItemTitleHint(str);
    }

    @BindingAdapter({"isChecked"})
    public static final void j(TPSwitchCompat tPSwitchCompat, boolean z11) {
        kotlin.jvm.internal.j.h(tPSwitchCompat, "switch");
        if (tPSwitchCompat.isChecked() != z11) {
            tPSwitchCompat.setChecked(z11);
        }
    }

    @BindingAdapter({"android:visibility"})
    public static final void k(View view, boolean z11) {
        kotlin.jvm.internal.j.h(view, "view");
        view.setVisibility(z11 ? 0 : 8);
    }
}
