package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sf6 {
    public final v94 a;
    public final gr1 b;
    public final n36 c;
    public dz6 d;
    public final o90 e = d58.a(-1, null, null, 6);

    public sf6(v94 v94Var, gr1 gr1Var, n36 n36Var) {
        this.a = v94Var;
        this.b = gr1Var;
        this.c = n36Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [x83] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.sf6 r18, defpackage.sp1 r19) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf6.a(sf6, sp1):java.lang.Object");
    }

    public final boolean b(mf6 mf6Var, float f, x83 x83Var, z83 z83Var) {
        boolean zA;
        int iOrdinal = mf6Var.ordinal();
        v94 v94Var = this.a;
        if (iOrdinal == 0) {
            zA = v94Var.a();
        } else {
            if (iOrdinal != 1) {
                ev2.m();
                return false;
            }
            zA = v94Var.c();
        }
        if (!zA) {
            return false;
        }
        if (this.d == null) {
            this.d = t7a.e(this.b, null, null, new qf6(this, null, 0), 3);
        }
        this.e.c(new of6(mf6Var, f, x83Var, z83Var));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (defpackage.u6a.b(r7, r0) == r5) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.sp1 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.rf6
            if (r0 == 0) goto L13
            r0 = r7
            rf6 r0 = (defpackage.rf6) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L18
        L13:
            rf6 r0 = new rf6
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.Y
            int r1 = r0.a0
            r2 = 0
            r3 = 2
            r4 = 1
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L39
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            sf6 r6 = r0.X
            defpackage.fy9.e(r7)
            goto L5a
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r2
        L33:
            sf6 r6 = r0.X
            defpackage.fy9.e(r7)
            goto L4b
        L39:
            defpackage.fy9.e(r7)
            of6 r7 = defpackage.of6.e
            r0.X = r6
            r0.a0 = r4
            o90 r1 = r6.e
            java.lang.Object r7 = r1.b(r0, r7)
            if (r7 != r5) goto L4b
            goto L59
        L4b:
            dz6 r7 = r6.d
            if (r7 == 0) goto L5a
            r0.X = r6
            r0.a0 = r3
            java.lang.Object r7 = defpackage.u6a.b(r7, r0)
            if (r7 != r5) goto L5a
        L59:
            return r5
        L5a:
            r6.d = r2
            mm7 r6 = defpackage.mm7.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf6.c(sp1):java.lang.Object");
    }
}
