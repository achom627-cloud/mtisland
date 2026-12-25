package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tt1 extends f66 implements n93 {
    public lq5 W;
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ float b0;
    public final /* synthetic */ long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(long j, float f, long j2, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = j;
        this.b0 = f;
        this.c0 = j2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((tt1) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        tt1 tt1Var = new tt1(this.a0, this.b0, this.c0, rp1Var);
        tt1Var.Z = obj;
        return tt1Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:12:0x0032 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0020 A[DONT_INVERT, PHI: r1 r4
      0x0020: PHI (r1v2 int) = (r1v1 int), (r1v3 int), (r1v4 int) binds: [B:8:0x001a, B:29:0x0098, B:22:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r4v1 lq5) = (r4v0 lq5), (r4v2 lq5), (r4v4 lq5) binds: [B:8:0x001a, B:29:0x0098, B:22:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0030 -> B:13:0x0033). Please report as a decompilation issue!!! */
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
            java.lang.Object r0 = r13.Z
            k67 r0 = (defpackage.k67) r0
            int r1 = r13.Y
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L14
            int r1 = r13.X
            lq5 r4 = r13.W
            defpackage.fy9.e(r14)
            goto L33
        L14:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r13)
            return r2
        L1a:
            defpackage.fy9.e(r14)
            r14 = 0
            r1 = r14
            r4 = r2
        L20:
            if (r1 != 0) goto L9c
            r13.Z = r0
            r13.W = r4
            r13.X = r1
            r13.Y = r3
            java.lang.Object r14 = defpackage.k67.e(r0, r13)
            hr1 r5 = defpackage.hr1.U
            if (r14 != r5) goto L33
            return r5
        L33:
            dq5 r14 = (defpackage.dq5) r14
            java.util.List r14 = r14.a
            java.util.Iterator r14 = r14.iterator()
        L3b:
            boolean r5 = r14.hasNext()
            if (r5 == 0) goto L53
            java.lang.Object r5 = r14.next()
            r6 = r5
            lq5 r6 = (defpackage.lq5) r6
            long r6 = r6.a
            long r8 = r13.c0
            boolean r6 = defpackage.hg9.c(r6, r8)
            if (r6 == 0) goto L3b
            goto L54
        L53:
            r5 = r2
        L54:
            r14 = r5
            lq5 r14 = (defpackage.lq5) r14
            if (r14 != 0) goto L5b
        L59:
            r1 = r3
            goto L20
        L5b:
            long r5 = r14.c
            r7 = 32
            long r8 = r5 >> r7
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            long r9 = r13.a0
            long r11 = r9 >> r7
            int r7 = (int) r11
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r8 = r8 - r7
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r11
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            long r6 = r9 & r11
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r5 = r5 - r6
            float r6 = java.lang.Math.abs(r8)
            float r7 = r13.b0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 > 0) goto L59
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L96
            goto L59
        L96:
            boolean r5 = r14.d
            if (r5 != 0) goto L20
            r4 = r14
            goto L59
        L9c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt1.x(java.lang.Object):java.lang.Object");
    }
}
