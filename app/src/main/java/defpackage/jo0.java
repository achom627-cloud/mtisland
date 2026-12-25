package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jo0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ g70 Z;
    public final /* synthetic */ xl a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ ns1 c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ ns1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(g70 g70Var, xl xlVar, int i, ns1 ns1Var, int i2, ns1 ns1Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = g70Var;
        this.a0 = xlVar;
        this.b0 = i;
        this.c0 = ns1Var;
        this.d0 = i2;
        this.e0 = ns1Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((jo0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new jo0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (defpackage.ro0.b(r3, 1.0f, r9.b0, r9.c0, 0, r9) == r10) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        if (defpackage.ro0.b(r0, 1.0f, r9.d0, r9.e0, 0, r9) == r10) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        return r10;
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
            goto L51
        L16:
            defpackage.fy9.e(r10)
            hr1 r10 = defpackage.hr1.U
            g70 r0 = r9.Z
            g70 r3 = defpackage.g70.U
            xl r4 = r9.a0
            if (r0 != r3) goto L3a
            java.lang.Object r0 = r4.X
            an0 r0 = (defpackage.an0) r0
            lj r3 = r0.k
            r9.Y = r2
            r7 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            int r5 = r9.b0
            ns1 r6 = r9.c0
            r8 = r9
            java.lang.Object r9 = defpackage.ro0.b(r3, r4, r5, r6, r7, r8)
            if (r9 != r10) goto L51
            goto L50
        L3a:
            r5 = r9
            java.lang.Object r9 = r4.X
            an0 r9 = (defpackage.an0) r9
            lj r0 = r9.k
            r5.Y = r1
            r4 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = r5.d0
            ns1 r3 = r5.e0
            java.lang.Object r9 = defpackage.ro0.b(r0, r1, r2, r3, r4, r5)
            if (r9 != r10) goto L51
        L50:
            return r10
        L51:
            mm7 r9 = defpackage.mm7.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo0.x(java.lang.Object):java.lang.Object");
    }
}
