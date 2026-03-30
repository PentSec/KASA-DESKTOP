package com.tplink.libbaseui.base.view.autooff;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.databinding.LayoutAutoOffCountdownBinding;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import rz.e;

/* JADX INFO: compiled from: AutoOffCountdownLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u000f\u0012B'\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\u0004R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\b\u0018\u00010\u0015R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006 "}, d2 = {"Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout;", "Landroid/widget/FrameLayout;", "", "seconds", "Lpf0/j;", "setCountdownTimeText", "e", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout$a;", "callback", "setCallback", "", "millisInFuture", "f", "g", "Lcom/tplink/libbaseui/databinding/LayoutAutoOffCountdownBinding;", "a", "Lcom/tplink/libbaseui/databinding/LayoutAutoOffCountdownBinding;", "mBinding", "b", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout$a;", "mCallback", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout$b;", "c", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout$b;", "mCountdownTimer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoOffCountdownLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutAutoOffCountdownBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b mCountdownTimer;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f64296d;

    /* JADX INFO: compiled from: AutoOffCountdownLayout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout$a;", "", "Lpf0/j;", "G0", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void G0();
    }

    /* JADX INFO: compiled from: AutoOffCountdownLayout.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout$b;", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "Lpf0/j;", "onTick", "onFinish", "millisInFuture", "<init>", "(Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout;J)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class b extends CountDownTimer {
        public b(long j11) {
            super(j11, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            AutoOffCountdownLayout.this.setCountdownTimeText(0);
            AutoOffCountdownLayout.this.e();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            AutoOffCountdownLayout.this.setCountdownTimeText(com.tplink.libbaseui.base.utils.a.d(j11));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoOffCountdownLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AutoOffCountdownLayout this$0, View view) {
        j.h(this$0, "this$0");
        a aVar = this$0.mCallback;
        if (aVar != null) {
            aVar.G0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        b bVar = this.mCountdownTimer;
        if (bVar != null) {
            bVar.cancel();
            this.mCountdownTimer = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCountdownTimeText(int i11) {
        String str = String.format("%02d : %02d : %02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 3600), Integer.valueOf((i11 % 3600) / 60), Integer.valueOf(i11 % 60)}, 3));
        j.g(str, "format(this, *args)");
        this.mBinding.f65320c.setText(str);
    }

    public final void f(long j11) {
        e();
        b bVar = new b(j11);
        bVar.start();
        this.mCountdownTimer = bVar;
    }

    public final void g() {
        e();
        setCountdownTimeText(0);
    }

    public final void setCallback(a callback) {
        j.h(callback, "callback");
        this.mCallback = callback;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoOffCountdownLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoOffCountdownLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f64296d = new LinkedHashMap();
        LayoutAutoOffCountdownBinding layoutAutoOffCountdownBindingD = LayoutAutoOffCountdownBinding.d(LayoutInflater.from(context), this, true);
        j.g(layoutAutoOffCountdownBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = layoutAutoOffCountdownBindingD;
        layoutAutoOffCountdownBindingD.f65319b.setOnClickListener(new View.OnClickListener() { // from class: o00.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutoOffCountdownLayout.b(this.f83774a, view);
            }
        });
        if (m.i()) {
            layoutAutoOffCountdownBindingD.f65318a.setBackgroundColor(-1);
            layoutAutoOffCountdownBindingD.f65319b.setBackgroundResource(e.auto_off_countdown_bg);
            setBackgroundColor(-1);
        }
    }

    public /* synthetic */ AutoOffCountdownLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
