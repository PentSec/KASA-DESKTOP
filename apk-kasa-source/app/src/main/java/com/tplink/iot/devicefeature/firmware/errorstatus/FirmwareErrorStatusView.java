package com.tplink.iot.devicefeature.firmware.errorstatus;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: FirmwareErrorStatusView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0014B'\b\u0007\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016J\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fR\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u00060"}, d2 = {"Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "", "isChecking", "Lpf0/j;", "c", "d", "Landroid/view/View;", "v", "onClick", "e", "", "radius", "setCardRadius", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView$a;", "callback", "setCallback", "Landroid/view/animation/Animation;", "kotlin.jvm.PlatformType", "a", "Landroid/view/animation/Animation;", "mRotateAnimation", "b", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView$a;", "mCallback", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "tvRestart", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "ivRefresh", "ivChecking", "f", "Landroid/view/View;", "llChecking", "Landroidx/cardview/widget/CardView;", "g", "Landroidx/cardview/widget/CardView;", "rootView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FirmwareErrorStatusView extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Animation mRotateAnimation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView tvRestart;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ImageView ivRefresh;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ImageView ivChecking;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private View llChecking;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private CardView rootView;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f39404i;

    /* JADX INFO: compiled from: FirmwareErrorStatusView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView$a;", "", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirmwareErrorStatusView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(FirmwareErrorStatusView this$0) {
        j.h(this$0, "this$0");
        a aVar = this$0.mCallback;
        if (aVar != null) {
            aVar.a();
        }
    }

    private final void c(boolean z11) {
        View view = this.llChecking;
        if (view != null) {
            view.setVisibility(!z11 ? 8 : 0);
        }
        ImageView imageView = this.ivChecking;
        if (imageView != null) {
            imageView.setVisibility(!z11 ? 8 : 0);
        }
        ImageView imageView2 = this.ivRefresh;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(z11 ? 8 : 0);
    }

    private final void d() {
        c(true);
        ImageView imageView = this.ivChecking;
        if (imageView != null) {
            imageView.startAnimation(this.mRotateAnimation);
        }
        a aVar = this.mCallback;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void e() {
        ImageView imageView = this.ivChecking;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        c(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        if (v11.getId() == R.id.iv_refresh) {
            d();
        }
    }

    public final void setCallback(a callback) {
        j.h(callback, "callback");
        this.mCallback = callback;
    }

    public final void setCardRadius(float f11) {
        CardView cardView = this.rootView;
        if (cardView == null) {
            return;
        }
        cardView.setRadius(f11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirmwareErrorStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareErrorStatusView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f39404i = new LinkedHashMap();
        this.mRotateAnimation = AnimationUtils.loadAnimation(context, R.anim.anim_common_roate);
        View viewInflate = View.inflate(context, m.i() ? R.layout.view_firmware_error_status_kasaui : R.layout.view_firmware_error_status, this);
        j.g(viewInflate, "inflate(\n            con…           this\n        )");
        this.rootView = (CardView) viewInflate.findViewById(R.id.cv_firmware_error);
        this.tvRestart = (TextView) viewInflate.findViewById(R.id.tv_restart);
        this.ivChecking = (ImageView) viewInflate.findViewById(R.id.iv_checking);
        this.ivRefresh = (ImageView) viewInflate.findViewById(R.id.iv_refresh);
        this.llChecking = viewInflate.findViewById(R.id.ll_checking);
        w0.o(this.tvRestart, context.getString(R.string.how_to_restart_device), ContextCompat.getColor(context, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.d
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                FirmwareErrorStatusView.b(this.f39415a);
            }
        });
        ImageView imageView = this.ivRefresh;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
    }

    public /* synthetic */ FirmwareErrorStatusView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
