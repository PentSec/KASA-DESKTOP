package com.tplink.iot.dailysummary.view;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.r1;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.x0;
import com.tplink.iot.Utils.ScreenOrientationListenHelper;
import com.tplink.iot.Utils.hls.extension.g;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import com.tplink.iot.dailysummary.network.bean.common.SummaryImage;
import com.tplink.iot.dailysummary.network.bean.common.SummaryVideo;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.iot.dailysummary.view.SummaryClipListActivity;
import com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel;
import com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisLayout;
import com.tplink.iot.databinding.ActivitySummaryPlayBinding;
import com.tplink.iot.view.feedback.FeedBackWebActivity;
import com.tplink.iot.widget.calendar.TPCalendarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.widget.CirclePercentBar;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraBasicInfo;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import eq.SummaryItem;
import eq.SummaryPlayerThumbnail;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SummaryPlayActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ä\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u00013B\t¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0016\u0010\u0011\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000bH\u0002J\b\u0010\u001f\u001a\u00020\u0007H\u0002J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000bH\u0002J\b\u0010\"\u001a\u00020\u0007H\u0002J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000bH\u0002J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0002J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0002J\u0010\u0010+\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0002J\b\u0010,\u001a\u00020\u0007H\u0002J\u0010\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u000bH\u0002J\b\u0010/\u001a\u00020\u0007H\u0002J\u0010\u00100\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0002J\u0010\u00101\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0002J\u0010\u00102\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0002J\u0018\u00105\u001a\u00020\u000b2\u0006\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020(H\u0002J\b\u00106\u001a\u00020\u0007H\u0002J\b\u00107\u001a\u00020\u0007H\u0002J\b\u00108\u001a\u00020\u0007H\u0002J\b\u00109\u001a\u00020\u0007H\u0002J\b\u0010:\u001a\u00020\u0007H\u0002J\b\u0010;\u001a\u00020\u0007H\u0002J\b\u0010<\u001a\u00020\u0007H\u0002J\b\u0010=\u001a\u00020\u0007H\u0002J\u0010\u0010@\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020>H\u0002J\u0012\u0010C\u001a\u00020\u00072\b\u0010B\u001a\u0004\u0018\u00010AH\u0014J\b\u0010D\u001a\u00020\u0007H\u0014J\u0010\u0010F\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0002H\u0016J\b\u0010G\u001a\u00020\u0007H\u0016J\b\u0010H\u001a\u00020\u0007H\u0016J\b\u0010I\u001a\u00020\u0007H\u0014J\b\u0010J\u001a\u00020\u0007H\u0014J\b\u0010K\u001a\u00020\u0007H\u0014J\b\u0010L\u001a\u00020\u0007H\u0014J\b\u0010M\u001a\u00020\u0007H\u0014J\u0010\u0010N\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u001a\u0010S\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020O2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016J\u0010\u0010U\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u0012H\u0016J\u0010\u0010V\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u0012H\u0016J\u0010\u0010X\u001a\u00020\u00072\u0006\u0010W\u001a\u00020\u000bH\u0016J \u0010\\\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020O2\u0006\u0010Z\u001a\u00020O2\u0006\u0010[\u001a\u00020OH\u0016J\u0010\u0010]\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0016J \u0010^\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020O2\u0006\u0010Z\u001a\u00020O2\u0006\u0010[\u001a\u00020OH\u0016J\u0006\u0010_\u001a\u00020\u0007J\b\u0010`\u001a\u00020\u0007H\u0016J\b\u0010a\u001a\u00020\u0007H\u0016R\u0016\u0010d\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010cR\u0016\u0010l\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010cR\u0016\u0010o\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010nR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010|R\u0018\u0010\u0085\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010cR!\u0010\u0088\u0001\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010cR\u0018\u0010\u008c\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010cR\u0018\u0010\u008e\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010cR\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0091\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0091\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0091\u0001R\u001a\u0010¤\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010¦\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0001\u0010\u0091\u0001R\u001a\u0010¨\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0001\u0010\u0091\u0001R\u0019\u0010©\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bc\u0010\u0091\u0001R\u001a\u0010«\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bª\u0001\u0010\u0091\u0001R\u001a\u0010\u00ad\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¬\u0001\u0010\u0091\u0001R\u001a\u0010¯\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b®\u0001\u0010\u0091\u0001R\u001a\u0010³\u0001\u001a\u00030°\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001a\u0010·\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001a\u0010»\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010\u0091\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010\u0091\u0001R\u001c\u0010Á\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010\u0091\u0001R\u001c\u0010Ã\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010\u0091\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010\u0091\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010\u0091\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u0091\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010\u0091\u0001R\u001c\u0010Í\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010\u0091\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u0091\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001a\u0010×\u0001\u001a\u00030Ô\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001a\u0010Ù\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bØ\u0001\u0010\u0091\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001¨\u0006å\u0001"}, d2 = {"Lcom/tplink/iot/dailysummary/view/SummaryPlayActivity;", "Lcom/tplink/iot/dailysummary/view/BaseSummaryActivity;", "Lcom/tplink/iot/dailysummary/viewmodel/SummaryPlayViewModel;", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout$b;", "Lr00/b;", "Lr00/c;", "Lhz/a;", "Lpf0/j;", "Rj", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryVideo;", "summaryVideo", "", "needRefresh", "Uj", "", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClip;", "clipList", "Mj", "", "summaryDuration", "Lze0/q;", "Leq/b;", "Mi", "full", "Hi", "Landroid/content/res/Configuration;", "newConfig", "fk", "Ii", "play", "Ji", "Ki", "show", "Zj", "Gi", "forShare", "Oi", "", "sharePath", "Yj", "Lcom/tplink/libbaseui/base/widget/calendar/a;", "oneDayInfo", "gk", "Sj", "Li", "next", "Tj", "Pi", "Qj", "Kj", "Jj", "a", "b", "Lj", "Qi", "ck", "hk", "nj", "oj", "bk", "dk", "ek", "Lcom/google/android/exoplayer2/PlaybackException;", "error", "Ij", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "viewModel", "Hj", "initDataBinding", "initView", "onRestart", "onPause", "onResume", "onStop", "onDestroy", "onConfigurationChanged", "", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "millisecond", "Lc", "d9", "isTouching", "x4", "year", "month", "day", "Xd", "u8", "Ee", "ak", "hh", "ih", "e", "Z", "mFullScreen", "Lcom/google/android/exoplayer2/r1;", "f", "Lcom/google/android/exoplayer2/r1;", "mPlayer", "g", "mUpdateTimeAxisProgress", "i", "mScrollingTimeAxis", "k", "Lcom/tplink/libbaseui/base/widget/calendar/a;", "mSelectDateInfo", "o", "mTempSelectDateInfo", "Ljava/util/Calendar;", "p", "Ljava/util/Calendar;", "mTempSelectDateCalendar", "q", "mTodayCalendar", "r", "mTodayOneDayInfo", "Lio/reactivex/disposables/b;", "s", "Lio/reactivex/disposables/b;", "mSetVideoTask", "Ljava/lang/Thread;", "v", "Ljava/lang/Thread;", "mSetVideoThread", "w", "mLoadSummaryThumbnailListTask", "x", "mNeedRefreshThumbnailList", "y", "Ljava/util/List;", "mCacheClipList", "z", "mAutoShowPlayerControllerRecord", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mSummaryPlayEnded", "B", "useSoftDecoder", "Landroid/view/View;", "H", "Landroid/view/View;", "mTodayBtn", "I", "mDateSelectorCalendarLayout", "Lcom/tplink/iot/widget/calendar/TPCalendarView;", "L", "Lcom/tplink/iot/widget/calendar/TPCalendarView;", "mScrollCalendar", "Lcom/tplink/libbaseui/base/widget/calendar/scrollCalendar/ScrollCalendar;", "M", "Lcom/tplink/libbaseui/base/widget/calendar/scrollCalendar/ScrollCalendar;", "mScrollCalendarLand", "P", "mLastMonthBtn", "Q", "mNextMonthBtn", "Lcom/tplink/iot/databinding/ActivitySummaryPlayBinding;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/iot/databinding/ActivitySummaryPlayBinding;", "mBinding", "X", "mDownloadBtn", "Y", "mPlayBtn", "mTapRefreshBtn", "p0", "mMuteBtn", "b1", "mShareBtn", "i1", "mViewClipBtn", "Lcom/google/android/exoplayer2/ui/PlayerView;", "p1", "Lcom/google/android/exoplayer2/ui/PlayerView;", "mPlayerView", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout;", "v1", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout;", "mTimeAxis", "Lcom/airbnb/lottie/LottieAnimationView;", "x1", "Lcom/airbnb/lottie/LottieAnimationView;", "mPlayLoadingView", "y1", "mCaptureBtn", "M1", "mCaptureLandBtn", "V1", "mFullscreenBtn", "b2", "mCalenarBtn", "i2", "mViewOtherBtn", "p2", "mFloatIndicatorBtn", "v2", "mBackBtn", "x2", "mBackFullBtn", "y2", "mCalendarBg", "V2", "mFullscreenBg", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV3;", "p3", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV3;", "mProcessDialog", "Lcom/tplink/libbaseui/base/widget/CirclePercentBar;", "v3", "Lcom/tplink/libbaseui/base/widget/CirclePercentBar;", "mPbProcessBar", "m4", "mDownloadDialogView", "Landroid/content/Context;", "n4", "Landroid/content/Context;", "mContext", "Lcom/tplink/iot/Utils/ScreenOrientationListenHelper;", "o4", "Lcom/tplink/iot/Utils/ScreenOrientationListenHelper;", "screenOrientationListenHelper", "<init>", "()V", "q4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryPlayActivity extends BaseSummaryActivity<SummaryPlayViewModel> implements SummaryTimeAxisLayout.b, r00.b, r00.c, hz.a {

    /* JADX INFO: renamed from: q4, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean mSummaryPlayEnded;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean useSoftDecoder;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private View mTodayBtn;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private View mDateSelectorCalendarLayout;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private TPCalendarView mScrollCalendar;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private ScrollCalendar mScrollCalendarLand;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private View mCaptureLandBtn;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private View mLastMonthBtn;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private View mNextMonthBtn;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private View mFullscreenBtn;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private View mFullscreenBg;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private ActivitySummaryPlayBinding mBinding;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private View mDownloadBtn;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private View mPlayBtn;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private View mTapRefreshBtn;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private View mShareBtn;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private View mCalenarBtn;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mFullScreen;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private com.google.android.exoplayer2.r1 mPlayer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mUpdateTimeAxisProgress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mScrollingTimeAxis;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private View mViewClipBtn;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private View mViewOtherBtn;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libbaseui.base.widget.calendar.a mSelectDateInfo;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private View mDownloadDialogView;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private Context mContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libbaseui.base.widget.calendar.a mTempSelectDateInfo;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private ScreenOrientationListenHelper screenOrientationListenHelper;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Calendar mTempSelectDateCalendar;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private View mMuteBtn;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private PlayerView mPlayerView;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private View mFloatIndicatorBtn;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private TPMaterialDialogV3 mProcessDialog;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public Map<Integer, View> f25019p4 = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Calendar mTodayCalendar;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libbaseui.base.widget.calendar.a mTodayOneDayInfo;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mSetVideoTask;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Thread mSetVideoThread;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private SummaryTimeAxisLayout mTimeAxis;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private View mBackBtn;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private CirclePercentBar mPbProcessBar;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mLoadSummaryThumbnailListTask;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean mNeedRefreshThumbnailList;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private LottieAnimationView mPlayLoadingView;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private View mBackFullBtn;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private List<? extends SummaryClip> mCacheClipList;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private View mCaptureBtn;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private View mCalendarBg;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean mAutoShowPlayerControllerRecord;

    /* JADX INFO: renamed from: com.tplink.iot.dailysummary.view.SummaryPlayActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SummaryPlayActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/dailysummary/view/SummaryPlayActivity$a;", "", "Landroid/content/Context;", "context", "", "date", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "alCameraDevice", "Lpf0/j;", "a", "", "PLAYER_STATUS_DEFAULT", "I", "PLAYER_STATUS_DOWNLOADING", "PLAYER_STATUS_DOWNLOAD_EXIST", "PLAYER_STATUS_DOWNLOAD_FAIL", "PLAYER_STATUS_DOWNLOAD_SUCCESS", "PLAYER_STATUS_PAUSE", "PLAYER_STATUS_PLAYING", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String date, ALCameraDevice alCameraDevice) {
            CameraBasicInfo cameraBasicInfoM93clone;
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(date, "date");
            kotlin.jvm.internal.j.h(alCameraDevice, "alCameraDevice");
            Intent intent = new Intent(context, (Class<?>) SummaryPlayActivity.class);
            intent.putExtra("summaryDate", date);
            ALCameraDevice aLCameraDevice = new ALCameraDevice();
            CameraBasicInfo cameraBasicInfo = alCameraDevice.getCameraBasicInfo();
            if (cameraBasicInfo != null && (cameraBasicInfoM93clone = cameraBasicInfo.m93clone()) != null) {
                cameraBasicInfoM93clone.setCameraComponent(null);
                cameraBasicInfoM93clone.setCameraHubSirenStatus(null);
                aLCameraDevice.setCameraBasicInfo(cameraBasicInfoM93clone);
            }
            aLCameraDevice.setCloudIoTDevice(alCameraDevice.getCloudCameraDevice());
            intent.putExtra("cloud_video_device", aLCameraDevice);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SummaryPlayActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25035a;

        static {
            int[] iArr = new int[ScreenOrientationListenHelper.Orientation.values().length];
            try {
                iArr[ScreenOrientationListenHelper.Orientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenOrientationListenHelper.Orientation.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenOrientationListenHelper.Orientation.REVERSE_LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f25035a = iArr;
        }
    }

    /* JADX INFO: compiled from: SummaryPlayActivity.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000f"}, d2 = {"com/tplink/iot/dailysummary/view/SummaryPlayActivity$c", "Lcom/google/android/exoplayer2/i1$e;", "Lcom/google/android/exoplayer2/u1;", "timeline", "", "reason", "Lpf0/j;", "f", "", "playWhenReady", "playbackState", "g0", "Lcom/google/android/exoplayer2/PlaybackException;", "error", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements i1.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.exoplayer2.r1 f25037b;

        c(com.google.android.exoplayer2.r1 r1Var) {
            this.f25037b = r1Var;
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void f(com.google.android.exoplayer2.u1 timeline, int i11) {
            kotlin.jvm.internal.j.h(timeline, "timeline");
            SummaryPlayActivity.this.gh();
            com.google.android.exoplayer2.r1 r1Var = this.f25037b;
            SummaryPlayActivity summaryPlayActivity = SummaryPlayActivity.this;
            if (r1Var.getDuration() > 0) {
                SummaryPlayViewModel summaryPlayViewModelGh = summaryPlayActivity.gh();
                summaryPlayViewModelGh.w4(r1Var.getDuration());
                if (summaryPlayActivity.mNeedRefreshThumbnailList) {
                    summaryPlayActivity.mNeedRefreshThumbnailList = false;
                    summaryPlayViewModelGh.U3();
                }
            }
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void g0(boolean z11, int i11) {
            x0.g gVar;
            qb0.a.e("onPlayerStateChanged: \n playWhenReady = " + z11 + " \n playbackState = " + i11);
            SummaryPlayActivity.this.mSummaryPlayEnded = false;
            if (i11 == 1) {
                SummaryPlayActivity.this.gh().p4(false);
                return;
            }
            if (i11 == 2) {
                com.google.android.exoplayer2.x0 x0VarG0 = this.f25037b.g0();
                if (x0VarG0 != null && (gVar = x0VarG0.f6853b) != null) {
                    obj = gVar.f6907b;
                }
                if (kotlin.jvm.internal.j.c("video/mp4", obj)) {
                    return;
                }
                SummaryPlayActivity.this.gh().n4(true);
                return;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    return;
                }
                SummaryPlayActivity.this.mSummaryPlayEnded = true;
                SummaryPlayViewModel summaryPlayViewModelGh = SummaryPlayActivity.this.gh();
                SummaryPlayActivity summaryPlayActivity = SummaryPlayActivity.this;
                SummaryPlayViewModel summaryPlayViewModel = summaryPlayViewModelGh;
                summaryPlayViewModel.t4(6);
                com.google.android.exoplayer2.r1 r1Var = summaryPlayActivity.mPlayer;
                if ((r1Var != null ? r1Var.g0() : null) != null) {
                    summaryPlayViewModel.I3().setValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            SummaryPlayActivity.this.mAutoShowPlayerControllerRecord = false;
            SummaryPlayViewModel summaryPlayViewModelGh2 = SummaryPlayActivity.this.gh();
            SummaryPlayActivity summaryPlayActivity2 = SummaryPlayActivity.this;
            SummaryPlayViewModel summaryPlayViewModel2 = summaryPlayViewModelGh2;
            summaryPlayViewModel2.r4(summaryPlayActivity2.mUpdateTimeAxisProgress);
            summaryPlayViewModel2.p4(true);
            summaryPlayViewModel2.n4(false);
            summaryPlayViewModel2.t4(z11 ? 5 : 6);
            SummaryPlayViewModel summaryPlayViewModelGh3 = summaryPlayActivity2.gh();
            com.google.android.exoplayer2.r1 r1Var2 = summaryPlayActivity2.mPlayer;
            summaryPlayViewModelGh3.f4((r1Var2 != null ? r1Var2.g1() : null) != null);
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void k(PlaybackException error) {
            kotlin.jvm.internal.j.h(error, "error");
            if (com.tplink.iot.Utils.t0.a() && !SummaryPlayActivity.this.useSoftDecoder && SummaryPlayActivity.this.Ij(error)) {
                SummaryPlayActivity.this.ek();
            } else {
                SummaryPlayActivity.this.gh().o4(true);
            }
            if (error.getMessage() == null) {
                qb0.a.e("onPlayerError : error.message = null");
                return;
            }
            qb0.a.e("onPlayerError : error.message = " + error.getMessage());
        }
    }

    /* JADX INFO: compiled from: SummaryPlayActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/dailysummary/view/SummaryPlayActivity$d", "Lcom/tplink/iot/dailysummary/widget/SummaryRetryCreateDialogFragment$b;", "Lpf0/j;", "a", "b", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements SummaryRetryCreateDialogFragment.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SummaryRetryCreateDialogFragment f25039b;

        d(SummaryRetryCreateDialogFragment summaryRetryCreateDialogFragment) {
            this.f25039b = summaryRetryCreateDialogFragment;
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void a() {
            SummaryPlayActivity.this.gh().M2();
            this.f25039b.dismiss();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void b() {
            Intent intent = new Intent();
            SummaryPlayActivity summaryPlayActivity = SummaryPlayActivity.this;
            SummaryRetryCreateDialogFragment summaryRetryCreateDialogFragment = this.f25039b;
            intent.setClass(summaryPlayActivity, FeedBackWebActivity.class);
            intent.putExtra("feed_back_faq_params", kt.d.d(summaryRetryCreateDialogFragment.requireContext()));
            this.f25039b.startActivity(intent);
            this.f25039b.dismiss();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void cancel() {
            this.f25039b.dismiss();
        }
    }

    public SummaryPlayActivity() {
        super(SummaryPlayViewModel.class);
        com.tplink.iot.Utils.t0.a();
        this.useSoftDecoder = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Aj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ej(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Gi() {
        Bitmap bitmap;
        PlayerView playerView = this.mPlayerView;
        pf0.j jVar = null;
        if (playerView == null) {
            kotlin.jvm.internal.j.y("mPlayerView");
            playerView = null;
        }
        View videoSurfaceView = playerView.getVideoSurfaceView();
        TextureView textureView = videoSurfaceView instanceof TextureView ? (TextureView) videoSurfaceView : null;
        if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
            gh().F2(bitmap);
            jVar = pf0.j.f86523a;
        }
        if (jVar == null) {
            qb0.a.e("capturePic failed: get NULL bitmap from TextureView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Hi(boolean z11) {
        if (this.mFullScreen != z11) {
            this.mFullScreen = z11;
            setRequestedOrientation(!z11 ? 1 : 0);
        }
    }

    private final void Ii() {
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            if (this.mSummaryPlayEnded) {
                r1Var.seekTo(0L);
                return;
            }
            boolean z11 = !r1Var.v();
            r1Var.I(z11);
            gh().t4(z11 ? 5 : 6);
            gh().u4(!z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Ij(PlaybackException error) {
        int i11 = error.errorCode;
        return i11 == 4001 || i11 == 4002 || i11 == 4003 || i11 == 4004 || i11 == 4005;
    }

    private final void Ji(boolean z11) {
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            r1Var.I(z11);
            gh().t4(z11 ? 5 : 6);
            gh().u4(!z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Jj(com.tplink.libbaseui.base.widget.calendar.a oneDayInfo) {
        com.tplink.libbaseui.base.widget.calendar.a aVar = this.mTodayOneDayInfo;
        return aVar != null && aVar.b(oneDayInfo) == 0;
    }

    private final void Ki() {
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            r1Var.B1((r1Var.i1() > 0.0f ? 1 : (r1Var.i1() == 0.0f ? 0 : -1)) == 0 ? 1.0f : 0.0f);
            gh().J2(r1Var.i1() == 0.0f);
        }
    }

    private final boolean Kj(com.tplink.libbaseui.base.widget.calendar.a oneDayInfo) {
        com.tplink.libbaseui.base.widget.calendar.a aVar = this.mTodayOneDayInfo;
        return aVar != null && aVar.e() == oneDayInfo.e() && aVar.d() == oneDayInfo.d();
    }

    private final void Li() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.setTimeZone(TimeZone.getTimeZone(TimeZone.getDefault().getID()));
        Sj(new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5)));
    }

    private final boolean Lj(com.tplink.libbaseui.base.widget.calendar.a a11, com.tplink.libbaseui.base.widget.calendar.a b11) {
        return a11.e() == b11.e() && a11.d() == b11.d() && a11.c() == b11.c();
    }

    private final ze0.q<SummaryPlayerThumbnail> Mi(final List<? extends SummaryClip> clipList, final long summaryDuration) {
        Object next;
        String uri;
        String uri2;
        SummaryImage thumbnail;
        SummaryItem value = gh().P3().getValue();
        String uri3 = null;
        String uri4 = (value == null || (thumbnail = value.getThumbnail()) == null) ? null : thumbnail.getUri();
        if (uri4 == null) {
            uri4 = "";
        }
        List<? extends SummaryClip> list = clipList;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List<SummaryImage> image = ((SummaryClip) next).getImage();
            boolean z11 = false;
            if (image != null) {
                kotlin.jvm.internal.j.g(image, "image");
                SummaryImage summaryImage = (SummaryImage) CollectionsKt___CollectionsKt.N(image);
                if (summaryImage != null && (uri2 = summaryImage.getUri()) != null) {
                    kotlin.jvm.internal.j.g(uri2, "uri");
                    if (uri2.length() > 0) {
                        z11 = true;
                    }
                }
            }
            if (z11) {
                break;
            }
        }
        SummaryClip summaryClip = (SummaryClip) next;
        if (summaryClip != null) {
            List<SummaryImage> image2 = summaryClip.getImage();
            if (image2 != null) {
                kotlin.jvm.internal.j.g(image2, "image");
                SummaryImage summaryImage2 = (SummaryImage) CollectionsKt___CollectionsKt.N(image2);
                if (summaryImage2 != null) {
                    uri3 = summaryImage2.getUri();
                }
            }
            if (uri3 != null) {
                uri4 = uri3;
            }
        }
        final ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            List<SummaryImage> image3 = ((SummaryClip) it2.next()).getImage();
            if (image3 != null) {
                kotlin.jvm.internal.j.g(image3, "image");
                SummaryImage summaryImage3 = (SummaryImage) CollectionsKt___CollectionsKt.N(image3);
                if (summaryImage3 != null && (uri = summaryImage3.getUri()) != null) {
                    kotlin.jvm.internal.j.g(uri, "uri");
                    uri4 = uri;
                }
            }
            arrayList.add(uri4);
        }
        ze0.q<SummaryPlayerThumbnail> qVarO = ze0.q.o(new ze0.s() { // from class: com.tplink.iot.dailysummary.view.r2
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                SummaryPlayActivity.Ni(clipList, this, arrayList, summaryDuration, rVar);
            }
        });
        kotlin.jvm.internal.j.g(qVarO, "create { emitter ->\n    …}\n            }\n        }");
        return qVarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079 A[LOOP:0: B:9:0x0047->B:21:0x0079, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c A[EDGE_INSN: B:27:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x0047->B:21:0x0079], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Mj(final java.util.List<? extends com.tplink.iot.dailysummary.network.bean.common.SummaryClip> r11) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.dailysummary.view.SummaryPlayActivity.Mj(java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ni(List clipList, SummaryPlayActivity this$0, List thumbnailUrlList, long j11, ze0.r emitter) {
        Bitmap bitmapC;
        boolean z11;
        String str;
        kotlin.jvm.internal.j.h(clipList, "$clipList");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(thumbnailUrlList, "$thumbnailUrlList");
        kotlin.jvm.internal.j.h(emitter, "emitter");
        int size = clipList.size();
        for (int i11 = 0; i11 < size; i11++) {
            SummaryClip summaryClip = (SummaryClip) clipList.get(i11);
            try {
                bitmapC = com.tplink.iot.dailysummary.util.b.c(this$0, summaryClip);
            } catch (Exception e11) {
                qb0.a.e("createSummaryThumbnail Glide Exception: " + e11.getMessage());
                bitmapC = null;
            }
            if (bitmapC == null && (str = (String) CollectionsKt___CollectionsKt.O(thumbnailUrlList, i11)) != null) {
                try {
                    SummaryImage summaryImage = new SummaryImage();
                    summaryImage.setUri(str);
                    summaryClip.setImage(kotlin.collections.q.d(summaryImage));
                    bitmapC = com.tplink.iot.dailysummary.util.b.c(this$0, summaryClip);
                } catch (Exception e12) {
                    qb0.a.e("createSummaryThumbnail Glide Exception: " + e12.getMessage());
                }
            }
            if (bitmapC == null) {
                z11 = false;
            } else {
                if (bitmapC.isRecycled()) {
                    qb0.a.b("createSummaryThumbnail: \n bitmap(" + bitmapC + ") isRecycled");
                }
                Long splitPoint = summaryClip.getSplitPoint();
                kotlin.jvm.internal.j.g(splitPoint, "clip.splitPoint");
                if (splitPoint.longValue() <= j11) {
                    Long splitPoint2 = summaryClip.getSplitPoint();
                    kotlin.jvm.internal.j.g(splitPoint2, "clip.splitPoint");
                    emitter.onNext(new SummaryPlayerThumbnail(bitmapC, splitPoint2.longValue()));
                    z11 = false;
                } else {
                    emitter.onNext(new SummaryPlayerThumbnail(bitmapC, j11));
                    z11 = true;
                }
            }
            if (z11) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Oi(boolean z11) {
        Qi();
        gh().Y2(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oj(LinkedList thumbnailList, List clipList) {
        kotlin.jvm.internal.j.h(thumbnailList, "$thumbnailList");
        kotlin.jvm.internal.j.h(clipList, "$clipList");
        qb0.a.b("loadSummaryThumbnailList: finally -> \n {mThumbnailList.size = " + thumbnailList.size() + " \n clipList.size = " + clipList.size() + ' ');
    }

    private final void Pi() {
        ScrollCalendar scrollCalendar;
        if (this.mTodayCalendar == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeZone(TimeZone.getTimeZone(TimeZone.getDefault().getID()));
            calendar.setTimeInMillis(System.currentTimeMillis());
            this.mTodayOneDayInfo = new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
            this.mTodayCalendar = calendar;
        }
        if (getRequestedOrientation() == 0) {
            Calendar calendar2 = this.mTodayCalendar;
            if (calendar2 != null && (scrollCalendar = this.mScrollCalendarLand) != null) {
                scrollCalendar.d(calendar2);
                scrollCalendar.setCurrentDate(new com.tplink.libbaseui.base.widget.calendar.a(calendar2.get(1), calendar2.get(2) + 1, calendar2.get(5)));
                scrollCalendar.setMonthDateClickListener(this);
                scrollCalendar.setOnMonthSelectedListener(this);
                List<com.tplink.libbaseui.base.widget.calendar.a> value = gh().g3().getValue();
                if (value == null) {
                    value = kotlin.collections.r.i();
                }
                scrollCalendar.setMarkDays(value);
                List<com.tplink.libbaseui.base.widget.calendar.a> value2 = gh().e3().getValue();
                if (value2 == null) {
                    value2 = kotlin.collections.r.i();
                }
                scrollCalendar.setEnableDays(value2);
            }
        } else {
            TPCalendarView tPCalendarView = this.mScrollCalendar;
            if (tPCalendarView != null) {
                String id2 = TimeZone.getDefault().getID();
                kotlin.jvm.internal.j.g(id2, "getDefault().id");
                tPCalendarView.setTimeZone(id2, 33);
                tPCalendarView.setOnDateSelectListener(this);
                tPCalendarView.setMarkedDate(gh().g3().getValue());
                List<com.tplink.libbaseui.base.widget.calendar.a> value3 = gh().e3().getValue();
                if (value3 == null) {
                    value3 = kotlin.collections.r.i();
                }
                tPCalendarView.setEnableDate(value3);
            }
        }
        com.tplink.libbaseui.base.widget.calendar.a aVar = this.mSelectDateInfo;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("mSelectDateInfo");
            aVar = null;
        }
        Qj(aVar);
        gh().d4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Qi() {
        TPMaterialDialogV3 tPMaterialDialogV3 = this.mProcessDialog;
        if (tPMaterialDialogV3 != null && tPMaterialDialogV3.isShowing()) {
            tPMaterialDialogV3.dismiss();
        }
        View view = null;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.download_process, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_download_state);
        if (textView != null) {
            textView.setText(R.string.downloading);
        }
        kotlin.jvm.internal.j.g(viewInflate, "from(this).inflate(R.lay…ownloading)\n            }");
        this.mDownloadDialogView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.pb_process);
        CirclePercentBar circlePercentBar = (CirclePercentBar) viewFindViewById;
        circlePercentBar.setListener(new CirclePercentBar.c() { // from class: com.tplink.iot.dailysummary.view.m2
            @Override // com.tplink.libbaseui.base.widget.CirclePercentBar.c
            public final void g7() {
                SummaryPlayActivity.Ri(this.f25146a);
            }
        });
        kotlin.jvm.internal.j.g(viewFindViewById, "mDownloadDialogView.find…wnload(false) }\n        }");
        this.mPbProcessBar = circlePercentBar;
        TPMaterialDialogV3.Builder builder = new TPMaterialDialogV3.Builder(this);
        View view2 = this.mDownloadDialogView;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("mDownloadDialogView");
            view2 = null;
        }
        final TPMaterialDialogV3 tPMaterialDialogV3Create = builder.setView(view2).setCancelable(false).c(false).create();
        View view3 = this.mDownloadDialogView;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("mDownloadDialogView");
        } else {
            view = view3;
        }
        ((Button) view.findViewById(R.id.btn_negative)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                SummaryPlayActivity.Si(this.f25150a, tPMaterialDialogV3Create, view4);
            }
        });
        if (!tPMaterialDialogV3Create.isShowing()) {
            tPMaterialDialogV3Create.show();
        }
        this.mProcessDialog = tPMaterialDialogV3Create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Qj(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        com.tplink.libbaseui.base.widget.calendar.a aVar2;
        this.mSelectDateInfo = aVar;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("mSelectDateInfo");
            aVar2 = null;
        } else {
            aVar2 = aVar;
        }
        this.mTempSelectDateInfo = aVar2;
        ScrollCalendar scrollCalendar = this.mScrollCalendarLand;
        if (scrollCalendar != null) {
            scrollCalendar.setSelectedDay(aVar);
        }
        TPCalendarView tPCalendarView = this.mScrollCalendar;
        if (tPCalendarView != null) {
            tPCalendarView.m(aVar);
        }
        gh().h4(!Kj(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ri(SummaryPlayActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Oi(false);
    }

    private final void Rj() {
        ALCameraDevice cameraDevice = gh().getCameraDevice();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        int i12 = DeviceModel.fromValue(cameraDevice.getModel()) == DeviceModel.CAMERA_DOORBELL_D230 ? (displayMetrics.widthPixels / 4) * 3 : (displayMetrics.widthPixels / 16) * 9;
        ActivitySummaryPlayBinding activitySummaryPlayBinding = this.mBinding;
        if (activitySummaryPlayBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activitySummaryPlayBinding = null;
        }
        ConstraintLayout constraintLayout = activitySummaryPlayBinding.X;
        ViewGroup.LayoutParams layoutParams = constraintLayout != null ? constraintLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = i11;
            layoutParams.height = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Si(SummaryPlayActivity this$0, TPMaterialDialogV3 this_apply, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this$0.gh().E2();
        this_apply.dismiss();
    }

    private final void Sj(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        if (this.mTodayCalendar != null) {
            com.tplink.libbaseui.base.widget.calendar.a aVar2 = this.mTodayOneDayInfo;
            if (!(aVar2 == null || (aVar2.e() >= aVar.e() && (aVar2.e() != aVar.e() || (aVar2.d() >= aVar.d() && (aVar2.d() != aVar.d() || aVar2.c() >= aVar.c())))))) {
                Li();
                return;
            }
            ScrollCalendar scrollCalendar = this.mScrollCalendarLand;
            if (scrollCalendar != null) {
                scrollCalendar.setSelectedDay(aVar);
                scrollCalendar.setSelectMonth(aVar);
            }
            com.tplink.libbaseui.base.widget.calendar.a aVar3 = this.mSelectDateInfo;
            if (aVar3 == null) {
                kotlin.jvm.internal.j.y("mSelectDateInfo");
                aVar3 = null;
            }
            if (Lj(aVar, aVar3)) {
                return;
            }
            com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
            if (r1Var != null) {
                r1Var.I(false);
                r1Var.d0();
            }
            this.mSelectDateInfo = aVar;
            gk(aVar);
            SummaryPlayViewModel summaryPlayViewModelGh = gh();
            summaryPlayViewModelGh.j4(aVar);
            summaryPlayViewModelGh.h4(!Kj(aVar));
            summaryPlayViewModelGh.c4();
            Zj(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ti(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ii();
    }

    private final void Tj(boolean z11) {
        if (this.mTempSelectDateCalendar == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeZone(TimeZone.getTimeZone(TimeZone.getDefault().getID()));
            this.mTempSelectDateCalendar = calendar;
        }
        Calendar calendar2 = this.mTempSelectDateCalendar;
        if (calendar2 != null) {
            com.tplink.libbaseui.base.widget.calendar.a aVar = this.mTempSelectDateInfo;
            com.tplink.libbaseui.base.widget.calendar.a aVar2 = null;
            if (aVar == null) {
                kotlin.jvm.internal.j.y("mTempSelectDateInfo");
                aVar = null;
            }
            int iE = aVar.e();
            com.tplink.libbaseui.base.widget.calendar.a aVar3 = this.mTempSelectDateInfo;
            if (aVar3 == null) {
                kotlin.jvm.internal.j.y("mTempSelectDateInfo");
                aVar3 = null;
            }
            int iD = aVar3.d() - 1;
            com.tplink.libbaseui.base.widget.calendar.a aVar4 = this.mTempSelectDateInfo;
            if (aVar4 == null) {
                kotlin.jvm.internal.j.y("mTempSelectDateInfo");
                aVar4 = null;
            }
            calendar2.set(iE, iD, aVar4.c());
            calendar2.add(2, z11 ? 1 : -1);
            com.tplink.libbaseui.base.widget.calendar.a aVar5 = new com.tplink.libbaseui.base.widget.calendar.a(calendar2.get(1), calendar2.get(2) + 1, 1);
            this.mTempSelectDateInfo = aVar5;
            ScrollCalendar scrollCalendar = this.mScrollCalendarLand;
            if (scrollCalendar != null) {
                scrollCalendar.setSelectMonth(aVar5);
            }
            com.tplink.libbaseui.base.widget.calendar.a aVar6 = this.mTempSelectDateInfo;
            if (aVar6 == null) {
                kotlin.jvm.internal.j.y("mTempSelectDateInfo");
            } else {
                aVar2 = aVar6;
            }
            gk(aVar2);
            if (this.mTodayCalendar != null) {
                gh().h4(!com.tplink.libbaseui.base.utils.a0.m(this.mTempSelectDateCalendar, r8));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ui(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ki();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Uj(final SummaryVideo summaryVideo, final boolean z11) {
        io.reactivex.disposables.b bVar = this.mSetVideoTask;
        if (bVar != null) {
            bVar.dispose();
        }
        ze0.q qVarO0 = ze0.q.o(new ze0.s() { // from class: com.tplink.iot.dailysummary.view.l1
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Throwable {
                SummaryPlayActivity.Xj(this.f25139a, summaryVideo, rVar);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<com.google.android.exoplayer2.source.k, pf0.j> lVar = new yf0.l<com.google.android.exoplayer2.source.k, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$setVideo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(com.google.android.exoplayer2.source.k kVar) {
                invoke2(kVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(com.google.android.exoplayer2.source.k kVar) {
                com.google.android.exoplayer2.r1 r1Var = this.this$0.mPlayer;
                if (r1Var != null) {
                    SummaryPlayActivity summaryPlayActivity = this.this$0;
                    boolean z12 = z11;
                    summaryPlayActivity.mAutoShowPlayerControllerRecord = false;
                    if (z12) {
                        summaryPlayActivity.mNeedRefreshThumbnailList = true;
                    }
                    r1Var.k(kVar);
                    r1Var.prepare();
                    SummaryPlayViewModel summaryPlayViewModelGh = summaryPlayActivity.gh();
                    r1Var.Q(summaryPlayViewModelGh.getPlayerCurrentWindow(), summaryPlayViewModelGh.getPlayerPlaybackPosition());
                    r1Var.I(summaryPlayViewModelGh.getPlayerPlayWhenReady() || z12);
                }
            }
        };
        df0.g gVar = new df0.g() { // from class: com.tplink.iot.dailysummary.view.m1
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayActivity.Vj(lVar, obj);
            }
        };
        final SummaryPlayActivity$setVideo$3 summaryPlayActivity$setVideo$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$setVideo$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("setVideo failed: " + th2.getMessage());
            }
        };
        this.mSetVideoTask = qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.dailysummary.view.n1
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayActivity.Wj(summaryPlayActivity$setVideo$3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vi(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Oi(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wi(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Li();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xi(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Oi(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xj(SummaryPlayActivity this$0, SummaryVideo summaryVideo, ze0.r it) throws Throwable {
        String strE;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(summaryVideo, "$summaryVideo");
        kotlin.jvm.internal.j.h(it, "it");
        Thread threadCurrentThread = Thread.currentThread();
        this$0.mSetVideoThread = threadCurrentThread;
        String uri = summaryVideo.getUri();
        String m3u8 = summaryVideo.getM3u8();
        if (m3u8 == null || m3u8.length() == 0) {
            Uri uri2 = Uri.parse(uri);
            if (kotlin.jvm.internal.j.c(threadCurrentThread, this$0.mSetVideoThread)) {
                com.google.android.exoplayer2.x0 x0VarA = new x0.c().m(uri2).i("video/mp4").a();
                kotlin.jvm.internal.j.g(x0VarA, "Builder().setUri(uri)\n  …eTypes.VIDEO_MP4).build()");
                Context context = this$0.mContext;
                kotlin.jvm.internal.j.e(context);
                it.onNext(new com.google.android.exoplayer2.source.e(context).a(x0VarA));
                return;
            }
            return;
        }
        DecryptionInfo decryptionInfo = summaryVideo.getDecryptionInfo();
        String key = decryptionInfo != null ? decryptionInfo.getKey() : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str = File.separator;
        sb2.append(str);
        sb2.append("cloudvideo");
        sb2.append(str);
        sb2.append("video_hls.key");
        String string = sb2.toString();
        if (key != null) {
            d00.a.h(string, ac0.a.b(key));
        }
        if (key != null) {
            strE = d00.a.f(ac0.a.a(m3u8), uri, "file://" + string);
        } else {
            strE = d00.a.e(ac0.a.a(m3u8), uri);
        }
        qb0.a.e("setVideo: m3u8FileStr = \n" + strE);
        String str2 = a80.d.k() + str + "videosummary" + str + "playing.m3u8";
        d00.a.i(str2, strE);
        Uri uri3 = Uri.parse("file://" + str2);
        if (kotlin.jvm.internal.j.c(threadCurrentThread, this$0.mSetVideoThread)) {
            com.google.android.exoplayer2.x0 x0VarA2 = new x0.c().m(uri3).i("application/x-mpegURL").a();
            kotlin.jvm.internal.j.g(x0VarA2, "Builder().setUri(uri)\n  …APPLICATION_M3U8).build()");
            Context context2 = this$0.mContext;
            kotlin.jvm.internal.j.e(context2);
            g.b bVar = new g.b(new com.google.android.exoplayer2.upstream.d(context2));
            bVar.c(new xo.a());
            bVar.d(new yo.a());
            it.onNext(bVar.a(x0VarA2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yi(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Yj(String str) {
        Uri uriInsert;
        try {
            File file = new File(str);
            if (!file.exists()) {
                qb0.a.e("share file is not exist!");
                return;
            }
            if (kotlin.jvm.internal.j.c("file", Uri.fromFile(file).getScheme())) {
                try {
                    uriInsert = FileProvider.getUriForFile(this, a80.d.t() + ".provider", file);
                } catch (IllegalArgumentException e11) {
                    qb0.a.e("Exception: " + e11.getMessage());
                    e11.printStackTrace();
                    return;
                }
            } else {
                uriInsert = getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new ContentValues());
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("video/*");
            intent.putExtra("android.intent.extra.STREAM", uriInsert);
            startActivity(Intent.createChooser(intent, getString(R.string.memory_share)));
        } catch (Exception e12) {
            qb0.a.e("shareSummary: " + e12.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zi(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Hi(false);
    }

    private final void Zj(boolean z11) {
        gh().s4(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Hi(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Gi();
    }

    private final void bk() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.screenOrientationListenHelper;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Gi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ck() {
        this.mUpdateTimeAxisProgress = true;
        sf0.a.b(false, false, null, null, 0, new yf0.a<pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$startUpdateTimeAxisProgress$1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() throws InterruptedException {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws InterruptedException {
                while (this.this$0.mUpdateTimeAxisProgress) {
                    this.this$0.gh().r4(true);
                    Thread.sleep(16L);
                }
            }
        }, 31, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Zj(true);
    }

    private final void dk() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.screenOrientationListenHelper;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ej(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Zj(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ek() {
        if (this.useSoftDecoder) {
            return;
        }
        this.useSoftDecoder = true;
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            r1Var.release();
        }
        nj();
        SummaryVideo it = gh().R3().getValue();
        if (it != null) {
            kotlin.jvm.internal.j.g(it, "it");
            Uj(it, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Zj(true);
    }

    private final void fk(Configuration configuration) {
        if (configuration.orientation == 2) {
            Window window = getWindow();
            window.getDecorView().setSystemUiVisibility(4102);
            window.setFlags(1024, 1024);
            return;
        }
        Window window2 = getWindow();
        window2.getDecorView().setSystemUiVisibility(256);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        window2.getAttributes().flags = attributes.flags & (-1025);
        window2.setAttributes(attributes);
        window2.clearFlags(512);
        Rj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().L2();
    }

    private final void gk(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%04d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(aVar.e()), Integer.valueOf(aVar.d())}, 2));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        gh().i4(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().I2();
    }

    private final void hk() {
        List<SummaryClip> value;
        String summaryDate;
        SummaryItem value2;
        String uuid;
        Hi(false);
        SummaryPlayViewModel summaryPlayViewModelGh = gh();
        Long currentTime = summaryPlayViewModelGh.p3().getValue();
        if (currentTime == null || (value = summaryPlayViewModelGh.M3().getValue()) == null || (summaryDate = summaryPlayViewModelGh.h3().getValue()) == null || (value2 = summaryPlayViewModelGh.P3().getValue()) == null || (uuid = value2.getUuid()) == null) {
            return;
        }
        int size = value.size();
        for (int i11 = 0; i11 < size; i11++) {
            Long value3 = summaryPlayViewModelGh.O3().getValue();
            if (value3 == null) {
                value3 = 0L;
            }
            kotlin.jvm.internal.j.g(value3, "getSummaryDuration().value ?: 0");
            long jLongValue = value3.longValue();
            if (i11 != value.size() - 1) {
                Long splitPoint = value.get(i11).getSplitPoint();
                kotlin.jvm.internal.j.g(splitPoint, "summaryClipList[index].splitPoint");
                jLongValue = Math.min(splitPoint.longValue(), jLongValue);
            }
            kotlin.jvm.internal.j.g(currentTime, "currentTime");
            if (jLongValue > currentTime.longValue()) {
                SummaryClipListActivity.Companion aVar = SummaryClipListActivity.INSTANCE;
                ALCameraDevice cameraDevice = summaryPlayViewModelGh.getCameraDevice();
                kotlin.jvm.internal.j.g(summaryDate, "summaryDate");
                String uuid2 = value.get(i11).getUuid();
                kotlin.jvm.internal.j.g(uuid2, "summaryClipList[index].uuid");
                aVar.a(this, cameraDevice, summaryDate, uuid, uuid2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ij(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Tj(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Tj(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().c4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.hk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mj(SummaryPlayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ak();
    }

    private final void nj() {
        j00.d dVar = new j00.d(this, this.useSoftDecoder);
        dVar.i(2);
        com.google.android.exoplayer2.r1 r1VarZ = new r1.b(this, dVar).z();
        r1VarZ.V(new c(r1VarZ));
        this.mPlayer = r1VarZ;
        PlayerView playerView = this.mPlayerView;
        if (playerView == null) {
            kotlin.jvm.internal.j.y("mPlayerView");
            playerView = null;
        }
        playerView.setPlayer(this.mPlayer);
        this.mUpdateTimeAxisProgress = false;
    }

    private final void oj() {
        if (this.screenOrientationListenHelper != null) {
            return;
        }
        ScreenOrientationListenHelper screenOrientationListenHelper = new ScreenOrientationListenHelper(this);
        screenOrientationListenHelper.f(new ScreenOrientationListenHelper.b() { // from class: com.tplink.iot.dailysummary.view.l2
            @Override // com.tplink.iot.Utils.ScreenOrientationListenHelper.b
            public final void a(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
                SummaryPlayActivity.pj(this.f25141a, z11, orientation);
            }
        });
        this.screenOrientationListenHelper = screenOrientationListenHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pj(SummaryPlayActivity this$0, boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z11 && ScreenOrientationListenHelper.e(this$0) && orientation != null) {
            int i11 = b.f25035a[orientation.ordinal()];
            int i12 = 1;
            if (i11 != 1) {
                if (i11 == 2) {
                    i12 = 0;
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i12 = 8;
                }
            }
            this$0.setRequestedOrientation(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // hz.a
    public void Ee(int i11, int i12, int i13) {
        Sj(new com.tplink.libbaseui.base.widget.calendar.a(i11, i12 + 1, i13));
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    /* JADX INFO: renamed from: Hj, reason: merged with bridge method [inline-methods] */
    public void jh(SummaryPlayViewModel viewModel) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        SummaryPlayViewModel summaryPlayViewModelGh = gh();
        com.tplink.libbaseui.base.widget.calendar.a aVar = this.mSelectDateInfo;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("mSelectDateInfo");
            aVar = null;
        }
        summaryPlayViewModelGh.j4(aVar);
        summaryPlayViewModelGh.Y3();
    }

    @Override // com.tplink.iot.dailysummary.widget.SummaryTimeAxisLayout.b
    public void Lc(long j11) {
        this.mScrollingTimeAxis = true;
        gh().b4(j11);
    }

    @Override // r00.b
    public void Xd(int i11, int i12, int i13) {
        Sj(new com.tplink.libbaseui.base.widget.calendar.a(i11, i12 + 1, i13));
    }

    public final void ak() {
        SummaryRetryCreateDialogFragment summaryRetryCreateDialogFragment = new SummaryRetryCreateDialogFragment();
        summaryRetryCreateDialogFragment.Jc(new d(summaryRetryCreateDialogFragment));
        summaryRetryCreateDialogFragment.setCancelable(false);
        summaryRetryCreateDialogFragment.show(getSupportFragmentManager(), "SummaryRetryCreateDialogFragment");
    }

    @Override // com.tplink.iot.dailysummary.widget.SummaryTimeAxisLayout.b
    public void d9(long j11) {
        this.mUpdateTimeAxisProgress = false;
        gh().t4(6);
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            r1Var.seekTo(j11);
        }
        this.mScrollingTimeAxis = false;
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void hh() {
        View view = this.mPlayBtn;
        ActivitySummaryPlayBinding activitySummaryPlayBinding = null;
        if (view == null) {
            kotlin.jvm.internal.j.y("mPlayBtn");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SummaryPlayActivity.Ti(this.f25158a, view2);
            }
        });
        View view2 = this.mMuteBtn;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("mMuteBtn");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                SummaryPlayActivity.Ui(this.f25098a, view3);
            }
        });
        View view3 = this.mDownloadBtn;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("mDownloadBtn");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                SummaryPlayActivity.Vi(this.f25102a, view4);
            }
        });
        View view4 = this.mTodayBtn;
        if (view4 != null) {
            view4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.d2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    SummaryPlayActivity.Wi(this.f25106a, view5);
                }
            });
        }
        View view5 = this.mShareBtn;
        if (view5 == null) {
            kotlin.jvm.internal.j.y("mShareBtn");
            view5 = null;
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.e2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                SummaryPlayActivity.Xi(this.f25110a, view6);
            }
        });
        View view6 = this.mBackBtn;
        if (view6 != null) {
            view6.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.f2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    SummaryPlayActivity.Yi(this.f25115a, view7);
                }
            });
        }
        View view7 = this.mBackFullBtn;
        if (view7 != null) {
            view7.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.g2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view8) {
                    SummaryPlayActivity.Zi(this.f25119a, view8);
                }
            });
        }
        View view8 = this.mFullscreenBtn;
        if (view8 != null) {
            view8.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.h2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view9) {
                    SummaryPlayActivity.aj(this.f25123a, view9);
                }
            });
        }
        View view9 = this.mCaptureBtn;
        if (view9 != null) {
            view9.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.i2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view10) {
                    SummaryPlayActivity.bj(this.f25127a, view10);
                }
            });
        }
        View view10 = this.mCaptureLandBtn;
        if (view10 != null) {
            view10.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.j2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view11) {
                    SummaryPlayActivity.cj(this.f25132a, view11);
                }
            });
        }
        View view11 = this.mCalenarBtn;
        if (view11 != null) {
            view11.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.q1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view12) {
                    SummaryPlayActivity.dj(this.f25163a, view12);
                }
            });
        }
        View view12 = this.mCalendarBg;
        if (view12 != null) {
            view12.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.r1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view13) {
                    SummaryPlayActivity.ej(this.f25167a, view13);
                }
            });
        }
        View view13 = this.mViewOtherBtn;
        if (view13 != null) {
            view13.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.s1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view14) {
                    SummaryPlayActivity.fj(this.f25174a, view14);
                }
            });
        }
        View view14 = this.mFullscreenBg;
        if (view14 != null) {
            view14.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.t1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view15) {
                    SummaryPlayActivity.gj(this.f25178a, view15);
                }
            });
        }
        View view15 = this.mFloatIndicatorBtn;
        if (view15 != null) {
            view15.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.u1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view16) {
                    SummaryPlayActivity.hj(this.f25182a, view16);
                }
            });
        }
        View view16 = this.mLastMonthBtn;
        if (view16 != null) {
            view16.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.v1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view17) {
                    SummaryPlayActivity.ij(this.f25186a, view17);
                }
            });
        }
        View view17 = this.mNextMonthBtn;
        if (view17 != null) {
            view17.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.w1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view18) {
                    SummaryPlayActivity.jj(this.f25195a, view18);
                }
            });
        }
        View view18 = this.mTapRefreshBtn;
        if (view18 == null) {
            kotlin.jvm.internal.j.y("mTapRefreshBtn");
            view18 = null;
        }
        view18.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view19) {
                SummaryPlayActivity.kj(this.f25199a, view19);
            }
        });
        View view19 = this.mViewClipBtn;
        if (view19 == null) {
            kotlin.jvm.internal.j.y("mViewClipBtn");
            view19 = null;
        }
        view19.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view20) {
                SummaryPlayActivity.lj(this.f25203a, view20);
            }
        });
        ActivitySummaryPlayBinding activitySummaryPlayBinding2 = this.mBinding;
        if (activitySummaryPlayBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activitySummaryPlayBinding = activitySummaryPlayBinding2;
        }
        activitySummaryPlayBinding.f29940d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view20) {
                SummaryPlayActivity.mj(this.f25043a, view20);
            }
        });
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void ih() {
        final SummaryPlayViewModel summaryPlayViewModelGh = gh();
        LiveData<List<com.tplink.libbaseui.base.widget.calendar.a>> liveDataG3 = summaryPlayViewModelGh.g3();
        final yf0.l<List<? extends com.tplink.libbaseui.base.widget.calendar.a>, pf0.j> lVar = new yf0.l<List<? extends com.tplink.libbaseui.base.widget.calendar.a>, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends com.tplink.libbaseui.base.widget.calendar.a> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends com.tplink.libbaseui.base.widget.calendar.a> list) {
                TPCalendarView tPCalendarView = this.this$0.mScrollCalendar;
                if (tPCalendarView != null) {
                    tPCalendarView.setMarkedDate(list);
                }
                ScrollCalendar scrollCalendar = this.this$0.mScrollCalendarLand;
                if (scrollCalendar != null) {
                    scrollCalendar.setMarkDays(list);
                }
            }
        };
        liveDataG3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.d1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.tj(lVar, obj);
            }
        });
        LiveData<List<com.tplink.libbaseui.base.widget.calendar.a>> liveDataE3 = summaryPlayViewModelGh.e3();
        final yf0.l<List<? extends com.tplink.libbaseui.base.widget.calendar.a>, pf0.j> lVar2 = new yf0.l<List<? extends com.tplink.libbaseui.base.widget.calendar.a>, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends com.tplink.libbaseui.base.widget.calendar.a> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends com.tplink.libbaseui.base.widget.calendar.a> list) {
                TPCalendarView tPCalendarView = this.this$0.mScrollCalendar;
                if (tPCalendarView != null) {
                    tPCalendarView.setEnableDate(list);
                }
                ScrollCalendar scrollCalendar = this.this$0.mScrollCalendarLand;
                if (scrollCalendar != null) {
                    scrollCalendar.setEnableDays(list);
                }
            }
        };
        liveDataE3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.w2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.uj(lVar2, obj);
            }
        });
        MutableLiveData<List<SummaryClip>> mutableLiveDataM3 = summaryPlayViewModelGh.M3();
        final yf0.l<List<? extends SummaryClip>, pf0.j> lVar3 = new yf0.l<List<? extends SummaryClip>, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends SummaryClip> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends SummaryClip> it) {
                SummaryManager summaryManager = SummaryManager.f24937a;
                kotlin.jvm.internal.j.g(it, "it");
                summaryManager.n(it);
                this.this$0.Mj(it);
            }
        };
        mutableLiveDataM3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.x2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.vj(lVar3, obj);
            }
        });
        MutableLiveData<SummaryVideo> mutableLiveDataR3 = summaryPlayViewModelGh.R3();
        final yf0.l<SummaryVideo, pf0.j> lVar4 = new yf0.l<SummaryVideo, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SummaryVideo summaryVideo) {
                invoke2(summaryVideo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SummaryVideo summaryVideo) {
                if (summaryVideo != null) {
                    this.this$0.Uj(summaryVideo, true);
                }
            }
        };
        mutableLiveDataR3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.wj(lVar4, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataX3 = summaryPlayViewModelGh.x3();
        final yf0.l<Boolean, pf0.j> lVar5 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                LottieAnimationView lottieAnimationView = null;
                if (it.booleanValue()) {
                    LottieAnimationView lottieAnimationView2 = this.this$0.mPlayLoadingView;
                    if (lottieAnimationView2 == null) {
                        kotlin.jvm.internal.j.y("mPlayLoadingView");
                    } else {
                        lottieAnimationView = lottieAnimationView2;
                    }
                    lottieAnimationView.q();
                    return;
                }
                if (kotlin.jvm.internal.j.c(summaryPlayViewModelGh.s3().getValue(), Boolean.FALSE)) {
                    LottieAnimationView lottieAnimationView3 = this.this$0.mPlayLoadingView;
                    if (lottieAnimationView3 == null) {
                        kotlin.jvm.internal.j.y("mPlayLoadingView");
                    } else {
                        lottieAnimationView = lottieAnimationView3;
                    }
                    lottieAnimationView.h();
                }
            }
        };
        mutableLiveDataX3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.f1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.xj(lVar5, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataS3 = summaryPlayViewModelGh.s3();
        final yf0.l<Boolean, pf0.j> lVar6 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                LottieAnimationView lottieAnimationView = null;
                if (it.booleanValue()) {
                    LottieAnimationView lottieAnimationView2 = this.this$0.mPlayLoadingView;
                    if (lottieAnimationView2 == null) {
                        kotlin.jvm.internal.j.y("mPlayLoadingView");
                    } else {
                        lottieAnimationView = lottieAnimationView2;
                    }
                    lottieAnimationView.q();
                    return;
                }
                if (kotlin.jvm.internal.j.c(summaryPlayViewModelGh.x3().getValue(), Boolean.FALSE)) {
                    LottieAnimationView lottieAnimationView3 = this.this$0.mPlayLoadingView;
                    if (lottieAnimationView3 == null) {
                        kotlin.jvm.internal.j.y("mPlayLoadingView");
                    } else {
                        lottieAnimationView = lottieAnimationView3;
                    }
                    lottieAnimationView.h();
                }
            }
        };
        mutableLiveDataS3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.g1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.yj(lVar6, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataF3 = summaryPlayViewModelGh.f3();
        final yf0.l<Boolean, pf0.j> lVar7 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    SummaryPlayActivity summaryPlayActivity = this.this$0;
                    String string = summaryPlayActivity.getString(R.string.video_capture_saved);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.video_capture_saved)");
                    com.tplink.iot.dailysummary.util.a.d(summaryPlayActivity, string, false, 4, null);
                }
            }
        };
        mutableLiveDataF3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.h1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.zj(lVar7, obj);
            }
        });
        MutableLiveData<Long> mutableLiveDataV3 = summaryPlayViewModelGh.v3();
        final yf0.l<Long, pf0.j> lVar8 = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long it) {
                if (this.this$0.mScrollingTimeAxis) {
                    return;
                }
                SummaryPlayViewModel summaryPlayViewModel = summaryPlayViewModelGh;
                kotlin.jvm.internal.j.g(it, "it");
                summaryPlayViewModel.b4(it.longValue());
            }
        };
        mutableLiveDataV3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.Aj(lVar8, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataE3 = summaryPlayViewModelGh.E3();
        final yf0.l<Boolean, pf0.j> lVar9 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                com.google.android.exoplayer2.r1 r1Var = this.this$0.mPlayer;
                if (r1Var != null) {
                    SummaryPlayActivity summaryPlayActivity = this.this$0;
                    long currentPosition = r1Var.getCurrentPosition();
                    summaryPlayActivity.gh().l4(currentPosition);
                    if (r1Var.g0() == null || summaryPlayActivity.mAutoShowPlayerControllerRecord || r1Var.getDuration() - currentPosition >= 2000) {
                        return;
                    }
                    summaryPlayActivity.gh().I3().postValue(Boolean.TRUE);
                    summaryPlayActivity.mAutoShowPlayerControllerRecord = true;
                }
            }
        };
        mutableLiveDataE3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.Bj(lVar9, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataG3 = summaryPlayViewModelGh.G3();
        final yf0.l<Boolean, pf0.j> lVar10 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$10
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                com.tplink.libbaseui.base.widget.calendar.a aVar = null;
                if (it.booleanValue()) {
                    SummaryPlayActivity summaryPlayActivity = this.this$0;
                    com.tplink.libbaseui.base.widget.calendar.a aVar2 = summaryPlayActivity.mSelectDateInfo;
                    if (aVar2 == null) {
                        kotlin.jvm.internal.j.y("mSelectDateInfo");
                    } else {
                        aVar = aVar2;
                    }
                    summaryPlayActivity.Qj(aVar);
                    return;
                }
                SummaryPlayActivity summaryPlayActivity2 = this.this$0;
                com.tplink.libbaseui.base.widget.calendar.a aVar3 = summaryPlayActivity2.mSelectDateInfo;
                if (aVar3 == null) {
                    kotlin.jvm.internal.j.y("mSelectDateInfo");
                } else {
                    aVar = aVar3;
                }
                summaryPlayActivity2.mTempSelectDateInfo = aVar;
            }
        };
        mutableLiveDataG3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.Cj(lVar10, obj);
            }
        });
        MutableLiveData<String> mutableLiveDataH3 = summaryPlayViewModelGh.h3();
        final yf0.l<String, pf0.j> lVar11 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$11
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                SummaryPlayViewModel summaryPlayViewModelGh2 = this.this$0.gh();
                SummaryPlayActivity summaryPlayActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                summaryPlayViewModelGh2.g4(!summaryPlayActivity.Jj(com.tplink.iot.dailysummary.util.a.a(it)));
            }
        };
        mutableLiveDataH3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.Dj(lVar11, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataR32 = summaryPlayViewModelGh.r3();
        final yf0.l<Integer, pf0.j> lVar12 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$12
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                CirclePercentBar circlePercentBar = this.this$0.mPbProcessBar;
                if (circlePercentBar == null) {
                    kotlin.jvm.internal.j.y("mPbProcessBar");
                    circlePercentBar = null;
                }
                kotlin.jvm.internal.j.g(it, "it");
                circlePercentBar.setPercentData(it.intValue());
            }
        };
        mutableLiveDataR32.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.z1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.Ej(lVar12, obj);
            }
        });
        MutableLiveData<String> mutableLiveDataF32 = summaryPlayViewModelGh.F3();
        final yf0.l<String, pf0.j> lVar13 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$13
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                TPMaterialDialogV3 tPMaterialDialogV3 = this.this$0.mProcessDialog;
                if (tPMaterialDialogV3 != null && tPMaterialDialogV3.isShowing()) {
                    tPMaterialDialogV3.dismiss();
                }
                SummaryPlayActivity summaryPlayActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                summaryPlayActivity.Yj(it);
            }
        };
        mutableLiveDataF32.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.k2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.Fj(lVar13, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataJ3 = summaryPlayViewModelGh.J3();
        final yf0.l<Integer, pf0.j> lVar14 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$14
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null && num.intValue() == 5) {
                    this.this$0.ck();
                    return;
                }
                if (num != null && num.intValue() == 6) {
                    this.this$0.mUpdateTimeAxisProgress = false;
                    return;
                }
                if (num != null && num.intValue() == 0) {
                    this.this$0.mUpdateTimeAxisProgress = false;
                    return;
                }
                if (num != null && num.intValue() == 1) {
                    this.this$0.mUpdateTimeAxisProgress = false;
                    com.google.android.exoplayer2.r1 r1Var = this.this$0.mPlayer;
                    if (r1Var == null) {
                        return;
                    }
                    r1Var.I(false);
                    return;
                }
                View view = null;
                if (num != null && num.intValue() == 2) {
                    CirclePercentBar circlePercentBar = this.this$0.mPbProcessBar;
                    if (circlePercentBar == null) {
                        kotlin.jvm.internal.j.y("mPbProcessBar");
                        circlePercentBar = null;
                    }
                    circlePercentBar.setFinishState();
                    View view2 = this.this$0.mDownloadDialogView;
                    if (view2 == null) {
                        kotlin.jvm.internal.j.y("mDownloadDialogView");
                    } else {
                        view = view2;
                    }
                    TextView textView = (TextView) view.findViewById(R.id.tv_download_state);
                    if (textView != null) {
                        textView.setText(R.string.download_memory_success);
                    }
                    Button button = (Button) view.findViewById(R.id.btn_negative);
                    if (button != null) {
                        button.setText(R.string.common_ok);
                        return;
                    }
                    return;
                }
                if (num == null || num.intValue() != 4) {
                    if (num != null && num.intValue() == 3) {
                        CirclePercentBar circlePercentBar2 = this.this$0.mPbProcessBar;
                        if (circlePercentBar2 == null) {
                            kotlin.jvm.internal.j.y("mPbProcessBar");
                            circlePercentBar2 = null;
                        }
                        circlePercentBar2.m();
                        View view3 = this.this$0.mDownloadDialogView;
                        if (view3 == null) {
                            kotlin.jvm.internal.j.y("mDownloadDialogView");
                        } else {
                            view = view3;
                        }
                        TextView textView2 = (TextView) view.findViewById(R.id.tv_download_state);
                        if (textView2 != null) {
                            textView2.setText(R.string.download_video_failed);
                            return;
                        }
                        return;
                    }
                    return;
                }
                CirclePercentBar circlePercentBar3 = this.this$0.mPbProcessBar;
                if (circlePercentBar3 == null) {
                    kotlin.jvm.internal.j.y("mPbProcessBar");
                    circlePercentBar3 = null;
                }
                circlePercentBar3.setFinishState();
                View view4 = this.this$0.mDownloadDialogView;
                if (view4 == null) {
                    kotlin.jvm.internal.j.y("mDownloadDialogView");
                    view4 = null;
                }
                TextView textView3 = (TextView) view4.findViewById(R.id.tv_download_state);
                if (textView3 != null) {
                    textView3.setText(R.string.download_memory_success);
                }
                View view5 = this.this$0.mDownloadDialogView;
                if (view5 == null) {
                    kotlin.jvm.internal.j.y("mDownloadDialogView");
                } else {
                    view = view5;
                }
                Button button2 = (Button) view.findViewById(R.id.btn_negative);
                if (button2 != null) {
                    button2.setText(R.string.common_ok);
                }
            }
        };
        mutableLiveDataJ3.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.s2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.Gj(lVar14, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataV0 = summaryPlayViewModelGh.v0();
        final yf0.l<Boolean, pf0.j> lVar15 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$15
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    SummaryPlayActivity summaryPlayActivity = this.this$0;
                    String string = summaryPlayActivity.getString(R.string.daily_summary_create_successfully_hint);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.daily…create_successfully_hint)");
                    com.tplink.iot.dailysummary.util.a.c(summaryPlayActivity, string, true);
                }
            }
        };
        mutableLiveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.t2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.qj(lVar15, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataV02 = summaryPlayViewModelGh.V0();
        final yf0.l<Boolean, pf0.j> lVar16 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$16
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.w(this.this$0);
                } else if (com.tplink.libbaseui.base.utils.f0.o()) {
                    com.tplink.libbaseui.base.utils.f0.j();
                }
            }
        };
        mutableLiveDataV02.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.u2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.rj(lVar16, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataU0 = summaryPlayViewModelGh.U0();
        final yf0.l<Boolean, pf0.j> lVar17 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryPlayActivity$initSubscribe$1$17
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    SummaryPlayActivity summaryPlayActivity = this.this$0;
                    com.tplink.libbaseui.base.utils.f0.C(summaryPlayActivity, summaryPlayActivity.getString(R.string.home_network_unstable));
                }
            }
        };
        mutableLiveDataU0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.v2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryPlayActivity.sj(lVar17, obj);
            }
        });
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    protected void initData() {
        super.initData();
        try {
            String stringExtra = getIntent().getStringExtra("summaryDate");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.mSelectDateInfo = com.tplink.iot.dailysummary.util.a.a(stringExtra);
        } catch (Exception e11) {
            qb0.a.e("datestrToOnedayinfo exception: " + e11.getMessage());
            finish();
        }
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_summary_play);
        ActivitySummaryPlayBinding activitySummaryPlayBinding = (ActivitySummaryPlayBinding) contentView;
        activitySummaryPlayBinding.setLifecycleOwner(this);
        activitySummaryPlayBinding.d(this);
        activitySummaryPlayBinding.e(gh());
        this.mBackBtn = activitySummaryPlayBinding.f29949p;
        this.mBackFullBtn = activitySummaryPlayBinding.f29953q;
        ImageView btnSummaryToolbarDownload = activitySummaryPlayBinding.f29956v;
        kotlin.jvm.internal.j.g(btnSummaryToolbarDownload, "btnSummaryToolbarDownload");
        this.mDownloadBtn = btnSummaryToolbarDownload;
        ImageView btnSummaryToolbarPlay = activitySummaryPlayBinding.f29963y;
        kotlin.jvm.internal.j.g(btnSummaryToolbarPlay, "btnSummaryToolbarPlay");
        this.mPlayBtn = btnSummaryToolbarPlay;
        this.mCaptureBtn = activitySummaryPlayBinding.f29955s;
        this.mCaptureLandBtn = activitySummaryPlayBinding.f29947k;
        ImageView btnSummaryToolbarMute = activitySummaryPlayBinding.f29960x;
        kotlin.jvm.internal.j.g(btnSummaryToolbarMute, "btnSummaryToolbarMute");
        this.mMuteBtn = btnSummaryToolbarMute;
        ImageView btnSummaryToolbarShare = activitySummaryPlayBinding.f29966z;
        kotlin.jvm.internal.j.g(btnSummaryToolbarShare, "btnSummaryToolbarShare");
        this.mShareBtn = btnSummaryToolbarShare;
        this.mFullscreenBtn = activitySummaryPlayBinding.f29959w;
        this.mCalenarBtn = activitySummaryPlayBinding.f29954r;
        this.mTodayBtn = activitySummaryPlayBinding.f29944i;
        PlayerView playerViewSummary = activitySummaryPlayBinding.f29951p1;
        kotlin.jvm.internal.j.g(playerViewSummary, "playerViewSummary");
        this.mPlayerView = playerViewSummary;
        this.mDateSelectorCalendarLayout = activitySummaryPlayBinding.Q;
        this.mScrollCalendar = activitySummaryPlayBinding.H;
        this.mScrollCalendarLand = activitySummaryPlayBinding.W;
        this.mCalendarBg = activitySummaryPlayBinding.P;
        this.mFullscreenBg = activitySummaryPlayBinding.f29950p0;
        this.mViewOtherBtn = activitySummaryPlayBinding.f29941e;
        this.mFloatIndicatorBtn = activitySummaryPlayBinding.f29948o;
        SummaryTimeAxisLayout layoutSummaryTimeAxis = activitySummaryPlayBinding.f29945i1;
        kotlin.jvm.internal.j.g(layoutSummaryTimeAxis, "layoutSummaryTimeAxis");
        this.mTimeAxis = layoutSummaryTimeAxis;
        this.mLastMonthBtn = activitySummaryPlayBinding.f29942f;
        this.mNextMonthBtn = activitySummaryPlayBinding.f29943g;
        LottieAnimationView animationViewPlayerLoading = activitySummaryPlayBinding.f29935a;
        kotlin.jvm.internal.j.g(animationViewPlayerLoading, "animationViewPlayerLoading");
        this.mPlayLoadingView = animationViewPlayerLoading;
        ConstraintLayout btnTapRefresh = activitySummaryPlayBinding.A;
        kotlin.jvm.internal.j.g(btnTapRefresh, "btnTapRefresh");
        this.mTapRefreshBtn = btnTapRefresh;
        TextView btnViewClip = activitySummaryPlayBinding.B;
        kotlin.jvm.internal.j.g(btnViewClip, "btnViewClip");
        this.mViewClipBtn = btnViewClip;
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityS…n = btnViewClip\n        }");
        this.mBinding = activitySummaryPlayBinding;
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void initView() {
        getWindow().getDecorView().setSystemUiVisibility(0);
        com.tplink.iot.view.quicksetup.base.j.l0(this, R.color.common_iot_dark_black);
        Pi();
        Rj();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.j.h(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        initDataBinding();
        initView();
        fk(newConfig);
        hh();
        PlayerView playerView = this.mPlayerView;
        if (playerView == null) {
            kotlin.jvm.internal.j.y("mPlayerView");
            playerView = null;
        }
        playerView.setPlayer(this.mPlayer);
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mContext = this;
        nj();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.mUpdateTimeAxisProgress = false;
        SummaryPlayViewModel summaryPlayViewModelGh = gh();
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            summaryPlayViewModelGh.q4(r1Var.getCurrentPosition());
            summaryPlayViewModelGh.q4(r1Var.getCurrentPosition());
            summaryPlayViewModelGh.m4(r1Var.G());
        }
        summaryPlayViewModelGh.p1();
        com.bumptech.glide.c.c(this).b();
        io.reactivex.disposables.b bVar = this.mSetVideoTask;
        if (bVar != null) {
            bVar.dispose();
        }
        com.google.android.exoplayer2.r1 r1Var2 = this.mPlayer;
        if (r1Var2 != null) {
            r1Var2.release();
        }
        ScreenOrientationListenHelper screenOrientationListenHelper = this.screenOrientationListenHelper;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.d();
        }
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            if (this.mFullScreen) {
                Hi(false);
            } else {
                finish();
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            if (r1Var.g0() != null) {
                Ji(gh().getPlayerPlayWhenReady());
                return;
            }
            SummaryVideo it = gh().R3().getValue();
            if (it != null) {
                kotlin.jvm.internal.j.g(it, "it");
                Uj(it, false);
                PlayerView playerView = this.mPlayerView;
                if (playerView == null) {
                    kotlin.jvm.internal.j.y("mPlayerView");
                    playerView = null;
                }
                playerView.setPlayer(this.mPlayer);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        oj();
        bk();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            gh().e4(r1Var.G(), r1Var.getCurrentPosition(), r1Var.v());
        }
        Ji(false);
        gh().A1();
        dk();
        super.onStop();
    }

    @Override // r00.c
    public void u8(com.tplink.libbaseui.base.widget.calendar.a oneDayInfo) {
        kotlin.jvm.internal.j.h(oneDayInfo, "oneDayInfo");
        com.tplink.libbaseui.base.widget.calendar.a aVar = this.mTempSelectDateInfo;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("mTempSelectDateInfo");
            aVar = null;
        }
        Tj(oneDayInfo.b(aVar) > 0);
        gh().d4();
    }

    @Override // com.tplink.iot.dailysummary.widget.SummaryTimeAxisLayout.b
    public void x4(boolean z11) {
        if (z11) {
            this.mUpdateTimeAxisProgress = false;
        } else {
            ck();
        }
    }
}
