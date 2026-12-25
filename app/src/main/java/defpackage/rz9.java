package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rz9 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0054, B:29:0x0069, B:31:0x0071, B:20:0x0045, B:24:0x0050), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r1.b(r10, r0) == r5) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.u13 r7, defpackage.q81 r8, boolean r9, defpackage.rp1 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.z13
            if (r0 == 0) goto L13
            r0 = r10
            z13 r0 = (defpackage.z13) r0
            int r1 = r0.c0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c0 = r1
            goto L18
        L13:
            z13 r0 = new z13
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.b0
            int r1 = r0.c0
            r2 = 2
            r3 = 1
            r4 = 0
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L49
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L37
            boolean r9 = r0.a0
            g90 r7 = r0.Z
            q81 r8 = r0.Y
            u13 r1 = r0.X
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r1
            goto L54
        L35:
            r7 = move-exception
            goto L8e
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            return r4
        L3d:
            boolean r9 = r0.a0
            g90 r7 = r0.Z
            q81 r8 = r0.Y
            u13 r1 = r0.X
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> L35
            goto L69
        L49:
            defpackage.fy9.e(r10)
            boolean r10 = r7 instanceof defpackage.te7
            if (r10 != 0) goto La5
            g90 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L54:
            r0.X = r7     // Catch: java.lang.Throwable -> L35
            r0.Y = r8     // Catch: java.lang.Throwable -> L35
            r0.Z = r10     // Catch: java.lang.Throwable -> L35
            r0.a0 = r9     // Catch: java.lang.Throwable -> L35
            r0.c0 = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r1 = r10.a(r0)     // Catch: java.lang.Throwable -> L35
            if (r1 != r5) goto L65
            goto L85
        L65:
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L69:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L86
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.X = r1     // Catch: java.lang.Throwable -> L35
            r0.Y = r8     // Catch: java.lang.Throwable -> L35
            r0.Z = r7     // Catch: java.lang.Throwable -> L35
            r0.a0 = r9     // Catch: java.lang.Throwable -> L35
            r0.c0 = r2     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r1.b(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r5) goto L32
        L85:
            return r5
        L86:
            if (r9 == 0) goto L8b
            r8.m(r4)
        L8b:
            mm7 r7 = defpackage.mm7.a
            return r7
        L8e:
            throw r7     // Catch: java.lang.Throwable -> L8f
        L8f:
            r10 = move-exception
            if (r9 == 0) goto La4
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L99
            r4 = r7
            java.util.concurrent.CancellationException r4 = (java.util.concurrent.CancellationException) r4
        L99:
            if (r4 != 0) goto La1
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r4 = defpackage.dv9.b(r9, r7)
        La1:
            r8.m(r4)
        La4:
            throw r10
        La5:
            te7 r7 = (defpackage.te7) r7
            java.lang.Throwable r7 = r7.U
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz9.a(u13, q81, boolean, rp1):java.lang.Object");
    }

    public static final ia6 b(ra3 ra3Var) {
        ra3Var.a0(1967007413);
        Object[] objArr = new Object[0];
        Object objO = ra3Var.O();
        if (objO == wk1.a) {
            objO = new ba5(19);
            ra3Var.k0(objO);
        }
        ia6 ia6Var = (ia6) iw9.d(objArr, ia6.Y, (x83) objO, ra3Var, 384);
        ia6Var.W = (ka6) ra3Var.j(ma6.a);
        ra3Var.p(false);
        return ia6Var;
    }
}
