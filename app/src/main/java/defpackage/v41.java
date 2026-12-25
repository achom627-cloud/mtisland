package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v41 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ w41 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v41(w41 w41Var, Object obj, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = w41Var;
        this.a0 = obj;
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
        return ((v41) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        w41 w41Var = this.b0;
        switch (i) {
            case 0:
                return new v41(w41Var, this.a0, rp1Var);
            default:
                v41 v41Var = new v41(w41Var, rp1Var);
                v41Var.a0 = obj;
                return v41Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0051 -> B:12:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r14) {
        /*
            r13 = this;
            int r0 = r13.Y
            mm7 r1 = defpackage.mm7.a
            w41 r2 = r13.b0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r4 = defpackage.hr1.U
            r5 = 1
            r6 = 0
            switch(r0) {
                case 0: goto L55;
                default: goto Lf;
            }
        Lf:
            java.lang.Object r0 = r13.a0
            gr1 r0 = (defpackage.gr1) r0
            int r7 = r13.Z
            r8 = 2
            if (r7 == 0) goto L26
            if (r7 == r5) goto L22
            if (r7 != r8) goto L1d
            goto L26
        L1d:
            defpackage.ev2.r(r3)
            r1 = r6
            goto L54
        L22:
            defpackage.fy9.e(r14)
            goto L49
        L26:
            defpackage.fy9.e(r14)
        L29:
            boolean r14 = defpackage.l69.f(r0)
            if (r14 == 0) goto L54
            ib4 r14 = new ib4
            r3 = 5
            r14.<init>(r3)
            r13.a0 = r0
            r13.Z = r5
            xq1 r3 = r13.V
            r3.getClass()
            fi r3 = defpackage.op8.b(r3)
            java.lang.Object r14 = r3.a(r14, r13)
            if (r14 != r4) goto L49
            goto L53
        L49:
            r13.a0 = r0
            r13.Z = r8
            java.lang.Object r14 = defpackage.w41.a(r2, r13)
            if (r14 != r4) goto L29
        L53:
            r1 = r4
        L54:
            return r1
        L55:
            ji5 r0 = r2.i
            int r7 = r13.Z
            if (r7 == 0) goto L67
            if (r7 != r5) goto L62
            defpackage.fy9.e(r14)
            r11 = r13
            goto L86
        L62:
            defpackage.ev2.r(r3)
            r1 = r6
            goto L97
        L67:
            defpackage.fy9.e(r14)
            fi5 r14 = r2.k
            float r7 = r14.i()
            xy6 r9 = defpackage.bl2.c
            a0 r10 = new a0
            r14 = 9
            r10.<init>(r14, r2)
            r13.Z = r5
            r8 = 0
            r12 = 4
            r11 = r13
            java.lang.Object r13 = defpackage.p7a.c(r7, r8, r9, r10, r11, r12)
            if (r13 != r4) goto L86
            r1 = r4
            goto L97
        L86:
            java.lang.Object r13 = r0.getValue()
            java.lang.Object r14 = r11.a0
            boolean r13 = defpackage.oz3.d(r13, r14)
            if (r13 == 0) goto L95
            r0.setValue(r6)
        L95:
            r2.q = r6
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v41.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v41(w41 w41Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = w41Var;
    }
}
