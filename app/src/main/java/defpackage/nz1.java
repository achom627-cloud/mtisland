package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nz1 implements ov1 {
    public final j17 U;
    public final gr1 V;
    public final tw0 W;
    public int Y;
    public dz6 Z;
    public final gh5 b0;
    public final g77 c0;
    public final g77 d0;
    public final gh5 e0;
    public final ez4 X = new ez4();
    public final oz1 a0 = new oz1();

    public nz1(j17 j17Var, List list, z09 z09Var, gr1 gr1Var) {
        this.U = j17Var;
        this.V = gr1Var;
        rp1 rp1Var = null;
        final byte b = 0;
        this.W = new tw0(9, new cz1(this, rp1Var, b));
        this.b0 = new gh5(this, list);
        this.c0 = new g77(new x83(this) { // from class: uy1
            public final /* synthetic */ nz1 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i = b;
                nz1 nz1Var = this.V;
                switch (i) {
                    case 0:
                        return nz1Var.U.a();
                    default:
                        return ((k17) nz1Var.c0.getValue()).a();
                }
            }
        });
        final int i = 1;
        this.d0 = new g77(new x83(this) { // from class: uy1
            public final /* synthetic */ nz1 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                nz1 nz1Var = this.V;
                switch (i2) {
                    case 0:
                        return nz1Var.U.a();
                    default:
                        return ((k17) nz1Var.c0.getValue()).a();
                }
            }
        });
        this.e0 = new gh5(gr1Var, new ip1(2, this), new xj1(12, b), new ou0(this, rp1Var, 25));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(nz1 nz1Var, sp1 sp1Var) {
        dz1 dz1Var;
        ez4 ez4Var;
        if (sp1Var instanceof dz1) {
            dz1Var = (dz1) sp1Var;
            int i = dz1Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                dz1Var.a0 = i - Integer.MIN_VALUE;
            } else {
                dz1Var = new dz1(nz1Var, sp1Var);
            }
        } else {
            dz1Var = new dz1(nz1Var, sp1Var);
        }
        Object obj = dz1Var.Y;
        int i2 = dz1Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            ez4 ez4Var2 = nz1Var.X;
            dz1Var.X = ez4Var2;
            dz1Var.a0 = 1;
            Object objH = ez4Var2.h(dz1Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
            ez4Var = ez4Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ez4Var = dz1Var.X;
            fy9.e(obj);
        }
        try {
            int i3 = nz1Var.Y - 1;
            nz1Var.Y = i3;
            if (i3 == 0) {
                dz6 dz6Var = nz1Var.Z;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                nz1Var.Z = null;
            }
            return mm7.a;
        } finally {
            ez4Var.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(nz1 nz1Var, tq4 tq4Var, sp1 sp1Var) {
        ez1 ez1Var;
        ei1 ei1Var;
        if (sp1Var instanceof ez1) {
            ez1Var = (ez1) sp1Var;
            int i = ez1Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ez1Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ez1Var = new ez1(nz1Var, sp1Var);
            }
        } else {
            ez1Var = new ez1(nz1Var, sp1Var);
        }
        Object g66Var = ez1Var.Y;
        int i2 = ez1Var.a0;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(g66Var);
            ei1 ei1Var2 = tq4Var.b;
            try {
                xq1 xq1Var = tq4Var.d;
                try {
                    xq1 xq1Var2 = ez1Var.V;
                    xq1Var2.getClass();
                    xq1 xq1VarF = xq1Var.F(xq1Var2);
                    ou0 ou0Var = new ou0(nz1Var, tq4Var, rp1Var, 23);
                    ez1Var.X = ei1Var2;
                    ez1Var.a0 = 1;
                    Object objG = t7a.g(xq1VarF, ou0Var, ez1Var);
                    hr1 hr1Var = hr1.U;
                    if (objG == hr1Var) {
                        return hr1Var;
                    }
                    g66Var = objG;
                    ei1Var = ei1Var2;
                } catch (Throwable th) {
                    th = th;
                    ei1Var = ei1Var2;
                    g66Var = new g66(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ei1Var = ez1Var.X;
            try {
                fy9.e(g66Var);
            } catch (Throwable th3) {
                th = th3;
                g66Var = new g66(th);
            }
        }
        Throwable thA = j66.a(g66Var);
        if (thA == null) {
            ei1Var.e0(g66Var);
        } else {
            ei1Var.y0(thA);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(nz1 nz1Var, sp1 sp1Var) {
        fz1 fz1Var;
        ez4 ez4Var;
        if (sp1Var instanceof fz1) {
            fz1Var = (fz1) sp1Var;
            int i = fz1Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fz1Var.a0 = i - Integer.MIN_VALUE;
            } else {
                fz1Var = new fz1(nz1Var, sp1Var);
            }
        } else {
            fz1Var = new fz1(nz1Var, sp1Var);
        }
        Object obj = fz1Var.Y;
        int i2 = fz1Var.a0;
        int i3 = 1;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            ez4 ez4Var2 = nz1Var.X;
            fz1Var.X = ez4Var2;
            fz1Var.a0 = 1;
            Object objH = ez4Var2.h(fz1Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
            ez4Var = ez4Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ez4Var = fz1Var.X;
            fy9.e(obj);
        }
        try {
            int i4 = nz1Var.Y + 1;
            nz1Var.Y = i4;
            if (i4 == 1) {
                nz1Var.Z = t7a.e(nz1Var.V, null, null, new zy1(nz1Var, rp1Var, i3), 3);
            }
            return mm7.a;
        } finally {
            ez4Var.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r1.H(r0) == r4) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(defpackage.nz1 r6, defpackage.sp1 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.gz1
            if (r0 == 0) goto L13
            r0 = r7
            gz1 r0 = (defpackage.gz1) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L18
        L13:
            gz1 r0 = new gz1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.Y
            int r1 = r0.a0
            r2 = 2
            r3 = 1
            hr1 r4 = defpackage.hr1.U
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            int r0 = r0.X
            defpackage.fy9.e(r7)     // Catch: java.lang.Throwable -> L2c
            goto L5c
        L2c:
            r7 = move-exception
            goto L63
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            r6 = 0
            return r6
        L35:
            defpackage.fy9.e(r7)
            goto L49
        L39:
            defpackage.fy9.e(r7)
            ys6 r7 = r6.g()
            r0.a0 = r3
            java.lang.Integer r7 = r7.a()
            if (r7 != r4) goto L49
            goto L5b
        L49:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            gh5 r1 = r6.b0     // Catch: java.lang.Throwable -> L5f
            r0.X = r7     // Catch: java.lang.Throwable -> L5f
            r0.a0 = r2     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r1.H(r0)     // Catch: java.lang.Throwable -> L5f
            if (r6 != r4) goto L5c
        L5b:
            return r4
        L5c:
            mm7 r6 = defpackage.mm7.a
            return r6
        L5f:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L63:
            oz1 r6 = r6.a0
            yz5 r1 = new yz5
            r1.<init>(r7, r0)
            r6.c(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz1.d(nz1, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (r11 == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
    
        if (r11 == r7) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(defpackage.nz1 r9, boolean r10, defpackage.rp1 r11) throws java.lang.Throwable {
        /*
            oz1 r0 = r9.a0
            boolean r1 = r11 instanceof defpackage.hz1
            if (r1 == 0) goto L15
            r1 = r11
            hz1 r1 = (defpackage.hz1) r1
            int r2 = r1.b0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.b0 = r2
            goto L1a
        L15:
            hz1 r1 = new hz1
            r1.<init>(r9, r11)
        L1a:
            java.lang.Object r11 = r1.Z
            int r2 = r1.b0
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            hr1 r7 = defpackage.hr1.U
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L31
            defpackage.fy9.e(r11)
            goto La4
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r9)
            return r6
        L37:
            defpackage.fy9.e(r11)
            goto L8c
        L3b:
            boolean r10 = r1.X
            mz6 r2 = r1.Y
            defpackage.fy9.e(r11)
            goto L5f
        L43:
            defpackage.fy9.e(r11)
            mz6 r2 = r0.b()
            boolean r11 = r2 instanceof defpackage.yl7
            if (r11 != 0) goto Lb8
            ys6 r11 = r9.g()
            r1.Y = r2
            r1.X = r10
            r1.b0 = r5
            java.lang.Integer r11 = r11.a()
            if (r11 != r7) goto L5f
            goto La3
        L5f:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            boolean r5 = r2 instanceof defpackage.iv1
            if (r5 == 0) goto L6f
            r8 = r2
            iv1 r8 = (defpackage.iv1) r8
            int r8 = r8.a
            goto L70
        L6f:
            r8 = -1
        L70:
            if (r5 == 0) goto L75
            if (r11 != r8) goto L75
            return r2
        L75:
            if (r10 == 0) goto L8f
            ys6 r10 = r9.g()
            xa r11 = new xa
            r2 = 5
            r11.<init>(r9, r6, r2)
            r1.Y = r6
            r1.b0 = r4
            java.lang.Object r11 = r10.b(r11, r1)
            if (r11 != r7) goto L8c
            goto La3
        L8c:
            ch5 r11 = (defpackage.ch5) r11
            goto La6
        L8f:
            ys6 r10 = r9.g()
            iz1 r11 = new iz1
            r2 = 0
            r11.<init>(r9, r8, r6, r2)
            r1.Y = r6
            r1.b0 = r3
            java.lang.Object r11 = r10.c(r11, r1)
            if (r11 != r7) goto La4
        La3:
            return r7
        La4:
            ch5 r11 = (defpackage.ch5) r11
        La6:
            java.lang.Object r9 = r11.U
            mz6 r9 = (defpackage.mz6) r9
            java.lang.Object r10 = r11.V
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb7
            r0.c(r9)
        Lb7:
            return r9
        Lb8:
            java.lang.String r9 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            defpackage.ev2.r(r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz1.e(nz1, boolean, rp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c2 A[Catch: mr1 -> 0x0097, TryCatch #2 {mr1 -> 0x0097, blocks: (B:36:0x0092, B:68:0x0114, B:41:0x009c, B:65:0x00f9, B:44:0x00a6, B:60:0x00dd, B:47:0x00ac, B:55:0x00c2, B:56:0x00c6, B:51:0x00b5, B:62:0x00e9), top: B:75:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0111, code lost:
    
        if (r11 == r5) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(defpackage.nz1 r9, boolean r10, defpackage.sp1 r11) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz1.f(nz1, boolean, sp1):java.lang.Object");
    }

    public final ys6 g() {
        return (ys6) this.d0.getValue();
    }

    public final Object h(sp1 sp1Var) {
        return ((k17) this.c0.getValue()).c(new az1(3, (rp1) null), sp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Object obj, boolean z, sp1 sp1Var) {
        lz1 lz1Var;
        h26 h26Var;
        if (sp1Var instanceof lz1) {
            lz1Var = (lz1) sp1Var;
            int i = lz1Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lz1Var.a0 = i - Integer.MIN_VALUE;
            } else {
                lz1Var = new lz1(this, sp1Var);
            }
        } else {
            lz1Var = new lz1(this, sp1Var);
        }
        Object obj2 = lz1Var.Y;
        int i2 = lz1Var.a0;
        if (i2 == 0) {
            fy9.e(obj2);
            h26 h26Var2 = new h26();
            k17 k17Var = (k17) this.c0.getValue();
            mz1 mz1Var = new mz1(h26Var2, this, obj, z, null);
            lz1Var.X = h26Var2;
            lz1Var.a0 = 1;
            Object objE = k17Var.e(mz1Var, lz1Var);
            hr1 hr1Var = hr1.U;
            if (objE == hr1Var) {
                return hr1Var;
            }
            h26Var = h26Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h26Var = lz1Var.X;
            fy9.e(obj2);
        }
        return new Integer(h26Var.U);
    }

    @Override // defpackage.ov1
    public final Object r(n93 n93Var, sp1 sp1Var) {
        co7 co7Var = (co7) sp1Var.i().Q(lo8.d0);
        if (co7Var != null) {
            co7Var.a(this);
        }
        return t7a.g(new co7(co7Var, this), new cz1(this, n93Var, (rp1) null), sp1Var);
    }

    @Override // defpackage.ov1
    public final t13 v() {
        return this.W;
    }
}
