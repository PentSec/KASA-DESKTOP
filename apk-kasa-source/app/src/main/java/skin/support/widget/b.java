package skin.support.widget;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import fl0.d;

/* JADX INFO: compiled from: SkinCompatProgressBarHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class b extends il0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProgressBar f89326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f89327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89328c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89329d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f89330e = 0;

    b(ProgressBar progressBar) {
        this.f89326a = progressBar;
    }

    private int c(int i11) {
        if (i11 == dl0.c.abc_ratingbar_material) {
            return 0;
        }
        return il0.b.a(i11);
    }

    private Shape d() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    private Drawable f(Drawable drawable, boolean z11) {
        if (hl0.a.d(drawable)) {
            Drawable drawableB = hl0.a.b(drawable);
            if (drawableB != null) {
                hl0.a.f(drawable, f(drawableB, z11));
            }
        } else if (hl0.a.c(drawable)) {
            Drawable drawableA = hl0.a.a(drawable);
            if (drawableA != null) {
                hl0.a.e(drawable, f(drawableA, z11));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i11 = 0; i11 < numberOfLayers; i11++) {
                    int id2 = layerDrawable.getId(i11);
                    drawableArr[i11] = f(layerDrawable.getDrawable(i11), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i12 = 0; i12 < numberOfLayers; i12++) {
                    layerDrawable2.setId(i12, layerDrawable.getId(i12));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f89327b == null) {
                    this.f89327b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(d());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z11 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    private Drawable g(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i11 = 0; i11 < numberOfFrames; i11++) {
            Drawable drawableF = f(animationDrawable.getFrame(i11), true);
            drawableF.setLevel(10000);
            animationDrawable2.addFrame(drawableF, animationDrawable.getDuration(i11));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    public void b() {
        int iA = il0.b.a(this.f89328c);
        this.f89328c = iA;
        if (iA != 0) {
            Drawable drawableD = d.d(this.f89326a.getContext(), this.f89328c);
            drawableD.setBounds(this.f89326a.getIndeterminateDrawable().getBounds());
            this.f89326a.setIndeterminateDrawable(g(drawableD));
        }
        int iC = c(this.f89329d);
        this.f89329d = iC;
        if (iC != 0) {
            this.f89326a.setProgressDrawable(f(d.d(this.f89326a.getContext(), this.f89329d), false));
        }
        int iA2 = il0.b.a(this.f89330e);
        this.f89330e = iA2;
        if (iA2 != 0) {
            ProgressBar progressBar = this.f89326a;
            progressBar.setIndeterminateTintList(d.b(progressBar.getContext(), this.f89330e));
        }
    }

    void e(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f89326a.getContext().obtainStyledAttributes(attributeSet, dl0.d.SkinCompatProgressBar, i11, 0);
        this.f89328c = typedArrayObtainStyledAttributes.getResourceId(dl0.d.SkinCompatProgressBar_android_indeterminateDrawable, 0);
        this.f89329d = typedArrayObtainStyledAttributes.getResourceId(dl0.d.SkinCompatProgressBar_android_progressDrawable, 0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = this.f89326a.getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.indeterminateTint}, i11, 0);
        this.f89330e = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        typedArrayObtainStyledAttributes2.recycle();
        b();
    }
}
