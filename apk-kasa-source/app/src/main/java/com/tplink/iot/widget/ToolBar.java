package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ToolBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\b\b\u0002\u00102\u001a\u00020\u0014¢\u0006\u0004\b3\u00104J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u0010\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\bJ\u0006\u0010\u0013\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u00020\u00042\b\b\u0001\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000bJ\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\bJ\u0010\u0010\u001d\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*¨\u00065"}, d2 = {"Lcom/tplink/iot/widget/ToolBar;", "Landroid/widget/FrameLayout;", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Lpf0/j;", "setToolBarTitle", "rightText", "setRightText", "", "visible", "setRightVisible", "", AppEnvironment.ALPHA, "setRightAlpha", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnRightClickListener", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setRightEnabled", "getRightEnabled", "", "resId", "setRightImg", "setRightImgVisible", "textSize", "setTitleTextSize", "setRightTextSize", "questionIconVisible", "setQuestionIconVisible", "setOnQuestionClickListener", "Landroidx/appcompat/widget/Toolbar;", "a", "Landroidx/appcompat/widget/Toolbar;", "toolBar", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "tvTitle", "c", "tvRight", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "ivRight", "e", "ivQuestion", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ToolBar extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Toolbar toolBar;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextView tvTitle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView tvRight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ImageView ivRight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ImageView ivQuestion;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f62796f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolBar(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final boolean getRightEnabled() {
        return this.tvRight.isEnabled();
    }

    public final void setOnQuestionClickListener(View.OnClickListener onClickListener) {
        this.ivQuestion.setOnClickListener(onClickListener);
    }

    public final void setOnRightClickListener(View.OnClickListener onClickListener) {
        this.tvRight.setOnClickListener(onClickListener);
        this.ivRight.setOnClickListener(onClickListener);
    }

    public final void setQuestionIconVisible(boolean z11) {
        this.ivQuestion.setVisibility(z11 ? 0 : 8);
    }

    public final void setRightAlpha(float f11) {
        this.tvRight.setAlpha(f11);
    }

    public final void setRightEnabled(boolean z11) {
        this.tvRight.setEnabled(z11);
        this.tvRight.setAlpha(z11 ? 1.0f : 0.5f);
    }

    public final void setRightImg(@DrawableRes int i11) {
        this.ivRight.setImageResource(i11);
    }

    public final void setRightImgVisible(boolean z11) {
        this.ivRight.setVisibility(z11 ? 0 : 8);
    }

    public final void setRightText(String str) {
        this.tvRight.setText(str);
    }

    public final void setRightTextSize(float f11) {
        this.tvRight.setTextSize(0, f11);
    }

    public final void setRightVisible(boolean z11) {
        this.tvRight.setVisibility(z11 ? 0 : 8);
        int iMeasureText = z11 ? ((int) this.tvRight.getPaint().measureText(this.tvRight.getText().toString())) + 30 : a30.d.a(45, getContext());
        this.tvTitle.setPadding(iMeasureText, 0, iMeasureText, 0);
        invalidate();
    }

    public final void setTitleTextSize(float f11) {
        this.tvTitle.setTextSize(0, f11);
    }

    public final void setToolBarTitle(String str) {
        this.tvTitle.setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62796f = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.layout_common_toolbar, (ViewGroup) this, true);
        setBackgroundColor(ContextCompat.getColor(context, R.color.robot_common_bg_color));
        View viewFindViewById = findViewById(R.id.tv_toolbar_title);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.tv_toolbar_title)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tv_right);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.tv_right)");
        this.tvRight = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.toolbar)");
        this.toolBar = (Toolbar) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.iv_right);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.iv_right)");
        this.ivRight = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.iv_question);
        kotlin.jvm.internal.j.g(viewFindViewById5, "findViewById(R.id.iv_question)");
        this.ivQuestion = (ImageView) viewFindViewById5;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ToolBar, i11, 0);
        String string = typedArrayObtainStyledAttributes.getString(7);
        String string2 = typedArrayObtainStyledAttributes.getString(5);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        float f11 = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 2131233093);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z14 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        setToolBarTitle(string);
        setRightText(string2);
        setRightVisible(z11);
        setRightAlpha(f11);
        setRightEnabled(z12);
        setRightImg(resourceId);
        setRightImgVisible(z13);
        setQuestionIconVisible(z14);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ ToolBar(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
