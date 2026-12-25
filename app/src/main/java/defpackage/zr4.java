package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zr4 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ hi5 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zr4(hi5 hi5Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = hi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((zr4) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((zr4) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((zr4) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return hr1Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new zr4(this.a0, rp1Var, 0);
            case 1:
                return new zr4(this.a0, rp1Var, 1);
            default:
                return new zr4(this.a0, rp1Var, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0061 -> B:31:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x006e -> B:22:0x0046). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x008e -> B:43:0x0092). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:46:0x00a3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            r11 = this;
            int r0 = r11.Y
            r1 = 1000(0x3e8, double:4.94E-321)
            hi5 r3 = r11.a0
            r4 = 0
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r6 = defpackage.hr1.U
            r7 = 1
            switch(r0) {
                case 0: goto L77;
                case 1: goto L2e;
                default: goto Lf;
            }
        Lf:
            int r0 = r11.Z
            if (r0 == 0) goto L1a
            if (r0 != r7) goto L16
            goto L1a
        L16:
            defpackage.ev2.r(r5)
            goto L2d
        L1a:
            defpackage.fy9.e(r12)
        L1d:
            y97 r12 = new y97
            r0 = 10
            r12.<init>(r0, r3)
            r11.Z = r7
            java.lang.Object r12 = defpackage.op8.d(r12, r11)
            if (r12 != r6) goto L1d
            r4 = r6
        L2d:
            return r4
        L2e:
            int r0 = r11.Z
            r8 = 2
            if (r0 == 0) goto L43
            if (r0 == r7) goto L3f
            if (r0 != r8) goto L3b
            defpackage.fy9.e(r12)
            goto L65
        L3b:
            defpackage.ev2.r(r5)
            goto L64
        L3f:
            defpackage.fy9.e(r12)
            goto L4f
        L43:
            defpackage.fy9.e(r12)
        L46:
            r11.Z = r7
            java.lang.Object r12 = defpackage.u99.b(r1, r11)
            if (r12 != r6) goto L4f
            goto L63
        L4f:
            java.util.List r12 = defpackage.cs4.a
            long r4 = r3.i()
            r9 = 0
            int r12 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r12 > 0) goto L6e
            r11.Z = r8
            java.lang.Object r12 = defpackage.u99.b(r1, r11)
            if (r12 != r6) goto L65
        L63:
            r4 = r6
        L64:
            return r4
        L65:
            java.util.List r12 = defpackage.cs4.a
            r4 = 65000(0xfde8, double:3.21143E-319)
            r3.j(r4)
            goto L46
        L6e:
            long r4 = r3.i()
            long r4 = r4 - r1
            r3.j(r4)
            goto L46
        L77:
            int r0 = r11.Z
            if (r0 == 0) goto L85
            if (r0 != r7) goto L81
            defpackage.fy9.e(r12)
            goto L92
        L81:
            defpackage.ev2.r(r5)
            goto L91
        L85:
            defpackage.fy9.e(r12)
        L88:
            r11.Z = r7
            java.lang.Object r12 = defpackage.u99.b(r1, r11)
            if (r12 != r6) goto L92
            r4 = r6
        L91:
            return r4
        L92:
            java.util.List r12 = defpackage.cs4.a
            long r4 = r3.i()
            r8 = 75000(0x124f8, double:3.7055E-319)
            int r12 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r12 < 0) goto La3
            r4 = 52000(0xcb20, double:2.56914E-319)
            goto La8
        La3:
            long r4 = r3.i()
            long r4 = r4 + r1
        La8:
            r3.j(r4)
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zr4.x(java.lang.Object):java.lang.Object");
    }
}
