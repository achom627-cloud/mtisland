package defpackage;

import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fw2 {
    public final o06 a;
    public final iw2 b;
    public final hw2 c;
    public boolean d;
    public boolean e;

    public fw2(o06 o06Var, iw2 iw2Var, hw2 hw2Var) {
        iw2Var.getClass();
        this.a = o06Var;
        this.b = iw2Var;
        this.c = hw2Var;
    }

    public static IOException a(fw2 fw2Var, boolean z, IOException iOException, int i) {
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & 8) == 0;
        if (iOException != null) {
            fw2Var.f(iOException);
        }
        if (z3) {
            fv2 fv2Var = fw2Var.a.Y;
            if (iOException != null) {
                fv2Var.getClass();
            } else {
                fv2Var.getClass();
            }
        }
        if (z2) {
            fv2 fv2Var2 = fw2Var.a.Y;
            if (iOException != null) {
                fv2Var2.getClass();
            } else {
                fv2Var2.getClass();
            }
        }
        return fw2Var.a.h(fw2Var, z3 && !z, z2 && !z, z2 && z, z3 && z, iOException);
    }

    public final dw2 b(l46 l46Var, boolean z) {
        l46Var.getClass();
        this.d = z;
        p46 p46Var = l46Var.d;
        p46Var.getClass();
        long jA = p46Var.a();
        this.a.Y.getClass();
        return new dw2(this, this.c.i(l46Var, jA), jA, false);
    }

    public final p06 c() {
        gw2 gw2VarG = this.c.g();
        p06 p06Var = gw2VarG instanceof p06 ? (p06) gw2VarG : null;
        if (p06Var != null) {
            return p06Var;
        }
        ev2.r("no connection for CONNECT tunnels");
        return null;
    }

    public final c16 d(w56 w56Var) throws IOException {
        fw2 fw2Var;
        try {
            String strB = w56Var.Z.b("Content-Type");
            if (strB == null) {
                strB = null;
            }
            long jH = this.c.h(w56Var);
            fw2Var = this;
            try {
                return new c16(strB, jH, new k06(new ew2(fw2Var, this.c.a(w56Var), jH, false)));
            } catch (IOException e) {
                e = e;
                IOException iOException = e;
                fw2Var.a.Y.getClass();
                fw2Var.f(iOException);
                throw iOException;
            }
        } catch (IOException e2) {
            e = e2;
            fw2Var = this;
        }
    }

    public final v56 e(boolean z) throws IOException {
        try {
            v56 v56VarJ = this.c.j(z);
            if (v56VarJ == null) {
                return v56VarJ;
            }
            v56VarJ.n = this;
            return v56VarJ;
        } catch (IOException e) {
            this.a.Y.getClass();
            f(e);
            throw e;
        }
    }

    public final void f(IOException iOException) {
        this.e = true;
        this.c.g().b(this.a, iOException);
    }

    public final ic1 g() throws SocketException {
        o06 o06Var = this.a;
        if (o06Var.e0) {
            ev2.r("Check failed.");
            return null;
        }
        o06Var.e0 = true;
        o06Var.Z.i();
        synchronized (o06Var) {
            if (o06Var.m0 == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (o06Var.i0 || o06Var.j0) {
                throw new IllegalStateException("Check failed.");
            }
            if (o06Var.g0) {
                throw new IllegalStateException("Check failed.");
            }
            if (!o06Var.h0) {
                throw new IllegalStateException("Check failed.");
            }
            o06Var.h0 = false;
            o06Var.i0 = true;
            o06Var.j0 = true;
        }
        gw2 gw2VarG = this.c.g();
        gw2VarG.getClass();
        p06 p06Var = (p06) gw2VarG;
        p06Var.e.setSoTimeout(0);
        p06Var.h();
        return new ic1(this);
    }
}
