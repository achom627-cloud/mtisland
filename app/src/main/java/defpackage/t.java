package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ nx4 a0;
    public final /* synthetic */ us5 b0;
    public final /* synthetic */ w c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(nx4 nx4Var, us5 us5Var, w wVar, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = nx4Var;
        this.b0 = us5Var;
        this.c0 = wVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((t) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new t(this.a0, this.b0, this.c0, rp1Var, 0);
            default:
                return new t(this.a0, this.b0, this.c0, rp1Var, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r3.a(r9, r10) == r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        if (r3.a(r9, r10) == r6) goto L31;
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
            mm7 r1 = defpackage.mm7.a
            w r2 = r10.c0
            nx4 r3 = r10.a0
            r4 = 0
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r6 = defpackage.hr1.U
            r7 = 1
            r8 = 2
            us5 r9 = r10.b0
            switch(r0) {
                case 0: goto L44;
                default: goto L14;
            }
        L14:
            int r0 = r10.Z
            if (r0 == 0) goto L29
            if (r0 == r7) goto L25
            if (r0 != r8) goto L20
            defpackage.fy9.e(r11)
            goto L41
        L20:
            defpackage.ev2.r(r5)
            r1 = r4
            goto L43
        L25:
            defpackage.fy9.e(r11)
            goto L37
        L29:
            defpackage.fy9.e(r11)
            long r4 = defpackage.bc1.a
            r10.Z = r7
            java.lang.Object r11 = defpackage.u99.b(r4, r10)
            if (r11 != r6) goto L37
            goto L3f
        L37:
            r10.Z = r8
            java.lang.Object r10 = r3.a(r9, r10)
            if (r10 != r6) goto L41
        L3f:
            r1 = r6
            goto L43
        L41:
            r2.w0 = r9
        L43:
            return r1
        L44:
            int r0 = r10.Z
            if (r0 == 0) goto L59
            if (r0 == r7) goto L55
            if (r0 != r8) goto L50
            defpackage.fy9.e(r11)
            goto L71
        L50:
            defpackage.ev2.r(r5)
            r1 = r4
            goto L73
        L55:
            defpackage.fy9.e(r11)
            goto L67
        L59:
            defpackage.fy9.e(r11)
            long r4 = defpackage.bc1.a
            r10.Z = r7
            java.lang.Object r11 = defpackage.u99.b(r4, r10)
            if (r11 != r6) goto L67
            goto L6f
        L67:
            r10.Z = r8
            java.lang.Object r10 = r3.a(r9, r10)
            if (r10 != r6) goto L71
        L6f:
            r1 = r6
            goto L73
        L71:
            r2.A0 = r9
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t.x(java.lang.Object):java.lang.Object");
    }
}
