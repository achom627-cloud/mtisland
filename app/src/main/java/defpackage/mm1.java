package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mm1 implements jm1 {
    public final cr5 U;
    public final cr5 V;
    public final k6a W;
    public final ThreadLocal X;
    public volatile boolean Y;
    public final long Z;
    public final int a0;

    public mm1(final fw3 fw3Var, final String str, int i) {
        str.getClass();
        this.W = new k6a(13);
        this.X = new ThreadLocal();
        wd1 wd1Var = rk2.V;
        this.Z = ag9.j(30, wk2.SECONDS);
        this.a0 = 2;
        if (i <= 0) {
            ev2.o("Maximum number of readers must be greater than 0");
            throw null;
        }
        final int i2 = 0;
        this.U = new cr5(i, new x83() { // from class: km1
            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                String str2 = str;
                fw3 fw3Var2 = fw3Var;
                switch (i3) {
                    case 0:
                        l96 l96VarD = fw3Var2.d(str2);
                        dz9.b(l96VarD, "PRAGMA query_only = 1");
                        return l96VarD;
                    default:
                        return fw3Var2.d(str2);
                }
            }
        });
        final int i3 = 1;
        this.V = new cr5(1, new x83() { // from class: km1
            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                String str2 = str;
                fw3 fw3Var2 = fw3Var;
                switch (i4) {
                    case 0:
                        l96 l96VarD = fw3Var2.d(str2);
                        dz9.b(l96VarD, "PRAGMA query_only = 1");
                        return l96VarD;
                    default:
                        return fw3Var2.d(str2);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0148 A[Catch: all -> 0x01a3, TRY_LEAVE, TryCatch #0 {all -> 0x01a3, blocks: (B:64:0x0121, B:69:0x013d, B:71:0x0148, B:86:0x01a7, B:87:0x01ae), top: B:107:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x017c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0184  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a7 A[Catch: all -> 0x01a3, TRY_ENTER, TryCatch #0 {all -> 0x01a3, blocks: (B:64:0x0121, B:69:0x013d, B:71:0x0148, B:86:0x01a7, B:87:0x01ae), top: B:107:0x0121 }] */
    @Override // defpackage.jm1
    public final Object H(boolean z, n93 n93Var, sp1 sp1Var) throws Throwable {
        lm1 lm1Var;
        j26 j26Var;
        Throwable th;
        cr5 cr5Var;
        n93 n93Var2;
        xq1 xq1Var;
        k6a k6aVar;
        cr5 cr5Var2;
        j26 j26Var2;
        boolean z2;
        Object obj;
        j26 j26Var3;
        kr5 kr5Var;
        boolean z3 = z;
        if (sp1Var instanceof lm1) {
            lm1Var = (lm1) sp1Var;
            int i = lm1Var.g0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lm1Var.g0 = i - Integer.MIN_VALUE;
            } else {
                lm1Var = new lm1(this, sp1Var);
            }
        } else {
            lm1Var = new lm1(this, sp1Var);
        }
        Object objG = lm1Var.e0;
        hr1 hr1Var = hr1.U;
        int i2 = lm1Var.g0;
        rp1 rp1Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                fy9.e(objG);
                return objG;
            }
            if (i2 == 2) {
                fy9.e(objG);
                return objG;
            }
            if (i2 == 3) {
                z3 = lm1Var.X;
                k6aVar = lm1Var.d0;
                j26 j26Var4 = lm1Var.c0;
                xq1Var = lm1Var.b0;
                j26 j26Var5 = lm1Var.a0;
                cr5Var2 = (cr5) lm1Var.Z;
                n93Var2 = (n93) lm1Var.Y;
                try {
                    fy9.e(objG);
                    j26Var2 = j26Var4;
                    j26Var = j26Var5;
                    try {
                        um1 um1Var = (um1) objG;
                        um1Var.getClass();
                        xq1Var.getClass();
                        um1Var.W = xq1Var;
                        um1Var.X = new Throwable();
                        if (this.U == this.V && z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        j26Var2.U = new kr5(k6aVar, um1Var, z2);
                        obj = j26Var.U;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        kr5 kr5Var2 = (kr5) obj;
                        im1 im1Var = new im1(this.W, kr5Var2);
                        ThreadLocal threadLocal = this.X;
                        threadLocal.getClass();
                        xq1 xq1VarH = e69.h(im1Var, new zd7(kr5Var2, threadLocal));
                        ou0 ou0Var = new ou0(n93Var2, j26Var, rp1Var, 16);
                        lm1Var.Y = cr5Var2;
                        lm1Var.Z = j26Var;
                        lm1Var.a0 = null;
                        lm1Var.b0 = null;
                        lm1Var.c0 = null;
                        lm1Var.d0 = null;
                        lm1Var.g0 = 4;
                        objG = t7a.g(xq1VarH, ou0Var, lm1Var);
                        if (objG != hr1Var) {
                            j26Var3 = j26Var;
                            cr5Var = cr5Var2;
                        }
                        return hr1Var;
                    } catch (Throwable th2) {
                        th = th2;
                        cr5Var = cr5Var2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j26Var = j26Var5;
                    cr5Var = cr5Var2;
                    throw th;
                }
            }
            if (i2 != 4) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26Var3 = (j26) lm1Var.Z;
            cr5Var = (cr5) lm1Var.Y;
            try {
                fy9.e(objG);
            } catch (Throwable th4) {
                j26Var = j26Var3;
                th = th4;
            }
            kr5Var = (kr5) j26Var3.U;
            if (kr5Var != null) {
                if (!kr5Var.e) {
                    kr5Var.e = true;
                    if (kr5Var.b.U.M()) {
                        dz9.b(kr5Var.b, "ROLLBACK TRANSACTION");
                    }
                }
                um1 um1Var2 = kr5Var.b;
                um1Var2.W = null;
                um1Var2.X = null;
                cr5Var.e(um1Var2);
            }
            return objG;
        }
        fy9.e(objG);
        if (this.Y) {
            dz9.d("Connection pool is closed", 21);
            throw null;
        }
        kr5 kr5Var3 = (kr5) this.X.get();
        if (kr5Var3 == null) {
            xq1 xq1Var2 = lm1Var.V;
            xq1Var2.getClass();
            im1 im1Var2 = (im1) xq1Var2.Q(this.W);
            kr5Var3 = im1Var2 != null ? im1Var2.V : null;
        }
        if (kr5Var3 == null) {
            cr5 cr5Var3 = z3 ? this.U : this.V;
            j26Var = new j26();
            try {
                xq1 xq1Var3 = lm1Var.V;
                xq1Var3.getClass();
                k6a k6aVar2 = this.W;
                long j = this.Z;
                i71 i71Var = new i71(this, z3, 1);
                lm1Var.Y = n93Var;
                lm1Var.Z = cr5Var3;
                lm1Var.a0 = j26Var;
                lm1Var.b0 = xq1Var3;
                lm1Var.c0 = j26Var;
                lm1Var.d0 = k6aVar2;
                lm1Var.X = z3;
                lm1Var.g0 = 3;
                Object objB = cr5Var3.b(j, i71Var, lm1Var);
                if (objB != hr1Var) {
                    n93Var2 = n93Var;
                    xq1Var = xq1Var3;
                    k6aVar = k6aVar2;
                    cr5Var2 = cr5Var3;
                    objG = objB;
                    j26Var2 = j26Var;
                    um1 um1Var3 = (um1) objG;
                    um1Var3.getClass();
                    xq1Var.getClass();
                    um1Var3.W = xq1Var;
                    um1Var3.X = new Throwable();
                    if (this.U == this.V) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    j26Var2.U = new kr5(k6aVar, um1Var3, z2);
                    obj = j26Var.U;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    kr5 kr5Var4 = (kr5) obj;
                    im1 im1Var3 = new im1(this.W, kr5Var4);
                    ThreadLocal threadLocal2 = this.X;
                    threadLocal2.getClass();
                    xq1 xq1VarH2 = e69.h(im1Var3, new zd7(kr5Var4, threadLocal2));
                    ou0 ou0Var2 = new ou0(n93Var2, j26Var, rp1Var, 16);
                    lm1Var.Y = cr5Var2;
                    lm1Var.Z = j26Var;
                    lm1Var.a0 = null;
                    lm1Var.b0 = null;
                    lm1Var.c0 = null;
                    lm1Var.d0 = null;
                    lm1Var.g0 = 4;
                    objG = t7a.g(xq1VarH2, ou0Var2, lm1Var);
                    if (objG != hr1Var) {
                        j26Var3 = j26Var;
                        cr5Var = cr5Var2;
                        kr5Var = (kr5) j26Var3.U;
                        if (kr5Var != null) {
                            if (!kr5Var.e) {
                                kr5Var.e = true;
                                if (kr5Var.b.U.M()) {
                                    dz9.b(kr5Var.b, "ROLLBACK TRANSACTION");
                                }
                            }
                            um1 um1Var4 = kr5Var.b;
                            um1Var4.W = null;
                            um1Var4.X = null;
                            cr5Var.e(um1Var4);
                        }
                        return objG;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                cr5Var = cr5Var3;
            }
        } else {
            if (!z3 && kr5Var3.c) {
                dz9.d("Cannot upgrade connection from reader to writer", 1);
                throw null;
            }
            xq1 xq1Var4 = lm1Var.V;
            xq1Var4.getClass();
            if (xq1Var4.Q(this.W) == null) {
                im1 im1Var4 = new im1(this.W, kr5Var3);
                ThreadLocal threadLocal3 = this.X;
                threadLocal3.getClass();
                xq1 xq1VarH3 = e69.h(im1Var4, new zd7(kr5Var3, threadLocal3));
                ou0 ou0Var3 = new ou0(n93Var, kr5Var3, rp1Var, 15);
                lm1Var.g0 = 1;
                Object objG2 = t7a.g(xq1VarH3, ou0Var3, lm1Var);
                if (objG2 != hr1Var) {
                    return objG2;
                }
            } else {
                lm1Var.g0 = 2;
                Object objK = n93Var.k(kr5Var3, lm1Var);
                if (objK != hr1Var) {
                    return objK;
                }
            }
        }
        return hr1Var;
        try {
            throw th;
        } catch (Throwable th6) {
            try {
                kr5 kr5Var5 = (kr5) j26Var.U;
                if (kr5Var5 == null) {
                    throw th6;
                }
                if (!kr5Var5.e) {
                    kr5Var5.e = true;
                    if (kr5Var5.b.U.M()) {
                        dz9.b(kr5Var5.b, "ROLLBACK TRANSACTION");
                    }
                }
                um1 um1Var5 = kr5Var5.b;
                um1Var5.W = null;
                um1Var5.X = null;
                cr5Var.e(um1Var5);
                throw th6;
            } catch (Throwable th7) {
                fv9.a(th, th7);
                throw th6;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.Y) {
            return;
        }
        this.Y = true;
        this.U.c();
        this.V.c();
    }

    public mm1(fw3 fw3Var) {
        this.W = new k6a(13);
        this.X = new ThreadLocal();
        wd1 wd1Var = rk2.V;
        this.Z = ag9.j(30, wk2.SECONDS);
        this.a0 = 2;
        cr5 cr5Var = new cr5(1, new o8(23, fw3Var));
        this.U = cr5Var;
        this.V = cr5Var;
    }
}
