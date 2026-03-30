package com.tplink.libtprobotmaprender.widget;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import pf0.j;

/* JADX INFO: compiled from: TPRobotMapView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TPRobotMapView$prepareDrawRobotMap$1 extends Lambda implements yf0.a<j> {
    final /* synthetic */ TPRobotMapView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TPRobotMapView$prepareDrawRobotMap$1(TPRobotMapView tPRobotMapView) {
        super(0);
        this.this$0 = tPRobotMapView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TPRobotMapView this$0, RobotMapDrawableBean robotMap) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(robotMap, "$robotMap");
        Bitmap bitmap = this$0.mTmpBgBitmap;
        if (bitmap != null) {
            int i11 = robotMap.Y().x * this$0.mCoordinateUnitSize;
            int i12 = robotMap.Y().y * this$0.mCoordinateUnitSize;
            float f11 = this$0.mMapBgBitmapMargin;
            this$0.mTrashMapBgBitmap = this$0.mMapBgBitmap;
            this$0.mMapBgBitmapSrcRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
            float f12 = i11;
            float f13 = i12;
            this$0.mMapBgBitmapDstRect.set(f12 - f11, f13 - f11, (f12 + (bitmap.getWidth() / this$0.mCompressRatio)) - f11, (f13 + (bitmap.getHeight() / this$0.mCompressRatio)) - f11);
            this$0.mMapBgBitmap = bitmap;
            this$0.invalidate();
            va0.b.f91293a.c("TPRobotMapView", "prepareDrawRobotMap done!");
        }
    }

    @Override // yf0.a
    public /* bridge */ /* synthetic */ j invoke() {
        invoke2();
        return j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final RobotMapDrawableBean robotMapDrawableBean = this.this$0.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            final TPRobotMapView tPRobotMapView = this.this$0;
            va0.b bVar = va0.b.f91293a;
            bVar.c("TPRobotMapView", "prepareDrawRobotMap...");
            int iV0 = (robotMapDrawableBean.v0() * tPRobotMapView.mCoordinateUnitSize) + (tPRobotMapView.mMapBgBitmapMargin * 2);
            int iJ = (robotMapDrawableBean.J() * tPRobotMapView.mCoordinateUnitSize) + (tPRobotMapView.mMapBgBitmapMargin * 2);
            tPRobotMapView.mCompressRatio = (iV0 * iJ) * 2 > 10485760 ? (float) Math.sqrt(10485760 / (r6 * 2.0f)) : 1.0f;
            bVar.c("TPRobotMapView", "prepareDrawRobotMap: \n bitmapWidth = " + iV0 + "  bitmapHeight = " + iJ + " \n mCompressRatio = " + tPRobotMapView.mCompressRatio);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (((float) iV0) * tPRobotMapView.mCompressRatio), (int) (((float) iJ) * tPRobotMapView.mCompressRatio), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            tPRobotMapView.h0(robotMapDrawableBean, canvas);
            tPRobotMapView.T(robotMapDrawableBean, canvas);
            tPRobotMapView.Z(robotMapDrawableBean, canvas);
            tPRobotMapView.post(new Runnable() { // from class: com.tplink.libtprobotmaprender.widget.e
                @Override // java.lang.Runnable
                public final void run() {
                    TPRobotMapView$prepareDrawRobotMap$1.b(tPRobotMapView, robotMapDrawableBean);
                }
            });
            tPRobotMapView.mTmpBgBitmap = bitmapCreateBitmap;
        }
    }
}
