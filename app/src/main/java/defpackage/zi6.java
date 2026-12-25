package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zi6 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ uj6 Z;
    public final /* synthetic */ v94 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ boolean[] e0;
    public final /* synthetic */ ug5 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi6(uj6 uj6Var, v94 v94Var, int i, int i2, int i3, boolean[] zArr, ug5 ug5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = uj6Var;
        this.a0 = v94Var;
        this.b0 = i;
        this.c0 = i2;
        this.d0 = i3;
        this.e0 = zArr;
        this.f0 = ug5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((zi6) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new zi6(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r11 == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r10.f(r2, r10.c0, r10) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        return r0;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            r10 = this;
            int r0 = r10.Y
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L19
            if (r0 == r3) goto L15
            if (r0 != r2) goto Lf
            defpackage.fy9.e(r11)
            goto L42
        Lf:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r10)
            return r1
        L15:
            defpackage.fy9.e(r11)
            goto L77
        L19:
            defpackage.fy9.e(r11)
            uj6 r11 = r10.Z
            int r11 = r11.ordinal()
            hr1 r0 = defpackage.hr1.U
            if (r11 == 0) goto L45
            if (r11 == r3) goto L2f
            if (r11 != r2) goto L2b
            goto L77
        L2b:
            defpackage.ev2.m()
            return r1
        L2f:
            r10.Y = r2
            int r4 = r10.d0
            boolean[] r5 = r10.e0
            ug5 r6 = r10.f0
            int r7 = r10.b0
            r8 = 1
            r9 = r10
            java.lang.Object r11 = defpackage.dj6.f(r4, r5, r6, r7, r8, r9)
            if (r11 != r0) goto L42
            goto L76
        L42:
            mm7 r11 = (defpackage.mm7) r11
            goto L77
        L45:
            r9 = r10
            v94 r10 = r9.a0
            o94 r11 = r10.j()
            java.util.List r11 = r11.l
            boolean r1 = r11.isEmpty()
            int r2 = r9.b0
            if (r1 == 0) goto L57
            goto L6c
        L57:
            java.util.Iterator r11 = r11.iterator()
        L5b:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r11.next()
            p94 r1 = (defpackage.p94) r1
            int r1 = r1.a
            if (r1 != r2) goto L5b
            goto L77
        L6c:
            r9.Y = r3
            int r11 = r9.c0
            java.lang.Object r10 = r10.f(r2, r11, r9)
            if (r10 != r0) goto L77
        L76:
            return r0
        L77:
            mm7 r10 = defpackage.mm7.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi6.x(java.lang.Object):java.lang.Object");
    }
}
