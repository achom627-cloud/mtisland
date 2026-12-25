package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lo5 extends e67 implements n93 {
    public float Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ boolean c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo5(lj ljVar, rp1 rp1Var, boolean z, boolean z2) {
        super(2, rp1Var);
        this.a0 = z;
        this.b0 = ljVar;
        this.c0 = z2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((lo5) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new lo5(this.b0, rp1Var, this.a0, this.c0);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d A[PHI: r0
      0x009d: PHI (r0v10 float) = (r0v16 float), (r0v18 float) binds: [B:31:0x009a, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Path cross not found for [B:4:0x0011, B:15:0x0034], limit reached: 33 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00bf -> B:30:0x0082). Please report as a decompilation issue!!! */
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
            int r0 = r14.Z
            mm7 r7 = defpackage.mm7.a
            r8 = 4
            r9 = 3
            r1 = 1
            r2 = 0
            r10 = 2
            r11 = 1135869952(0x43b40000, float:360.0)
            lj r12 = r14.b0
            hr1 r13 = defpackage.hr1.U
            if (r0 == 0) goto L34
            if (r0 == r1) goto L2e
            if (r0 == r10) goto L2a
            if (r0 == r9) goto L23
            if (r0 != r8) goto L1d
            defpackage.fy9.e(r15)
            goto L82
        L1d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r0)
            return r2
        L23:
            float r0 = r14.Y
            defpackage.fy9.e(r15)
            goto L9d
        L2a:
            defpackage.fy9.e(r15)
            return r7
        L2e:
            float r0 = r14.Y
            defpackage.fy9.e(r15)
            goto L60
        L34:
            defpackage.fy9.e(r15)
            boolean r0 = r14.a0
            if (r0 != 0) goto L7d
            java.lang.Object r0 = r12.e()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 % r11
            r3 = 1127481344(0x43340000, float:180.0)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 <= 0) goto L4f
            float r3 = r0 - r11
            goto L50
        L4f:
            r3 = r0
        L50:
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r3)
            r14.Y = r0
            r14.Z = r1
            java.lang.Object r1 = r12.h(r14, r4)
            if (r1 != r13) goto L60
            goto Lc1
        L60:
            java.lang.Float r1 = new java.lang.Float
            r3 = 0
            r1.<init>(r3)
            r4 = 7
            xy6 r2 = defpackage.u2a.e(r3, r3, r2, r4)
            r14.Y = r0
            r14.Z = r10
            lj r0 = r14.b0
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r14
            java.lang.Object r0 = defpackage.lj.c(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r13) goto L81
            goto Lc1
        L7d:
            boolean r0 = r14.c0
            if (r0 != 0) goto L82
        L81:
            return r7
        L82:
            java.lang.Object r0 = r12.e()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 % r11
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r0)
            r14.Y = r0
            r14.Z = r9
            java.lang.Object r1 = r12.h(r14, r1)
            if (r1 != r13) goto L9d
            goto Lc1
        L9d:
            float r1 = r0 + r11
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            r1 = 0
            lm2 r3 = defpackage.nm2.d
            r4 = 12000(0x2ee0, float:1.6816E-41)
            lj7 r1 = defpackage.u2a.f(r4, r1, r3, r10)
            r14.Y = r0
            r14.Z = r8
            lj r0 = r14.b0
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r2
            r2 = r1
            r1 = r5
            r5 = r14
            java.lang.Object r0 = defpackage.lj.c(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r13) goto L82
        Lc1:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo5.x(java.lang.Object):java.lang.Object");
    }
}
