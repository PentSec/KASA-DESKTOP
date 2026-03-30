package com.tplink.iot.widget.viewgroup;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.tplink.iot.databinding.LayoutOptionNumberBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: OptionNumberView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/OptionNumberView;", "Landroid/widget/FrameLayout;", "", "number", "Lpf0/j;", "setNumber", "getNumber", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "setTitle", "Lcom/tplink/iot/databinding/LayoutOptionNumberBinding;", "a", "Lcom/tplink/iot/databinding/LayoutOptionNumberBinding;", "mBinding", "b", "I", "mNumber", "c", "Ljava/lang/String;", "mTitle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OptionNumberView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutOptionNumberBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mTitle;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f63991d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OptionNumberView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: renamed from: getNumber, reason: from getter */
    public final int getMNumber() {
        return this.mNumber;
    }

    public final void setNumber(int i11) {
        this.mNumber = i11;
        this.mBinding.f37625a.setText(getContext().getString(R.string.install_guide_option_num, Integer.valueOf(i11)));
    }

    @SuppressLint({"SetTextI18n"})
    public final void setTitle(String title) {
        kotlin.jvm.internal.j.h(title, "title");
        this.mTitle = title;
        this.mBinding.f37625a.setText(getContext().getString(R.string.install_guide_option_num, Integer.valueOf(this.mNumber)) + ' ' + this.mTitle);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OptionNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionNumberView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63991d = new LinkedHashMap();
        LayoutOptionNumberBinding layoutOptionNumberBindingD = LayoutOptionNumberBinding.d(LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.j.g(layoutOptionNumberBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = layoutOptionNumberBindingD;
        this.mNumber = 1;
        String str = "";
        this.mTitle = "";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.OptionNumberView);
        this.mNumber = typedArrayObtainStyledAttributes.getInt(0, this.mNumber);
        String string = typedArrayObtainStyledAttributes.getString(1);
        if (string != null) {
            kotlin.jvm.internal.j.g(string, "getString(R.styleable.Op…onNumberView_title) ?: \"\"");
            str = string;
        }
        this.mTitle = str;
        typedArrayObtainStyledAttributes.recycle();
        setNumber(this.mNumber);
        setTitle(this.mTitle);
    }

    public /* synthetic */ OptionNumberView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
