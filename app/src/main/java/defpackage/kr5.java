package defpackage;

import android.database.SQLException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kr5 implements mh7, sz5 {
    public final k6a a;
    public final um1 b;
    public final boolean c;
    public final rs d;
    public volatile boolean e;

    public kr5(k6a k6aVar, um1 um1Var, boolean z) {
        k6aVar.getClass();
        this.a = k6aVar;
        this.b = um1Var;
        this.c = z;
        this.d = new rs();
    }

    @Override // defpackage.mh7
    public final Object a(lh7 lh7Var, n93 n93Var, e67 e67Var) {
        if (this.e) {
            dz9.d("Connection is recycled", 21);
            throw null;
        }
        xq1 xq1Var = e67Var.V;
        xq1Var.getClass();
        im1 im1Var = (im1) xq1Var.Q(this.a);
        if (im1Var != null && im1Var.V == this) {
            return g(lh7Var, n93Var, e67Var);
        }
        dz9.d("Attempted to use connection on a different coroutine", 21);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.dr5
    public final Object b(String str, z83 z83Var, sp1 sp1Var) {
        jr5 jr5Var;
        um1 um1Var;
        if (sp1Var instanceof jr5) {
            jr5Var = (jr5) sp1Var;
            int i = jr5Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jr5Var.c0 = i - Integer.MIN_VALUE;
            } else {
                jr5Var = new jr5(this, sp1Var);
            }
        } else {
            jr5Var = new jr5(this, sp1Var);
        }
        Object obj = jr5Var.a0;
        hr1 hr1Var = hr1.U;
        int i2 = jr5Var.c0;
        if (i2 == 0) {
            fy9.e(obj);
            if (this.e) {
                dz9.d("Connection is recycled", 21);
                throw null;
            }
            xq1 xq1Var = jr5Var.V;
            xq1Var.getClass();
            im1 im1Var = (im1) xq1Var.Q(this.a);
            if (im1Var == null || im1Var.V != this) {
                dz9.d("Attempted to use connection on a different coroutine", 21);
                throw null;
            }
            um1Var = this.b;
            jr5Var.X = str;
            jr5Var.Y = z83Var;
            jr5Var.Z = um1Var;
            jr5Var.c0 = 1;
            if (um1Var.V.h(jr5Var) == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            um1 um1Var2 = jr5Var.Z;
            z83Var = jr5Var.Y;
            String str2 = jr5Var.X;
            fy9.e(obj);
            um1Var = um1Var2;
            str = str2;
        }
        try {
            er5 er5Var = new er5(this, this.b.r0(str));
            try {
                Object objN = z83Var.n(er5Var);
                q4a.c(er5Var, null);
                um1Var.g(null);
                return objN;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    q4a.c(er5Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            um1Var.g(null);
            throw th3;
        }
    }

    @Override // defpackage.sz5
    public final l96 c() {
        return this.b;
    }

    @Override // defpackage.mh7
    public final Boolean d(rp1 rp1Var) {
        if (this.e) {
            dz9.d("Connection is recycled", 21);
            throw null;
        }
        xq1 xq1Var = ((sp1) rp1Var).V;
        xq1Var.getClass();
        im1 im1Var = (im1) xq1Var.Q(this.a);
        if (im1Var != null && im1Var.V == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.U.M());
        }
        dz9.d("Attempted to use connection on a different coroutine", 21);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(lh7 lh7Var, sp1 sp1Var) {
        gr5 gr5Var;
        um1 um1Var;
        rs rsVar = this.d;
        if (sp1Var instanceof gr5) {
            gr5Var = (gr5) sp1Var;
            int i = gr5Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gr5Var.b0 = i - Integer.MIN_VALUE;
            } else {
                gr5Var = new gr5(this, sp1Var);
            }
        } else {
            gr5Var = new gr5(this, sp1Var);
        }
        Object obj = gr5Var.Z;
        int i2 = gr5Var.b0;
        um1 um1Var2 = this.b;
        if (i2 == 0) {
            fy9.e(obj);
            gr5Var.X = lh7Var;
            gr5Var.Y = um1Var2;
            gr5Var.b0 = 1;
            Object objH = um1Var2.V.h(gr5Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
            um1Var = um1Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            um1 um1Var3 = gr5Var.Y;
            lh7 lh7Var2 = gr5Var.X;
            fy9.e(obj);
            um1Var = um1Var3;
            lh7Var = lh7Var2;
        }
        try {
            int i3 = rsVar.W;
            if (rsVar.isEmpty()) {
                int iOrdinal = lh7Var.ordinal();
                if (iOrdinal == 0) {
                    dz9.b(um1Var2, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    dz9.b(um1Var2, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new ii1();
                    }
                    dz9.b(um1Var2, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                dz9.b(um1Var2, "SAVEPOINT '" + i3 + '\'');
            }
            rsVar.addLast(new fr5(i3));
            mm7 mm7Var = mm7.a;
            um1Var.g(null);
            return mm7Var;
        } catch (Throwable th) {
            um1Var.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(boolean z, sp1 sp1Var) {
        hr5 hr5Var;
        um1 um1Var;
        rs rsVar = this.d;
        if (sp1Var instanceof hr5) {
            hr5Var = (hr5) sp1Var;
            int i = hr5Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hr5Var.b0 = i - Integer.MIN_VALUE;
            } else {
                hr5Var = new hr5(this, sp1Var);
            }
        } else {
            hr5Var = new hr5(this, sp1Var);
        }
        Object obj = hr5Var.Z;
        int i2 = hr5Var.b0;
        um1 um1Var2 = this.b;
        if (i2 == 0) {
            fy9.e(obj);
            hr5Var.Y = um1Var2;
            hr5Var.X = z;
            hr5Var.b0 = 1;
            Object objH = um1Var2.V.h(hr5Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
            um1Var = um1Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = hr5Var.X;
            um1Var = hr5Var.Y;
            fy9.e(obj);
        }
        try {
            if (rsVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            fr5 fr5Var = (fr5) df1.a0(rsVar);
            if (z) {
                fr5Var.getClass();
                if (rsVar.isEmpty()) {
                    dz9.b(um1Var2, "END TRANSACTION");
                } else {
                    dz9.b(um1Var2, "RELEASE SAVEPOINT '" + fr5Var.a + '\'');
                }
            } else if (rsVar.isEmpty()) {
                dz9.b(um1Var2, "ROLLBACK TRANSACTION");
            } else {
                dz9.b(um1Var2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + fr5Var.a + '\'');
            }
            mm7 mm7Var = mm7.a;
            um1Var.g(null);
            return mm7Var;
        } catch (Throwable th) {
            um1Var.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(lh7 lh7Var, n93 n93Var, sp1 sp1Var) throws Throwable {
        ir5 ir5Var;
        SQLException e;
        Throwable th;
        int i;
        boolean z;
        if (sp1Var instanceof ir5) {
            ir5Var = (ir5) sp1Var;
            int i2 = ir5Var.c0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ir5Var.c0 = i2 - Integer.MIN_VALUE;
            } else {
                ir5Var = new ir5(this, sp1Var);
            }
        } else {
            ir5Var = new ir5(this, sp1Var);
        }
        Object objK = ir5Var.a0;
        int i3 = ir5Var.c0;
        Object obj = hr1.U;
        try {
            if (i3 == 0) {
                fy9.e(objK);
                if (lh7Var == null) {
                    lh7Var = lh7.U;
                }
                ir5Var.X = n93Var;
                ir5Var.c0 = 1;
                if (e(lh7Var, ir5Var) != obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                n93Var = (n93) ir5Var.X;
                fy9.e(objK);
            } else {
                if (i3 != 2) {
                    if (i3 == 3 || i3 == 4) {
                        Object obj2 = ir5Var.X;
                        fy9.e(objK);
                        return obj2;
                    }
                    if (i3 != 5) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = ir5Var.Y;
                    th = (Throwable) ir5Var.X;
                    try {
                        fy9.e(objK);
                        throw th;
                    } catch (SQLException e2) {
                        e = e2;
                        if (th != null) {
                            throw e;
                        }
                        fv9.a(th, e);
                        throw th;
                    }
                }
                i = ir5Var.Z;
                fy9.e(objK);
            }
            z = i != 0;
            ir5Var.X = objK;
            ir5Var.c0 = 3;
            if (f(z, ir5Var) != obj) {
                return obj;
            }
            return objK;
            si5 si5Var = new si5(1, this);
            ir5Var.X = null;
            ir5Var.Z = 1;
            ir5Var.c0 = 2;
            objK = n93Var.k(si5Var, ir5Var);
            if (objK != obj) {
                i = 1;
                if (i != 0) {
                }
                ir5Var.X = objK;
                ir5Var.c0 = 3;
                if (f(z, ir5Var) != obj) {
                    return objK;
                }
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                try {
                    ir5Var.X = th;
                    ir5Var.Y = th3;
                    ir5Var.c0 = 5;
                    if (f(false, ir5Var) != obj) {
                        throw th3;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    th = th3;
                    if (th != null) {
                        throw e;
                    }
                    fv9.a(th, e);
                    throw th;
                }
            }
        }
    }
}
