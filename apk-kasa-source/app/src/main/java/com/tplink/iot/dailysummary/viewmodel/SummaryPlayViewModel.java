package com.tplink.iot.dailysummary.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.annotation.MainThread;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.dailysummary.network.DailySummaryRepository;
import com.tplink.iot.dailysummary.network.bean.common.Summary;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClipVideo;
import com.tplink.iot.dailysummary.network.bean.common.SummaryVideo;
import com.tplink.iot.dailysummary.network.bean.params.CancelCreateSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.CreateSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.SummaryCreateEventParams;
import com.tplink.iot.dailysummary.network.bean.result.SummaryEventIdResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryResult;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpmediaother.database.model.FileMemoryInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import eq.SummaryItem;
import eq.SummaryPlayerThumbnail;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: SummaryPlayViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u0001:\u0002ï\u0001B\u001d\u0012\b\u0010ê\u0001\u001a\u00030é\u0001\u0012\b\u0010ì\u0001\u001a\u00030ë\u0001¢\u0006\u0006\bí\u0001\u0010î\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0014\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001fJ\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u001eJ\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020&0\u001eJ\u0014\u0010)\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020&J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\u000e\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0006J\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001eJ\u000e\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.J\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001eJ\u000e\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u000eJ\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\u000e\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0006J\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\u000e\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0006J\u000e\u0010:\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0006J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u001eJ\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u001eJ \u0010E\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020C D*\n\u0012\u0004\u0012\u00020C\u0018\u00010B0B0\u001eJ\u0014\u0010G\u001a\u00020\u00042\f\u0010F\u001a\b\u0012\u0004\u0012\u00020C0BJ\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eJ\u000e\u0010J\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\u0002J\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\u000e\u0010M\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u0006J\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\u000e\u0010P\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u0006J\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\u000e\u0010S\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u0006J\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\u000e\u0010V\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u0006J\u0014\u0010W\u001a\u0010\u0012\f\u0012\n D*\u0004\u0018\u00010\u00060\u00060\u001eJ\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eJ\u000e\u0010Z\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0002J\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eJ\u000e\u0010\\\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0002J\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eJ\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001eJ\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u0014\u0010`\u001a\u0010\u0012\f\u0012\n D*\u0004\u0018\u00010\u00060\u00060\u001eJ\u000e\u0010b\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u0006J\u0006\u0010c\u001a\u00020\u0004J\b\u0010d\u001a\u00020\u0004H\u0007J\u000e\u0010e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010f\u001a\u00020\u0004J\b\u0010g\u001a\u00020\u0004H\u0016J\u0006\u0010h\u001a\u00020\u0004J\b\u0010i\u001a\u00020\u0004H\u0007J\u0010\u0010j\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007J\u000e\u0010l\u001a\u00020\u00042\u0006\u0010k\u001a\u00020\u0006J\u0006\u0010m\u001a\u00020\u0004J\u001e\u0010q\u001a\u00020\u00042\u0006\u0010n\u001a\u00020\u001f2\u0006\u0010o\u001a\u00020\u00022\u0006\u0010p\u001a\u00020\u0006J\u0006\u0010r\u001a\u00020\u0004J\u0006\u0010s\u001a\u00020\u0004J\u0010\u0010u\u001a\u00020\u00042\u0006\u0010t\u001a\u00020\u0006H\u0007J\b\u0010v\u001a\u00020\u0004H\u0007J\u0006\u0010w\u001a\u00020\u0004R\u0018\u0010{\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0082\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R7\u0010\u0087\u0001\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0083\u0001j\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e`\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R(\u0010\u008d\u0001\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0088\u0001\u0010}\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R)\u0010\u0094\u0001\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R)\u0010\u009b\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010 \u0001\u001a\u00020\f8\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010£\u0001\u001a\u00020\f8\u0006¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u009d\u0001\u001a\u0006\b¢\u0001\u0010\u009f\u0001R\u001c\u0010¦\u0001\u001a\u00020\u000e8\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0081\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010ª\u0001\u001a\u00030§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001a\u0010¬\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010~R\u0019\u0010®\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010\u0096\u0001R\u001c\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bg\u0010¯\u0001R#\u0010²\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010¯\u0001R#\u0010´\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020&0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010¯\u0001R\u001d\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¯\u0001R\u001d\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¯\u0001R)\u0010¾\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0#0¹\u00018\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R)\u0010Á\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0#0¹\u00018\u0006¢\u0006\u0010\n\u0006\b¿\u0001\u0010»\u0001\u001a\u0006\bÀ\u0001\u0010½\u0001R\u001d\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010¯\u0001R\u001d\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010¯\u0001R\u001d\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010¯\u0001R\u001d\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010¯\u0001R\u001c\u0010Ê\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bs\u0010¯\u0001R\u001d\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010¯\u0001R\u001c\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b[\u0010¯\u0001R\u001c\u0010Î\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bX\u0010¯\u0001R\u001d\u0010Ï\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010¯\u0001R\u001c\u0010Ð\u0001\u001a\b\u0012\u0004\u0012\u00020@0\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010¯\u0001R0\u0010Ñ\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020C D*\n\u0012\u0004\u0012\u00020C\u0018\u00010B0B0\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010¯\u0001R\u001c\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010¯\u0001R\u001d\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010¯\u0001R\u001c\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bS\u0010¯\u0001R\u001c\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010¯\u0001R\u001c\u0010Ö\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010¯\u0001R$\u0010×\u0001\u001a\u0010\u0012\f\u0012\n D*\u0004\u0018\u00010\u00060\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010¯\u0001R\u001c\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010¯\u0001R\u001c\u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bJ\u0010¯\u0001R\"\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0¹\u00018\u0006¢\u0006\u000f\n\u0005\bG\u0010»\u0001\u001a\u0006\bÚ\u0001\u0010½\u0001R\u001c\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010¯\u0001R\u001d\u0010Þ\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010¯\u0001R\u001d\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010¯\u0001R%\u0010â\u0001\u001a\u0010\u0012\f\u0012\n D*\u0004\u0018\u00010\u00060\u00060\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010¯\u0001R-\u0010æ\u0001\u001a\u0010\u0012\f\u0012\n D*\u0004\u0018\u00010\u00060\u00060\u001e8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\n\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R&\u0010è\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060¹\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u000b\u0010ã\u0001\u001a\u0006\bç\u0001\u0010½\u0001¨\u0006ð\u0001"}, d2 = {"Lcom/tplink/iot/dailysummary/viewmodel/SummaryPlayViewModel;", "Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryListViewModel;", "", "currentTime", "Lpf0/j;", "E4", "", "X3", "a4", "N2", "C4", "D4", "Leq/a;", "summaryItem", "", "Z2", "K2", "S3", "Landroid/graphics/Bitmap;", "bitmap", "H2", "i3", "Lcom/tplink/iot/dailysummary/network/bean/result/SummaryResult;", "summaryResult", "Lcom/tplink/iot/dailysummary/network/bean/common/Summary;", "T3", "R2", "z2", "currentDate", "y4", "Landroidx/lifecycle/MutableLiveData;", "", "J3", "status", "t4", "", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClip;", "M3", "Ljava/util/ArrayList;", "N3", "splitPointList", "v4", "L3", "highlight", "u4", "h3", "Lcom/tplink/libbaseui/base/widget/calendar/a;", "oneDayInfo", "j4", "d3", "str", "i4", "G3", "show", "s4", "c3", PreviewAudio.AUDIO_ENABLE, "h4", "g4", "z3", "y3", "I3", "H3", "P3", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryVideo;", "R3", "Ljava/util/LinkedList;", "Leq/b;", "kotlin.jvm.PlatformType", "Q3", "thumbnailList", "x4", "O3", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "w4", "C3", "playable", "p4", "A3", "error", "o4", "E3", "update", "r4", "x3", "loading", "n4", "s3", "v3", "millisecond", "l4", "p3", "k4", "f3", "F3", "r3", "b3", "available", "f4", "Y3", "Z3", "b4", "c4", "p1", "d4", "L2", "F2", "forShare", "Y2", "E2", "currentWindow", "playbackPosition", "playWhenReady", "e4", "M2", "y2", "sound", "J2", "I2", "U3", "La00/a;", "H", "La00/a;", "mDownloadTask", "Lio/reactivex/disposables/b;", "I", "Lio/reactivex/disposables/b;", "mGetCurrentSummaryTask", "L", "Ljava/lang/String;", "mSummaryFileName", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "M", "Ljava/util/HashMap;", "mSummaryFilePathMap", "P", "w3", "()I", "m4", "(I)V", "playerCurrentWindow", "Q", "J", "D3", "()J", "q4", "(J)V", "playerPlaybackPosition", ExifInterface.LONGITUDE_WEST, "Z", "B3", "()Z", "setPlayerPlayWhenReady", "(Z)V", "playerPlayWhenReady", "X", "Leq/a;", "t3", "()Leq/a;", "mDefaultSummaryItem", "Y", "getMNoneSummaryItem", "mNoneSummaryItem", "getMSaveFileDir", "()Ljava/lang/String;", "mSaveFileDir", "", "p0", "D", "mDownloadCounterNum", "b1", "mDownloadCounterDisposable", "i1", "mDownloadCounterRunning", "Landroidx/lifecycle/MutableLiveData;", "mStatus", "v1", "mSummaryClipList", "x1", "mSummaryClipSplitPointList", "y1", "mSummaryClipHighlight", "M1", "mCurrentDate", "Landroidx/lifecycle/LiveData;", "V1", "Landroidx/lifecycle/LiveData;", "g3", "()Landroidx/lifecycle/LiveData;", "createdSummaryDateList", "b2", "e3", "canCreateSummaryDateList", "i2", "mCalendarStr", "p2", "mShowCalendar", "v2", "mCalendarNextMonthEnable", "x2", "mCalendarNextDayEnable", "mPlayerPause", "V2", "mPlayerMute", "mShowPlayerController", "mShowFloating", "mSummaryItem", "mSummaryVideo", "mSummaryThumbnailList", "mSummaryDuration", "mPlayerPlayable", "mPlayerPlayError", "mPlayerUpdateProgress", "mPlayerLoading", "mLoadingCurrentSummary", "mPlayerCurrentTime", "mDisplayCurrentTime", "q3", "displayCurrentTimeStr", "mCaptureSuccess", "z4", "mReadyToShareSummary", "A4", "mDownloadProgress", "B4", "mAudioAvailableLiveData", "Lpf0/f;", "u3", "()Landroidx/lifecycle/MutableLiveData;", "mSummaryClipDeletedLiveData", "K3", "summaryClipDeletedLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryPlayViewModel extends BaseSummaryListViewModel {

    /* JADX INFO: renamed from: A4, reason: from kotlin metadata */
    private final MutableLiveData<Integer> mDownloadProgress;

    /* JADX INFO: renamed from: B4, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mAudioAvailableLiveData;

    /* JADX INFO: renamed from: C4, reason: from kotlin metadata */
    private final pf0.f mSummaryClipDeletedLiveData;

    /* JADX INFO: renamed from: D4, reason: from kotlin metadata */
    private final pf0.f summaryClipDeletedLiveData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private a00.a mDownloadTask;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private io.reactivex.disposables.b mGetCurrentSummaryTask;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private String mSummaryFileName;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private HashMap<String, String> mSummaryFilePathMap;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final MutableLiveData<String> mCurrentDate;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private int playerCurrentWindow;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private long playerPlaybackPosition;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final LiveData<List<com.tplink.libbaseui.base.widget.calendar.a>> createdSummaryDateList;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerMute;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean playerPlayWhenReady;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final SummaryItem mDefaultSummaryItem;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final SummaryItem mNoneSummaryItem;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final String mSaveFileDir;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDownloadCounterDisposable;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<com.tplink.libbaseui.base.widget.calendar.a>> canCreateSummaryDateList;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private boolean mDownloadCounterRunning;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> mCalendarStr;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SummaryItem> mSummaryItem;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SummaryVideo> mSummaryVideo;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<LinkedList<SummaryPlayerThumbnail>> mSummaryThumbnailList;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private double mDownloadCounterNum;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mStatus;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mShowCalendar;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mShowPlayerController;

    /* JADX INFO: renamed from: p4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Long> mSummaryDuration;

    /* JADX INFO: renamed from: q4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerPlayable;

    /* JADX INFO: renamed from: r4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerPlayError;

    /* JADX INFO: renamed from: s4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerUpdateProgress;

    /* JADX INFO: renamed from: t4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerLoading;

    /* JADX INFO: renamed from: u4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mLoadingCurrentSummary;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<SummaryClip>> mSummaryClipList;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mCalendarNextMonthEnable;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mShowFloating;

    /* JADX INFO: renamed from: v4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Long> mPlayerCurrentTime;

    /* JADX INFO: renamed from: w4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Long> mDisplayCurrentTime;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ArrayList<Long>> mSummaryClipSplitPointList;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mCalendarNextDayEnable;

    /* JADX INFO: renamed from: x4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> displayCurrentTimeStr;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mSummaryClipHighlight;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerPause;

    /* JADX INFO: renamed from: y4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mCaptureSuccess;

    /* JADX INFO: renamed from: z4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> mReadyToShareSummary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryPlayViewModel(Application application, ALCameraDevice cameraDevice) {
        super(application, cameraDevice);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        this.mSummaryFileName = "";
        this.mSummaryFilePathMap = new HashMap<>();
        this.playerPlayWhenReady = true;
        this.mDefaultSummaryItem = new SummaryItem("", 100, "", null, 0, false, false, false, false, false, 0L, 2040, null);
        this.mNoneSummaryItem = new SummaryItem("", 200, "", null, 0, false, false, false, false, false, 0L, 2040, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str = File.separator;
        sb2.append(str);
        sb2.append("videosummary");
        sb2.append(str);
        this.mSaveFileDir = sb2.toString();
        this.mStatus = new MutableLiveData<>();
        this.mSummaryClipList = new MutableLiveData<>();
        this.mSummaryClipSplitPointList = new MutableLiveData<>();
        this.mSummaryClipHighlight = new MutableLiveData<>();
        this.mCurrentDate = new MutableLiveData<>();
        LiveData<List<com.tplink.libbaseui.base.widget.calendar.a>> map = Transformations.map(L0(), new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.s1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SummaryPlayViewModel.W2((Map) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mSummaryStatusList) …}\n            }\n        }");
        this.createdSummaryDateList = map;
        LiveData<List<com.tplink.libbaseui.base.widget.calendar.a>> map2 = Transformations.map(L0(), new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.t1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SummaryPlayViewModel.x2((Map) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(mSummaryStatusList) …}\n            }\n        }");
        this.canCreateSummaryDateList = map2;
        this.mCalendarStr = new MutableLiveData<>();
        this.mShowCalendar = new MutableLiveData<>();
        this.mCalendarNextMonthEnable = new MutableLiveData<>();
        this.mCalendarNextDayEnable = new MutableLiveData<>();
        this.mPlayerPause = new MutableLiveData<>();
        this.mPlayerMute = new MutableLiveData<>();
        this.mShowPlayerController = new MutableLiveData<>();
        this.mShowFloating = new MutableLiveData<>();
        this.mSummaryItem = new MutableLiveData<>();
        this.mSummaryVideo = new MutableLiveData<>();
        this.mSummaryThumbnailList = new MutableLiveData<>(new LinkedList());
        this.mSummaryDuration = new MutableLiveData<>();
        this.mPlayerPlayable = new MutableLiveData<>();
        this.mPlayerPlayError = new MutableLiveData<>();
        this.mPlayerUpdateProgress = new MutableLiveData<>();
        this.mPlayerLoading = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.mLoadingCurrentSummary = new MutableLiveData<>(bool);
        this.mPlayerCurrentTime = new MutableLiveData<>();
        MutableLiveData<Long> mutableLiveData = new MutableLiveData<>();
        this.mDisplayCurrentTime = mutableLiveData;
        LiveData<String> map3 = Transformations.map(mutableLiveData, new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.u1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SummaryPlayViewModel.X2((Long) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(mDisplayCurrentTime)…it / 1000).toInt())\n    }");
        this.displayCurrentTimeStr = map3;
        this.mCaptureSuccess = new MutableLiveData<>();
        this.mReadyToShareSummary = new MutableLiveData<>();
        this.mDownloadProgress = new MutableLiveData<>();
        this.mAudioAvailableLiveData = new MutableLiveData<>(bool);
        this.mSummaryClipDeletedLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$mSummaryClipDeletedLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>(Boolean.FALSE);
            }
        });
        this.summaryClipDeletedLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$summaryClipDeletedLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.u3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t A4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(SummaryPlayViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.J0().postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C4() {
        this.mDownloadCounterRunning = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D4() {
        io.reactivex.disposables.b bVar = this.mDownloadCounterDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.mDownloadCounterNum = 0.0d;
        this.mDownloadCounterRunning = false;
    }

    private final void E4(long j11) {
        u3().postValue(Boolean.valueOf(X3(j11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(SummaryPlayViewModel this$0, Bitmap bitmap, ze0.r emitter) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(bitmap, "$bitmap");
        kotlin.jvm.internal.j.h(emitter, "emitter");
        emitter.onNext(Boolean.valueOf(this$0.H2(bitmap)));
        emitter.onComplete();
    }

    private final boolean H2(Bitmap bitmap) throws IOException {
        if (bitmap.isRecycled()) {
            return false;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str = File.separator;
        sb2.append(str);
        sb2.append("cloudvideo");
        sb2.append(str);
        sb2.append(strValueOf);
        sb2.append(".jpg");
        String string = sb2.toString();
        a80.d.D(getCameraDevice(), strValueOf, string, -1);
        File file = new File(string);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            fileOutputStream.close();
            return true;
        } catch (Exception e11) {
            qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "captureWithBitmap failed(catch Exception): " + e11.getMessage());
            return false;
        }
    }

    private final boolean K2(SummaryItem summaryItem) {
        String strZ2 = Z2(summaryItem);
        if (strZ2 == null) {
            return false;
        }
        this.mSummaryFileName = strZ2;
        String str = this.mSaveFileDir + strZ2;
        try {
            if (!new File(str).exists()) {
                return false;
            }
            HashMap<String, String> map = this.mSummaryFilePathMap;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getCameraDevice().getDeviceId());
            sb2.append(summaryItem != null ? summaryItem.getDate() : null);
            map.put(sb2.toString(), str);
            return true;
        } catch (Exception e11) {
            qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "checkDownload failed(catch Exception): " + e11.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N2() {
        D4();
        ze0.q<Long> qVarC0 = ze0.q.c0(0L, 800L, TimeUnit.MILLISECONDS);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$createDownloadTimer$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.mDownloadCounterNum = 0.0d;
            }
        };
        ze0.q<Long> qVarH = qVarC0.H(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.e1
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayViewModel.O2(lVar, obj);
            }
        });
        final yf0.l<Long, Boolean> lVar2 = new yf0.l<Long, Boolean>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$createDownloadTimer$2
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(this.this$0.mDownloadCounterRunning);
            }
        };
        ze0.q<Long> qVarO0 = qVarH.N(new df0.n() { // from class: com.tplink.iot.dailysummary.viewmodel.f1
            @Override // df0.n
            public final boolean test(Object obj) {
                return SummaryPlayViewModel.P2(lVar2, obj);
            }
        }).o0(bf0.a.a());
        final yf0.l<Long, pf0.j> lVar3 = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$createDownloadTimer$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                this.this$0.mDownloadProgress.setValue(Integer.valueOf((int) (((double) 100) - (((double) 1) / (this.this$0.mDownloadCounterNum + ((double) 0.05f))))));
                this.this$0.mDownloadCounterNum += 0.005d;
            }
        };
        this.mDownloadCounterDisposable = qVarO0.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.g1
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayViewModel.Q2(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void R2() {
        final String value = this.mCurrentDate.getValue();
        if (value != null) {
            final CreateSummaryParams createSummaryParams = new CreateSummaryParams();
            createSummaryParams.setDate(value);
            createSummaryParams.setDeviceId(getCameraDevice().getDeviceId());
            ze0.q<SummaryEventIdResult> qVarE0 = getMDailySummaryRepository().e0(createSummaryParams);
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$createSummary$1$1$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                    invoke2(bVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(io.reactivex.disposables.b bVar) {
                    this.this$0.J0().postValue(Boolean.TRUE);
                }
            };
            ze0.q<SummaryEventIdResult> qVarO0 = qVarE0.H(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.a1
                @Override // df0.g
                public final void accept(Object obj) {
                    SummaryPlayViewModel.S2(lVar, obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.b1
                @Override // df0.a
                public final void run() {
                    SummaryPlayViewModel.T2(this.f25285a);
                }
            }).o0(bf0.a.a());
            final yf0.l<SummaryEventIdResult, pf0.j> lVar2 = new yf0.l<SummaryEventIdResult, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$createSummary$1$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(SummaryEventIdResult summaryEventIdResult) {
                    invoke2(summaryEventIdResult);
                    return pf0.j.f86523a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SummaryEventIdResult summaryEventIdResult) {
                    this.this$0.z0().postValue(Boolean.TRUE);
                    SummaryItem summaryItem = (SummaryItem) this.this$0.mSummaryItem.getValue();
                    if (summaryItem != null) {
                        SummaryPlayViewModel summaryPlayViewModel = this.this$0;
                        summaryItem.u(1);
                        summaryPlayViewModel.mSummaryItem.postValue(summaryItem);
                    }
                    SummaryManager summaryManager = SummaryManager.f24937a;
                    summaryManager.o(true);
                    summaryManager.l(true);
                    HashMap<String, SummaryCreateEventParams> mapA0 = this.this$0.A0();
                    String currentDate = value;
                    kotlin.jvm.internal.j.g(currentDate, "currentDate");
                    SummaryCreateEventParams summaryCreateEventParams = new SummaryCreateEventParams();
                    summaryCreateEventParams.setDate(value);
                    summaryCreateEventParams.setEventId(summaryEventIdResult.getEventId());
                    mapA0.put(currentDate, summaryCreateEventParams);
                    SummaryPlayViewModel summaryPlayViewModel2 = this.this$0;
                    String currentDate2 = value;
                    kotlin.jvm.internal.j.g(currentDate2, "currentDate");
                    summaryPlayViewModel2.y4(currentDate2);
                }
            };
            ze0.q<SummaryEventIdResult> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.c1
                @Override // df0.g
                public final void accept(Object obj) {
                    SummaryPlayViewModel.U2(lVar2, obj);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$createSummary$1$1$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 27101) {
                        w10.c.s0(createSummaryParams.getDeviceId(), createSummaryParams.getDate());
                        SummaryManager summaryManager = SummaryManager.f24937a;
                        summaryManager.l(true);
                        summaryManager.o(true);
                        this.c4();
                    } else {
                        this.I0().postValue(Boolean.TRUE);
                    }
                    qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "create summary failed: \n " + th2.getMessage());
                }
            };
            qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.d1
                @Override // df0.g
                public final void accept(Object obj) {
                    SummaryPlayViewModel.V2(lVar3, obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void S3() {
        String str = this.mSummaryFilePathMap.get(getCameraDevice().getDeviceId() + this.mCurrentDate.getValue());
        if (str != null) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    file.delete();
                }
                if (z70.o.k(str)) {
                    z70.o.o(str);
                }
                this.mSummaryFilePathMap.remove(getCameraDevice().getDeviceId() + this.mCurrentDate.getValue());
            } catch (Exception e11) {
                qb0.a.e("handlePlayerError failed: \n Exception message = " + e11.getMessage());
                pf0.j jVar = pf0.j.f86523a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T2(SummaryPlayViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.J0().postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tplink.iot.dailysummary.network.bean.common.Summary T3(com.tplink.iot.dailysummary.network.bean.result.SummaryResult r8) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel.T3(com.tplink.iot.dailysummary.network.bean.result.SummaryResult):com.tplink.iot.dailysummary.network.bean.common.Summary");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W2(Map it) {
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.j.g(it, "it");
        for (Map.Entry entry : it.entrySet()) {
            if (((Number) entry.getValue()).intValue() == 2) {
                arrayList.add(com.tplink.iot.dailysummary.util.a.a((String) entry.getKey()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String X2(Long l11) {
        return com.tplink.iot.dailysummary.util.d.f24948a.b((int) (l11.longValue() / ((long) 1000)));
    }

    private final boolean X3(long currentTime) {
        SummaryClipVideo summaryClipVideo;
        List<SummaryClip> value = this.mSummaryClipList.getValue();
        if (value != null) {
            int i11 = 0;
            for (Object obj : value) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.r.r();
                }
                SummaryClip summaryClip = (SummaryClip) obj;
                Long value2 = this.mSummaryDuration.getValue();
                if (value2 == null) {
                    value2 = 0L;
                }
                kotlin.jvm.internal.j.g(value2, "mSummaryDuration.value ?: 0");
                long jLongValue = value2.longValue();
                if (i11 != value.size() - 1) {
                    Long splitPoint = summaryClip.getSplitPoint();
                    kotlin.jvm.internal.j.g(splitPoint, "summaryClip.splitPoint");
                    jLongValue = Math.min(splitPoint.longValue(), jLongValue);
                }
                if (jLongValue > currentTime) {
                    List<SummaryClipVideo> video = summaryClip.getVideo();
                    if (video != null) {
                        kotlin.jvm.internal.j.g(video, "video");
                        summaryClipVideo = (SummaryClipVideo) CollectionsKt___CollectionsKt.N(video);
                    } else {
                        summaryClipVideo = null;
                    }
                    return summaryClipVideo == null;
                }
                i11 = i12;
            }
        }
        return false;
    }

    private final String Z2(SummaryItem summaryItem) {
        String uuid;
        if (summaryItem == null) {
            summaryItem = this.mSummaryItem.getValue();
        }
        if (summaryItem == null || (uuid = summaryItem.getUuid()) == null) {
            return null;
        }
        return "Summary_" + ac0.a.h(uuid) + '_' + summaryItem.getDate() + ".mp4";
    }

    static /* synthetic */ String a3(SummaryPlayViewModel summaryPlayViewModel, SummaryItem summaryItem, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            summaryItem = null;
        }
        return summaryPlayViewModel.Z2(summaryItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a4() {
        this.playerCurrentWindow = 0;
        this.playerPlaybackPosition = 0L;
        MutableLiveData<Boolean> mutableLiveData = this.mPlayerPlayable;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        this.mPlayerPlayError.postValue(bool);
        this.mPlayerLoading.postValue(bool);
        this.mSummaryDuration.postValue(0L);
        this.mShowPlayerController.postValue(bool);
        this.mPlayerCurrentTime.postValue(0L);
    }

    private final void i3() {
        io.reactivex.disposables.b bVar = this.mGetCurrentSummaryTask;
        if (bVar != null) {
            bVar.dispose();
        }
        if (n00.a.d(AppContext.f64084c)) {
            MutableLiveData<String> mutableLiveData = this.mCurrentDate;
            String value = mutableLiveData.getValue();
            mutableLiveData.setValue(value != null ? n00.a.a(value) : null);
        }
        final String value2 = this.mCurrentDate.getValue();
        if (value2 != null) {
            final String deviceId = getCameraDevice().getDeviceId();
            ze0.q qVarH0 = ze0.q.h0(1);
            final yf0.l<Integer, Boolean> lVar = new yf0.l<Integer, Boolean>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$getCurrentSummary$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final Boolean invoke(Integer it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    return Boolean.valueOf(kotlin.jvm.internal.j.c(deviceId, this.getCameraDevice().getDeviceId()));
                }
            };
            ze0.q qVarN = qVarH0.N(new df0.n() { // from class: com.tplink.iot.dailysummary.viewmodel.w0
                @Override // df0.n
                public final boolean test(Object obj) {
                    return SummaryPlayViewModel.j3(lVar, obj);
                }
            });
            final yf0.l<Integer, ze0.t<? extends SummaryResult>> lVar2 = new yf0.l<Integer, ze0.t<? extends SummaryResult>>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$getCurrentSummary$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.t<? extends SummaryResult> invoke(Integer it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    DailySummaryRepository mDailySummaryRepository = this.this$0.getMDailySummaryRepository();
                    String deviceId2 = deviceId;
                    kotlin.jvm.internal.j.g(deviceId2, "deviceId");
                    String date = value2;
                    kotlin.jvm.internal.j.g(date, "date");
                    return mDailySummaryRepository.H0(deviceId2, date);
                }
            };
            ze0.q qVarP = qVarN.P(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.h1
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SummaryPlayViewModel.k3(lVar2, obj);
                }
            });
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar3 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$getCurrentSummary$2$3
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar2) {
                    invoke2(bVar2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(io.reactivex.disposables.b bVar2) {
                    this.this$0.a4();
                    this.this$0.mLoadingCurrentSummary.postValue(Boolean.TRUE);
                }
            };
            ze0.q qVarA = qVarP.H(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.o1
                @Override // df0.g
                public final void accept(Object obj) {
                    SummaryPlayViewModel.l3(lVar3, obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.p1
                @Override // df0.a
                public final void run() {
                    SummaryPlayViewModel.m3(this.f25326a);
                }
            });
            final yf0.l<SummaryResult, pf0.j> lVar4 = new yf0.l<SummaryResult, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$getCurrentSummary$2$5
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(SummaryResult summaryResult) {
                    invoke2(summaryResult);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SummaryResult summaryResult) {
                    SummaryPlayViewModel summaryPlayViewModel = this.this$0;
                    kotlin.jvm.internal.j.g(summaryResult, "summaryResult");
                    Summary summaryT3 = summaryPlayViewModel.T3(summaryResult);
                    if (summaryT3 != null) {
                        if (!(summaryT3.getStatus() == 1)) {
                            summaryT3 = null;
                        }
                        if (summaryT3 != null) {
                            SummaryPlayViewModel summaryPlayViewModel2 = this.this$0;
                            String it = summaryT3.getDate();
                            if (it != null) {
                                HashMap<String, SummaryCreateEventParams> mapA0 = summaryPlayViewModel2.A0();
                                kotlin.jvm.internal.j.g(it, "it");
                                SummaryCreateEventParams summaryCreateEventParams = new SummaryCreateEventParams();
                                summaryCreateEventParams.setDate(it);
                                summaryCreateEventParams.setEventId(summaryT3.getEventId());
                                mapA0.put(it, summaryCreateEventParams);
                                summaryPlayViewModel2.y4(it);
                            }
                        }
                    }
                }
            };
            ze0.q qVarG = qVarA.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.q1
                @Override // df0.g
                public final void accept(Object obj) {
                    SummaryPlayViewModel.n3(lVar4, obj);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar5 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$getCurrentSummary$2$6
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    this.this$0.mSummaryItem.postValue(this.this$0.getMDefaultSummaryItem());
                    qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "getSummaryByDate failed: " + th2.getMessage());
                    th2.printStackTrace();
                }
            };
            this.mGetCurrentSummaryTask = qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.r1
                @Override // df0.g
                public final void accept(Object obj) {
                    SummaryPlayViewModel.o3(lVar5, obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t k3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m3(SummaryPlayViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLoadingCurrentSummary.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> u3() {
        return (MutableLiveData) this.mSummaryClipDeletedLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List x2(Map it) {
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.j.g(it, "it");
        for (Map.Entry entry : it.entrySet()) {
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (iIntValue == 0 || iIntValue == 1) {
                arrayList.add(com.tplink.iot.dailysummary.util.a.a((String) entry.getKey()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13, types: [T, java.lang.String] */
    public final void y4(String str) {
        A1();
        final String deviceId = getCameraDevice().getDeviceId();
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = str;
        if (n00.a.d(AppContext.f64084c)) {
            ref$ObjectRef.element = n00.a.a((String) ref$ObjectRef.element);
        }
        ze0.q<Long> qVarE0 = ze0.q.e0(3L, TimeUnit.SECONDS);
        final yf0.l<Long, Boolean> lVar = new yf0.l<Long, Boolean>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$startCheckCurrentSummaryCreateStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(kotlin.jvm.internal.j.c(deviceId, this.getCameraDevice().getDeviceId()));
            }
        };
        ze0.q<Long> qVarN = qVarE0.N(new df0.n() { // from class: com.tplink.iot.dailysummary.viewmodel.i1
            @Override // df0.n
            public final boolean test(Object obj) {
                return SummaryPlayViewModel.z4(lVar, obj);
            }
        });
        final yf0.l<Long, ze0.t<? extends SummaryResult>> lVar2 = new yf0.l<Long, ze0.t<? extends SummaryResult>>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$startCheckCurrentSummaryCreateStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryResult> invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                DailySummaryRepository mDailySummaryRepository = this.this$0.getMDailySummaryRepository();
                String deviId = deviceId;
                kotlin.jvm.internal.j.g(deviId, "deviId");
                return mDailySummaryRepository.H0(deviId, ref$ObjectRef.element);
            }
        };
        ze0.q<R> qVarP = qVarN.P(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.j1
            @Override // df0.l
            public final Object apply(Object obj) {
                return SummaryPlayViewModel.A4(lVar2, obj);
            }
        });
        final yf0.l<SummaryResult, pf0.j> lVar3 = new yf0.l<SummaryResult, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$startCheckCurrentSummaryCreateStatus$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SummaryResult summaryResult) {
                invoke2(summaryResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SummaryResult summaryResult) {
                Summary summary;
                List<Summary> summaryList = summaryResult.getSummaryList();
                boolean z11 = false;
                if (summaryList != null && (summary = (Summary) CollectionsKt___CollectionsKt.N(summaryList)) != null && summary.getStatus() == 1) {
                    z11 = true;
                }
                if (z11) {
                    return;
                }
                SummaryPlayViewModel summaryPlayViewModel = this.this$0;
                kotlin.jvm.internal.j.g(summaryResult, "summaryResult");
                summaryPlayViewModel.T3(summaryResult);
                this.this$0.A1();
            }
        };
        u1(qVarP.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.k1
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayViewModel.B4(lVar3, obj);
            }
        }).R0(jf0.a.d()).y0().L0());
    }

    private final void z2() {
        SummaryCreateEventParams summaryCreateEventParams;
        String eventId;
        final String value = this.mCurrentDate.getValue();
        if (value == null || (summaryCreateEventParams = A0().get(value)) == null || (eventId = summaryCreateEventParams.getEventId()) == null) {
            return;
        }
        CancelCreateSummaryParams cancelCreateSummaryParams = new CancelCreateSummaryParams();
        cancelCreateSummaryParams.setEventId(eventId);
        cancelCreateSummaryParams.setDeviceId(getCameraDevice().getDeviceId());
        ze0.q<SummaryEventIdResult> qVarV = getMDailySummaryRepository().V(cancelCreateSummaryParams);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$cancelCreateSummary$1$2$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.J0().postValue(Boolean.TRUE);
            }
        };
        ze0.q<SummaryEventIdResult> qVarA = qVarV.H(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.v1
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayViewModel.A2(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.x0
            @Override // df0.a
            public final void run() {
                SummaryPlayViewModel.B2(this.f25345a);
            }
        });
        final yf0.l<SummaryEventIdResult, pf0.j> lVar2 = new yf0.l<SummaryEventIdResult, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$cancelCreateSummary$1$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SummaryEventIdResult summaryEventIdResult) {
                invoke2(summaryEventIdResult);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SummaryEventIdResult summaryEventIdResult) {
                this.this$0.A1();
                SummaryItem summaryItem = (SummaryItem) this.this$0.mSummaryItem.getValue();
                if (summaryItem != null) {
                    SummaryPlayViewModel summaryPlayViewModel = this.this$0;
                    summaryItem.u(0);
                    summaryPlayViewModel.mSummaryItem.postValue(summaryItem);
                }
                SummaryManager summaryManager = SummaryManager.f24937a;
                summaryManager.o(true);
                summaryManager.l(true);
                this.this$0.A0().remove(value);
            }
        };
        ze0.q<SummaryEventIdResult> qVarG = qVarA.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.y0
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayViewModel.C2(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$cancelCreateSummary$1$2$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.I0().postValue(Boolean.TRUE);
                qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "Cancel create summary failed! \n " + th2.getMessage());
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.z0
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayViewModel.D2(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    public final MutableLiveData<Boolean> A3() {
        return this.mPlayerPlayError;
    }

    /* JADX INFO: renamed from: B3, reason: from getter */
    public final boolean getPlayerPlayWhenReady() {
        return this.playerPlayWhenReady;
    }

    public final MutableLiveData<Boolean> C3() {
        return this.mPlayerPlayable;
    }

    /* JADX INFO: renamed from: D3, reason: from getter */
    public final long getPlayerPlaybackPosition() {
        return this.playerPlaybackPosition;
    }

    public final void E2() {
        a00.a aVar = this.mDownloadTask;
        if (aVar != null) {
            aVar.z();
        }
        D4();
    }

    public final MutableLiveData<Boolean> E3() {
        return this.mPlayerUpdateProgress;
    }

    @MainThread
    public final void F2(final Bitmap bitmap) {
        kotlin.jvm.internal.j.h(bitmap, "bitmap");
        ze0.q.o(new ze0.s() { // from class: com.tplink.iot.dailysummary.viewmodel.l1
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                SummaryPlayViewModel.G2(this.f25313a, bitmap, rVar);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).subscribe(new b());
    }

    public final MutableLiveData<String> F3() {
        return this.mReadyToShareSummary;
    }

    public final MutableLiveData<Boolean> G3() {
        return this.mShowCalendar;
    }

    public final MutableLiveData<Boolean> H3() {
        return this.mShowFloating;
    }

    @MainThread
    public final void I2() {
        if (kotlin.jvm.internal.j.c(this.mPlayerPlayable.getValue(), Boolean.TRUE)) {
            this.mShowFloating.setValue(Boolean.valueOf(this.mShowFloating.getValue() != null ? !r0.booleanValue() : false));
        }
    }

    public final MutableLiveData<Boolean> I3() {
        return this.mShowPlayerController;
    }

    @MainThread
    public final void J2(boolean z11) {
        this.mPlayerMute.setValue(Boolean.valueOf(z11));
    }

    public final MutableLiveData<Integer> J3() {
        return this.mStatus;
    }

    public final LiveData<Boolean> K3() {
        return (LiveData) this.summaryClipDeletedLiveData.getValue();
    }

    @MainThread
    public final void L2() {
        if (this.mShowPlayerController.getValue() == null || !kotlin.jvm.internal.j.c(this.mPlayerPlayable.getValue(), Boolean.TRUE)) {
            return;
        }
        this.mShowPlayerController.setValue(Boolean.valueOf(!r0.booleanValue()));
        this.mShowFloating.setValue(Boolean.valueOf(!r0.booleanValue()));
    }

    public final MutableLiveData<Boolean> L3() {
        return this.mSummaryClipHighlight;
    }

    public final void M2() {
        R2();
    }

    public final MutableLiveData<List<SummaryClip>> M3() {
        return this.mSummaryClipList;
    }

    public final MutableLiveData<ArrayList<Long>> N3() {
        return this.mSummaryClipSplitPointList;
    }

    public final MutableLiveData<Long> O3() {
        return this.mSummaryDuration;
    }

    public final MutableLiveData<SummaryItem> P3() {
        return this.mSummaryItem;
    }

    public final MutableLiveData<LinkedList<SummaryPlayerThumbnail>> Q3() {
        return this.mSummaryThumbnailList;
    }

    public final MutableLiveData<SummaryVideo> R3() {
        return this.mSummaryVideo;
    }

    public final void U3() {
        final String deviceId = getCameraDevice().getDeviceId();
        final String value = this.mCurrentDate.getValue();
        SummaryItem value2 = this.mSummaryItem.getValue();
        String uuid = value2 != null ? value2.getUuid() : null;
        if (value == null || uuid == null) {
            return;
        }
        kotlin.jvm.internal.j.g(deviceId, "deviceId");
        if (deviceId.length() == 0) {
            return;
        }
        if (value.length() == 0) {
            return;
        }
        if (uuid.length() == 0) {
            return;
        }
        final DailySummaryRepository mDailySummaryRepository = getMDailySummaryRepository();
        qb0.a.e("initSummaryThumbnailList: summary date = " + value);
        List<SummaryClip> listQ0 = mDailySummaryRepository.Q0(deviceId, value);
        if (listQ0 != null) {
            this.mSummaryClipList.setValue(listQ0);
        }
        ze0.q<Boolean> qVarZ0 = mDailySummaryRepository.N0(deviceId, value, uuid).z0(1L);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$initSummaryThumbnailList$1$2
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
                if (it.booleanValue()) {
                    DailySummaryRepository dailySummaryRepository = mDailySummaryRepository;
                    String deviceId2 = deviceId;
                    kotlin.jvm.internal.j.g(deviceId2, "deviceId");
                    List<SummaryClip> listQ02 = dailySummaryRepository.Q0(deviceId2, value);
                    if (listQ02 != null) {
                        this.mSummaryClipList.postValue(listQ02);
                    }
                }
            }
        };
        ze0.q<Boolean> qVarG = qVarZ0.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.m1
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayViewModel.V3(lVar, obj);
            }
        });
        final SummaryPlayViewModel$initSummaryThumbnailList$1$3 summaryPlayViewModel$initSummaryThumbnailList$1$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel$initSummaryThumbnailList$1$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("getSummaryClipInfo failed: " + th2);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.n1
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryPlayViewModel.W3(summaryPlayViewModel$initSummaryThumbnailList$1$3, obj);
            }
        }).L0();
    }

    public final void Y2(boolean z11) {
        SummaryVideo value = this.mSummaryVideo.getValue();
        if (value != null) {
            String strA3 = a3(this, null, 1, null);
            if (strA3 != null) {
                this.mSummaryFileName = strA3;
                String strA = ac0.a.a(value.getM3u8());
                String uri = value.getUri();
                DecryptionInfo decryptionInfo = value.getDecryptionInfo();
                String key = decryptionInfo != null ? decryptionInfo.getKey() : null;
                a00.a aVar = new a00.a("1000", FileMemoryInfo.FileCategory.CATEGORY_SUMMARY_VIDEO);
                aVar.A(this.mSummaryFileName, strA, uri, key, new c(aVar, this, z11));
                this.mDownloadTask = aVar;
            }
        }
    }

    public final void Y3() {
        Z3();
        a4();
        c4();
        if (SummaryManager.f24937a.f(getCameraDevice().getDeviceId()) == null) {
            BaseSummaryListViewModel.n1(this, false, 1, null);
            pf0.j jVar = pf0.j.f86523a;
        }
    }

    @MainThread
    public final void Z3() {
        this.mStatus.setValue(0);
        MutableLiveData<Boolean> mutableLiveData = this.mShowCalendar;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.mPlayerMute.setValue(bool);
        this.mPlayerPause.setValue(bool);
        this.mShowFloating.setValue(bool);
        this.mPlayerCurrentTime.setValue(0L);
    }

    public final MutableLiveData<Boolean> b3() {
        return this.mAudioAvailableLiveData;
    }

    public final void b4(long j11) {
        k4(j11);
        E4(j11);
    }

    public final MutableLiveData<Boolean> c3() {
        return this.mCalendarNextMonthEnable;
    }

    public final void c4() {
        this.mSummaryItem.postValue(this.mDefaultSummaryItem);
        if (this.mCurrentDate.getValue() != null) {
            i3();
        }
        A1();
    }

    public final MutableLiveData<String> d3() {
        return this.mCalendarStr;
    }

    public final LiveData<List<com.tplink.libbaseui.base.widget.calendar.a>> e3() {
        return this.canCreateSummaryDateList;
    }

    public final void e4(int i11, long j11, boolean z11) {
        this.playerCurrentWindow = i11;
        this.playerPlaybackPosition = j11;
        this.playerPlayWhenReady = z11;
    }

    public final MutableLiveData<Boolean> f3() {
        return this.mCaptureSuccess;
    }

    public final void f4(boolean z11) {
        this.mAudioAvailableLiveData.postValue(Boolean.valueOf(z11));
    }

    public final LiveData<List<com.tplink.libbaseui.base.widget.calendar.a>> g3() {
        return this.createdSummaryDateList;
    }

    public final void g4(boolean z11) {
        this.mCalendarNextDayEnable.setValue(Boolean.valueOf(z11));
    }

    public final MutableLiveData<String> h3() {
        return this.mCurrentDate;
    }

    public final void h4(boolean z11) {
        this.mCalendarNextMonthEnable.setValue(Boolean.valueOf(z11));
    }

    public final void i4(String str) {
        kotlin.jvm.internal.j.h(str, "str");
        this.mCalendarStr.setValue(str);
    }

    public final void j4(com.tplink.libbaseui.base.widget.calendar.a oneDayInfo) {
        kotlin.jvm.internal.j.h(oneDayInfo, "oneDayInfo");
        int iE = oneDayInfo.e();
        int iD = oneDayInfo.d();
        int iC = oneDayInfo.c();
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iE), Integer.valueOf(iD), Integer.valueOf(iC)}, 3));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        this.mCurrentDate.setValue(str);
    }

    public final void k4(long j11) {
        this.mDisplayCurrentTime.setValue(Long.valueOf(j11));
    }

    public final void l4(long j11) {
        this.mPlayerCurrentTime.postValue(Long.valueOf(j11));
    }

    public final void m4(int i11) {
        this.playerCurrentWindow = i11;
    }

    public final void n4(boolean z11) {
        MutableLiveData<Boolean> mutableLiveData = this.mPlayerLoading;
        boolean z12 = false;
        if (z11) {
            SummaryItem value = this.mSummaryItem.getValue();
            if (value != null && value.getStatus() == 2) {
                z12 = true;
            }
        }
        mutableLiveData.setValue(Boolean.valueOf(z12));
    }

    public final void o4(boolean z11) {
        this.mPlayerPlayError.setValue(Boolean.valueOf(z11));
        if (z11) {
            p4(false);
            this.mPlayerLoading.setValue(Boolean.FALSE);
            S3();
        }
    }

    @Override // com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel
    public void p1() {
        super.p1();
        LinkedList<SummaryPlayerThumbnail> value = this.mSummaryThumbnailList.getValue();
        if (value != null) {
            value.clear();
        }
        D4();
    }

    public final MutableLiveData<Long> p3() {
        return this.mDisplayCurrentTime;
    }

    public final void p4(boolean z11) {
        this.mPlayerPlayable.setValue(Boolean.valueOf(z11));
        if (z11) {
            MutableLiveData<Boolean> mutableLiveData = this.mShowFloating;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.setValue(bool);
            this.mShowPlayerController.setValue(bool);
        }
    }

    public final LiveData<String> q3() {
        return this.displayCurrentTimeStr;
    }

    public final void q4(long j11) {
        this.playerPlaybackPosition = j11;
    }

    public final MutableLiveData<Integer> r3() {
        return this.mDownloadProgress;
    }

    public final void r4(boolean z11) {
        this.mPlayerUpdateProgress.postValue(Boolean.valueOf(z11));
    }

    public final MutableLiveData<Boolean> s3() {
        return this.mLoadingCurrentSummary;
    }

    public final void s4(boolean z11) {
        if (kotlin.jvm.internal.j.c(this.mShowCalendar.getValue(), Boolean.valueOf(z11))) {
            return;
        }
        MutableLiveData<String> mutableLiveData = this.mCalendarStr;
        String value = this.mCurrentDate.getValue();
        mutableLiveData.setValue(value != null ? kotlin.text.v.I0(value, 3) : null);
        this.mShowCalendar.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public final SummaryItem getMDefaultSummaryItem() {
        return this.mDefaultSummaryItem;
    }

    public final void t4(int i11) {
        this.mStatus.postValue(Integer.valueOf(i11));
        if (i11 != 5) {
            if (i11 != 6) {
                return;
            }
            this.mPlayerPause.postValue(Boolean.TRUE);
        } else {
            MutableLiveData<Boolean> mutableLiveData = this.mPlayerPause;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.postValue(bool);
            this.mSummaryClipHighlight.postValue(bool);
        }
    }

    public final void u4(boolean z11) {
        this.mSummaryClipHighlight.setValue(Boolean.valueOf(z11));
    }

    public final MutableLiveData<Long> v3() {
        return this.mPlayerCurrentTime;
    }

    public final void v4(ArrayList<Long> splitPointList) {
        kotlin.jvm.internal.j.h(splitPointList, "splitPointList");
        this.mSummaryClipSplitPointList.setValue(splitPointList);
    }

    /* JADX INFO: renamed from: w3, reason: from getter */
    public final int getPlayerCurrentWindow() {
        return this.playerCurrentWindow;
    }

    public final void w4(long j11) {
        this.mSummaryDuration.setValue(Long.valueOf(j11));
    }

    public final MutableLiveData<Boolean> x3() {
        return this.mPlayerLoading;
    }

    public final void x4(LinkedList<SummaryPlayerThumbnail> thumbnailList) {
        kotlin.jvm.internal.j.h(thumbnailList, "thumbnailList");
        this.mSummaryThumbnailList.postValue(thumbnailList);
    }

    public final void y2() {
        z2();
    }

    public final MutableLiveData<Boolean> y3() {
        return this.mPlayerMute;
    }

    public final MutableLiveData<Boolean> z3() {
        return this.mPlayerPause;
    }

    /* JADX INFO: compiled from: SummaryPlayViewModel.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/tplink/iot/dailysummary/viewmodel/SummaryPlayViewModel$b", "Lze0/v;", "", "Lio/reactivex/disposables/b;", "d", "Lpf0/j;", "onSubscribe", "t", "a", "", "e", "onError", "onComplete", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ze0.v<Boolean> {
        b() {
        }

        public void a(boolean z11) {
            SummaryPlayViewModel.this.mCaptureSuccess.setValue(Boolean.valueOf(z11));
        }

        @Override // ze0.v
        public void onError(Throwable e11) {
            kotlin.jvm.internal.j.h(e11, "e");
            qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "capturePic failed: " + e11.getMessage());
            SummaryPlayViewModel.this.mCaptureSuccess.setValue(Boolean.FALSE);
        }

        @Override // ze0.v
        public /* bridge */ /* synthetic */ void onNext(Boolean bool) {
            a(bool.booleanValue());
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b d11) {
            kotlin.jvm.internal.j.h(d11, "d");
        }

        @Override // ze0.v
        public void onComplete() {
        }
    }

    public final void d4() {
    }

    /* JADX INFO: compiled from: SummaryPlayViewModel.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u001a\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¨\u0006\u0013"}, d2 = {"com/tplink/iot/dailysummary/viewmodel/SummaryPlayViewModel$c", "Lc00/b;", "", "reason", "totalDuration", "Lpf0/j;", "d", "", "snapFileName", "c", "", "totalLength", "curLength", "curTs", "a", "onStart", "", "errorMsg", "onError", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c00.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a00.a f25275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SummaryPlayViewModel f25276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f25277c;

        c(a00.a aVar, SummaryPlayViewModel summaryPlayViewModel, boolean z11) {
            this.f25275a = aVar;
            this.f25276b = summaryPlayViewModel;
            this.f25277c = z11;
        }

        @Override // c00.b
        public void a(long j11, long j12, int i11) {
            a00.a aVar = this.f25276b.mDownloadTask;
            boolean z11 = false;
            if (aVar != null && aVar.H()) {
                z11 = true;
            }
            if (!z11 || j11 <= 0) {
                return;
            }
            float f11 = j12 / j11;
            if (f11 < 1.0f) {
                this.f25276b.mDownloadProgress.setValue(Integer.valueOf((int) (80 * f11)));
            } else {
                this.f25276b.C4();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // c00.b
        public void d(int i11, int i12) {
            qb0.a.d(PlaySelectAudioParams.TYPE_TEST, "download onSuccess: \n saveFilePath = " + this.f25275a.D());
            if (!z70.o.k(this.f25275a.D())) {
                a80.d.E(this.f25276b.getCameraDevice(), String.valueOf(System.currentTimeMillis()), this.f25275a.D(), i12, FileMemoryInfo.FileCategory.CATEGORY_SUMMARY_VIDEO);
            }
            this.f25276b.mStatus.postValue(Integer.valueOf(i11 == 201 ? 4 : 2));
            HashMap map = this.f25276b.mSummaryFilePathMap;
            String str = this.f25276b.getCameraDevice().getDeviceId() + ((String) this.f25276b.mCurrentDate.getValue());
            String saveFilePath = this.f25275a.D();
            kotlin.jvm.internal.j.g(saveFilePath, "saveFilePath");
            map.put(str, saveFilePath);
            if (this.f25277c) {
                this.f25276b.mReadyToShareSummary.postValue(this.f25275a.D());
            }
            this.f25276b.D4();
        }

        @Override // c00.a
        public void onError(Throwable errorMsg) {
            kotlin.jvm.internal.j.h(errorMsg, "errorMsg");
            this.f25276b.mStatus.postValue(3);
            this.f25276b.D4();
        }

        @Override // c00.a
        public void onStart() {
            this.f25276b.mStatus.postValue(1);
            this.f25276b.N2();
        }

        @Override // c00.b
        public void c(String str, int i11) {
        }
    }
}
