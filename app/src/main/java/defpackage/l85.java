package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l85 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(lj ljVar, rp1 rp1Var, boolean z, boolean z2) {
        super(2, rp1Var);
        this.a0 = z;
        this.b0 = z2;
        this.c0 = ljVar;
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
        return ((l85) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        boolean z = this.b0;
        boolean z2 = this.a0;
        switch (i) {
            case 0:
                return new l85((m85) obj2, z2, z, rp1Var);
            default:
                return new l85((lj) obj2, rp1Var, z2, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0085 -> B:17:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            int r0 = r14.Y
            mm7 r7 = defpackage.mm7.a
            boolean r8 = r14.b0
            boolean r1 = r14.a0
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r9 = defpackage.hr1.U
            java.lang.Object r4 = r14.c0
            r10 = 1
            switch(r0) {
                case 0: goto La1;
                default: goto L13;
            }
        L13:
            r0 = r4
            lj r0 = (defpackage.lj) r0
            int r4 = r14.Z
            r11 = 1135869952(0x43b40000, float:360.0)
            r6 = 4
            r12 = 3
            r13 = 2
            if (r4 == 0) goto L3e
            if (r4 == r10) goto L3a
            if (r4 == r13) goto L36
            if (r4 == r12) goto L32
            if (r4 != r6) goto L2c
            defpackage.fy9.e(r15)
            goto La0
        L2c:
            defpackage.ev2.r(r3)
            r7 = r2
            goto La0
        L32:
            defpackage.fy9.e(r15)
            goto L91
        L36:
            defpackage.fy9.e(r15)
            goto L43
        L3a:
            defpackage.fy9.e(r15)
            goto L6f
        L3e:
            defpackage.fy9.e(r15)
            if (r1 == 0) goto L88
        L43:
            if (r8 == 0) goto La0
            java.lang.Object r1 = r0.e()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = r1 + r11
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            r1 = 0
            lm2 r3 = defpackage.nm2.d
            r4 = 10000(0x2710, float:1.4013E-41)
            lj7 r1 = defpackage.u2a.f(r4, r1, r3, r13)
            r14.Z = r10
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r2
            r2 = r1
            r1 = r5
            r5 = r14
            java.lang.Object r1 = defpackage.lj.c(r0, r1, r2, r3, r4, r5, r6)
            if (r1 != r9) goto L6f
            goto L9f
        L6f:
            java.lang.Object r1 = r0.e()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = r1 % r11
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            r14.Z = r13
            java.lang.Object r1 = r0.h(r14, r2)
            if (r1 != r9) goto L43
            goto L9f
        L88:
            r14.Z = r12
            java.lang.Object r1 = r0.i(r14)
            if (r1 != r9) goto L91
            goto L9f
        L91:
            java.lang.Float r1 = new java.lang.Float
            r2 = 0
            r1.<init>(r2)
            r14.Z = r6
            java.lang.Object r0 = r0.h(r14, r1)
            if (r0 != r9) goto La0
        L9f:
            r7 = r9
        La0:
            return r7
        La1:
            int r0 = r14.Z
            if (r0 == 0) goto Lb0
            if (r0 != r10) goto Lab
            defpackage.fy9.e(r15)
            goto Lc0
        Lab:
            defpackage.ev2.r(r3)
            r7 = r2
            goto Lc0
        Lb0:
            defpackage.fy9.e(r15)
            m85 r4 = (defpackage.m85) r4
            d12 r0 = r4.c
            r14.Z = r10
            java.lang.Object r0 = r0.p(r1, r8, r14)
            if (r0 != r9) goto Lc0
            r7 = r9
        Lc0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l85.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(m85 m85Var, boolean z, boolean z2, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = m85Var;
        this.a0 = z;
        this.b0 = z2;
    }
}
