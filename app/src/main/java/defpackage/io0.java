package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class io0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ g70 Z;
    public final /* synthetic */ xl a0;
    public final /* synthetic */ bn0 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ ns1 d0;
    public final /* synthetic */ int e0;
    public final /* synthetic */ ns1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io0(g70 g70Var, xl xlVar, bn0 bn0Var, int i, ns1 ns1Var, int i2, ns1 ns1Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = g70Var;
        this.a0 = xlVar;
        this.b0 = bn0Var;
        this.c0 = i;
        this.d0 = ns1Var;
        this.e0 = i2;
        this.f0 = ns1Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((io0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new io0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (defpackage.ro0.b(r3, r4, r9.c0, r9.d0, 0, r9) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (defpackage.ro0.b(r9, r2, r9.e0, r9.f0, 0, r9) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        return r0;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.Y
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 == r2) goto L12
            if (r0 != r1) goto Lb
            goto L12
        Lb:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r9)
            r9 = 0
            return r9
        L12:
            defpackage.fy9.e(r10)
            goto L54
        L16:
            defpackage.fy9.e(r10)
            bn0 r10 = r9.b0
            hr1 r0 = defpackage.hr1.U
            g70 r3 = r9.Z
            g70 r4 = defpackage.g70.U
            xl r5 = r9.a0
            if (r3 != r4) goto L3c
            java.lang.Object r1 = r5.X
            an0 r1 = (defpackage.an0) r1
            lj r3 = r1.b
            float r4 = r10.f
            r9.Y = r2
            r7 = 0
            int r5 = r9.c0
            ns1 r6 = r9.d0
            r8 = r9
            java.lang.Object r9 = defpackage.ro0.b(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L54
            goto L53
        L3c:
            r6 = r9
            java.lang.Object r9 = r5.X
            an0 r9 = (defpackage.an0) r9
            lj r9 = r9.b
            float r2 = r10.f
            r6.Y = r1
            r5 = 0
            int r3 = r6.e0
            ns1 r4 = r6.f0
            r1 = r9
            java.lang.Object r9 = defpackage.ro0.b(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L54
        L53:
            return r0
        L54:
            mm7 r9 = defpackage.mm7.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io0.x(java.lang.Object):java.lang.Object");
    }
}
