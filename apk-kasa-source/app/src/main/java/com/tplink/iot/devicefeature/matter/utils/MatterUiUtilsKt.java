package com.tplink.iot.devicefeature.matter.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.devicefeature.matter.widget.RectLoadingView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;
import pf0.h;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: MatterUiUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u001a\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u001a\u0010\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u001aN\u0010\u0016\u001a\u00020\u00122\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014\u001a \u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r\u001a\"\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u001a<\u0010&\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\n2\u001a\u0010%\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120$¨\u0006'"}, d2 = {"Landroid/content/Context;", "context", "", "h", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "statusResult", "g", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "i", "", "l", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView;", "rectLoadingView", "Lkotlin/Function0;", "Lpf0/j;", "onRefresh", "Lkotlin/Function1;", "callback", "j", "qrCode", "widthPx", "heightPx", "Landroid/graphics/Bitmap;", "f", FirebaseAnalytics.Param.CONTENT, Constants.ScionAnalytics.PARAM_LABEL, "b", "Landroid/view/Window;", "window", "Landroid/view/View;", "view", "useCapture", "Lkotlin/Function2;", "callBack", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class MatterUiUtilsKt {
    public static final void b(Context context, String content, String str) {
        j.h(context, "context");
        j.h(content, "content");
        Object systemService = context.getSystemService("clipboard");
        j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str, content));
    }

    public static final void c(Window window, View view, boolean z11, final p<? super Bitmap, ? super Boolean, pf0.j> callBack) {
        j.h(window, "window");
        j.h(view, "view");
        j.h(callBack, "callBack");
        if (!z11 || Build.VERSION.SDK_INT < 26) {
            view.setDrawingCacheEnabled(true);
            view.setDrawingCacheQuality(1048576);
            Bitmap drawingCache = view.getDrawingCache();
            Bitmap bitmapCreateBitmap = (drawingCache == null || drawingCache.isRecycled()) ? null : Bitmap.createBitmap(drawingCache);
            view.destroyDrawingCache();
            view.setDrawingCacheEnabled(false);
            callBack.mo6invoke(bitmapCreateBitmap, Boolean.valueOf(bitmapCreateBitmap != null));
            return;
        }
        final Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888, true);
        j.g(bitmapCreateBitmap2, "createBitmap(view.width,…p.Config.ARGB_8888, true)");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        final l<Integer, pf0.j> lVar = new l<Integer, pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.utils.MatterUiUtilsKt$createBitmapFromView$copyCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                if (i11 == 0) {
                    callBack.mo6invoke(bitmapCreateBitmap2, Boolean.TRUE);
                } else {
                    callBack.mo6invoke(null, Boolean.FALSE);
                }
            }
        };
        int i11 = iArr[0];
        PixelCopy.request(window, new Rect(i11, iArr[1], view.getWidth() + i11, iArr[1] + view.getHeight()), bitmapCreateBitmap2, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.tplink.iot.devicefeature.matter.utils.f
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i12) {
                MatterUiUtilsKt.e(lVar, i12);
            }
        }, new Handler(Looper.getMainLooper()));
    }

    public static /* synthetic */ void d(Window window, View view, boolean z11, p pVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        c(window, view, z11, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(l tmp0, int i11) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(Integer.valueOf(i11));
    }

    public static final Bitmap f(String qrCode, int i11, int i12) {
        j.h(qrCode, "qrCode");
        if (qrCode.length() == 0) {
            return null;
        }
        try {
            i4.b bVarA = new k4.a().a(qrCode, BarcodeFormat.QR_CODE, i11, i12, i0.g(h.a(EncodeHintType.CHARACTER_SET, "utf-8"), h.a(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H), h.a(EncodeHintType.MARGIN, 0)));
            int[] iArr = new int[i11 * i12];
            for (int i13 = 0; i13 < i11; i13++) {
                for (int i14 = 0; i14 < i12; i14++) {
                    if (bVarA.g(i13, i14)) {
                        iArr[(i14 * i11) + i13] = -16777216;
                    } else {
                        iArr[(i14 * i11) + i13] = -1;
                    }
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, i11, i12, Bitmap.Config.ARGB_8888);
            j.g(bitmapCreateBitmap, "createBitmap(pixels, wid… Bitmap.Config.ARGB_8888)");
            qb0.a.d("MatterUiUtils", "createMatterQRCodeBitmap bitmap size: " + bitmapCreateBitmap.getAllocationByteCount());
            return bitmapCreateBitmap;
        } catch (Exception e11) {
            qb0.a.g("MatterUiUtils", e11, "createMatterQRCodeBitmap error: " + e11, new Object[0]);
            return null;
        }
    }

    public static final String g(Context context, MatterCommissionedStatusResult matterCommissionedStatusResult) {
        j.h(context, "context");
        if (matterCommissionedStatusResult == null) {
            return "";
        }
        if (com.tplink.libtapoiotapi.iotcomponent.matter.j.b(matterCommissionedStatusResult)) {
            String string = context.getString(R.string.bound);
            j.g(string, "{\n        context.getString(R.string.bound)\n    }");
            return string;
        }
        String string2 = context.getString(R.string.unbound);
        j.g(string2, "{\n        context.getStr…g(R.string.unbound)\n    }");
        return string2;
    }

    public static final String h(Context context) {
        j.h(context, "context");
        return context.getString(R.string.matter_bind_to_matter) + " (" + context.getString(R.string.daily_summary_canary_label) + ')';
    }

    public static final String i(Context context, BaseALIoTDevice baseALIoTDevice) {
        j.h(context, "context");
        boolean z11 = false;
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoPowerStrip()) {
            z11 = true;
        }
        if (z11 || l(baseALIoTDevice)) {
            String string = context.getString(R.string.plug);
            j.g(string, "context.getString(R.string.plug)");
            return string;
        }
        String strF = q.f(context, baseALIoTDevice);
        j.g(strF, "{\n        // 其他设备，显示设备名称…t, baseALIoTDevice)\n    }");
        return strF;
    }

    public static final void j(p20.a<Integer> aVar, Context context, RectLoadingView rectLoadingView, yf0.a<pf0.j> onRefresh, l<? super Integer, pf0.j> lVar) {
        Integer numA;
        RectLoadingView.a cVar;
        j.h(context, "context");
        j.h(rectLoadingView, "rectLoadingView");
        j.h(onRefresh, "onRefresh");
        if (aVar == null || (numA = aVar.a()) == null) {
            return;
        }
        int iIntValue = numA.intValue();
        if (iIntValue == -1) {
            String string = context.getString(R.string.live_display_error_hint);
            j.g(string, "context.getString(R.stri….live_display_error_hint)");
            cVar = new RectLoadingView.a.c(string, onRefresh);
        } else if (iIntValue == 0 || iIntValue != 10) {
            cVar = RectLoadingView.a.C0370a.f39487a;
        } else {
            String string2 = context.getString(R.string.loading_setup_code);
            j.g(string2, "context.getString(R.string.loading_setup_code)");
            cVar = new RectLoadingView.a.b(string2);
        }
        rectLoadingView.b(cVar);
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(iIntValue));
        }
    }

    public static /* synthetic */ void k(p20.a aVar, Context context, RectLoadingView rectLoadingView, yf0.a aVar2, l lVar, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            lVar = null;
        }
        j(aVar, context, rectLoadingView, aVar2, lVar);
    }

    public static final boolean l(BaseALIoTDevice baseALIoTDevice) {
        if ((baseALIoTDevice == null || baseALIoTDevice.isKasa()) ? false : true) {
            return false;
        }
        ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
        return td0.b.y(aLKasaDevice != null ? aLKasaDevice.getDeviceContext() : null);
    }
}
