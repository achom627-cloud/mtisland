package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ew0 extends e67 implements o93 {
    public boolean Y;
    public boolean Z;
    public int a0;
    public /* synthetic */ u13 b0;
    public /* synthetic */ ch5 c0;
    public final /* synthetic */ long d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew0(long j, rp1 rp1Var) {
        super(3, rp1Var);
        this.d0 = j;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        ew0 ew0Var = new ew0(this.d0, (rp1) obj3);
        ew0Var.b0 = (u13) obj;
        ew0Var.c0 = (ch5) obj2;
        return ew0Var.x(mm7.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (r0.b(r2, r10) == r9) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        if (r0.b(r11, r10) == r9) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        if (r0.b(r2, r10) == r9) goto L34;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            r10 = this;
            u13 r0 = r10.b0
            ch5 r1 = r10.c0
            int r2 = r10.a0
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            hr1 r9 = defpackage.hr1.U
            if (r2 == 0) goto L36
            if (r2 == r7) goto L31
            if (r2 == r6) goto L29
            if (r2 == r5) goto L21
            if (r2 == r4) goto L31
            if (r2 != r3) goto L1b
            goto L31
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r10)
            return r8
        L21:
            boolean r1 = r10.Z
            boolean r2 = r10.Y
            defpackage.fy9.e(r11)
            goto L89
        L29:
            boolean r1 = r10.Z
            boolean r2 = r10.Y
            defpackage.fy9.e(r11)
            goto L76
        L31:
            defpackage.fy9.e(r11)
            goto Laf
        L36:
            defpackage.fy9.e(r11)
            java.lang.Object r11 = r1.U
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            java.lang.Object r1 = r1.V
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L5e
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r10.b0 = r8
            r10.c0 = r8
            r10.Y = r11
            r10.Z = r1
            r10.a0 = r7
            java.lang.Object r10 = r0.b(r2, r10)
            if (r10 != r9) goto Laf
            goto Lae
        L5e:
            if (r11 == 0) goto L9c
            if (r1 != 0) goto L9c
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r10.b0 = r0
            r10.c0 = r8
            r10.Y = r11
            r10.Z = r1
            r10.a0 = r6
            java.lang.Object r2 = r0.b(r2, r10)
            if (r2 != r9) goto L75
            goto Lae
        L75:
            r2 = r11
        L76:
            r10.b0 = r0
            r10.c0 = r8
            r10.Y = r2
            r10.Z = r1
            r10.a0 = r5
            long r5 = r10.d0
            java.lang.Object r11 = defpackage.u99.b(r5, r10)
            if (r11 != r9) goto L89
            goto Lae
        L89:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r10.b0 = r8
            r10.c0 = r8
            r10.Y = r2
            r10.Z = r1
            r10.a0 = r4
            java.lang.Object r10 = r0.b(r11, r10)
            if (r10 != r9) goto Laf
            goto Lae
        L9c:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r10.b0 = r8
            r10.c0 = r8
            r10.Y = r11
            r10.Z = r1
            r10.a0 = r3
            java.lang.Object r10 = r0.b(r2, r10)
            if (r10 != r9) goto Laf
        Lae:
            return r9
        Laf:
            mm7 r10 = defpackage.mm7.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew0.x(java.lang.Object):java.lang.Object");
    }
}
