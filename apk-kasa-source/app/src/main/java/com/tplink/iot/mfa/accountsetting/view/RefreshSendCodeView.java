package com.tplink.iot.mfa.accountsetting.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RefreshSendCodeView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\fB\u0011\b\u0016\u0012\u0006\u0010$\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&B\u001b\b\u0016\u0012\u0006\u0010$\u001a\u00020\u000b\u0012\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b%\u0010)B#\b\u0016\u0012\u0006\u0010$\u001a\u00020\u000b\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b%\u0010+J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0014J\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0002J\b\u0010\n\u001a\u00020\u0002H\u0014R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0018\u0010#\u001a\u00060!R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"¨\u0006,"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/RefreshSendCodeView;", "Landroid/widget/LinearLayout;", "Lpf0/j;", "j", "", "getColor", "onFinishInflate", "i", "k", "l", "onDetachedFromWindow", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "refreshIv", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "refreshTv", "d", "I", "sendState", "e", "NORMAL", "f", "SENDING", "g", "COUNTING", "mResendCount", "Lcom/tplink/iot/mfa/accountsetting/view/RefreshSendCodeView$a;", "Lcom/tplink/iot/mfa/accountsetting/view/RefreshSendCodeView$a;", "resendRunnable", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RefreshSendCodeView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ImageView refreshIv;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView refreshTv;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int sendState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int SENDING;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int COUNTING;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mResendCount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final a resendRunnable;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f46222o;

    /* JADX INFO: compiled from: RefreshSendCodeView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/RefreshSendCodeView$a;", "Ljava/lang/Runnable;", "Lpf0/j;", "run", "<init>", "(Lcom/tplink/iot/mfa/accountsetting/view/RefreshSendCodeView;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RefreshSendCodeView refreshSendCodeView = RefreshSendCodeView.this;
            refreshSendCodeView.mResendCount--;
            if (RefreshSendCodeView.this.mResendCount < 1) {
                RefreshSendCodeView.this.setEnabled(true);
                RefreshSendCodeView refreshSendCodeView2 = RefreshSendCodeView.this;
                refreshSendCodeView2.sendState = refreshSendCodeView2.NORMAL;
                RefreshSendCodeView.this.j();
                return;
            }
            TextView textView = RefreshSendCodeView.this.refreshTv;
            if (textView == null) {
                kotlin.jvm.internal.j.y("refreshTv");
                textView = null;
            }
            textView.setText(RefreshSendCodeView.this.mContext.getString(R.string.text_resend_code_timer, Integer.valueOf(RefreshSendCodeView.this.mResendCount)));
            RefreshSendCodeView refreshSendCodeView3 = RefreshSendCodeView.this;
            refreshSendCodeView3.postDelayed(refreshSendCodeView3.resendRunnable, 1000L);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RefreshSendCodeView(Context context) {
        this(context, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final int getColor() {
        return com.tplink.libbaseui.base.core.m.i() ? ContextCompat.getColor(getContext(), R.color.common_iot_main_blue) : ContextCompat.getColor(getContext(), R.color.common_iot_purple);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        int i11 = this.sendState;
        TextView textView = null;
        if (i11 == this.NORMAL) {
            ImageView imageView = this.refreshIv;
            if (imageView == null) {
                kotlin.jvm.internal.j.y("refreshIv");
                imageView = null;
            }
            imageView.setVisibility(0);
            TextView textView2 = this.refreshTv;
            if (textView2 == null) {
                kotlin.jvm.internal.j.y("refreshTv");
                textView2 = null;
            }
            textView2.setText(this.mContext.getString(R.string.text_resend_code));
            TextView textView3 = this.refreshTv;
            if (textView3 == null) {
                kotlin.jvm.internal.j.y("refreshTv");
            } else {
                textView = textView3;
            }
            textView.setTextColor(getColor());
            return;
        }
        if (i11 != this.SENDING) {
            if (i11 == this.COUNTING) {
                ImageView imageView2 = this.refreshIv;
                if (imageView2 == null) {
                    kotlin.jvm.internal.j.y("refreshIv");
                    imageView2 = null;
                }
                imageView2.setVisibility(8);
                TextView textView4 = this.refreshTv;
                if (textView4 == null) {
                    kotlin.jvm.internal.j.y("refreshTv");
                } else {
                    textView = textView4;
                }
                textView.setTextColor(this.mContext.getResources().getColor(R.color.color_4D3C3C43));
                return;
            }
            return;
        }
        ImageView imageView3 = this.refreshIv;
        if (imageView3 == null) {
            kotlin.jvm.internal.j.y("refreshIv");
            imageView3 = null;
        }
        imageView3.setVisibility(8);
        TextView textView5 = this.refreshTv;
        if (textView5 == null) {
            kotlin.jvm.internal.j.y("refreshTv");
            textView5 = null;
        }
        textView5.setText(this.mContext.getString(R.string.text_resend_code));
        TextView textView6 = this.refreshTv;
        if (textView6 == null) {
            kotlin.jvm.internal.j.y("refreshTv");
        } else {
            textView = textView6;
        }
        textView.setTextColor(this.mContext.getResources().getColor(R.color.color_4D3C3C43));
    }

    public final void i() {
        setEnabled(true);
        this.sendState = this.NORMAL;
        j();
        removeCallbacks(this.resendRunnable);
    }

    public final void k() {
        setEnabled(false);
        this.sendState = this.SENDING;
        j();
    }

    public final void l() {
        setEnabled(false);
        this.mResendCount = 60;
        this.sendState = this.COUNTING;
        j();
        removeCallbacks(this.resendRunnable);
        post(this.resendRunnable);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.resendRunnable);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.iv_refresh);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.iv_refresh)");
        this.refreshIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tv_refresh);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.tv_refresh)");
        TextView textView = (TextView) viewFindViewById2;
        this.refreshTv = textView;
        ImageView imageView = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("refreshTv");
            textView = null;
        }
        textView.setTextColor(getColor());
        ImageView imageView2 = this.refreshIv;
        if (imageView2 == null) {
            kotlin.jvm.internal.j.y("refreshIv");
        } else {
            imageView = imageView2;
        }
        imageView.setImageTintList(ColorStateList.valueOf(getColor()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RefreshSendCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshSendCodeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f46222o = new LinkedHashMap();
        this.SENDING = 1;
        this.COUNTING = 2;
        this.mResendCount = 60;
        this.resendRunnable = new a();
        this.mContext = context;
        LayoutInflater.from(context).inflate(R.layout.view_refersh_resend_code, this);
    }
}
