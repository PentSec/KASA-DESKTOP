package u00;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ElasticScaleEffectHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b&\u0018\u00002\u00020\u0001:\u0001\tB!\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&J$\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0004R\u001a\u0010\u0013\u001a\u00020\u000f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u001a8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\"\u0010 \u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$¨\u0006("}, d2 = {"Lu00/a;", "", "Lpf0/j;", "i", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "e", "", "rawFactor", "a", "h", "value", "min", "max", "f", "Landroid/view/View;", "Landroid/view/View;", "d", "()Landroid/view/View;", "mView", "Lu00/a$a;", "b", "Lu00/a$a;", "c", "()Lu00/a$a;", "mFactors", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect;", "()Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect;", "mElasticScaleEffect", "", "Z", "isEnabled", "()Z", "setEnabled", "(Z)V", "F", "mRawFactor", "<init>", "(Landroid/view/View;Lu00/a$a;Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect;)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View mView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0742a mFactors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ElasticScaleEffect mElasticScaleEffect;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float mRawFactor;

    /* JADX INFO: renamed from: u00.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ElasticScaleEffectHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&R\u0014\u0010\u0006\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\u000b"}, d2 = {"Lu00/a$a;", "", "", "getCurrentRawFactor", "getUpperLimitFactor", "()F", "upperLimitFactor", "getLowerLimitFactor", "lowerLimitFactor", "getMaxEffectFactor", "maxEffectFactor", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface InterfaceC0742a {

        /* JADX INFO: renamed from: u00.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ElasticScaleEffectHelper.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class C0743a {
            public static float a(InterfaceC0742a interfaceC0742a) {
                return 0.0f;
            }

            public static float b(InterfaceC0742a interfaceC0742a) {
                return 0.5f;
            }

            public static float c(InterfaceC0742a interfaceC0742a) {
                return 1.0f;
            }
        }

        float getCurrentRawFactor();

        float getLowerLimitFactor();

        float getMaxEffectFactor();

        float getUpperLimitFactor();
    }

    public a(View mView, InterfaceC0742a mFactors, ElasticScaleEffect mElasticScaleEffect) {
        j.h(mView, "mView");
        j.h(mFactors, "mFactors");
        j.h(mElasticScaleEffect, "mElasticScaleEffect");
        this.mView = mView;
        this.mFactors = mFactors;
        this.mElasticScaleEffect = mElasticScaleEffect;
        this.isEnabled = true;
    }

    public static /* synthetic */ float g(a aVar, float f11, float f12, float f13, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitFloatRange");
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f13 = 1.0f;
        }
        return aVar.f(f11, f12, f13);
    }

    private final void i() {
        this.mRawFactor = this.mFactors.getCurrentRawFactor();
    }

    public abstract void a(float f11);

    /* JADX INFO: renamed from: b, reason: from getter */
    protected final ElasticScaleEffect getMElasticScaleEffect() {
        return this.mElasticScaleEffect;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    protected final InterfaceC0742a getMFactors() {
        return this.mFactors;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    protected final View getMView() {
        return this.mView;
    }

    public final void e(MotionEvent event) {
        j.h(event, "event");
        if (this.isEnabled) {
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                i();
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    i();
                    a(this.mRawFactor);
                    return;
                } else if (actionMasked != 3) {
                    return;
                }
            }
            i();
            h(this.mRawFactor);
        }
    }

    protected final float f(float value, float min, float max) {
        return Math.max(min, Math.min(value, max));
    }

    public abstract void h(float f11);
}
