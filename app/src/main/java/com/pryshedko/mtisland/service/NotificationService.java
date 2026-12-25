package com.pryshedko.mtisland.service;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import android.widget.Chronometer;
import android.widget.RemoteViews;
import com.pryshedko.mtisland.model.room.MIRepository;
import defpackage.a6a;
import defpackage.a75;
import defpackage.aa9;
import defpackage.ab3;
import defpackage.af2;
import defpackage.bb1;
import defpackage.bd1;
import defpackage.bm6;
import defpackage.bt;
import defpackage.ce0;
import defpackage.ch5;
import defpackage.cz1;
import defpackage.d12;
import defpackage.da2;
import defpackage.df1;
import defpackage.dq6;
import defpackage.e5;
import defpackage.e69;
import defpackage.e7a;
import defpackage.es;
import defpackage.es9;
import defpackage.ev2;
import defpackage.f2;
import defpackage.f85;
import defpackage.f90;
import defpackage.fh5;
import defpackage.fy9;
import defpackage.g23;
import defpackage.g2a;
import defpackage.g66;
import defpackage.gh5;
import defpackage.gn1;
import defpackage.hm4;
import defpackage.hn3;
import defpackage.hr1;
import defpackage.i26;
import defpackage.i35;
import defpackage.k87;
import defpackage.kaa;
import defpackage.kq5;
import defpackage.kr2;
import defpackage.l69;
import defpackage.lc0;
import defpackage.ln4;
import defpackage.mm7;
import defpackage.mw5;
import defpackage.ng1;
import defpackage.o5;
import defpackage.o92;
import defpackage.oz3;
import defpackage.p75;
import defpackage.pd4;
import defpackage.pw5;
import defpackage.pz9;
import defpackage.q75;
import defpackage.qq;
import defpackage.qr2;
import defpackage.qz8;
import defpackage.r27;
import defpackage.r75;
import defpackage.r8;
import defpackage.rp1;
import defpackage.sd0;
import defpackage.sd1;
import defpackage.sp1;
import defpackage.su0;
import defpackage.t04;
import defpackage.t7a;
import defpackage.tz6;
import defpackage.u75;
import defpackage.uo8;
import defpackage.uq1;
import defpackage.us6;
import defpackage.v75;
import defpackage.v79;
import defpackage.vd1;
import defpackage.vq2;
import defpackage.vz1;
import defpackage.wm6;
import defpackage.wu1;
import defpackage.x31;
import defpackage.xl4;
import defpackage.xq7;
import defpackage.xv0;
import defpackage.y27;
import defpackage.y37;
import defpackage.y75;
import defpackage.ye;
import defpackage.ye1;
import defpackage.yk3;
import defpackage.yu1;
import defpackage.zy2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class NotificationService extends NotificationListenerService implements ab3 {
    public static final /* synthetic */ int D0 = 0;
    public final LinkedHashMap A0;
    public volatile long B0;
    public final LinkedHashMap C0;
    public volatile bm6 U;
    public final Object V = new Object();
    public boolean W = false;
    public final Set X = wm6.g("com.google.android.deskclock");
    public final Map Y;
    public f85 Z;
    public pw5 a0;
    public vd1 b0;
    public ce0 c0;
    public es d0;
    public MIRepository e0;
    public d12 f0;
    public final y37 g0;
    public final lc0 h0;
    public final dq6 i0;
    public final dq6 j0;
    public final dq6 k0;
    public final dq6 l0;
    public volatile boolean m0;
    public volatile boolean n0;
    public volatile boolean o0;
    public volatile boolean p0;
    public volatile Set q0;
    public volatile Set r0;
    public final q75 s0;
    public final q75 t0;
    public final LinkedHashMap u0;
    public qq v0;
    public ch5 w0;
    public final Object x0;
    public final LinkedHashMap y0;
    public final LinkedHashMap z0;

    public NotificationService() {
        Set setG = wm6.g("Other3");
        this.Y = xl4.e(new ch5("com.whatsapp", bt.K(new String[]{"sending_media@1", "media_playback@1", "voip_notification_7"})), new ch5("com.google.android.youtube", wm6.g("OfflineNotifications")), new ch5("com.google.android.apps.photos", bt.K(new String[]{"download", "download-notification-channel-id", "sharing"})), new ch5("com.viber.voip", bt.K(new String[]{"voice_messages", "system_1"})), new ch5("com.google.android.apps.docs", wm6.g("pico_exo_notification_channel")), new ch5("com.instagram.android", bt.K(new String[]{"uploads", "ig_live_videos", "ig_posting_status", "direct"})), new ch5("com.patreon.android", bt.K(new String[]{"notification_video_upload", "default_channel_i", "notification_audio_playbac", "notification_media_download"})), new ch5("com.reddit.frontpage", bt.K(new String[]{"notifications_video_upload", "notifications_video_upload_v2"})), new ch5("de.komoot.android", bt.K(new String[]{"channel_content_sync_tours", "channel_navigation_low"})), new ch5("org.telegram.messenger", setG), new ch5("org.telegram.messenger.web", setG), new ch5("org.telegram.messenger.beta", setG), new ch5("org.telegram.plus", setG), new ch5("tw.nekomimi.nekogram", setG), new ch5("xyz.nextalone.nagram", setG), new ch5("uz.unnarsx.cherrygram", setG), new ch5("com.exteragram.messenger", setG), new ch5("it.octogram.android", setG), new ch5("org.forkgram.messenger", setG));
        y37 y37VarA = e7a.a();
        this.g0 = y37VarA;
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        o92Var.getClass();
        this.h0 = l69.a(e69.h(o92Var, y37VarA));
        f90 f90Var = f90.V;
        this.i0 = es9.b(1, 1, f90Var);
        this.j0 = es9.b(1, 1, f90Var);
        this.k0 = es9.b(1, 1, f90Var);
        this.l0 = es9.a(0, 10, f90Var);
        this.m0 = true;
        this.o0 = true;
        qr2 qr2Var = qr2.U;
        this.q0 = qr2Var;
        this.r0 = qr2Var;
        this.s0 = new q75(32, 0.75f, true, 1);
        this.t0 = new q75(32, 0.75f, true, 0);
        this.u0 = new LinkedHashMap();
        this.x0 = new Object();
        this.y0 = new LinkedHashMap();
        this.z0 = new LinkedHashMap();
        this.A0 = new LinkedHashMap();
        this.C0 = new LinkedHashMap();
    }

    public static final void a(NotificationService notificationService) {
        sd0 sd0Var;
        Object next;
        if (notificationService.p0) {
            synchronized (notificationService.u0) {
                Iterator it = notificationService.u0.values().iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long j = ((sd0) next).e;
                        do {
                            Object next2 = it.next();
                            long j2 = ((sd0) next2).e;
                            if (j < j2) {
                                next = next2;
                                j = j2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                sd0Var = (sd0) next;
            }
        } else {
            sd0Var = null;
        }
        ce0 ce0Var = notificationService.c0;
        if (ce0Var != null) {
            ce0Var.b(sd0Var);
        } else {
            oz3.i("callUtil");
            throw null;
        }
    }

    public static final void b(NotificationService notificationService) {
        Object next;
        sd1 sd1Var;
        if (!notificationService.o0) {
            vd1 vd1Var = notificationService.b0;
            if (vd1Var != null) {
                vd1Var.b(null);
                return;
            } else {
                oz3.i("clockUtils");
                throw null;
            }
        }
        synchronized (notificationService.t0) {
            Iterable iterableValues = notificationService.t0.values();
            iterableValues.getClass();
            Iterator it = iterableValues.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long j = ((sd1) next).d;
                    do {
                        Object next2 = it.next();
                        long j2 = ((sd1) next2).d;
                        if (j < j2) {
                            next = next2;
                            j = j2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            sd1Var = (sd1) next;
        }
        Log.i("TESTING CLOCK", "clock top" + (sd1Var == null));
        vd1 vd1Var2 = notificationService.b0;
        if (vd1Var2 != null) {
            vd1Var2.b(sd1Var);
        } else {
            oz3.i("clockUtils");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(NotificationService notificationService, sp1 sp1Var) throws Throwable {
        r75 r75Var;
        Object next;
        mw5 mw5Var;
        mw5 mw5Var2;
        if (sp1Var instanceof r75) {
            r75Var = (r75) sp1Var;
            int i = r75Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                r75Var.a0 = i - Integer.MIN_VALUE;
            } else {
                r75Var = new r75(notificationService, sp1Var);
            }
        } else {
            r75Var = new r75(notificationService, sp1Var);
        }
        Object objG = r75Var.Y;
        hr1 hr1Var = hr1.U;
        int i2 = r75Var.a0;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(objG);
            if (!notificationService.n0) {
                return mm7.a;
            }
            synchronized (notificationService.s0) {
                Iterable iterableValues = notificationService.s0.values();
                iterableValues.getClass();
                Iterator it = iterableValues.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long j = ((mw5) next).n;
                        do {
                            Object next2 = it.next();
                            long j2 = ((mw5) next2).n;
                            if (j < j2) {
                                next = next2;
                                j = j2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                mw5Var = (mw5) next;
            }
            if (mw5Var == null) {
                pw5 pw5Var = notificationService.a0;
                if (pw5Var != null) {
                    pw5Var.a.k(null);
                    return mm7.a;
                }
                oz3.i("progressUtil");
                throw null;
            }
            da2 da2Var = af2.a;
            o92 o92Var = o92.W;
            bb1 bb1Var = new bb1(notificationService, mw5Var, rp1Var, 20);
            r75Var.X = mw5Var;
            r75Var.a0 = 1;
            objG = t7a.g(o92Var, bb1Var, r75Var);
            if (objG == hr1Var) {
                return hr1Var;
            }
            mw5Var2 = mw5Var;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mw5Var2 = r75Var.X;
            fy9.e(objG);
        }
        ch5 ch5Var = (ch5) objG;
        qq qqVar = (qq) ch5Var.U;
        String str = (String) ch5Var.V;
        mw5Var2.p = qqVar;
        mw5Var2.d = str;
        pw5 pw5Var2 = notificationService.a0;
        if (pw5Var2 == null) {
            oz3.i("progressUtil");
            throw null;
        }
        tz6 tz6Var = pw5Var2.a;
        tz6Var.getClass();
        tz6Var.l(null, mw5Var2);
        return mm7.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12, types: [kr2] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable] */
    public static Long e(Notification notification) {
        ?? arrayList;
        Long lValueOf;
        Parcelable[] parcelableArray;
        Bundle bundle = notification.extras;
        if (bundle == null || (parcelableArray = bundle.getParcelableArray("android.messages")) == null) {
            arrayList = 0;
        } else {
            arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                Bundle bundle2 = parcelable instanceof Bundle ? (Bundle) parcelable : null;
                if (bundle2 != null) {
                    arrayList.add(bundle2);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = kr2.U;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((Bundle) it.next()).getLong("time", 0L));
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((Bundle) it.next()).getLong("time", 0L));
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf == null || lValueOf.longValue() <= 0) {
            return null;
        }
        return lValueOf;
    }

    public static Bundle f(Notification notification) {
        Bundle bundle = notification.extras;
        Object next = null;
        if (bundle == null) {
            return null;
        }
        Iterator it = g(bundle).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j = ((Bundle) next).getLong("time", 0L);
                do {
                    Object next2 = it.next();
                    long j2 = ((Bundle) next2).getLong("time", 0L);
                    if (j < j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
        }
        return (Bundle) next;
    }

    public static List g(Bundle bundle) {
        Parcelable[] parcelableArray = Build.VERSION.SDK_INT >= 33 ? (Parcelable[]) bundle.getParcelableArray("android.messages", Parcelable.class) : bundle.getParcelableArray("android.messages");
        ArrayList arrayList = null;
        if (parcelableArray != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                Bundle bundle2 = parcelable instanceof Bundle ? (Bundle) parcelable : null;
                if (bundle2 != null) {
                    arrayList2.add(bundle2);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? kr2.U : arrayList;
    }

    public static boolean k(Bitmap bitmap) {
        Object g66Var;
        int i;
        Object g66Var2;
        boolean z = false;
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return false;
        }
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            try {
                g66Var2 = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            } catch (Throwable th) {
                g66Var2 = new g66(th);
            }
            if (g66Var2 instanceof g66) {
                g66Var2 = null;
            }
            bitmap = (Bitmap) g66Var2;
            if (bitmap == null) {
                return true;
            }
        }
        try {
            int width = bitmap.getWidth() - 1;
            int height = bitmap.getHeight() - 1;
            List<ch5> listL = qz8.l(new ch5(0, 0), new ch5(Integer.valueOf(width), 0), new ch5(0, Integer.valueOf(height)), new ch5(Integer.valueOf(width), Integer.valueOf(height)));
            if (listL.isEmpty()) {
                i = 0;
            } else {
                i = 0;
                for (ch5 ch5Var : listL) {
                    if (Color.alpha(bitmap.getPixel(((Number) ch5Var.U).intValue(), ((Number) ch5Var.V).intValue())) > 200 && (i = i + 1) < 0) {
                        qz8.p();
                        throw null;
                    }
                }
            }
            if (i != 4) {
                int i2 = 0;
                for (int i3 = 0; i3 < 8; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        if (Color.alpha(bitmap.getPixel((int) (((i3 + 0.5f) * width) / 8.0f), (int) (((i4 + 0.5f) * height) / 8.0f))) > 200) {
                            i2++;
                        }
                    }
                }
                if (i2 < 54.4f) {
                    z = true;
                }
            }
            g66Var = Boolean.valueOf(z);
        } catch (Throwable th2) {
            g66Var = new g66(th2);
        }
        Object obj = Boolean.TRUE;
        if (g66Var instanceof g66) {
            g66Var = obj;
        }
        return ((Boolean) g66Var).booleanValue();
    }

    public static void l(StatusBarNotification statusBarNotification, String str) {
        StringBuilder sbO = uq1.o("skip ", statusBarNotification.getPackageName(), " [", statusBarNotification.getKey(), "]: ");
        sbO.append(str);
        Log.d("NotifPipe", sbO.toString());
    }

    @Override // defpackage.ab3
    public final Object d() {
        if (this.U == null) {
            synchronized (this.V) {
                try {
                    if (this.U == null) {
                        this.U = new bm6(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.U.d();
    }

    public final MIRepository h() {
        MIRepository mIRepository = this.e0;
        if (mIRepository != null) {
            return mIRepository;
        }
        oz3.i("repository");
        throw null;
    }

    public final boolean i(StatusBarNotification statusBarNotification, mw5 mw5Var) {
        mw5 mw5Var2;
        mw5 mw5Var3;
        if (!this.n0) {
            synchronized (this.s0) {
                this.s0.remove(statusBarNotification.getKey());
            }
            return false;
        }
        boolean zContains = this.q0.contains(statusBarNotification.getPackageName());
        q75 q75Var = this.s0;
        if (zContains) {
            synchronized (q75Var) {
                mw5Var3 = (mw5) this.s0.remove(statusBarNotification.getKey());
            }
            if (mw5Var3 != null) {
                this.i0.r(mm7.a);
                return false;
            }
        } else {
            if (mw5Var != null) {
                synchronized (q75Var) {
                    this.s0.put(statusBarNotification.getKey(), mw5Var);
                }
                this.i0.r(mm7.a);
                return true;
            }
            synchronized (q75Var) {
                mw5Var2 = (mw5) this.s0.remove(statusBarNotification.getKey());
            }
            if (mw5Var2 != null) {
                this.i0.r(mm7.a);
            }
        }
        return false;
    }

    public final void j(StatusBarNotification statusBarNotification) {
        CharSequence charSequence;
        Object obj;
        Object obj2;
        Object obj3;
        if (this.m0) {
            Set set = this.r0;
            String packageName = statusBarNotification.getPackageName();
            packageName.getClass();
            if (set.contains(packageName)) {
                Set set2 = (Set) this.Y.get(statusBarNotification.getPackageName());
                if (set2 == null) {
                    set2 = qr2.U;
                }
                if (set2.contains(statusBarNotification.getNotification().getChannelId())) {
                    l(statusBarNotification, "blacklisted channel " + statusBarNotification.getNotification().getChannelId());
                    return;
                }
                Bundle bundle = statusBarNotification.getNotification().extras;
                int i = bundle.getInt("android.progressMax", -1);
                int i2 = bundle.getInt("android.progress", -1);
                boolean z = false;
                boolean z2 = bundle.getBoolean("android.progressIndeterminate", false);
                if (i2 < 0 || i <= 0 || z2) {
                    Notification notification = statusBarNotification.getNotification();
                    if ((notification.flags & 512) != 0) {
                        return;
                    }
                    Long lE = e(notification);
                    long jLongValue = lE != null ? lE.longValue() : statusBarNotification.getPostTime();
                    Bundle bundleF = f(notification);
                    boolean z3 = bundleF != null && bundleF.containsKey("uri");
                    if (bundleF == null || (charSequence = bundleF.getCharSequence("text")) == null) {
                        Bundle bundle2 = notification.extras;
                        charSequence = bundle2 != null ? bundle2.getCharSequence("android.text") : null;
                    }
                    String string = charSequence != null ? charSequence.toString() : null;
                    synchronized (this.x0) {
                        obj = this.y0.get(statusBarNotification.getKey());
                        obj2 = this.z0.get(statusBarNotification.getKey());
                        obj3 = this.A0.get(statusBarNotification.getKey());
                    }
                    Long l = (Long) obj;
                    Boolean bool = (Boolean) obj2;
                    String str = (String) obj3;
                    boolean z4 = l != null && l.longValue() == jLongValue;
                    boolean z5 = z4 && z3 && !oz3.d(bool, Boolean.TRUE);
                    if (z4 && !oz3.d(string, str)) {
                        z = true;
                    }
                    if (l != null && jLongValue <= l.longValue() && !z5 && !z) {
                        l(statusBarNotification, "duplicate (message time " + jLongValue + " <= " + l + ")");
                        return;
                    }
                    if (statusBarNotification.getPostTime() < this.B0) {
                        long postTime = statusBarNotification.getPostTime();
                        long j = this.B0;
                        StringBuilder sbS = kq5.s(postTime, "older than last shown (postTime ", " < ");
                        sbS.append(j);
                        sbS.append(")");
                        l(statusBarNotification, sbS.toString());
                        return;
                    }
                    synchronized (this.x0) {
                        this.y0.put(statusBarNotification.getKey(), Long.valueOf(jLongValue));
                        this.z0.put(statusBarNotification.getKey(), Boolean.valueOf(z3));
                        this.A0.put(statusBarNotification.getKey(), string);
                    }
                    this.B0 = statusBarNotification.getPostTime();
                    this.l0.r(statusBarNotification);
                }
            }
        }
    }

    public final void m() {
        if (!this.W) {
            this.W = true;
            yu1 yu1Var = ((wu1) ((y75) d())).h;
            this.Z = (f85) yu1Var.X.get();
            this.a0 = (pw5) yu1Var.U.get();
            this.b0 = (vd1) yu1Var.V.get();
            this.c0 = (ce0) yu1Var.W.get();
            this.d0 = (es) yu1Var.D.get();
            this.e0 = (MIRepository) yu1Var.u.get();
            this.f0 = (d12) yu1Var.z.get();
        }
        super.onCreate();
    }

    public final void n() {
        try {
            StatusBarNotification[] activeNotifications = getActiveNotifications();
            if (activeNotifications == null) {
                activeNotifications = new StatusBarNotification[0];
            }
            ArrayList arrayList = new ArrayList();
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                statusBarNotification.getClass();
                sd0 sd0VarO = o(statusBarNotification);
                ch5 ch5Var = sd0VarO != null ? new ch5(statusBarNotification.getKey(), sd0VarO) : null;
                if (ch5Var != null) {
                    arrayList.add(ch5Var);
                }
            }
            synchronized (this.u0) {
                this.u0.clear();
                xl4.h(this.u0, arrayList);
            }
            this.k0.r(mm7.a);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0199  */
    public final sd0 o(StatusBarNotification statusBarNotification) {
        int i;
        Long lValueOf;
        String string;
        Object g66Var;
        Context contextCreatePackageContext;
        View viewApply;
        Notification notification = statusBarNotification.getNotification();
        Bundle bundle = notification.extras;
        int i2 = 0;
        int i3 = bundle.getInt("android.callType", 0);
        if ((oz3.d(notification.category, "call") || i3 != 0) && i3 != 1 && i3 != 3) {
            boolean z = bundle.getBoolean("android.showChronometer", false);
            boolean z2 = bundle.getBoolean("android.chronometerCountDown", false);
            boolean z3 = (notification.flags & 2) != 0;
            long j = notification.when;
            Long lValueOf2 = Long.valueOf(j);
            if (!z || z2 || j <= 0) {
                lValueOf2 = null;
            }
            if (lValueOf2 == null) {
                Notification notification2 = statusBarNotification.getNotification();
                ArrayList arrayList = (ArrayList) bt.w(new RemoteViews[]{notification2.contentView, notification2.bigContentView});
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        i = i2;
                        lValueOf2 = null;
                        break;
                    }
                    int i5 = i4 + 1;
                    RemoteViews remoteViews = (RemoteViews) arrayList.get(i4);
                    try {
                        String packageName = statusBarNotification.getPackageName();
                        packageName.getClass();
                        remoteViews.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        i = i2;
                        try {
                            contextCreatePackageContext = createPackageContext(packageName, 6);
                        } catch (Throwable unused) {
                            contextCreatePackageContext = this;
                        }
                        try {
                            try {
                                viewApply = remoteViews.apply(contextCreatePackageContext, null);
                            } catch (Throwable unused2) {
                                viewApply = null;
                            }
                        } catch (Throwable unused3) {
                            viewApply = remoteViews.apply(this, null);
                        }
                        if (viewApply == null) {
                            g66Var = null;
                        } else {
                            try {
                                Chronometer chronometerE = e69.e(viewApply);
                                if (chronometerE != null && !chronometerE.isCountDown()) {
                                    long base = chronometerE.getBase();
                                    if (base > 0 && base < jElapsedRealtime) {
                                        g66Var = Long.valueOf(System.currentTimeMillis() - (SystemClock.elapsedRealtime() - base));
                                    }
                                }
                                g66Var = null;
                            } catch (Throwable th) {
                                th = th;
                                g66Var = new g66(th);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = i2;
                    }
                    if (g66Var instanceof g66) {
                        g66Var = null;
                    }
                    Long l = (Long) g66Var;
                    if (l != null) {
                        lValueOf2 = l;
                        break;
                    }
                    i4 = i5;
                    i2 = i;
                }
                if (lValueOf2 == null) {
                    Bundle bundle2 = statusBarNotification.getNotification().extras;
                    Iterator it = qz8.l("android.text", "android.subText", "android.infoText").iterator();
                    do {
                        if (!it.hasNext()) {
                            lValueOf = null;
                            break;
                        }
                        CharSequence charSequence = bundle2.getCharSequence((String) it.next());
                        if (charSequence == null || (string = charSequence.toString()) == null) {
                            lValueOf = null;
                        } else {
                            Pattern patternCompile = Pattern.compile("\\d{1,2}(:\\d{2}){1,2}");
                            patternCompile.getClass();
                            String string2 = r27.Z(string).toString();
                            string2.getClass();
                            Matcher matcher = patternCompile.matcher(string2);
                            matcher.getClass();
                            hm4 hm4Var = !matcher.matches() ? null : new hm4(matcher, string2);
                            if (hm4Var == null) {
                                lValueOf = null;
                            } else {
                                String strGroup = hm4Var.a.group();
                                strGroup.getClass();
                                char[] cArr = new char[1];
                                cArr[i] = ':';
                                List listQ = r27.Q(strGroup, cArr);
                                ArrayList arrayList2 = new ArrayList(ye1.r(listQ, 10));
                                Iterator it2 = listQ.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(Long.valueOf(Long.parseLong((String) it2.next())));
                                }
                                int size2 = arrayList2.size();
                                long jLongValue = 0;
                                int i6 = i;
                                while (i6 < size2) {
                                    Object obj = arrayList2.get(i6);
                                    i6++;
                                    jLongValue = (jLongValue * 60) + ((Number) obj).longValue();
                                }
                                lValueOf = Long.valueOf(jLongValue * 1000);
                            }
                        }
                    } while (lValueOf == null);
                    lValueOf2 = lValueOf != null ? Long.valueOf(System.currentTimeMillis() - lValueOf.longValue()) : null;
                }
            }
            Long l2 = lValueOf2;
            if (i3 == 2 || z || l2 != null || (z3 && notification.fullScreenIntent == null)) {
                String key = statusBarNotification.getKey();
                key.getClass();
                String packageName2 = statusBarNotification.getPackageName();
                packageName2.getClass();
                CharSequence charSequence2 = statusBarNotification.getNotification().extras.getCharSequence("android.title");
                String string3 = charSequence2 != null ? charSequence2.toString() : null;
                if (string3 == null) {
                    string3 = "";
                }
                return new sd0(key, packageName2, string3, notification.contentIntent, notification.when, l2, e69.d(notification));
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        m();
        int i = 1;
        rp1 rp1Var = null;
        int i2 = 3;
        g23 g23Var = new g23(pz9.i(pz9.t(v79.b(h().m().Y(x31.b0), new p75(i)), new r8(rp1Var, this, 6))), new v75(this, rp1Var, 0), i2);
        lc0 lc0Var = this.h0;
        pz9.p(g23Var, lc0Var);
        pz9.p(new g23(h().o().a(), new v75(this, rp1Var, i), i2), lc0Var);
        pz9.p(new g23(v79.b(h().m().Y(x31.g0), new i35(28)), new v75(this, rp1Var, 2), i2), lc0Var);
        pz9.p(new g23(v79.b(h().m().Y(x31.h0), new i35(29)), new v75(this, rp1Var, i2), i2), lc0Var);
        d12 d12Var = this.f0;
        if (d12Var == null) {
            oz3.i("dataStoreNotifications");
            throw null;
        }
        int i3 = 13;
        pz9.p(new g23(pz9.i(pz9.i(new vz1(d12Var.a.v(), d12Var, 1))), new o5(this, rp1Var, i3), i2), lc0Var);
        pz9.p(new g23(pz9.h(pz9.c(this.i0, -1), 250L), new yk3(this, rp1Var, 9), i2), lc0Var);
        pz9.p(new g23(pz9.h(pz9.c(this.k0, -1), 50L), new u75(this, null, 0), i2), lc0Var);
        pz9.p(new g23(pz9.h(pz9.c(this.j0, -1), 50L), new u75(this, null, 1), i2), lc0Var);
        pz9.p(new g23(new xv0(new su0(i3, this.l0, this), 18), new cz1(new i26(), this, rp1Var, 25), i2), lc0Var);
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public final void onDestroy() {
        this.g0.m(null);
        synchronized (this.s0) {
            this.s0.clear();
        }
        synchronized (this.t0) {
            this.t0.clear();
        }
        vd1 vd1Var = this.b0;
        if (vd1Var == null) {
            oz3.i("clockUtils");
            throw null;
        }
        vd1Var.b(null);
        synchronized (this.u0) {
            this.u0.clear();
        }
        ce0 ce0Var = this.c0;
        if (ce0Var == null) {
            oz3.i("callUtil");
            throw null;
        }
        ce0Var.b(null);
        this.v0 = null;
        this.w0 = null;
        qr2 qr2Var = qr2.U;
        this.q0 = qr2Var;
        this.r0 = qr2Var;
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.m0 = false;
        pw5 pw5Var = this.a0;
        if (pw5Var == null) {
            oz3.i("progressUtil");
            throw null;
        }
        pw5Var.a.k(null);
        super.onDestroy();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        Object objRemove;
        super.onListenerConnected();
        if (aa9.d(this)) {
            float f = gn1.a;
            sendBroadcast(new Intent("START_MEDIA_LISTENING"));
            if (this.p0) {
                n();
            }
            try {
                int i = 0;
                if (this.o0) {
                    StatusBarNotification[] activeNotifications = getActiveNotifications();
                    if (activeNotifications != null) {
                        ArrayList arrayList = new ArrayList();
                        for (StatusBarNotification statusBarNotification : activeNotifications) {
                            if (this.X.contains(statusBarNotification.getPackageName())) {
                                arrayList.add(statusBarNotification);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            StatusBarNotification statusBarNotification2 = (StatusBarNotification) obj;
                            statusBarNotification2.getClass();
                            sd1 sd1VarP = p(statusBarNotification2);
                            synchronized (this.t0) {
                                q75 q75Var = this.t0;
                                if (sd1VarP == null) {
                                    try {
                                        objRemove = q75Var.remove(statusBarNotification2.getKey());
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                } else {
                                    q75Var.put(statusBarNotification2.getKey(), sd1VarP);
                                    objRemove = mm7.a;
                                }
                            }
                            arrayList2.add(objRemove);
                        }
                    }
                    this.j0.r(mm7.a);
                }
                if (this.n0) {
                    StatusBarNotification[] activeNotifications2 = getActiveNotifications();
                    if (activeNotifications2 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (StatusBarNotification statusBarNotification3 : activeNotifications2) {
                            if (!this.X.contains(statusBarNotification3.getPackageName())) {
                                arrayList3.add(statusBarNotification3);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int size2 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList3.get(i3);
                            i3++;
                            if (!this.q0.contains(((StatusBarNotification) obj2).getPackageName())) {
                                arrayList4.add(obj2);
                            }
                        }
                        int size3 = arrayList4.size();
                        while (i < size3) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            StatusBarNotification statusBarNotification4 = (StatusBarNotification) obj3;
                            statusBarNotification4.getClass();
                            mw5 mw5VarQ = q(statusBarNotification4);
                            synchronized (this.s0) {
                                q75 q75Var2 = this.s0;
                                if (mw5VarQ == null) {
                                    try {
                                        q75Var2.remove(statusBarNotification4.getKey());
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                } else {
                                    q75Var2.put(statusBarNotification4.getKey(), mw5VarQ);
                                }
                            }
                        }
                    }
                    this.i0.r(mm7.a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerDisconnected() {
        super.onListenerDisconnected();
        synchronized (this.s0) {
            this.s0.clear();
        }
        synchronized (this.t0) {
            this.t0.clear();
        }
        vd1 vd1Var = this.b0;
        if (vd1Var == null) {
            oz3.i("clockUtils");
            throw null;
        }
        vd1Var.b(null);
        synchronized (this.u0) {
            this.u0.clear();
        }
        ce0 ce0Var = this.c0;
        if (ce0Var == null) {
            oz3.i("callUtil");
            throw null;
        }
        ce0Var.b(null);
        pw5 pw5Var = this.a0;
        if (pw5Var != null) {
            pw5Var.a.k(null);
        } else {
            oz3.i("progressUtil");
            throw null;
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
        sd1 sd1Var;
        sd0 sd0Var;
        statusBarNotification.getClass();
        if (this.p0) {
            sd0 sd0VarO = o(statusBarNotification);
            LinkedHashMap linkedHashMap = this.u0;
            if (sd0VarO != null) {
                synchronized (linkedHashMap) {
                    this.u0.put(statusBarNotification.getKey(), sd0VarO);
                }
                this.k0.r(mm7.a);
                return;
            } else {
                synchronized (linkedHashMap) {
                    sd0Var = (sd0) this.u0.remove(statusBarNotification.getKey());
                }
                if (sd0Var != null) {
                    this.k0.r(mm7.a);
                }
            }
        }
        sd1 sd1VarP = p(statusBarNotification);
        if (this.o0 && sd1VarP != null && this.X.contains(statusBarNotification.getPackageName())) {
            synchronized (this.t0) {
                this.t0.put(sd1VarP.a, sd1VarP);
            }
            this.j0.r(mm7.a);
            return;
        }
        if (this.o0 && this.X.contains(statusBarNotification.getPackageName())) {
            synchronized (this.t0) {
                sd1Var = (sd1) this.t0.remove(statusBarNotification.getKey());
            }
            if (sd1Var != null) {
                this.j0.r(mm7.a);
            }
        }
        if (i(statusBarNotification, q(statusBarNotification))) {
            return;
        }
        j(statusBarNotification);
        if (this.o0) {
            if (sd1VarP == null || !this.X.contains(statusBarNotification.getPackageName())) {
                synchronized (this.t0) {
                    this.t0.remove(statusBarNotification.getKey());
                }
                this.j0.r(mm7.a);
            }
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        sd0 sd0Var;
        statusBarNotification.getClass();
        synchronized (this.u0) {
            sd0Var = (sd0) this.u0.remove(statusBarNotification.getKey());
        }
        if (sd0Var != null) {
            this.k0.r(mm7.a);
        }
        if (this.o0) {
            synchronized (this.t0) {
                this.t0.remove(statusBarNotification.getKey());
            }
            this.j0.r(mm7.a);
        }
        if (this.n0) {
            synchronized (this.s0) {
                this.s0.remove(statusBarNotification.getKey());
            }
            this.i0.r(mm7.a);
        }
        rp1 rp1Var = null;
        if (this.m0) {
            f85 f85Var = this.Z;
            if (f85Var == null) {
                oz3.i("notificationsUtil");
                throw null;
            }
            dq6 dq6Var = f85Var.b;
            String key = statusBarNotification.getKey();
            key.getClass();
            dq6Var.r(key);
        }
        synchronized (this.x0) {
            try {
                t04 t04Var = (t04) this.C0.remove(statusBarNotification.getKey());
                if (t04Var != null) {
                    t04Var.m(null);
                }
                this.C0.put(statusBarNotification.getKey(), t7a.e(this.h0, null, null, new hn3(this, statusBarNotification, rp1Var, 17), 3));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final sd1 p(StatusBarNotification statusBarNotification) {
        Long lP;
        String string;
        String string2;
        Context contextCreatePackageContext;
        View viewApply;
        Iterable iterableM0;
        Long lValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        Set<String> setKeySet;
        try {
            RemoteViews remoteViews = statusBarNotification.getNotification().bigContentView;
            if (remoteViews == null) {
                remoteViews = statusBarNotification.getNotification().contentView;
            }
            ArrayList arrayList = new ArrayList();
            Notification notification = statusBarNotification.getNotification();
            notification.getClass();
            List listD = e69.d(notification);
            int i = Build.VERSION.SDK_INT;
            int i2 = 0;
            boolean z4 = true;
            if (i < 37) {
                try {
                    String packageName = statusBarNotification.getPackageName();
                    packageName.getClass();
                    remoteViews.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        contextCreatePackageContext = createPackageContext(packageName, 6);
                    } catch (Throwable unused) {
                        contextCreatePackageContext = this;
                    }
                    try {
                        try {
                            viewApply = remoteViews.apply(contextCreatePackageContext, null);
                        } catch (Throwable unused2) {
                            viewApply = remoteViews.apply(this, null);
                        }
                    } catch (Throwable unused3) {
                        viewApply = null;
                    }
                    if (viewApply == null) {
                        iterableM0 = kr2.U;
                    } else {
                        e69.c(arrayList2, viewApply);
                        iterableM0 = df1.m0(df1.q0(arrayList2));
                    }
                    df1.w(arrayList, iterableM0);
                } catch (Throwable unused4) {
                }
                try {
                    for (CharSequence charSequence : qz8.l(statusBarNotification.getNotification().extras.getCharSequence("android.title"), statusBarNotification.getNotification().extras.getCharSequence("android.text"), statusBarNotification.getNotification().extras.getCharSequence("android.subText"))) {
                        if (charSequence != null && (string = charSequence.toString()) != null && (string2 = r27.Z(string).toString()) != null) {
                            if (string2.length() <= 0) {
                                string2 = null;
                            }
                            if (string2 != null) {
                                arrayList.add(string2);
                            } else {
                                continue;
                            }
                        }
                    }
                } catch (Throwable unused5) {
                }
                Pattern patternCompile = Pattern.compile("^\\s*\\d{1,2}:\\d{2}(:\\d{2})?\\s*$");
                patternCompile.getClass();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    String str = (String) obj;
                    str.getClass();
                    if (patternCompile.matcher(str).matches()) {
                        arrayList3.add(obj);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    String strO = df1.O(arrayList, " ", null, null, null, 62);
                    Locale locale = Locale.ROOT;
                    String lowerCase = strO.toLowerCase(locale);
                    lowerCase.getClass();
                    String lowerCase2 = df1.O(listD, " ", null, null, new p75(i2), 30).toLowerCase(locale);
                    lowerCase2.getClass();
                    boolean zA = uo8.a(lowerCase2, bd1.a);
                    boolean zA2 = zA ? uo8.a(lowerCase2, bd1.b) : uo8.a(lowerCase2, bd1.b) || (!uo8.a(lowerCase, bd1.d) && uo8.a(lowerCase2, bd1.c));
                    if (!zA) {
                        uo8.a(lowerCase, bd1.d);
                    }
                    boolean z5 = !zA2;
                    int size2 = arrayList.size();
                    do {
                        if (i2 >= size2) {
                            lP = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        lP = xq7.p((String) obj2);
                    } while (lP == null);
                    if (lP != null) {
                        String key = statusBarNotification.getKey();
                        key.getClass();
                        String packageName2 = statusBarNotification.getPackageName();
                        packageName2.getClass();
                        PendingIntent pendingIntent = statusBarNotification.getNotification().contentIntent;
                        pendingIntent.getClass();
                        return new sd1(key, packageName2, pendingIntent, statusBarNotification.getNotification().when, statusBarNotification.getPostTime(), lP.longValue(), zA, z5, arrayList, listD);
                    }
                }
            } else {
                Bundle bundle = statusBarNotification.getNotification().extras;
                ArrayList arrayListD = i >= 34 ? f2.d(bundle, "android.metrics", Bundle.class) : bundle.getParcelableArrayList("android.metrics");
                Bundle bundle2 = arrayListD != null ? (Bundle) df1.I(0, arrayListD) : null;
                Bundle bundle3 = bundle2 != null ? bundle2.getBundle("value") : null;
                if (arrayListD == null || ((Bundle) df1.H(arrayListD)) == null) {
                    lValueOf = null;
                    z = true;
                    z2 = true;
                } else {
                    if (bundle3 == null || (setKeySet = bundle3.keySet()) == null) {
                        lValueOf = null;
                        z3 = true;
                    } else {
                        lValueOf = null;
                        boolean z6 = true;
                        z3 = true;
                        for (String str2 : setKeySet) {
                            if (str2 != null) {
                                int iHashCode = str2.hashCode();
                                if (iHashCode != -1999848641) {
                                    if (iHashCode != 1351273041) {
                                        if (iHashCode == 1886272738 && str2.equals("pausedDuration")) {
                                            lValueOf = Long.valueOf(bundle3.getLong("pausedDuration"));
                                            z6 = false;
                                        }
                                    } else if (str2.equals("countDown")) {
                                        z3 = bundle3.getBoolean(str2);
                                    }
                                } else if (str2.equals("zeroElapsedRealtime")) {
                                    long j = bundle3.getLong("zeroElapsedRealtime");
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    if (z3) {
                                        lValueOf = Long.valueOf(Math.abs(j - jElapsedRealtime));
                                    } else {
                                        long j2 = jElapsedRealtime - j;
                                        if (j2 < 0) {
                                            j2 = 0;
                                        }
                                        lValueOf = Long.valueOf(j2);
                                    }
                                    z6 = true;
                                }
                            }
                        }
                        z4 = z6;
                    }
                    z2 = z3;
                    z = z4;
                }
                if (lValueOf != null) {
                    String key2 = statusBarNotification.getKey();
                    key2.getClass();
                    String packageName3 = statusBarNotification.getPackageName();
                    packageName3.getClass();
                    PendingIntent pendingIntent2 = statusBarNotification.getNotification().contentIntent;
                    pendingIntent2.getClass();
                    return new sd1(key2, packageName3, pendingIntent2, statusBarNotification.getNotification().when, statusBarNotification.getPostTime(), lValueOf.longValue(), z, z2, arrayList, listD);
                }
            }
        } catch (Throwable unused6) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [kr2] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    public final mw5 q(StatusBarNotification statusBarNotification) {
        ?? arrayList;
        Drawable drawableLoadDrawable;
        Bitmap bitmapL;
        ye yeVar;
        Drawable drawableLoadDrawable2;
        a75 a75Var;
        try {
            Notification notification = statusBarNotification.getNotification();
            Bundle bundle = notification.extras;
            int i = bundle.getInt("android.progressMax", -1);
            int i2 = bundle.getInt("android.progress", -1);
            boolean z = bundle.getBoolean("android.progressIndeterminate", false);
            float f = (i2 < 0 || i <= 0) ? -1.0f : i2 / i;
            Notification.Action[] actionArr = statusBarNotification.getNotification().actions;
            if (actionArr != null) {
                arrayList = new ArrayList();
                for (Notification.Action action : actionArr) {
                    CharSequence charSequence = action.title;
                    String string = charSequence != null ? charSequence.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    PendingIntent pendingIntent = action.actionIntent;
                    if (pendingIntent == null) {
                        a75Var = null;
                    } else {
                        RemoteInput[] remoteInputs = action.getRemoteInputs();
                        a75Var = new a75(string, pendingIntent, remoteInputs != null ? (RemoteInput) bt.x(remoteInputs) : null);
                    }
                    if (a75Var != null) {
                        arrayList.add(a75Var);
                    }
                }
            } else {
                arrayList = 0;
            }
            if (arrayList == 0) {
                arrayList = kr2.U;
            }
            ?? r24 = arrayList;
            if (f == -1.0f || z) {
                if (oz3.d(statusBarNotification.getPackageName(), "com.google.android.apps.maps") && oz3.d(notification.getChannelId(), "1_foreground_1")) {
                    f = 0.0f;
                }
            }
            float f2 = f;
            if (f2 != -1.0f && !z) {
                CharSequence charSequence2 = statusBarNotification.getNotification().extras.getCharSequence("android.shortCriticalText");
                String string2 = charSequence2 != null ? charSequence2.toString() : null;
                String str = string2 == null ? "" : string2;
                Long lC = kaa.c(str);
                String key = statusBarNotification.getKey();
                key.getClass();
                String packageName = statusBarNotification.getPackageName();
                packageName.getClass();
                int id = statusBarNotification.getId();
                long j = notification.when;
                CharSequence charSequence3 = statusBarNotification.getNotification().extras.getCharSequence("android.title");
                String string3 = charSequence3 != null ? charSequence3.toString() : null;
                String str2 = string3 == null ? "" : string3;
                CharSequence charSequence4 = statusBarNotification.getNotification().extras.getCharSequence("android.text");
                String string4 = charSequence4 != null ? charSequence4.toString() : null;
                String str3 = string4 == null ? "" : string4;
                CharSequence charSequence5 = statusBarNotification.getNotification().extras.getCharSequence("android.subText");
                String string5 = charSequence5 != null ? charSequence5.toString() : null;
                String str4 = string5 == null ? "" : string5;
                Icon smallIcon = statusBarNotification.getNotification().getSmallIcon();
                if (smallIcon != null) {
                    try {
                        drawableLoadDrawable = smallIcon.loadDrawable(this);
                    } catch (Throwable unused) {
                        drawableLoadDrawable = null;
                    }
                    if (drawableLoadDrawable == null || (bitmapL = xq7.l(drawableLoadDrawable)) == null) {
                        yeVar = null;
                    } else {
                        if (!k(bitmapL)) {
                            bitmapL = null;
                        }
                        if (bitmapL != null) {
                            yeVar = new ye(bitmapL);
                        } else {
                            yeVar = null;
                        }
                    }
                } else {
                    yeVar = null;
                }
                Icon largeIcon = statusBarNotification.getNotification().getLargeIcon();
                return new mw5(key, packageName, id, str2, str3, str4, str, lC, yeVar, (largeIcon == null || (drawableLoadDrawable2 = largeIcon.loadDrawable(this)) == null) ? null : a6a.d(drawableLoadDrawable2, 256, 128), f2, z, j, notification.contentIntent, r24, 32768);
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x012e  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:164:0x0210 A[PHI: r7
      0x0210: PHI (r7v24 android.net.Uri) = (r7v23 android.net.Uri), (r7v28 android.net.Uri) binds: [B:154:0x01f1, B:162:0x020d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x0220  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[PHI: r11
      0x0037: PHI (r11v62 java.lang.String) = (r11v4 java.lang.String), (r11v65 java.lang.String) binds: [B:23:0x004e, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:170:0x022f  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0260  */
    /* JADX WARN: Code duplicated, block: B:186:0x0265  */
    /* JADX WARN: Code duplicated, block: B:187:0x0269  */
    /* JADX WARN: Code duplicated, block: B:189:0x0278  */
    /* JADX WARN: Code duplicated, block: B:191:0x027c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0285  */
    /* JADX WARN: Code duplicated, block: B:194:0x0291  */
    /* JADX WARN: Code duplicated, block: B:198:0x029a  */
    /* JADX WARN: Code duplicated, block: B:199:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:201:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:205:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:206:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:208:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:210:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:213:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:215:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:218:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:220:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:222:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:224:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:225:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:227:0x0302  */
    /* JADX WARN: Code duplicated, block: B:229:0x030a  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:232:0x030f  */
    /* JADX WARN: Code duplicated, block: B:236:0x031a A[LOOP:6: B:234:0x0314->B:236:0x031a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:240:0x033b  */
    /* JADX WARN: Code duplicated, block: B:242:0x0347  */
    /* JADX WARN: Code duplicated, block: B:243:0x034e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0356  */
    /* JADX WARN: Code duplicated, block: B:249:0x035e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:250:0x0363  */
    /* JADX WARN: Code duplicated, block: B:255:0x0372 A[LOOP:8: B:254:0x0370->B:255:0x0372, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x037e  */
    /* JADX WARN: Code duplicated, block: B:259:0x038f  */
    /* JADX WARN: Code duplicated, block: B:265:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:266:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:271:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:272:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:275:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:310:0x051b  */
    /* JADX WARN: Code duplicated, block: B:319:0x0544  */
    /* JADX WARN: Code duplicated, block: B:322:0x054d  */
    /* JADX WARN: Code duplicated, block: B:323:0x0552  */
    /* JADX WARN: Code duplicated, block: B:326:0x057a  */
    /* JADX WARN: Code duplicated, block: B:357:0x0305 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x0335 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[LOOP:9: B:258:0x038d->B:369:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x02d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0081 A[PHI: r12
      0x0081: PHI (r12v31 java.lang.String) = (r12v4 java.lang.String), (r12v34 java.lang.String) binds: [B:50:0x0098, B:42:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4 A[PHI: r11
      0x00b4: PHI (r11v57 java.lang.String) = (r11v9 java.lang.String), (r11v60 java.lang.String) binds: [B:73:0x00ce, B:61:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Instruction removed from duplicated block: B:208:0x02c1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:220:0x02ec, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v67 */
    /* JADX WARN: Type inference failed for: r11v68 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14, types: [android.app.RemoteInput] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7, types: [ye] */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [ye] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kr2] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v16, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    public final us6 r(StatusBarNotification statusBarNotification, Context context) throws Throwable {
        CharSequence charSequence;
        String string;
        String str;
        CharSequence charSequence2;
        String string2;
        String str2;
        CharSequence charSequence3;
        String string3;
        String str3;
        String string4;
        Throwable th;
        ArrayList arrayList;
        ?? LoadDrawable;
        ?? D;
        Object g66Var;
        ?? r24;
        Parcelable parcelable;
        Bitmap bitmapA;
        Object yeVar;
        Parcelable parcelable2;
        pd4 pd4VarG;
        Bundle bundle;
        ArrayList arrayListD;
        int size;
        int i;
        ?? r6;
        ?? LoadDrawable2;
        Object objD;
        int i2;
        Object parcelable3;
        Object obj;
        Object parcelable4;
        Object obj2;
        Parcelable[] parcelableArray;
        ?? r11;
        ArrayList arrayList2;
        int i3;
        Object obj3;
        ?? arrayList3;
        Iterator it;
        ArrayList arrayList4;
        int size2;
        int i4;
        Object parcelable5;
        Parcelable parcelable6;
        Person person;
        Object icon;
        int i5;
        Object obj4;
        ?? yeVar2;
        String packageName;
        es esVar;
        qq qqVarA;
        Object obj5;
        ?? r22;
        Object g66Var2;
        Long lE;
        long postTime;
        Bitmap bitmapA2;
        float f;
        Object next;
        Object obj6;
        char c;
        float f2;
        Person person2;
        Object objD2;
        Icon icon2;
        ?? LoadDrawable3;
        Object a75Var;
        CharSequence charSequence4;
        CharSequence charSequence5;
        CharSequence charSequence6;
        statusBarNotification.getClass();
        Notification notification = statusBarNotification.getNotification();
        Bundle bundle2 = notification.extras;
        Throwable th2 = null;
        if (bundle2 == null) {
            return null;
        }
        PendingIntent pendingIntent = notification.contentIntent;
        Bundle bundleF = f(notification);
        if (bundleF == null || (charSequence6 = bundleF.getCharSequence("sender")) == null || (string = charSequence6.toString()) == null) {
            charSequence = bundle2.getCharSequence("android.title");
            if (charSequence == null) {
                charSequence = bundle2.getCharSequence("android.conversationTitle");
            }
            if (charSequence != null) {
                string = charSequence.toString();
            } else {
                string = null;
            }
            if (string == null) {
                str = "";
            } else {
                str = string;
            }
        } else {
            if (r27.G(string)) {
                string = null;
            }
            if (string != null) {
                str = string;
            } else {
                charSequence = bundle2.getCharSequence("android.title");
                if (charSequence == null) {
                    charSequence = bundle2.getCharSequence("android.conversationTitle");
                }
                if (charSequence != null) {
                    string = charSequence.toString();
                } else {
                    string = null;
                }
                if (string == null) {
                    str = "";
                } else {
                    str = string;
                }
            }
        }
        CharSequence charSequence7 = bundle2.getCharSequence("android.conversationTitle");
        String string5 = charSequence7 != null ? charSequence7.toString() : null;
        String str4 = string5 == null ? "" : string5;
        if (bundleF == null || (charSequence5 = bundleF.getCharSequence("text")) == null || (string2 = charSequence5.toString()) == null) {
            charSequence2 = bundle2.getCharSequence("android.text");
            if (charSequence2 == null) {
                charSequence2 = bundle2.getCharSequence("android.bigText");
            }
            if (charSequence2 != null) {
                string2 = charSequence2.toString();
            } else {
                string2 = null;
            }
            if (string2 == null) {
                str2 = "";
            } else {
                str2 = string2;
            }
        } else {
            if (r27.G(string2)) {
                string2 = null;
            }
            if (string2 != null) {
                str2 = string2;
            } else {
                charSequence2 = bundle2.getCharSequence("android.text");
                if (charSequence2 == null) {
                    charSequence2 = bundle2.getCharSequence("android.bigText");
                }
                if (charSequence2 != null) {
                    string2 = charSequence2.toString();
                } else {
                    string2 = null;
                }
                if (string2 == null) {
                    str2 = "";
                } else {
                    str2 = string2;
                }
            }
        }
        if (bundleF == null || (charSequence4 = bundleF.getCharSequence("text")) == null || (string3 = charSequence4.toString()) == null) {
            charSequence3 = bundle2.getCharSequence("android.bigText");
            if (charSequence3 != null || (string4 = charSequence3.toString()) == null) {
                string3 = null;
            } else {
                if (r27.G(string4)) {
                    string4 = null;
                }
                string3 = string4;
            }
            if (string3 == null) {
                str3 = str2;
            } else {
                str3 = string3;
            }
        } else {
            if (r27.G(string3)) {
                string3 = null;
            }
            if (string3 != null) {
                str3 = string3;
            } else {
                charSequence3 = bundle2.getCharSequence("android.bigText");
                if (charSequence3 != null) {
                    string3 = null;
                } else {
                    string3 = null;
                }
                if (string3 == null) {
                    str3 = str2;
                } else {
                    str3 = string3;
                }
            }
        }
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            arrayList = new ArrayList();
            int length = actionArr.length;
            int i6 = 0;
            while (i6 < length) {
                Notification.Action action = actionArr[i6];
                CharSequence charSequence8 = action.title;
                ?? string6 = charSequence8 != null ? charSequence8.toString() : th2;
                if (string6 == 0) {
                    string6 = "";
                }
                Throwable th3 = th2;
                PendingIntent pendingIntent2 = action.actionIntent;
                if (pendingIntent2 == null) {
                    a75Var = th3;
                } else {
                    RemoteInput[] remoteInputs = action.getRemoteInputs();
                    a75Var = new a75(string6, pendingIntent2, remoteInputs != null ? (RemoteInput) bt.x(remoteInputs) : th3);
                }
                if (a75Var != null) {
                    arrayList.add(a75Var);
                }
                i6++;
                th2 = th3;
            }
            th = th2;
        } else {
            th = null;
            arrayList = null;
        }
        ?? r5 = kr2.U;
        ?? r26 = arrayList == null ? r5 : arrayList;
        Bundle bundle3 = notification.extras;
        char c2 = 1;
        if (bundle3 != null) {
            int i7 = Build.VERSION.SDK_INT;
            Bitmap bitmap = i7 >= 33 ? (Bitmap) bundle3.getParcelable("android.picture", Bitmap.class) : (Bitmap) bundle3.getParcelable("android.picture");
            if (bitmap != null) {
                float fMax = 720.0f / Math.max(bitmap.getWidth(), bitmap.getHeight());
                D = bitmap;
                if (fMax < 1.0f) {
                    try {
                        int i8 = ln4.i(bitmap.getWidth() * fMax);
                        if (i8 < 1) {
                            i8 = 1;
                        }
                        int i9 = ln4.i(bitmap.getHeight() * fMax);
                        if (i9 < 1) {
                            i9 = 1;
                        }
                        g66Var = Bitmap.createScaledBitmap(bitmap, i8, i9, true);
                        g66Var.getClass();
                    } catch (Throwable th4) {
                        g66Var = new g66(th4);
                    }
                    Object obj7 = bitmap;
                    if (!(g66Var instanceof g66)) {
                        obj7 = g66Var;
                    }
                    D = (Bitmap) obj7;
                }
            } else {
                Icon icon3 = i7 >= 33 ? (Icon) bundle3.getParcelable("android.pictureIcon", Icon.class) : (Icon) bundle3.getParcelable("android.pictureIcon");
                if (icon3 != null) {
                    try {
                        LoadDrawable = icon3.loadDrawable(context);
                    } catch (Throwable unused) {
                        LoadDrawable = th;
                    }
                    if (LoadDrawable != 0) {
                        D = a6a.d(LoadDrawable, 720, 96);
                    } else {
                        D = th;
                    }
                } else {
                    D = th;
                }
            }
        } else {
            D = th;
        }
        if (D == 0) {
            if (bundleF != null) {
                String string7 = bundleF.getString("type");
                if (string7 == null || y27.t(string7, "image/", false)) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 33) {
                        parcelable = (Parcelable) bundleF.getParcelable("uri", Uri.class);
                    } else {
                        Object parcelable7 = bundleF.getParcelable("uri");
                        if (!(parcelable7 instanceof Uri)) {
                            parcelable7 = th;
                        }
                        parcelable = (Uri) parcelable7;
                    }
                    Uri uri = (Uri) parcelable;
                    if (uri != null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        contentResolver.getClass();
                        bitmapA = a6a.a(contentResolver, uri, 720, false);
                        if (bitmapA != null) {
                            yeVar = new ye(bitmapA);
                        } else {
                            yeVar = th;
                        }
                    } else {
                        if (i10 >= 33) {
                            parcelable2 = (Parcelable) bundleF.getParcelable("dataUri", Uri.class);
                        } else {
                            Object parcelable8 = bundleF.getParcelable("dataUri");
                            if (!(parcelable8 instanceof Uri)) {
                                parcelable8 = th;
                            }
                            parcelable2 = (Uri) parcelable8;
                        }
                        uri = (Uri) parcelable2;
                        if (uri == null) {
                            yeVar = th;
                        } else {
                            ContentResolver contentResolver2 = context.getContentResolver();
                            contentResolver2.getClass();
                            bitmapA = a6a.a(contentResolver2, uri, 720, false);
                            if (bitmapA != null) {
                                yeVar = new ye(bitmapA);
                            } else {
                                yeVar = th;
                            }
                        }
                    }
                } else {
                    yeVar = th;
                }
            } else {
                r24 = th;
            }
            if (bundleF == null) {
                pd4VarG = qz8.g();
                pd4VarG.add(notification.getLargeIcon());
                bundle = notification.extras;
                if (bundle != null) {
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 33) {
                        obj = (Parcelable) bundle.getParcelable("android.largeIcon", Icon.class);
                    } else {
                        parcelable3 = bundle.getParcelable("android.largeIcon");
                        if (!(parcelable3 instanceof Icon)) {
                            parcelable3 = th;
                        }
                        obj = (Icon) parcelable3;
                    }
                    pd4VarG.add(obj);
                    if (i2 >= 33) {
                        obj2 = (Parcelable) bundle.getParcelable("android.pictureIcon", Icon.class);
                    } else {
                        parcelable4 = bundle.getParcelable("android.pictureIcon");
                        if (!(parcelable4 instanceof Icon)) {
                            parcelable4 = th;
                        }
                        obj2 = (Icon) parcelable4;
                    }
                    pd4VarG.add(obj2);
                    if (i2 >= 33) {
                        r11 = (Parcelable[]) bundle.getParcelableArray("android.people.list", Parcelable.class);
                    } else {
                        parcelableArray = bundle.getParcelableArray("android.people.list");
                        if (parcelableArray != null) {
                            arrayList2 = new ArrayList();
                            for (Parcelable parcelable9 : parcelableArray) {
                                if (parcelable9 == null) {
                                    obj3 = th;
                                } else {
                                    obj3 = parcelable9;
                                }
                                if (obj3 != null) {
                                    arrayList2.add(obj3);
                                }
                            }
                            r11 = (Parcelable[]) arrayList2.toArray(new Parcelable[0]);
                        } else {
                            r11 = th;
                        }
                    }
                    if (r11 != 0) {
                        arrayList3 = new ArrayList();
                        for (?? r15 : r11) {
                            if (r15 instanceof Person) {
                                obj4 = (Person) r15;
                            } else {
                                obj4 = th;
                            }
                            if (obj4 != null) {
                                arrayList3.add(obj4);
                            }
                        }
                    } else {
                        arrayList3 = th;
                    }
                    if (arrayList3 != 0) {
                        r5 = arrayList3;
                    }
                    it = r5.iterator();
                    while (it.hasNext()) {
                        pd4VarG.add(((Person) it.next()).getIcon());
                    }
                    List<Bundle> listG = g(bundle);
                    arrayList4 = new ArrayList();
                    for (Bundle bundle4 : listG) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            parcelable6 = (Parcelable) bundle4.getParcelable("sender_person", Person.class);
                        } else {
                            parcelable5 = bundle4.getParcelable("sender_person");
                            if (!(parcelable5 instanceof Person)) {
                                parcelable5 = th;
                            }
                            parcelable6 = (Person) parcelable5;
                        }
                        person = (Person) parcelable6;
                        if (person != null) {
                            icon = person.getIcon();
                        } else {
                            icon = th;
                        }
                        if (icon != null) {
                            arrayList4.add(icon);
                        }
                    }
                    size2 = arrayList4.size();
                    i4 = 0;
                    while (i4 < size2) {
                        Object obj8 = arrayList4.get(i4);
                        i4++;
                        pd4VarG.add((Icon) obj8);
                    }
                } else {
                    c2 = 1;
                }
                arrayListD = df1.D(qz8.f(pd4VarG));
                size = arrayListD.size();
                i = 0;
                while (true) {
                    if (i < size) {
                        r6 = th;
                        break;
                    }
                    Object obj9 = arrayListD.get(i);
                    i++;
                    try {
                        LoadDrawable2 = ((Icon) obj9).loadDrawable(context);
                    } catch (Throwable unused2) {
                        LoadDrawable2 = th;
                    }
                    if (LoadDrawable2 != 0) {
                        objD = a6a.d(LoadDrawable2, 256, 96);
                    } else {
                        objD = th;
                    }
                    if (objD != null) {
                        r6 = objD;
                        break;
                    }
                }
            } else {
                person2 = (Person) bundleF.getParcelable("sender_person");
                if (person2 == null && (person2 = (Person) bundleF.getParcelable("person")) == null) {
                    person2 = (Person) bundleF.getParcelable("sender");
                }
                if (person2 != null || (icon2 = person2.getIcon()) == null) {
                    objD2 = th;
                } else {
                    try {
                        LoadDrawable3 = icon2.loadDrawable(context);
                    } catch (Throwable unused3) {
                        LoadDrawable3 = th;
                    }
                    if (LoadDrawable3 != 0) {
                        objD2 = a6a.d(LoadDrawable3, 256, 96);
                    } else {
                        objD2 = th;
                    }
                }
                if (objD2 == null) {
                    pd4VarG = qz8.g();
                    pd4VarG.add(notification.getLargeIcon());
                    bundle = notification.extras;
                    if (bundle != null) {
                        i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 33) {
                            obj = (Parcelable) bundle.getParcelable("android.largeIcon", Icon.class);
                        } else {
                            parcelable3 = bundle.getParcelable("android.largeIcon");
                            if (!(parcelable3 instanceof Icon)) {
                                parcelable3 = th;
                            }
                            obj = (Icon) parcelable3;
                        }
                        pd4VarG.add(obj);
                        if (i2 >= 33) {
                            obj2 = (Parcelable) bundle.getParcelable("android.pictureIcon", Icon.class);
                        } else {
                            parcelable4 = bundle.getParcelable("android.pictureIcon");
                            if (!(parcelable4 instanceof Icon)) {
                                parcelable4 = th;
                            }
                            obj2 = (Icon) parcelable4;
                        }
                        pd4VarG.add(obj2);
                        if (i2 >= 33) {
                            r11 = (Parcelable[]) bundle.getParcelableArray("android.people.list", Parcelable.class);
                        } else {
                            parcelableArray = bundle.getParcelableArray("android.people.list");
                            if (parcelableArray != null) {
                                arrayList2 = new ArrayList();
                                while (i3 < r14) {
                                    if (parcelable9 == null) {
                                        obj3 = th;
                                    } else {
                                        obj3 = parcelable9;
                                    }
                                    if (obj3 != null) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                r11 = (Parcelable[]) arrayList2.toArray(new Parcelable[0]);
                            } else {
                                r11 = th;
                            }
                        }
                        if (r11 != 0) {
                            arrayList3 = new ArrayList();
                            while (i5 < r12) {
                                if (r15 instanceof Person) {
                                    obj4 = (Person) r15;
                                } else {
                                    obj4 = th;
                                }
                                if (obj4 != null) {
                                    arrayList3.add(obj4);
                                }
                            }
                        } else {
                            arrayList3 = th;
                        }
                        if (arrayList3 != 0) {
                            r5 = arrayList3;
                        }
                        it = r5.iterator();
                        while (it.hasNext()) {
                            pd4VarG.add(((Person) it.next()).getIcon());
                        }
                        List<Bundle> listG2 = g(bundle);
                        arrayList4 = new ArrayList();
                        while (r0.hasNext()) {
                            if (Build.VERSION.SDK_INT >= 33) {
                                parcelable6 = (Parcelable) bundle4.getParcelable("sender_person", Person.class);
                            } else {
                                parcelable5 = bundle4.getParcelable("sender_person");
                                if (!(parcelable5 instanceof Person)) {
                                    parcelable5 = th;
                                }
                                parcelable6 = (Person) parcelable5;
                            }
                            person = (Person) parcelable6;
                            if (person != null) {
                                icon = person.getIcon();
                            } else {
                                icon = th;
                            }
                            if (icon != null) {
                                arrayList4.add(icon);
                            }
                        }
                        size2 = arrayList4.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj10 = arrayList4.get(i4);
                            i4++;
                            pd4VarG.add((Icon) obj10);
                        }
                    } else {
                        c2 = 1;
                    }
                    arrayListD = df1.D(qz8.f(pd4VarG));
                    size = arrayListD.size();
                    i = 0;
                    while (true) {
                        if (i < size) {
                            r6 = th;
                            break;
                        }
                        Object obj11 = arrayListD.get(i);
                        i++;
                        LoadDrawable2 = ((Icon) obj11).loadDrawable(context);
                        if (LoadDrawable2 != 0) {
                            objD = a6a.d(LoadDrawable2, 256, 96);
                        } else {
                            objD = th;
                        }
                        if (objD != null) {
                            r6 = objD;
                            break;
                        }
                    }
                } else {
                    c2 = 1;
                    r6 = objD2;
                }
            }
            if (r6 != 0) {
                yeVar2 = new ye(r6);
            } else {
                yeVar2 = th;
            }
            packageName = statusBarNotification.getPackageName();
            packageName.getClass();
            esVar = this.d0;
            if (esVar != null) {
                oz3.i("appsUtil");
                throw th;
            }
            qqVarA = esVar.a(packageName);
            if (qqVarA != null || (bitmapA2 = g2a.a(qqVarA.b)) == null) {
                obj5 = th;
                r22 = obj5;
            } else {
                vq2 vq2Var = new vq2(bitmapA2);
                vq2Var.a = 48;
                gh5 gh5VarA = vq2Var.a();
                List listW = bt.w(new fh5[]{gh5VarA.A(k87.e), gh5VarA.A(k87.d), gh5VarA.A(k87.g), gh5VarA.A(k87.h), gh5VarA.A(k87.f), gh5VarA.A(k87.i), (fh5) gh5VarA.Y});
                ArrayList arrayList5 = new ArrayList(ye1.r(listW, 10));
                ArrayList arrayList6 = (ArrayList) listW;
                int size3 = arrayList6.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj12 = arrayList6.get(i11);
                    i11++;
                    arrayList5.add(Integer.valueOf(((fh5) obj12).d));
                }
                List listM0 = df1.m0(df1.q0(arrayList5));
                Iterator it2 = listM0.iterator();
                do {
                    f = 0.18f;
                    if (!it2.hasNext()) {
                        next = th;
                        break;
                    }
                    next = it2.next();
                } while (xq7.J(((Number) next).intValue()) <= 0.18f);
                Integer num = (Integer) next;
                ArrayList arrayList7 = new ArrayList();
                for (Object obj13 : listM0) {
                    int iIntValue = ((Number) obj13).intValue();
                    if (num == null || iIntValue != num.intValue()) {
                        arrayList7.add(obj13);
                    }
                }
                int size4 = arrayList7.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size4) {
                        obj6 = th;
                        break;
                    }
                    Object obj14 = arrayList7.get(i12);
                    i12++;
                    int iIntValue2 = ((Number) obj14).intValue();
                    if (xq7.J(iIntValue2) > 0.22f && num != null) {
                        c = c2;
                        int iIntValue3 = num.intValue();
                        f2 = f;
                        float[] fArr = new float[3];
                        float[] fArr2 = new float[3];
                        ng1.f(iIntValue2, fArr);
                        ng1.f(iIntValue3, fArr2);
                        float fAbs = Math.abs(fArr[0] - fArr2[0]);
                        if ((Math.abs(fArr[2] - fArr2[2]) * 0.15f) + (Math.abs(fArr[c] - fArr2[c]) * 0.25f) + ((Math.min(fAbs, 360.0f - fAbs) / 360.0f) * 0.6f) > f2) {
                            obj6 = obj14;
                            break;
                        }
                    } else {
                        c = c2;
                        f2 = f;
                    }
                    c2 = c;
                    f = f2;
                    size4 = size4;
                }
                r22 = (Integer) obj6;
                obj5 = num;
            }
            String key = statusBarNotification.getKey();
            key.getClass();
            try {
                PackageManager packageManager = context.getPackageManager();
                g66Var2 = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
            } catch (Throwable th5) {
                g66Var2 = new g66(th5);
            }
            String str5 = (String) (g66Var2 instanceof g66 ? "" : g66Var2);
            lE = e(notification);
            if (lE != null) {
                postTime = lE.longValue();
            } else {
                postTime = statusBarNotification.getPostTime();
            }
            return new us6(key, packageName, str5, pendingIntent, postTime, notification.when, statusBarNotification.getPostTime(), str, str4, str2, str3, obj5, r22, yeVar2, r24, qqVarA, r26, null, new e5(26, this, pendingIntent, statusBarNotification), new zy2(28, this, statusBarNotification));
        }
        yeVar = new ye(D);
        r24 = yeVar;
        if (bundleF == null) {
            pd4VarG = qz8.g();
            pd4VarG.add(notification.getLargeIcon());
            bundle = notification.extras;
            if (bundle != null) {
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33) {
                    obj = (Parcelable) bundle.getParcelable("android.largeIcon", Icon.class);
                } else {
                    parcelable3 = bundle.getParcelable("android.largeIcon");
                    if (!(parcelable3 instanceof Icon)) {
                        parcelable3 = th;
                    }
                    obj = (Icon) parcelable3;
                }
                pd4VarG.add(obj);
                if (i2 >= 33) {
                    obj2 = (Parcelable) bundle.getParcelable("android.pictureIcon", Icon.class);
                } else {
                    parcelable4 = bundle.getParcelable("android.pictureIcon");
                    if (!(parcelable4 instanceof Icon)) {
                        parcelable4 = th;
                    }
                    obj2 = (Icon) parcelable4;
                }
                pd4VarG.add(obj2);
                if (i2 >= 33) {
                    r11 = (Parcelable[]) bundle.getParcelableArray("android.people.list", Parcelable.class);
                } else {
                    parcelableArray = bundle.getParcelableArray("android.people.list");
                    if (parcelableArray != null) {
                        arrayList2 = new ArrayList();
                        while (i3 < r14) {
                            if (parcelable9 == null) {
                                obj3 = th;
                            } else {
                                obj3 = parcelable9;
                            }
                            if (obj3 != null) {
                                arrayList2.add(obj3);
                            }
                        }
                        r11 = (Parcelable[]) arrayList2.toArray(new Parcelable[0]);
                    } else {
                        r11 = th;
                    }
                }
                if (r11 != 0) {
                    arrayList3 = new ArrayList();
                    while (i5 < r12) {
                        if (r15 instanceof Person) {
                            obj4 = (Person) r15;
                        } else {
                            obj4 = th;
                        }
                        if (obj4 != null) {
                            arrayList3.add(obj4);
                        }
                    }
                } else {
                    arrayList3 = th;
                }
                if (arrayList3 != 0) {
                    r5 = arrayList3;
                }
                it = r5.iterator();
                while (it.hasNext()) {
                    pd4VarG.add(((Person) it.next()).getIcon());
                }
                List<Bundle> listG3 = g(bundle);
                arrayList4 = new ArrayList();
                while (r0.hasNext()) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        parcelable6 = (Parcelable) bundle4.getParcelable("sender_person", Person.class);
                    } else {
                        parcelable5 = bundle4.getParcelable("sender_person");
                        if (!(parcelable5 instanceof Person)) {
                            parcelable5 = th;
                        }
                        parcelable6 = (Person) parcelable5;
                    }
                    person = (Person) parcelable6;
                    if (person != null) {
                        icon = person.getIcon();
                    } else {
                        icon = th;
                    }
                    if (icon != null) {
                        arrayList4.add(icon);
                    }
                }
                size2 = arrayList4.size();
                i4 = 0;
                while (i4 < size2) {
                    Object obj15 = arrayList4.get(i4);
                    i4++;
                    pd4VarG.add((Icon) obj15);
                }
            } else {
                c2 = 1;
            }
            arrayListD = df1.D(qz8.f(pd4VarG));
            size = arrayListD.size();
            i = 0;
            while (true) {
                if (i < size) {
                    r6 = th;
                    break;
                }
                Object obj16 = arrayListD.get(i);
                i++;
                LoadDrawable2 = ((Icon) obj16).loadDrawable(context);
                if (LoadDrawable2 != 0) {
                    objD = a6a.d(LoadDrawable2, 256, 96);
                } else {
                    objD = th;
                }
                if (objD != null) {
                    r6 = objD;
                    break;
                }
            }
        } else {
            person2 = (Person) bundleF.getParcelable("sender_person");
            if (person2 == null) {
                person2 = (Person) bundleF.getParcelable("sender");
            }
            if (person2 != null) {
                objD2 = th;
            } else {
                objD2 = th;
            }
            if (objD2 == null) {
                pd4VarG = qz8.g();
                pd4VarG.add(notification.getLargeIcon());
                bundle = notification.extras;
                if (bundle != null) {
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 33) {
                        obj = (Parcelable) bundle.getParcelable("android.largeIcon", Icon.class);
                    } else {
                        parcelable3 = bundle.getParcelable("android.largeIcon");
                        if (!(parcelable3 instanceof Icon)) {
                            parcelable3 = th;
                        }
                        obj = (Icon) parcelable3;
                    }
                    pd4VarG.add(obj);
                    if (i2 >= 33) {
                        obj2 = (Parcelable) bundle.getParcelable("android.pictureIcon", Icon.class);
                    } else {
                        parcelable4 = bundle.getParcelable("android.pictureIcon");
                        if (!(parcelable4 instanceof Icon)) {
                            parcelable4 = th;
                        }
                        obj2 = (Icon) parcelable4;
                    }
                    pd4VarG.add(obj2);
                    if (i2 >= 33) {
                        r11 = (Parcelable[]) bundle.getParcelableArray("android.people.list", Parcelable.class);
                    } else {
                        parcelableArray = bundle.getParcelableArray("android.people.list");
                        if (parcelableArray != null) {
                            arrayList2 = new ArrayList();
                            while (i3 < r14) {
                                if (parcelable9 == null) {
                                    obj3 = th;
                                } else {
                                    obj3 = parcelable9;
                                }
                                if (obj3 != null) {
                                    arrayList2.add(obj3);
                                }
                            }
                            r11 = (Parcelable[]) arrayList2.toArray(new Parcelable[0]);
                        } else {
                            r11 = th;
                        }
                    }
                    if (r11 != 0) {
                        arrayList3 = new ArrayList();
                        while (i5 < r12) {
                            if (r15 instanceof Person) {
                                obj4 = (Person) r15;
                            } else {
                                obj4 = th;
                            }
                            if (obj4 != null) {
                                arrayList3.add(obj4);
                            }
                        }
                    } else {
                        arrayList3 = th;
                    }
                    if (arrayList3 != 0) {
                        r5 = arrayList3;
                    }
                    it = r5.iterator();
                    while (it.hasNext()) {
                        pd4VarG.add(((Person) it.next()).getIcon());
                    }
                    List<Bundle> listG4 = g(bundle);
                    arrayList4 = new ArrayList();
                    while (r0.hasNext()) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            parcelable6 = (Parcelable) bundle4.getParcelable("sender_person", Person.class);
                        } else {
                            parcelable5 = bundle4.getParcelable("sender_person");
                            if (!(parcelable5 instanceof Person)) {
                                parcelable5 = th;
                            }
                            parcelable6 = (Person) parcelable5;
                        }
                        person = (Person) parcelable6;
                        if (person != null) {
                            icon = person.getIcon();
                        } else {
                            icon = th;
                        }
                        if (icon != null) {
                            arrayList4.add(icon);
                        }
                    }
                    size2 = arrayList4.size();
                    i4 = 0;
                    while (i4 < size2) {
                        Object obj17 = arrayList4.get(i4);
                        i4++;
                        pd4VarG.add((Icon) obj17);
                    }
                } else {
                    c2 = 1;
                }
                arrayListD = df1.D(qz8.f(pd4VarG));
                size = arrayListD.size();
                i = 0;
                while (true) {
                    if (i < size) {
                        r6 = th;
                        break;
                    }
                    Object obj18 = arrayListD.get(i);
                    i++;
                    LoadDrawable2 = ((Icon) obj18).loadDrawable(context);
                    if (LoadDrawable2 != 0) {
                        objD = a6a.d(LoadDrawable2, 256, 96);
                    } else {
                        objD = th;
                    }
                    if (objD != null) {
                        r6 = objD;
                        break;
                    }
                }
            } else {
                c2 = 1;
                r6 = objD2;
            }
        }
        if (r6 != 0) {
            yeVar2 = new ye(r6);
        } else {
            yeVar2 = th;
        }
        packageName = statusBarNotification.getPackageName();
        packageName.getClass();
        esVar = this.d0;
        if (esVar != null) {
            oz3.i("appsUtil");
            throw th;
        }
        qqVarA = esVar.a(packageName);
        if (qqVarA != null) {
            obj5 = th;
            r22 = obj5;
        } else {
            obj5 = th;
            r22 = obj5;
        }
        String key2 = statusBarNotification.getKey();
        key2.getClass();
        PackageManager packageManager2 = context.getPackageManager();
        g66Var2 = packageManager2.getApplicationLabel(packageManager2.getApplicationInfo(packageName, 0)).toString();
        String str6 = (String) (g66Var2 instanceof g66 ? "" : g66Var2);
        lE = e(notification);
        if (lE != null) {
            postTime = lE.longValue();
        } else {
            postTime = statusBarNotification.getPostTime();
        }
        return new us6(key2, packageName, str6, pendingIntent, postTime, notification.when, statusBarNotification.getPostTime(), str, str4, str2, str3, obj5, r22, yeVar2, r24, qqVarA, r26, null, new e5(26, this, pendingIntent, statusBarNotification), new zy2(28, this, statusBarNotification));
    }
}
