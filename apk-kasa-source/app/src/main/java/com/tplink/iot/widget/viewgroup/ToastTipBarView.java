package com.tplink.iot.widget.viewgroup;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.core.widget.ImageViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ToastTipBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00106\u001a\u000205\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00109\u001a\u00020\b¢\u0006\u0004\b:\u0010;J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bJ\u0010\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bJ\u0010\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\bJ\u0010\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0011\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012J\u0010\u0010\u0015\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\u0004J\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\bJ\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\bR\u0014\u0010!\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010+R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u0006<"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/ToastTipBarView;", "Landroid/widget/FrameLayout;", "", "text", "Lpf0/j;", "setActionTextWithUnderline", "", "setMessage", "", "resId", "color", "setMessageColor", "setActionText", "setActionTextColor", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnActionTextClickListener", "setOnTipBarClickListener", "", "visible", "setArrowRightVisible", "setArrowRightColor", "setArrowLeftColor", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setActionTextUnderlineEnabled", "c", "d", "e", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "f", "h", "a", "I", "TYPE_DISMISS", "Landroid/view/View;", "b", "Landroid/view/View;", "mRootView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mMessageTv", "mActionTv", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "mArrowRightIv", "mArrowLeftIv", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "mHandler", "i", "Z", "mIsUnderline", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ToastTipBarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int TYPE_DISMISS;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final View mRootView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView mMessageTv;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TextView mActionTv;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ImageView mArrowRightIv;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ImageView mArrowLeftIv;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Handler mHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsUnderline;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f64040k;

    /* JADX INFO: compiled from: ToastTipBarView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/widget/viewgroup/ToastTipBarView$a", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "Lpf0/j;", "handleMessage", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            kotlin.jvm.internal.j.h(msg, "msg");
            if (msg.what == ToastTipBarView.this.TYPE_DISMISS) {
                ToastTipBarView.this.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToastTipBarView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(ToastTipBarView this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.c();
    }

    private final void setActionTextWithUnderline(CharSequence charSequence) {
        if (this.mIsUnderline) {
            if (charSequence.length() > 0) {
                TextView textView = this.mActionTv;
                SpannableString spannableString = new SpannableString(charSequence);
                spannableString.setSpan(new UnderlineSpan(), 0, charSequence.length(), 33);
                textView.setText(spannableString);
                return;
            }
        }
        this.mActionTv.setText(charSequence);
    }

    public final void c() {
        setVisibility(8);
    }

    public final void d() {
        if (getVisibility() != 0) {
            e();
        }
    }

    public final void e() {
        setVisibility(0);
        startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.toast_tip_bar_slide_down));
    }

    public final void f(int i11) {
        e();
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.widget.viewgroup.s
            @Override // java.lang.Runnable
            public final void run() {
                ToastTipBarView.g(this.f64062a);
            }
        }, i11);
    }

    public final void h(int i11) {
        Message messageObtain = Message.obtain();
        messageObtain.what = this.TYPE_DISMISS;
        if (getVisibility() != 0) {
            e();
            this.mHandler.sendMessageDelayed(messageObtain, i11);
        } else {
            this.mHandler.removeMessages(this.TYPE_DISMISS);
            this.mHandler.sendMessageDelayed(messageObtain, i11);
        }
    }

    public final void setActionText(String str) {
        if (str == null) {
            str = "";
        }
        setActionTextWithUnderline(str);
    }

    public final void setActionTextColor(@ColorInt int i11) {
        this.mActionTv.setTextColor(i11);
    }

    public final void setActionTextUnderlineEnabled(boolean z11) {
        this.mIsUnderline = z11;
        CharSequence text = this.mActionTv.getText();
        if (text == null) {
            text = "";
        }
        setActionTextWithUnderline(text);
    }

    public final void setArrowLeftColor(@ColorInt int i11) {
        ImageViewCompat.setImageTintList(this.mArrowLeftIv, ColorStateList.valueOf(i11));
    }

    public final void setArrowRightColor(@ColorInt int i11) {
        ImageViewCompat.setImageTintList(this.mArrowRightIv, ColorStateList.valueOf(i11));
    }

    public final void setArrowRightVisible(boolean z11) {
        this.mArrowRightIv.setVisibility(z11 ? 0 : 8);
    }

    public final void setMessage(String str) {
        TextView textView = this.mMessageTv;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    public final void setMessageColor(@ColorInt int i11) {
        this.mMessageTv.setTextColor(i11);
    }

    public final void setOnActionTextClickListener(View.OnClickListener onClickListener) {
        this.mActionTv.setOnClickListener(onClickListener);
    }

    public final void setOnTipBarClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToastTipBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void setActionText(@StringRes int i11) {
        String string = getContext().getString(i11);
        kotlin.jvm.internal.j.g(string, "context.getString(resId)");
        setActionTextWithUnderline(string);
    }

    public final void setMessage(@StringRes int i11) {
        this.mMessageTv.setText(i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToastTipBarView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f64040k = new LinkedHashMap();
        this.TYPE_DISMISS = 1;
        this.mIsUnderline = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_toast_tip_bar, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.root);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.root)");
        this.mRootView = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.tv_text);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.tv_text)");
        this.mMessageTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.tv_action);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.tv_action)");
        this.mActionTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.iv_arrow_right);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.iv_arrow_right)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.mArrowRightIv = imageView;
        View viewFindViewById5 = viewInflate.findViewById(R.id.iv_arrow_left);
        kotlin.jvm.internal.j.g(viewFindViewById5, "findViewById(R.id.iv_arrow_left)");
        ImageView imageView2 = (ImageView) viewFindViewById5;
        this.mArrowLeftIv = imageView2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ToastTipBarView);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setMessage(typedArrayObtainStyledAttributes.getString(6));
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setActionText(typedArrayObtainStyledAttributes.getString(2));
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setActionTextColor(typedArrayObtainStyledAttributes.getColor(3, context.getResources().getColor(R.color.common_iot_main_blue)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            imageView.setImageResource(typedArrayObtainStyledAttributes.getResourceId(0, 2131231839));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            imageView2.setImageResource(typedArrayObtainStyledAttributes.getResourceId(1, 2131231839));
        }
        setArrowRightColor(typedArrayObtainStyledAttributes.getColor(4, -1));
        setArrowRightVisible(typedArrayObtainStyledAttributes.getBoolean(5, false));
        typedArrayObtainStyledAttributes.recycle();
        this.mHandler = new a(Looper.getMainLooper());
        c();
    }

    public /* synthetic */ ToastTipBarView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
