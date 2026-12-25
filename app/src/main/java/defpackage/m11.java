package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m11 implements rm6 {
    public final gg3 a;
    public final h11 b;
    public final kf1 c;
    public final wk0 d;
    public final o77 e;
    public final wh0 f;
    public final t17 g;
    public final he7 h;
    public final gr1 i;
    public final int j;
    public final Object k;
    public final ou l;
    public final Map m;
    public final Map n;
    public kf7 o;
    public final zm4 p;
    public nh0 q;
    public i11 r;
    public Map s;
    public LinkedHashMap t;
    public j11 u;
    public final CountDownLatch v;
    public boolean w;
    public final CountDownLatch x;
    public Map y;
    public final LinkedHashMap z;

    public m11(gg3 gg3Var, h11 h11Var, kf1 kf1Var, wk0 wk0Var, o77 o77Var, wh0 wh0Var, k39 k39Var, t17 t17Var, h27 h27Var, he7 he7Var, gr1 gr1Var) {
        h11Var.getClass();
        wk0Var.getClass();
        o77Var.getClass();
        wh0Var.getClass();
        h27Var.getClass();
        he7Var.getClass();
        gr1Var.getClass();
        this.a = gg3Var;
        this.b = h11Var;
        this.c = kf1Var;
        this.d = wk0Var;
        this.e = o77Var;
        this.f = wh0Var;
        this.g = t17Var;
        this.h = he7Var;
        this.i = gr1Var;
        lu luVar = n11.a;
        luVar.getClass();
        this.j = lu.b.incrementAndGet(luVar);
        this.k = new Object();
        this.l = f4a.c(Boolean.FALSE);
        this.m = Collections.synchronizedMap(new HashMap());
        this.n = Collections.synchronizedMap(new HashMap());
        this.p = null;
        this.u = j11.U;
        this.v = new CountDownLatch(1);
        this.x = new CountDownLatch(1);
        this.z = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    /* JADX WARN: Code duplicated, block: B:53:0x0123  */
    /* JADX WARN: Code duplicated, block: B:62:0x0136 A[Catch: all -> 0x01c8, TryCatch #1 {all -> 0x01c8, blocks: (B:55:0x0126, B:57:0x012c, B:60:0x0132, B:62:0x0136, B:64:0x015a, B:66:0x0199, B:67:0x01a6, B:69:0x01ac, B:71:0x01bc, B:76:0x01cd, B:78:0x01d7, B:82:0x01e0, B:83:0x01f7, B:84:0x01f8), top: B:98:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x015a A[Catch: all -> 0x01c8, TryCatch #1 {all -> 0x01c8, blocks: (B:55:0x0126, B:57:0x012c, B:60:0x0132, B:62:0x0136, B:64:0x015a, B:66:0x0199, B:67:0x01a6, B:69:0x01ac, B:71:0x01bc, B:76:0x01cd, B:78:0x01d7, B:82:0x01e0, B:83:0x01f7, B:84:0x01f8), top: B:98:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0199 A[Catch: all -> 0x01c8, TryCatch #1 {all -> 0x01c8, blocks: (B:55:0x0126, B:57:0x012c, B:60:0x0132, B:62:0x0136, B:64:0x015a, B:66:0x0199, B:67:0x01a6, B:69:0x01ac, B:71:0x01bc, B:76:0x01cd, B:78:0x01d7, B:82:0x01e0, B:83:0x01f7, B:84:0x01f8), top: B:98:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac A[Catch: all -> 0x01c8, TryCatch #1 {all -> 0x01c8, blocks: (B:55:0x0126, B:57:0x012c, B:60:0x0132, B:62:0x0136, B:64:0x015a, B:66:0x0199, B:67:0x01a6, B:69:0x01ac, B:71:0x01bc, B:76:0x01cd, B:78:0x01d7, B:82:0x01e0, B:83:0x01f7, B:84:0x01f8), top: B:98:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e0 A[Catch: all -> 0x01c8, TRY_ENTER, TryCatch #1 {all -> 0x01c8, blocks: (B:55:0x0126, B:57:0x012c, B:60:0x0132, B:62:0x0136, B:64:0x015a, B:66:0x0199, B:67:0x01a6, B:69:0x01ac, B:71:0x01bc, B:76:0x01cd, B:78:0x01d7, B:82:0x01e0, B:83:0x01f7, B:84:0x01f8), top: B:98:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0108, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x015a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x01e0, please report this as an issue */
    public static final Object c(m11 m11Var, sp1 sp1Var) {
        l11 l11Var;
        j26 j26VarJ;
        j26 j26Var;
        j26 j26Var2;
        j26 j26Var3;
        nh0 nh0Var;
        String strV;
        String strB;
        nh0 nh0Var2;
        String strV2;
        g11 g11VarA;
        j11 j11Var;
        Map map;
        Map map2;
        LinkedHashMap linkedHashMap;
        m11Var.getClass();
        if (sp1Var instanceof l11) {
            l11Var = (l11) sp1Var;
            int i = l11Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l11Var.b0 = i - Integer.MIN_VALUE;
            } else {
                l11Var = new l11(m11Var, sp1Var);
            }
        } else {
            l11Var = new l11(m11Var, sp1Var);
        }
        Object obj = l11Var.Z;
        hr1 hr1Var = hr1.U;
        int i2 = l11Var.b0;
        try {
            if (i2 == 0) {
                j26VarJ = kq5.j(obj);
                j26Var = new j26();
                synchronized (m11Var.k) {
                    if (m11Var.u != j11.U) {
                        return mm7.a;
                    }
                    j26VarJ.U = m11Var.y;
                    nh0 nh0Var3 = m11Var.q;
                    j26Var.U = nh0Var3;
                    if (j26VarJ.U != null && nh0Var3 != null) {
                        m11Var.u = j11.V;
                        m11Var.w = true;
                        m11Var.e.getClass();
                        m11Var.o = new kf7(SystemClock.elapsedRealtimeNanos());
                        zm4 zm4Var = m11Var.p;
                        if (zm4Var != null) {
                            Log.d("CXCP", "Awaiting session lock");
                            l11Var.X = j26VarJ;
                            l11Var.Y = j26Var;
                            l11Var.b0 = 1;
                            if (zm4Var.x(l11Var) == hr1Var) {
                                return hr1Var;
                            }
                            j26Var2 = j26VarJ;
                            j26Var3 = j26Var;
                        }
                        StringBuilder sb = new StringBuilder("Creating CameraCaptureSession from ");
                        nh0Var = (nh0) j26Var.U;
                        if (nh0Var != null) {
                            strV = nh0Var.v();
                        } else {
                            strV = null;
                        }
                        if (strV == null) {
                            strB = "null";
                        } else {
                            strB = ii0.b(strV);
                        }
                        sb.append((Object) strB);
                        sb.append(" using ");
                        sb.append(m11Var);
                        sb.append(" with ");
                        sb.append(j26VarJ.U);
                        Log.i("CXCP", sb.toString());
                        StringBuilder sb2 = new StringBuilder("CameraDevice-");
                        nh0Var2 = (nh0) j26Var.U;
                        if (nh0Var2 != null) {
                            strV2 = nh0Var2.v();
                        } else {
                            strV2 = null;
                        }
                        Trace.beginSection(kq5.q(sb2, strV2, "#createCaptureSession"));
                        h11 h11Var = m11Var.b;
                        Object obj2 = j26Var.U;
                        obj2.getClass();
                        Object obj3 = j26VarJ.U;
                        obj3.getClass();
                        g11VarA = h11Var.a((nh0) obj2, (Map) obj3, m11Var);
                        Trace.endSection();
                        if (!(g11VarA instanceof f11)) {
                            Log.e("CXCP", "Failed to create capture session for " + m11Var + '!');
                            return mm7.a;
                        }
                        synchronized (m11Var.k) {
                            try {
                                j11Var = m11Var.u;
                                if (j11Var != j11.X && j11Var != j11.Y) {
                                    if (j11Var == j11.V) {
                                        throw new IllegalStateException(("Unexpected state: " + m11Var.u).toString());
                                    }
                                    m11Var.u = j11.W;
                                    Map map3 = m11Var.m;
                                    Object obj4 = j26VarJ.U;
                                    obj4.getClass();
                                    map3.putAll((Map) obj4);
                                    m11Var.n.putAll(((f11) g11VarA).V);
                                    map = ((f11) g11VarA).U;
                                    if (!map.isEmpty()) {
                                        Log.i("CXCP", "Created " + m11Var + " with " + df1.m0(((Map) j26VarJ.U).keySet()) + ". Waiting to finalize " + df1.m0(map.keySet()));
                                        m11Var.s = map;
                                        map2 = m11Var.y;
                                        if (map2 != null) {
                                            linkedHashMap = new LinkedHashMap();
                                            for (Map.Entry entry : map2.entrySet()) {
                                                if (map.containsKey(entry.getKey())) {
                                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                                }
                                            }
                                        } else {
                                            linkedHashMap = null;
                                        }
                                        if (linkedHashMap != null && linkedHashMap.size() == map.size()) {
                                            m11Var.t = linkedHashMap;
                                        }
                                    }
                                    m11Var.d(null);
                                    return mm7.a;
                                }
                                Log.i("CXCP", "Warning: " + m11Var + " was " + m11Var.u + " while configuration was in progress.");
                                return mm7.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return mm7.a;
                }
            }
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26Var3 = l11Var.Y;
            j26Var2 = l11Var.X;
            fy9.e(obj);
            Trace.beginSection(kq5.q(sb2, strV2, "#createCaptureSession"));
            h11 h11Var2 = m11Var.b;
            Object obj5 = j26Var.U;
            obj5.getClass();
            Object obj6 = j26VarJ.U;
            obj6.getClass();
            g11VarA = h11Var2.a((nh0) obj5, (Map) obj6, m11Var);
            Trace.endSection();
            if (!(g11VarA instanceof f11)) {
                Log.e("CXCP", "Failed to create capture session for " + m11Var + '!');
                return mm7.a;
            }
            synchronized (m11Var.k) {
                j11Var = m11Var.u;
                if (j11Var != j11.X) {
                    if (j11Var == j11.V) {
                        throw new IllegalStateException(("Unexpected state: " + m11Var.u).toString());
                    }
                    m11Var.u = j11.W;
                    Map map4 = m11Var.m;
                    Object obj7 = j26VarJ.U;
                    obj7.getClass();
                    map4.putAll((Map) obj7);
                    m11Var.n.putAll(((f11) g11VarA).V);
                    map = ((f11) g11VarA).U;
                    if (!map.isEmpty()) {
                        Log.i("CXCP", "Created " + m11Var + " with " + df1.m0(((Map) j26VarJ.U).keySet()) + ". Waiting to finalize " + df1.m0(map.keySet()));
                        m11Var.s = map;
                        map2 = m11Var.y;
                        if (map2 != null) {
                            linkedHashMap = new LinkedHashMap();
                            while (r13.hasNext()) {
                                if (map.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        } else {
                            linkedHashMap = null;
                        }
                        if (linkedHashMap != null) {
                            m11Var.t = linkedHashMap;
                        }
                    }
                    m11Var.d(null);
                    return mm7.a;
                }
                Log.i("CXCP", "Warning: " + m11Var + " was " + m11Var.u + " while configuration was in progress.");
                return mm7.a;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
        j26VarJ = j26Var2;
        j26Var = j26Var3;
        StringBuilder sb3 = new StringBuilder("Creating CameraCaptureSession from ");
        nh0Var = (nh0) j26Var.U;
        if (nh0Var != null) {
            strV = nh0Var.v();
        } else {
            strV = null;
        }
        if (strV == null) {
            strB = "null";
        } else {
            strB = ii0.b(strV);
        }
        sb3.append((Object) strB);
        sb3.append(" using ");
        sb3.append(m11Var);
        sb3.append(" with ");
        sb3.append(j26VarJ.U);
        Log.i("CXCP", sb3.toString());
        StringBuilder sb4 = new StringBuilder("CameraDevice-");
        nh0Var2 = (nh0) j26Var.U;
        if (nh0Var2 != null) {
            strV2 = nh0Var2.v();
        } else {
            strV2 = null;
        }
    }

    @Override // defpackage.rm6
    public final void a() throws Exception {
        if (this.l.a(Boolean.FALSE, Boolean.TRUE)) {
            Log.d("CXCP", this + " session finalizing");
            Trace.beginSection(this + "#onSessionFinalized");
            l();
            h(0L);
            Trace.endSection();
        }
    }

    @Override // defpackage.rm6
    public final void b() {
        Log.d("CXCP", this + " session disconnecting");
        Trace.beginSection(this + "#onSessionDisconnected");
        f();
        try {
            Trace.beginSection(this + "#onSessionDisconnected Await");
            this.v.await();
            Trace.endSection();
        } finally {
            Trace.endSection();
        }
    }

    public final void d(yg0 yg0Var) {
        synchronized (this.k) {
            try {
                i11 i11Var = this.r;
                if (i11Var == null && yg0Var != null) {
                    kf1 kf1Var = this.c;
                    Map map = this.m;
                    map.getClass();
                    Map map2 = this.n;
                    map2.getClass();
                    pf0 pf0VarY = kf1Var.y(yg0Var, map, map2);
                    i11 i11Var2 = new i11(yg0Var, new p01(pf0VarY), pf0VarY);
                    this.r = i11Var2;
                    i11Var = i11Var2;
                }
                if (this.u == j11.W && i11Var != null) {
                    boolean z = (this.s == null || this.t == null) ? false : true;
                    if (z) {
                        g(false);
                    }
                    synchronized (this.k) {
                        this.e.getClass();
                        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                        kf7 kf7Var = this.o;
                        kf7Var.getClass();
                        Log.i("CXCP", "Configured " + this + " in " + String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf((jElapsedRealtimeNanos - kf7Var.a) / 1000000.0d)}, 1)));
                        this.a.b(i11Var.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(Map map) {
        map.getClass();
        synchronized (this.k) {
            try {
                j11 j11Var = this.u;
                if (j11Var != j11.X && j11Var != j11.Y) {
                    Map map2 = this.y;
                    if (map2 == null) {
                        map2 = lr2.U;
                    }
                    m(map2, map);
                    this.y = map;
                    Map map3 = this.s;
                    rp1 rp1Var = null;
                    if (map3 != null && this.t == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            if (map3.containsKey(entry.getKey())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (linkedHashMap.size() == map3.size()) {
                            this.t = linkedHashMap;
                            t7a.e(this.i, null, null, new i7(this, rp1Var, 4), 3);
                        }
                    }
                    t7a.e(this.i, null, null, new k11(this, rp1Var, 1), 3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        i11 i11Var;
        synchronized (this.k) {
            try {
                j11 j11Var = this.u;
                j11 j11Var2 = j11.X;
                if (j11Var != j11Var2 && j11Var != j11.Y) {
                    this.u = j11Var2;
                    i11 i11Var2 = this.r;
                    rp1 rp1Var = null;
                    boolean z = false;
                    if (i11Var2 != null) {
                        this.r = null;
                    } else {
                        if (this.f.d && this.w) {
                            z = true;
                        }
                        i11Var2 = null;
                    }
                    zm4 zm4Var = this.p;
                    if (zm4Var != null) {
                        zm4Var.G();
                    }
                    int i = 2;
                    if (z) {
                        Log.d("CXCP", "Waiting for CameraCaptureSession configuration");
                        if (((mm7) this.h.b(3000L, new jj(this, rp1Var, i))) == null) {
                            Log.e("CXCP", "Waiting for CameraCaptureSession configuration timed out");
                        }
                        synchronized (this.k) {
                            i11Var = this.r;
                            this.r = null;
                        }
                        i11Var2 = i11Var;
                    }
                    Trace.beginSection(this.a + "#onGraphStopping");
                    gg3 gg3Var = this.a;
                    Log.d("CXCP", gg3Var + " onGraphStopping");
                    gg3Var.d.k(ng3.b);
                    gg3Var.b.I(null);
                    for (qg3 qg3Var : gg3Var.c) {
                        qg3Var.a.b(qg3Var.a(), ng3.b);
                    }
                    Trace.endSection();
                    if (i11Var2 != null) {
                        p01 p01Var = i11Var2.b;
                        Log.d("CXCP", this + " Shutdown");
                        Trace.beginSection(this + "#shutdown");
                        if (this.f.a && ((mm7) this.h.b(2000L, new ij(this, p01Var, rp1Var, 3))) == null) {
                            Log.e("CXCP", "Failed to abort captures in 2000ms");
                        }
                        Trace.beginSection(this + "#disconnect");
                        i11Var2.c.c();
                        Trace.endSection();
                        if (this.f.d && ((mm7) this.h.b(3000L, new ij(this, i11Var2, rp1Var, i))) == null) {
                            Log.e("CXCP", "Failed to close the capture session in 3000ms");
                        }
                        Trace.beginSection(this.a + "#onGraphStopped");
                        this.a.c();
                        Trace.endSection();
                        Trace.endSection();
                    } else {
                        Trace.beginSection(this.a + "#onGraphStopped");
                        this.a.c();
                        Trace.endSection();
                    }
                    this.v.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(boolean z) {
        i11 i11Var;
        Map map;
        LinkedHashMap linkedHashMap;
        boolean z2;
        synchronized (this.k) {
            i11Var = this.r;
            map = this.s;
            linkedHashMap = this.t;
        }
        if (i11Var == null || map == null || linkedHashMap == null) {
            return;
        }
        Trace.beginSection(this + "#finalizeOutputConfigurations");
        this.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        for (Map.Entry entry : map.entrySet()) {
            int i = ((u17) entry.getKey()).a;
            pf pfVar = (pf) entry.getValue();
            Object obj = linkedHashMap.get(new u17(i));
            if (obj == null) {
                ev2.r("Required value was null.");
                return;
            } else {
                pfVar.getClass();
                pfVar.U.addSurface((Surface) obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            linkedHashSet.add((pf) ((Map.Entry) it.next()).getValue());
        }
        i11Var.a.B(df1.m0(linkedHashSet));
        synchronized (this.k) {
            try {
                if (this.u == j11.W) {
                    this.m.putAll(linkedHashMap);
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        z2 = true;
                        if (!it2.hasNext()) {
                            this.e.getClass();
                            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Finalized ");
                            ArrayList arrayList = new ArrayList(map.size());
                            Iterator it3 = map.entrySet().iterator();
                            while (it3.hasNext()) {
                                arrayList.add(new u17(((u17) ((Map.Entry) it3.next()).getKey()).a));
                            }
                            sb.append(arrayList);
                            sb.append(" for ");
                            sb.append(this);
                            sb.append(" in ");
                            sb.append(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(jElapsedRealtimeNanos2 / 1000000.0d)}, 1)));
                            Log.i("CXCP", sb.toString());
                            break;
                        }
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        int i2 = ((u17) entry2.getKey()).a;
                        Surface surface = (Surface) entry2.getValue();
                        sk0 sk0VarG = this.g.g(i2);
                        if (sk0VarG == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (sk0VarG.b.size() != 1) {
                            throw new IllegalStateException("Cannot finalize a multi-output stream!");
                        }
                        Map map2 = this.n;
                        map2.getClass();
                        map2.put(new je5(((s17) df1.d0(sk0VarG.b)).a), surface);
                    }
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2 && z) {
            gg3 gg3Var = this.a;
            Log.d("CXCP", gg3Var + " onGraphModified");
            gg3Var.b.a0.N(tf3.b);
        }
        Trace.endSection();
    }

    public final void h(long j) throws Exception {
        List<AutoCloseable> listM0;
        boolean zIsTerminated;
        if (j != 0) {
            t7a.e(this.i, null, null, new nt0(j, this, (rp1) null), 3);
            return;
        }
        Log.d("CXCP", "Finalizing " + this);
        synchronized (this.k) {
            listM0 = df1.m0(this.z.values());
            this.z.clear();
        }
        for (AutoCloseable autoCloseable : listM0) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    b66.j();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    public final void i(yg0 yg0Var) throws Exception {
        Log.d("CXCP", this + " Closed");
        Trace.beginSection(this + "#onClosed");
        l();
        this.x.countDown();
        zm4 zm4Var = this.p;
        if (zm4Var != null) {
            zm4Var.G();
        }
        Trace.endSection();
    }

    public final void j(yg0 yg0Var) throws Exception {
        Log.w("CXCP", this + " Configuration Failed");
        Trace.beginSection(this + "#onConfigureFailed");
        this.a.a(new kg3(9, false));
        l();
        this.x.countDown();
        zm4 zm4Var = this.p;
        if (zm4Var != null) {
            zm4Var.G();
        }
        Trace.endSection();
    }

    public final void k(yg0 yg0Var) {
        Log.d("CXCP", this + " Configured");
        Trace.beginSection(this + "#configure");
        d(yg0Var);
        this.x.countDown();
        zm4 zm4Var = this.p;
        if (zm4Var != null) {
            zm4Var.G();
        }
        Trace.endSection();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0027  */
    public final void l() throws Exception {
        long j;
        boolean z;
        int i;
        f();
        synchronized (this.k) {
            try {
                j11 j11Var = this.u;
                j11 j11Var2 = j11.Y;
                j = 0;
                if (j11Var != j11Var2) {
                    z = true;
                    if (this.q != null && this.w && (i = this.f.c) != 1) {
                        if (i == 2) {
                            j = 2000;
                        } else {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                this.q = null;
                this.u = j11Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            h(j);
        }
    }

    public final void m(Map map, Map map2) throws Exception {
        Surface surface;
        AutoCloseable autoCloseable;
        boolean zIsTerminated;
        Set setR0 = df1.r0(map.values());
        Set setR1 = df1.r0(map2.values());
        Iterator it = wm6.d(setR0, setR1).iterator();
        do {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap = this.z;
            if (!zHasNext) {
                for (Surface surface2 : wm6.d(setR1, setR0)) {
                    linkedHashMap.put(surface2, this.d.a(surface2));
                }
                return;
            }
            surface = (Surface) it.next();
            autoCloseable = (AutoCloseable) linkedHashMap.remove(surface);
            if (autoCloseable == null) {
                autoCloseable = null;
            } else if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    b66.j();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        } while (autoCloseable != null);
        ev2.p("Surface ", surface, " doesn't have a matching surface token!");
    }

    public final String toString() {
        return "CaptureSessionState-" + this.j;
    }
}
