package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gw6 extends f66 implements n93 {
    public long[] W;
    public int X;
    public int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ hw6 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw6(hw6 hw6Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = hw6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((gw6) v((rp1) obj2, (ml6) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        gw6 gw6Var = new gw6(this.b0, rp1Var);
        gw6Var.a0 = obj;
        return gw6Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007e -> B:26:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bc -> B:37:0x00be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x0095
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            hw6 r1 = r0.b0
            long r2 = r1.U
            long r4 = r1.W
            long r6 = r1.V
            int r8 = r0.Z
            r9 = 0
            r12 = 64
            r13 = 3
            r14 = 2
            r16 = 0
            r18 = 1
            r10 = 1
            hr1 r11 = defpackage.hr1.U
            if (r8 == 0) goto L4b
            if (r8 == r10) goto L3c
            if (r8 == r14) goto L32
            if (r8 != r13) goto L2c
            int r1 = r0.X
            java.lang.Object r6 = r0.a0
            ml6 r6 = (defpackage.ml6) r6
            defpackage.fy9.e(r23)
            r7 = r13
            goto Lbe
        L2c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r0)
            return r9
        L32:
            int r1 = r0.X
            java.lang.Object r8 = r0.a0
            ml6 r8 = (defpackage.ml6) r8
            defpackage.fy9.e(r23)
            goto L93
        L3c:
            int r1 = r0.Y
            int r8 = r0.X
            long[] r15 = r0.W
            java.lang.Object r13 = r0.a0
            ml6 r13 = (defpackage.ml6) r13
            defpackage.fy9.e(r23)
            int r8 = r8 + r10
            goto L59
        L4b:
            defpackage.fy9.e(r23)
            java.lang.Object r8 = r0.a0
            r13 = r8
            ml6 r13 = (defpackage.ml6) r13
            long[] r15 = r1.X
            if (r15 == 0) goto L70
            int r1 = r15.length
            r8 = 0
        L59:
            if (r8 >= r1) goto L70
            r2 = r15[r8]
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r2)
            r0.a0 = r13
            r0.W = r15
            r0.X = r8
            r0.Y = r1
            r0.Z = r10
            r13.c(r0, r4)
            return r11
        L70:
            int r1 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r1 == 0) goto L96
            r8 = r13
            r1 = 0
        L76:
            if (r1 >= r12) goto L95
            long r20 = r18 << r1
            long r20 = r6 & r20
            int r13 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r13 == 0) goto L93
            long r2 = (long) r1
            long r4 = r4 + r2
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            r0.a0 = r8
            r0.W = r9
            r0.X = r1
            r0.Z = r14
            r8.c(r0, r2)
            return r11
        L93:
            int r1 = r1 + r10
            goto L76
        L95:
            r13 = r8
        L96:
            int r1 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r1 == 0) goto Lc1
            r6 = r13
            r15 = 0
        L9c:
            if (r15 >= r12) goto Lc1
            long r7 = r18 << r15
            long r7 = r7 & r2
            int r1 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbc
            long r1 = (long) r15
            long r4 = r4 + r1
            r1 = 64
            long r4 = r4 + r1
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r4)
            r0.a0 = r6
            r0.W = r9
            r0.X = r15
            r7 = 3
            r0.Z = r7
            r6.c(r0, r1)
            return r11
        Lbc:
            r7 = 3
            r1 = r15
        Lbe:
            int r15 = r1 + 1
            goto L9c
        Lc1:
            mm7 r0 = defpackage.mm7.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw6.x(java.lang.Object):java.lang.Object");
    }
}
