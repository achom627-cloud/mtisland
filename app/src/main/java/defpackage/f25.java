package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f25 extends ku4 implements oi7, y15 {
    public y15 i0;
    public b25 j0;
    public f25 k0;
    public final String l0;

    public f25(y15 y15Var, b25 b25Var) {
        this.i0 = y15Var;
        this.j0 = b25Var == null ? new b25() : b25Var;
        this.l0 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // defpackage.ku4
    public final void P0() {
        b25 b25Var = this.j0;
        b25Var.a = this;
        b25Var.b = null;
        this.k0 = null;
        b25Var.c = new nz2(26, this);
        b25Var.d = L0();
    }

    @Override // defpackage.ku4
    public final void Q0() {
        j26 j26Var = new j26();
        i18.g(this, new hc(10, j26Var));
        f25 f25Var = (f25) ((oi7) j26Var.U);
        this.k0 = f25Var;
        b25 b25Var = this.j0;
        b25Var.b = f25Var;
        if (b25Var.a == this) {
            b25Var.a = null;
            b25Var.d = null;
            b25Var.c = oc9.a;
        }
    }

    @Override // defpackage.y15
    public final long S(int i, long j, long j2) {
        long jS = this.i0.S(i, j, j2);
        f25 f25VarY0 = this.h0 ? Y0() : null;
        return p95.h(jS, f25VarY0 != null ? f25VarY0.S(i, p95.h(j, jS), p95.g(j2, jS)) : 0L);
    }

    public final gr1 X0() {
        f25 f25VarY0 = Y0();
        gr1 gr1VarX0 = f25VarY0 != null ? f25VarY0.X0() : null;
        if (gr1VarX0 != null && l69.f(gr1VarX0)) {
            return gr1VarX0;
        }
        gr1 gr1Var = this.j0.d;
        if (gr1Var != null) {
            return gr1Var;
        }
        ev2.r("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final f25 Y0() {
        gb gbVar;
        oi7 oi7Var = null;
        if (!this.h0) {
            return null;
        }
        if (!this.U.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var = this.U.Y;
        u64 u64VarH = x99.h(this);
        loop0: while (u64VarH != null) {
            if ((((ku4) u64VarH.z0.g).X & 262144) != 0) {
                while (ku4Var != null) {
                    if ((ku4Var.W & 262144) != 0) {
                        ku4 ku4VarB = ku4Var;
                        ty4 ty4Var = null;
                        while (ku4VarB != null) {
                            if (ku4VarB instanceof oi7) {
                                oi7 oi7Var2 = (oi7) ku4VarB;
                                if (oz3.d(this.l0, oi7Var2.t()) && f25.class == oi7Var2.getClass()) {
                                    oi7Var = oi7Var2;
                                    break loop0;
                                }
                            }
                            if ((ku4VarB.W & 262144) != 0 && (ku4VarB instanceof qb2)) {
                                int i = 0;
                                for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                    if ((ku4Var2.W & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            ku4VarB = ku4Var2;
                                        } else {
                                            if (ty4Var == null) {
                                                ty4Var = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB != null) {
                                                ty4Var.c(ku4VarB);
                                                ku4VarB = null;
                                            }
                                            ty4Var.c(ku4Var2);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            ku4VarB = x99.b(ty4Var);
                        }
                    }
                    ku4Var = ku4Var.Y;
                }
            }
            u64VarH = u64VarH.u();
            ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
        }
        return (f25) oi7Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r9 == r5) goto L27;
     */
    @Override // defpackage.y15
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j0(long r7, defpackage.rp1 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.e25
            if (r0 == 0) goto L13
            r0 = r9
            e25 r0 = (defpackage.e25) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L1a
        L13:
            e25 r0 = new e25
            sp1 r9 = (defpackage.sp1) r9
            r0.<init>(r6, r9)
        L1a:
            java.lang.Object r9 = r0.Y
            int r1 = r0.a0
            r2 = 0
            r3 = 2
            r4 = 1
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            long r6 = r0.X
            defpackage.fy9.e(r9)
            goto L6c
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r2
        L35:
            long r7 = r0.X
            defpackage.fy9.e(r9)
            goto L53
        L3b:
            defpackage.fy9.e(r9)
            boolean r9 = r6.h0
            if (r9 == 0) goto L46
            f25 r2 = r6.Y0()
        L46:
            if (r2 == 0) goto L58
            r0.X = r7
            r0.a0 = r4
            java.lang.Object r9 = r2.j0(r7, r0)
            if (r9 != r5) goto L53
            goto L6a
        L53:
            ns7 r9 = (defpackage.ns7) r9
            long r1 = r9.a
            goto L5a
        L58:
            r1 = 0
        L5a:
            y15 r6 = r6.i0
            long r7 = defpackage.ns7.d(r7, r1)
            r0.X = r1
            r0.a0 = r3
            java.lang.Object r9 = r6.j0(r7, r0)
            if (r9 != r5) goto L6b
        L6a:
            return r5
        L6b:
            r6 = r1
        L6c:
            ns7 r9 = (defpackage.ns7) r9
            long r8 = r9.a
            long r6 = defpackage.ns7.e(r6, r8)
            ns7 r8 = new ns7
            r8.<init>(r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f25.j0(long, rp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.y15
    public final Object l0(long j, long j2, rp1 rp1Var) {
        d25 d25Var;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        if (rp1Var instanceof d25) {
            d25Var = (d25) rp1Var;
            int i = d25Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                d25Var.b0 = i - Integer.MIN_VALUE;
            } else {
                d25Var = new d25(this, (sp1) rp1Var);
            }
        } else {
            d25Var = new d25(this, (sp1) rp1Var);
        }
        d25 d25Var2 = d25Var;
        Object objL0 = d25Var2.Z;
        int i2 = d25Var2.b0;
        f25 f25VarY0 = null;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(objL0);
            y15 y15Var = this.i0;
            d25Var2.X = j;
            d25Var2.Y = j2;
            d25Var2.b0 = 1;
            objL0 = y15Var.l0(j, j2, d25Var2);
            if (objL0 != hr1Var) {
                j3 = j;
                j4 = j2;
            }
            return hr1Var;
        }
        if (i2 == 1) {
            j4 = d25Var2.Y;
            j3 = d25Var2.X;
            fy9.e(objL0);
        } else {
            if (i2 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j7 = d25Var2.X;
            fy9.e(objL0);
        }
        j6 = ((ns7) objL0).a;
        j5 = j7;
        return new ns7(ns7.e(j5, j6));
        j5 = ((ns7) objL0).a;
        boolean z = this.h0;
        if (!z) {
            f25VarY0 = this.k0;
        } else if (z) {
            f25VarY0 = Y0();
        }
        if (f25VarY0 != null) {
            long jE = ns7.e(j3, j5);
            long jD = ns7.d(j4, j5);
            d25Var2.X = j5;
            d25Var2.b0 = 2;
            objL0 = f25VarY0.l0(jE, jD, d25Var2);
            if (objL0 != hr1Var) {
                j7 = j5;
                j6 = ((ns7) objL0).a;
                j5 = j7;
            }
            return hr1Var;
        }
        j6 = 0;
        return new ns7(ns7.e(j5, j6));
    }

    @Override // defpackage.oi7
    public final Object t() {
        return this.l0;
    }

    @Override // defpackage.y15
    public final long u0(int i, long j) {
        f25 f25VarY0 = this.h0 ? Y0() : null;
        long jU0 = f25VarY0 != null ? f25VarY0.u0(i, j) : 0L;
        return p95.h(jU0, this.i0.u0(i, p95.g(j, jU0)));
    }
}
