package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fk6 extends f66 implements n93 {
    public final /* synthetic */ int W = 0;
    public long X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk6(long j, i26 i26Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.X = j;
        this.a0 = i26Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        mm7 mm7Var = mm7.a;
        k67 k67Var = (k67) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((fk6) v(rp1Var, k67Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.W;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                fk6 fk6Var = new fk6(this.X, (i26) obj2, rp1Var);
                fk6Var.Z = obj;
                return fk6Var;
            default:
                fk6 fk6Var2 = new fk6((lq5) obj2, rp1Var);
                fk6Var2.Z = obj;
                return fk6Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0043 -> B:13:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x0045
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.W
            java.lang.Object r1 = r9.a0
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r4 = defpackage.hr1.U
            r5 = 1
            switch(r0) {
                case 0: goto L51;
                default: goto Ld;
            }
        Ld:
            int r0 = r9.Y
            if (r0 == 0) goto L21
            if (r0 != r5) goto L1d
            long r0 = r9.X
            java.lang.Object r2 = r9.Z
            k67 r2 = (defpackage.k67) r2
            defpackage.fy9.e(r10)
            goto L47
        L1d:
            defpackage.ev2.r(r3)
            goto L50
        L21:
            defpackage.fy9.e(r10)
            java.lang.Object r10 = r9.Z
            k67 r10 = (defpackage.k67) r10
            lq5 r1 = (defpackage.lq5) r1
            long r0 = r1.b
            yt7 r2 = r10.k()
            r2.getClass()
            r2 = 40
            long r2 = r2 + r0
            r0 = r2
            r2 = r10
        L38:
            r9.Z = r2
            r9.X = r0
            r9.Y = r5
            r10 = 3
            java.lang.Object r10 = defpackage.i87.b(r2, r9, r10)
            if (r10 != r4) goto L47
            r2 = r4
            goto L50
        L47:
            lq5 r10 = (defpackage.lq5) r10
            long r6 = r10.b
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r3 < 0) goto L38
            r2 = r10
        L50:
            return r2
        L51:
            i26 r1 = (defpackage.i26) r1
            int r0 = r9.Y
            if (r0 == 0) goto L65
            if (r0 != r5) goto L61
            java.lang.Object r9 = r9.Z
            k67 r9 = (defpackage.k67) r9
            defpackage.fy9.e(r10)
            goto L84
        L61:
            defpackage.ev2.r(r3)
            goto Lb6
        L65:
            defpackage.fy9.e(r10)
            java.lang.Object r10 = r9.Z
            k67 r10 = (defpackage.k67) r10
            long r2 = r9.X
            aw4 r0 = new aw4
            r6 = 12
            r0.<init>(r6, r1)
            r9.Z = r10
            r9.Y = r5
            java.lang.Object r9 = defpackage.hi2.e(r10, r2, r0, r9)
            if (r9 != r4) goto L81
            r2 = r4
            goto Lb6
        L81:
            r8 = r10
            r10 = r9
            r9 = r8
        L84:
            lq5 r10 = (defpackage.lq5) r10
            if (r10 == 0) goto L9c
            long r0 = r1.U
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 == 0) goto L9c
            vg2 r2 = defpackage.vg2.V
            goto Lb6
        L9c:
            l67 r9 = r9.Z
            dq5 r9 = r9.n0
            java.util.List r9 = r9.a
            java.lang.Object r9 = defpackage.df1.F(r9)
            lq5 r9 = (defpackage.lq5) r9
            boolean r10 = defpackage.ag9.e(r9)
            if (r10 == 0) goto Lb4
            r9.a()
            vg2 r2 = defpackage.vg2.U
            goto Lb6
        Lb4:
            vg2 r2 = defpackage.vg2.X
        Lb6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk6.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk6(lq5 lq5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = lq5Var;
    }
}
