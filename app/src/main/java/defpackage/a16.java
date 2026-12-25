package defpackage;

import android.view.Surface;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a16 implements xs3 {
    public boolean U;
    public final Object V;
    public int W;
    public final Object X;
    public final Object Y;
    public Object Z;
    public final Object a0;

    public a16(m8 m8Var, zm4 zm4Var, o06 o06Var, boolean z) {
        List<Proxy> listSelect;
        List listJ;
        zm4Var.getClass();
        this.X = m8Var;
        this.Y = zm4Var;
        this.Z = o06Var;
        this.U = z;
        this.V = kr2.U;
        this.a0 = new ArrayList();
        op3 op3Var = m8Var.h;
        o06Var.Y.getClass();
        op3Var.getClass();
        URI uriG = op3Var.g();
        if (uriG.getHost() == null) {
            listJ = n18.j(new Proxy[]{Proxy.NO_PROXY});
        } else {
            try {
                listSelect = m8Var.g.select(uriG);
            } catch (IllegalArgumentException unused) {
                listSelect = null;
            }
            listJ = (listSelect == null || listSelect.isEmpty()) ? n18.j(new Proxy[]{Proxy.NO_PROXY}) : n18.i(listSelect);
        }
        this.V = listJ;
        this.W = 0;
        fv2 fv2Var = ((o06) this.Z).Y;
        List list = (List) this.V;
        fv2Var.getClass();
        list.getClass();
    }

    public boolean a() {
        return this.W < ((List) this.V).size() || !((ArrayList) this.a0).isEmpty();
    }

    @Override // defpackage.xs3
    public int b() {
        int iB;
        synchronized (this.X) {
            iB = ((xs3) this.Y).b();
        }
        return iB;
    }

    @Override // defpackage.xs3
    public int c() {
        int iC;
        synchronized (this.X) {
            iC = ((xs3) this.Y).c();
        }
        return iC;
    }

    @Override // defpackage.xs3
    public void close() {
        synchronized (this.X) {
            try {
                Surface surface = (Surface) this.V;
                if (surface != null) {
                    surface.release();
                }
                ((xs3) this.Y).close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public Object d(sp1 sp1Var) {
        y06 y06Var;
        hs2 hs2Var;
        ct3 ct3Var = (ct3) this.X;
        int i = this.W;
        if (sp1Var instanceof y06) {
            y06Var = (y06) sp1Var;
            int i2 = y06Var.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y06Var.a0 = i2 - Integer.MIN_VALUE;
            } else {
                y06Var = new y06(this, sp1Var);
            }
        } else {
            y06Var = new y06(this, sp1Var);
        }
        y06 y06Var2 = y06Var;
        Object objD = y06Var2.Y;
        int i3 = y06Var2.a0;
        if (i3 == 0) {
            fy9.e(objD);
            Object obj = this.V;
            hs2 hs2Var2 = (hs2) ((List) obj).get(i);
            a16 a16Var = new a16(ct3Var, (List) obj, i + 1, (ct3) this.Y, (gt6) this.Z, (sv4) this.a0, this.U);
            y06Var2.X = hs2Var2;
            y06Var2.a0 = 1;
            objD = hs2Var2.d(a16Var, y06Var2);
            hr1 hr1Var = hr1.U;
            if (objD == hr1Var) {
                return hr1Var;
            }
            hs2Var = hs2Var2;
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hs2Var = y06Var2.X;
            fy9.e(objD);
        }
        gt3 gt3Var = (gt3) objD;
        ct3 ct3VarG = gt3Var.g();
        if (ct3VarG.a != ct3Var.a) {
            ev2.p("Interceptor '", hs2Var, "' cannot modify the request's context.");
            return null;
        }
        if (ct3VarG.b == q85.a) {
            ev2.p("Interceptor '", hs2Var, "' cannot set the request's data to null.");
            return null;
        }
        if (ct3VarG.c != ct3Var.c) {
            ev2.p("Interceptor '", hs2Var, "' cannot modify the request's target.");
            return null;
        }
        if (ct3VarG.o == ct3Var.o) {
            return gt3Var;
        }
        ev2.p("Interceptor '", hs2Var, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.");
        return null;
    }

    public void e() {
        synchronized (this.X) {
            try {
                this.U = true;
                ((xs3) this.Y).j();
                if (this.W == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xs3
    public us3 f() {
        xr3 xr3Var;
        synchronized (this.X) {
            us3 us3VarF = ((xs3) this.Y).f();
            if (us3VarF != null) {
                this.W++;
                xr3Var = new xr3(us3VarF);
                xr3Var.g((wr3) this.a0);
            } else {
                xr3Var = null;
            }
        }
        return xr3Var;
    }

    @Override // defpackage.xs3
    public int g() {
        int iG;
        synchronized (this.X) {
            iG = ((xs3) this.Y).g();
        }
        return iG;
    }

    @Override // defpackage.xs3
    public Surface getSurface() {
        Surface surface;
        synchronized (this.X) {
            surface = ((xs3) this.Y).getSurface();
        }
        return surface;
    }

    @Override // defpackage.xs3
    public void j() {
        synchronized (this.X) {
            ((xs3) this.Y).j();
        }
    }

    @Override // defpackage.xs3
    public void k(ws3 ws3Var, Executor executor) {
        synchronized (this.X) {
            ((xs3) this.Y).k(new d11(5, this, ws3Var), executor);
        }
    }

    @Override // defpackage.xs3
    public int m() {
        int iM;
        synchronized (this.X) {
            iM = ((xs3) this.Y).m();
        }
        return iM;
    }

    @Override // defpackage.xs3
    public us3 n() {
        xr3 xr3Var;
        synchronized (this.X) {
            us3 us3VarN = ((xs3) this.Y).n();
            if (us3VarN != null) {
                this.W++;
                xr3Var = new xr3(us3VarN);
                xr3Var.g((wr3) this.a0);
            } else {
                xr3Var = null;
            }
        }
        return xr3Var;
    }

    public a16(ct3 ct3Var, List list, int i, ct3 ct3Var2, gt6 gt6Var, sv4 sv4Var, boolean z) {
        this.X = ct3Var;
        this.V = list;
        this.W = i;
        this.Y = ct3Var2;
        this.Z = gt6Var;
        this.a0 = sv4Var;
        this.U = z;
    }

    public a16(xs3 xs3Var) {
        this.X = new Object();
        this.W = 0;
        this.U = false;
        this.a0 = new wr3(1, this);
        this.Y = xs3Var;
        this.V = xs3Var.getSurface();
    }
}
