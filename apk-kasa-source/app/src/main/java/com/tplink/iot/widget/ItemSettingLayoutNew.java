package com.tplink.iot.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.databinding.ViewItemSettingTitleLayoutNewBinding;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ItemSettingLayoutNew.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010%\u001a\u00020$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u00020\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u000eJ\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eR\u001c\u0010#\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006+"}, d2 = {"Lcom/tplink/iot/widget/ItemSettingLayoutNew;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "titleHint", "Lpf0/j;", "setItemTitleHint", "", "maxLine", "setItemTitleHintMaxLine", "", "info", "setItemInfo", "color", "setItemInfoColor", "", "visible", "setItemRightArrowVisible", "resId", "setItemRightImgResId", "setNotificationVisible", "annotation", "setItemRightAnnotation", "setRightAnnotation", "setRightAnnotationVisible", "setTitleHintColor", "setBottomDividerVisible", "Landroid/widget/TextView;", "getItemRightTextView", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setItemEnabled", "setRedPointVisibility", "Lcom/tplink/iot/databinding/ViewItemSettingTitleLayoutNewBinding;", "kotlin.jvm.PlatformType", "a", "Lcom/tplink/iot/databinding/ViewItemSettingTitleLayoutNewBinding;", "binding", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
@SuppressLint({"CustomViewStyleable"})
public final class ItemSettingLayoutNew extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewItemSettingTitleLayoutNewBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f62614b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemSettingLayoutNew(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(ItemSettingLayoutNew this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ViewItemSettingTitleLayoutNewBinding viewItemSettingTitleLayoutNewBinding = this$0.binding;
        int iMeasureText = (int) viewItemSettingTitleLayoutNewBinding.f38716d.getPaint().measureText(viewItemSettingTitleLayoutNewBinding.f38716d.getText().toString());
        AppCompatTextView it = viewItemSettingTitleLayoutNewBinding.f38716d;
        kotlin.jvm.internal.j.g(it, "it");
        ViewGroup.LayoutParams layoutParams = it.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i11 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = it.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int paddingLeft = iMeasureText + i11 + (marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0) + it.getPaddingLeft() + it.getPaddingRight();
        FrameLayout it2 = viewItemSettingTitleLayoutNewBinding.f38714b;
        kotlin.jvm.internal.j.g(it2, "it");
        ViewGroup.LayoutParams layoutParams3 = it2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i12 = marginLayoutParams3 != null ? marginLayoutParams3.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams4 = it2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        int paddingLeft2 = paddingLeft + i12 + (marginLayoutParams4 != null ? marginLayoutParams4.rightMargin : 0) + it2.getPaddingLeft() + it2.getPaddingRight();
        int iMeasureText2 = (int) viewItemSettingTitleLayoutNewBinding.f38720i.getPaint().measureText(str);
        AppCompatTextView it3 = viewItemSettingTitleLayoutNewBinding.f38720i;
        kotlin.jvm.internal.j.g(it3, "it");
        ViewGroup.LayoutParams layoutParams5 = it3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        int i13 = marginLayoutParams5 != null ? marginLayoutParams5.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams6 = it3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        int paddingLeft3 = iMeasureText2 + i13 + (marginLayoutParams6 != null ? marginLayoutParams6.rightMargin : 0) + it3.getPaddingLeft() + it3.getPaddingRight();
        int width = viewItemSettingTitleLayoutNewBinding.f38719g.getWidth();
        AppCompatImageView rightArrow = viewItemSettingTitleLayoutNewBinding.f38719g;
        kotlin.jvm.internal.j.g(rightArrow, "rightArrow");
        ViewGroup.LayoutParams layoutParams7 = rightArrow.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
        int i14 = width + (marginLayoutParams7 != null ? marginLayoutParams7.leftMargin : 0);
        AppCompatImageView rightArrow2 = viewItemSettingTitleLayoutNewBinding.f38719g;
        kotlin.jvm.internal.j.g(rightArrow2, "rightArrow");
        ViewGroup.LayoutParams layoutParams8 = rightArrow2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
        int i15 = i14 + (marginLayoutParams8 != null ? marginLayoutParams8.rightMargin : 0);
        LinearLayout llRight = viewItemSettingTitleLayoutNewBinding.f38718f;
        kotlin.jvm.internal.j.g(llRight, "llRight");
        ViewGroup.LayoutParams layoutParams9 = llRight.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
        if (paddingLeft3 + i15 + (marginLayoutParams9 != null ? marginLayoutParams9.rightMargin : 0) + paddingLeft2 <= this$0.getWidth()) {
            viewItemSettingTitleLayoutNewBinding.f38715c.setVisibility(8);
            viewItemSettingTitleLayoutNewBinding.f38720i.setVisibility(0);
            viewItemSettingTitleLayoutNewBinding.f38720i.setText(str);
        } else {
            viewItemSettingTitleLayoutNewBinding.f38720i.setVisibility(8);
            viewItemSettingTitleLayoutNewBinding.f38720i.setText("");
            viewItemSettingTitleLayoutNewBinding.f38715c.setText(str);
            viewItemSettingTitleLayoutNewBinding.f38715c.setVisibility(0);
        }
    }

    public final TextView getItemRightTextView() {
        AppCompatTextView appCompatTextView = this.binding.f38720i;
        kotlin.jvm.internal.j.g(appCompatTextView, "binding.tvRightAnnotation");
        return appCompatTextView;
    }

    public final void setBottomDividerVisible(boolean z11) {
        this.binding.f38713a.setVisibility(z11 ? 0 : 4);
    }

    public final void setItemEnabled(boolean z11) {
        setEnabled(z11);
        setAlpha(z11 ? 1.0f : 0.5f);
    }

    public final void setItemInfo(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.binding.f38715c.setVisibility(8);
            this.binding.f38715c.setText("");
        } else {
            this.binding.f38715c.setVisibility(0);
            this.binding.f38715c.setText(charSequence);
        }
    }

    public final void setItemInfoColor(int i11) {
        this.binding.f38715c.setTextColor(i11);
    }

    public final void setItemRightAnnotation(final String str) {
        if (TextUtils.isEmpty(str)) {
            this.binding.f38720i.setText("");
            this.binding.f38720i.setVisibility(8);
            this.binding.f38715c.setText("");
        } else {
            if (kotlin.jvm.internal.j.c(this.binding.f38716d.getText().toString(), getResources().getString(R.string.setting_mac_address)) || kotlin.jvm.internal.j.c(this.binding.f38716d.getText().toString(), getResources().getString(R.string.robot_firmware_version))) {
                this.binding.f38720i.setTextDirection(3);
            }
            post(new Runnable() { // from class: com.tplink.iot.widget.e
                @Override // java.lang.Runnable
                public final void run() {
                    ItemSettingLayoutNew.y(this.f63321a, str);
                }
            });
        }
        invalidate();
    }

    public final void setItemRightArrowVisible(boolean z11) {
        this.binding.f38719g.setVisibility(z11 ? 0 : 8);
    }

    public final void setItemRightImgResId(@DrawableRes int i11) {
        this.binding.f38719g.setVisibility(0);
        this.binding.f38719g.setBackgroundResource(i11);
    }

    public final void setItemTitleHint(String str) {
        AppCompatTextView appCompatTextView = this.binding.f38716d;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        appCompatTextView.setText(str);
    }

    public final void setItemTitleHintMaxLine(int i11) {
        this.binding.f38716d.setMaxLines(i11);
    }

    public final void setNotificationVisible(boolean z11) {
        this.binding.f38717e.setVisibility(z11 ? 0 : 8);
    }

    public final void setRedPointVisibility(boolean z11) {
        this.binding.f38717e.setVisibility(z11 ? 0 : 8);
    }

    public final void setRightAnnotation(String str) {
        this.binding.f38720i.setText(str);
        AppCompatTextView appCompatTextView = this.binding.f38720i;
        kotlin.jvm.internal.j.g(appCompatTextView, "binding.tvRightAnnotation");
        appCompatTextView.setVisibility((str == null || str.length() == 0) ^ true ? 0 : 8);
    }

    public final void setRightAnnotationVisible(boolean z11) {
        this.binding.f38720i.setVisibility(z11 ? 0 : 8);
    }

    public final void setTitleHintColor(int i11) {
        this.binding.f38716d.setTextColor(i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemSettingLayoutNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemSettingLayoutNew(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62614b = new LinkedHashMap();
        this.binding = (ViewItemSettingTitleLayoutNewBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.view_item_setting_title_layout_new, this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ItemSettingLayout, i11, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        int i12 = typedArrayObtainStyledAttributes.getInt(10, 1);
        String string2 = typedArrayObtainStyledAttributes.getString(6);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.getResourceId(2, 2131231837);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        String string3 = typedArrayObtainStyledAttributes.getString(1);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        int color = typedArrayObtainStyledAttributes.getColor(9, ViewCompat.MEASURED_STATE_MASK);
        boolean z14 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        setItemTitleHint(string);
        setItemTitleHintMaxLine(i12);
        setItemInfo(string2);
        setItemRightArrowVisible(z11);
        setBottomDividerVisible(z12);
        setRightAnnotationVisible(z13);
        setTitleHintColor(color);
        setItemEnabled(z14);
        setItemRightAnnotation(string3);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ ItemSettingLayoutNew(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
