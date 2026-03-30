package vb;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.tplink.hellotp.util.a0;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraScreenshotUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ0\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\u0004R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lvb/t;", "", "Landroid/app/Dialog;", "dialog", "Lpf0/j;", "e", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "bitmap", "", "f", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "initialPosition", "Landroid/view/View;", "anchor", "isPortraitView", "g", "d", "b", "Landroid/app/Dialog;", "mScreenshotDialog", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f91352a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static Dialog mScreenshotDialog;

    /* JADX INFO: compiled from: CameraScreenshotUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"vb/t$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f91354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Dialog f91355b;

        a(Activity activity, Dialog dialog) {
            this.f91354a = activity;
            this.f91355b = dialog;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.j.h(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.j.h(animation, "animation");
            try {
                try {
                    Activity activity = this.f91354a;
                    Dialog dialog = this.f91355b;
                    if (activity != null && dialog != null && dialog.isShowing() && !activity.isFinishing()) {
                        dialog.dismiss();
                    }
                } catch (Exception e11) {
                    qb0.a.d("CameraScreenshotUtils", Log.getStackTraceString(e11));
                }
            } finally {
                t.mScreenshotDialog = null;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            kotlin.jvm.internal.j.h(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.j.h(animation, "animation");
        }
    }

    private t() {
    }

    private final void e(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
        window.setFlags(8, 8);
        window.setLayout(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(final ImageView ivScreenShot, Bitmap bitmap, boolean z11, Rect initialPosition, int i11, Rect frame, final float f11, final int i12, final int i13, Activity activity, Dialog screenshotDialog, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(ivScreenShot, "$ivScreenShot");
        kotlin.jvm.internal.j.h(bitmap, "$bitmap");
        kotlin.jvm.internal.j.h(initialPosition, "$initialPosition");
        kotlin.jvm.internal.j.h(frame, "$frame");
        kotlin.jvm.internal.j.h(activity, "$activity");
        kotlin.jvm.internal.j.h(screenshotDialog, "$screenshotDialog");
        ivScreenShot.setImageBitmap(bitmap);
        ViewGroup.LayoutParams layoutParams = ivScreenShot.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (z11) {
            marginLayoutParams.topMargin = initialPosition.top - i11;
            marginLayoutParams.leftMargin = initialPosition.left;
        } else {
            marginLayoutParams.topMargin = initialPosition.top;
            marginLayoutParams.leftMargin = initialPosition.left - frame.left;
        }
        marginLayoutParams.height = initialPosition.height();
        marginLayoutParams.width = initialPosition.width();
        ivScreenShot.setLayoutParams(marginLayoutParams);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vb.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                t.i(ivScreenShot, f11, i12, i13, valueAnimator);
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(ivScreenShot, AppEnvironment.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfFloat).before(objectAnimatorOfFloat);
        animatorSet.addListener(new a(activity, screenshotDialog));
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ImageView ivScreenShot, float f11, int i11, int i12, ValueAnimator animation) {
        kotlin.jvm.internal.j.h(ivScreenShot, "$ivScreenShot");
        kotlin.jvm.internal.j.h(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f12 = (f11 * fFloatValue) + (1 - fFloatValue);
        ivScreenShot.setScaleX(f12);
        ivScreenShot.setScaleY(f12);
        ivScreenShot.setTranslationX(i11 * fFloatValue);
        ivScreenShot.setTranslationY(i12 * fFloatValue);
    }

    public final void d() {
        Dialog dialog;
        try {
            Dialog dialog2 = mScreenshotDialog;
            boolean z11 = false;
            if (dialog2 != null && dialog2.isShowing()) {
                z11 = true;
            }
            if (!z11 || (dialog = mScreenshotDialog) == null) {
                return;
            }
            dialog.dismiss();
        } catch (IllegalArgumentException e11) {
            qb0.a.d("CameraScreenshotUtils", Log.getStackTraceString(e11));
        }
    }

    public final boolean f(Context context, Bitmap bitmap) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(bitmap, "bitmap");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", String.valueOf(System.currentTimeMillis()));
            contentValues.put("mime_type", "image/jpeg");
            Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            OutputStream outputStreamOpenOutputStream = uriInsert != null ? context.getContentResolver().openOutputStream(uriInsert) : null;
            if (outputStreamOpenOutputStream != null) {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.flush();
                outputStreamOpenOutputStream.close();
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public final void g(final Activity activity, final Bitmap bitmap, final Rect initialPosition, View view, final boolean z11) {
        int iWidth;
        final int height;
        kotlin.jvm.internal.j.h(activity, "activity");
        kotlin.jvm.internal.j.h(bitmap, "bitmap");
        kotlin.jvm.internal.j.h(initialPosition, "initialPosition");
        final Dialog dialog = new Dialog(activity, u7.q.LiveDragDialog);
        mScreenshotDialog = dialog;
        dialog.setContentView(u7.j.dialog_screen_shot);
        f91352a.e(dialog);
        View viewFindViewById = dialog.findViewById(u7.i.screen_shot);
        kotlin.jvm.internal.j.g(viewFindViewById, "screenshotDialog.findViewById(R.id.screen_shot)");
        final ImageView imageView = (ImageView) viewFindViewById;
        imageView.setPivotX(0.0f);
        imageView.setPivotX(0.0f);
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
        kotlin.jvm.internal.j.g(window, "screenshotDialog.window ?: return");
        window.setDimAmount(0.2f);
        final Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        final int i11 = rect.top;
        int[] iArr = new int[2];
        if (z11) {
            if (view != null) {
                view.getLocationOnScreen(iArr);
            }
            iWidth = ((iArr[0] - initialPosition.left) + ((view != null ? view.getWidth() : 0) / 2)) - ((int) ((initialPosition.width() * 0.25f) / 2));
            height = ((iArr[1] - initialPosition.top) - ((int) (initialPosition.height() * 0.25f))) - a0.e(8);
        } else {
            if (view != null) {
                view.getLocationOnScreen(iArr);
            }
            iWidth = ((iArr[0] - initialPosition.left) - ((int) (initialPosition.width() * 0.25f))) - a0.e(16);
            height = ((iArr[1] - initialPosition.top) + ((view != null ? view.getHeight() : 0) / 2)) - (((int) (initialPosition.height() * 0.25f)) / 2);
        }
        final int i12 = iWidth;
        final float f11 = 0.25f;
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: vb.r
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                t.h(imageView, bitmap, z11, initialPosition, i11, rect, f11, i12, height, activity, dialog, dialogInterface);
            }
        });
        dialog.show();
    }
}
