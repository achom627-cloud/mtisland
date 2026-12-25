package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bq7 {
    public final cq7 a;
    public final cj0 b;
    public final eu3 c;
    public final lm6 d;
    public final Object e;
    public fb2 f;
    public final LinkedHashMap g;
    public LinkedHashMap h;
    public ei1 i;

    public bq7(cq7 cq7Var, cj0 cj0Var, eu3 eu3Var, lm6 lm6Var) {
        cq7Var.getClass();
        lm6Var.getClass();
        this.a = cq7Var;
        this.b = cj0Var;
        this.c = eu3Var;
        this.d = lm6Var;
        this.e = new Object();
        this.g = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(bq7 bq7Var, List list, long j, sp1 sp1Var) {
        zp7 zp7Var;
        if (sp1Var instanceof zp7) {
            zp7Var = (zp7) sp1Var;
            int i = zp7Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                zp7Var.Z = i - Integer.MIN_VALUE;
            } else {
                zp7Var = new zp7(bq7Var, sp1Var);
            }
        } else {
            zp7Var = new zp7(bq7Var, sp1Var);
        }
        Object objH = zp7Var.X;
        int i2 = zp7Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(objH);
            aq7 aq7Var = new aq7(list, rp1Var, 0);
            zp7Var.Z = 1;
            objH = i70.h(j, aq7Var, zp7Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objH);
        }
        List list2 = (List) objH;
        return list2 == null ? kr2.U : list2;
    }

    public static final void b(bq7 bq7Var) {
        Set setKeySet;
        wk0 wk0VarA = bq7Var.b.a();
        wk0VarA.getClass();
        synchronized (wk0VarA.a) {
            try {
                wk0VarA.c.add(bq7Var);
                LinkedHashMap linkedHashMap = wk0VarA.b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((Number) entry.getValue()).intValue() > 0) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                setKeySet = linkedHashMap2.keySet();
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            bq7Var.d((Surface) it.next());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object c(bq7 bq7Var, sp1 sp1Var) {
        yp7 yp7Var;
        if (sp1Var instanceof yp7) {
            yp7Var = (yp7) sp1Var;
            int i = yp7Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                yp7Var.Z = i - Integer.MIN_VALUE;
            } else {
                yp7Var = new yp7(bq7Var, sp1Var);
            }
        } else {
            yp7Var = new yp7(bq7Var, sp1Var);
        }
        Object obj = yp7Var.X;
        hr1 hr1Var = hr1.U;
        int i2 = yp7Var.Z;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    fy9.e(obj);
                    return obj;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
            synchronized (bq7Var.e) {
                fb2 fb2Var = bq7Var.f;
                if (fb2Var == null || bq7Var.i != null) {
                    return Boolean.FALSE;
                }
                yp7Var.Z = 1;
                Object objK = fb2Var.k(yp7Var);
                return objK == hr1Var ? hr1Var : objK;
            }
        } catch (CancellationException unused) {
            if (cba.f("CXCP", 5)) {
                Log.w("CXCP", "Surface setup was cancelled");
            }
            return Boolean.FALSE;
        }
    }

    public final void d(Surface surface) {
        db2 db2Var;
        surface.getClass();
        synchronized (this.e) {
            try {
                LinkedHashMap linkedHashMap = this.h;
                if (linkedHashMap != null && (db2Var = (db2) linkedHashMap.get(surface)) != null && !this.g.containsKey(surface)) {
                    if (cba.f("CXCP", 3)) {
                        Log.d("CXCP", "SurfaceActive " + db2Var + " in " + this);
                    }
                    this.g.put(surface, db2Var);
                    try {
                        db2Var.d();
                    } catch (cb2 e) {
                        if (cba.f("CXCP", 5)) {
                            Log.w("CXCP", "Error when " + surface + " going to increase the use count.", e);
                        }
                        lm6 lm6Var = this.d;
                        db2 db2Var2 = e.U;
                        db2Var2.getClass();
                        lm6Var.a(db2Var2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.e) {
            try {
                if (this.g.isEmpty() && this.h == null) {
                    if (cba.f("CXCP", 3)) {
                        Log.d("CXCP", this + " remove surface listener");
                    }
                    wk0 wk0VarA = this.b.a();
                    wk0VarA.getClass();
                    synchronized (wk0VarA.a) {
                        wk0VarA.c.remove(this);
                    }
                    ei1 ei1Var = this.i;
                    if (ei1Var != null) {
                        ei1Var.e0(mm7.a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
