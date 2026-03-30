package com.tplink.hellotp.features.device.detail.camera.cvr;

import an.h;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.work.PeriodicWorkRequest;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.google.android.material.snackbar.Snackbar;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.CVREventListComponentView;
import com.tplink.hellotp.features.device.detail.camera.cvr.timeline.CVRTimelineView;
import com.tplink.hellotp.features.featuretutorial.appfeature.CVRFeatureTutorialActivity;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.datepicker.HorizontalDatePicker;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.LocalDBLocation;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.events.EventConstants;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.joda.time.DateTime;
import xb.CVREvent;

/* JADX INFO: compiled from: CameraCVRActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasacamera/memories/playback")
@Metadata(d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ù\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0001tB\t¢\u0006\u0006\b÷\u0001\u0010ø\u0001J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u000bH\u0002J\b\u0010\u0016\u001a\u00020\u000bH\u0002J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0012\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u000bH\u0002J\u0010\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0002J\u0019\u0010'\u001a\u0004\u0018\u00010 2\u0006\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010)\u001a\u00020 H\u0002J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020 H\u0002J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0002J\u0018\u0010/\u001a\u00020\u00132\u0006\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020#H\u0002J\u0010\u00101\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0011H\u0002J\b\u00102\u001a\u00020\u000bH\u0002J\b\u00103\u001a\u00020\u000bH\u0002J\b\u00104\u001a\u00020\u000bH\u0002J\u0012\u00105\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u00106\u001a\u00020\u000bH\u0002J\b\u00108\u001a\u000207H\u0002J\u0010\u00109\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020 H\u0002J\b\u0010:\u001a\u00020\u000bH\u0002J\b\u0010;\u001a\u00020\u0013H\u0002J\b\u0010<\u001a\u00020\u000bH\u0002J\b\u0010=\u001a\u00020\u000bH\u0002J\b\u0010>\u001a\u00020\u000bH\u0002J\u0010\u0010A\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020?H\u0002J\b\u0010B\u001a\u00020\u000bH\u0002J\b\u0010C\u001a\u00020\u000bH\u0002J\b\u0010D\u001a\u00020\u000bH\u0002J\b\u0010E\u001a\u000207H\u0002J\b\u0010F\u001a\u00020\u000bH\u0002J\b\u0010G\u001a\u00020\u000bH\u0002J\b\u0010H\u001a\u00020\u000bH\u0002J\u0010\u0010J\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020 H\u0002J\b\u0010K\u001a\u00020\u0013H\u0002J\b\u0010L\u001a\u00020\u000bH\u0002J\b\u0010M\u001a\u00020\u0013H\u0002J\b\u0010N\u001a\u00020\u000bH\u0002J\u0012\u0010Q\u001a\u00020\u000b2\b\u0010P\u001a\u0004\u0018\u00010OH\u0002J\b\u0010R\u001a\u00020\u000bH\u0002J\u0012\u0010T\u001a\u00020\u000b2\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010U\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010W\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010V\u001a\u00020\u0013H\u0016J\u0012\u0010X\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010Z\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u0013H\u0016J\b\u0010[\u001a\u00020\u000bH\u0016J\b\u0010\\\u001a\u00020\u000bH\u0014J\b\u0010]\u001a\u00020\u000bH\u0014J\b\u0010^\u001a\u00020\u000bH\u0016J\b\u0010_\u001a\u00020\u000bH\u0016J\u0010\u0010`\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014J\b\u0010a\u001a\u00020\u0003H\u0016J\u0010\u0010d\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020bH\u0016J \u0010h\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020 2\u0006\u0010f\u001a\u00020 2\u0006\u0010g\u001a\u00020 H\u0016J\u0016\u0010l\u001a\u00020\u000b2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020j0iH\u0016J\u0012\u0010m\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J\u0018\u0010n\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020b2\u0006\u0010$\u001a\u00020#H\u0016J\u0012\u0010o\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010q\u001a\u00020\u000b2\u0006\u0010p\u001a\u00020 H\u0016J\u0010\u0010t\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020rH\u0016J\u000e\u0010u\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020rJ\u0010\u0010x\u001a\u00020\u000b2\u0006\u0010w\u001a\u00020vH\u0016J\b\u0010y\u001a\u00020\u000bH\u0016J\u0010\u0010|\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020zH\u0016J\u0012\u0010~\u001a\u00020\u000b2\b\u0010}\u001a\u0004\u0018\u00010zH\u0016J\u0011\u0010\u0080\u0001\u001a\u00020\u000b2\u0006\u0010\u007f\u001a\u00020\u0013H\u0016J\t\u0010\u0081\u0001\u001a\u00020\u000bH\u0014J\u0013\u0010\u0084\u0001\u001a\u00020\u000b2\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016J\u0012\u0010\u0086\u0001\u001a\u00020\u000b2\u0007\u0010\u0085\u0001\u001a\u00020 H\u0016J\u001e\u0010\u0088\u0001\u001a\u00020\u000b2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010?2\b\u0010)\u001a\u0004\u0018\u00010rH\u0016J(\u0010\u008a\u0001\u001a\u00020\u000b2\b\u0010\u0089\u0001\u001a\u00030\u0082\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010?2\b\u0010)\u001a\u0004\u0018\u00010rH\u0016J\u0012\u0010\u008c\u0001\u001a\u00020\u000b2\u0007\u0010\u008b\u0001\u001a\u00020 H\u0016R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001b\u0010³\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0018\u0010º\u0001\u001a\u00030·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001b\u0010¼\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010µ\u0001R\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010µ\u0001R\u001b\u0010À\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010µ\u0001R\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010«\u0001R\u001c\u0010Ä\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010«\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ç\u0001R\u0019\u0010Í\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010£\u0001R\u0019\u0010Ð\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009b\u0001R\u001c\u0010Ô\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0019\u0010Ö\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010\u009b\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010\u009b\u0001R\u0019\u0010Ú\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010\u009b\u0001R\u001c\u0010Þ\u0001\u001a\u0005\u0018\u00010Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001f\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\"\u0010æ\u0001\u001a\r ã\u0001*\u0005\u0018\u00010â\u00010â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001d\u0010ì\u0001\u001a\u00030ç\u00018\u0006¢\u0006\u0010\n\u0006\bè\u0001\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R\u0018\u0010ð\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0018\u0010ò\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010ï\u0001R\u0018\u0010ô\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010ï\u0001R\u0018\u0010ö\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ï\u0001¨\u0006ú\u0001"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRActivity;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpActivity;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/i0;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/h0;", "Lxb/b;", "Lji/q;", "Lji/v;", "Lcom/tplink/hellotp/ui/datepicker/HorizontalDatePicker$c;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/g;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/c;", "Lxb/c;", "Lpf0/j;", "fi", "gi", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "wi", "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "", "ii", "Ki", "Vh", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Bi", "Landroid/os/Bundle;", "outState", "bi", "Ei", "Lxb/a;", "latestCVREvent", "", "Zh", "ai", "Ljava/util/Date;", "date", "yi", "selectDate", "ci", "(Ljava/util/Date;)Ljava/lang/Long;", "timestamp", "li", "aj", "ni", "dateOne", "dateTwo", "mi", "mediaStreamResponse", "ji", "Mi", "vi", "ui", "Hi", "Pi", "Landroidx/appcompat/app/AlertDialog$Builder;", "di", "Yi", "Tg", "ki", "xi", "Rh", "Uh", "Landroid/net/Uri;", ActionRequest.TYPE_URI, "Ti", "ri", "ti", "Ji", "Xh", "zi", "Zi", "Ph", "startTime", "Qi", "oi", "Oi", "pi", "Ri", "Landroid/view/View;", "view", "Ii", "Xi", "savedInstanceState", "onCreate", "r1", "hasDecodingStarted", "Yb", "B1", "switchedToSoftwareDecoder", "f9", "onBackPressed", "onResume", "onPause", "onAttachedToWindow", "onDetachedFromWindow", "onSaveInstanceState", "Qh", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;", "recordInformation", "wg", "selectedTime", "timeLineStartTime", "timeLineEndedTime", "b9", "", "Lcom/tplink/hellotp/ui/datepicker/b;", "viewModels", "mf", "S1", "k9", "W1", "eventStartTime", "c3", "", NotificationCompat.CATEGORY_MESSAGE, "a", "Si", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRStatus;", "cvrStatus", "ig", "onUserInteraction", "Landroid/view/MotionEvent;", "e", "s8", NotificationCompat.CATEGORY_EVENT, "Y7", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "b6", "onDestroy", "", "newState", "Vf", "currentTime", "fa", "filePath", "s1", "errorCode", "y0", "timeMs", "d1", "k", "Ljava/lang/String;", LocalDBLocation.TIMEZONEID, "o", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamComponentView;", "p", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamComponentView;", "streamView", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/timeline/CVRTimelineView;", "q", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/timeline/CVRTimelineView;", "timeline", "r", "Z", "hasCVRStarted", "Lcom/tplink/hellotp/ui/datepicker/HorizontalDatePicker;", "s", "Lcom/tplink/hellotp/ui/datepicker/HorizontalDatePicker;", "datePicker", "Landroid/widget/TextView;", "v", "Landroid/widget/TextView;", "dateTextView", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout;", "w", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout;", "slidingLayout", "Landroid/widget/ImageView;", "x", "Landroid/widget/ImageView;", "slideHandler", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListComponentView;", "y", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListComponentView;", "cvrEventView", "z", "Ljava/lang/Long;", "currentFrameTime", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "fullScreenButton", "Landroid/os/Handler;", "B", "Landroid/os/Handler;", "autoHideTimeLineHandler", "H", "closeButton", "I", "screenshotButton", "L", "screenshotFullscreenButton", "M", "recordButton", "P", "recordFullscreenButton", "Lio/reactivex/disposables/b;", "Q", "Lio/reactivex/disposables/b;", "screenshotDisposable", ExifInterface.LONGITUDE_WEST, "videoRecordDisposable", "X", "J", "selectedTimeStamp", "Y", "currentTimeTv", "hasAttachedToWindow", "Landroid/widget/PopupWindow;", "p0", "Landroid/widget/PopupWindow;", "popupWindow", "b1", "finishing", "i1", "requestingPermission", "p1", "resumeFromLandscape", "Lcom/tplinkra/iot/devices/camera/impl/StreamNetworkType;", "v1", "Lcom/tplinkra/iot/devices/camera/impl/StreamNetworkType;", "streamNatType", "x1", "Ljava/util/List;", "allRecordedEvents", "Ljava/text/DateFormat;", "kotlin.jvm.PlatformType", "y1", "Ljava/text/DateFormat;", "timeFormat", "Lcn/n;", "M1", "Lcn/n;", "getRateLimiter", "()Lcn/n;", "rateLimiter", "Landroid/view/View$OnClickListener;", "V1", "Landroid/view/View$OnClickListener;", "fullScreenOnClickListener", "b2", "closeButtonClickListener", "i2", "screenshotClickListener", "p2", "recordClickListener", "<init>", "()V", "x2", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraCVRActivity extends AbstractMvpActivity<i0, h0> implements i0, xb.b, ji.q, ji.v, HorizontalDatePicker.c, com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.g, com.tplink.hellotp.features.device.detail.camera.cvr.c, xb.c {
    private static final String V2;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final String f12892m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private static final String f12893n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private static final String f12894o4;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private static final String f12895p3;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final String f12896v3;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final String f12898y2;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private View fullScreenButton;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private View closeButton;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private View screenshotButton;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private View screenshotFullscreenButton;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private ImageView recordButton;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private ImageView recordFullscreenButton;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private io.reactivex.disposables.b screenshotDisposable;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private io.reactivex.disposables.b videoRecordDisposable;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private long selectedTimeStamp;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private TextView currentTimeTv;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private boolean hasAttachedToWindow;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private boolean finishing;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private boolean requestingPermission;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String timezoneId;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private CVRStreamComponentView streamView;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private PopupWindow popupWindow;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private boolean resumeFromLandscape;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private CVRTimelineView timeline;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean hasCVRStarted;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private HorizontalDatePicker datePicker;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextView dateTextView;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private StreamNetworkType streamNatType;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private SlidingUpPanelLayout slidingLayout;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private ImageView slideHandler;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private CVREventListComponentView cvrEventView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Long currentFrameTime;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public Map<Integer, View> f12914v2 = new LinkedHashMap();

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Handler autoHideTimeLineHandler = new Handler();

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private List<CVREvent> allRecordedEvents = new ArrayList();

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final DateFormat timeFormat = DateFormat.getTimeInstance(2);

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final cn.n rateLimiter = new cn.n(1.0d, 100.0d);

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final View.OnClickListener fullScreenOnClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.n
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CameraCVRActivity.Wh(this.f13030a, view);
        }
    };

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener closeButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.x
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CameraCVRActivity.Oh(this.f13102a, view);
        }
    };

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener screenshotClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.y
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CameraCVRActivity.Fi(this.f13104a, view);
        }
    };

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener recordClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.z
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CameraCVRActivity.Ci(this.f13105a, view);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraCVRActivity.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\"\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u001c\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0013R\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0013R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0013R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0013R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0013R\u0014\u0010#\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0013¨\u0006&"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "utcOffset", "Lpf0/j;", "c", "Landroid/content/Context;", "context", "timeStamp", "Landroid/content/Intent;", "a", "", "AGGRESSIVE_RATE_LIMIT_PERIOD", "D", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "EXTRA_KEY_TIME_STAMP", "KET_RESUME_FROM_LANDSCAPE", "KEY_CVR_SAVED_INSTANCE", "KEY_DEVICE_TIMEZONE_UTC_OFFSET", "", "MILLS_FIFTEEN_MINUTES", "J", "MILLS_TWELVE_HOURS", "RATE_LIMIT_NUM_REQUESTS", "kotlin.jvm.PlatformType", "TAG", "TAG_CAMERA_IS_BUSY", "TAG_DEVICE_IS_OFF", "TAG_DEVICE_IS_OFFLINE", "TAG_TIMEOUT_DIALOG", "TIMELINE_CAN_BE_SCALE", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, DeviceContext deviceContext, String str, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                str = null;
            }
            return companion.a(context, deviceContext, str);
        }

        public final Intent a(Context context, DeviceContext deviceContext, String timeStamp) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(context, (Class<?>) CameraCVRActivity.class);
            intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            intent.putExtra("EXTRA_KEY_TIME_STAMP", timeStamp);
            return intent;
        }

        public final void c(Activity activity, DeviceContext deviceContext, String str) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
            Intent intentB = b(this, activity, deviceContext, null, 4, null);
            if (str != null) {
                intentB.putExtra("KEY_DEVICE_TIMEZONE_UTC_OFFSET", str);
            }
            activity.startActivity(intentB);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CameraCVRActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12921a;

        static {
            int[] iArr = new int[CameraCVRStatus.values().length];
            try {
                iArr[CameraCVRStatus.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraCVRStatus.OCCUPIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12921a = iArr;
        }
    }

    /* JADX INFO: compiled from: CameraCVRActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\f"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRActivity$c", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$d;", "Landroid/view/View;", "panel", "", "slideOffset", "Lpf0/j;", "onPanelSlide", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$PanelState;", "previousState", "newState", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SlidingUpPanelLayout.d {
        c() {
        }

        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.d
        public void a(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
            ImageView imageView;
            ImageView imageView2;
            kotlin.jvm.internal.j.h(panel, "panel");
            kotlin.jvm.internal.j.h(previousState, "previousState");
            kotlin.jvm.internal.j.h(newState, "newState");
            if (newState == SlidingUpPanelLayout.PanelState.EXPANDED && (imageView2 = CameraCVRActivity.this.slideHandler) != null) {
                imageView2.setImageResource(u7.h.ic_video_summary_date_picker_collapse);
            }
            if (newState == SlidingUpPanelLayout.PanelState.COLLAPSED && (imageView = CameraCVRActivity.this.slideHandler) != null) {
                imageView.setImageResource(u7.h.ic_video_summary_date_picker_expand);
            }
            SlidingUpPanelLayout slidingUpPanelLayout = CameraCVRActivity.this.slidingLayout;
            if (slidingUpPanelLayout != null) {
                slidingUpPanelLayout.requestLayout();
            }
        }

        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.d
        public void onPanelSlide(View panel, float f11) {
            kotlin.jvm.internal.j.h(panel, "panel");
        }
    }

    static {
        String simpleName = CameraCVRActivity.class.getSimpleName();
        f12898y2 = simpleName;
        V2 = simpleName + "_TAG_DEVICE_IS_OFFLINE";
        f12895p3 = simpleName + "_TAG_DEVICE_IS_OFF";
        f12896v3 = simpleName + "_TIMEOUT_DIALOG";
        f12892m4 = simpleName + "_TAG_CAMERA_IS_BUSY";
        f12893n4 = simpleName + "_KEY_SAVE_INSTANCE_STATE_CVR_STARTED";
        f12894o4 = simpleName + "_KET_RESUME_FROM_LANDSCAPE";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ai(CameraCVRActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CVRTimelineView cVRTimelineView = this$0.timeline;
        boolean z11 = false;
        if (cVRTimelineView != null && cVRTimelineView.e()) {
            z11 = true;
        }
        if (!z11) {
            this$0.zi();
            return;
        }
        CVRTimelineView cVRTimelineView2 = this$0.timeline;
        if (cVRTimelineView2 != null) {
            cVRTimelineView2.setVisibility(8);
        }
        TextView textView = this$0.currentTimeTv;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    private final void Bi(DeviceContext deviceContext) {
        pf0.j jVar;
        CVRTimelineView cVRTimelineView;
        Long l11 = this.currentFrameTime;
        if (l11 != null) {
            long jLongValue = l11.longValue();
            getPresenter().m0(deviceContext, jLongValue - 43200000, jLongValue + 43200000);
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            getPresenter().m0(deviceContext, jCurrentTimeMillis - ((long) 86400000), jCurrentTimeMillis);
        }
        CVRTimelineView cVRTimelineView2 = this.timeline;
        boolean z11 = false;
        if (cVRTimelineView2 != null && !cVRTimelineView2.x()) {
            z11 = true;
        }
        if (!z11 || (cVRTimelineView = this.timeline) == null) {
            return;
        }
        cVRTimelineView.setLoading(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ci(final CameraCVRActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        an.h.a(this$0, null, this$0.getString(u7.p.cvr_video_record_request_permission_message), new h.c() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.q
            @Override // an.h.c
            public final void we() {
                CameraCVRActivity.Di(this.f13036a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Di(CameraCVRActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Uh();
    }

    private final void Ei() {
        DeviceContext deviceContext;
        if (!this.hasCVRStarted || (deviceContext = this.deviceContext) == null) {
            return;
        }
        CVRStreamComponentView cVRStreamComponentView = this.streamView;
        if (cVRStreamComponentView != null) {
            cVRStreamComponentView.x(deviceContext);
        }
        Long l11 = this.currentFrameTime;
        if (l11 != null) {
            long jLongValue = l11.longValue();
            CVRTimelineView cVRTimelineView = this.timeline;
            if (cVRTimelineView != null) {
                cVRTimelineView.setCurrentTime(jLongValue);
            }
            aj(jLongValue);
            getPresenter().W7(deviceContext);
            ni(new Date(jLongValue));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fi(final CameraCVRActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z70.b.f()) {
            this$0.Rh();
        } else {
            an.h.a(this$0, null, this$0.getString(u7.p.screenshot_request_permission_message), new h.c() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.r
                @Override // an.h.c
                public final void we() {
                    CameraCVRActivity.Gi(this.f13038a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gi(CameraCVRActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Rh();
    }

    private final boolean Hi(MediaStreamResponse mediaStreamResponse) {
        return ho.a.f77480a.f(mediaStreamResponse);
    }

    private final void Ii(View view) {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null || view == null) {
            return;
        }
        view.getLocationOnScreen(new int[2]);
        popupWindow.showAtLocation(view, 17, 0, 0);
    }

    private final void Ji() {
        if (getSupportFragmentManager() == null) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String str = f12892m4;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if ((fragmentFindFragmentByTag instanceof AlertStyleDialogFragment ? (AlertStyleDialogFragment) fragmentFindFragmentByTag : null) == null) {
            AlertDialog.Builder builderXh = Xh();
            String string = getString(u7.p.camera_cvr_is_busy_title);
            kotlin.jvm.internal.j.g(string, "getString(R.string.camera_cvr_is_busy_title)");
            String string2 = getString(u7.p.camera_cvr_is_busy_text);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.camera_cvr_is_busy_text)");
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderXh);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (!this.f10593e || alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(this, str);
        }
    }

    private final void Ki() {
        if (this.f10593e) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            String str = f12895p3;
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
            if ((fragmentFindFragmentByTag instanceof AlertStyleDialogFragment ? (AlertStyleDialogFragment) fragmentFindFragmentByTag : null) == null) {
                int i11 = u7.p.kc_detail_camera_off;
                Object[] objArr = new Object[1];
                DeviceContext deviceContext = this.deviceContext;
                objArr[0] = deviceContext != null ? deviceContext.getDeviceAlias() : null;
                String string = getString(i11, objArr);
                kotlin.jvm.internal.j.g(string, "getString(R.string.kc_de…viceContext?.deviceAlias)");
                String string2 = getString(u7.p.camera_cvr_power_off_error_msg);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.camera_cvr_power_off_error_msg)");
                AlertDialog.Builder builderUc = AlertStyleDialogFragment.Uc(this, u7.q.AppAlertDialog);
                builderUc.setPositiveButton(u7.p.button_ok_uppercase, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.o
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i12) {
                        CameraCVRActivity.Li(this.f13032a, dialogInterface, i12);
                    }
                });
                AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderUc);
                alertStyleDialogFragmentGd.setCancelable(false);
                if (alertStyleDialogFragmentGd.isVisible()) {
                    return;
                }
                alertStyleDialogFragmentGd.sd(this, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Li(CameraCVRActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.vi();
    }

    private final void Mi() {
        if (this.f10593e) {
            String string = getString(u7.p.unable_to_connect_to_server_title);
            kotlin.jvm.internal.j.g(string, "getString(R.string.unabl…_connect_to_server_title)");
            String string2 = getString(u7.p.error_server_connection_failed);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.error_server_connection_failed)");
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(this);
            builderTc.setPositiveButton(u7.p.button_ok_uppercase, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.d0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    CameraCVRActivity.Ni(this.f12965a, dialogInterface, i11);
                }
            });
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            alertStyleDialogFragmentGd.setCancelable(false);
            alertStyleDialogFragmentGd.sd(this, V2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ni(CameraCVRActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.vi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(CameraCVRActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.resumeFromLandscape = true;
        this$0.setRequestedOrientation(1);
    }

    private final void Oi() {
        jh.a aVar = (jh.a) this.f10589a.h().get(jh.a.class);
        CVRFeatureTutorialActivity.Ih(this, this.deviceContext);
        aVar.d("CONTINUOUS_VIDEO_RECORDING");
    }

    private final void Ph() {
        SlidingUpPanelLayout slidingUpPanelLayout = this.slidingLayout;
        if (slidingUpPanelLayout == null) {
            return;
        }
        slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
    }

    private final void Pi() {
        if (getSupportFragmentManager() == null) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String str = f12896v3;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if ((fragmentFindFragmentByTag instanceof AlertStyleDialogFragment ? (AlertStyleDialogFragment) fragmentFindFragmentByTag : null) == null) {
            AlertDialog.Builder builderDi = di();
            String string = getString(u7.p.kc_detail_timeout_msg);
            kotlin.jvm.internal.j.g(string, "getString(R.string.kc_detail_timeout_msg)");
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", string, builderDi);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (!this.f10593e || alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(this, str);
            getSupportFragmentManager().executePendingTransactions();
        }
    }

    private final void Qi(long j11) {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(System.currentTimeMillis() - j11);
        String string = getString(u7.p.camera_cvr_start_watching_x_mins_ago_text);
        kotlin.jvm.internal.j.g(string, "getString(R.string.camer…watching_x_mins_ago_text)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(minutes)}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        a(str);
    }

    private final void Rh() {
        io.reactivex.disposables.b bVar = this.screenshotDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        CVRStreamComponentView cVRStreamComponentView = this.streamView;
        final Bitmap currentBitmap = cVRStreamComponentView != null ? cVRStreamComponentView.getCurrentBitmap() : null;
        if (currentBitmap == null || currentBitmap.getHeight() <= 0 || currentBitmap.getWidth() <= 0) {
            return;
        }
        this.screenshotDisposable = ze0.q.h0(1).R0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraCVRActivity.Sh(this.f13096a, currentBitmap, (Integer) obj);
            }
        }).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.w
            @Override // df0.g
            public final void accept(Object obj) {
                CameraCVRActivity.Th(this.f13099a, currentBitmap, (Boolean) obj);
            }
        });
    }

    private final void Ri() {
        if (this.hasAttachedToWindow) {
            Object systemService = getSystemService("layout_inflater");
            kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            this.popupWindow = new PopupWindow(((LayoutInflater) systemService).inflate(u7.j.view_timeline_can_be_scaled, (ViewGroup) null), -1, -2, true);
            if (ki()) {
                Ii(this.timeline);
            } else {
                PopupWindow popupWindow = this.popupWindow;
                if (popupWindow != null) {
                    popupWindow.showAsDropDown(this.timeline, 0, 5);
                }
            }
            ((jh.a) this.f10589a.h().get(jh.a.class)).d("TIMELINE_CAN_BE_SCALE");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Sh(CameraCVRActivity this$0, Bitmap bitmap, Integer it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        return ze0.q.h0(Boolean.valueOf(vb.t.f91352a.f(this$0, bitmap)));
    }

    private final void Tg() {
        CVRStreamComponentView cVRStreamComponentView = this.streamView;
        if (cVRStreamComponentView != null) {
            cVRStreamComponentView.E();
        }
        this.hasCVRStarted = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(CameraCVRActivity this$0, Bitmap bitmap, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        CVRTimelineView cVRTimelineView = this$0.timeline;
        if (cVRTimelineView != null) {
            Snackbar.make(cVRTimelineView, this$0.getString(u7.p.screenshot_saved_to_photos), -1).show();
        }
        CVRStreamComponentView cVRStreamComponentView = this$0.streamView;
        Rect textureViewPosition = cVRStreamComponentView != null ? cVRStreamComponentView.getTextureViewPosition() : null;
        if (textureViewPosition != null) {
            if (this$0.ki()) {
                vb.t.f91352a.g(this$0, bitmap, textureViewPosition, this$0.screenshotFullscreenButton, false);
            } else {
                vb.t.f91352a.g(this$0, bitmap, textureViewPosition, this$0.screenshotButton, true);
            }
        }
    }

    private final void Ti(final Uri uri) {
        io.reactivex.disposables.b bVar = this.videoRecordDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        this.videoRecordDisposable = ze0.q.h0(1).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraCVRActivity.Ui(this.f13040a, uri, (Integer) obj);
            }
        }).o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.t
            @Override // df0.a
            public final void run() {
                CameraCVRActivity.Vi(this.f13043a);
            }
        }).M0(new df0.g() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.u
            @Override // df0.g
            public final void accept(Object obj) {
                CameraCVRActivity.Wi(this.f13094a, (Bitmap) obj);
            }
        });
    }

    private final void Uh() {
        if (this.hasCVRStarted) {
            CVRStreamComponentView cVRStreamComponentView = this.streamView;
            Integer numValueOf = cVRStreamComponentView != null ? Integer.valueOf(cVRStreamComponentView.S()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                ImageView imageView = this.recordButton;
                if (imageView != null) {
                    imageView.setImageResource(u7.h.ic_recording);
                }
                ImageView imageView2 = this.recordFullscreenButton;
                if (imageView2 != null) {
                    imageView2.setImageResource(u7.h.ic_recording);
                }
                String string = getString(u7.p.cvr_video_record_recording);
                kotlin.jvm.internal.j.g(string, "getString(R.string.cvr_video_record_recording)");
                Si(string);
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                ImageView imageView3 = this.recordButton;
                if (imageView3 != null) {
                    imageView3.setImageResource(u7.h.ic_record);
                }
                ImageView imageView4 = this.recordFullscreenButton;
                if (imageView4 != null) {
                    imageView4.setImageResource(u7.h.ic_record);
                }
                CVRStreamComponentView cVRStreamComponentView2 = this.streamView;
                if (cVRStreamComponentView2 != null) {
                    cVRStreamComponentView2.P();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap Ui(CameraCVRActivity this$0, Uri uri, Integer num) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(uri, "$uri");
        return com.bumptech.glide.c.x(this$0).f().N0(uri).E0(360, 240).get();
    }

    private final void Vh() {
        if (getIntent() != null) {
            x7.i iVarU = x7.i.u();
            String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(stringExtra)) {
                this.deviceContext = iVarU.c().z(stringExtra);
            }
            String stringExtra2 = getIntent().getStringExtra("EXTRA_KEY_TIME_STAMP");
            if (!TextUtils.isEmpty(stringExtra2)) {
                Long lValueOf = Long.valueOf(stringExtra2);
                kotlin.jvm.internal.j.g(lValueOf, "valueOf(timeStamp)");
                long jLongValue = lValueOf.longValue();
                this.selectedTimeStamp = jLongValue;
                b9(jLongValue, 0L, 0L);
            }
        }
        String stringExtra3 = getIntent().getStringExtra("KEY_DEVICE_TIMEZONE_UTC_OFFSET");
        this.timezoneId = stringExtra3;
        if (TextUtils.isEmpty(stringExtra3)) {
            return;
        }
        h8.a aVarC = h8.a.c(this);
        DeviceContext deviceContext = this.deviceContext;
        this.timezoneId = aVarC.b(deviceContext != null ? deviceContext.getDeviceId() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vi(CameraCVRActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String string = this$0.getString(u7.p.cvr_video_record_have_saved);
        kotlin.jvm.internal.j.g(string, "getString(R.string.cvr_video_record_have_saved)");
        this$0.Si(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(CameraCVRActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setRequestedOrientation(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wi(CameraCVRActivity this$0, Bitmap bitmap) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (bitmap != null) {
            CVRStreamComponentView cVRStreamComponentView = this$0.streamView;
            Rect textureViewPosition = cVRStreamComponentView != null ? cVRStreamComponentView.getTextureViewPosition() : null;
            if (textureViewPosition != null) {
                if (this$0.ki()) {
                    vb.t.f91352a.g(this$0, bitmap, textureViewPosition, this$0.recordFullscreenButton, false);
                } else {
                    vb.t.f91352a.g(this$0, bitmap, textureViewPosition, this$0.recordButton, true);
                }
            }
        }
    }

    private final AlertDialog.Builder Xh() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, u7.q.AppAlertDialog);
        builder.setPositiveButton(u7.p.button_ok_uppercase, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.a0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                CameraCVRActivity.Yh(this.f12960a, dialogInterface, i11);
            }
        });
        return builder;
    }

    private final void Xi() {
        Ei();
        if (!this.hasCVRStarted) {
            ((CircularProgressView) _$_findCachedViewById(u7.i.progress_indicator)).setVisibility(0);
        }
        ri();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(CameraCVRActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        dialogInterface.dismiss();
        this$0.finish();
    }

    private final void Yi(long j11) {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            CVRStreamComponentView cVRStreamComponentView = this.streamView;
            if (cVRStreamComponentView != null) {
                cVRStreamComponentView.e0(deviceContext, j11);
            }
            this.hasCVRStarted = true;
        }
    }

    private final long Zh(CVREvent latestCVREvent) {
        Long l11 = this.currentFrameTime;
        if (l11 != null) {
            long jLongValue = l11.longValue();
            if (jLongValue != -1) {
                return jLongValue;
            }
        }
        return ai(latestCVREvent);
    }

    private final void Zi() {
        this.autoHideTimeLineHandler.removeCallbacksAndMessages(null);
    }

    private final long ai(CVREvent latestCVREvent) {
        return (this.selectedTimeStamp <= latestCVREvent.getStartTime() || this.selectedTimeStamp >= latestCVREvent.getEndTime()) ? latestCVREvent.getEndTime() - PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS > latestCVREvent.getStartTime() ? latestCVREvent.getEndTime() - PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS : latestCVREvent.getStartTime() : this.selectedTimeStamp;
    }

    private final void aj(long j11) {
        Date date = new Date(j11);
        TextView textView = this.dateTextView;
        if (textView != null) {
            textView.setText(jn.b.b(getResources(), date));
        }
        HorizontalDatePicker horizontalDatePicker = this.datePicker;
        if (horizontalDatePicker == null) {
            return;
        }
        horizontalDatePicker.setCurrentSelectDate(date);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void bi(android.os.Bundle r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Ld
            java.lang.String r1 = com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivity.f12893n4
            boolean r1 = r7.containsKey(r1)
            r2 = 1
            if (r1 != r2) goto Ld
            goto Le
        Ld:
            r2 = r0
        Le:
            if (r2 == 0) goto L3a
            java.lang.String r1 = com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivity.f12893n4
            java.lang.String r1 = r7.getString(r1)
            java.lang.Class<com.tplink.hellotp.features.device.detail.camera.cvr.g0> r2 = com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivityState.class
            java.lang.Object r1 = com.tplinkra.common.utils.Utils.C(r1, r2)
            com.tplink.hellotp.features.device.detail.camera.cvr.g0 r1 = (com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivityState) r1
            if (r1 == 0) goto L3a
            long r2 = r1.getCurrentTime()
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L34
            long r2 = r1.getCurrentTime()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r6.currentFrameTime = r2
        L34:
            boolean r1 = r1.getHasCVRStarted()
            r6.hasCVRStarted = r1
        L3a:
            if (r7 == 0) goto L42
            java.lang.String r1 = com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivity.f12894o4
            boolean r0 = r7.getBoolean(r1, r0)
        L42:
            r6.resumeFromLandscape = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivity.bi(android.os.Bundle):void");
    }

    private final Long ci(Date selectDate) {
        long millis = DateTime.now().withMillis(selectDate.getTime()).withTimeAtStartOfDay().getMillis();
        Iterator<CVREvent> it = this.allRecordedEvents.iterator();
        Long lValueOf = null;
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                break;
            }
            CVREvent next = it.next();
            long startTime = next.getStartTime();
            long endTime = next.getEndTime();
            if (millis <= startTime) {
                if (lValueOf != null) {
                    startTime = eg0.g.e(startTime, lValueOf.longValue());
                }
                lValueOf = Long.valueOf(startTime);
            } else {
                if (startTime + 1 <= millis && millis <= endTime) {
                    z11 = true;
                }
                if (z11) {
                    lValueOf = Long.valueOf(lValueOf != null ? eg0.g.e(millis, lValueOf.longValue()) : millis);
                }
            }
        }
        return mi(selectDate, new Date()) ? Long.valueOf(ai(this.allRecordedEvents.get(0))) : lValueOf;
    }

    private final AlertDialog.Builder di() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, u7.q.AppAlertDialog);
        builder.setPositiveButton(u7.p.button_continue_uppercase, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.c0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                CameraCVRActivity.ei(this.f12964a, dialogInterface, i11);
            }
        });
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei(CameraCVRActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Long l11 = this$0.currentFrameTime;
        if (l11 != null) {
            this$0.Yi(l11.longValue());
        }
        dialogInterface.dismiss();
    }

    private final void fi() {
        TextViewPlus textViewPlus;
        CVREventListComponentView cVREventListComponentView;
        CVRStreamComponentView cVRStreamComponentView;
        this.currentTimeTv = (TextViewPlus) _$_findCachedViewById(u7.i.current_time_tv);
        CVRTimelineView cVRTimelineView = (CVRTimelineView) _$_findCachedViewById(u7.i.cvr_timeline);
        this.timeline = cVRTimelineView;
        if (cVRTimelineView != null) {
            cVRTimelineView.setTimeSelectionListener(this);
        }
        CVRTimelineView cVRTimelineView2 = this.timeline;
        if (cVRTimelineView2 != null) {
            cVRTimelineView2.setTimeChangeListener(this);
        }
        CVRStreamComponentView cVRStreamComponentView2 = (CVRStreamComponentView) _$_findCachedViewById(u7.i.live_stream_component_view);
        this.streamView = cVRStreamComponentView2;
        if (cVRStreamComponentView2 != null) {
            cVRStreamComponentView2.setMediaRendererListener(this);
            cVRStreamComponentView2.setVideoRecordListener(this);
            cVRStreamComponentView2.setCvrStreamComponentViewListener(this);
        }
        if (this.hasCVRStarted && ki() && (cVRStreamComponentView = this.streamView) != null) {
            cVRStreamComponentView.setBackgroundResource(u7.f.black);
        }
        CVREventListComponentView cVREventListComponentView2 = (CVREventListComponentView) _$_findCachedViewById(u7.i.cvr_clip_list);
        this.cvrEventView = cVREventListComponentView2;
        if (cVREventListComponentView2 != null) {
            cVREventListComponentView2.setEventCVREventListViewListener(this);
        }
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null && (cVREventListComponentView = this.cvrEventView) != null) {
            Lifecycle lifecycle = getLifecycle();
            kotlin.jvm.internal.j.g(lifecycle, "lifecycle");
            zd0.a aVarT = zd0.a.t(this.f10589a);
            kotlin.jvm.internal.j.g(aVarT, "getAppConfig(app)");
            cVREventListComponentView.E(deviceContext, lifecycle, aVarT);
        }
        DeviceContext deviceContext2 = this.deviceContext;
        if (deviceContext2 != null && (textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.device_alias_view)) != null) {
            textViewPlus.setText(deviceContext2.getDeviceAlias());
        }
        gi();
        ImageView imageView = (ImageView) _$_findCachedViewById(u7.i.change_orientation_button);
        this.fullScreenButton = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this.fullScreenOnClickListener);
        }
        if (ki()) {
            xi();
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(u7.i.close_button);
        this.closeButton = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.closeButtonClickListener);
        }
        ImageView imageView3 = (ImageView) _$_findCachedViewById(u7.i.iv_screenshot);
        this.screenshotButton = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this.screenshotClickListener);
        }
        ImageView imageView4 = (ImageView) _$_findCachedViewById(u7.i.iv_screenshot_full_screen);
        this.screenshotFullscreenButton = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this.screenshotClickListener);
        }
        if (!TextUtils.isEmpty(this.timezoneId)) {
            TimeZone timeZone = TimeZone.getTimeZone(this.timezoneId);
            CVRTimelineView cVRTimelineView3 = this.timeline;
            if (cVRTimelineView3 != null) {
                cVRTimelineView3.setCurrentTimezone(timeZone);
            }
            CVREventListComponentView cVREventListComponentView3 = this.cvrEventView;
            if (cVREventListComponentView3 != null) {
                cVREventListComponentView3.setTimeZone(timeZone);
            }
            this.timeFormat.setTimeZone(timeZone);
        }
        ImageView imageView5 = (ImageView) _$_findCachedViewById(u7.i.iv_video_record);
        this.recordButton = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(this.recordClickListener);
        }
        ImageView imageView6 = (ImageView) _$_findCachedViewById(u7.i.iv_video_record_full_screen);
        this.recordFullscreenButton = imageView6;
        if (imageView6 != null) {
            imageView6.setOnClickListener(this.recordClickListener);
        }
        CVRStreamComponentView cVRStreamComponentView3 = this.streamView;
        boolean z11 = false;
        if (cVRStreamComponentView3 != null && cVRStreamComponentView3.w()) {
            z11 = true;
        }
        if (z11) {
            ImageView imageView7 = this.recordButton;
            if (imageView7 != null) {
                imageView7.setImageResource(u7.h.ic_recording);
            }
            ImageView imageView8 = this.recordFullscreenButton;
            if (imageView8 != null) {
                imageView8.setImageResource(u7.h.ic_recording);
            }
        }
    }

    private final void gi() {
        this.dateTextView = (TextViewPlus) _$_findCachedViewById(u7.i.date_picker_title_view);
        this.slidingLayout = (SlidingUpPanelLayout) _$_findCachedViewById(u7.i.sliding_layout);
        this.slideHandler = (ImageView) _$_findCachedViewById(u7.i.control_handle);
        HorizontalDatePicker horizontalDatePicker = (HorizontalDatePicker) _$_findCachedViewById(u7.i.view_date_picker);
        if (!(horizontalDatePicker instanceof HorizontalDatePicker)) {
            horizontalDatePicker = null;
        }
        this.datePicker = horizontalDatePicker;
        if (horizontalDatePicker != null) {
            horizontalDatePicker.setDatePickerSelectListener(this);
        }
        TextView textView = this.dateTextView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraCVRActivity.hi(this.f13034a, view);
                }
            });
        }
        SlidingUpPanelLayout slidingUpPanelLayout = this.slidingLayout;
        if (slidingUpPanelLayout != null) {
            slidingUpPanelLayout.o(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(CameraCVRActivity this$0, View view) {
        SlidingUpPanelLayout slidingUpPanelLayout;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SlidingUpPanelLayout slidingUpPanelLayout2 = this$0.slidingLayout;
        SlidingUpPanelLayout.PanelState panelState = slidingUpPanelLayout2 != null ? slidingUpPanelLayout2.getPanelState() : null;
        if (panelState != null) {
            SlidingUpPanelLayout.PanelState panelState2 = SlidingUpPanelLayout.PanelState.EXPANDED;
            if (panelState == panelState2) {
                SlidingUpPanelLayout slidingUpPanelLayout3 = this$0.slidingLayout;
                if (slidingUpPanelLayout3 == null) {
                    return;
                }
                slidingUpPanelLayout3.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                return;
            }
            if (panelState != SlidingUpPanelLayout.PanelState.COLLAPSED || (slidingUpPanelLayout = this$0.slidingLayout) == null) {
                return;
            }
            slidingUpPanelLayout.setPanelState(panelState2);
        }
    }

    private final boolean ii(MediaStreamResponse response) {
        return ho.a.f77480a.d(response);
    }

    private final boolean ji(MediaStreamResponse mediaStreamResponse) {
        return ho.a.f77480a.e(mediaStreamResponse);
    }

    private final boolean ki() {
        return getResources().getConfiguration().orientation == 2;
    }

    private final boolean li(long timestamp) {
        CVRTimelineView cVRTimelineView = this.timeline;
        List<CVREvent> allRecordedEvents = cVRTimelineView != null ? cVRTimelineView.getAllRecordedEvents() : null;
        if (allRecordedEvents == null) {
            return false;
        }
        for (CVREvent cVREvent : allRecordedEvents) {
            if (cVREvent.getStartTime() <= timestamp && cVREvent.getEndTime() >= timestamp) {
                return true;
            }
        }
        return false;
    }

    private final boolean mi(Date dateOne, Date dateTwo) {
        return DateTime.now().withMillis(dateOne.getTime()).withTimeAtStartOfDay().getMillis() == DateTime.now().withMillis(dateTwo.getTime()).withTimeAtStartOfDay().getMillis();
    }

    private final void ni(Date date) {
        DeviceContext deviceContext;
        CVREventListComponentView cVREventListComponentView = this.cvrEventView;
        Date currentDate = cVREventListComponentView != null ? cVREventListComponentView.getCurrentDate() : null;
        if ((currentDate == null || !mi(date, currentDate)) && (deviceContext = this.deviceContext) != null) {
            CVREventListComponentView cVREventListComponentView2 = this.cvrEventView;
            if (cVREventListComponentView2 != null) {
                cVREventListComponentView2.G(deviceContext, date, this.resumeFromLandscape);
            }
            this.resumeFromLandscape = false;
        }
    }

    private final boolean oi() {
        return !((jh.a) this.f10589a.h().get(jh.a.class)).c("CONTINUOUS_VIDEO_RECORDING").booleanValue();
    }

    private final boolean pi() {
        return !((jh.a) this.f10589a.h().get(jh.a.class)).c("TIMELINE_CAN_BE_SCALE").booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qi(CameraCVRActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        super.onBackPressed();
    }

    private final void ri() {
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null) {
            cVRTimelineView.postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.e0
                @Override // java.lang.Runnable
                public final void run() {
                    CameraCVRActivity.si(this.f12966a);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void si(CameraCVRActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext != null) {
            this$0.Bi(deviceContext);
        }
    }

    private final void ti() {
        Ji();
    }

    private final void ui() {
        Tg();
        Pi();
    }

    private final void vi() {
        finish();
        w00.a.i(this);
    }

    private final void wi(MediaData mediaData) {
        Long currentFrameTimeMs;
        CVRStreamComponentView cVRStreamComponentView;
        if (mediaData == null || (currentFrameTimeMs = mediaData.getCurrentFrameTimeMs()) == null) {
            return;
        }
        long jLongValue = currentFrameTimeMs.longValue();
        this.currentFrameTime = Long.valueOf(jLongValue);
        CVRStreamComponentView cVRStreamComponentView2 = this.streamView;
        Boolean boolValueOf = cVRStreamComponentView2 != null ? Boolean.valueOf(cVRStreamComponentView2.a0()) : null;
        if (boolValueOf == null || !boolValueOf.booleanValue()) {
            CVRTimelineView cVRTimelineView = this.timeline;
            if (cVRTimelineView != null) {
                cVRTimelineView.setCurrentTime(jLongValue);
            }
            if ((kotlin.text.t.r("release", "debug", true) || kotlin.text.t.r("release", "dev", true)) && mediaData.getStreamType() == StreamType.VIDEO && (cVRStreamComponentView = this.streamView) != null) {
                cVRStreamComponentView.n0(mediaData);
            }
            CVREventListComponentView cVREventListComponentView = this.cvrEventView;
            if (cVREventListComponentView != null) {
                cVREventListComponentView.setCurrentPlayTime(jLongValue);
            }
        }
    }

    private final void xi() {
        com.tplink.hellotp.util.a0.j(getWindow().getDecorView());
    }

    private final void yi(Date date) {
        CVRTimelineView cVRTimelineView;
        long millis = DateTime.now().withMillis(date.getTime()).withTimeAtStartOfDay().getMillis();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ((h0) this.f22603g).t8(deviceContext, millis - 43200000, millis + 43200000, date);
            if (li(millis) || (cVRTimelineView = this.timeline) == null) {
                return;
            }
            cVRTimelineView.setLoading(true);
        }
    }

    private final void zi() {
        if (ki()) {
            this.autoHideTimeLineHandler.removeCallbacksAndMessages(null);
            this.autoHideTimeLineHandler.postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.f0
                @Override // java.lang.Runnable
                public final void run() {
                    CameraCVRActivity.Ai(this.f13009a);
                }
            }, 1500L);
        }
    }

    @Override // ji.q
    public void B1(MediaStreamResponse mediaStreamResponse) {
        if (mediaStreamResponse != null) {
            if (ji(mediaStreamResponse)) {
                Mi();
            } else if (ii(mediaStreamResponse)) {
                Ki();
            }
            if (Hi(mediaStreamResponse)) {
                ui();
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: Qh, reason: merged with bridge method [inline-methods] */
    public h0 i1() {
        s8.a interactor = (s8.a) this.f10589a.h().get(s8.a.class);
        com.tplink.hellotp.data.cvr.cvrstatus.a repository = (com.tplink.hellotp.data.cvr.cvrstatus.a) this.f10589a.h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class);
        zd0.a aVarS = zd0.a.s(this);
        kotlin.jvm.internal.j.g(aVarS, "getAppConfig(this@CameraCVRActivity)");
        kotlin.jvm.internal.j.g(interactor, "interactor");
        kotlin.jvm.internal.j.g(repository, "repository");
        return new CameraCVRPresenter(aVarS, interactor, repository);
    }

    @Override // com.tplink.hellotp.ui.datepicker.HorizontalDatePicker.c
    public void S1(Date date) {
        if (date != null) {
            ni(date);
            TextView textView = this.dateTextView;
            if (textView != null) {
                textView.setText(jn.b.b(getResources(), date));
            }
            yi(date);
        }
    }

    public final void Si(String msg) {
        kotlin.jvm.internal.j.h(msg, "msg");
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null) {
            Snackbar.make(cVRTimelineView, msg, -1).show();
        }
    }

    @Override // com.tplink.hellotp.ui.datepicker.HorizontalDatePicker.c
    public void W1(Date date) {
        String string = getString(u7.p.camera_cvr_no_events_on_this_day_text);
        kotlin.jvm.internal.j.g(string, "getString(R.string.camer…_events_on_this_day_text)");
        a(string);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.c
    public void Y7(MotionEvent motionEvent) {
        Ph();
    }

    @Override // ji.q
    public void Yb(MediaData mediaData, boolean z11) {
        if ((mediaData != null ? mediaData.getStreamType() : null) != StreamType.VIDEO) {
            return;
        }
        View view = this.screenshotButton;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.screenshotFullscreenButton;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ImageView imageView = this.recordButton;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.recordFullscreenButton;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        wi(mediaData);
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f12914v2;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public void a(String msg) {
        kotlin.jvm.internal.j.h(msg, "msg");
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null) {
            Snackbar.make(cVRTimelineView, msg, -1).show();
            cVRTimelineView.setLoading(false);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void b6(boolean z11) {
        if (z11) {
            return;
        }
        finish();
    }

    @Override // xb.b
    public void b9(long j11, long j12, long j13) {
        CVRTimelineView cVRTimelineView;
        if (pi()) {
            Ri();
        }
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            CVRTimelineView cVRTimelineView2 = this.timeline;
            if (cVRTimelineView2 != null) {
                cVRTimelineView2.setCurrentTime(j11);
            }
            fa(j11);
            CVRStreamComponentView cVRStreamComponentView = this.streamView;
            if (cVRStreamComponentView != null) {
                cVRStreamComponentView.e0(deviceContext, j11);
            }
            ((h0) this.f22603g).m0(deviceContext, j11 - 43200000, j11 + 43200000);
            if (!li(j11) && (cVRTimelineView = this.timeline) != null) {
                cVRTimelineView.setLoading(true);
            }
            ni(new Date(j11));
            aj(j11);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.g
    public void c3(long j11) {
        CVRTimelineView cVRTimelineView;
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            CVRStreamComponentView cVRStreamComponentView = this.streamView;
            if (cVRStreamComponentView != null) {
                cVRStreamComponentView.e0(deviceContext, j11);
            }
            ((h0) this.f22603g).m0(deviceContext, j11 - 43200000, j11 + 43200000);
            if (li(j11) || (cVRTimelineView = this.timeline) == null) {
                return;
            }
            cVRTimelineView.setLoading(true);
        }
    }

    @Override // xb.c
    public void fa(long j11) {
        TextView textView;
        if (this.rateLimiter.c() || (textView = this.currentTimeTv) == null) {
            return;
        }
        textView.setText(this.timeFormat.format(new Date(j11)));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void ig(CameraCVRStatus cvrStatus) {
        kotlin.jvm.internal.j.h(cvrStatus, "cvrStatus");
        int i11 = b.f12921a[cvrStatus.ordinal()];
        if (i11 == 1) {
            ri();
        } else {
            if (i11 != 2) {
                return;
            }
            ti();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void k9(j0 recordInformation, Date date) {
        kotlin.jvm.internal.j.h(recordInformation, "recordInformation");
        kotlin.jvm.internal.j.h(date, "date");
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null) {
            cVRTimelineView.setLoading(false);
        }
        List<CVREvent> listA = recordInformation.a();
        this.allRecordedEvents = listA;
        if (listA.isEmpty()) {
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext != null) {
                getPresenter().W7(deviceContext);
                return;
            }
            return;
        }
        CVRTimelineView cVRTimelineView2 = this.timeline;
        if (cVRTimelineView2 != null) {
            cVRTimelineView2.T(recordInformation);
        }
        Long lCi = ci(date);
        if (lCi != null) {
            Yi(lCi.longValue());
            CVRTimelineView cVRTimelineView3 = this.timeline;
            if (cVRTimelineView3 != null) {
                cVRTimelineView3.setCurrentTime(lCi.longValue());
            }
            if (mi(new Date(), date)) {
                Qi(lCi.longValue());
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void mf(List<? extends com.tplink.hellotp.ui.datepicker.b> viewModels) {
        kotlin.jvm.internal.j.h(viewModels, "viewModels");
        HorizontalDatePicker horizontalDatePicker = this.datePicker;
        if (horizontalDatePicker != null) {
            horizontalDatePicker.setViewModes(viewModels);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.hasAttachedToWindow = true;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Tg();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.b0
            @Override // java.lang.Runnable
            public final void run() {
                CameraCVRActivity.qi(this.f12963a);
            }
        }, 200L);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tplink.hellotp.util.r.a("Notification process: ", "CameraCVRActivity Create");
        Vh();
        bi(bundle);
        setContentView(u7.j.activity_camera_cvr);
        fi();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        io.reactivex.disposables.b bVar = this.screenshotDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.videoRecordDisposable;
        if (bVar2 != null && !bVar2.isDisposed()) {
            bVar2.dispose();
        }
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.hasAttachedToWindow = false;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.finishing = true;
        Zi();
        if (isChangingConfigurations() || this.requestingPermission) {
            return;
        }
        Tg();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        boolean z11 = false;
        this.finishing = false;
        if (oi()) {
            Oi();
        } else {
            Xi();
        }
        CVRStreamComponentView cVRStreamComponentView = this.streamView;
        if (cVRStreamComponentView != null && cVRStreamComponentView.w()) {
            z11 = true;
        }
        if (z11) {
            ImageView imageView = this.recordButton;
            if (imageView != null) {
                imageView.setImageResource(u7.h.ic_recording);
            }
            ImageView imageView2 = this.recordFullscreenButton;
            if (imageView2 != null) {
                imageView2.setImageResource(u7.h.ic_recording);
            }
        }
        zi();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.j.h(outState, "outState");
        boolean z11 = this.hasCVRStarted;
        Long l11 = this.currentFrameTime;
        outState.putString(f12893n4, Utils.A0(new CameraCVRActivityState(z11, l11 != null ? l11.longValue() : -1L)));
        outState.putBoolean(f12894o4, this.resumeFromLandscape);
        super.onSaveInstanceState(outState);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null && cVRTimelineView.getVisibility() == 8) {
            CVRTimelineView cVRTimelineView2 = this.timeline;
            if (cVRTimelineView2 != null) {
                cVRTimelineView2.setVisibility(0);
            }
            TextView textView = this.currentTimeTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
            zi();
        }
    }

    @Override // ji.q
    public void r1(MediaStreamResponse mediaStreamResponse) {
        TextViewPlus textViewPlus;
        CVRStreamComponentView cVRStreamComponentView;
        this.streamNatType = mediaStreamResponse != null ? mediaStreamResponse.getStreamNatType() : null;
        if (ki() && (cVRStreamComponentView = this.streamView) != null) {
            cVRStreamComponentView.setBackgroundResource(u7.f.black);
        }
        if (com.tplink.libbaseui.base.core.m.l()) {
            if ((mediaStreamResponse != null ? mediaStreamResponse.getStreamNatType() : null) != null) {
                String str = mediaStreamResponse.getStreamNatType() == StreamNetworkType.P2P ? "P2P" : mediaStreamResponse.getStreamNatType() == StreamNetworkType.LOCAL ? "Local" : mediaStreamResponse.getStreamNatType() == StreamNetworkType.UPNP ? "UPNP" : mediaStreamResponse.getStreamNatType() == StreamNetworkType.RELAY ? "Relay" : mediaStreamResponse.getStreamNatType() == StreamNetworkType.PROXY_LOCAL ? "Proxy" : "";
                DeviceContext deviceContext = this.deviceContext;
                if (deviceContext == null || (textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.device_alias_view)) == null) {
                    return;
                }
                textViewPlus.setText(deviceContext.getDeviceAlias() + '(' + str + ')');
            }
        }
    }

    @Override // ji.v
    public void s1(Uri uri, String str) {
        ImageView imageView = this.recordButton;
        if (imageView != null) {
            imageView.setImageResource(u7.h.ic_record);
        }
        ImageView imageView2 = this.recordFullscreenButton;
        if (imageView2 != null) {
            imageView2.setImageResource(u7.h.ic_record);
        }
        if (uri != null) {
            if (!a80.e.a(uri)) {
                a80.e.c(uri);
                if (this.finishing) {
                    wb.a.a().c(getString(u7.p.cvr_video_record_is_damaged));
                } else {
                    String string = getString(u7.p.cvr_video_record_is_damaged);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.cvr_video_record_is_damaged)");
                    Si(string);
                }
            } else if (this.finishing) {
                wb.a.a().c(getString(u7.p.cvr_video_record_have_saved));
            } else {
                Ti(uri);
            }
        }
        CVRStreamComponentView cVRStreamComponentView = this.streamView;
        if (cVRStreamComponentView != null) {
            cVRStreamComponentView.P();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.g
    public void s8(MotionEvent e11) {
        kotlin.jvm.internal.j.h(e11, "e");
        Ph();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void wg(j0 recordInformation) {
        kotlin.jvm.internal.j.h(recordInformation, "recordInformation");
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null) {
            cVRTimelineView.setLoading(false);
        }
        List<CVREvent> listA = recordInformation.a();
        if (listA.isEmpty()) {
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext != null) {
                getPresenter().W7(deviceContext);
                return;
            }
            return;
        }
        DeviceContext deviceContext2 = this.deviceContext;
        if (deviceContext2 != null && !this.hasCVRStarted && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            long jZh = Zh(listA.get(0));
            Yi(jZh);
            CVRTimelineView cVRTimelineView2 = this.timeline;
            if (cVRTimelineView2 != null) {
                cVRTimelineView2.setCurrentTime(jZh);
            }
            aj(jZh);
            getPresenter().W7(deviceContext2);
            ni(new Date(jZh));
            Qi(jZh);
        }
        CVRTimelineView cVRTimelineView3 = this.timeline;
        if (cVRTimelineView3 != null) {
            cVRTimelineView3.T(recordInformation);
        }
    }

    @Override // ji.v
    public void y0(int i11, Uri uri, String str) {
        if (-3200005 != i11) {
            ImageView imageView = this.recordButton;
            if (imageView != null) {
                imageView.setImageResource(u7.h.ic_record);
            }
            ImageView imageView2 = this.recordFullscreenButton;
            if (imageView2 != null) {
                imageView2.setImageResource(u7.h.ic_record);
            }
            CVRStreamComponentView cVRStreamComponentView = this.streamView;
            if (cVRStreamComponentView != null) {
                cVRStreamComponentView.P();
            }
        }
        if (-1 == i11) {
            String string = getString(u7.p.cvr_video_record_is_damaged);
            kotlin.jvm.internal.j.g(string, "getString(R.string.cvr_video_record_is_damaged)");
            Si(string);
            return;
        }
        if (-3200001 == i11) {
            String string2 = getString(u7.p.cvr_video_record_too_short);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.cvr_video_record_too_short)");
            Si(string2);
        } else if (-3200002 == i11) {
            String string3 = getString(u7.p.cvr_video_record_insufficient_space);
            kotlin.jvm.internal.j.g(string3, "getString(R.string.cvr_v…ecord_insufficient_space)");
            Si(string3);
        } else if (-3200003 == i11) {
            String string4 = getString(u7.p.cvr_video_record_insufficient_space_and_save);
            kotlin.jvm.internal.j.g(string4, "getString(R.string.cvr_v…ufficient_space_and_save)");
            Si(string4);
        }
    }

    @Override // xb.c
    public void Vf(int i11) {
    }

    @Override // ji.v
    public void d1(long j11) {
    }

    @Override // ji.q
    public void f9(boolean z11) {
    }
}
