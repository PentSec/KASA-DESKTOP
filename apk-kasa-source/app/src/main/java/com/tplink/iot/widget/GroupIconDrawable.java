package com.tplink.iot.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GroupIconDrawable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u00105\u001a\u00020\u0016¢\u0006\u0004\b6\u00107B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u00108\u001a\u00020\u001a¢\u0006\u0004\b6\u00109J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00104\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b \u00103¨\u0006:"}, d2 = {"Lcom/tplink/iot/widget/GroupIconDrawable;", "Landroid/graphics/drawable/Drawable;", "Lpf0/j;", "f", "Landroid/content/Context;", "context", "", "vectorDrawableId", "Landroid/graphics/Bitmap;", "d", "Landroid/graphics/Canvas;", "canvas", "draw", AppEnvironment.ALPHA, "setAlpha", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "getOpacity", "a", "Landroid/content/Context;", "mContext", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/group/GroupBean;", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/group/GroupBean;", "mGroupBean", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "c", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "mGroupInfo", "I", "addDeviceFragmentImageViewWidth", "e", "homeFragmentImageViewWidth", "mWidth", "", "g", "F", "mPadding", "Landroid/graphics/Paint;", "h", "Landroid/graphics/Paint;", "mBackgroundPaint", "i", "mIconPaint", "", "j", "Ljava/util/List;", "mIcons", "k", "Lpf0/f;", "()F", "scale", "groupBean", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/IoTNetwork/bean/group/GroupBean;)V", "groupInfo", "(Landroid/content/Context;Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupIconDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private GroupBean mGroupBean;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private GroupInfo mGroupInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int addDeviceFragmentImageViewWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int homeFragmentImageViewWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float mPadding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Paint mBackgroundPaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint mIconPaint;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final List<Bitmap> mIcons;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f scale;

    public GroupIconDrawable(Context context, GroupBean groupBean) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(groupBean, "groupBean");
        this.addDeviceFragmentImageViewWidth = 48;
        this.homeFragmentImageViewWidth = 36;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mBackgroundPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.mIconPaint = paint2;
        this.mIcons = new ArrayList();
        this.scale = kotlin.b.b(new yf0.a<Float>() { // from class: com.tplink.iot.widget.GroupIconDrawable$scale$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Float invoke() {
                return Float.valueOf(((this.this$0.mGroupBean == null ? this.this$0.addDeviceFragmentImageViewWidth : this.this$0.homeFragmentImageViewWidth) / 3.0f) / 36);
            }
        });
        this.mContext = context;
        this.mGroupBean = groupBean;
        GroupInfo groupInfo = groupBean.getGroupInfo();
        kotlin.jvm.internal.j.g(groupInfo, "groupBean.groupInfo");
        this.mGroupInfo = groupInfo;
        f();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final Bitmap d(Context context, int vectorDrawableId) {
        if (!m.i()) {
            return BitmapFactory.decodeResource(context.getResources(), vectorDrawableId);
        }
        Drawable drawable = context.getDrawable(vectorDrawableId);
        kotlin.jvm.internal.j.e(drawable);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth() / 2, drawable.getIntrinsicHeight() / 2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private final float e() {
        return ((Number) this.scale.getValue()).floatValue();
    }

    private final void f() {
        int iA = a30.d.a(this.mGroupBean == null ? this.addDeviceFragmentImageViewWidth : this.homeFragmentImageViewWidth, this.mContext);
        this.mWidth = iA;
        this.mPadding = iA / 6.0f;
        if (this.mGroupInfo.getThingNames() != null) {
            for (nt.g gVar : t.e(this.mGroupInfo)) {
                if (gVar instanceof LocalDeviceBean) {
                    Context context = this.mContext;
                    Bitmap bitmapD = d(context, q.l(context, ((LocalDeviceBean) gVar).g()));
                    if (bitmapD != null) {
                        List<Bitmap> list = this.mIcons;
                        int width = bitmapD.getWidth();
                        int height = bitmapD.getHeight();
                        Matrix matrix = new Matrix();
                        matrix.postScale(e(), e());
                        pf0.j jVar = pf0.j.f86523a;
                        list.add(Bitmap.createBitmap(bitmapD, 0, 0, width, height, matrix, true));
                    }
                }
            }
        }
        Paint paint = this.mBackgroundPaint;
        GroupBean groupBean = this.mGroupBean;
        paint.setColor(groupBean != null ? (groupBean.isOnline() || groupBean.isPartOffline()) ? ContextCompat.getColor(this.mContext, R.color.common_iot_main_blue) : groupBean.isOffLine() ? ContextCompat.getColor(this.mContext, R.color.common_white) : (groupBean.isEmpty() || this.mIcons.isEmpty()) ? 0 : ContextCompat.getColor(this.mContext, R.color.common_iot_main_blue) : ContextCompat.getColor(this.mContext, R.color.color_F5F7FA));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmapDecodeResource;
        kotlin.jvm.internal.j.h(canvas, "canvas");
        int i11 = this.mWidth;
        int i12 = 0;
        setBounds(0, 0, i11, i11);
        int i13 = this.mWidth;
        float f11 = this.mPadding;
        canvas.drawRoundRect(0.0f, 0.0f, i13, i13, f11, f11, this.mBackgroundPaint);
        int size = this.mIcons.size();
        while (i12 < size) {
            if (this.mIcons.get(i12) == null) {
                return;
            }
            Bitmap bitmap = this.mIcons.get(i12);
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (i12 == 0 || i12 == 2) ? this.mPadding : this.mWidth / 2.0f, (i12 == 0 || i12 == 1) ? this.mPadding : this.mWidth / 2.0f, this.mIconPaint);
            }
            i12++;
        }
        if (this.mGroupBean == null && this.mIcons.isEmpty() && (bitmapDecodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), R.mipmap.bulb_dis_on)) != null) {
            canvas.drawBitmap(bitmapDecodeResource, (this.mWidth - bitmapDecodeResource.getWidth()) / 2.0f, (this.mWidth - bitmapDecodeResource.getHeight()) / 2.0f, this.mIconPaint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.mBackgroundPaint.setAlpha(i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mBackgroundPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public GroupIconDrawable(Context context, GroupInfo groupInfo) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(groupInfo, "groupInfo");
        this.addDeviceFragmentImageViewWidth = 48;
        this.homeFragmentImageViewWidth = 36;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mBackgroundPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.mIconPaint = paint2;
        this.mIcons = new ArrayList();
        this.scale = kotlin.b.b(new yf0.a<Float>() { // from class: com.tplink.iot.widget.GroupIconDrawable$scale$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Float invoke() {
                return Float.valueOf(((this.this$0.mGroupBean == null ? this.this$0.addDeviceFragmentImageViewWidth : this.this$0.homeFragmentImageViewWidth) / 3.0f) / 36);
            }
        });
        this.mContext = context;
        this.mGroupInfo = groupInfo;
        f();
    }
}
