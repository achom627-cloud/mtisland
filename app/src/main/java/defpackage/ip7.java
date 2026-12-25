package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ip7 implements bp7 {
    public static final ei1 l = z19.a(new h66(4, null));
    public static final ei1 m;
    public final ix5 a;
    public final ix5 b;
    public final vp7 c;
    public final ix5 d;
    public final cq7 e;
    public final ol0 f;
    public volatile boolean g;
    public final g77 h;
    public final g77 i;
    public final g77 j;
    public final LinkedHashMap k;

    static {
        ei1 ei1Var = new ei1();
        ei1Var.m(null);
        m = ei1Var;
    }

    public ip7(ix5 ix5Var, ix5 ix5Var2, vp7 vp7Var, ix5 ix5Var3, cq7 cq7Var, ol0 ol0Var) {
        ix5Var.getClass();
        ix5Var2.getClass();
        vp7Var.getClass();
        ix5Var3.getClass();
        cq7Var.getClass();
        this.a = ix5Var;
        this.b = ix5Var2;
        this.c = vp7Var;
        this.d = ix5Var3;
        this.e = cq7Var;
        this.f = ol0Var;
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "Configured " + this);
        }
        final int i = 0;
        this.h = new g77(new x83(this) { // from class: cp7
            public final /* synthetic */ ip7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                ip7 ip7Var = this.V;
                switch (i2) {
                    case 0:
                        return (y01) ip7Var.a.get();
                    case 1:
                        return (bq7) ip7Var.d.get();
                    default:
                        return (np7) ip7Var.b.get();
                }
            }
        });
        final int i2 = 1;
        this.i = new g77(new x83(this) { // from class: cp7
            public final /* synthetic */ ip7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                ip7 ip7Var = this.V;
                switch (i3) {
                    case 0:
                        return (y01) ip7Var.a.get();
                    case 1:
                        return (bq7) ip7Var.d.get();
                    default:
                        return (np7) ip7Var.b.get();
                }
            }
        });
        final int i3 = 2;
        this.j = new g77(new x83(this) { // from class: cp7
            public final /* synthetic */ ip7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                ip7 ip7Var = this.V;
                switch (i4) {
                    case 0:
                        return (y01) ip7Var.a.get();
                    case 1:
                        return (bq7) ip7Var.d.get();
                    default:
                        return (np7) ip7Var.b.get();
                }
            }
        });
        this.k = new LinkedHashMap();
    }

    public static final Object j(ip7 ip7Var, ap7 ap7Var, Map map, yl1 yl1Var, e67 e67Var) {
        LinkedHashMap linkedHashMap = ip7Var.k;
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "UseCaseCameraRequestControlImpl#setParametersAsync: [" + ap7Var + "] values = " + map + ", optionPriority = " + yl1Var);
        }
        Object dp7Var = linkedHashMap.get(ap7Var);
        if (dp7Var == null) {
            dp7Var = new dp7((ag0) null, (LinkedHashMap) null, (c56) null, 15);
            linkedHashMap.put(ap7Var, dp7Var);
        }
        dp7 dp7Var2 = (dp7) dp7Var;
        ag0 ag0Var = new ag0(0);
        ag0Var.b(dp7Var2.a.V);
        yl1Var.getClass();
        for (Map.Entry entry : map.entrySet()) {
            CaptureRequest.Key key = (CaptureRequest.Key) entry.getKey();
            ag0Var.V.q(n9a.c(key), yl1Var, entry.getValue());
        }
        linkedHashMap.put(ap7Var, new dp7(ag0Var, xl4.k(dp7Var2.b), df1.q0(dp7Var2.c), dp7Var2.d));
        return ip7Var.m(k(linkedHashMap), null, e67Var);
    }

    public static dp7 k(LinkedHashMap linkedHashMap) {
        dp7 dp7Var = new dp7((ag0) null, (LinkedHashMap) null, new c56(1), 7);
        ft2 ft2Var = ap7.Y;
        ft2Var.getClass();
        i0 i0Var = new i0(0, ft2Var);
        while (i0Var.hasNext()) {
            dp7 dp7Var2 = (dp7) linkedHashMap.get((ap7) i0Var.next());
            if (dp7Var2 != null) {
                dp7Var.a.b(dp7Var2.a.V);
                dp7Var.b.putAll(dp7Var2.b);
                dp7Var.c.addAll(dp7Var2.c);
                c56 c56Var = dp7Var2.d;
                if (c56Var != null) {
                    dp7Var.d = new c56(c56Var.a);
                }
            }
        }
        return dp7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bp7
    public final eb2 a(List list) {
        ei1 ei1VarL = null;
        Object[] objArr = 0;
        if (!this.g) {
            ei1VarL = l(new xa(this, list, objArr == true ? 1 : 0, 9));
        }
        return ei1VarL == null ? m : ei1VarL;
    }

    @Override // defpackage.bp7
    public final eb2 b(LinkedHashSet linkedHashSet, boolean z) {
        ei1 ei1VarL = this.g ? null : l(new hp7(linkedHashSet, z, this, null));
        return ei1VarL == null ? m : ei1VarL;
    }

    @Override // defpackage.bp7
    public final eb2 c(Map map, ap7 ap7Var, yl1 yl1Var) {
        ap7Var.getClass();
        yl1Var.getClass();
        if (this.g) {
            return m;
        }
        if (oz3.d(this.e.c.get(), Boolean.TRUE)) {
            return t7a.b(this.e.e, null, new fp7(this, ap7Var, map, yl1Var, null, 0), 1);
        }
        e83.t(Thread.currentThread().getName(), "Thread check failed: This method must be called from the UseCaseThreads sequential scope. Current thread: ");
        return null;
    }

    @Override // defpackage.bp7
    public final void close() {
        this.g = true;
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "UseCaseCameraRequestControl: closed");
        }
        np7 np7Var = (np7) this.j.getValue();
        synchronized (np7Var.c) {
            try {
                if (np7Var.g) {
                    np7Var.g = false;
                    ei1 ei1Var = np7Var.d;
                    if (ei1Var != null) {
                        ei1Var.y0(new CancellationException("UseCaseCameraState closed"));
                    }
                    np7Var.d = null;
                }
                while (!np7Var.f.isEmpty()) {
                    ((kp7) np7Var.f.removeFirst()).b.y0(new CancellationException("UseCaseCameraState closed"));
                    np7Var.q.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bp7
    public final eb2 d(Map map, yl1 yl1Var) {
        yl1Var.getClass();
        ei1 ei1VarL = null;
        Object[] objArr = 0;
        if (!this.g) {
            ei1VarL = l(new ab(this, map, yl1Var, objArr == true ? 1 : 0, 4));
        }
        return ei1VarL == null ? m : ei1VarL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bp7
    public final eb2 e() {
        ei1 ei1VarL = null;
        Object[] objArr = 0;
        if (!this.g) {
            ei1VarL = l(new of0(this, objArr == true ? 1 : 0, 4));
        }
        return ei1VarL == null ? l : ei1VarL;
    }

    @Override // defpackage.bp7
    public final Object f(e67 e67Var) {
        bq7 bq7Var = (bq7) this.i.getValue();
        bq7Var.getClass();
        return bq7.c(bq7Var, e67Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bp7
    public final eb2 g() {
        ei1 ei1VarL = null;
        Object[] objArr = 0;
        if (!this.g) {
            ei1VarL = l(new xa(this, objArr == true ? 1 : 0, 8));
        }
        return ei1VarL == null ? l : ei1VarL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bp7
    public final eb2 h(bg0 bg0Var, Map map) {
        ei1 ei1VarL = null;
        Object[] objArr = 0;
        if (!this.g) {
            ei1VarL = l(new ab(this, bg0Var, map, objArr == true ? 1 : 0, 5));
        }
        return ei1VarL == null ? m : ei1VarL;
    }

    @Override // defpackage.bp7
    public final eb2 i(int i) {
        ei1 ei1VarL = this.g ? null : l(new ep7(this, i, null));
        return ei1VarL == null ? l : ei1VarL;
    }

    public final ei1 l(z83 z83Var) {
        cq7 cq7Var = this.e;
        cq7Var.getClass();
        jr1 jr1Var = oz3.d(cq7Var.c.get(), Boolean.TRUE) ? jr1.X : jr1.U;
        ei1 ei1Var = new ei1();
        t7a.e(cq7Var.e, null, jr1Var, new xi5(z83Var, ei1Var, (rp1) null, 22), 1);
        return ei1Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m(dp7 dp7Var, LinkedHashSet linkedHashSet, sp1 sp1Var) {
        gp7 gp7Var;
        int i;
        if (sp1Var instanceof gp7) {
            gp7Var = (gp7) sp1Var;
            int i2 = gp7Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gp7Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                gp7Var = new gp7(this, sp1Var);
            }
        } else {
            gp7Var = new gp7(this, sp1Var);
        }
        gp7 gp7Var2 = gp7Var;
        Object objC = gp7Var2.X;
        hr1 hr1Var = hr1.U;
        int i3 = gp7Var2.Z;
        eb2 eb2Var = null;
        if (i3 == 0) {
            fy9.e(objC);
            if (!this.g) {
                ol0 ol0Var = this.f;
                fw fwVar = mf0.a;
                if (ol0Var.U.c(mf0.a, null) != null) {
                    e83.s();
                    return null;
                }
                y01 y01Var = (y01) this.h.getValue();
                c56 c56Var = dp7Var.d;
                c56Var.getClass();
                if (c56Var.a != -1) {
                    c56 c56Var2 = dp7Var.d;
                    c56Var2.getClass();
                    i = c56Var2.a;
                } else {
                    i = 1;
                }
                y01Var.a(i);
                np7 np7Var = (np7) this.j.getValue();
                LinkedHashMap linkedHashMapD = n9a.d(dp7Var.a.a());
                cr4 cr4Var = v77.a;
                ry4 ry4VarA = ry4.a();
                for (Map.Entry entry : dp7Var.b.entrySet()) {
                    ry4VarA.a.put((String) entry.getKey(), entry.getValue());
                }
                Map mapSingletonMap = Collections.singletonMap(cr4Var, ry4VarA);
                mapSingletonMap.getClass();
                c56 c56Var3 = dp7Var.d;
                Set set = dp7Var.c;
                gp7Var2.Z = 1;
                objC = np7Var.c(linkedHashMapD, mapSingletonMap, linkedHashSet, c56Var3, set, gp7Var2);
                if (objC == hr1Var) {
                    return hr1Var;
                }
            }
            if (eb2Var == null) {
                return m;
            }
            return eb2Var;
        }
        if (i3 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(objC);
        eb2Var = (eb2) objC;
        if (eb2Var == null) {
            return m;
        }
        return eb2Var;
    }
}
