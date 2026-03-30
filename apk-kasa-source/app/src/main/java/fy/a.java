package fy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MultiRowIconDrawable.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b?\u0010@J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\u0014\u0010\r\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0016\u0010 \u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0016\u0010%\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0016\u0010'\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0016\u0010)\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001dR\u0016\u0010+\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001dR\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001c\u00105\u001a\b\u0012\u0004\u0012\u0002030,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010/R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u00020\u0003*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010=¨\u0006A"}, d2 = {"Lfy/a;", "Landroid/graphics/drawable/Drawable;", "", "", "iconResIds", "Lpf0/j;", "e", "f", "g", "c", "Landroid/widget/ImageView;", "imageView", "a", "d", "Landroid/graphics/Canvas;", "canvas", "draw", "getIntrinsicWidth", "getIntrinsicHeight", AppEnvironment.ALPHA, "setAlpha", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "getOpacity", "Landroid/content/Context;", "Landroid/content/Context;", "mContext", "b", "I", "mStartSpace", "mEndSpace", "mTopSpace", "mBottomSpace", "mHorizontalIconSpace", "mVerticalIconSpace", "h", "mIconWidth", "i", "mIconHeight", "j", "mTotalWidth", "k", "mTotalHeight", "", "Landroid/graphics/Bitmap;", "l", "Ljava/util/List;", "mIcons", "m", "mToRecycledIcons", "Landroid/graphics/Rect;", "n", "mIconRects", "Landroid/graphics/Paint;", "o", "Landroid/graphics/Paint;", "mIconPaint", "p", "Landroid/widget/ImageView;", "mImageView", "(I)I", "dp", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mStartSpace;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mEndSpace;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mTopSpace;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mBottomSpace;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mHorizontalIconSpace;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mVerticalIconSpace;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int mIconWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mIconHeight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int mTotalWidth;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mTotalHeight;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final List<Bitmap> mIcons;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final List<Bitmap> mToRecycledIcons;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private List<Rect> mIconRects;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Paint mIconPaint;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private ImageView mImageView;

    public a(Context mContext, List<Integer> iconResIds) {
        j.h(mContext, "mContext");
        j.h(iconResIds, "iconResIds");
        this.mContext = mContext;
        this.mHorizontalIconSpace = b(8);
        this.mVerticalIconSpace = b(8);
        this.mIconWidth = b(24);
        this.mIconHeight = b(24);
        this.mIcons = new ArrayList();
        this.mToRecycledIcons = new ArrayList();
        this.mIconRects = new ArrayList();
        this.mIconPaint = new Paint(1);
        e(iconResIds);
    }

    private final int b(int i11) {
        return wb0.a.a(this.mContext, i11);
    }

    private final void c() {
        if (!this.mToRecycledIcons.isEmpty()) {
            Iterator<T> it = this.mToRecycledIcons.iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            this.mToRecycledIcons.clear();
        }
    }

    private final void e(List<Integer> list) {
        this.mToRecycledIcons.addAll(this.mIcons);
        this.mIcons.clear();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            try {
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), iIntValue);
                if (bitmapDecodeResource == null) {
                    Drawable drawable = ContextCompat.getDrawable(this.mContext, iIntValue);
                    bitmapDecodeResource = drawable != null ? DrawableKt.toBitmap$default(drawable, 0, 0, null, 7, null) : null;
                }
                if (bitmapDecodeResource != null) {
                    List<Bitmap> list2 = this.mIcons;
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, this.mIconWidth, this.mIconHeight, true);
                    j.g(bitmapCreateScaledBitmap, "createScaledBitmap(it, m…Width, mIconHeight, true)");
                    list2.add(bitmapCreateScaledBitmap);
                }
            } catch (Exception e11) {
                qb0.a.g("MultiRowIconDrawable", e11, "resolve icon failed.", new Object[0]);
            }
        }
        f();
    }

    private final void f() {
        int i11 = (this.mTotalWidth - this.mStartSpace) - this.mEndSpace;
        int i12 = this.mHorizontalIconSpace;
        int i13 = (int) ((i11 + i12) / (i12 + this.mIconWidth));
        if (i13 < 0) {
            i13 = 0;
        }
        int size = i13 > 0 ? (this.mIcons.size() / i13) + (this.mIcons.size() % i13 == 0 ? 0 : 1) : 0;
        this.mTotalHeight = this.mTopSpace + this.mBottomSpace + (this.mVerticalIconSpace * (size - 1)) + (this.mIconHeight * size);
        ImageView imageView = this.mImageView;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = this.mTotalHeight;
            imageView.setLayoutParams(layoutParams);
        }
        int iMax = Math.max(i13 * size, this.mIcons.size());
        ArrayList arrayList = new ArrayList(iMax);
        for (int i14 = 0; i14 < iMax; i14++) {
            arrayList.add(new Rect());
        }
        for (int i15 = 0; i15 < size; i15++) {
            int i16 = this.mStartSpace;
            int i17 = this.mTopSpace + ((this.mIconHeight + this.mVerticalIconSpace) * i15);
            for (int i18 = 0; i18 < i13; i18++) {
                int i19 = ((this.mIconWidth + this.mHorizontalIconSpace) * i18) + i16;
                arrayList.set((i13 * i15) + i18, new Rect(i19, i17, this.mIconWidth + i19, this.mIconHeight + i17));
            }
        }
        this.mIconRects.clear();
        this.mIconRects.addAll(arrayList);
    }

    private final void g() {
        if (this.mTotalWidth == 0) {
            ImageView imageView = this.mImageView;
            int measuredWidth = imageView != null ? imageView.getMeasuredWidth() : 0;
            this.mTotalWidth = measuredWidth;
            if (measuredWidth != 0) {
                f();
            }
        }
    }

    public final void a(ImageView imageView) {
        j.h(imageView, "imageView");
        this.mTotalWidth = imageView.getMeasuredWidth();
        imageView.setImageDrawable(this);
        this.mImageView = imageView;
    }

    public final void d(List<Integer> iconResIds) {
        j.h(iconResIds, "iconResIds");
        e(iconResIds);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        j.h(canvas, "canvas");
        c();
        g();
        setBounds(0, 0, this.mTotalWidth, this.mTotalHeight);
        int size = this.mIcons.size();
        for (int i11 = 0; i11 < size; i11++) {
            Rect rect = this.mIconRects.get(i11);
            canvas.drawBitmap(this.mIcons.get(i11), rect.left, rect.top, this.mIconPaint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i11 = this.mTotalHeight;
        if (i11 > 0) {
            return i11;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i11 = this.mTotalWidth;
        if (i11 > 0) {
            return i11;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }
}
