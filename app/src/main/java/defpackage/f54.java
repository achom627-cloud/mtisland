package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f54 implements u13 {
    public int U;
    public final /* synthetic */ jc0 V;
    public final /* synthetic */ n14 W;
    public final /* synthetic */ h54 X;
    public final /* synthetic */ p34 Y;
    public final /* synthetic */ Charset Z;

    public f54(jc0 jc0Var, n14 n14Var, h54 h54Var, p34 p34Var, Charset charset) {
        this.V = jc0Var;
        this.W = n14Var;
        this.X = h54Var;
        this.Y = p34Var;
        this.Z = charset;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        if (r2.f(r0) == r7) goto L31;
     */
    @Override // defpackage.u13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r10, defpackage.rp1 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.e54
            if (r0 == 0) goto L13
            r0 = r11
            e54 r0 = (defpackage.e54) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            e54 r0 = new e54
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.X
            int r1 = r0.Y
            jc0 r2 = r9.V
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            hr1 r7 = defpackage.hr1.U
            if (r1 == 0) goto L4b
            if (r1 == r5) goto L3f
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            defpackage.fy9.e(r11)
            goto L9e
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r9)
            return r6
        L37:
            int r9 = r0.c0
            int r10 = r0.b0
            defpackage.fy9.e(r11)
            goto L8f
        L3f:
            int r10 = r0.c0
            int r1 = r0.b0
            java.lang.Object r5 = r0.a0
            defpackage.fy9.e(r11)
            r11 = r10
            r10 = r5
            goto L6c
        L4b:
            defpackage.fy9.e(r11)
            int r1 = r9.U
            int r11 = r1 + 1
            r9.U = r11
            if (r1 < 0) goto La1
            r11 = 0
            if (r1 <= 0) goto L6c
            n14 r8 = r9.W
            byte[] r8 = r8.c
            r0.a0 = r10
            r0.b0 = r1
            r0.c0 = r11
            r0.Y = r5
            java.lang.Object r5 = defpackage.a58.d(r2, r8, r0)
            if (r5 != r7) goto L6c
            goto L9d
        L6c:
            h54 r5 = r9.X
            i14 r5 = r5.a
            p34 r8 = r9.Y
            p34 r8 = (defpackage.p34) r8
            java.lang.String r10 = r5.b(r8, r10)
            java.nio.charset.Charset r9 = r9.Z
            byte[] r9 = defpackage.u6a.i(r10, r9)
            r0.a0 = r6
            r0.b0 = r1
            r0.c0 = r11
            r0.Y = r4
            java.lang.Object r9 = defpackage.a58.d(r2, r9, r0)
            if (r9 != r7) goto L8d
            goto L9d
        L8d:
            r9 = r11
            r10 = r1
        L8f:
            r0.a0 = r6
            r0.b0 = r10
            r0.c0 = r9
            r0.Y = r3
            java.lang.Object r9 = r2.f(r0)
            if (r9 != r7) goto L9e
        L9d:
            return r7
        L9e:
            mm7 r9 = defpackage.mm7.a
            return r9
        La1:
            java.lang.ArithmeticException r9 = new java.lang.ArithmeticException
            java.lang.String r10 = "Index overflow has happened"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f54.b(java.lang.Object, rp1):java.lang.Object");
    }
}
