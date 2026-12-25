package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bs extends e67 implements n93 {
    public int Y;
    public int Z;
    public int a0;
    public es b0;
    public int c0;
    public final /* synthetic */ es d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(es esVar, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = esVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((bs) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new bs(this.d0, rp1Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:36|16|(1:19)|(1:27)) */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        r10 = r9;
        r9 = r7;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008e -> B:29:0x0091). Please report as a decompilation issue!!! */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) throws java.lang.Throwable {
        /*
            r16 = this;
            r1 = r16
            int r0 = r1.c0
            r2 = 2
            mm7 r3 = defpackage.mm7.a
            r4 = 0
            r5 = 1
            hr1 r6 = defpackage.hr1.U
            if (r0 == 0) goto L31
            if (r0 == r5) goto L23
            if (r0 != r2) goto L1d
            int r0 = r1.Z
            int r7 = r1.Y
            es r8 = r1.b0
            defpackage.fy9.e(r17)
            r9 = r8
            goto L91
        L1d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r0)
            return r4
        L23:
            int r7 = r1.a0
            int r8 = r1.Z
            int r9 = r1.Y
            es r10 = r1.b0
            defpackage.fy9.e(r17)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L94
            return r3
        L2f:
            r0 = move-exception
            goto L64
        L31:
            defpackage.fy9.e(r17)
            r0 = 3
            es r7 = r1.d0
            r8 = 0
            r9 = r7
            r7 = r0
        L3a:
            if (r8 >= r7) goto L96
            android.content.Context r0 = r9.a     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            r1.b0 = r9     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            r1.Y = r7     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            r1.Z = r8     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            r1.a0 = r8     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            r1.c0 = r5     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            da2 r10 = defpackage.af2.a     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            o92 r10 = defpackage.o92.W     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            o r11 = new o     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            r12 = 12
            r11.<init>(r0, r9, r4, r12)     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            java.lang.Object r0 = defpackage.t7a.g(r10, r11, r1)     // Catch: java.lang.Exception -> L62 java.util.concurrent.CancellationException -> L94
            if (r0 != r6) goto L5a
            goto L5b
        L5a:
            r0 = r3
        L5b:
            if (r0 != r6) goto L96
            goto L8d
        L5e:
            r10 = r9
            r9 = r7
            r7 = r8
            goto L64
        L62:
            r0 = move-exception
            goto L5e
        L64:
            int r11 = r7 + 1
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Failed to load apps, attempt "
            r12.<init>(r13)
            r12.append(r11)
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "AppsUtil"
            android.util.Log.w(r13, r12, r0)
            r12 = 1000(0x3e8, double:4.94E-321)
            long r14 = (long) r11
            long r14 = r14 * r12
            r1.b0 = r10
            r1.Y = r9
            r1.Z = r8
            r1.a0 = r7
            r1.c0 = r2
            java.lang.Object r0 = defpackage.u99.b(r14, r1)
            if (r0 != r6) goto L8e
        L8d:
            return r6
        L8e:
            r0 = r8
            r7 = r9
            r9 = r10
        L91:
            int r8 = r0 + 1
            goto L3a
        L94:
            r0 = move-exception
            throw r0
        L96:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs.x(java.lang.Object):java.lang.Object");
    }
}
