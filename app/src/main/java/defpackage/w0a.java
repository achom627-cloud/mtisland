package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:22:0x0066->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x004e A[EDGE_INSN: B:31:0x004e->B:18:0x004e BREAK  A[LOOP:0: B:22:0x0066->B:26:0x0073], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:21:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.k67 r7, defpackage.eq5 r8, defpackage.u00 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.q63
            if (r0 == 0) goto L13
            r0 = r9
            q63 r0 = (defpackage.q63) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L18
        L13:
            q63 r0 = new q63
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.Z
            int r1 = r0.a0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2d
            eq5 r7 = r0.Y
            k67 r8 = r0.X
            defpackage.fy9.e(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L5d
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            r7 = 0
            return r7
        L34:
            defpackage.fy9.e(r9)
            l67 r9 = r7.Z
            dq5 r9 = r9.n0
            java.util.List r9 = r9.a
            int r1 = r9.size()
            r4 = r2
        L42:
            if (r4 >= r1) goto L79
            java.lang.Object r5 = r9.get(r4)
            lq5 r5 = (defpackage.lq5) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L76
        L4e:
            r0.X = r7
            r0.Y = r8
            r0.a0 = r3
            java.lang.Object r9 = r7.c(r8, r0)
            hr1 r1 = defpackage.hr1.U
            if (r9 != r1) goto L5d
            return r1
        L5d:
            dq5 r9 = (defpackage.dq5) r9
            java.util.List r9 = r9.a
            int r1 = r9.size()
            r4 = r2
        L66:
            if (r4 >= r1) goto L79
            java.lang.Object r5 = r9.get(r4)
            lq5 r5 = (defpackage.lq5) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L73
            goto L4e
        L73:
            int r4 = r4 + 1
            goto L66
        L76:
            int r4 = r4 + 1
            goto L42
        L79:
            mm7 r7 = defpackage.mm7.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0a.a(k67, eq5, u00):java.lang.Object");
    }

    public static final Object b(pq5 pq5Var, n93 n93Var, rp1 rp1Var) {
        Object objX0 = ((l67) pq5Var).X0(new vt1(rp1Var.i(), n93Var, null, 1), rp1Var);
        return objX0 == hr1.U ? objX0 : mm7.a;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Security", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(11.19f, 1.36f, -7.0f, 3.11f);
        bj5VarW.d(3.47f, 4.79f, 3.0f, 5.51f, 3.0f, 6.3f);
        bj5VarW.n(11.0f);
        bj5VarW.e(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        bj5VarW.e(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        bj5VarW.n(6.3f);
        bj5VarW.e(0.0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f);
        bj5VarW.i(-7.0f, -3.11f);
        bj5VarW.e(-0.51f, -0.23f, -1.11f, -0.23f, -1.62f, 0.0f);
        hi0.t(bj5VarW, 12.0f, 11.99f, 7.0f);
        bj5VarW.e(-0.53f, 4.12f, -3.28f, 7.79f, -7.0f, 8.94f);
        bj5VarW.n(12.0f);
        bj5VarW.f(5.0f);
        bj5VarW.n(6.3f);
        bj5VarW.i(7.0f, -3.11f);
        bj5VarW.o(8.8f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
