package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jy4 extends f66 implements n93 {
    public kb3 W;
    public ky4 X;
    public long[] Y;
    public int Z;
    public int a0;
    public int b0;
    public int c0;
    public long d0;
    public int e0;
    public /* synthetic */ Object f0;
    public final /* synthetic */ ky4 g0;
    public final /* synthetic */ kb3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy4(ky4 ky4Var, kb3 kb3Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.g0 = ky4Var;
        this.h0 = kb3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((jy4) v((rp1) obj2, (ml6) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        jy4 jy4Var = new jy4(this.g0, this.h0, rp1Var);
        jy4Var.f0 = obj;
        return jy4Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:19:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            int r1 = r0.e0
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 != r4) goto L25
            int r1 = r0.c0
            int r5 = r0.b0
            long r6 = r0.d0
            int r8 = r0.a0
            int r9 = r0.Z
            long[] r10 = r0.Y
            ky4 r11 = r0.X
            kb3 r12 = r0.W
            java.lang.Object r13 = r0.f0
            ml6 r13 = (defpackage.ml6) r13
            defpackage.fy9.e(r21)
            goto L94
        L25:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r0)
            r0 = 0
            return r0
        L2c:
            defpackage.fy9.e(r21)
            java.lang.Object r1 = r0.f0
            ml6 r1 = (defpackage.ml6) r1
            ky4 r5 = r0.g0
            iy4 r6 = r5.V
            long[] r6 = r6.a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La4
            kb3 r8 = r0.h0
            r9 = r2
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L9f
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r1
            r1 = r2
            r18 = r10
            r11 = r5
            r10 = r6
            r5 = r12
            r12 = r8
            r8 = r9
            r9 = r7
            r6 = r18
        L64:
            if (r1 >= r5) goto L97
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r6
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L94
            int r2 = r8 << 3
            int r2 = r2 + r1
            r12.V = r2
            iy4 r3 = r11.V
            java.lang.Object[] r3 = r3.b
            r2 = r3[r2]
            r0.f0 = r13
            r0.W = r12
            r0.X = r11
            r0.Y = r10
            r0.Z = r9
            r0.a0 = r8
            r0.d0 = r6
            r0.b0 = r5
            r0.c0 = r1
            r0.e0 = r4
            r13.c(r0, r2)
            hr1 r0 = defpackage.hr1.U
            return r0
        L94:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L64
        L97:
            if (r5 != r3) goto La4
            r7 = r9
            r6 = r10
            r5 = r11
            r1 = r13
            r9 = r8
            r8 = r12
        L9f:
            if (r9 == r7) goto La4
            int r9 = r9 + 1
            goto L41
        La4:
            mm7 r0 = defpackage.mm7.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy4.x(java.lang.Object):java.lang.Object");
    }
}
