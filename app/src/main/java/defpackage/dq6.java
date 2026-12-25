package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class dq6 extends i1 implements ly4, t13, z93 {
    public final int Y;
    public final int Z;
    public final f90 a0;
    public Object[] b0;
    public long c0;
    public long d0;
    public int e0;
    public int f0;

    public dq6(int i, int i2, f90 f90Var) {
        this.Y = i;
        this.Z = i2;
        this.a0 = f90Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0076, B:35:0x0080, B:39:0x0093, B:42:0x009a, B:43:0x009e, B:44:0x009f, B:22:0x0047), top: B:53:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0076, B:35:0x0080, B:39:0x0093, B:42:0x009a, B:43:0x009e, B:44:0x009f, B:22:0x0047), top: B:53:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [u13] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [i1] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [dq6] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [u13] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [j1] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [eq6] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [eq6] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ad -> B:16:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:35:0x0080
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void l(defpackage.dq6 r8, defpackage.u13 r9, defpackage.rp1 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.cq6
            if (r0 == 0) goto L13
            r0 = r10
            cq6 r0 = (defpackage.cq6) r0
            int r1 = r0.d0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d0 = r1
            goto L18
        L13:
            cq6 r0 = new cq6
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.b0
            int r1 = r0.d0
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L5a
            r8 = 1
            if (r1 == r8) goto L4b
            if (r1 == r3) goto L3f
            if (r1 != r2) goto L39
            t04 r8 = r0.a0
            eq6 r9 = r0.Z
            u13 r1 = r0.Y
            dq6 r4 = r0.X
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L73
        L36:
            r8 = move-exception
            goto Lb3
        L39:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r8)
            return
        L3f:
            t04 r8 = r0.a0
            eq6 r9 = r0.Z
            u13 r1 = r0.Y
            dq6 r4 = r0.X
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> L36
            goto L76
        L4b:
            eq6 r9 = r0.Z
            u13 r8 = r0.Y
            dq6 r1 = r0.X
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> L57
            r10 = r8
            r8 = r1
            goto L66
        L57:
            r8 = move-exception
            r4 = r1
            goto Lb3
        L5a:
            defpackage.fy9.e(r10)
            j1 r10 = r8.e()
            eq6 r10 = (defpackage.eq6) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L66:
            xq1 r1 = r0.V     // Catch: java.lang.Throwable -> Lb0
            r1.getClass()     // Catch: java.lang.Throwable -> Lb0
            m7a r4 = defpackage.m7a.d0     // Catch: java.lang.Throwable -> Lb0
            vq1 r1 = r1.Q(r4)     // Catch: java.lang.Throwable -> Lb0
            t04 r1 = (defpackage.t04) r1     // Catch: java.lang.Throwable -> Lb0
        L73:
            r4 = r8
            r8 = r1
            r1 = r10
        L76:
            java.lang.Object r10 = r4.v(r9)     // Catch: java.lang.Throwable -> L36
            v2 r5 = defpackage.es9.a     // Catch: java.lang.Throwable -> L36
            hr1 r6 = defpackage.hr1.U
            if (r10 != r5) goto L91
            r0.X = r4     // Catch: java.lang.Throwable -> L36
            r0.Y = r1     // Catch: java.lang.Throwable -> L36
            r0.Z = r9     // Catch: java.lang.Throwable -> L36
            r0.a0 = r8     // Catch: java.lang.Throwable -> L36
            r0.d0 = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r4.j(r9, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L76
            goto Laf
        L91:
            if (r8 == 0) goto L9f
            boolean r5 = r8.h()     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L9a
            goto L9f
        L9a:
            java.util.concurrent.CancellationException r8 = r8.U()     // Catch: java.lang.Throwable -> L36
            throw r8     // Catch: java.lang.Throwable -> L36
        L9f:
            r0.X = r4     // Catch: java.lang.Throwable -> L36
            r0.Y = r1     // Catch: java.lang.Throwable -> L36
            r0.Z = r9     // Catch: java.lang.Throwable -> L36
            r0.a0 = r8     // Catch: java.lang.Throwable -> L36
            r0.d0 = r2     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.b(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L32
        Laf:
            return
        Lb0:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lb3:
            r4.h(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq6.l(dq6, u13, rp1):void");
    }

    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) throws Throwable {
        l(this, u13Var, rp1Var);
        return hr1.U;
    }

    @Override // defpackage.ly4, defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) throws Throwable {
        dq6 dq6Var;
        Throwable th;
        rp1[] rp1VarArrO;
        bq6 bq6Var;
        if (r(obj)) {
            return mm7.a;
        }
        wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
        wl0Var.x();
        rp1[] rp1VarArrO2 = v90.a;
        synchronized (this) {
            try {
                if (t(obj)) {
                    try {
                        wl0Var.j(mm7.a);
                        rp1VarArrO = o(rp1VarArrO2);
                        bq6Var = null;
                        dq6Var = this;
                    } catch (Throwable th2) {
                        th = th2;
                        dq6Var = this;
                        throw th;
                    }
                } else {
                    try {
                        dq6Var = this;
                        try {
                            bq6 bq6Var2 = new bq6(dq6Var, p() + ((long) (this.e0 + this.f0)), obj, wl0Var);
                            dq6Var.n(bq6Var2);
                            dq6Var.f0++;
                            if (dq6Var.Z == 0) {
                                rp1VarArrO2 = dq6Var.o(rp1VarArrO2);
                            }
                            rp1VarArrO = rp1VarArrO2;
                            bq6Var = bq6Var2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        dq6Var = this;
                        th = th4;
                        throw th;
                    }
                }
                if (bq6Var != null) {
                    wl0Var.A(new ql0(2, bq6Var));
                }
                for (rp1 rp1Var2 : rp1VarArrO) {
                    if (rp1Var2 != null) {
                        rp1Var2.j(mm7.a);
                    }
                }
                Object objV = wl0Var.v();
                hr1 hr1Var = hr1.U;
                if (objV != hr1Var) {
                    objV = mm7.a;
                }
                return objV == hr1Var ? objV : mm7.a;
            } catch (Throwable th5) {
                th = th5;
                dq6Var = this;
            }
        }
    }

    @Override // defpackage.z93
    public final t13 c(xq1 xq1Var, int i, f90 f90Var) {
        return es9.e(this, xq1Var, i, f90Var);
    }

    @Override // defpackage.i1
    public final j1 f() {
        eq6 eq6Var = new eq6();
        eq6Var.a = -1L;
        return eq6Var;
    }

    @Override // defpackage.i1
    public final j1[] g() {
        return new eq6[2];
    }

    public final Object j(eq6 eq6Var, cq6 cq6Var) {
        wl0 wl0Var = new wl0(1, o6a.c(cq6Var));
        wl0Var.x();
        synchronized (this) {
            try {
                if (u(eq6Var) < 0) {
                    eq6Var.b = wl0Var;
                } else {
                    wl0Var.j(mm7.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objV = wl0Var.v();
        return objV == hr1.U ? objV : mm7.a;
    }

    public final void k() {
        if (this.Z != 0 || this.f0 > 1) {
            Object[] objArr = this.b0;
            objArr.getClass();
            while (this.f0 > 0) {
                long jP = p();
                int i = this.e0;
                int i2 = this.f0;
                if (objArr[((int) ((jP + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != es9.a) {
                    return;
                }
                this.f0 = i2 - 1;
                es9.c(objArr, p() + ((long) (this.e0 + this.f0)), null);
            }
        }
    }

    public final void m() {
        j1[] j1VarArr;
        Object[] objArr = this.b0;
        objArr.getClass();
        es9.c(objArr, p(), null);
        this.e0--;
        long jP = p() + 1;
        if (this.c0 < jP) {
            this.c0 = jP;
        }
        if (this.d0 < jP) {
            if (this.V != 0 && (j1VarArr = this.U) != null) {
                for (j1 j1Var : j1VarArr) {
                    if (j1Var != null) {
                        eq6 eq6Var = (eq6) j1Var;
                        long j = eq6Var.a;
                        if (0 <= j && j < jP) {
                            eq6Var.a = jP;
                        }
                    }
                }
            }
            this.d0 = jP;
        }
    }

    public final void n(Object obj) {
        int i = this.e0 + this.f0;
        Object[] objArrS = this.b0;
        if (objArrS == null) {
            objArrS = s(null, 0, 2);
        } else if (i >= objArrS.length) {
            objArrS = s(objArrS, i, objArrS.length * 2);
        }
        es9.c(objArrS, p() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [rp1[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final rp1[] o(rp1[] rp1VarArr) {
        j1[] j1VarArr;
        eq6 eq6Var;
        wl0 wl0Var;
        int length = rp1VarArr.length;
        if (this.V != 0 && (j1VarArr = this.U) != null) {
            int length2 = j1VarArr.length;
            int i = 0;
            rp1VarArr = rp1VarArr;
            while (i < length2) {
                j1 j1Var = j1VarArr[i];
                if (j1Var != null && (wl0Var = (eq6Var = (eq6) j1Var).b) != null && u(eq6Var) >= 0) {
                    int length3 = rp1VarArr.length;
                    rp1VarArr = rp1VarArr;
                    if (length >= length3) {
                        rp1VarArr = Arrays.copyOf((Object[]) rp1VarArr, Math.max(2, rp1VarArr.length * 2));
                    }
                    ((rp1[]) rp1VarArr)[length] = wl0Var;
                    eq6Var.b = null;
                    length++;
                }
                i++;
                rp1VarArr = rp1VarArr;
            }
        }
        return (rp1[]) rp1VarArr;
    }

    public final long p() {
        return Math.min(this.d0, this.c0);
    }

    @Override // defpackage.ly4
    public final void q() throws Throwable {
        dq6 dq6Var;
        synchronized (this) {
            try {
                dq6Var = this;
                try {
                    dq6Var.w(p() + ((long) this.e0), this.d0, p() + ((long) this.e0), p() + ((long) this.e0) + ((long) this.f0));
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                dq6Var = this;
            }
        }
    }

    @Override // defpackage.ly4
    public final boolean r(Object obj) {
        int i;
        boolean z;
        rp1[] rp1VarArrO = v90.a;
        synchronized (this) {
            if (t(obj)) {
                rp1VarArrO = o(rp1VarArrO);
                z = true;
            } else {
                z = false;
            }
        }
        for (rp1 rp1Var : rp1VarArrO) {
            if (rp1Var != null) {
                rp1Var.j(mm7.a);
            }
        }
        return z;
    }

    public final Object[] s(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            ev2.r("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.b0 = objArr2;
        if (objArr != null) {
            long jP = p();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jP;
                es9.c(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    public final boolean t(Object obj) {
        int i;
        long jP;
        long j;
        int i2 = this.V;
        int i3 = this.Y;
        if (i2 != 0) {
            int i4 = this.e0;
            int i5 = this.Z;
            if (i4 < i5 || this.d0 > this.c0) {
                n(obj);
                i = this.e0 + 1;
                this.e0 = i;
                if (i > i5) {
                    m();
                }
                jP = p() + ((long) this.e0);
                j = this.c0;
                if (((int) (jP - j)) > i3) {
                    w(1 + j, this.d0, p() + ((long) this.e0), p() + ((long) this.e0) + ((long) this.f0));
                }
            } else {
                int iOrdinal = this.a0.ordinal();
                if (iOrdinal == 0) {
                    return false;
                }
                if (iOrdinal == 1) {
                    n(obj);
                    i = this.e0 + 1;
                    this.e0 = i;
                    if (i > i5) {
                        m();
                    }
                    jP = p() + ((long) this.e0);
                    j = this.c0;
                    if (((int) (jP - j)) > i3) {
                        w(1 + j, this.d0, p() + ((long) this.e0), p() + ((long) this.e0) + ((long) this.f0));
                    }
                } else if (iOrdinal != 2) {
                    ev2.m();
                    return false;
                }
            }
        } else if (i3 != 0) {
            n(obj);
            int i6 = this.e0 + 1;
            this.e0 = i6;
            if (i6 > i3) {
                m();
            }
            this.d0 = p() + ((long) this.e0);
            return true;
        }
        return true;
    }

    public final long u(eq6 eq6Var) {
        long j = eq6Var.a;
        if (j >= p() + ((long) this.e0) && (this.Z > 0 || j > p() || this.f0 == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object v(eq6 eq6Var) {
        Object obj;
        rp1[] rp1VarArrX = v90.a;
        synchronized (this) {
            try {
                long jU = u(eq6Var);
                if (jU < 0) {
                    obj = es9.a;
                } else {
                    long j = eq6Var.a;
                    Object[] objArr = this.b0;
                    objArr.getClass();
                    Object obj2 = objArr[((int) jU) & (objArr.length - 1)];
                    if (obj2 instanceof bq6) {
                        obj2 = ((bq6) obj2).W;
                    }
                    eq6Var.a = jU + 1;
                    Object obj3 = obj2;
                    rp1VarArrX = x(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (rp1 rp1Var : rp1VarArrX) {
            if (rp1Var != null) {
                rp1Var.j(mm7.a);
            }
        }
        return obj;
    }

    public final void w(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jP = p(); jP < jMin; jP++) {
            Object[] objArr = this.b0;
            objArr.getClass();
            es9.c(objArr, jP, null);
        }
        this.c0 = j;
        this.d0 = j2;
        this.e0 = (int) (j3 - jMin);
        this.f0 = (int) (j4 - j3);
    }

    public final rp1[] x(long j) {
        int i;
        long j2;
        long j3;
        rp1[] rp1VarArr;
        j1[] j1VarArr;
        long j4 = this.d0;
        rp1[] rp1VarArr2 = v90.a;
        if (j <= j4) {
            long jP = p();
            long j5 = ((long) this.e0) + jP;
            int i2 = this.Z;
            if (i2 == 0 && this.f0 > 0) {
                j5++;
            }
            int i3 = 0;
            if (this.V != 0 && (j1VarArr = this.U) != null) {
                for (j1 j1Var : j1VarArr) {
                    if (j1Var != null) {
                        long j6 = ((eq6) j1Var).a;
                        if (0 <= j6 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.d0) {
                long jP2 = p() + ((long) this.e0);
                int i4 = this.V;
                int iMin = this.f0;
                if (i4 > 0) {
                    iMin = Math.min(iMin, i2 - ((int) (jP2 - j5)));
                }
                long j7 = ((long) this.f0) + jP2;
                v2 v2Var = es9.a;
                if (iMin > 0) {
                    rp1[] rp1VarArr3 = new rp1[iMin];
                    j3 = 1;
                    Object[] objArr = this.b0;
                    objArr.getClass();
                    int i5 = i2;
                    long j8 = jP2;
                    while (true) {
                        if (jP2 >= j7) {
                            j2 = j5;
                            i = i5;
                            break;
                        }
                        j2 = j5;
                        Object obj = objArr[((int) jP2) & (objArr.length - 1)];
                        if (obj != v2Var) {
                            obj.getClass();
                            bq6 bq6Var = (bq6) obj;
                            int i6 = i3 + 1;
                            i = i5;
                            rp1VarArr3[i3] = bq6Var.X;
                            es9.c(objArr, jP2, v2Var);
                            es9.c(objArr, j8, bq6Var.W);
                            j8++;
                            if (i6 >= iMin) {
                                break;
                            }
                            i3 = i6;
                        } else {
                            i = i5;
                        }
                        jP2++;
                        j5 = j2;
                        i5 = i;
                    }
                    jP2 = j8;
                    rp1VarArr = rp1VarArr3;
                } else {
                    i = i2;
                    j2 = j5;
                    j3 = 1;
                    rp1VarArr = rp1VarArr2;
                }
                long jMax = Math.max(this.c0, Math.max(jP, jP2 - ((long) this.Y)));
                if (i == 0 && jMax < j7) {
                    Object[] objArr2 = this.b0;
                    objArr2.getClass();
                    if (oz3.d(objArr2[((int) jMax) & (objArr2.length - 1)], v2Var)) {
                        jP2 += j3;
                        jMax += j3;
                    }
                }
                long j9 = jP2;
                w(jMax, this.V == 0 ? j9 : j2, j9, j7);
                k();
                return rp1VarArr.length == 0 ? rp1VarArr : o(rp1VarArr);
            }
        }
        return rp1VarArr2;
    }
}
