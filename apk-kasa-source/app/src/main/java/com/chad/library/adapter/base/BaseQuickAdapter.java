package com.chad.library.adapter.base;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.diff.BrvahAsyncDiffer;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import x0.c;

/* JADX INFO: compiled from: BaseQuickAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u0000 9*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004:\u0003¿\u0001fB'\b\u0007\u0012\b\b\u0001\u0010<\u001a\u00020\u001b\u0012\u0010\b\u0002\u0010P\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$¢\u0006\u0006\b½\u0001\u0010¾\u0001J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u001a\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J%\u0010\f\u001a\u0004\u0018\u00018\u00012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H$¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00028\u00012\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u001bH\u0016J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001bH\u0016J\u001f\u0010\"\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00012\u0006\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00012\u0006\u0010 \u001a\u00020\u001b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150$H\u0016¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001bH\u0016J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b)\u0010*J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0016J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0016J\u0010\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020\u001bH\u0014J\u0019\u00102\u001a\u00028\u00002\b\b\u0001\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b4\u00103J\u001f\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00028\u00012\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b6\u0010#J\u0018\u00107\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001bH\u0014J\u001f\u00108\u001a\u00020\u00052\u0006\u00105\u001a\u00028\u00012\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b8\u0010#J\b\u00109\u001a\u00020\u001bH\u0014J\u0010\u0010:\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001bH\u0014J\u001f\u0010;\u001a\u00028\u00012\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b;\u0010\u001eJ!\u0010=\u001a\u00028\u00012\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010<\u001a\u00020\u001bH\u0014¢\u0006\u0004\b=\u0010\u001eJ\u0017\u0010>\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J\u001a\u0010B\u001a\u0004\u0018\u00010\n2\u0006\u0010 \u001a\u00020\u001b2\b\b\u0001\u0010A\u001a\u00020\u001bJ\u0006\u0010C\u001a\u000200J$\u0010F\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010D\u001a\u00020\u001b2\b\b\u0002\u0010E\u001a\u00020\u001bH\u0007J$\u0010G\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010D\u001a\u00020\u001b2\b\b\u0002\u0010E\u001a\u00020\u001bH\u0007J\u0006\u0010H\u001a\u000200J\u0006\u0010\u0001\u001a\u000200J\u0018\u0010K\u001a\u00020\u00052\u0006\u0010J\u001a\u00020I2\u0006\u0010D\u001a\u00020\u001bH\u0014J\u0018\u0010M\u001a\u00020\u00052\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$H\u0016J\u0018\u0010O\u001a\u00020\u00052\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010NH\u0016J!\u0010Q\u001a\u00020\u00052\b\b\u0001\u0010D\u001a\u00020\u001b2\u0006\u0010P\u001a\u00028\u0000H\u0016¢\u0006\u0004\bQ\u0010RJ\u0014\u0010U\u001a\u00020\u00052\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000SJ\u0014\u0010X\u001a\u00020\u00052\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000VJ$\u0010[\u001a\u00020\u00052\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010YH\u0017J\u0010\u0010^\u001a\u00020\u00052\b\u0010]\u001a\u0004\u0018\u00010\\J\b\u0010_\u001a\u0004\u0018\u00010\\J\b\u0010a\u001a\u0004\u0018\u00010`J\b\u0010c\u001a\u0004\u0018\u00010bJ\b\u0010e\u001a\u0004\u0018\u00010dR\u0014\u0010<\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010\tR6\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000$2\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000$8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\b\b\u0010j\"\u0004\bk\u0010lR\"\u0010r\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010\"\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010v\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010\"\u001a\u0004\bt\u0010o\"\u0004\bu\u0010qR\"\u0010x\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010\"\u001a\u0004\bx\u0010o\"\u0004\by\u0010qR\"\u0010}\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010\"\u001a\u0004\b{\u0010o\"\u0004\b|\u0010qR$\u0010\u0081\u0001\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010\"\u001a\u0004\b\u007f\u0010o\"\u0005\b\u0080\u0001\u0010qR&\u0010\u0085\u0001\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010\"\u001a\u0005\b\u0083\u0001\u0010o\"\u0005\b\u0084\u0001\u0010qR&\u0010\u0087\u0001\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010\"\u001a\u0005\b\u0087\u0001\u0010o\"\u0005\b\u0088\u0001\u0010qR7\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u0010\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R!\u0010\u0093\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010\u0092\u0001R\u0019\u0010\u0096\u0001\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b6\u0010\u0095\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R\u0019\u0010\u009b\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0006\u0010\u009a\u0001R\u0017\u0010\u009c\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\tR\u001a\u0010\u009e\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b>\u0010\u009d\u0001R,\u0010¢\u0001\u001a\u0004\u0018\u00010+2\b\u0010g\u001a\u0004\u0018\u00010+8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b=\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\u001e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001d\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0£\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010¥\u0001R,\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R\u0013\u0010,\u001a\u00020+8F¢\u0006\b\u001a\u0006\b¯\u0001\u0010¡\u0001R\u0015\u0010²\u0001\u001a\u00030°\u00018F¢\u0006\b\u001a\u0006\b¤\u0001\u0010±\u0001R\u0014\u0010µ\u0001\u001a\u00020\u001b8F¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001R\u0014\u0010·\u0001\u001a\u00020\u001b8F¢\u0006\b\u001a\u0006\b¶\u0001\u0010´\u0001R\u0014\u0010¹\u0001\u001a\u00020\u001b8F¢\u0006\b\u001a\u0006\b¸\u0001\u0010´\u0001R\u0017\u0010¼\u0001\u001a\u0005\u0018\u00010\u0094\u00018F¢\u0006\b\u001a\u0006\bº\u0001\u0010»\u0001¨\u0006À\u0001"}, d2 = {"Lcom/chad/library/adapter/base/BaseQuickAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lpf0/j;", "s", "Ljava/lang/Class;", "z", "I", "Landroid/view/View;", "view", "v", "(Ljava/lang/Class;Landroid/view/View;)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "o", "item", "t", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;)V", "", "", "payloads", "u", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "c0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "getItemCount", "position", "getItemViewType", "Z", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "", "a0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;ILjava/util/List;)V", "", "getItemId", "e0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "onDetachedFromRecyclerView", "type", "", ExifInterface.LONGITUDE_WEST, "getItem", "(I)Ljava/lang/Object;", "J", "viewHolder", "q", "q0", "d0", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "b0", "layoutResId", "x", "w", "(Landroid/view/View;)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "n0", "viewId", "R", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, FirebaseAnalytics.Param.INDEX, "orientation", "p", "l0", "U", "Landroid/animation/Animator;", "anim", "s0", "list", "p0", "", "o0", "data", "f0", "(ILjava/lang/Object;)V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "diffCallback", "h0", "Lx0/c;", "config", "i0", "Ljava/lang/Runnable;", "commitCallback", "j0", "La1/d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "r0", "O", "La1/e;", "P", "La1/b;", "L", "La1/c;", "M", "a", "<set-?>", "b", "Ljava/util/List;", "()Ljava/util/List;", "g0", "(Ljava/util/List;)V", "c", "getHeaderWithEmptyEnable", "()Z", "setHeaderWithEmptyEnable", "(Z)V", "headerWithEmptyEnable", "d", "getFooterWithEmptyEnable", "setFooterWithEmptyEnable", "footerWithEmptyEnable", "e", "isUseEmpty", "setUseEmpty", "f", "H", "setHeaderViewAsFlow", "headerViewAsFlow", "g", ExifInterface.LONGITUDE_EAST, "setFooterViewAsFlow", "footerViewAsFlow", "i", "getAnimationEnable", "setAnimationEnable", "animationEnable", "k", "isAnimationFirstOnly", "setAnimationFirstOnly", "Lv0/b;", "value", "Lv0/b;", "getAdapterAnimation", "()Lv0/b;", "setAdapterAnimation", "(Lv0/b;)V", "adapterAnimation", "Lcom/chad/library/adapter/base/diff/BrvahAsyncDiffer;", "Lcom/chad/library/adapter/base/diff/BrvahAsyncDiffer;", "mDiffHelper", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "mHeaderLayout", "r", "mFooterLayout", "Landroid/widget/FrameLayout;", "Landroid/widget/FrameLayout;", "mEmptyLayout", "mLastPosition", "La1/d;", "mOnItemClickListener", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerViewOrNull", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerViewOrNull", "Ljava/util/LinkedHashSet;", "y", "Ljava/util/LinkedHashSet;", "childClickViewIds", "childLongClickViewIds", "Lb1/b;", "mLoadMoreModule", "Lb1/b;", "K", "()Lb1/b;", "setMLoadMoreModule$com_github_CymChad_brvah", "(Lb1/b;)V", "Q", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "G", "()I", "headerLayoutCount", "F", "footerViewPosition", "D", "footerLayoutCount", "C", "()Landroid/widget/LinearLayout;", "footerLayout", "<init>", "(ILjava/util/List;)V", "AnimationType", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> extends RecyclerView.Adapter<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int layoutResId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<T> data;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean headerWithEmptyEnable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean footerWithEmptyEnable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isUseEmpty;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean headerViewAsFlow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean footerViewAsFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean animationEnable;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isAnimationFirstOnly;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private v0.b adapterAnimation;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private BrvahAsyncDiffer<T> mDiffHelper;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private LinearLayout mHeaderLayout;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private LinearLayout mFooterLayout;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private FrameLayout mEmptyLayout;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int mLastPosition;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private a1.d mOnItemClickListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private RecyclerView recyclerViewOrNull;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LinkedHashSet<Integer> childClickViewIds;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final LinkedHashSet<Integer> childLongClickViewIds;

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/chad/library/adapter/base/BaseQuickAdapter$AnimationType;", "", "(Ljava/lang/String;I)V", "AlphaIn", "ScaleIn", "SlideInBottom", "SlideInLeft", "SlideInRight", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum AnimationType {
        AlphaIn,
        ScaleIn,
        SlideInBottom,
        SlideInLeft,
        SlideInRight
    }

    public /* synthetic */ BaseQuickAdapter(int i11, List list, int i12, kotlin.jvm.internal.f fVar) {
        this(i11, (i12 & 2) != 0 ? null : list);
    }

    private final Class<?> I(Class<?> z11) {
        try {
            Type genericSuperclass = z11.getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                return null;
            }
            Type[] types = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            j.g(types, "types");
            int length = types.length;
            int i11 = 0;
            while (i11 < length) {
                Type type = types[i11];
                i11++;
                if (type instanceof Class) {
                    if (BaseViewHolder.class.isAssignableFrom((Class) type)) {
                        return (Class) type;
                    }
                } else if (type instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) type).getRawType();
                    if ((rawType instanceof Class) && BaseViewHolder.class.isAssignableFrom((Class) rawType)) {
                        return (Class) rawType;
                    }
                } else {
                    continue;
                }
            }
            return null;
        } catch (TypeNotPresentException e11) {
            e11.printStackTrace();
            return null;
        } catch (GenericSignatureFormatError e12) {
            e12.printStackTrace();
            return null;
        } catch (MalformedParameterizedTypeException e13) {
            e13.printStackTrace();
            return null;
        }
    }

    public static /* synthetic */ void k0(BaseQuickAdapter baseQuickAdapter, List list, Runnable runnable, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDiffNewData");
        }
        if ((i11 & 2) != 0) {
            runnable = null;
        }
        baseQuickAdapter.j0(list, runnable);
    }

    public static /* synthetic */ int m0(BaseQuickAdapter baseQuickAdapter, View view, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFooterView");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = 1;
        }
        return baseQuickAdapter.l0(view, i11, i12);
    }

    public static final /* synthetic */ a1.a n(BaseQuickAdapter baseQuickAdapter) {
        baseQuickAdapter.getClass();
        return null;
    }

    private final void o(RecyclerView.ViewHolder viewHolder) {
        if (this.animationEnable) {
            if (!this.isAnimationFirstOnly || viewHolder.getLayoutPosition() > this.mLastPosition) {
                v0.b aVar = this.adapterAnimation;
                if (aVar == null) {
                    aVar = new v0.a(0.0f, 1, null);
                }
                View view = viewHolder.itemView;
                j.g(view, "holder.itemView");
                for (Animator animator : aVar.a(view)) {
                    s0(animator, viewHolder.getLayoutPosition());
                }
                this.mLastPosition = viewHolder.getLayoutPosition();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(BaseViewHolder viewHolder, BaseQuickAdapter this$0, View v11) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        int iG = bindingAdapterPosition - this$0.G();
        j.g(v11, "v");
        this$0.q0(v11, iG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void s() {
        if (this instanceof b1.e) {
            ((b1.e) this).a(this);
        }
        if (this instanceof b1.f) {
            ((b1.f) this).a(this);
        }
        if (this instanceof b1.d) {
            ((b1.d) this).a(this);
        }
    }

    private final VH v(Class<?> z11, View view) {
        try {
            if (!z11.isMemberClass() || Modifier.isStatic(z11.getModifiers())) {
                Constructor<?> declaredConstructor = z11.getDeclaredConstructor(View.class);
                j.g(declaredConstructor, "z.getDeclaredConstructor(View::class.java)");
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(view);
                if (objNewInstance != null) {
                    return (VH) objNewInstance;
                }
                throw new NullPointerException("null cannot be cast to non-null type VH of com.chad.library.adapter.base.BaseQuickAdapter");
            }
            Constructor<?> declaredConstructor2 = z11.getDeclaredConstructor(getClass(), View.class);
            j.g(declaredConstructor2, "z.getDeclaredConstructor…aClass, View::class.java)");
            declaredConstructor2.setAccessible(true);
            Object objNewInstance2 = declaredConstructor2.newInstance(this, view);
            if (objNewInstance2 != null) {
                return (VH) objNewInstance2;
            }
            throw new NullPointerException("null cannot be cast to non-null type VH of com.chad.library.adapter.base.BaseQuickAdapter");
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return null;
        } catch (InstantiationException e12) {
            e12.printStackTrace();
            return null;
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
            return null;
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    protected int A() {
        return this.data.size();
    }

    protected int B(int position) {
        return super.getItemViewType(position);
    }

    public final LinearLayout C() {
        LinearLayout linearLayout = this.mFooterLayout;
        if (linearLayout != null) {
            if (linearLayout != null) {
                return linearLayout;
            }
            j.y("mFooterLayout");
        }
        return null;
    }

    public final int D() {
        return U() ? 1 : 0;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getFooterViewAsFlow() {
        return this.footerViewAsFlow;
    }

    public final int F() {
        if (!T()) {
            return G() + this.data.size();
        }
        int i11 = (this.headerWithEmptyEnable && V()) ? 2 : 1;
        if (this.footerWithEmptyEnable) {
            return i11;
        }
        return -1;
    }

    public final int G() {
        return V() ? 1 : 0;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getHeaderViewAsFlow() {
        return this.headerViewAsFlow;
    }

    public T J(@IntRange(from = 0) int position) {
        return (T) CollectionsKt___CollectionsKt.O(this.data, position);
    }

    public final b1.b K() {
        return null;
    }

    public final a1.b L() {
        return null;
    }

    public final a1.c M() {
        return null;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final a1.d getMOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    public final a1.e P() {
        return null;
    }

    public final RecyclerView Q() {
        RecyclerView recyclerView = this.recyclerViewOrNull;
        if (recyclerView == null) {
            throw new IllegalStateException("Please get it after onAttachedToRecyclerView()".toString());
        }
        j.e(recyclerView);
        return recyclerView;
    }

    public final View R(int position, @IdRes int viewId) {
        BaseViewHolder baseViewHolder;
        RecyclerView recyclerView = this.recyclerViewOrNull;
        if (recyclerView == null || (baseViewHolder = (BaseViewHolder) recyclerView.findViewHolderForLayoutPosition(position)) == null) {
            return null;
        }
        return baseViewHolder.getViewOrNull(viewId);
    }

    public final boolean T() {
        FrameLayout frameLayout = this.mEmptyLayout;
        if (frameLayout != null) {
            if (frameLayout == null) {
                j.y("mEmptyLayout");
                frameLayout = null;
            }
            if (frameLayout.getChildCount() != 0 && this.isUseEmpty) {
                return this.data.isEmpty();
            }
            return false;
        }
        return false;
    }

    public final boolean U() {
        LinearLayout linearLayout = this.mFooterLayout;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout == null) {
            j.y("mFooterLayout");
            linearLayout = null;
        }
        return linearLayout.getChildCount() > 0;
    }

    public final boolean V() {
        LinearLayout linearLayout = this.mHeaderLayout;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout == null) {
            j.y("mHeaderLayout");
            linearLayout = null;
        }
        return linearLayout.getChildCount() > 0;
    }

    protected boolean W(int type) {
        return type == 268436821 || type == 268435729 || type == 268436275 || type == 268436002;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(VH holder, int position) {
        j.h(holder, "holder");
        switch (holder.getItemViewType()) {
            case 268435729:
            case 268436002:
            case 268436275:
            case 268436821:
                break;
            default:
                t(holder, getItem(position - G()));
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(VH holder, int position, List<Object> payloads) {
        j.h(holder, "holder");
        j.h(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
        }
        switch (holder.getItemViewType()) {
            case 268435729:
            case 268436002:
            case 268436275:
            case 268436821:
                break;
            default:
                u(holder, getItem(position - G()), payloads);
                break;
        }
    }

    protected VH b0(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        return (VH) x(parent, this.layoutResId);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public VH onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View view = null;
        switch (viewType) {
            case 268435729:
                LinearLayout linearLayout = this.mHeaderLayout;
                if (linearLayout == null) {
                    j.y("mHeaderLayout");
                    linearLayout = null;
                }
                ViewParent parent2 = linearLayout.getParent();
                if (parent2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    LinearLayout linearLayout2 = this.mHeaderLayout;
                    if (linearLayout2 == null) {
                        j.y("mHeaderLayout");
                        linearLayout2 = null;
                    }
                    viewGroup.removeView(linearLayout2);
                }
                LinearLayout linearLayout3 = this.mHeaderLayout;
                if (linearLayout3 == null) {
                    j.y("mHeaderLayout");
                } else {
                    view = linearLayout3;
                }
                return (VH) w(view);
            case 268436002:
                j.e(null);
                throw null;
            case 268436275:
                LinearLayout linearLayout4 = this.mFooterLayout;
                if (linearLayout4 == null) {
                    j.y("mFooterLayout");
                    linearLayout4 = null;
                }
                ViewParent parent3 = linearLayout4.getParent();
                if (parent3 instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) parent3;
                    LinearLayout linearLayout5 = this.mFooterLayout;
                    if (linearLayout5 == null) {
                        j.y("mFooterLayout");
                        linearLayout5 = null;
                    }
                    viewGroup2.removeView(linearLayout5);
                }
                LinearLayout linearLayout6 = this.mFooterLayout;
                if (linearLayout6 == null) {
                    j.y("mFooterLayout");
                } else {
                    view = linearLayout6;
                }
                return (VH) w(view);
            case 268436821:
                FrameLayout frameLayout = this.mEmptyLayout;
                if (frameLayout == null) {
                    j.y("mEmptyLayout");
                    frameLayout = null;
                }
                ViewParent parent4 = frameLayout.getParent();
                if (parent4 instanceof ViewGroup) {
                    ViewGroup viewGroup3 = (ViewGroup) parent4;
                    FrameLayout frameLayout2 = this.mEmptyLayout;
                    if (frameLayout2 == null) {
                        j.y("mEmptyLayout");
                        frameLayout2 = null;
                    }
                    viewGroup3.removeView(frameLayout2);
                }
                FrameLayout frameLayout3 = this.mEmptyLayout;
                if (frameLayout3 == null) {
                    j.y("mEmptyLayout");
                } else {
                    view = frameLayout3;
                }
                return (VH) w(view);
            default:
                VH vh2 = (VH) b0(parent, viewType);
                q(vh2, viewType);
                d0(vh2, viewType);
                return vh2;
        }
    }

    protected void d0(VH viewHolder, int viewType) {
        j.h(viewHolder, "viewHolder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(VH holder) {
        j.h(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (W(holder.getItemViewType())) {
            n0(holder);
        } else {
            o(holder);
        }
    }

    public void f0(@IntRange(from = 0) int index, T data) {
        if (index >= this.data.size()) {
            return;
        }
        this.data.set(index, data);
        notifyItemChanged(index + G());
    }

    public final void g0(List<T> list) {
        j.h(list, "<set-?>");
        this.data = list;
    }

    public T getItem(@IntRange(from = 0) int position) {
        return this.data.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!T()) {
            return G() + A() + D() + 0;
        }
        int i11 = (this.headerWithEmptyEnable && V()) ? 2 : 1;
        return (this.footerWithEmptyEnable && U()) ? i11 + 1 : i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (T()) {
            boolean z11 = this.headerWithEmptyEnable && V();
            if (position != 0) {
                return position != 1 ? 268436275 : 268436275;
            }
            if (z11) {
                return 268435729;
            }
            return 268436821;
        }
        boolean zV = V();
        if (zV && position == 0) {
            return 268435729;
        }
        if (zV) {
            position--;
        }
        int size = this.data.size();
        return position < size ? B(position) : position - size < U() ? 268436275 : 268436002;
    }

    public final void h0(DiffUtil.ItemCallback<T> diffCallback) {
        j.h(diffCallback, "diffCallback");
        i0(new c.a(diffCallback).a());
    }

    public final void i0(x0.c<T> config) {
        j.h(config, "config");
        this.mDiffHelper = new BrvahAsyncDiffer<>(this, config);
    }

    public void j0(List<T> list, Runnable runnable) {
        if (T()) {
            p0(list);
            if (runnable == null) {
                return;
            }
            runnable.run();
            return;
        }
        BrvahAsyncDiffer<T> brvahAsyncDiffer = this.mDiffHelper;
        if (brvahAsyncDiffer == null) {
            return;
        }
        brvahAsyncDiffer.f(list, runnable);
    }

    public final int l0(View view, int index, int orientation) {
        j.h(view, "view");
        LinearLayout linearLayout = this.mFooterLayout;
        if (linearLayout != null) {
            LinearLayout linearLayout2 = null;
            if (linearLayout == null) {
                j.y("mFooterLayout");
                linearLayout = null;
            }
            if (linearLayout.getChildCount() > index) {
                LinearLayout linearLayout3 = this.mFooterLayout;
                if (linearLayout3 == null) {
                    j.y("mFooterLayout");
                    linearLayout3 = null;
                }
                linearLayout3.removeViewAt(index);
                LinearLayout linearLayout4 = this.mFooterLayout;
                if (linearLayout4 == null) {
                    j.y("mFooterLayout");
                } else {
                    linearLayout2 = linearLayout4;
                }
                linearLayout2.addView(view, index);
                return index;
            }
        }
        return p(view, index, orientation);
    }

    protected void n0(RecyclerView.ViewHolder holder) {
        j.h(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    public void o0(Collection<? extends T> collection) {
        List<T> list = this.data;
        if (collection != list) {
            list.clear();
            if (!(collection == null || collection.isEmpty())) {
                this.data.addAll(collection);
            }
        } else {
            if (collection == null || collection.isEmpty()) {
                this.data.clear();
            } else {
                ArrayList arrayList = new ArrayList(collection);
                this.data.clear();
                this.data.addAll(arrayList);
            }
        }
        this.mLastPosition = -1;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        j.h(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerViewOrNull = recyclerView;
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this) { // from class: com.chad.library.adapter.base.BaseQuickAdapter.onAttachedToRecyclerView.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ BaseQuickAdapter<T, VH> f3539a;

                {
                    this.f3539a = this;
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int position) {
                    int itemViewType = this.f3539a.getItemViewType(position);
                    if (itemViewType == 268435729 && this.f3539a.getHeaderViewAsFlow()) {
                        return 1;
                    }
                    if (itemViewType == 268436275 && this.f3539a.getFooterViewAsFlow()) {
                        return 1;
                    }
                    BaseQuickAdapter.n(this.f3539a);
                    return this.f3539a.W(itemViewType) ? ((GridLayoutManager) layoutManager).getSpanCount() : spanSizeLookup.getSpanSize(position);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        j.h(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.recyclerViewOrNull = null;
    }

    public final int p(View view, int index, int orientation) {
        int iF;
        j.h(view, "view");
        LinearLayout linearLayout = null;
        if (this.mFooterLayout == null) {
            LinearLayout linearLayout2 = new LinearLayout(view.getContext());
            this.mFooterLayout = linearLayout2;
            linearLayout2.setOrientation(orientation);
            LinearLayout linearLayout3 = this.mFooterLayout;
            if (linearLayout3 == null) {
                j.y("mFooterLayout");
                linearLayout3 = null;
            }
            linearLayout3.setLayoutParams(orientation == 1 ? new RecyclerView.LayoutParams(-1, -2) : new RecyclerView.LayoutParams(-2, -1));
        }
        LinearLayout linearLayout4 = this.mFooterLayout;
        if (linearLayout4 == null) {
            j.y("mFooterLayout");
            linearLayout4 = null;
        }
        int childCount = linearLayout4.getChildCount();
        if (index < 0 || index > childCount) {
            index = childCount;
        }
        LinearLayout linearLayout5 = this.mFooterLayout;
        if (linearLayout5 == null) {
            j.y("mFooterLayout");
            linearLayout5 = null;
        }
        linearLayout5.addView(view, index);
        LinearLayout linearLayout6 = this.mFooterLayout;
        if (linearLayout6 == null) {
            j.y("mFooterLayout");
        } else {
            linearLayout = linearLayout6;
        }
        if (linearLayout.getChildCount() == 1 && (iF = F()) != -1) {
            notifyItemInserted(iF);
        }
        return index;
    }

    public void p0(List<T> list) {
        if (list == this.data) {
            return;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        this.data = list;
        this.mLastPosition = -1;
        notifyDataSetChanged();
    }

    protected void q(final VH viewHolder, int viewType) {
        j.h(viewHolder, "viewHolder");
        if (this.mOnItemClickListener == null) {
            return;
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseQuickAdapter.r(viewHolder, this, view);
            }
        });
    }

    protected void q0(View v11, int i11) {
        j.h(v11, "v");
        a1.d dVar = this.mOnItemClickListener;
        if (dVar == null) {
            return;
        }
        dVar.a(this, v11, i11);
    }

    public final void r0(a1.d dVar) {
        this.mOnItemClickListener = dVar;
    }

    protected void s0(Animator anim, int i11) {
        j.h(anim, "anim");
        anim.start();
    }

    protected abstract void t(VH holder, T item);

    protected void u(VH holder, T item, List<? extends Object> payloads) {
        j.h(holder, "holder");
        j.h(payloads, "payloads");
    }

    protected VH w(View view) {
        j.h(view, "view");
        Class<?> clsI = null;
        for (Class<?> superclass = getClass(); clsI == null && superclass != null; superclass = superclass.getSuperclass()) {
            clsI = I(superclass);
        }
        VH vh2 = clsI == null ? (VH) new BaseViewHolder(view) : (VH) v(clsI, view);
        return vh2 == null ? (VH) new BaseViewHolder(view) : vh2;
    }

    protected VH x(ViewGroup parent, @LayoutRes int layoutResId) {
        j.h(parent, "parent");
        return (VH) w(c1.a.a(parent, layoutResId));
    }

    public final Context y() {
        Context context = Q().getContext();
        j.g(context, "recyclerView.context");
        return context;
    }

    public final List<T> z() {
        return this.data;
    }

    public BaseQuickAdapter(@LayoutRes int i11, List<T> list) {
        this.layoutResId = i11;
        this.data = list == null ? new ArrayList<>() : list;
        this.isUseEmpty = true;
        this.isAnimationFirstOnly = true;
        this.mLastPosition = -1;
        s();
        this.childClickViewIds = new LinkedHashSet<>();
        this.childLongClickViewIds = new LinkedHashSet<>();
    }
}
