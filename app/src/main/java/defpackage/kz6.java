package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kz6 extends e67 implements o93 {
    public int Y;
    public /* synthetic */ u13 Z;
    public /* synthetic */ int a0;
    public final /* synthetic */ lz6 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz6(lz6 lz6Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.b0 = lz6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        kz6 kz6Var = new kz6(this.b0, (rp1) obj3);
        kz6Var.Z = (u13) obj;
        kz6Var.a0 = iIntValue;
        return kz6Var.x(mm7.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r4.b(defpackage.iq6.U, r16) == r13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r4.b(defpackage.iq6.W, r16) == r13) goto L34;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            lz6 r1 = r0.b0
            long r2 = r1.V
            u13 r4 = r0.Z
            int r5 = r0.a0
            int r6 = r0.Y
            r7 = 0
            r8 = 5
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            hr1 r13 = defpackage.hr1.U
            if (r6 == 0) goto L37
            if (r6 == r12) goto L33
            if (r6 == r11) goto L2f
            if (r6 == r10) goto L2b
            if (r6 == r9) goto L27
            if (r6 != r8) goto L21
            goto L33
        L21:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r0)
            return r7
        L27:
            defpackage.fy9.e(r17)
            goto L7c
        L2b:
            defpackage.fy9.e(r17)
            goto L6f
        L2f:
            defpackage.fy9.e(r17)
            goto L5a
        L33:
            defpackage.fy9.e(r17)
            goto L8b
        L37:
            defpackage.fy9.e(r17)
            if (r5 <= 0) goto L4b
            r0.Z = r7
            r0.a0 = r5
            r0.Y = r12
            iq6 r1 = defpackage.iq6.U
            java.lang.Object r0 = r4.b(r1, r0)
            if (r0 != r13) goto L8b
            goto L8a
        L4b:
            long r14 = r1.U
            r0.Z = r4
            r0.a0 = r5
            r0.Y = r11
            java.lang.Object r1 = defpackage.u99.b(r14, r0)
            if (r1 != r13) goto L5a
            goto L8a
        L5a:
            r11 = 0
            int r1 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r1 <= 0) goto L7c
            r0.Z = r4
            r0.a0 = r5
            r0.Y = r10
            iq6 r1 = defpackage.iq6.V
            java.lang.Object r1 = r4.b(r1, r0)
            if (r1 != r13) goto L6f
            goto L8a
        L6f:
            r0.Z = r4
            r0.a0 = r5
            r0.Y = r9
            java.lang.Object r1 = defpackage.u99.b(r2, r0)
            if (r1 != r13) goto L7c
            goto L8a
        L7c:
            r0.Z = r7
            r0.a0 = r5
            r0.Y = r8
            iq6 r1 = defpackage.iq6.W
            java.lang.Object r0 = r4.b(r1, r0)
            if (r0 != r13) goto L8b
        L8a:
            return r13
        L8b:
            mm7 r0 = defpackage.mm7.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz6.x(java.lang.Object):java.lang.Object");
    }
}
