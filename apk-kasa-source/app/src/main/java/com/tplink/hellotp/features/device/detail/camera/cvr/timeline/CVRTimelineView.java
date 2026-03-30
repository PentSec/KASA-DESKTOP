package com.tplink.hellotp.features.device.detail.camera.cvr.timeline;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.os.ConfigurationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.work.PeriodicWorkRequest;
import com.tplink.hellotp.features.device.detail.camera.cvr.j0;
import com.tplink.hellotp.features.device.detail.camera.cvr.timeline.CVRTimelineView;
import com.tplink.hellotp.util.a0;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.devices.camera.impl.EventTriggerType;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.collections.w;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import u7.f;
import u7.g;
import u7.h;
import xb.CVREvent;
import xb.c;

/* JADX INFO: compiled from: CVRTimelineView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0082\u00022\u00020\u0001:\u0001]B\u0015\b\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0006\bû\u0001\u0010ü\u0001B!\b\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\u0010þ\u0001\u001a\u0005\u0018\u00010ý\u0001¢\u0006\u0006\bû\u0001\u0010ÿ\u0001B*\b\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\u0010þ\u0001\u001a\u0005\u0018\u00010ý\u0001\u0012\u0007\u0010\u0080\u0002\u001a\u00020\u0004¢\u0006\u0006\bû\u0001\u0010\u0081\u0002J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u0002H\u0002J\b\u0010\u0014\u001a\u00020\u0002H\u0002J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J(\u0010\"\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011H\u0002J\u0010\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020#H\u0002J(\u0010&\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011H\u0002J\u0010\u0010(\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002J\u0010\u0010)\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002J\u0010\u0010*\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002J(\u0010-\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0002J\u0010\u0010.\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J&\u00103\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00102\u001a\u00020'H\u0002J \u00106\u001a\u00020'2\u0006\u0010\u0010\u001a\u0002002\u0006\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001dH\u0002J\u0010\u00107\u001a\u00020\u00112\u0006\u00102\u001a\u00020'H\u0002J\u0010\u00108\u001a\u00020\u00112\u0006\u00102\u001a\u00020'H\u0002J\u0018\u00109\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u0002002\u0006\u00104\u001a\u00020\u001dH\u0002J\u0018\u0010:\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u0002002\u0006\u00104\u001a\u00020\u001dH\u0002J\u0010\u0010<\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u0011H\u0002J\u0010\u0010=\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010>\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010?\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010@\u001a\u00020\u0002H\u0002J\u0010\u0010A\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010B\u001a\u00020'H\u0002J\b\u0010C\u001a\u00020\u0011H\u0002J\b\u0010D\u001a\u00020\u0002H\u0002J\b\u0010E\u001a\u00020\u0002H\u0002J\b\u0010F\u001a\u00020\u0002H\u0002J\u0010\u0010H\u001a\u00020\u00022\u0006\u0010G\u001a\u00020'H\u0002J\u0010\u0010J\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u001dH\u0002J\u0010\u0010M\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010KJ\u000e\u0010N\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u001dJ\u000e\u0010Q\u001a\u00020\u00022\u0006\u0010P\u001a\u00020OJ\u000e\u0010S\u001a\u00020\u00022\u0006\u0010R\u001a\u00020'J\u0010\u0010T\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010U\u001a\u00020\u0002H\u0016J\u0012\u0010V\u001a\u00020'2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0006\u0010W\u001a\u00020'J\n\u0010Y\u001a\u0004\u0018\u00010XH\u0014J\u0012\u0010[\u001a\u00020\u00022\b\u0010Z\u001a\u0004\u0018\u00010XH\u0014J\u0006\u0010\\\u001a\u00020'R\u0014\u0010^\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010<R\u0014\u0010`\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010<R\u0014\u0010b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010<R\u0014\u0010c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010<R\u0014\u0010d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010<R\u0014\u0010e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010<R\u0014\u0010f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010<R\u0014\u0010g\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010<R\u0014\u0010h\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010<R\u0014\u0010i\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010<R\u0014\u0010l\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010kR\u0014\u0010m\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010<R\u001c\u0010q\u001a\n o*\u0004\u0018\u00010n0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010pR\u001c\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b9\u0010<\u0012\u0004\br\u0010sR\u0016\u0010u\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010tR\u0016\u0010v\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010tR\u0016\u0010w\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010<R\u0016\u0010G\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010tR\u0016\u0010x\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010<R\u0016\u0010z\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010<R\u0016\u0010{\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010<R\u0016\u0010|\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0016\u0010}\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010\u007f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010~R\u0017\u0010\u0080\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010=R\u0017\u0010\u0081\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0016\u0010I\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0084\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0084\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0084\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0084\u0001R\u001a\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0093\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010)R\u0016\u0010\u0095\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010)R\u0016\u0010\u0097\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010)R\u0016\u0010\u0099\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010)R\u0016\u0010\u009b\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010)R\u0018\u0010\u009d\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010)R\u0016\u0010\u009f\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010)R\u0016\u0010¡\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010)R\u0016\u0010£\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¢\u0001\u0010)R\u0016\u0010¥\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¤\u0001\u0010)R\u0016\u0010§\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010)R\u0016\u0010©\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¨\u0001\u0010)R\u0016\u0010«\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bª\u0001\u0010)R\u0016\u0010\u00ad\u0001\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¬\u0001\u0010)R\u001a\u0010±\u0001\u001a\u0005\u0018\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010³\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b²\u0001\u0010<R\u0018\u0010µ\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b´\u0001\u0010<R\u001a\u0010·\u0001\u001a\u0005\u0018\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010°\u0001R\u0018\u0010¹\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¸\u0001\u0010<R\u0018\u0010»\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bº\u0001\u0010<R\u001a\u0010½\u0001\u001a\u0005\u0018\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010°\u0001R\u0018\u0010¿\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¾\u0001\u0010<R\u0018\u0010Á\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÀ\u0001\u0010<R\u001a\u0010Å\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0018\u0010É\u0001\u001a\u00030Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010Ë\u0001\u001a\u00030Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010È\u0001R\u0018\u0010Í\u0001\u001a\u00030Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010È\u0001R\u0018\u0010Ï\u0001\u001a\u00030Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010È\u0001R\u0018\u0010Ñ\u0001\u001a\u00030Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010È\u0001R\u0017\u0010Ô\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0017\u0010Ö\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\b\n\u0006\bÕ\u0001\u0010Ó\u0001R\u0018\u0010Ø\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b×\u0001\u0010tR!\u0010Ü\u0001\u001a\f o*\u0005\u0018\u00010Ù\u00010Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R#\u0010â\u0001\u001a\t\u0012\u0004\u0012\u0002000Ý\u00018\u0006¢\u0006\u0010\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001R\u001e\u0010ä\u0001\u001a\t\u0012\u0004\u0012\u0002000Ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ß\u0001R,\u0010ì\u0001\u001a\u0005\u0018\u00010å\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R,\u0010ô\u0001\u001a\u0005\u0018\u00010í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R\u0018\u0010ø\u0001\u001a\u00030õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u0018\u0010ú\u0001\u001a\u00030õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010÷\u0001¨\u0006\u0083\u0002"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/timeline/CVRTimelineView;", "Landroid/view/View;", "Lpf0/j;", "y", "", "timelineScale", "setTimelineScale", "Landroid/graphics/Canvas;", "canvas", "h", "q", "p", "i", "drawableBottom", "j", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "d", "P", "H", "xDelta", "O", "dp", "Landroid/content/Context;", "context", "f", "sp", "g", "", "v", "time", "startX", "startY", "n", "Ljava/util/Date;", "", "w", "o", "", "D", "F", "G", "textMidX", "textEndY", "l", "k", "", "Lxb/a;", "events", "isDrawingAllRecordedEvents", "m", "timelineStartTime", "timelineEndTime", ExifInterface.LATITUDE_SOUTH, "u", "r", "s", "t", "xPosition", "I", "J", "K", "L", "M", "Q", ExifInterface.LONGITUDE_EAST, "getZoomDistance", "C", "B", "z", "isScrolling", "setIsScrolling", "currentTime", "U", "Ljava/util/TimeZone;", Location.TIMEZONE, "setCurrentTimezone", "setCurrentTime", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;", "cvrInformation", ExifInterface.GPS_DIRECTION_TRUE, "loading", "setLoading", "onDraw", "computeScroll", "onTouchEvent", "x", "Landroid/os/Parcelable;", "onSaveInstanceState", DefaultStatesBean.KEY_STATE, "onRestoreInstanceState", "e", "a", "timelineWholeViewBackgroundColor", "b", "timelineBackgroundColor", "c", "timelineTimeMarkerColor", "recordingAvailableColor", "activityDetectedColor", "personDetectedColor", "babyCryDetectedColor", "doorbellPressDetectedColor", "timelineCenterDashedLineColor", "timelineLoadingBackgroundColor", "Landroid/widget/Scroller;", "Landroid/widget/Scroller;", "scroller", "minFlingVelocity", "Landroid/view/VelocityTracker;", "kotlin.jvm.PlatformType", "Landroid/view/VelocityTracker;", "velocityTracker", "getTimelineScale$annotations", "()V", "Z", "scrollable", "zoomingTimeline", "lastTwoFingerDistance", "lastX", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "scrollDelta", "lastViewUpdateX", "lastFingerDistance", "eventEndTime", "Ljava/lang/Long;", "timePerPixel", "timePerMarker", "markerPixelCount", "Landroid/graphics/Paint;", ExifInterface.LONGITUDE_WEST, "Landroid/graphics/Paint;", "backgroundPaint", "p0", "timelineBackgroundPaint", "b1", "timelineTimeMarkerPaint", "i1", "timelineTimeMarkerLinePaint", "p1", "cvrEventPaint", "Landroid/graphics/RectF;", "v1", "Landroid/graphics/RectF;", "eventRect", "x1", "oneMinuteScaleZoomDistance", "y1", "zoomDistanceInterval", "M1", "fiveMinutesScaleZoomDistance", "V1", "twentyMinutesScaleZoomDistance", "b2", "oneHourScaleZoomDistance", "i2", "zoomDistance", "p2", "downArrowHeight", "v2", "timelineHeight", "x2", "arrowTopMargin", "y2", "currentMarkerWidth", "V2", "timeMarkerStartY", "p3", "timeMarkerDescriptionTopMargin", "v3", "timeLineEventViewTopBottomPadding", "m4", "centerMakerLineTopBottomMargin", "Landroid/graphics/drawable/Drawable;", "n4", "Landroid/graphics/drawable/Drawable;", "arrowDrawable", "o4", "arrowHeight", "p4", "arrowWidth", "q4", "sunIconDrawable", "r4", "sunIconHeight", "s4", "sunIconWidth", "t4", "moonIconDrawable", "u4", "moonIconHeight", "v4", "moonIconWidth", "Ljava/util/Locale;", "w4", "Ljava/util/Locale;", AuthenticationConstants.FACET_LOCALE, "Ljava/text/SimpleDateFormat;", "x4", "Ljava/text/SimpleDateFormat;", "twentyFourHourDateFormat", "y4", "twelveHourDateFormat", "z4", "hourViewTwentyFourHourTimeFormat", "A4", "hourViewTwelveHourTimeFormat", "B4", "amPmSimpleDateFormat", "C4", "Ljava/lang/String;", "midnightTimeString", "D4", "noonTimeString", "E4", "isLoading", "Landroid/animation/ValueAnimator;", "F4", "Landroid/animation/ValueAnimator;", "loadingAnimator", "", "G4", "Ljava/util/List;", "getAllRecordedEvents", "()Ljava/util/List;", "allRecordedEvents", "H4", "detectedEvents", "Lxb/b;", "I4", "Lxb/b;", "getTimeSelectionListener", "()Lxb/b;", "setTimeSelectionListener", "(Lxb/b;)V", "timeSelectionListener", "Lxb/c;", "J4", "Lxb/c;", "getTimeChangeListener", "()Lxb/c;", "setTimeChangeListener", "(Lxb/c;)V", "timeChangeListener", "Ljava/lang/Runnable;", "K4", "Ljava/lang/Runnable;", "pointerUpRunnable", "L4", "onScrollEndRunnable", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "N4", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVRTimelineView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int scrollDelta;

    /* JADX INFO: renamed from: A4, reason: from kotlin metadata */
    private final SimpleDateFormat hourViewTwelveHourTimeFormat;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int lastViewUpdateX;

    /* JADX INFO: renamed from: B4, reason: from kotlin metadata */
    private final SimpleDateFormat amPmSimpleDateFormat;

    /* JADX INFO: renamed from: C4, reason: from kotlin metadata */
    private final String midnightTimeString;

    /* JADX INFO: renamed from: D4, reason: from kotlin metadata */
    private final String noonTimeString;

    /* JADX INFO: renamed from: E4, reason: from kotlin metadata */
    private boolean isLoading;

    /* JADX INFO: renamed from: F4, reason: from kotlin metadata */
    private final ValueAnimator loadingAnimator;

    /* JADX INFO: renamed from: G4, reason: from kotlin metadata */
    private final List<CVREvent> allRecordedEvents;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private float lastFingerDistance;

    /* JADX INFO: renamed from: H4, reason: from kotlin metadata */
    private final List<CVREvent> detectedEvents;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private long eventEndTime;

    /* JADX INFO: renamed from: I4, reason: from kotlin metadata */
    private xb.b timeSelectionListener;

    /* JADX INFO: renamed from: J4, reason: from kotlin metadata */
    private c timeChangeListener;

    /* JADX INFO: renamed from: K4, reason: from kotlin metadata */
    private final Runnable pointerUpRunnable;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private Long timePerPixel;

    /* JADX INFO: renamed from: L4, reason: from kotlin metadata */
    private final Runnable onScrollEndRunnable;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private long timePerMarker;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final float fiveMinutesScaleZoomDistance;
    public Map<Integer, View> M4 = new LinkedHashMap();

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private float markerPixelCount;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private long currentTime;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final float twentyMinutesScaleZoomDistance;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final float timeMarkerStartY;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final Paint backgroundPaint;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int timelineWholeViewBackgroundColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int timelineBackgroundColor;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final Paint timelineTimeMarkerPaint;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final float oneHourScaleZoomDistance;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int timelineTimeMarkerColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int recordingAvailableColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int activityDetectedColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int personDetectedColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int babyCryDetectedColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int doorbellPressDetectedColor;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final Paint timelineTimeMarkerLinePaint;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private float zoomDistance;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int timelineCenterDashedLineColor;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final float centerMakerLineTopBottomMargin;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final Drawable arrowDrawable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int timelineLoadingBackgroundColor;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private int arrowHeight;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Scroller scroller;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final Paint timelineBackgroundPaint;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final Paint cvrEventPaint;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final float downArrowHeight;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final float timeMarkerDescriptionTopMargin;

    /* JADX INFO: renamed from: p4, reason: collision with root package name and from kotlin metadata */
    private int arrowWidth;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int minFlingVelocity;

    /* JADX INFO: renamed from: q4, reason: collision with root package name and from kotlin metadata */
    private final Drawable sunIconDrawable;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: r4, reason: collision with root package name and from kotlin metadata */
    private int sunIconHeight;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int timelineScale;

    /* JADX INFO: renamed from: s4, reason: collision with root package name and from kotlin metadata */
    private int sunIconWidth;

    /* JADX INFO: renamed from: t4, reason: collision with root package name and from kotlin metadata */
    private final Drawable moonIconDrawable;

    /* JADX INFO: renamed from: u4, reason: collision with root package name and from kotlin metadata */
    private int moonIconHeight;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean scrollable;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private RectF eventRect;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final float timelineHeight;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final float timeLineEventViewTopBottomPadding;

    /* JADX INFO: renamed from: v4, reason: collision with root package name and from kotlin metadata */
    private int moonIconWidth;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean zoomingTimeline;

    /* JADX INFO: renamed from: w4, reason: collision with root package name and from kotlin metadata */
    private final Locale locale;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int lastTwoFingerDistance;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final float oneMinuteScaleZoomDistance;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final float arrowTopMargin;

    /* JADX INFO: renamed from: x4, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat twentyFourHourDateFormat;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isScrolling;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final float zoomDistanceInterval;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final float currentMarkerWidth;

    /* JADX INFO: renamed from: y4, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat twelveHourDateFormat;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int lastX;

    /* JADX INFO: renamed from: z4, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat hourViewTwentyFourHourTimeFormat;

    /* JADX INFO: compiled from: CVRTimelineView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13093a;

        static {
            int[] iArr = new int[EventTriggerType.values().length];
            try {
                iArr[EventTriggerType.MOTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EventTriggerType.SOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EventTriggerType.PERSON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EventTriggerType.BABY_CRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EventTriggerType.RING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13093a = iArr;
        }
    }

    public CVRTimelineView(Context context) {
        super(context);
        this.timelineWholeViewBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_background_color_primary);
        this.timelineBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_background_color_secondary);
        this.timelineTimeMarkerColor = ContextCompat.getColor(getContext(), f.timeline_time_marker_color);
        this.recordingAvailableColor = ContextCompat.getColor(getContext(), f.timeline_recording_available_color);
        this.activityDetectedColor = ContextCompat.getColor(getContext(), f.timeline_activity_detected_area_color);
        this.personDetectedColor = ContextCompat.getColor(getContext(), f.timeline_person_detected_area_color);
        this.babyCryDetectedColor = ContextCompat.getColor(getContext(), f.timeline_baby_cry_detected_area_color);
        this.doorbellPressDetectedColor = ContextCompat.getColor(getContext(), f.timeline_doorbell_press_detected_area_color);
        this.timelineCenterDashedLineColor = ContextCompat.getColor(getContext(), f.timeline_center_dashed_line_color);
        this.timelineLoadingBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_loading_background_color);
        this.scroller = new Scroller(getContext());
        this.minFlingVelocity = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.velocityTracker = VelocityTracker.obtain();
        this.timelineScale = 2;
        this.scrollable = true;
        this.timePerMarker = 1200000L;
        Context context2 = getContext();
        j.g(context2, "context");
        this.markerPixelCount = f(60.0f, context2);
        this.backgroundPaint = new Paint();
        this.timelineBackgroundPaint = new Paint();
        this.timelineTimeMarkerPaint = new Paint();
        this.timelineTimeMarkerLinePaint = new Paint();
        this.cvrEventPaint = new Paint();
        this.eventRect = new RectF();
        Context context3 = getContext();
        j.g(context3, "context");
        float f11 = f(60.0f, context3);
        this.oneMinuteScaleZoomDistance = f11;
        Context context4 = getContext();
        j.g(context4, "context");
        float f12 = f(15.0f, context4);
        this.zoomDistanceInterval = f12;
        float f13 = f11 - f12;
        this.fiveMinutesScaleZoomDistance = f13;
        float f14 = f13 - f12;
        this.twentyMinutesScaleZoomDistance = f14;
        this.oneHourScaleZoomDistance = f14 - f12;
        this.downArrowHeight = getResources().getDimension(g.cvr_down_arrow_height);
        this.timelineHeight = getResources().getDimension(g.cvr_timeline_height);
        this.arrowTopMargin = getResources().getDimension(g.cvr_arrow_top_margin);
        Context context5 = getContext();
        j.g(context5, "context");
        this.currentMarkerWidth = f(1.0f, context5);
        this.timeMarkerStartY = getResources().getDimension(g.cvr_time_marker_start_y);
        Context context6 = getContext();
        j.g(context6, "context");
        this.timeMarkerDescriptionTopMargin = f(10.0f, context6);
        this.timeLineEventViewTopBottomPadding = getResources().getDimension(g.cvr_timeline_event_view_top_bottom_padding);
        this.centerMakerLineTopBottomMargin = getResources().getDimension(g.cvr_center_marker_line_top_bottom_margin);
        this.arrowDrawable = ContextCompat.getDrawable(getContext(), h.ic_timeline_downward_arrow);
        this.sunIconDrawable = ContextCompat.getDrawable(getContext(), h.ic_cvr_sun);
        this.moonIconDrawable = ContextCompat.getDrawable(getContext(), h.ic_cvr_moon);
        Locale locale = ConfigurationCompat.getLocales(getResources().getConfiguration()).get(0);
        this.locale = locale;
        this.twentyFourHourDateFormat = new SimpleDateFormat("HH:mm", locale);
        this.twelveHourDateFormat = new SimpleDateFormat("hh:mm", locale);
        this.hourViewTwentyFourHourTimeFormat = new SimpleDateFormat("HH", locale);
        this.hourViewTwelveHourTimeFormat = new SimpleDateFormat("hh", locale);
        this.amPmSimpleDateFormat = new SimpleDateFormat("a", locale);
        this.midnightTimeString = "00:00";
        this.noonTimeString = "12:00";
        this.loadingAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.allRecordedEvents = new ArrayList();
        this.detectedEvents = new ArrayList();
        this.pointerUpRunnable = new Runnable() { // from class: xb.d
            @Override // java.lang.Runnable
            public final void run() {
                CVRTimelineView.R(this.f92677a);
            }
        };
        this.onScrollEndRunnable = new Runnable() { // from class: xb.e
            @Override // java.lang.Runnable
            public final void run() {
                CVRTimelineView.N(this.f92678a);
            }
        };
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(CVRTimelineView this$0, ValueAnimator it) {
        j.h(this$0, "this$0");
        j.h(it, "it");
        this$0.timelineBackgroundPaint.setColor(ColorUtils.blendARGB(this$0.timelineBackgroundColor, this$0.timelineLoadingBackgroundColor, it.getAnimatedFraction()));
        this$0.postInvalidate();
    }

    private final void B() {
        Drawable drawable = this.arrowDrawable;
        this.arrowHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
        Drawable drawable2 = this.arrowDrawable;
        this.arrowWidth = drawable2 != null ? drawable2.getIntrinsicWidth() : 0;
        Drawable drawable3 = this.sunIconDrawable;
        this.sunIconHeight = drawable3 != null ? drawable3.getIntrinsicHeight() : 0;
        Drawable drawable4 = this.sunIconDrawable;
        this.sunIconWidth = drawable4 != null ? drawable4.getIntrinsicWidth() : 0;
        Drawable drawable5 = this.moonIconDrawable;
        this.moonIconHeight = drawable5 != null ? drawable5.getIntrinsicHeight() : 0;
        Drawable drawable6 = this.moonIconDrawable;
        this.moonIconWidth = drawable6 != null ? drawable6.getIntrinsicWidth() : 0;
    }

    private final void C() {
        this.backgroundPaint.setColor(this.timelineWholeViewBackgroundColor);
        this.backgroundPaint.setAntiAlias(true);
        this.timelineBackgroundPaint.setColor(this.timelineBackgroundColor);
        this.backgroundPaint.setAntiAlias(true);
        this.timelineTimeMarkerPaint.setColor(this.timelineTimeMarkerColor);
        this.timelineTimeMarkerPaint.setAntiAlias(true);
        Paint paint = this.timelineTimeMarkerPaint;
        Context context = getContext();
        j.g(context, "context");
        paint.setTextSize(g(12.0f, context));
        this.timelineTimeMarkerPaint.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Medium.ttf"));
        this.timelineTimeMarkerLinePaint.setColor(this.timelineCenterDashedLineColor);
        this.timelineTimeMarkerLinePaint.setAntiAlias(true);
        this.timelineTimeMarkerLinePaint.setStrokeWidth(this.currentMarkerWidth);
        Context context2 = getContext();
        j.g(context2, "context");
        Context context3 = getContext();
        j.g(context3, "context");
        this.timelineTimeMarkerLinePaint.setPathEffect(new DashPathEffect(CollectionsKt___CollectionsKt.m0(r.l(Float.valueOf(f(5.0f, context2)), Float.valueOf(f(2.0f, context3)))), 0.0f));
        this.cvrEventPaint.setAntiAlias(true);
    }

    private final boolean D(long time) {
        return F(time) || G(time);
    }

    private final boolean E() {
        this.velocityTracker.computeCurrentVelocity(1000);
        float xVelocity = this.velocityTracker.getXVelocity();
        if (Math.abs(xVelocity) <= this.minFlingVelocity) {
            return false;
        }
        this.scroller.fling(0, 0, (int) xVelocity, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
        return true;
    }

    private final boolean F(long time) {
        return t.r(this.midnightTimeString, this.twentyFourHourDateFormat.format(new Date(time)), true);
    }

    private final boolean G(long time) {
        return t.r(this.noonTimeString, this.twentyFourHourDateFormat.format(new Date(time)), true);
    }

    private final void H() {
        xb.b bVar = this.timeSelectionListener;
        if (bVar != null) {
            long j11 = this.currentTime;
            long width = getWidth() / 2;
            Long l11 = this.timePerPixel;
            if (l11 != null) {
                long jLongValue = j11 - (width * l11.longValue());
                long j12 = this.currentTime;
                long width2 = getWidth() / 2;
                Long l12 = this.timePerPixel;
                if (l12 != null) {
                    bVar.b9(this.currentTime, jLongValue, (width2 * l12.longValue()) + j12);
                }
            }
        }
    }

    private final void I(float f11) {
        removeCallbacks(this.onScrollEndRunnable);
        setIsScrolling(true);
        this.scroller.forceFinished(true);
        this.lastX = (int) f11;
        this.scrollDelta = 0;
    }

    private final void J(MotionEvent motionEvent) {
        if (this.zoomingTimeline) {
            Q(motionEvent);
        } else if (this.scrollable) {
            int x11 = (int) (this.lastX - motionEvent.getX());
            this.scrollDelta = x11;
            O(x11);
        }
    }

    private final void K(MotionEvent motionEvent) {
        this.lastTwoFingerDistance = (int) d(motionEvent);
        this.zoomDistance = getZoomDistance();
        this.zoomingTimeline = true;
        this.scrollable = false;
        removeCallbacks(this.pointerUpRunnable);
    }

    private final void L(MotionEvent motionEvent) {
        this.zoomingTimeline = false;
        postDelayed(this.pointerUpRunnable, 500L);
    }

    private final void M() {
        boolean zE = E();
        if (!this.scrollable || zE) {
            return;
        }
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(CVRTimelineView this$0) {
        j.h(this$0, "this$0");
        this$0.setIsScrolling(false);
        this$0.H();
    }

    private final void O(int i11) {
        long jCurrentTimeMillis = ((long) ((((long) i11) * this.timePerMarker) / this.markerPixelCount)) + this.currentTime;
        long j11 = this.eventEndTime;
        if (jCurrentTimeMillis > j11) {
            if (j11 != 0) {
                jCurrentTimeMillis = j11;
            } else if (jCurrentTimeMillis > System.currentTimeMillis()) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        U(jCurrentTimeMillis);
        postInvalidate();
    }

    private final void P() {
        this.lastX = 0;
        this.scrollDelta = 0;
        postInvalidate();
        postDelayed(this.onScrollEndRunnable, 300L);
    }

    private final void Q(MotionEvent motionEvent) {
        float fD = d(motionEvent);
        if (fD == 0.0f) {
            return;
        }
        if (this.lastFingerDistance == 0.0f) {
            this.lastFingerDistance = fD;
            return;
        }
        if (Math.abs((fD - r1) / r1) <= 0.01d) {
            this.lastFingerDistance = fD;
            return;
        }
        float f11 = this.zoomDistance;
        float f12 = this.lastFingerDistance;
        float f13 = f11 * (1 + (((fD - f12) / f12) * 1.2f));
        this.zoomDistance = f13;
        this.lastFingerDistance = fD;
        int i11 = this.timelineScale;
        if (i11 != 1) {
            if (i11 == 2) {
                float f14 = this.twentyMinutesScaleZoomDistance;
                float f15 = this.zoomDistanceInterval;
                float f16 = 2;
                if (f13 < f14 - (f15 / f16)) {
                    this.timelineScale = 1;
                    this.timePerMarker = 3600000L;
                    this.timePerPixel = Long.valueOf((long) (3600000 / this.markerPixelCount));
                } else if (f13 > f14 + (f15 / f16)) {
                    this.timelineScale = 3;
                    this.timePerMarker = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
                    this.timePerPixel = Long.valueOf((long) (PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS / this.markerPixelCount));
                }
            } else if (i11 == 3) {
                float f17 = this.fiveMinutesScaleZoomDistance;
                float f18 = this.zoomDistanceInterval;
                float f19 = 2;
                if (f13 < f17 - (f18 / f19)) {
                    this.timelineScale = 2;
                    this.timePerMarker = 1200000L;
                    this.timePerPixel = Long.valueOf((long) (1200000 / this.markerPixelCount));
                } else if (f13 > f17 + (f18 / f19)) {
                    this.timelineScale = 4;
                    this.timePerMarker = 60000L;
                    this.timePerPixel = Long.valueOf((long) (60000 / this.markerPixelCount));
                }
            } else if (i11 == 4 && f13 < this.oneMinuteScaleZoomDistance - (this.zoomDistanceInterval / 2)) {
                this.timelineScale = 3;
                this.timePerMarker = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
                this.timePerPixel = Long.valueOf((long) (PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS / this.markerPixelCount));
            }
        } else if (f13 > this.oneHourScaleZoomDistance + (this.zoomDistanceInterval / 2)) {
            this.timelineScale = 2;
            this.timePerMarker = 1200000L;
            this.timePerPixel = Long.valueOf((long) (1200000 / this.markerPixelCount));
        }
        float f21 = this.zoomDistance;
        float f22 = this.oneHourScaleZoomDistance;
        if (f21 < f22) {
            this.zoomDistance = f22;
        }
        float f23 = this.zoomDistance;
        float f24 = this.oneMinuteScaleZoomDistance;
        if (f23 > f24) {
            this.zoomDistance = f24;
        }
        postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(CVRTimelineView this$0) {
        j.h(this$0, "this$0");
        this$0.setIsScrolling(false);
        this$0.scrollable = true;
    }

    private final boolean S(CVREvent event, long timelineStartTime, long timelineEndTime) {
        return event.getEndTime() < timelineStartTime || event.getStartTime() > timelineEndTime;
    }

    private final void U(long j11) {
        this.currentTime = j11;
        c cVar = this.timeChangeListener;
        if (cVar != null) {
            cVar.fa(j11);
        }
    }

    private final float d(MotionEvent event) {
        try {
            float x11 = event.getX(0) - event.getX(1);
            float y11 = event.getY(0) - event.getY(1);
            return (float) Math.sqrt((x11 * x11) + (y11 * y11));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    private final float f(float dp2, Context context) {
        return a0.a(dp2, context);
    }

    private final float g(float sp2, Context context) {
        return a0.c(sp2, context);
    }

    private final float getZoomDistance() {
        int i11 = this.timelineScale;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? this.oneMinuteScaleZoomDistance : this.fiveMinutesScaleZoomDistance : this.twentyMinutesScaleZoomDistance : this.oneHourScaleZoomDistance;
    }

    private final void h(Canvas canvas) {
        canvas.drawColor(this.timelineWholeViewBackgroundColor);
    }

    private final void i(Canvas canvas) {
        int i11 = (int) this.arrowTopMargin;
        int i12 = this.arrowHeight + i11;
        int width = (getWidth() / 2) - (this.arrowWidth / 2);
        int width2 = (getWidth() / 2) + (this.arrowWidth / 2);
        Drawable drawable = this.arrowDrawable;
        if (drawable != null) {
            drawable.setBounds(width, i11, width2, i12);
        }
        Drawable drawable2 = this.arrowDrawable;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        j(canvas, i12);
    }

    private final void j(Canvas canvas, int i11) {
        float f11 = this.centerMakerLineTopBottomMargin;
        float f12 = i11 + f11;
        float f13 = (this.timelineHeight + f12) - f11;
        float f14 = 2;
        canvas.drawLine(getWidth() / f14, f12, getWidth() / f14, f13, this.timelineTimeMarkerLinePaint);
    }

    private final void k(Canvas canvas) {
        m(canvas, this.allRecordedEvents, true);
        m(canvas, this.detectedEvents, false);
    }

    private final void l(Canvas canvas, long j11, float f11, float f12) {
        if (G(j11)) {
            int i11 = this.sunIconWidth;
            float f13 = f11 - (i11 / 2);
            float f14 = f11 + (i11 / 2);
            float f15 = this.sunIconHeight + f12;
            Drawable drawable = this.sunIconDrawable;
            if (drawable != null) {
                drawable.setBounds((int) f13, (int) f12, (int) f14, (int) f15);
            }
            Drawable drawable2 = this.sunIconDrawable;
            if (drawable2 != null) {
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        int i12 = this.moonIconWidth;
        float f16 = f11 - (i12 / 2);
        float f17 = f11 + (i12 / 2);
        float f18 = this.moonIconHeight + f12;
        Drawable drawable3 = this.moonIconDrawable;
        if (drawable3 != null) {
            drawable3.setBounds((int) f16, (int) f12, (int) f17, (int) f18);
        }
        Drawable drawable4 = this.moonIconDrawable;
        if (drawable4 != null) {
            drawable4.draw(canvas);
        }
    }

    private final void m(Canvas canvas, List<CVREvent> list, boolean z11) {
        if (list.isEmpty()) {
            return;
        }
        long j11 = this.currentTime;
        Long l11 = this.timePerPixel;
        long j12 = 2;
        long jLongValue = j11 - (((l11 != null ? l11.longValue() : 0L) * ((long) getWidth())) / j12);
        long j13 = this.currentTime;
        Long l12 = this.timePerPixel;
        long jLongValue2 = j13 + (((l12 != null ? l12.longValue() : 0L) * ((long) getWidth())) / j12);
        float fU = u(z11);
        float fR = r(z11);
        Context context = getContext();
        j.g(context, "context");
        float f11 = f(2.0f, context);
        for (CVREvent cVREvent : list) {
            long endTime = cVREvent.getEndTime();
            long endTime2 = this.eventEndTime;
            if (endTime > endTime2) {
                endTime2 = cVREvent.getEndTime();
            }
            this.eventEndTime = endTime2;
            if (!S(cVREvent, jLongValue, jLongValue2)) {
                EventTriggerType eventTriggerType = cVREvent.getEventTriggerType();
                int i11 = eventTriggerType == null ? -1 : b.f13093a[eventTriggerType.ordinal()];
                if (i11 == -1) {
                    this.cvrEventPaint.setColor(this.recordingAvailableColor);
                } else if (i11 == 1 || i11 == 2) {
                    this.cvrEventPaint.setColor(this.activityDetectedColor);
                } else if (i11 == 3) {
                    this.cvrEventPaint.setColor(this.personDetectedColor);
                } else if (i11 == 4) {
                    this.cvrEventPaint.setColor(this.babyCryDetectedColor);
                } else if (i11 != 5) {
                    this.cvrEventPaint.setColor(this.activityDetectedColor);
                } else {
                    this.cvrEventPaint.setColor(this.doorbellPressDetectedColor);
                }
                this.eventRect.set(s(cVREvent, jLongValue), fU, t(cVREvent, jLongValue), fR);
                canvas.drawRoundRect(this.eventRect, f11, f11, this.cvrEventPaint);
            }
        }
    }

    private final void n(Canvas canvas, long j11, float f11, float f12) {
        String strW = w(new Date(j11));
        canvas.drawText(strW, f11 - (this.timelineTimeMarkerPaint.measureText(strW) / 2), f12, this.timelineTimeMarkerPaint);
        Context context = getContext();
        j.g(context, "context");
        o(canvas, j11, f11, f12 + f(5.0f, context));
    }

    private final void o(Canvas canvas, long j11, float f11, float f12) {
        if (D(j11)) {
            l(canvas, j11, f11, f12);
        } else {
            if (DateFormat.is24HourFormat(getContext())) {
                return;
            }
            String str = this.amPmSimpleDateFormat.format(new Date(j11));
            canvas.drawText(str, f11 - (this.timelineTimeMarkerPaint.measureText(str) / 2), f12 + this.timeMarkerDescriptionTopMargin, this.timelineTimeMarkerPaint);
        }
    }

    private final void p(Canvas canvas) {
        this.timePerPixel = Long.valueOf((long) (v(this.timelineScale) / this.markerPixelCount));
        long j11 = this.currentTime;
        long width = getWidth() / 2;
        Long l11 = this.timePerPixel;
        if (l11 == null) {
            return;
        }
        long jLongValue = j11 - (width * l11.longValue());
        long j12 = this.timePerMarker;
        long j13 = jLongValue % j12;
        float f11 = ((j12 - ((long) ((int) j13))) * this.markerPixelCount) / j12;
        int width2 = (int) ((getWidth() - f11) / this.markerPixelCount);
        long j14 = (jLongValue + this.timePerMarker) - j13;
        if (width2 < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            n(canvas, j14 + (((long) i11) * v(this.timelineScale)), f11 + (i11 * this.markerPixelCount), this.timeMarkerStartY);
            if (i11 == width2) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final void q(Canvas canvas) {
        float f11 = this.downArrowHeight;
        canvas.drawRect(0.0f, f11, getWidth(), f11 + this.timelineHeight, this.timelineBackgroundPaint);
    }

    private final float r(boolean isDrawingAllRecordedEvents) {
        return isDrawingAllRecordedEvents ? this.downArrowHeight + this.timelineHeight : (this.downArrowHeight + this.timelineHeight) - this.timeLineEventViewTopBottomPadding;
    }

    private final float s(CVREvent event, long timelineStartTime) {
        long startTime = event.getStartTime() - timelineStartTime;
        return startTime / (this.timePerPixel != null ? r3.longValue() : 1L);
    }

    private final void setIsScrolling(boolean z11) {
        this.isScrolling = z11;
        c cVar = this.timeChangeListener;
        if (cVar != null) {
            cVar.Vf(!z11 ? 1 : 0);
        }
    }

    private final void setTimelineScale(int i11) {
        this.timelineScale = i11;
        long jV = v(i11);
        this.timePerMarker = jV;
        this.timePerPixel = Long.valueOf((long) (jV / this.markerPixelCount));
        postInvalidate();
    }

    private final float t(CVREvent event, long timelineStartTime) {
        long endTime = event.getEndTime() - timelineStartTime;
        return endTime / (this.timePerPixel != null ? r3.longValue() : 1L);
    }

    private final float u(boolean isDrawingAllRecordedEvents) {
        return isDrawingAllRecordedEvents ? this.downArrowHeight : this.downArrowHeight + this.timeLineEventViewTopBottomPadding;
    }

    private final long v(int timelineScale) {
        if (timelineScale != 2) {
            return timelineScale != 3 ? timelineScale != 4 ? 3600000L : 60000L : PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
        }
        return 1200000L;
    }

    private final String w(Date time) {
        String str;
        int i11 = this.timelineScale;
        if (i11 == 2 || i11 == 3 || i11 == 4) {
            str = DateFormat.is24HourFormat(getContext()) ? this.twentyFourHourDateFormat.format(time) : this.twelveHourDateFormat.format(time);
            j.g(str, "{\n                if (Da…          }\n            }");
        } else {
            str = DateFormat.is24HourFormat(getContext()) ? this.hourViewTwentyFourHourTimeFormat.format(time) : this.hourViewTwelveHourTimeFormat.format(time);
            j.g(str, "{\n                if (Da…          }\n            }");
        }
        return str;
    }

    private final void y() {
        C();
        B();
        z();
        this.currentTime = System.currentTimeMillis();
    }

    private final void z() {
        this.loadingAnimator.setDuration(500L);
        this.loadingAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xb.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CVRTimelineView.A(this.f92679a, valueAnimator);
            }
        });
        this.loadingAnimator.setRepeatMode(2);
        this.loadingAnimator.setRepeatCount(-1);
    }

    public final void T(j0 cvrInformation) {
        j.h(cvrInformation, "cvrInformation");
        this.allRecordedEvents.clear();
        this.allRecordedEvents.addAll(cvrInformation.a());
        this.detectedEvents.clear();
        this.detectedEvents.addAll(cvrInformation.b());
        postInvalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (!this.scroller.computeScrollOffset()) {
            this.lastViewUpdateX = 0;
            return;
        }
        if (this.scroller.getCurrX() == this.scroller.getFinalX()) {
            P();
            return;
        }
        int currX = this.scroller.getCurrX();
        if (this.lastViewUpdateX == 0) {
            this.lastViewUpdateX = currX;
        }
        O(this.lastViewUpdateX - currX);
        this.lastViewUpdateX = currX;
    }

    public final boolean e() {
        return (this.isScrolling || this.isLoading || this.zoomingTimeline || !this.scrollable) ? false : true;
    }

    public final List<CVREvent> getAllRecordedEvents() {
        return this.allRecordedEvents;
    }

    public final c getTimeChangeListener() {
        return this.timeChangeListener;
    }

    public final xb.b getTimeSelectionListener() {
        return this.timeSelectionListener;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        super.onDraw(canvas);
        if (this.isLoading) {
            h(canvas);
            q(canvas);
            i(canvas);
            p(canvas);
            return;
        }
        h(canvas);
        q(canvas);
        k(canvas);
        i(canvas);
        p(canvas);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.containsKey("KEY_ALL_RECORDED_EVENTS")) {
            CVREvent[] events = (CVREvent[]) Utils.C(bundle.getString("KEY_ALL_RECORDED_EVENTS"), CVREvent[].class);
            List<CVREvent> list = this.allRecordedEvents;
            j.g(events, "events");
            w.y(list, events);
        }
        if (bundle.containsKey("KEY_DETECTED_EVENTS")) {
            CVREvent[] events2 = (CVREvent[]) Utils.C(bundle.getString("KEY_DETECTED_EVENTS"), CVREvent[].class);
            List<CVREvent> list2 = this.detectedEvents;
            j.g(events2, "events");
            w.y(list2, events2);
        }
        if (bundle.containsKey("KEY_CURRENT_SCALE")) {
            setTimelineScale(bundle.getInt("KEY_CURRENT_SCALE"));
        }
        if (bundle.containsKey("KEY_SUPER_SAVED_STATE")) {
            super.onRestoreInstanceState(bundle.getParcelable("KEY_SUPER_SAVED_STATE"));
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY_SUPER_SAVED_STATE", parcelableOnSaveInstanceState);
        String strA0 = Utils.A0(this.allRecordedEvents);
        String strA02 = Utils.A0(this.detectedEvents);
        bundle.putString("KEY_ALL_RECORDED_EVENTS", strA0);
        bundle.putString("KEY_DETECTED_EVENTS", strA02);
        bundle.putInt("KEY_CURRENT_SCALE", this.timelineScale);
        return bundle;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event == null) {
            return super.onTouchEvent(event);
        }
        int action = event.getAction();
        float x11 = event.getX();
        this.velocityTracker.addMovement(event);
        int i11 = action & 255;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    J(event);
                } else if (i11 != 3) {
                    if (i11 == 5) {
                        K(event);
                    } else if (i11 == 6) {
                        L(event);
                    }
                }
            }
            M();
            return false;
        }
        I(x11);
        this.lastX = (int) x11;
        return true;
    }

    public final void setCurrentTime(long j11) {
        if (this.isScrolling) {
            return;
        }
        U(j11);
        invalidate();
    }

    public final void setCurrentTimezone(TimeZone timeZone) {
        if (timeZone != null) {
            this.twentyFourHourDateFormat.setTimeZone(timeZone);
            this.twelveHourDateFormat.setTimeZone(timeZone);
            this.hourViewTwentyFourHourTimeFormat.setTimeZone(timeZone);
            this.hourViewTwelveHourTimeFormat.setTimeZone(timeZone);
            this.amPmSimpleDateFormat.setTimeZone(timeZone);
        }
    }

    public final void setLoading(boolean z11) {
        this.isLoading = z11;
        if (z11) {
            if (this.loadingAnimator.isRunning()) {
                return;
            }
            this.loadingAnimator.start();
        } else {
            this.loadingAnimator.cancel();
            clearAnimation();
            this.timelineBackgroundPaint.setColor(this.timelineBackgroundColor);
            invalidate();
        }
    }

    public final void setTimeChangeListener(c cVar) {
        this.timeChangeListener = cVar;
    }

    public final void setTimeSelectionListener(xb.b bVar) {
        this.timeSelectionListener = bVar;
    }

    public final boolean x() {
        return !this.allRecordedEvents.isEmpty();
    }

    private static /* synthetic */ void getTimelineScale$annotations() {
    }

    public CVRTimelineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.timelineWholeViewBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_background_color_primary);
        this.timelineBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_background_color_secondary);
        this.timelineTimeMarkerColor = ContextCompat.getColor(getContext(), f.timeline_time_marker_color);
        this.recordingAvailableColor = ContextCompat.getColor(getContext(), f.timeline_recording_available_color);
        this.activityDetectedColor = ContextCompat.getColor(getContext(), f.timeline_activity_detected_area_color);
        this.personDetectedColor = ContextCompat.getColor(getContext(), f.timeline_person_detected_area_color);
        this.babyCryDetectedColor = ContextCompat.getColor(getContext(), f.timeline_baby_cry_detected_area_color);
        this.doorbellPressDetectedColor = ContextCompat.getColor(getContext(), f.timeline_doorbell_press_detected_area_color);
        this.timelineCenterDashedLineColor = ContextCompat.getColor(getContext(), f.timeline_center_dashed_line_color);
        this.timelineLoadingBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_loading_background_color);
        this.scroller = new Scroller(getContext());
        this.minFlingVelocity = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.velocityTracker = VelocityTracker.obtain();
        this.timelineScale = 2;
        this.scrollable = true;
        this.timePerMarker = 1200000L;
        Context context2 = getContext();
        j.g(context2, "context");
        this.markerPixelCount = f(60.0f, context2);
        this.backgroundPaint = new Paint();
        this.timelineBackgroundPaint = new Paint();
        this.timelineTimeMarkerPaint = new Paint();
        this.timelineTimeMarkerLinePaint = new Paint();
        this.cvrEventPaint = new Paint();
        this.eventRect = new RectF();
        Context context3 = getContext();
        j.g(context3, "context");
        float f11 = f(60.0f, context3);
        this.oneMinuteScaleZoomDistance = f11;
        Context context4 = getContext();
        j.g(context4, "context");
        float f12 = f(15.0f, context4);
        this.zoomDistanceInterval = f12;
        float f13 = f11 - f12;
        this.fiveMinutesScaleZoomDistance = f13;
        float f14 = f13 - f12;
        this.twentyMinutesScaleZoomDistance = f14;
        this.oneHourScaleZoomDistance = f14 - f12;
        this.downArrowHeight = getResources().getDimension(g.cvr_down_arrow_height);
        this.timelineHeight = getResources().getDimension(g.cvr_timeline_height);
        this.arrowTopMargin = getResources().getDimension(g.cvr_arrow_top_margin);
        Context context5 = getContext();
        j.g(context5, "context");
        this.currentMarkerWidth = f(1.0f, context5);
        this.timeMarkerStartY = getResources().getDimension(g.cvr_time_marker_start_y);
        Context context6 = getContext();
        j.g(context6, "context");
        this.timeMarkerDescriptionTopMargin = f(10.0f, context6);
        this.timeLineEventViewTopBottomPadding = getResources().getDimension(g.cvr_timeline_event_view_top_bottom_padding);
        this.centerMakerLineTopBottomMargin = getResources().getDimension(g.cvr_center_marker_line_top_bottom_margin);
        this.arrowDrawable = ContextCompat.getDrawable(getContext(), h.ic_timeline_downward_arrow);
        this.sunIconDrawable = ContextCompat.getDrawable(getContext(), h.ic_cvr_sun);
        this.moonIconDrawable = ContextCompat.getDrawable(getContext(), h.ic_cvr_moon);
        Locale locale = ConfigurationCompat.getLocales(getResources().getConfiguration()).get(0);
        this.locale = locale;
        this.twentyFourHourDateFormat = new SimpleDateFormat("HH:mm", locale);
        this.twelveHourDateFormat = new SimpleDateFormat("hh:mm", locale);
        this.hourViewTwentyFourHourTimeFormat = new SimpleDateFormat("HH", locale);
        this.hourViewTwelveHourTimeFormat = new SimpleDateFormat("hh", locale);
        this.amPmSimpleDateFormat = new SimpleDateFormat("a", locale);
        this.midnightTimeString = "00:00";
        this.noonTimeString = "12:00";
        this.loadingAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.allRecordedEvents = new ArrayList();
        this.detectedEvents = new ArrayList();
        this.pointerUpRunnable = new Runnable() { // from class: xb.d
            @Override // java.lang.Runnable
            public final void run() {
                CVRTimelineView.R(this.f92677a);
            }
        };
        this.onScrollEndRunnable = new Runnable() { // from class: xb.e
            @Override // java.lang.Runnable
            public final void run() {
                CVRTimelineView.N(this.f92678a);
            }
        };
        y();
    }

    public CVRTimelineView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.timelineWholeViewBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_background_color_primary);
        this.timelineBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_background_color_secondary);
        this.timelineTimeMarkerColor = ContextCompat.getColor(getContext(), f.timeline_time_marker_color);
        this.recordingAvailableColor = ContextCompat.getColor(getContext(), f.timeline_recording_available_color);
        this.activityDetectedColor = ContextCompat.getColor(getContext(), f.timeline_activity_detected_area_color);
        this.personDetectedColor = ContextCompat.getColor(getContext(), f.timeline_person_detected_area_color);
        this.babyCryDetectedColor = ContextCompat.getColor(getContext(), f.timeline_baby_cry_detected_area_color);
        this.doorbellPressDetectedColor = ContextCompat.getColor(getContext(), f.timeline_doorbell_press_detected_area_color);
        this.timelineCenterDashedLineColor = ContextCompat.getColor(getContext(), f.timeline_center_dashed_line_color);
        this.timelineLoadingBackgroundColor = ContextCompat.getColor(getContext(), f.timeline_loading_background_color);
        this.scroller = new Scroller(getContext());
        this.minFlingVelocity = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.velocityTracker = VelocityTracker.obtain();
        this.timelineScale = 2;
        this.scrollable = true;
        this.timePerMarker = 1200000L;
        Context context2 = getContext();
        j.g(context2, "context");
        this.markerPixelCount = f(60.0f, context2);
        this.backgroundPaint = new Paint();
        this.timelineBackgroundPaint = new Paint();
        this.timelineTimeMarkerPaint = new Paint();
        this.timelineTimeMarkerLinePaint = new Paint();
        this.cvrEventPaint = new Paint();
        this.eventRect = new RectF();
        Context context3 = getContext();
        j.g(context3, "context");
        float f11 = f(60.0f, context3);
        this.oneMinuteScaleZoomDistance = f11;
        Context context4 = getContext();
        j.g(context4, "context");
        float f12 = f(15.0f, context4);
        this.zoomDistanceInterval = f12;
        float f13 = f11 - f12;
        this.fiveMinutesScaleZoomDistance = f13;
        float f14 = f13 - f12;
        this.twentyMinutesScaleZoomDistance = f14;
        this.oneHourScaleZoomDistance = f14 - f12;
        this.downArrowHeight = getResources().getDimension(g.cvr_down_arrow_height);
        this.timelineHeight = getResources().getDimension(g.cvr_timeline_height);
        this.arrowTopMargin = getResources().getDimension(g.cvr_arrow_top_margin);
        Context context5 = getContext();
        j.g(context5, "context");
        this.currentMarkerWidth = f(1.0f, context5);
        this.timeMarkerStartY = getResources().getDimension(g.cvr_time_marker_start_y);
        Context context6 = getContext();
        j.g(context6, "context");
        this.timeMarkerDescriptionTopMargin = f(10.0f, context6);
        this.timeLineEventViewTopBottomPadding = getResources().getDimension(g.cvr_timeline_event_view_top_bottom_padding);
        this.centerMakerLineTopBottomMargin = getResources().getDimension(g.cvr_center_marker_line_top_bottom_margin);
        this.arrowDrawable = ContextCompat.getDrawable(getContext(), h.ic_timeline_downward_arrow);
        this.sunIconDrawable = ContextCompat.getDrawable(getContext(), h.ic_cvr_sun);
        this.moonIconDrawable = ContextCompat.getDrawable(getContext(), h.ic_cvr_moon);
        Locale locale = ConfigurationCompat.getLocales(getResources().getConfiguration()).get(0);
        this.locale = locale;
        this.twentyFourHourDateFormat = new SimpleDateFormat("HH:mm", locale);
        this.twelveHourDateFormat = new SimpleDateFormat("hh:mm", locale);
        this.hourViewTwentyFourHourTimeFormat = new SimpleDateFormat("HH", locale);
        this.hourViewTwelveHourTimeFormat = new SimpleDateFormat("hh", locale);
        this.amPmSimpleDateFormat = new SimpleDateFormat("a", locale);
        this.midnightTimeString = "00:00";
        this.noonTimeString = "12:00";
        this.loadingAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.allRecordedEvents = new ArrayList();
        this.detectedEvents = new ArrayList();
        this.pointerUpRunnable = new Runnable() { // from class: xb.d
            @Override // java.lang.Runnable
            public final void run() {
                CVRTimelineView.R(this.f92677a);
            }
        };
        this.onScrollEndRunnable = new Runnable() { // from class: xb.e
            @Override // java.lang.Runnable
            public final void run() {
                CVRTimelineView.N(this.f92678a);
            }
        };
        y();
    }
}
