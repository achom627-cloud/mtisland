package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p7a {
    public static kt3 a;
    public static kt3 b;

    public static final Object a(float f, float f2, float f3, yl ylVar, n93 n93Var, e67 e67Var) {
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        oj7 oj7Var = hv9.a;
        z83 z83Var = oj7Var.a;
        hm hmVarC = (hm) z83Var.n(f6);
        if (hmVarC == null) {
            hmVarC = ((hm) z83Var.n(f4)).c();
        }
        hm hmVar = hmVarC;
        Object objB = b(new bm(oj7Var, f4, hmVar, 56), new l87(ylVar, oj7Var, f4, f5, hmVar), Long.MIN_VALUE, new ci2(2, n93Var), e67Var);
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (objB != hr1Var) {
            objB = mm7Var;
        }
        return objB == hr1Var ? objB : mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0106 A[Catch: CancellationException -> 0x0159, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0159, blocks: (B:46:0x00f1, B:48:0x0106), top: B:82:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x013a A[Catch: CancellationException -> 0x003e, TryCatch #2 {CancellationException -> 0x003e, blocks: (B:14:0x0039, B:52:0x012a, B:54:0x013a, B:55:0x013f), top: B:78:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x013f A[Catch: CancellationException -> 0x003e, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x003e, blocks: (B:14:0x0039, B:52:0x012a, B:54:0x013a, B:55:0x013f), top: B:78:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.bm r24, defpackage.pl r25, long r26, final defpackage.z83 r28, defpackage.sp1 r29) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7a.b(bm, pl, long, z83, sp1):java.lang.Object");
    }

    public static /* synthetic */ Object c(float f, float f2, yl ylVar, n93 n93Var, e67 e67Var, int i) {
        if ((i & 8) != 0) {
            ylVar = u2a.e(0.0f, 0.0f, null, 7);
        }
        return a(f, f2, 0.0f, ylVar, n93Var, e67Var);
    }

    public static final Object d(bm bmVar, q82 q82Var, boolean z, z83 z83Var, sp1 sp1Var) {
        Object objB = b(bmVar, new p82(q82Var, bmVar.U, bmVar.V.getValue(), bmVar.W), z ? bmVar.X : Long.MIN_VALUE, z83Var, sp1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public static final Object e(bm bmVar, Float f, yl ylVar, boolean z, z83 z83Var, sp1 sp1Var) {
        Object objB = b(bmVar, new l87(ylVar, bmVar.U, bmVar.V.getValue(), f, bmVar.W), z ? bmVar.X : Long.MIN_VALUE, z83Var, sp1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public static /* synthetic */ Object f(bm bmVar, Float f, xy6 xy6Var, boolean z, z83 z83Var, sp1 sp1Var, int i) {
        if ((i & 2) != 0) {
            xy6Var = u2a.e(0.0f, 0.0f, null, 7);
        }
        xy6 xy6Var2 = xy6Var;
        if ((i & 8) != 0) {
            z83Var = new ri6(18);
        }
        return e(bmVar, f, xy6Var2, z, z83Var, sp1Var);
    }

    public static final void g(wl wlVar, long j, float f, pl plVar, bm bmVar, z83 z83Var) {
        long jC = f == 0.0f ? plVar.c() : (long) ((j - wlVar.c) / f);
        wlVar.g = j;
        wlVar.e.setValue(plVar.b(jC));
        wlVar.f = plVar.f(jC);
        if (plVar.g(jC)) {
            wlVar.h = wlVar.g;
            wlVar.i.setValue(Boolean.FALSE);
        }
        k(wlVar, bmVar);
        z83Var.n(wlVar);
    }

    public static final kt3 h() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.BugReport", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(19.0f, 8.0f, -1.81f);
        bj5VarV.e(-0.45f, -0.78f, -1.07f, -1.45f, -1.82f, -1.96f);
        bj5VarV.i(0.93f, -0.93f);
        bj5VarV.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarV.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarV.i(-1.47f, 1.47f);
        bj5VarV.d(12.96f, 5.06f, 12.49f, 5.0f, 12.0f, 5.0f);
        bj5VarV.m(-0.96f, 0.06f, -1.41f, 0.17f);
        bj5VarV.h(9.11f, 3.7f);
        bj5VarV.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarV.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarV.i(0.92f, 0.93f);
        bj5VarV.d(7.88f, 6.55f, 7.26f, 7.22f, 6.81f, 8.0f);
        bj5VarV.h(5.0f, 8.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.g(1.09f);
        bj5VarV.e(-0.05f, 0.33f, -0.09f, 0.66f, -0.09f, 1.0f);
        bj5VarV.o(1.0f);
        bj5VarV.h(5.0f, 12.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.g(1.0f);
        bj5VarV.o(1.0f);
        bj5VarV.e(0.0f, 0.34f, 0.04f, 0.67f, 0.09f, 1.0f);
        bj5VarV.h(5.0f, 16.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.g(1.81f);
        bj5VarV.e(1.04f, 1.79f, 2.97f, 3.0f, 5.19f, 3.0f);
        bj5VarV.m(4.15f, -1.21f, 5.19f, -3.0f);
        bj5VarV.h(19.0f, 18.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.g(-1.09f);
        bj5VarV.e(0.05f, -0.33f, 0.09f, -0.66f, 0.09f, -1.0f);
        bj5VarV.o(-1.0f);
        bj5VarV.g(1.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.g(-1.0f);
        bj5VarV.o(-1.0f);
        bj5VarV.e(0.0f, -0.34f, -0.04f, -0.67f, -0.09f, -1.0f);
        bj5VarV.h(19.0f, 10.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.m(-0.45f, -1.0f, -1.0f, -1.0f);
        hi0.t(bj5VarV, 13.0f, 16.0f, -2.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarV.g(2.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.m(-0.45f, 1.0f, -1.0f, 1.0f);
        hi0.t(bj5VarV, 13.0f, 12.0f, -2.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarV.g(2.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final float i(xq1 xq1Var) {
        yu4 yu4Var = (yu4) xq1Var.Q(fa6.Y);
        float fG0 = yu4Var != null ? yu4Var.g0() : 1.0f;
        if (fG0 >= 0.0f) {
            return fG0;
        }
        yr5.b("negative scale factor");
        return fG0;
    }

    public static final kt3 j() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Keyboard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 7.0f);
        bj5Var.o(10.0f);
        bj5Var.h(4.0f, 17.0f);
        bj5Var.h(4.0f, 7.0f);
        bj5Var.g(16.0f);
        bj5Var.k(0.0f, -2.0f);
        bj5Var.h(4.0f, 5.0f);
        bj5Var.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5Var.h(2.0f, 17.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 7.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        uq1.t(bj5Var, 11.0f, 8.0f, 2.0f, 2.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        bj5Var.j(11.0f, 11.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        bj5Var.j(8.0f, 8.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.h(8.0f, 10.0f);
        bj5Var.c();
        hi0.B(bj5Var, 8.0f, 11.0f, 2.0f, 2.0f);
        hi0.z(bj5Var, 8.0f, 13.0f, 5.0f, 11.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.h(5.0f, 13.0f);
        bj5Var.c();
        hi0.B(bj5Var, 5.0f, 8.0f, 2.0f, 2.0f);
        hi0.z(bj5Var, 5.0f, 10.0f, 8.0f, 14.0f);
        bj5Var.g(8.0f);
        bj5Var.o(2.0f);
        bj5Var.h(8.0f, 16.0f);
        bj5Var.c();
        hi0.B(bj5Var, 14.0f, 11.0f, 2.0f, 2.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 8.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        bj5Var.j(17.0f, 11.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        hi0.B(bj5Var, 17.0f, 8.0f, 2.0f, 2.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final void k(wl wlVar, bm bmVar) {
        bmVar.V.setValue(wlVar.e.getValue());
        hm hmVar = bmVar.W;
        hm hmVar2 = wlVar.f;
        int iB = hmVar.b();
        for (int i = 0; i < iB; i++) {
            hmVar.e(i, hmVar2.a(i));
        }
        bmVar.Y = wlVar.h;
        bmVar.X = wlVar.g;
        bmVar.Z = ((Boolean) wlVar.i.getValue()).booleanValue();
    }
}
