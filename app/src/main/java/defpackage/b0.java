package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.ServiceConnection;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.view.ActionMode;
import android.view.Choreographer;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ b0(xq6 xq6Var, int i, int i2) {
        this.U = 26;
        this.V = xq6Var;
    }

    private final void a() {
        yr3 yr3Var = (yr3) this.V;
        synchronized (yr3Var.q0) {
            try {
                yr3Var.s0 = null;
                us3 us3Var = yr3Var.r0;
                if (us3Var != null) {
                    yr3Var.r0 = null;
                    yr3Var.f(us3Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        kk0 kk0Var = (kk0) this.V;
        if (((ml0) kk0Var.d) != null) {
            kk0Var.g();
            xb4 xb4Var = (xb4) kk0Var.e;
            xb4Var.getClass();
            Set<tw> setKeySet = (HashSet) kk0Var.h;
            synchronized (xb4Var.a) {
                if (setKeySet == null) {
                    try {
                        setKeySet = xb4Var.b.keySet();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (tw twVar : setKeySet) {
                    if (xb4Var.b.containsKey(twVar)) {
                        xb4Var.k((tb4) xb4Var.b.get(twVar));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:153:0x0238  */
    /* JADX WARN: Code duplicated, block: B:162:0x025c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0264  */
    /* JADX WARN: Code duplicated, block: B:165:0x0273  */
    /* JADX WARN: Code duplicated, block: B:167:0x0279  */
    /* JADX WARN: Code duplicated, block: B:170:0x0289  */
    /* JADX WARN: Code duplicated, block: B:172:0x028d  */
    /* JADX WARN: Code duplicated, block: B:175:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:187:0x034a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0360  */
    /* JADX WARN: Code duplicated, block: B:193:0x0372  */
    /* JADX WARN: Code duplicated, block: B:195:0x0378 A[LOOP:3: B:191:0x036c->B:195:0x0378, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x0391  */
    /* JADX WARN: Code duplicated, block: B:201:0x0397  */
    /* JADX WARN: Code duplicated, block: B:243:0x047e  */
    /* JADX WARN: Code duplicated, block: B:301:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x039a A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        uc ucVar;
        ArrayList arrayList;
        int i;
        long j;
        long j2;
        float f;
        long j3;
        long j4;
        boolean z;
        float f2;
        vy6 vy6Var;
        float f3;
        float f4;
        float f5;
        vy6 vy6Var2;
        long j5;
        boolean z2;
        ArrayList arrayList2;
        tl tlVarA;
        ArrayList arrayList3;
        int iIndexOf;
        int i2;
        int size;
        rp1 rp1Var = null;
        boolean z3 = false;
        switch (this.U) {
            case 0:
                ((c0) this.V).b();
                return;
            case 1:
                bd bdVar = (bd) this.V;
                Trace.beginSection("Compose:semantics:measureAndLayout");
                try {
                    bdVar.X.q(true);
                    Trace.endSection();
                    Trace.beginSection("Compose:semantics:checkForSemanticsChanges");
                    try {
                        bdVar.i();
                        Trace.endSection();
                        bdVar.C0 = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 2:
                md mdVar = (md) this.V;
                boolean zD = mdVar.d();
                uc ucVar2 = mdVar.U;
                if (zD) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        ucVar2.q(true);
                        lx4 lx4Var = mdVar.e0;
                        int[] iArr = lx4Var.b;
                        long[] jArr = lx4Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j6 = jArr[i3];
                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    long j7 = j6;
                                    int i5 = 0;
                                    while (i5 < i4) {
                                        if ((255 & j7) < 128) {
                                            int i6 = iArr[(i3 << 3) + i5];
                                            if (!mdVar.c().a(i6)) {
                                                mdVar.X.add(new yn1(i6, mdVar.d0, zn1.V, null));
                                                mdVar.b0.c(mm7.a);
                                            }
                                        }
                                        j7 >>= 8;
                                        i5++;
                                        ucVar2 = ucVar2;
                                    }
                                    ucVar = ucVar2;
                                    if (i4 == 8) {
                                    }
                                } else {
                                    ucVar = ucVar2;
                                }
                                if (i3 != length) {
                                    i3++;
                                    ucVar2 = ucVar;
                                }
                            }
                        } else {
                            ucVar = ucVar2;
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            mdVar.f(ucVar.getSemanticsOwner().a(), mdVar.f0);
                            Trace.endSection();
                            mdVar.b(mdVar.c());
                            mdVar.i();
                            mdVar.g0 = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                return;
            case 3:
                ActionMode actionMode = ((ph) this.V).h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case 4:
                tl tlVar = (tl) ((tl) this.V).c.V;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList4 = tlVar.b;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i7 = 0;
                while (i7 < arrayList4.size()) {
                    uy6 uy6Var = (uy6) arrayList4.get(i7);
                    if (uy6Var == null) {
                        arrayList4 = arrayList4;
                        j5 = jUptimeMillis2;
                    } else {
                        rs6 rs6Var = tlVar.a;
                        Long l = (Long) rs6Var.get(uy6Var);
                        if (l == null) {
                            j = uy6Var.f;
                            if (j == 0) {
                                uy6Var.f = jUptimeMillis;
                                uy6Var.b(uy6Var.b);
                                arrayList4 = arrayList4;
                                j5 = jUptimeMillis2;
                            } else {
                                j2 = jUptimeMillis - j;
                                uy6Var.f = jUptimeMillis;
                                f = uy6.a().g;
                                if (f == 0.0f) {
                                    j3 = 2147483647L;
                                } else {
                                    j3 = (long) (j2 / f);
                                }
                                j4 = j3;
                                z = uy6Var.l;
                                f2 = uy6Var.k;
                                if (z) {
                                    if (f2 != Float.MAX_VALUE) {
                                        uy6Var.j.i = f2;
                                        uy6Var.k = Float.MAX_VALUE;
                                    }
                                    uy6Var.b = (float) uy6Var.j.i;
                                    uy6Var.a = 0.0f;
                                    uy6Var.l = z3;
                                    arrayList4 = arrayList4;
                                    j5 = jUptimeMillis2;
                                } else {
                                    vy6Var = uy6Var.j;
                                    f3 = uy6Var.b;
                                    f4 = uy6Var.a;
                                    if (f2 != Float.MAX_VALUE) {
                                        long j8 = j4 / 2;
                                        vr vrVarA = vy6Var.a(f3, f4, j8);
                                        vy6 vy6Var3 = uy6Var.j;
                                        vy6Var3.i = uy6Var.k;
                                        uy6Var.k = Float.MAX_VALUE;
                                        vr vrVarA2 = vy6Var3.a(vrVarA.U, vrVarA.V, j8);
                                        uy6Var.b = vrVarA2.U;
                                        uy6Var.a = vrVarA2.V;
                                    } else {
                                        vr vrVarA3 = vy6Var.a(f3, f4, j4);
                                        uy6Var.b = vrVarA3.U;
                                        uy6Var.a = vrVarA3.V;
                                    }
                                    float fMax = Math.max(uy6Var.b, -3.4028235E38f);
                                    uy6Var.b = fMax;
                                    float fMin = Math.min(fMax, Float.MAX_VALUE);
                                    uy6Var.b = fMin;
                                    f5 = uy6Var.a;
                                    vy6Var2 = uy6Var.j;
                                    vy6Var2.getClass();
                                    j5 = jUptimeMillis2;
                                    if (Math.abs(f5) < vy6Var2.e) {
                                    }
                                    z2 = false;
                                    float fMin2 = Math.min(uy6Var.b, Float.MAX_VALUE);
                                    uy6Var.b = fMin2;
                                    float fMax2 = Math.max(fMin2, -3.4028235E38f);
                                    uy6Var.b = fMax2;
                                    uy6Var.b(fMax2);
                                    if (z2) {
                                        arrayList2 = uy6Var.h;
                                        uy6Var.e = false;
                                        tlVarA = uy6.a();
                                        tlVarA.a.remove(uy6Var);
                                        arrayList3 = tlVarA.b;
                                        iIndexOf = arrayList3.indexOf(uy6Var);
                                        if (iIndexOf >= 0) {
                                            arrayList3.set(iIndexOf, null);
                                            tlVarA.f = true;
                                        }
                                        uy6Var.f = 0L;
                                        for (i2 = 0; i2 < arrayList2.size(); i2++) {
                                            if (arrayList2.get(i2) == null) {
                                                arrayList2.get(i2).getClass();
                                                e83.s();
                                                return;
                                            }
                                        }
                                        for (size = arrayList2.size() - 1; size >= 0; size--) {
                                            if (arrayList2.get(size) == null) {
                                                arrayList2.remove(size);
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                z2 = true;
                                float fMin3 = Math.min(uy6Var.b, Float.MAX_VALUE);
                                uy6Var.b = fMin3;
                                float fMax3 = Math.max(fMin3, -3.4028235E38f);
                                uy6Var.b = fMax3;
                                uy6Var.b(fMax3);
                                if (z2) {
                                    arrayList2 = uy6Var.h;
                                    uy6Var.e = false;
                                    tlVarA = uy6.a();
                                    tlVarA.a.remove(uy6Var);
                                    arrayList3 = tlVarA.b;
                                    iIndexOf = arrayList3.indexOf(uy6Var);
                                    if (iIndexOf >= 0) {
                                        arrayList3.set(iIndexOf, null);
                                        tlVarA.f = true;
                                    }
                                    uy6Var.f = 0L;
                                    while (i2 < arrayList2.size()) {
                                        if (arrayList2.get(i2) == null) {
                                            arrayList2.get(i2).getClass();
                                            e83.s();
                                            return;
                                        }
                                    }
                                    while (size >= 0) {
                                        if (arrayList2.get(size) == null) {
                                            arrayList2.remove(size);
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (l.longValue() < jUptimeMillis2) {
                            rs6Var.remove(uy6Var);
                            j = uy6Var.f;
                            if (j == 0) {
                                uy6Var.f = jUptimeMillis;
                                uy6Var.b(uy6Var.b);
                                arrayList4 = arrayList4;
                                j5 = jUptimeMillis2;
                            } else {
                                j2 = jUptimeMillis - j;
                                uy6Var.f = jUptimeMillis;
                                f = uy6.a().g;
                                if (f == 0.0f) {
                                    j3 = 2147483647L;
                                } else {
                                    j3 = (long) (j2 / f);
                                }
                                j4 = j3;
                                z = uy6Var.l;
                                f2 = uy6Var.k;
                                if (z) {
                                    if (f2 != Float.MAX_VALUE) {
                                        uy6Var.j.i = f2;
                                        uy6Var.k = Float.MAX_VALUE;
                                    }
                                    uy6Var.b = (float) uy6Var.j.i;
                                    uy6Var.a = 0.0f;
                                    uy6Var.l = z3;
                                    arrayList4 = arrayList4;
                                    j5 = jUptimeMillis2;
                                } else {
                                    vy6Var = uy6Var.j;
                                    f3 = uy6Var.b;
                                    f4 = uy6Var.a;
                                    if (f2 != Float.MAX_VALUE) {
                                        long j9 = j4 / 2;
                                        vr vrVarA4 = vy6Var.a(f3, f4, j9);
                                        vy6 vy6Var4 = uy6Var.j;
                                        vy6Var4.i = uy6Var.k;
                                        uy6Var.k = Float.MAX_VALUE;
                                        vr vrVarA5 = vy6Var4.a(vrVarA4.U, vrVarA4.V, j9);
                                        uy6Var.b = vrVarA5.U;
                                        uy6Var.a = vrVarA5.V;
                                    } else {
                                        vr vrVarA6 = vy6Var.a(f3, f4, j4);
                                        uy6Var.b = vrVarA6.U;
                                        uy6Var.a = vrVarA6.V;
                                    }
                                    float fMax4 = Math.max(uy6Var.b, -3.4028235E38f);
                                    uy6Var.b = fMax4;
                                    float fMin4 = Math.min(fMax4, Float.MAX_VALUE);
                                    uy6Var.b = fMin4;
                                    f5 = uy6Var.a;
                                    vy6Var2 = uy6Var.j;
                                    vy6Var2.getClass();
                                    j5 = jUptimeMillis2;
                                    if (Math.abs(f5) < vy6Var2.e || Math.abs(fMin4 - ((float) vy6Var2.i)) >= vy6Var2.d) {
                                        z2 = false;
                                    } else {
                                        uy6Var.b = (float) uy6Var.j.i;
                                        uy6Var.a = 0.0f;
                                    }
                                    float fMin5 = Math.min(uy6Var.b, Float.MAX_VALUE);
                                    uy6Var.b = fMin5;
                                    float fMax5 = Math.max(fMin5, -3.4028235E38f);
                                    uy6Var.b = fMax5;
                                    uy6Var.b(fMax5);
                                    if (z2) {
                                        arrayList2 = uy6Var.h;
                                        uy6Var.e = false;
                                        tlVarA = uy6.a();
                                        tlVarA.a.remove(uy6Var);
                                        arrayList3 = tlVarA.b;
                                        iIndexOf = arrayList3.indexOf(uy6Var);
                                        if (iIndexOf >= 0) {
                                            arrayList3.set(iIndexOf, null);
                                            tlVarA.f = true;
                                        }
                                        uy6Var.f = 0L;
                                        while (i2 < arrayList2.size()) {
                                            if (arrayList2.get(i2) == null) {
                                                arrayList2.get(i2).getClass();
                                                e83.s();
                                                return;
                                            }
                                        }
                                        while (size >= 0) {
                                            if (arrayList2.get(size) == null) {
                                                arrayList2.remove(size);
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                z2 = true;
                                float fMin6 = Math.min(uy6Var.b, Float.MAX_VALUE);
                                uy6Var.b = fMin6;
                                float fMax6 = Math.max(fMin6, -3.4028235E38f);
                                uy6Var.b = fMax6;
                                uy6Var.b(fMax6);
                                if (z2) {
                                    arrayList2 = uy6Var.h;
                                    uy6Var.e = false;
                                    tlVarA = uy6.a();
                                    tlVarA.a.remove(uy6Var);
                                    arrayList3 = tlVarA.b;
                                    iIndexOf = arrayList3.indexOf(uy6Var);
                                    if (iIndexOf >= 0) {
                                        arrayList3.set(iIndexOf, null);
                                        tlVarA.f = true;
                                    }
                                    uy6Var.f = 0L;
                                    while (i2 < arrayList2.size()) {
                                        if (arrayList2.get(i2) == null) {
                                            arrayList2.get(i2).getClass();
                                            e83.s();
                                            return;
                                        }
                                    }
                                    while (size >= 0) {
                                        if (arrayList2.get(size) == null) {
                                            arrayList2.remove(size);
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            arrayList4 = arrayList4;
                            j5 = jUptimeMillis2;
                        }
                    }
                    i7++;
                    arrayList4 = arrayList4;
                    jUptimeMillis2 = j5;
                    z3 = false;
                }
                ArrayList arrayList5 = arrayList4;
                if (tlVar.f) {
                    int size2 = arrayList5.size() - 1;
                    while (size2 >= 0) {
                        ArrayList arrayList6 = arrayList5;
                        if (arrayList6.get(size2) == null) {
                            arrayList6.remove(size2);
                        }
                        size2--;
                        arrayList5 = arrayList6;
                    }
                    arrayList = arrayList5;
                    if (arrayList.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                        fw3 fw3Var = tlVar.h;
                        ValueAnimator.unregisterDurationScaleChangeListener((rl) fw3Var.V);
                        fw3Var.V = null;
                    }
                    i = 0;
                    tlVar.f = false;
                } else {
                    arrayList = arrayList5;
                    i = 0;
                }
                if (arrayList.size() > 0) {
                    ((Choreographer) tlVar.e.V).postFrameCallback(new sl(i, tlVar.d));
                    return;
                }
                return;
            case 5:
                l69.c(((qu) this.V).a, null);
                return;
            case 6:
                h50 h50Var = (h50) this.V;
                if (h50Var.m) {
                    return;
                }
                if (h50Var.r) {
                    h50Var.d();
                    return;
                } else {
                    h50Var.e();
                    return;
                }
            case 7:
                l69.c(((wf0) this.V).e, null);
                return;
            case 8:
                t7a.f(gr2.U, new r3((hg0) this.V, rp1Var, 10));
                return;
            case 9:
                Runnable runnable = (Runnable) this.V;
                Process.setThreadPriority(-3);
                runnable.run();
                return;
            case 10:
                si1 si1Var = (si1) this.V;
                Runnable runnable2 = si1Var.V;
                if (runnable2 != null) {
                    runnable2.run();
                    si1Var.V = null;
                    return;
                }
                return;
            case 11:
                yi1.d((yi1) this.V);
                return;
            case 12:
                ((m57) this.V).close();
                return;
            case 13:
                qa2 qa2Var = (qa2) this.V;
                qa2Var.j = true;
                qa2Var.d();
                return;
            case 14:
                nk2 nk2Var = (nk2) this.V;
                nk2Var.f = true;
                nk2Var.d();
                return;
            case 15:
                pk2 pk2Var = (pk2) ((kf1) this.V).Y;
                if (pk2Var != null) {
                    Iterator it = pk2Var.values().iterator();
                    while (it.hasNext()) {
                        ((g57) it.next()).b();
                    }
                    return;
                }
                return;
            case 16:
                x53 x53Var = (x53) this.V;
                synchronized (x53Var.X) {
                    try {
                        if (x53Var.b0 == null) {
                            return;
                        }
                        try {
                            p63 p63VarC = x53Var.c();
                            int i8 = p63VarC.f;
                            if (i8 == 2) {
                                synchronized (x53Var.X) {
                                }
                            }
                            if (i8 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i8 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                wd1 wd1Var = x53Var.W;
                                Context context = x53Var.U;
                                wd1Var.getClass();
                                Typeface typefaceA = tj7.a(context, new p63[]{p63VarC}, 0);
                                MappedByteBuffer mappedByteBufferC = a58.c(x53Var.U, p63VarC.a);
                                if (mappedByteBufferC == null || typefaceA == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    gh5 gh5Var = new gh5(typefaceA, qh8.c(mappedByteBufferC));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (x53Var.X) {
                                        try {
                                            cs9 cs9Var = x53Var.b0;
                                            if (cs9Var != null) {
                                                cs9Var.g(gh5Var);
                                            }
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                        break;
                                    }
                                    x53Var.a();
                                    return;
                                } catch (Throwable th5) {
                                    Trace.endSection();
                                    throw th5;
                                }
                            } catch (Throwable th6) {
                                Trace.endSection();
                                throw th6;
                            }
                            break;
                        } catch (Throwable th7) {
                            synchronized (x53Var.X) {
                                try {
                                    cs9 cs9Var2 = x53Var.b0;
                                    if (cs9Var2 != null) {
                                        cs9Var2.f(th7);
                                    }
                                    x53Var.a();
                                    return;
                                } catch (Throwable th8) {
                                    throw th8;
                                }
                            }
                        }
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                ti4 ti4Var = (ti4) this.V;
                Semaphore semaphore = ti4Var.B0;
                jl1 jl1Var = ti4Var.e0;
                if (jl1Var == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    jl1Var.q(ti4Var.V.a());
                    break;
                } catch (InterruptedException unused) {
                } finally {
                    semaphore.release();
                }
                return;
            case 20:
                om4.a((om4) this.V);
                return;
            case 21:
                ((zs5) this.V).q();
                return;
            case 22:
                wu5 wu5Var = (wu5) this.V;
                ic4 ic4Var = wu5Var.Z;
                if (wu5Var.V == 0) {
                    wu5Var.W = true;
                    ic4Var.d(rb4.ON_PAUSE);
                }
                if (wu5Var.U == 0 && wu5Var.W) {
                    ic4Var.d(rb4.ON_STOP);
                    wu5Var.X = true;
                    return;
                }
                return;
            case 23:
                i76.setRippleState$lambda$1((i76) this.V);
                return;
            case 24:
                ((fr6) this.V).a();
                return;
            case 25:
                ((gr6) this.V).a.e();
                return;
            case 26:
                ((hr6) ((xq6) this.V).a).a.e();
                return;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                cr6 cr6Var = (cr6) this.V;
                HashSet hashSet = cr6Var.d;
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((ServiceConnection) it2.next()).onServiceDisconnected(cr6Var.e);
                }
                hashSet.clear();
                dr6.a(cr6Var);
                return;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((ir6) this.V).e();
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) ((o83) this.V).U;
                int i9 = sideSheetBehavior.e;
                if (i9 != 2 || i9 == 0) {
                    return;
                }
                sideSheetBehavior.e = 0;
                return;
        }
    }

    public /* synthetic */ b0(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }
}
