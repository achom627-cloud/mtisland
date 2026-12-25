package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ff5 extends f66 implements n93 {
    public lq5 W;
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ x83 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff5(x83 x83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ff5) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        ff5 ff5Var = new ff5(this.a0, rp1Var);
        ff5Var.Z = obj;
        return ff5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r11 == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r11 == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0046 -> B:17:0x0049). Please report as a decompilation issue!!! */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.Z
            k67 r0 = (defpackage.k67) r0
            int r1 = r10.Y
            r2 = 2
            r3 = 1
            hr1 r4 = defpackage.hr1.U
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L18
            int r1 = r10.X
            lq5 r5 = r10.W
            defpackage.fy9.e(r11)
            goto L49
        L18:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r10)
            r10 = 0
            return r10
        L1f:
            defpackage.fy9.e(r11)
            goto L31
        L23:
            defpackage.fy9.e(r11)
            r10.Z = r0
            r10.Y = r3
            java.lang.Object r11 = defpackage.i87.b(r0, r10, r2)
            if (r11 != r4) goto L31
            goto L48
        L31:
            lq5 r11 = (defpackage.lq5) r11
            r11.a()
            r1 = 0
            r5 = r11
        L38:
            r10.Z = r0
            r10.W = r5
            r10.X = r1
            r10.Y = r2
            eq5 r11 = defpackage.eq5.U
            java.lang.Object r11 = r0.c(r11, r10)
            if (r11 != r4) goto L49
        L48:
            return r4
        L49:
            dq5 r11 = (defpackage.dq5) r11
            java.util.List r11 = r11.a
            java.lang.Object r11 = defpackage.df1.H(r11)
            lq5 r11 = (defpackage.lq5) r11
            if (r11 != 0) goto L56
            goto L7d
        L56:
            long r6 = r11.c
            long r8 = r5.c
            long r6 = defpackage.p95.g(r6, r8)
            float r6 = defpackage.p95.d(r6)
            yt7 r7 = r0.k()
            float r7 = r7.d()
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L6f
            r1 = r3
        L6f:
            r11.a()
            boolean r11 = r11.d
            if (r11 != 0) goto L38
            if (r1 != 0) goto L7d
            x83 r10 = r10.a0
            r10.c()
        L7d:
            mm7 r10 = defpackage.mm7.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff5.x(java.lang.Object):java.lang.Object");
    }
}
