package defpackage;

import android.content.Context;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kk0 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public final Object g;
    public final Object h;

    public kk0(int i) {
        switch (i) {
            case 2:
                Boolean bool = Boolean.FALSE;
                this.a = a5a.k(bool);
                this.b = new fi5(1.0f);
                this.c = a5a.k(bool);
                this.d = new fi5(1.0f);
                this.e = a5a.k(bool);
                this.f = a5a.k(new qh7(qh7.b));
                this.g = a5a.k(bool);
                this.h = a5a.k(new ef1(ef1.i));
                break;
            default:
                this.a = new Object();
                this.c = st3.W;
                this.g = new HashMap();
                this.h = new HashSet();
                break;
        }
    }

    public static final ch0 a(kk0 kk0Var, wj0 wj0Var) {
        Iterator it = wj0Var.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            rw rwVar = lb4.b;
            if (!oz3.d(rwVar, rwVar)) {
                synchronized (kx2.a) {
                }
                ((Context) kk0Var.f).getClass();
            }
        }
        return dh0.a;
    }

    public static final void b(kk0 kk0Var, int i) {
        uj0 uj0Var;
        ml0 ml0Var = (ml0) kk0Var.d;
        if (ml0Var != null) {
            ml0Var.getClass();
            gb gbVar = ml0Var.g;
            if (gbVar == null) {
                ev2.r("CameraX not initialized yet.");
                return;
            }
            lh0 lh0Var = (lh0) gbVar.f;
            synchronized (lh0Var.b) {
                lh0Var.e = i;
                uj0Var = lh0Var.c;
            }
            if (uj0Var == null) {
                return;
            }
            lh0Var.f = i == 2;
            Iterator it = uj0Var.c().iterator();
            it.getClass();
            while (it.hasNext()) {
                oi0 oi0Var = (oi0) it.next();
                qi0 qi0Var = oi0Var instanceof qi0 ? (qi0) oi0Var : null;
                if (qi0Var != null) {
                    if (i == 1) {
                        xp7 xp7Var = qi0Var.U;
                        synchronized (xp7Var.k) {
                            xp7Var.o = true;
                        }
                    } else if (i != 2) {
                        continue;
                    } else {
                        xp7 xp7Var2 = qi0Var.U;
                        synchronized (xp7Var2.k) {
                            xp7Var2.o = false;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0077 A[Catch: all -> 0x0074, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:5:0x003d, B:7:0x0050, B:9:0x005c, B:11:0x0060, B:17:0x006e, B:18:0x0071, B:22:0x0077), top: B:72:0x003d, outer: #3 }] */
    /* JADX WARN: Type inference failed for: r18v1, types: [oi0, s4] */
    public static tb4 c(kk0 kk0Var, fc4 fc4Var, wj0 wj0Var, ra4 ra4Var) {
        tb4 tb4VarB;
        Collection collectionUnmodifiableCollection;
        Object obj;
        boolean zContains;
        t4 t4Var;
        fw3 fw3Var = fw3.Y;
        ln4.e("CX:bindToLifecycle-internal");
        try {
            saa.a();
            ml0 ml0Var = (ml0) kk0Var.d;
            ml0Var.getClass();
            oi0 oi0VarC = wj0Var.c(ml0Var.a.c());
            oi0VarC.getClass();
            oi0VarC.l(true);
            s4 s4VarD = kk0Var.d(wj0Var);
            Object obj2 = null;
            ji0 ji0VarC = z9a.c(s4VarD, null);
            xb4 xb4Var = (xb4) kk0Var.e;
            xb4Var.getClass();
            synchronized (xb4Var.a) {
                try {
                    tb4VarB = (tb4) xb4Var.b.get(new tw(System.identityHashCode(fc4Var), ji0VarC));
                    if (tb4VarB != null) {
                        gl0 gl0Var = tb4VarB.W;
                        if (gl0Var.U.U.f() || ((t4Var = gl0Var.V) != null && t4Var.U.f())) {
                            xb4Var.k(tb4VarB);
                            tb4VarB = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            xb4 xb4Var2 = (xb4) kk0Var.e;
            xb4Var2.getClass();
            synchronized (xb4Var2.a) {
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(xb4Var2.b.values());
            }
            for (to7 to7Var : (List) ra4Var.g) {
                for (Object obj3 : collectionUnmodifiableCollection) {
                    obj3.getClass();
                    tb4 tb4Var = (tb4) obj3;
                    synchronized (tb4Var.U) {
                        obj = obj2;
                        zContains = ((ArrayList) tb4Var.W.A()).contains(to7Var);
                    }
                    if (zContains && !oz3.d(tb4Var.n(), fc4Var)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{to7Var}, 1)));
                    }
                    obj2 = obj;
                }
            }
            ?? r18 = obj2;
            if (tb4VarB == null) {
                xb4 xb4Var3 = (xb4) kk0Var.e;
                xb4Var3.getClass();
                ml0 ml0Var2 = (ml0) kk0Var.d;
                ml0Var2.getClass();
                gh5 gh5Var = ml0Var2.k;
                if (gh5Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                gl0 gl0Var2 = new gl0(oi0VarC, r18, s4VarD, r18, fw3Var, fw3Var, (lh0) gh5Var.W, (e26) gh5Var.Y, (tp7) gh5Var.X);
                ml0 ml0Var3 = (ml0) kk0Var.d;
                ml0Var3.getClass();
                tb4VarB = xb4Var3.b(fc4Var, gl0Var2, (o86) ml0Var3.o.getValue());
            }
            if (!((List) ra4Var.g).isEmpty()) {
                xb4 xb4Var4 = (xb4) kk0Var.e;
                xb4Var4.getClass();
                ml0 ml0Var4 = (ml0) kk0Var.d;
                ml0Var4.getClass();
                gb gbVar = ml0Var4.g;
                if (gbVar == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                xb4Var4.a(tb4VarB, ra4Var, (lh0) gbVar.f);
                ((HashSet) kk0Var.h).add(new tw(System.identityHashCode(fc4Var), ji0VarC));
            }
            Trace.endSection();
            return tb4VarB;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public s4 d(wj0 wj0Var) {
        Object s4Var;
        ln4.e("CX:getCameraInfo");
        try {
            ml0 ml0Var = (ml0) this.d;
            ml0Var.getClass();
            mi0 mi0VarM = wj0Var.c(ml0Var.a.c()).m();
            mi0VarM.getClass();
            ch0 ch0VarA = a(this, wj0Var);
            String strI = mi0VarM.i();
            strI.getClass();
            ji0 ji0VarA = z9a.a(strI, null, ch0VarA.U);
            synchronized (this.a) {
                s4Var = ((HashMap) this.g).get(ji0VarA);
                if (s4Var == null) {
                    s4Var = new s4(mi0VarM, ch0VarA);
                    ((HashMap) this.g).put(ji0VarA, s4Var);
                }
            }
            s4 s4Var2 = (s4) s4Var;
            Trace.endSection();
            return s4Var2;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void e(ml0 ml0Var, Context context) {
        pj0 pj0Var;
        synchronized (this.a) {
            this.d = ml0Var;
            this.f = context;
            if (ml0Var != null && (pj0Var = ml0Var.n) != null) {
                ii3 ii3VarG = faa.g();
                ii3VarG.getClass();
                pj0Var.n.add(new nj0(this, ii3VarG));
                ii3VarG.execute(new kj0(pj0Var, this));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object f(String str, int i, long j, xf0 xf0Var, qu quVar, sp1 sp1Var) {
        fk0 fk0Var;
        xf0 xf0Var2;
        qu quVar2;
        long j2;
        int i2;
        String str2;
        if (sp1Var instanceof fk0) {
            fk0Var = (fk0) sp1Var;
            int i3 = fk0Var.e0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fk0Var.e0 = i3 - Integer.MIN_VALUE;
            } else {
                fk0Var = new fk0(this, sp1Var);
            }
        } else {
            fk0Var = new fk0(this, sp1Var);
        }
        Object objG = fk0Var.c0;
        hr1 hr1Var = hr1.U;
        int i4 = fk0Var.e0;
        rp1 rp1Var = null;
        if (i4 == 0) {
            fy9.e(objG);
            cg0 cg0Var = (cg0) this.b;
            fk0Var.X = str;
            fk0Var.Y = xf0Var;
            fk0Var.Z = quVar;
            fk0Var.a0 = i;
            fk0Var.b0 = j;
            fk0Var.e0 = 1;
            synchronized (cg0Var.f) {
                vi0 vi0Var = (vi0) cg0Var.f.get(str);
                objG = vi0Var != null ? vi0Var : t7a.g(cg0Var.b.d, new p5(cg0Var, str, rp1Var, 25), fk0Var);
            }
            if (objG != hr1Var) {
                xf0Var2 = xf0Var;
                quVar2 = quVar;
                j2 = j;
                i2 = i;
                str2 = str;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                fy9.e(objG);
                return objG;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = fk0Var.b0;
        int i5 = fk0Var.a0;
        qu quVar3 = fk0Var.Z;
        xf0 xf0Var3 = fk0Var.Y;
        String str3 = fk0Var.X;
        fy9.e(objG);
        quVar2 = quVar3;
        j2 = j3;
        xf0Var2 = xf0Var3;
        str2 = str3;
        i2 = i5;
        o77 o77Var = (o77) this.e;
        zf0 zf0Var = (zf0) this.c;
        dg0 dg0Var = (dg0) this.d;
        he7 he7Var = (he7) this.g;
        xi0 xi0Var = (xi0) this.f;
        jk0 jk0Var = new jk0(this, str2, new xb(str2, (vi0) objG, i2, j2, o77Var, zf0Var, xf0Var2, dg0Var, he7Var, quVar2, xi0Var.a, xi0Var.b), null);
        fk0Var.X = null;
        fk0Var.Y = null;
        fk0Var.Z = null;
        fk0Var.e0 = 2;
        x37 x37Var = new x37(fk0Var, fk0Var.i());
        Object objB = f58.B(x37Var, true, x37Var, jk0Var);
        return objB == hr1Var ? hr1Var : objB;
    }

    public void g() {
        ln4.e("CX:unbindAll");
        try {
            saa.a();
            b(this, 0);
            xb4 xb4Var = (xb4) this.e;
            xb4Var.getClass();
            xb4Var.j((HashSet) this.h);
        } finally {
            Trace.endSection();
        }
    }

    public kk0(fw3 fw3Var, cg0 cg0Var, zf0 zf0Var, dg0 dg0Var, o77 o77Var, xi0 xi0Var, he7 he7Var) {
        cg0Var.getClass();
        zf0Var.getClass();
        dg0Var.getClass();
        o77Var.getClass();
        he7Var.getClass();
        this.a = fw3Var;
        this.b = cg0Var;
        this.c = zf0Var;
        this.d = dg0Var;
        this.e = o77Var;
        this.f = xi0Var;
        this.g = he7Var;
        this.h = new ei1();
    }
}
