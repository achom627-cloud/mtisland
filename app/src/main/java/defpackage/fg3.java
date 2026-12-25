package defpackage;

import android.util.Log;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fg3 implements Closeable {
    public final ai0 U;
    public final Map V;
    public final Map W;
    public final List X;
    public final gr1 Y;
    public final lc0 Z;
    public final kf1 a0;
    public final Object b0;
    public volatile boolean c0;
    public p01 d0;
    public m46 e0;
    public final Map f0;
    public final ju g0;
    public m46 h0;
    public Map i0;
    public Map j0;
    public Map k0;
    public final List l0;
    public p01 m0;

    public fg3(ai0 ai0Var, Map map, Map map2, ArrayList arrayList, List list, gr1 gr1Var, zq1 zq1Var) {
        map.getClass();
        map2.getClass();
        gr1Var.getClass();
        this.U = ai0Var;
        this.V = map;
        this.W = map2;
        this.X = list;
        this.Y = gr1Var;
        lc0 lc0VarA = l69.a(e69.h(zq1Var, new cr1("CXCP-GraphLoop")));
        this.Z = lc0VarA;
        int i = 0;
        int i2 = 0;
        kf1 kf1Var = new kf1(new p(1, this, fg3.class, "finalizeUnprocessedCommands", "finalizeUnprocessedCommands(Ljava/util/List;)V", i2, i, 2), new mn(2, this, fg3.class, "process", "process(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i2, i, 3));
        rp1 rp1Var = null;
        if (!((ju) kf1Var.X).a()) {
            ev2.r("ProcessingQueue cannot be re-started!");
            throw null;
        }
        if (t7a.e(lc0VarA, null, null, new yk3(kf1Var, rp1Var, 12), 3).isCancelled()) {
            kf1Var.K(null);
        }
        this.a0 = kf1Var;
        this.b0 = new Object();
        lr2 lr2Var = lr2.U;
        this.f0 = lr2Var;
        this.g0 = f4a.a(true);
        this.i0 = lr2Var;
        this.j0 = lr2Var;
        this.k0 = map2;
        this.l0 = arrayList;
    }

    public final void E(List list, int i, zf3 zf3Var) {
        m46 m46Var = this.h0;
        if (m46Var == null && i == 0) {
            list.remove(i);
            return;
        }
        if (this.g0.b() && m46Var != null && h(false, qz8.k(m46Var), zf3Var.a)) {
            list.remove(i);
            return;
        }
        if (i > 0) {
            int i2 = i - 1;
            if (((ag3) list.get(i2)) instanceof xf3) {
                v(list, i2, false);
            } else {
                ev2.r("Check failed.");
            }
        }
    }

    public final boolean F() {
        Boolean boolValueOf;
        p01 p01Var = this.m0;
        if (p01Var == null) {
            return false;
        }
        m46 m46Var = this.h0;
        if (m46Var != null) {
            boolValueOf = Boolean.valueOf(p01Var.n(true, qz8.k(m46Var), this.V, this.i0, this.k0, this.l0));
        } else {
            boolValueOf = null;
        }
        return oz3.d(boolValueOf, Boolean.TRUE);
    }

    public final void G(boolean z) {
        this.g0.a = z ? 1 : 0;
        if (z) {
            this.a0.N(tf3.b);
        }
    }

    public final void I(p01 p01Var) {
        synchronized (this.b0) {
            p01 p01Var2 = this.d0;
            this.d0 = p01Var;
            if (this.c0) {
                rp1 rp1Var = null;
                this.d0 = null;
                if (p01Var != null) {
                    t7a.e(this.Y, null, null, new cg3(p01Var, rp1Var, 1), 3);
                }
                return;
            }
            if (p01Var2 != p01Var) {
                this.a0.N(new yf3(p01Var2, p01Var));
            }
            if (p01Var == null) {
                int size = this.X.size();
                for (int i = 0; i < size; i++) {
                    ((bg3) this.X.get(i)).a();
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.b0) {
            try {
                if (this.c0) {
                    return;
                }
                this.c0 = true;
                p01 p01Var = this.d0;
                int i = 0;
                rp1 rp1Var = null;
                if (p01Var != null) {
                    t7a.e(this.Y, null, null, new cg3(p01Var, rp1Var, i), 3);
                }
                this.d0 = null;
                this.a0.N(tf3.c);
                int size = this.X.size();
                while (i < size) {
                    ((bg3) this.X.get(i)).b();
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m46 m46Var = (m46) arrayList.get(i);
            List list = this.l0;
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((k46) list.get(i2)).R(m46Var);
            }
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            m46 m46Var2 = (m46) arrayList.get(i3);
            int size4 = m46Var2.d.size();
            for (int i4 = 0; i4 < size4; i4++) {
                ((k46) m46Var2.d.get(i4)).R(m46Var2);
            }
        }
    }

    public final boolean h(boolean z, List list, Map map) throws Throwable {
        Map mapB;
        p01 p01Var = this.m0;
        if (p01Var == null) {
            return false;
        }
        Map map2 = this.i0;
        if (map.isEmpty()) {
            mapB = this.k0;
        } else {
            jl4 jl4Var = new jl4();
            Map map3 = this.j0;
            map3.getClass();
            jl4Var.putAll(map3);
            jl4Var.putAll(map);
            Map map4 = this.W;
            map4.getClass();
            jl4Var.putAll(map4);
            mapB = jl4Var.b();
        }
        boolean zN = p01Var.n(z, list, this.V, map2, mapB, this.l0);
        if (!zN) {
            if (z) {
                Log.w("CXCP", "Failed to repeat with " + df1.d0(list));
                return zN;
            }
            if (map.isEmpty()) {
                Log.w("CXCP", "Failed to submit capture with " + list);
                return zN;
            }
            Log.w("CXCP", "Failed to trigger with " + df1.d0(list) + " and " + map);
        }
        return zN;
    }

    public final m46 m() {
        m46 m46Var;
        synchronized (this.b0) {
            m46Var = this.e0;
        }
        return m46Var;
    }

    public final void r(List list, int i, uf3 uf3Var, boolean z) {
        if (this.g0.b() && h(false, null, lr2.U)) {
            list.remove(i);
            return;
        }
        if (!z || i <= 0) {
            return;
        }
        int i2 = i - 1;
        if (((ag3) list.get(i2)) instanceof xf3) {
            v(list, i2, false);
        } else {
            ev2.r("Check failed.");
        }
    }

    public final String toString() {
        return "GraphLoop(" + this.U + ')';
    }

    public final void v(List list, int i, boolean z) {
        int i2;
        int i3 = i;
        while (true) {
            int i4 = 0;
            if (-1 >= i3) {
                if (!z || (i2 = i + 1) >= list.size()) {
                    return;
                }
                ag3 ag3Var = (ag3) list.get(i2);
                if (ag3Var instanceof uf3) {
                    r(list, i2, (uf3) ag3Var, false);
                    return;
                } else {
                    if (ag3Var instanceof zf3) {
                        E(list, i2, (zf3) ag3Var);
                        return;
                    }
                    return;
                }
            }
            ag3 ag3Var2 = (ag3) list.get(i3);
            if (ag3Var2 instanceof xf3) {
                m46 m46Var = ((xf3) ag3Var2).a;
                if (h(true, qz8.k(m46Var), lr2.U)) {
                    this.h0 = m46Var;
                    list.remove(i3);
                    while (i4 < i3) {
                        if (((ag3) list.get(i4)) instanceof xf3) {
                            list.remove(i4);
                            i3--;
                        } else {
                            i4++;
                        }
                    }
                    return;
                }
            }
            i3--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00be -> B:37:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d6 -> B:36:0x00d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e7 -> B:39:0x00e8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object y(java.util.List r18, int r19, defpackage.yf3 r20, defpackage.rp1 r21) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg3.y(java.util.List, int, yf3, rp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb A[PHI: r3 r9 r12
      0x00cb: PHI (r3v5 int) = (r3v3 int), (r3v8 int) binds: [B:32:0x0093, B:47:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r9v7 java.util.List) = (r9v6 java.util.List), (r9v8 java.util.List) binds: [B:32:0x0093, B:47:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r12v6 int) = (r12v5 int), (r12v7 int) binds: [B:32:0x0093, B:47:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0093 -> B:48:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00b7 -> B:47:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00c6 -> B:47:0x00c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object z(java.util.List r12, defpackage.rp1 r13) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg3.z(java.util.List, rp1):java.lang.Object");
    }
}
