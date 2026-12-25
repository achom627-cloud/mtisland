package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ti6 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ v94 Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ boolean[] d0;
    public final /* synthetic */ ug5 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti6(v94 v94Var, int i, int i2, int i3, boolean[] zArr, ug5 ug5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = v94Var;
        this.a0 = i;
        this.b0 = i2;
        this.c0 = i3;
        this.d0 = zArr;
        this.e0 = ug5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ti6) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ti6(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (defpackage.dj6.f(r10.c0, r10.d0, r10.e0, r10.a0, false, r10) == r3) goto L15;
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
            r1 = 2
            r2 = 1
            hr1 r3 = defpackage.hr1.U
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            defpackage.fy9.e(r11)
            goto L40
        L10:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r10)
            r10 = 0
            return r10
        L17:
            defpackage.fy9.e(r11)
            goto L2d
        L1b:
            defpackage.fy9.e(r11)
            r10.Y = r2
            v94 r11 = r10.Z
            int r0 = r10.a0
            int r2 = r10.b0
            java.lang.Object r11 = r11.l(r0, r2, r10)
            if (r11 != r3) goto L2d
            goto L3f
        L2d:
            r10.Y = r1
            int r4 = r10.c0
            boolean[] r5 = r10.d0
            ug5 r6 = r10.e0
            int r7 = r10.a0
            r8 = 0
            r9 = r10
            java.lang.Object r10 = defpackage.dj6.f(r4, r5, r6, r7, r8, r9)
            if (r10 != r3) goto L40
        L3f:
            return r3
        L40:
            mm7 r10 = defpackage.mm7.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti6.x(java.lang.Object):java.lang.Object");
    }
}
