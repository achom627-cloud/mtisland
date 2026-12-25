package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rm3 implements yw6 {
    public final int U;
    public final km3 V;
    public final mj7 W;
    public long X;
    public long Y;
    public final ArrayDeque Z;
    public boolean a0;
    public final pm3 b0;
    public final om3 c0;
    public final qm3 d0;
    public final qm3 e0;
    public pt2 f0;
    public IOException g0;

    public rm3(int i, km3 km3Var, boolean z, boolean z2, gj3 gj3Var) {
        km3Var.getClass();
        this.U = i;
        this.V = km3Var;
        this.W = new mj7(i);
        this.Y = km3Var.l0.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.Z = arrayDeque;
        this.b0 = new pm3(this, km3Var.k0.a(), z2);
        this.c0 = new om3(this, z);
        this.d0 = new qm3(this);
        this.e0 = new qm3(this);
        if (gj3Var == null) {
            if (i()) {
                return;
            }
            ev2.r("remotely-initiated streams should have headers");
            throw null;
        }
        if (i()) {
            ev2.r("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(gj3Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    public final void a() {
        boolean z;
        boolean zJ;
        TimeZone timeZone = n18.a;
        synchronized (this) {
            try {
                pm3 pm3Var = this.b0;
                if (pm3Var.V || !pm3Var.Y) {
                    z = false;
                } else {
                    om3 om3Var = this.c0;
                    if (om3Var.U || om3Var.W) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zJ = j();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(pt2.b0, null);
        } else {
            if (zJ) {
                return;
            }
            this.V.m(this.U);
        }
    }

    public final void b() throws IOException {
        om3 om3Var = this.c0;
        if (om3Var.W) {
            e83.i("stream closed");
            return;
        }
        if (om3Var.U) {
            e83.i("stream finished");
            return;
        }
        if (h() != null) {
            IOException iOException = this.g0;
            if (iOException != null) {
                throw iOException;
            }
            pt2 pt2VarH = h();
            pt2VarH.getClass();
            throw new w17(pt2VarH);
        }
    }

    public final void c(pt2 pt2Var, IOException iOException) {
        if (f(pt2Var, iOException)) {
            km3 km3Var = this.V;
            km3Var.getClass();
            km3Var.q0.z(this.U, pt2Var);
        }
    }

    @Override // defpackage.yw6
    public final void cancel() {
        g(pt2.b0);
    }

    @Override // defpackage.yw6
    public final ft6 d() {
        return this.c0;
    }

    @Override // defpackage.yw6
    public final ix6 e() {
        return this.b0;
    }

    public final boolean f(pt2 pt2Var, IOException iOException) {
        TimeZone timeZone = n18.a;
        synchronized (this) {
            if (h() != null) {
                return false;
            }
            this.f0 = pt2Var;
            this.g0 = iOException;
            notifyAll();
            if (this.b0.V && this.c0.U) {
                return false;
            }
            this.V.m(this.U);
            return true;
        }
    }

    public final void g(pt2 pt2Var) {
        if (f(pt2Var, null)) {
            this.V.z(this.U, pt2Var);
        }
    }

    public final pt2 h() {
        pt2 pt2Var;
        synchronized (this) {
            pt2Var = this.f0;
        }
        return pt2Var;
    }

    public final boolean i() {
        boolean z = (this.U & 1) == 1;
        this.V.getClass();
        return true == z;
    }

    public final boolean j() {
        synchronized (this) {
            try {
                if (h() != null) {
                    return false;
                }
                pm3 pm3Var = this.b0;
                if (pm3Var.V || pm3Var.Y) {
                    om3 om3Var = this.c0;
                    if ((om3Var.U || om3Var.W) && this.a0) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(gj3 gj3Var, boolean z) {
        boolean zJ;
        gj3Var.getClass();
        TimeZone timeZone = n18.a;
        synchronized (this) {
            try {
                if (this.a0 && gj3Var.b(":status") == null && gj3Var.b(":method") == null) {
                    this.b0.getClass();
                } else {
                    this.a0 = true;
                    this.Z.add(gj3Var);
                }
                if (z) {
                    this.b0.V = true;
                }
                zJ = j();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zJ) {
            return;
        }
        this.V.m(this.U);
    }
}
