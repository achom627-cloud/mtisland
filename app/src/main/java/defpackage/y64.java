package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y64 {
    public final u64 a;
    public boolean b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public gh4 q;
    public q64 d = q64.Y;
    public final rn4 p = new rn4(this);

    public y64(u64 u64Var) {
        this.a = u64Var;
    }

    public final z35 a() {
        return (z35) this.a.z0.e;
    }

    public final void b() {
        q64 q64Var = this.a.A0.d;
        q64 q64Var2 = q64.W;
        q64 q64Var3 = q64.X;
        if (q64Var == q64Var2 || q64Var == q64Var3) {
            if (this.p.v0) {
                g(true);
            } else {
                f(true);
            }
        }
        if (q64Var == q64Var3) {
            gh4 gh4Var = this.q;
            if (gh4Var == null || !gh4Var.p0) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j) {
        gh4 gh4Var = this.q;
        if (gh4Var != null) {
            y64 y64Var = gh4Var.Z;
            y64Var.d = q64.V;
            u64 u64Var = y64Var.a;
            y64Var.e = false;
            gh4Var.t0 = j;
            qf5 snapshotObserver = ((uc) x64.a(u64Var)).getSnapshotObserver();
            eh4 eh4Var = gh4Var.u0;
            snapshotObserver.a.d(u64Var, snapshotObserver.b, eh4Var);
            y64Var.f = true;
            y64Var.g = true;
            boolean zB = m8a.b(u64Var);
            rn4 rn4Var = y64Var.p;
            if (zB) {
                rn4Var.q0 = true;
                rn4Var.r0 = true;
            } else {
                rn4Var.p0 = true;
            }
            y64Var.d = q64.Y;
        }
    }

    public final void d(int i) {
        int i2 = this.l;
        this.l = i;
        if ((i2 == 0) != (i == 0)) {
            u64 u64VarU = this.a.u();
            y64 y64Var = u64VarU != null ? u64VarU.A0 : null;
            if (y64Var != null) {
                int i3 = y64Var.l;
                if (i == 0) {
                    y64Var.d(i3 - 1);
                } else {
                    y64Var.d(i3 + 1);
                }
            }
        }
    }

    public final void e(int i) {
        int i2 = this.o;
        this.o = i;
        if ((i2 == 0) != (i == 0)) {
            u64 u64VarU = this.a.u();
            y64 y64Var = u64VarU != null ? u64VarU.A0 : null;
            if (y64Var != null) {
                int i3 = y64Var.o;
                if (i == 0) {
                    y64Var.e(i3 - 1);
                } else {
                    y64Var.e(i3 + 1);
                }
            }
        }
    }

    public final void f(boolean z) {
        if (this.k != z) {
            this.k = z;
            if (z && !this.j) {
                d(this.l + 1);
            } else {
                if (z || this.j) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (z && !this.k) {
                d(this.l + 1);
            } else {
                if (z || this.k) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (z && !this.m) {
                e(this.o + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void i(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.n) {
                e(this.o + 1);
            } else {
                if (z || this.n) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void j() {
        rn4 rn4Var = this.p;
        y64 y64Var = rn4Var.Z;
        Object obj = rn4Var.m0;
        u64 u64Var = this.a;
        if ((obj != null || y64Var.a().l() != null) && rn4Var.l0) {
            rn4Var.l0 = false;
            rn4Var.m0 = y64Var.a().l();
            u64 u64VarU = u64Var.u();
            if (u64VarU != null) {
                u64.W(u64VarU, false, 7);
            }
        }
        gh4 gh4Var = this.q;
        if (gh4Var != null) {
            y64 y64Var2 = gh4Var.Z;
            if (gh4Var.s0 == null) {
                ch4 ch4VarD1 = y64Var2.a().d1();
                ch4VarD1.getClass();
                if (ch4VarD1.o0.l() == null) {
                    return;
                }
            }
            if (gh4Var.r0) {
                gh4Var.r0 = false;
                ch4 ch4VarD2 = y64Var2.a().d1();
                ch4VarD2.getClass();
                gh4Var.s0 = ch4VarD2.o0.l();
                if (m8a.b(u64Var)) {
                    u64 u64VarU2 = u64Var.u();
                    if (u64VarU2 != null) {
                        u64.W(u64VarU2, false, 7);
                        return;
                    }
                    return;
                }
                u64 u64VarU3 = u64Var.u();
                if (u64VarU3 != null) {
                    u64.U(u64VarU3, false, 7);
                }
            }
        }
    }
}
