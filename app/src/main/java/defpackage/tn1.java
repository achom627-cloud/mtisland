package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tn1 extends f66 implements n93 {
    public final /* synthetic */ int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ x83 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tn1(x83 x83Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.W = i;
        this.Z = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        k67 k67Var = (k67) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((tn1) v(rp1Var, k67Var)).x(mm7Var);
                break;
            default:
                ((tn1) v(rp1Var, k67Var)).x(mm7Var);
                break;
        }
        return hr1Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.W) {
            case 0:
                tn1 tn1Var = new tn1(this.Z, rp1Var, 0);
                tn1Var.Y = obj;
                return tn1Var;
            default:
                tn1 tn1Var2 = new tn1(this.Z, rp1Var, 1);
                tn1Var2.Y = obj;
                return tn1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0095  */
    /* JADX WARN: Code duplicated, block: B:46:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[LOOP:0: B:41:0x008f->B:48:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0043 -> B:12:0x0026). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x007a -> B:35:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.W
            x83 r1 = r8.Z
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r4 = defpackage.hr1.U
            r5 = 1
            r6 = 2
            switch(r0) {
                case 0: goto L47;
                default: goto Le;
            }
        Le:
            java.lang.Object r0 = r8.Y
            k67 r0 = (defpackage.k67) r0
            int r7 = r8.X
            if (r7 == 0) goto L23
            if (r7 == r5) goto L1f
            if (r7 != r6) goto L1b
            goto L23
        L1b:
            defpackage.ev2.r(r3)
            goto L46
        L1f:
            defpackage.fy9.e(r9)
            goto L31
        L23:
            defpackage.fy9.e(r9)
        L26:
            r8.Y = r0
            r8.X = r5
            java.lang.Object r9 = defpackage.i87.b(r0, r8, r6)
            if (r9 != r4) goto L31
            goto L45
        L31:
            lq5 r9 = (defpackage.lq5) r9
            r1.c()
            r9.a()
            r8.Y = r0
            r8.X = r6
            eq5 r9 = defpackage.eq5.V
            java.lang.Object r9 = defpackage.i87.i(r0, r9, r8)
            if (r9 != r4) goto L26
        L45:
            r2 = r4
        L46:
            return r2
        L47:
            java.lang.Object r0 = r8.Y
            k67 r0 = (defpackage.k67) r0
            int r7 = r8.X
            if (r7 == 0) goto L5f
            if (r7 == r5) goto L5b
            if (r7 != r6) goto L57
            defpackage.fy9.e(r9)
            goto L7e
        L57:
            defpackage.ev2.r(r3)
            goto L7d
        L5b:
            defpackage.fy9.e(r9)
            goto L6d
        L5f:
            defpackage.fy9.e(r9)
        L62:
            r8.Y = r0
            r8.X = r5
            java.lang.Object r9 = defpackage.i87.b(r0, r8, r6)
            if (r9 != r4) goto L6d
            goto L7c
        L6d:
            lq5 r9 = (defpackage.lq5) r9
            r1.c()
        L72:
            r8.Y = r0
            r8.X = r6
            java.lang.Object r9 = defpackage.k67.e(r0, r8)
            if (r9 != r4) goto L7e
        L7c:
            r2 = r4
        L7d:
            return r2
        L7e:
            dq5 r9 = (defpackage.dq5) r9
            java.util.List r9 = r9.a
            if (r9 == 0) goto L8b
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L8b
            goto L62
        L8b:
            java.util.Iterator r9 = r9.iterator()
        L8f:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L62
            java.lang.Object r2 = r9.next()
            lq5 r2 = (defpackage.lq5) r2
            boolean r2 = r2.d
            if (r2 == 0) goto L8f
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn1.x(java.lang.Object):java.lang.Object");
    }
}
