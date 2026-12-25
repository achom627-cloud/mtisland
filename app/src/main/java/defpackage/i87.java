package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i87 {
    public static final xi2 a = new xi2(3, 2, null);

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.k67 r5, boolean r6, defpackage.eq5 r7, defpackage.rp1 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.z77
            if (r0 == 0) goto L13
            r0 = r8
            z77 r0 = (defpackage.z77) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            z77 r0 = new z77
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.a0
            int r1 = r0.b0
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            boolean r5 = r0.Z
            eq5 r6 = r0.Y
            k67 r7 = r0.X
            defpackage.fy9.e(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r5)
            r5 = 0
            return r5
        L36:
            defpackage.fy9.e(r8)
        L39:
            r0.X = r5
            r0.Y = r7
            r0.Z = r6
            r0.b0 = r2
            java.lang.Object r8 = r5.c(r7, r0)
            hr1 r1 = defpackage.hr1.U
            if (r8 != r1) goto L4a
            return r1
        L4a:
            dq5 r8 = (defpackage.dq5) r8
            boolean r1 = e(r8, r6)
            if (r1 == 0) goto L39
            java.util.List r5 = r8.a
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i87.a(k67, boolean, eq5, rp1):java.lang.Object");
    }

    public static /* synthetic */ Object b(k67 k67Var, rp1 rp1Var, int i) {
        return a(k67Var, (i & 1) != 0, (i & 2) != 0 ? eq5.V : eq5.U, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[LOOP:0: B:19:0x0048->B:20:0x004a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069 A[LOOP:1: B:22:0x005c->B:26:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:18:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.k67 r7, defpackage.sp1 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.a87
            if (r0 == 0) goto L13
            r0 = r8
            a87 r0 = (defpackage.a87) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            a87 r0 = new a87
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.Y
            int r1 = r0.Z
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            k67 r7 = r0.X
            defpackage.fy9.e(r8)
            goto L3e
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            r7 = 0
            return r7
        L2e:
            defpackage.fy9.e(r8)
        L31:
            r0.X = r7
            r0.Z = r2
            java.lang.Object r8 = defpackage.k67.e(r7, r0)
            hr1 r1 = defpackage.hr1.U
            if (r8 != r1) goto L3e
            return r1
        L3e:
            dq5 r8 = (defpackage.dq5) r8
            java.util.List r1 = r8.a
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L48:
            if (r5 >= r3) goto L56
            java.lang.Object r6 = r1.get(r5)
            lq5 r6 = (defpackage.lq5) r6
            r6.a()
            int r5 = r5 + 1
            goto L48
        L56:
            java.util.List r8 = r8.a
            int r1 = r8.size()
        L5c:
            if (r4 >= r1) goto L6c
            java.lang.Object r3 = r8.get(r4)
            lq5 r3 = (defpackage.lq5) r3
            boolean r3 = r3.d
            if (r3 == 0) goto L69
            goto L31
        L69:
            int r4 = r4 + 1
            goto L5c
        L6c:
            mm7 r7 = defpackage.mm7.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i87.c(k67, sp1):java.lang.Object");
    }

    public static Object d(pq5 pq5Var, z83 z83Var, o93 o93Var, z83 z83Var2, rp1 rp1Var, int i) {
        if ((i & 2) != 0) {
            z83Var = null;
        }
        z83 z83Var3 = z83Var;
        if ((i & 4) != 0) {
            o93Var = a;
        }
        Object objD = l69.d(new vj(pq5Var, (Object) null, z83Var3, o93Var, z83Var2, (rp1) null, 8), rp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    public static boolean e(dq5 dq5Var, boolean z) {
        List list = dq5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            lq5 lq5Var = (lq5) list.get(i);
            if (!(z ? ag9.b(lq5Var) : ag9.c(lq5Var))) {
                return false;
            }
        }
        return true;
    }

    public static dz6 f(gr1 gr1Var, t04 t04Var, n93 n93Var) {
        return t7a.e(gr1Var, null, jr1.X, new zx5(t04Var, n93Var, null, 16), 1);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:102:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:104:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:106:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:109:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:26:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:29:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:32:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:34:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:37:0x0214  */
    /* JADX WARN: Code duplicated, block: B:40:0x0225  */
    /* JADX WARN: Code duplicated, block: B:43:0x024d  */
    /* JADX WARN: Code duplicated, block: B:46:0x025a  */
    /* JADX WARN: Code duplicated, block: B:48:0x025e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0263  */
    /* JADX WARN: Code duplicated, block: B:51:0x0267  */
    /* JADX WARN: Code duplicated, block: B:54:0x0273  */
    /* JADX WARN: Code duplicated, block: B:55:0x0283  */
    /* JADX WARN: Code duplicated, block: B:57:0x0297 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0299 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x029b  */
    /* JADX WARN: Code duplicated, block: B:61:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:67:0x02df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0319  */
    /* JADX WARN: Code duplicated, block: B:75:0x031f  */
    /* JADX WARN: Code duplicated, block: B:78:0x033e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0349  */
    /* JADX WARN: Code duplicated, block: B:83:0x0367  */
    /* JADX WARN: Code duplicated, block: B:86:0x037a  */
    /* JADX WARN: Code duplicated, block: B:89:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:92:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:94:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:96:0x03be  */
    /* JADX WARN: Code duplicated, block: B:98:0x03c2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v20, types: [rp1] */
    /* JADX WARN: Type inference failed for: r15v23, types: [rp1] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r4v27, types: [lq5] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    public static final Object g(k67 k67Var, gr1 gr1Var, ss5 ss5Var, z83 z83Var, z83 z83Var2, o93 o93Var, z83 z83Var3, u00 u00Var) {
        e87 e87Var;
        ss5 ss5Var2;
        z83 z83Var4;
        z83 z83Var5;
        o93 o93Var2;
        k67 k67Var2;
        z83 z83Var6;
        gr1 gr1Var2;
        lq5 lq5Var;
        mm7 mm7Var;
        rp1 rp1Var;
        t04 t04VarE;
        ss5 ss5Var3;
        Object objH;
        z83 z83Var7;
        k67 k67Var3;
        z83 z83Var8;
        ss5 ss5Var4;
        z83 z83Var9;
        Object objI;
        z83 z83Var10;
        t04 t04Var;
        k67 k67Var4;
        gr1 gr1Var3;
        ss5 ss5Var5;
        z83 z83Var11;
        o93 o93Var3;
        lq5 lq5Var2;
        o93 o93Var4;
        dz6 dz6VarF;
        dz6 dz6Var;
        Object objR;
        k67 k67Var5;
        z83 z83Var12;
        z83 z83Var13;
        z83 z83Var14;
        lq5 lq5Var3;
        t04 t04Var2;
        pg4 pg4Var;
        rp1 rp1Var2;
        ss5 ss5Var6;
        gr1 gr1Var4;
        t04 t04Var3;
        lq5 lq5Var4;
        rp1 rp1Var3;
        dz6 dz6VarE;
        z83 z83Var15;
        ss5 ss5Var7;
        Object objH2;
        t04 t04Var4;
        lq5 lq5Var5;
        lq5 lq5Var6;
        ss5 ss5Var8;
        z83 z83Var16;
        z83 z83Var17;
        k67 k67Var6;
        t04 t04Var5;
        lq5 lq5Var7;
        z83 z83Var18;
        z83 z83Var19;
        ?? r15;
        ?? r4;
        z83 z83Var20;
        pg4 pg4Var2;
        Object obj;
        t04 t04Var6;
        gr1 gr1Var5;
        ?? r16;
        if (u00Var instanceof e87) {
            e87Var = (e87) u00Var;
            int i = e87Var.h0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e87Var.h0 = i - Integer.MIN_VALUE;
            } else {
                e87Var = new e87(u00Var);
            }
        } else {
            e87Var = new e87(u00Var);
        }
        Object objI2 = e87Var.g0;
        int i2 = e87Var.h0;
        jr1 jr1Var = jr1.X;
        eq5 eq5Var = eq5.V;
        og4 og4Var = og4.a;
        xi2 xi2Var = a;
        mm7 mm7Var2 = mm7.a;
        hr1 hr1Var = hr1.U;
        switch (i2) {
            case 0:
                fy9.e(objI2);
                e87Var.X = k67Var;
                e87Var.Y = gr1Var;
                ss5Var2 = ss5Var;
                e87Var.Z = ss5Var2;
                z83Var4 = z83Var;
                e87Var.a0 = z83Var4;
                z83Var5 = z83Var2;
                e87Var.b0 = z83Var5;
                o93Var2 = o93Var;
                e87Var.c0 = o93Var2;
                e87Var.d0 = z83Var3;
                e87Var.h0 = 1;
                Object objB = b(k67Var, e87Var, 3);
                if (objB != hr1Var) {
                    k67Var2 = k67Var;
                    z83Var6 = z83Var3;
                    gr1Var2 = gr1Var;
                    objI2 = objB;
                    lq5 lq5Var8 = (lq5) objI2;
                    lq5Var8.a();
                    lq5Var = lq5Var8;
                    mm7Var = mm7Var2;
                    rp1Var = null;
                    t04VarE = t7a.e(gr1Var2, null, jr1Var, new c87(ss5Var2, rp1Var, 1), 1);
                    if (o93Var2 != xi2Var) {
                        ss5 ss5Var9 = ss5Var2;
                        ss5Var3 = ss5Var9;
                        f(gr1Var2, t04VarE, new f87(o93Var2, ss5Var9, lq5Var, rp1Var, 0));
                    } else {
                        ss5Var3 = ss5Var2;
                    }
                    if (z83Var5 == null) {
                        e87Var.X = k67Var2;
                        e87Var.Y = gr1Var2;
                        e87Var.Z = ss5Var3;
                        e87Var.a0 = z83Var4;
                        e87Var.b0 = z83Var5;
                        e87Var.c0 = o93Var2;
                        e87Var.d0 = z83Var6;
                        e87Var.e0 = t04VarE;
                        e87Var.h0 = 2;
                        objI = i(k67Var2, eq5Var, e87Var);
                        if (objI != hr1Var) {
                            z83Var10 = z83Var6;
                            t04Var = t04VarE;
                            k67Var4 = k67Var2;
                            gr1Var3 = gr1Var2;
                            ss5Var5 = ss5Var3;
                            objI2 = objI;
                            o93 o93Var5 = o93Var2;
                            z83Var11 = z83Var4;
                            o93Var3 = o93Var5;
                            lq5Var2 = (lq5) objI2;
                            ss5 ss5Var10 = ss5Var5;
                            o93Var4 = o93Var3;
                            ss5Var4 = ss5Var10;
                            if (lq5Var2 == null) {
                                dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 3));
                            } else {
                                lq5Var2.a();
                                dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 4));
                            }
                            if (lq5Var2 != null) {
                                if (z83Var11 == null) {
                                    e87Var.X = k67Var4;
                                    e87Var.Y = gr1Var3;
                                    e87Var.Z = ss5Var4;
                                    e87Var.a0 = z83Var11;
                                    e87Var.b0 = z83Var5;
                                    e87Var.c0 = o93Var4;
                                    e87Var.d0 = z83Var10;
                                    e87Var.e0 = lq5Var2;
                                    e87Var.f0 = dz6VarF;
                                    e87Var.h0 = 5;
                                    dz6Var = dz6VarF;
                                    objR = k67Var4.r(k67Var4.k().b(), new fk6(lq5Var2, null), e87Var);
                                    if (objR != hr1Var) {
                                        k67Var5 = k67Var4;
                                        z83Var12 = z83Var5;
                                        z83Var13 = z83Var11;
                                        z83Var14 = z83Var10;
                                        lq5Var3 = lq5Var2;
                                        objI2 = objR;
                                        t04Var2 = dz6Var;
                                        lq5Var4 = (lq5) objI2;
                                        if (lq5Var4 != null) {
                                            rp1Var3 = null;
                                            dz6VarE = t7a.e(gr1Var3, null, jr1Var, new xi5(t04Var2, ss5Var4, rp1Var3, 19), 1);
                                            if (o93Var4 != xi2Var) {
                                                ss5 ss5Var11 = ss5Var4;
                                                o93 o93Var6 = o93Var4;
                                                ss5Var7 = ss5Var11;
                                                z83Var15 = null;
                                                f(gr1Var3, dz6VarE, new f87(o93Var6, ss5Var11, lq5Var4, rp1Var3, 1));
                                            } else {
                                                z83Var15 = null;
                                                ss5Var7 = ss5Var4;
                                            }
                                            if (z83Var12 == null) {
                                                e87Var.X = gr1Var3;
                                                e87Var.Y = ss5Var7;
                                                e87Var.Z = z83Var13;
                                                e87Var.a0 = z83Var14;
                                                e87Var.b0 = dz6VarE;
                                                e87Var.c0 = lq5Var3;
                                                e87Var.d0 = z83Var15;
                                                e87Var.e0 = z83Var15;
                                                e87Var.f0 = z83Var15;
                                                e87Var.h0 = 6;
                                                objI2 = i(k67Var5, eq5Var, e87Var);
                                                if (objI2 != hr1Var) {
                                                    lq5 lq5Var9 = lq5Var3;
                                                    t04Var5 = dz6VarE;
                                                    lq5Var7 = lq5Var9;
                                                    z83Var16 = z83Var14;
                                                    gr1Var3 = gr1Var3;
                                                    z83Var18 = z83Var13;
                                                    z83Var19 = z83Var15;
                                                    r4 = (lq5) objI2;
                                                    r15 = z83Var19;
                                                    if (r4 != 0) {
                                                        r4.a();
                                                        f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                        z83Var18.n(new p95(r4.c));
                                                        return mm7Var;
                                                    }
                                                    f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                    if (z83Var16 != null) {
                                                        z83Var16.n(new p95(lq5Var7.c));
                                                        return mm7Var;
                                                    }
                                                }
                                            } else {
                                                e87Var.X = k67Var5;
                                                e87Var.Y = gr1Var3;
                                                e87Var.Z = ss5Var7;
                                                e87Var.a0 = z83Var13;
                                                e87Var.b0 = z83Var12;
                                                e87Var.c0 = z83Var14;
                                                e87Var.d0 = dz6VarE;
                                                e87Var.e0 = lq5Var3;
                                                e87Var.f0 = r25;
                                                e87Var.h0 = 7;
                                                objH2 = h(k67Var5, eq5Var, e87Var);
                                                if (objH2 != hr1Var) {
                                                    z83 z83Var21 = z83Var14;
                                                    t04Var4 = dz6VarE;
                                                    lq5Var5 = lq5Var4;
                                                    objI2 = objH2;
                                                    lq5Var6 = lq5Var3;
                                                    ss5Var8 = ss5Var7;
                                                    z83Var16 = z83Var21;
                                                    z83Var17 = z83Var13;
                                                    k67Var6 = k67Var5;
                                                    z83Var20 = z83Var15;
                                                    pg4Var2 = (pg4) objI2;
                                                    if (oz3.d(pg4Var2, og4Var)) {
                                                        z83Var12.n(new p95(lq5Var5.c));
                                                        e87Var.X = gr1Var3;
                                                        e87Var.Y = ss5Var8;
                                                        e87Var.Z = t04Var4;
                                                        e87Var.a0 = z83Var20;
                                                        e87Var.b0 = z83Var20;
                                                        e87Var.c0 = z83Var20;
                                                        e87Var.d0 = z83Var20;
                                                        e87Var.e0 = z83Var20;
                                                        e87Var.f0 = z83Var20;
                                                        e87Var.h0 = 8;
                                                        if (c(k67Var6, e87Var) != hr1Var) {
                                                            t04Var6 = t04Var4;
                                                            gr1Var5 = gr1Var3;
                                                            r16 = z83Var20;
                                                            f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                                                            return mm7Var;
                                                        }
                                                    } else {
                                                        if (pg4Var2 instanceof ng4) {
                                                            lq5 lq5Var10 = lq5Var6;
                                                            obj = ((ng4) pg4Var2).a;
                                                            lq5Var7 = lq5Var10;
                                                        } else {
                                                            if (pg4Var2 instanceof mg4) {
                                                                ev2.m();
                                                                return null;
                                                            }
                                                            lq5Var7 = lq5Var6;
                                                            obj = z83Var20;
                                                        }
                                                        ss5Var7 = ss5Var8;
                                                        t04Var5 = t04Var4;
                                                        z83Var18 = z83Var17;
                                                        r4 = obj;
                                                        r15 = z83Var20;
                                                        if (r4 != 0) {
                                                            r4.a();
                                                            f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                            z83Var18.n(new p95(r4.c));
                                                            return mm7Var;
                                                        }
                                                        f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                        if (z83Var16 != null) {
                                                            z83Var16.n(new p95(lq5Var7.c));
                                                            return mm7Var;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (z83Var14 != null) {
                                            z83Var14.n(new p95(lq5Var3.c));
                                            return mm7Var;
                                        }
                                    }
                                } else if (z83Var10 != null) {
                                    z83Var10.n(new p95(lq5Var2.c));
                                    return mm7Var;
                                }
                            }
                            return mm7Var;
                        }
                    } else {
                        e87Var.X = k67Var2;
                        e87Var.Y = gr1Var2;
                        e87Var.Z = ss5Var3;
                        e87Var.a0 = z83Var4;
                        e87Var.b0 = z83Var5;
                        e87Var.c0 = o93Var2;
                        e87Var.d0 = z83Var6;
                        e87Var.e0 = lq5Var;
                        e87Var.f0 = t04VarE;
                        e87Var.h0 = 3;
                        objH = h(k67Var2, eq5Var, e87Var);
                        if (objH != hr1Var) {
                            z83 z83Var22 = z83Var5;
                            z83Var7 = z83Var6;
                            k67Var3 = k67Var2;
                            z83Var8 = z83Var4;
                            ss5Var4 = ss5Var3;
                            objI2 = objH;
                            z83Var9 = z83Var22;
                            pg4Var = (pg4) objI2;
                            if (!oz3.d(pg4Var, og4Var)) {
                                if (pg4Var instanceof ng4) {
                                    lq5Var2 = ((ng4) pg4Var).a;
                                } else {
                                    if (!(pg4Var instanceof mg4)) {
                                        ev2.m();
                                        return null;
                                    }
                                    lq5Var2 = null;
                                }
                                t04 t04Var7 = t04VarE;
                                k67Var4 = k67Var3;
                                t04Var = t04Var7;
                                gr1 gr1Var6 = gr1Var2;
                                o93Var4 = o93Var2;
                                z83Var11 = z83Var8;
                                gr1Var3 = gr1Var6;
                                z83Var10 = z83Var7;
                                z83Var5 = z83Var9;
                                if (lq5Var2 == null) {
                                    dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 3));
                                } else {
                                    lq5Var2.a();
                                    dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 4));
                                }
                                if (lq5Var2 != null) {
                                    if (z83Var11 == null) {
                                        e87Var.X = k67Var4;
                                        e87Var.Y = gr1Var3;
                                        e87Var.Z = ss5Var4;
                                        e87Var.a0 = z83Var11;
                                        e87Var.b0 = z83Var5;
                                        e87Var.c0 = o93Var4;
                                        e87Var.d0 = z83Var10;
                                        e87Var.e0 = lq5Var2;
                                        e87Var.f0 = dz6VarF;
                                        e87Var.h0 = 5;
                                        dz6Var = dz6VarF;
                                        objR = k67Var4.r(k67Var4.k().b(), new fk6(lq5Var2, null), e87Var);
                                        if (objR != hr1Var) {
                                            k67Var5 = k67Var4;
                                            z83Var12 = z83Var5;
                                            z83Var13 = z83Var11;
                                            z83Var14 = z83Var10;
                                            lq5Var3 = lq5Var2;
                                            objI2 = objR;
                                            t04Var2 = dz6Var;
                                            lq5Var4 = (lq5) objI2;
                                            if (lq5Var4 != null) {
                                                rp1Var3 = null;
                                                dz6VarE = t7a.e(gr1Var3, null, jr1Var, new xi5(t04Var2, ss5Var4, rp1Var3, 19), 1);
                                                if (o93Var4 != xi2Var) {
                                                    ss5 ss5Var12 = ss5Var4;
                                                    o93 o93Var7 = o93Var4;
                                                    ss5Var7 = ss5Var12;
                                                    z83Var15 = null;
                                                    f(gr1Var3, dz6VarE, new f87(o93Var7, ss5Var12, lq5Var4, rp1Var3, 1));
                                                } else {
                                                    z83Var15 = null;
                                                    ss5Var7 = ss5Var4;
                                                }
                                                if (z83Var12 == null) {
                                                    e87Var.X = gr1Var3;
                                                    e87Var.Y = ss5Var7;
                                                    e87Var.Z = z83Var13;
                                                    e87Var.a0 = z83Var14;
                                                    e87Var.b0 = dz6VarE;
                                                    e87Var.c0 = lq5Var3;
                                                    e87Var.d0 = z83Var15;
                                                    e87Var.e0 = z83Var15;
                                                    e87Var.f0 = z83Var15;
                                                    e87Var.h0 = 6;
                                                    objI2 = i(k67Var5, eq5Var, e87Var);
                                                    if (objI2 != hr1Var) {
                                                        lq5 lq5Var11 = lq5Var3;
                                                        t04Var5 = dz6VarE;
                                                        lq5Var7 = lq5Var11;
                                                        z83Var16 = z83Var14;
                                                        gr1Var3 = gr1Var3;
                                                        z83Var18 = z83Var13;
                                                        z83Var19 = z83Var15;
                                                        r4 = (lq5) objI2;
                                                        r15 = z83Var19;
                                                        if (r4 != 0) {
                                                            r4.a();
                                                            f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                            z83Var18.n(new p95(r4.c));
                                                            return mm7Var;
                                                        }
                                                        f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                        if (z83Var16 != null) {
                                                            z83Var16.n(new p95(lq5Var7.c));
                                                            return mm7Var;
                                                        }
                                                    }
                                                } else {
                                                    e87Var.X = k67Var5;
                                                    e87Var.Y = gr1Var3;
                                                    e87Var.Z = ss5Var7;
                                                    e87Var.a0 = z83Var13;
                                                    e87Var.b0 = z83Var12;
                                                    e87Var.c0 = z83Var14;
                                                    e87Var.d0 = dz6VarE;
                                                    e87Var.e0 = lq5Var3;
                                                    e87Var.f0 = r25;
                                                    e87Var.h0 = 7;
                                                    objH2 = h(k67Var5, eq5Var, e87Var);
                                                    if (objH2 != hr1Var) {
                                                        z83 z83Var23 = z83Var14;
                                                        t04Var4 = dz6VarE;
                                                        lq5Var5 = lq5Var4;
                                                        objI2 = objH2;
                                                        lq5Var6 = lq5Var3;
                                                        ss5Var8 = ss5Var7;
                                                        z83Var16 = z83Var23;
                                                        z83Var17 = z83Var13;
                                                        k67Var6 = k67Var5;
                                                        z83Var20 = z83Var15;
                                                        pg4Var2 = (pg4) objI2;
                                                        if (oz3.d(pg4Var2, og4Var)) {
                                                            z83Var12.n(new p95(lq5Var5.c));
                                                            e87Var.X = gr1Var3;
                                                            e87Var.Y = ss5Var8;
                                                            e87Var.Z = t04Var4;
                                                            e87Var.a0 = z83Var20;
                                                            e87Var.b0 = z83Var20;
                                                            e87Var.c0 = z83Var20;
                                                            e87Var.d0 = z83Var20;
                                                            e87Var.e0 = z83Var20;
                                                            e87Var.f0 = z83Var20;
                                                            e87Var.h0 = 8;
                                                            if (c(k67Var6, e87Var) != hr1Var) {
                                                                t04Var6 = t04Var4;
                                                                gr1Var5 = gr1Var3;
                                                                r16 = z83Var20;
                                                                f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                                                                return mm7Var;
                                                            }
                                                        } else {
                                                            if (pg4Var2 instanceof ng4) {
                                                                lq5 lq5Var12 = lq5Var6;
                                                                obj = ((ng4) pg4Var2).a;
                                                                lq5Var7 = lq5Var12;
                                                            } else {
                                                                if (pg4Var2 instanceof mg4) {
                                                                    ev2.m();
                                                                    return null;
                                                                }
                                                                lq5Var7 = lq5Var6;
                                                                obj = z83Var20;
                                                            }
                                                            ss5Var7 = ss5Var8;
                                                            t04Var5 = t04Var4;
                                                            z83Var18 = z83Var17;
                                                            r4 = obj;
                                                            r15 = z83Var20;
                                                            if (r4 != 0) {
                                                                r4.a();
                                                                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                                z83Var18.n(new p95(r4.c));
                                                                return mm7Var;
                                                            }
                                                            f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                            if (z83Var16 != null) {
                                                                z83Var16.n(new p95(lq5Var7.c));
                                                                return mm7Var;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (z83Var14 != null) {
                                                z83Var14.n(new p95(lq5Var3.c));
                                                return mm7Var;
                                            }
                                        }
                                    } else if (z83Var10 != null) {
                                        z83Var10.n(new p95(lq5Var2.c));
                                        return mm7Var;
                                    }
                                }
                                return mm7Var;
                            }
                            z83Var9.n(new p95(lq5Var.c));
                            e87Var.X = gr1Var2;
                            e87Var.Y = ss5Var4;
                            e87Var.Z = t04VarE;
                            rp1Var2 = null;
                            e87Var.a0 = null;
                            e87Var.b0 = null;
                            e87Var.c0 = null;
                            e87Var.d0 = null;
                            e87Var.e0 = null;
                            e87Var.f0 = null;
                            e87Var.h0 = 4;
                            if (c(k67Var3, e87Var) != hr1Var) {
                                ss5Var6 = ss5Var4;
                                gr1Var4 = gr1Var2;
                                t04Var3 = t04VarE;
                                f(gr1Var4, t04Var3, new b87(ss5Var6, rp1Var2, 2));
                                return mm7Var;
                            }
                        }
                    }
                }
                return hr1Var;
            case 1:
                z83Var6 = (z83) e87Var.d0;
                o93 o93Var8 = (o93) e87Var.c0;
                z83 z83Var24 = (z83) e87Var.b0;
                z83 z83Var25 = e87Var.a0;
                ss5 ss5Var13 = (ss5) e87Var.Z;
                gr1Var2 = (gr1) e87Var.Y;
                k67Var2 = (k67) e87Var.X;
                fy9.e(objI2);
                o93Var2 = o93Var8;
                ss5Var2 = ss5Var13;
                z83Var5 = z83Var24;
                z83Var4 = z83Var25;
                lq5 lq5Var13 = (lq5) objI2;
                lq5Var13.a();
                lq5Var = lq5Var13;
                mm7Var = mm7Var2;
                rp1Var = null;
                t04VarE = t7a.e(gr1Var2, null, jr1Var, new c87(ss5Var2, rp1Var, 1), 1);
                if (o93Var2 != xi2Var) {
                    ss5 ss5Var14 = ss5Var2;
                    ss5Var3 = ss5Var14;
                    f(gr1Var2, t04VarE, new f87(o93Var2, ss5Var14, lq5Var, rp1Var, 0));
                } else {
                    ss5Var3 = ss5Var2;
                }
                if (z83Var5 == null) {
                    e87Var.X = k67Var2;
                    e87Var.Y = gr1Var2;
                    e87Var.Z = ss5Var3;
                    e87Var.a0 = z83Var4;
                    e87Var.b0 = z83Var5;
                    e87Var.c0 = o93Var2;
                    e87Var.d0 = z83Var6;
                    e87Var.e0 = t04VarE;
                    e87Var.h0 = 2;
                    objI = i(k67Var2, eq5Var, e87Var);
                    if (objI != hr1Var) {
                        z83Var10 = z83Var6;
                        t04Var = t04VarE;
                        k67Var4 = k67Var2;
                        gr1Var3 = gr1Var2;
                        ss5Var5 = ss5Var3;
                        objI2 = objI;
                        o93 o93Var9 = o93Var2;
                        z83Var11 = z83Var4;
                        o93Var3 = o93Var9;
                        lq5Var2 = (lq5) objI2;
                        ss5 ss5Var15 = ss5Var5;
                        o93Var4 = o93Var3;
                        ss5Var4 = ss5Var15;
                        if (lq5Var2 == null) {
                            dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 3));
                        } else {
                            lq5Var2.a();
                            dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 4));
                        }
                        if (lq5Var2 != null) {
                            if (z83Var11 == null) {
                                e87Var.X = k67Var4;
                                e87Var.Y = gr1Var3;
                                e87Var.Z = ss5Var4;
                                e87Var.a0 = z83Var11;
                                e87Var.b0 = z83Var5;
                                e87Var.c0 = o93Var4;
                                e87Var.d0 = z83Var10;
                                e87Var.e0 = lq5Var2;
                                e87Var.f0 = dz6VarF;
                                e87Var.h0 = 5;
                                dz6Var = dz6VarF;
                                objR = k67Var4.r(k67Var4.k().b(), new fk6(lq5Var2, null), e87Var);
                                if (objR != hr1Var) {
                                    k67Var5 = k67Var4;
                                    z83Var12 = z83Var5;
                                    z83Var13 = z83Var11;
                                    z83Var14 = z83Var10;
                                    lq5Var3 = lq5Var2;
                                    objI2 = objR;
                                    t04Var2 = dz6Var;
                                    lq5Var4 = (lq5) objI2;
                                    if (lq5Var4 != null) {
                                        rp1Var3 = null;
                                        dz6VarE = t7a.e(gr1Var3, null, jr1Var, new xi5(t04Var2, ss5Var4, rp1Var3, 19), 1);
                                        if (o93Var4 != xi2Var) {
                                            ss5 ss5Var16 = ss5Var4;
                                            o93 o93Var10 = o93Var4;
                                            ss5Var7 = ss5Var16;
                                            z83Var15 = null;
                                            f(gr1Var3, dz6VarE, new f87(o93Var10, ss5Var16, lq5Var4, rp1Var3, 1));
                                        } else {
                                            z83Var15 = null;
                                            ss5Var7 = ss5Var4;
                                        }
                                        if (z83Var12 == null) {
                                            e87Var.X = gr1Var3;
                                            e87Var.Y = ss5Var7;
                                            e87Var.Z = z83Var13;
                                            e87Var.a0 = z83Var14;
                                            e87Var.b0 = dz6VarE;
                                            e87Var.c0 = lq5Var3;
                                            e87Var.d0 = z83Var15;
                                            e87Var.e0 = z83Var15;
                                            e87Var.f0 = z83Var15;
                                            e87Var.h0 = 6;
                                            objI2 = i(k67Var5, eq5Var, e87Var);
                                            if (objI2 != hr1Var) {
                                                lq5 lq5Var14 = lq5Var3;
                                                t04Var5 = dz6VarE;
                                                lq5Var7 = lq5Var14;
                                                z83Var16 = z83Var14;
                                                gr1Var3 = gr1Var3;
                                                z83Var18 = z83Var13;
                                                z83Var19 = z83Var15;
                                                r4 = (lq5) objI2;
                                                r15 = z83Var19;
                                                if (r4 != 0) {
                                                    r4.a();
                                                    f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                    z83Var18.n(new p95(r4.c));
                                                    return mm7Var;
                                                }
                                                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                if (z83Var16 != null) {
                                                    z83Var16.n(new p95(lq5Var7.c));
                                                    return mm7Var;
                                                }
                                            }
                                        } else {
                                            e87Var.X = k67Var5;
                                            e87Var.Y = gr1Var3;
                                            e87Var.Z = ss5Var7;
                                            e87Var.a0 = z83Var13;
                                            e87Var.b0 = z83Var12;
                                            e87Var.c0 = z83Var14;
                                            e87Var.d0 = dz6VarE;
                                            e87Var.e0 = lq5Var3;
                                            e87Var.f0 = r25;
                                            e87Var.h0 = 7;
                                            objH2 = h(k67Var5, eq5Var, e87Var);
                                            if (objH2 != hr1Var) {
                                                z83 z83Var26 = z83Var14;
                                                t04Var4 = dz6VarE;
                                                lq5Var5 = lq5Var4;
                                                objI2 = objH2;
                                                lq5Var6 = lq5Var3;
                                                ss5Var8 = ss5Var7;
                                                z83Var16 = z83Var26;
                                                z83Var17 = z83Var13;
                                                k67Var6 = k67Var5;
                                                z83Var20 = z83Var15;
                                                pg4Var2 = (pg4) objI2;
                                                if (oz3.d(pg4Var2, og4Var)) {
                                                    z83Var12.n(new p95(lq5Var5.c));
                                                    e87Var.X = gr1Var3;
                                                    e87Var.Y = ss5Var8;
                                                    e87Var.Z = t04Var4;
                                                    e87Var.a0 = z83Var20;
                                                    e87Var.b0 = z83Var20;
                                                    e87Var.c0 = z83Var20;
                                                    e87Var.d0 = z83Var20;
                                                    e87Var.e0 = z83Var20;
                                                    e87Var.f0 = z83Var20;
                                                    e87Var.h0 = 8;
                                                    if (c(k67Var6, e87Var) != hr1Var) {
                                                        t04Var6 = t04Var4;
                                                        gr1Var5 = gr1Var3;
                                                        r16 = z83Var20;
                                                        f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                                                        return mm7Var;
                                                    }
                                                } else {
                                                    if (pg4Var2 instanceof ng4) {
                                                        lq5 lq5Var15 = lq5Var6;
                                                        obj = ((ng4) pg4Var2).a;
                                                        lq5Var7 = lq5Var15;
                                                    } else {
                                                        if (pg4Var2 instanceof mg4) {
                                                            ev2.m();
                                                            return null;
                                                        }
                                                        lq5Var7 = lq5Var6;
                                                        obj = z83Var20;
                                                    }
                                                    ss5Var7 = ss5Var8;
                                                    t04Var5 = t04Var4;
                                                    z83Var18 = z83Var17;
                                                    r4 = obj;
                                                    r15 = z83Var20;
                                                    if (r4 != 0) {
                                                        r4.a();
                                                        f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                        z83Var18.n(new p95(r4.c));
                                                        return mm7Var;
                                                    }
                                                    f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                    if (z83Var16 != null) {
                                                        z83Var16.n(new p95(lq5Var7.c));
                                                        return mm7Var;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (z83Var14 != null) {
                                        z83Var14.n(new p95(lq5Var3.c));
                                        return mm7Var;
                                    }
                                }
                            } else if (z83Var10 != null) {
                                z83Var10.n(new p95(lq5Var2.c));
                                return mm7Var;
                            }
                        }
                        return mm7Var;
                    }
                } else {
                    e87Var.X = k67Var2;
                    e87Var.Y = gr1Var2;
                    e87Var.Z = ss5Var3;
                    e87Var.a0 = z83Var4;
                    e87Var.b0 = z83Var5;
                    e87Var.c0 = o93Var2;
                    e87Var.d0 = z83Var6;
                    e87Var.e0 = lq5Var;
                    e87Var.f0 = t04VarE;
                    e87Var.h0 = 3;
                    objH = h(k67Var2, eq5Var, e87Var);
                    if (objH != hr1Var) {
                        z83 z83Var27 = z83Var5;
                        z83Var7 = z83Var6;
                        k67Var3 = k67Var2;
                        z83Var8 = z83Var4;
                        ss5Var4 = ss5Var3;
                        objI2 = objH;
                        z83Var9 = z83Var27;
                        pg4Var = (pg4) objI2;
                        if (!oz3.d(pg4Var, og4Var)) {
                            if (pg4Var instanceof ng4) {
                                lq5Var2 = ((ng4) pg4Var).a;
                            } else {
                                if (!(pg4Var instanceof mg4)) {
                                    ev2.m();
                                    return null;
                                }
                                lq5Var2 = null;
                            }
                            t04 t04Var8 = t04VarE;
                            k67Var4 = k67Var3;
                            t04Var = t04Var8;
                            gr1 gr1Var7 = gr1Var2;
                            o93Var4 = o93Var2;
                            z83Var11 = z83Var8;
                            gr1Var3 = gr1Var7;
                            z83Var10 = z83Var7;
                            z83Var5 = z83Var9;
                            if (lq5Var2 == null) {
                                dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 3));
                            } else {
                                lq5Var2.a();
                                dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 4));
                            }
                            if (lq5Var2 != null) {
                                if (z83Var11 == null) {
                                    e87Var.X = k67Var4;
                                    e87Var.Y = gr1Var3;
                                    e87Var.Z = ss5Var4;
                                    e87Var.a0 = z83Var11;
                                    e87Var.b0 = z83Var5;
                                    e87Var.c0 = o93Var4;
                                    e87Var.d0 = z83Var10;
                                    e87Var.e0 = lq5Var2;
                                    e87Var.f0 = dz6VarF;
                                    e87Var.h0 = 5;
                                    dz6Var = dz6VarF;
                                    objR = k67Var4.r(k67Var4.k().b(), new fk6(lq5Var2, null), e87Var);
                                    if (objR != hr1Var) {
                                        k67Var5 = k67Var4;
                                        z83Var12 = z83Var5;
                                        z83Var13 = z83Var11;
                                        z83Var14 = z83Var10;
                                        lq5Var3 = lq5Var2;
                                        objI2 = objR;
                                        t04Var2 = dz6Var;
                                        lq5Var4 = (lq5) objI2;
                                        if (lq5Var4 != null) {
                                            rp1Var3 = null;
                                            dz6VarE = t7a.e(gr1Var3, null, jr1Var, new xi5(t04Var2, ss5Var4, rp1Var3, 19), 1);
                                            if (o93Var4 != xi2Var) {
                                                ss5 ss5Var17 = ss5Var4;
                                                o93 o93Var11 = o93Var4;
                                                ss5Var7 = ss5Var17;
                                                z83Var15 = null;
                                                f(gr1Var3, dz6VarE, new f87(o93Var11, ss5Var17, lq5Var4, rp1Var3, 1));
                                            } else {
                                                z83Var15 = null;
                                                ss5Var7 = ss5Var4;
                                            }
                                            if (z83Var12 == null) {
                                                e87Var.X = gr1Var3;
                                                e87Var.Y = ss5Var7;
                                                e87Var.Z = z83Var13;
                                                e87Var.a0 = z83Var14;
                                                e87Var.b0 = dz6VarE;
                                                e87Var.c0 = lq5Var3;
                                                e87Var.d0 = z83Var15;
                                                e87Var.e0 = z83Var15;
                                                e87Var.f0 = z83Var15;
                                                e87Var.h0 = 6;
                                                objI2 = i(k67Var5, eq5Var, e87Var);
                                                if (objI2 != hr1Var) {
                                                    lq5 lq5Var16 = lq5Var3;
                                                    t04Var5 = dz6VarE;
                                                    lq5Var7 = lq5Var16;
                                                    z83Var16 = z83Var14;
                                                    gr1Var3 = gr1Var3;
                                                    z83Var18 = z83Var13;
                                                    z83Var19 = z83Var15;
                                                    r4 = (lq5) objI2;
                                                    r15 = z83Var19;
                                                    if (r4 != 0) {
                                                        r4.a();
                                                        f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                        z83Var18.n(new p95(r4.c));
                                                        return mm7Var;
                                                    }
                                                    f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                    if (z83Var16 != null) {
                                                        z83Var16.n(new p95(lq5Var7.c));
                                                        return mm7Var;
                                                    }
                                                }
                                            } else {
                                                e87Var.X = k67Var5;
                                                e87Var.Y = gr1Var3;
                                                e87Var.Z = ss5Var7;
                                                e87Var.a0 = z83Var13;
                                                e87Var.b0 = z83Var12;
                                                e87Var.c0 = z83Var14;
                                                e87Var.d0 = dz6VarE;
                                                e87Var.e0 = lq5Var3;
                                                e87Var.f0 = r25;
                                                e87Var.h0 = 7;
                                                objH2 = h(k67Var5, eq5Var, e87Var);
                                                if (objH2 != hr1Var) {
                                                    z83 z83Var28 = z83Var14;
                                                    t04Var4 = dz6VarE;
                                                    lq5Var5 = lq5Var4;
                                                    objI2 = objH2;
                                                    lq5Var6 = lq5Var3;
                                                    ss5Var8 = ss5Var7;
                                                    z83Var16 = z83Var28;
                                                    z83Var17 = z83Var13;
                                                    k67Var6 = k67Var5;
                                                    z83Var20 = z83Var15;
                                                    pg4Var2 = (pg4) objI2;
                                                    if (oz3.d(pg4Var2, og4Var)) {
                                                        z83Var12.n(new p95(lq5Var5.c));
                                                        e87Var.X = gr1Var3;
                                                        e87Var.Y = ss5Var8;
                                                        e87Var.Z = t04Var4;
                                                        e87Var.a0 = z83Var20;
                                                        e87Var.b0 = z83Var20;
                                                        e87Var.c0 = z83Var20;
                                                        e87Var.d0 = z83Var20;
                                                        e87Var.e0 = z83Var20;
                                                        e87Var.f0 = z83Var20;
                                                        e87Var.h0 = 8;
                                                        if (c(k67Var6, e87Var) != hr1Var) {
                                                            t04Var6 = t04Var4;
                                                            gr1Var5 = gr1Var3;
                                                            r16 = z83Var20;
                                                            f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                                                            return mm7Var;
                                                        }
                                                    } else {
                                                        if (pg4Var2 instanceof ng4) {
                                                            lq5 lq5Var17 = lq5Var6;
                                                            obj = ((ng4) pg4Var2).a;
                                                            lq5Var7 = lq5Var17;
                                                        } else {
                                                            if (pg4Var2 instanceof mg4) {
                                                                ev2.m();
                                                                return null;
                                                            }
                                                            lq5Var7 = lq5Var6;
                                                            obj = z83Var20;
                                                        }
                                                        ss5Var7 = ss5Var8;
                                                        t04Var5 = t04Var4;
                                                        z83Var18 = z83Var17;
                                                        r4 = obj;
                                                        r15 = z83Var20;
                                                        if (r4 != 0) {
                                                            r4.a();
                                                            f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                            z83Var18.n(new p95(r4.c));
                                                            return mm7Var;
                                                        }
                                                        f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                        if (z83Var16 != null) {
                                                            z83Var16.n(new p95(lq5Var7.c));
                                                            return mm7Var;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (z83Var14 != null) {
                                            z83Var14.n(new p95(lq5Var3.c));
                                            return mm7Var;
                                        }
                                    }
                                } else if (z83Var10 != null) {
                                    z83Var10.n(new p95(lq5Var2.c));
                                    return mm7Var;
                                }
                            }
                            return mm7Var;
                        }
                        z83Var9.n(new p95(lq5Var.c));
                        e87Var.X = gr1Var2;
                        e87Var.Y = ss5Var4;
                        e87Var.Z = t04VarE;
                        rp1Var2 = null;
                        e87Var.a0 = null;
                        e87Var.b0 = null;
                        e87Var.c0 = null;
                        e87Var.d0 = null;
                        e87Var.e0 = null;
                        e87Var.f0 = null;
                        e87Var.h0 = 4;
                        if (c(k67Var3, e87Var) != hr1Var) {
                            ss5Var6 = ss5Var4;
                            gr1Var4 = gr1Var2;
                            t04Var3 = t04VarE;
                            f(gr1Var4, t04Var3, new b87(ss5Var6, rp1Var2, 2));
                            return mm7Var;
                        }
                    }
                }
                return hr1Var;
            case 2:
                t04Var = (t04) e87Var.e0;
                z83Var10 = (z83) e87Var.d0;
                o93Var3 = (o93) e87Var.c0;
                z83Var5 = (z83) e87Var.b0;
                z83Var11 = e87Var.a0;
                ss5Var5 = (ss5) e87Var.Z;
                gr1Var3 = (gr1) e87Var.Y;
                k67Var4 = (k67) e87Var.X;
                fy9.e(objI2);
                mm7Var = mm7Var2;
                lq5Var2 = (lq5) objI2;
                ss5 ss5Var18 = ss5Var5;
                o93Var4 = o93Var3;
                ss5Var4 = ss5Var18;
                if (lq5Var2 == null) {
                    dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 3));
                } else {
                    lq5Var2.a();
                    dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 4));
                }
                if (lq5Var2 != null) {
                    if (z83Var11 == null) {
                        e87Var.X = k67Var4;
                        e87Var.Y = gr1Var3;
                        e87Var.Z = ss5Var4;
                        e87Var.a0 = z83Var11;
                        e87Var.b0 = z83Var5;
                        e87Var.c0 = o93Var4;
                        e87Var.d0 = z83Var10;
                        e87Var.e0 = lq5Var2;
                        e87Var.f0 = dz6VarF;
                        e87Var.h0 = 5;
                        dz6Var = dz6VarF;
                        objR = k67Var4.r(k67Var4.k().b(), new fk6(lq5Var2, null), e87Var);
                        if (objR != hr1Var) {
                            k67Var5 = k67Var4;
                            z83Var12 = z83Var5;
                            z83Var13 = z83Var11;
                            z83Var14 = z83Var10;
                            lq5Var3 = lq5Var2;
                            objI2 = objR;
                            t04Var2 = dz6Var;
                            lq5Var4 = (lq5) objI2;
                            if (lq5Var4 != null) {
                                rp1Var3 = null;
                                dz6VarE = t7a.e(gr1Var3, null, jr1Var, new xi5(t04Var2, ss5Var4, rp1Var3, 19), 1);
                                if (o93Var4 != xi2Var) {
                                    ss5 ss5Var19 = ss5Var4;
                                    o93 o93Var12 = o93Var4;
                                    ss5Var7 = ss5Var19;
                                    z83Var15 = null;
                                    f(gr1Var3, dz6VarE, new f87(o93Var12, ss5Var19, lq5Var4, rp1Var3, 1));
                                } else {
                                    z83Var15 = null;
                                    ss5Var7 = ss5Var4;
                                }
                                if (z83Var12 == null) {
                                    e87Var.X = gr1Var3;
                                    e87Var.Y = ss5Var7;
                                    e87Var.Z = z83Var13;
                                    e87Var.a0 = z83Var14;
                                    e87Var.b0 = dz6VarE;
                                    e87Var.c0 = lq5Var3;
                                    e87Var.d0 = z83Var15;
                                    e87Var.e0 = z83Var15;
                                    e87Var.f0 = z83Var15;
                                    e87Var.h0 = 6;
                                    objI2 = i(k67Var5, eq5Var, e87Var);
                                    if (objI2 != hr1Var) {
                                        lq5 lq5Var18 = lq5Var3;
                                        t04Var5 = dz6VarE;
                                        lq5Var7 = lq5Var18;
                                        z83Var16 = z83Var14;
                                        gr1Var3 = gr1Var3;
                                        z83Var18 = z83Var13;
                                        z83Var19 = z83Var15;
                                        r4 = (lq5) objI2;
                                        r15 = z83Var19;
                                        if (r4 != 0) {
                                            r4.a();
                                            f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                            z83Var18.n(new p95(r4.c));
                                            return mm7Var;
                                        }
                                        f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                        if (z83Var16 != null) {
                                            z83Var16.n(new p95(lq5Var7.c));
                                            return mm7Var;
                                        }
                                    }
                                } else {
                                    e87Var.X = k67Var5;
                                    e87Var.Y = gr1Var3;
                                    e87Var.Z = ss5Var7;
                                    e87Var.a0 = z83Var13;
                                    e87Var.b0 = z83Var12;
                                    e87Var.c0 = z83Var14;
                                    e87Var.d0 = dz6VarE;
                                    e87Var.e0 = lq5Var3;
                                    e87Var.f0 = r25;
                                    e87Var.h0 = 7;
                                    objH2 = h(k67Var5, eq5Var, e87Var);
                                    if (objH2 != hr1Var) {
                                        z83 z83Var29 = z83Var14;
                                        t04Var4 = dz6VarE;
                                        lq5Var5 = lq5Var4;
                                        objI2 = objH2;
                                        lq5Var6 = lq5Var3;
                                        ss5Var8 = ss5Var7;
                                        z83Var16 = z83Var29;
                                        z83Var17 = z83Var13;
                                        k67Var6 = k67Var5;
                                        z83Var20 = z83Var15;
                                        pg4Var2 = (pg4) objI2;
                                        if (oz3.d(pg4Var2, og4Var)) {
                                            z83Var12.n(new p95(lq5Var5.c));
                                            e87Var.X = gr1Var3;
                                            e87Var.Y = ss5Var8;
                                            e87Var.Z = t04Var4;
                                            e87Var.a0 = z83Var20;
                                            e87Var.b0 = z83Var20;
                                            e87Var.c0 = z83Var20;
                                            e87Var.d0 = z83Var20;
                                            e87Var.e0 = z83Var20;
                                            e87Var.f0 = z83Var20;
                                            e87Var.h0 = 8;
                                            if (c(k67Var6, e87Var) != hr1Var) {
                                                t04Var6 = t04Var4;
                                                gr1Var5 = gr1Var3;
                                                r16 = z83Var20;
                                                f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                                                return mm7Var;
                                            }
                                        } else {
                                            if (pg4Var2 instanceof ng4) {
                                                lq5 lq5Var19 = lq5Var6;
                                                obj = ((ng4) pg4Var2).a;
                                                lq5Var7 = lq5Var19;
                                            } else {
                                                if (pg4Var2 instanceof mg4) {
                                                    ev2.m();
                                                    return null;
                                                }
                                                lq5Var7 = lq5Var6;
                                                obj = z83Var20;
                                            }
                                            ss5Var7 = ss5Var8;
                                            t04Var5 = t04Var4;
                                            z83Var18 = z83Var17;
                                            r4 = obj;
                                            r15 = z83Var20;
                                            if (r4 != 0) {
                                                r4.a();
                                                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                z83Var18.n(new p95(r4.c));
                                                return mm7Var;
                                            }
                                            f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                            if (z83Var16 != null) {
                                                z83Var16.n(new p95(lq5Var7.c));
                                                return mm7Var;
                                            }
                                        }
                                    }
                                }
                            } else if (z83Var14 != null) {
                                z83Var14.n(new p95(lq5Var3.c));
                                return mm7Var;
                            }
                        }
                        return hr1Var;
                    }
                    if (z83Var10 != null) {
                        z83Var10.n(new p95(lq5Var2.c));
                        return mm7Var;
                    }
                }
                return mm7Var;
            case 3:
                t04 t04Var9 = (t04) e87Var.f0;
                lq5Var = (lq5) e87Var.e0;
                z83 z83Var30 = (z83) e87Var.d0;
                o93 o93Var13 = (o93) e87Var.c0;
                z83 z83Var31 = (z83) e87Var.b0;
                z83 z83Var32 = e87Var.a0;
                ss5 ss5Var20 = (ss5) e87Var.Z;
                gr1 gr1Var8 = (gr1) e87Var.Y;
                k67Var3 = (k67) e87Var.X;
                fy9.e(objI2);
                mm7Var = mm7Var2;
                z83Var9 = z83Var31;
                z83Var8 = z83Var32;
                o93Var2 = o93Var13;
                z83Var7 = z83Var30;
                ss5Var4 = ss5Var20;
                gr1Var2 = gr1Var8;
                t04VarE = t04Var9;
                pg4Var = (pg4) objI2;
                if (!oz3.d(pg4Var, og4Var)) {
                    if (pg4Var instanceof ng4) {
                        lq5Var2 = ((ng4) pg4Var).a;
                    } else {
                        if (!(pg4Var instanceof mg4)) {
                            ev2.m();
                            return null;
                        }
                        lq5Var2 = null;
                    }
                    t04 t04Var10 = t04VarE;
                    k67Var4 = k67Var3;
                    t04Var = t04Var10;
                    gr1 gr1Var9 = gr1Var2;
                    o93Var4 = o93Var2;
                    z83Var11 = z83Var8;
                    gr1Var3 = gr1Var9;
                    z83Var10 = z83Var7;
                    z83Var5 = z83Var9;
                    if (lq5Var2 == null) {
                        dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 3));
                    } else {
                        lq5Var2.a();
                        dz6VarF = f(gr1Var3, t04Var, new b87(ss5Var4, null, 4));
                    }
                    if (lq5Var2 != null) {
                        if (z83Var11 == null) {
                            e87Var.X = k67Var4;
                            e87Var.Y = gr1Var3;
                            e87Var.Z = ss5Var4;
                            e87Var.a0 = z83Var11;
                            e87Var.b0 = z83Var5;
                            e87Var.c0 = o93Var4;
                            e87Var.d0 = z83Var10;
                            e87Var.e0 = lq5Var2;
                            e87Var.f0 = dz6VarF;
                            e87Var.h0 = 5;
                            dz6Var = dz6VarF;
                            objR = k67Var4.r(k67Var4.k().b(), new fk6(lq5Var2, null), e87Var);
                            if (objR != hr1Var) {
                                k67Var5 = k67Var4;
                                z83Var12 = z83Var5;
                                z83Var13 = z83Var11;
                                z83Var14 = z83Var10;
                                lq5Var3 = lq5Var2;
                                objI2 = objR;
                                t04Var2 = dz6Var;
                                lq5Var4 = (lq5) objI2;
                                if (lq5Var4 != null) {
                                    rp1Var3 = null;
                                    dz6VarE = t7a.e(gr1Var3, null, jr1Var, new xi5(t04Var2, ss5Var4, rp1Var3, 19), 1);
                                    if (o93Var4 != xi2Var) {
                                        ss5 ss5Var110 = ss5Var4;
                                        o93 o93Var14 = o93Var4;
                                        ss5Var7 = ss5Var110;
                                        z83Var15 = null;
                                        f(gr1Var3, dz6VarE, new f87(o93Var14, ss5Var110, lq5Var4, rp1Var3, 1));
                                    } else {
                                        z83Var15 = null;
                                        ss5Var7 = ss5Var4;
                                    }
                                    if (z83Var12 == null) {
                                        e87Var.X = gr1Var3;
                                        e87Var.Y = ss5Var7;
                                        e87Var.Z = z83Var13;
                                        e87Var.a0 = z83Var14;
                                        e87Var.b0 = dz6VarE;
                                        e87Var.c0 = lq5Var3;
                                        e87Var.d0 = z83Var15;
                                        e87Var.e0 = z83Var15;
                                        e87Var.f0 = z83Var15;
                                        e87Var.h0 = 6;
                                        objI2 = i(k67Var5, eq5Var, e87Var);
                                        if (objI2 != hr1Var) {
                                            lq5 lq5Var110 = lq5Var3;
                                            t04Var5 = dz6VarE;
                                            lq5Var7 = lq5Var110;
                                            z83Var16 = z83Var14;
                                            gr1Var3 = gr1Var3;
                                            z83Var18 = z83Var13;
                                            z83Var19 = z83Var15;
                                            r4 = (lq5) objI2;
                                            r15 = z83Var19;
                                            if (r4 != 0) {
                                                r4.a();
                                                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                z83Var18.n(new p95(r4.c));
                                                return mm7Var;
                                            }
                                            f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                            if (z83Var16 != null) {
                                                z83Var16.n(new p95(lq5Var7.c));
                                                return mm7Var;
                                            }
                                        }
                                    } else {
                                        e87Var.X = k67Var5;
                                        e87Var.Y = gr1Var3;
                                        e87Var.Z = ss5Var7;
                                        e87Var.a0 = z83Var13;
                                        e87Var.b0 = z83Var12;
                                        e87Var.c0 = z83Var14;
                                        e87Var.d0 = dz6VarE;
                                        e87Var.e0 = lq5Var3;
                                        e87Var.f0 = r25;
                                        e87Var.h0 = 7;
                                        objH2 = h(k67Var5, eq5Var, e87Var);
                                        if (objH2 != hr1Var) {
                                            z83 z83Var210 = z83Var14;
                                            t04Var4 = dz6VarE;
                                            lq5Var5 = lq5Var4;
                                            objI2 = objH2;
                                            lq5Var6 = lq5Var3;
                                            ss5Var8 = ss5Var7;
                                            z83Var16 = z83Var210;
                                            z83Var17 = z83Var13;
                                            k67Var6 = k67Var5;
                                            z83Var20 = z83Var15;
                                            pg4Var2 = (pg4) objI2;
                                            if (oz3.d(pg4Var2, og4Var)) {
                                                z83Var12.n(new p95(lq5Var5.c));
                                                e87Var.X = gr1Var3;
                                                e87Var.Y = ss5Var8;
                                                e87Var.Z = t04Var4;
                                                e87Var.a0 = z83Var20;
                                                e87Var.b0 = z83Var20;
                                                e87Var.c0 = z83Var20;
                                                e87Var.d0 = z83Var20;
                                                e87Var.e0 = z83Var20;
                                                e87Var.f0 = z83Var20;
                                                e87Var.h0 = 8;
                                                if (c(k67Var6, e87Var) != hr1Var) {
                                                    t04Var6 = t04Var4;
                                                    gr1Var5 = gr1Var3;
                                                    r16 = z83Var20;
                                                    f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                                                    return mm7Var;
                                                }
                                            } else {
                                                if (pg4Var2 instanceof ng4) {
                                                    lq5 lq5Var111 = lq5Var6;
                                                    obj = ((ng4) pg4Var2).a;
                                                    lq5Var7 = lq5Var111;
                                                } else {
                                                    if (pg4Var2 instanceof mg4) {
                                                        ev2.m();
                                                        return null;
                                                    }
                                                    lq5Var7 = lq5Var6;
                                                    obj = z83Var20;
                                                }
                                                ss5Var7 = ss5Var8;
                                                t04Var5 = t04Var4;
                                                z83Var18 = z83Var17;
                                                r4 = obj;
                                                r15 = z83Var20;
                                                if (r4 != 0) {
                                                    r4.a();
                                                    f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                                    z83Var18.n(new p95(r4.c));
                                                    return mm7Var;
                                                }
                                                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                                if (z83Var16 != null) {
                                                    z83Var16.n(new p95(lq5Var7.c));
                                                    return mm7Var;
                                                }
                                            }
                                        }
                                    }
                                } else if (z83Var14 != null) {
                                    z83Var14.n(new p95(lq5Var3.c));
                                    return mm7Var;
                                }
                            }
                        } else if (z83Var10 != null) {
                            z83Var10.n(new p95(lq5Var2.c));
                            return mm7Var;
                        }
                    }
                    return mm7Var;
                }
                z83Var9.n(new p95(lq5Var.c));
                e87Var.X = gr1Var2;
                e87Var.Y = ss5Var4;
                e87Var.Z = t04VarE;
                rp1Var2 = null;
                e87Var.a0 = null;
                e87Var.b0 = null;
                e87Var.c0 = null;
                e87Var.d0 = null;
                e87Var.e0 = null;
                e87Var.f0 = null;
                e87Var.h0 = 4;
                if (c(k67Var3, e87Var) != hr1Var) {
                    ss5Var6 = ss5Var4;
                    gr1Var4 = gr1Var2;
                    t04Var3 = t04VarE;
                    f(gr1Var4, t04Var3, new b87(ss5Var6, rp1Var2, 2));
                    return mm7Var;
                }
                return hr1Var;
            case 4:
                t04Var3 = (t04) e87Var.Z;
                ss5Var6 = (ss5) e87Var.Y;
                gr1Var4 = (gr1) e87Var.X;
                fy9.e(objI2);
                mm7Var = mm7Var2;
                rp1Var2 = null;
                f(gr1Var4, t04Var3, new b87(ss5Var6, rp1Var2, 2));
                return mm7Var;
            case 5:
                t04 t04Var11 = (t04) e87Var.f0;
                lq5Var3 = (lq5) e87Var.e0;
                z83Var14 = (z83) e87Var.d0;
                o93Var4 = (o93) e87Var.c0;
                z83Var12 = (z83) e87Var.b0;
                z83Var13 = e87Var.a0;
                ss5Var4 = (ss5) e87Var.Z;
                gr1Var3 = (gr1) e87Var.Y;
                k67 k67Var7 = (k67) e87Var.X;
                fy9.e(objI2);
                eq5Var = eq5Var;
                og4Var = og4Var;
                mm7Var = mm7Var2;
                k67Var5 = k67Var7;
                t04Var2 = t04Var11;
                lq5Var4 = (lq5) objI2;
                if (lq5Var4 != null) {
                    rp1Var3 = null;
                    dz6VarE = t7a.e(gr1Var3, null, jr1Var, new xi5(t04Var2, ss5Var4, rp1Var3, 19), 1);
                    if (o93Var4 != xi2Var) {
                        ss5 ss5Var111 = ss5Var4;
                        o93 o93Var15 = o93Var4;
                        ss5Var7 = ss5Var111;
                        z83Var15 = null;
                        f(gr1Var3, dz6VarE, new f87(o93Var15, ss5Var111, lq5Var4, rp1Var3, 1));
                    } else {
                        z83Var15 = null;
                        ss5Var7 = ss5Var4;
                    }
                    if (z83Var12 == null) {
                        e87Var.X = gr1Var3;
                        e87Var.Y = ss5Var7;
                        e87Var.Z = z83Var13;
                        e87Var.a0 = z83Var14;
                        e87Var.b0 = dz6VarE;
                        e87Var.c0 = lq5Var3;
                        e87Var.d0 = z83Var15;
                        e87Var.e0 = z83Var15;
                        e87Var.f0 = z83Var15;
                        e87Var.h0 = 6;
                        objI2 = i(k67Var5, eq5Var, e87Var);
                        if (objI2 != hr1Var) {
                            lq5 lq5Var112 = lq5Var3;
                            t04Var5 = dz6VarE;
                            lq5Var7 = lq5Var112;
                            z83Var16 = z83Var14;
                            gr1Var3 = gr1Var3;
                            z83Var18 = z83Var13;
                            z83Var19 = z83Var15;
                            r4 = (lq5) objI2;
                            r15 = z83Var19;
                            if (r4 != 0) {
                                r4.a();
                                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                z83Var18.n(new p95(r4.c));
                                return mm7Var;
                            }
                            f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                            if (z83Var16 != null) {
                                z83Var16.n(new p95(lq5Var7.c));
                                return mm7Var;
                            }
                        }
                    } else {
                        e87Var.X = k67Var5;
                        e87Var.Y = gr1Var3;
                        e87Var.Z = ss5Var7;
                        e87Var.a0 = z83Var13;
                        e87Var.b0 = z83Var12;
                        e87Var.c0 = z83Var14;
                        e87Var.d0 = dz6VarE;
                        e87Var.e0 = lq5Var3;
                        e87Var.f0 = r25;
                        e87Var.h0 = 7;
                        objH2 = h(k67Var5, eq5Var, e87Var);
                        if (objH2 != hr1Var) {
                            z83 z83Var211 = z83Var14;
                            t04Var4 = dz6VarE;
                            lq5Var5 = lq5Var4;
                            objI2 = objH2;
                            lq5Var6 = lq5Var3;
                            ss5Var8 = ss5Var7;
                            z83Var16 = z83Var211;
                            z83Var17 = z83Var13;
                            k67Var6 = k67Var5;
                            z83Var20 = z83Var15;
                            pg4Var2 = (pg4) objI2;
                            if (oz3.d(pg4Var2, og4Var)) {
                                z83Var12.n(new p95(lq5Var5.c));
                                e87Var.X = gr1Var3;
                                e87Var.Y = ss5Var8;
                                e87Var.Z = t04Var4;
                                e87Var.a0 = z83Var20;
                                e87Var.b0 = z83Var20;
                                e87Var.c0 = z83Var20;
                                e87Var.d0 = z83Var20;
                                e87Var.e0 = z83Var20;
                                e87Var.f0 = z83Var20;
                                e87Var.h0 = 8;
                                if (c(k67Var6, e87Var) != hr1Var) {
                                    t04Var6 = t04Var4;
                                    gr1Var5 = gr1Var3;
                                    r16 = z83Var20;
                                    f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                                    return mm7Var;
                                }
                            } else {
                                if (pg4Var2 instanceof ng4) {
                                    lq5 lq5Var113 = lq5Var6;
                                    obj = ((ng4) pg4Var2).a;
                                    lq5Var7 = lq5Var113;
                                } else {
                                    if (pg4Var2 instanceof mg4) {
                                        ev2.m();
                                        return null;
                                    }
                                    lq5Var7 = lq5Var6;
                                    obj = z83Var20;
                                }
                                ss5Var7 = ss5Var8;
                                t04Var5 = t04Var4;
                                z83Var18 = z83Var17;
                                r4 = obj;
                                r15 = z83Var20;
                                if (r4 != 0) {
                                    r4.a();
                                    f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                                    z83Var18.n(new p95(r4.c));
                                    return mm7Var;
                                }
                                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                                if (z83Var16 != null) {
                                    z83Var16.n(new p95(lq5Var7.c));
                                    return mm7Var;
                                }
                            }
                        }
                    }
                    return hr1Var;
                }
                if (z83Var14 != null) {
                    z83Var14.n(new p95(lq5Var3.c));
                    return mm7Var;
                }
                return mm7Var;
            case 6:
                lq5Var7 = (lq5) e87Var.c0;
                t04Var5 = (t04) e87Var.b0;
                z83Var16 = e87Var.a0;
                z83Var18 = (z83) e87Var.Z;
                ss5Var7 = (ss5) e87Var.Y;
                gr1Var3 = (gr1) e87Var.X;
                fy9.e(objI2);
                mm7Var = mm7Var2;
                z83Var19 = null;
                r4 = (lq5) objI2;
                r15 = z83Var19;
                if (r4 != 0) {
                    r4.a();
                    f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                    z83Var18.n(new p95(r4.c));
                    return mm7Var;
                }
                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                if (z83Var16 != null) {
                    z83Var16.n(new p95(lq5Var7.c));
                    return mm7Var;
                }
                return mm7Var;
            case 7:
                lq5Var5 = (lq5) e87Var.f0;
                lq5 lq5Var20 = (lq5) e87Var.e0;
                t04Var4 = (t04) e87Var.d0;
                z83Var16 = (z83) e87Var.c0;
                z83 z83Var33 = (z83) e87Var.b0;
                z83Var17 = e87Var.a0;
                ss5 ss5Var21 = (ss5) e87Var.Z;
                gr1 gr1Var10 = (gr1) e87Var.Y;
                k67Var6 = (k67) e87Var.X;
                fy9.e(objI2);
                lq5Var6 = lq5Var20;
                ss5Var8 = ss5Var21;
                og4Var = og4Var;
                mm7Var = mm7Var2;
                z83Var20 = null;
                z83Var12 = z83Var33;
                gr1Var3 = gr1Var10;
                pg4Var2 = (pg4) objI2;
                if (oz3.d(pg4Var2, og4Var)) {
                    z83Var12.n(new p95(lq5Var5.c));
                    e87Var.X = gr1Var3;
                    e87Var.Y = ss5Var8;
                    e87Var.Z = t04Var4;
                    e87Var.a0 = z83Var20;
                    e87Var.b0 = z83Var20;
                    e87Var.c0 = z83Var20;
                    e87Var.d0 = z83Var20;
                    e87Var.e0 = z83Var20;
                    e87Var.f0 = z83Var20;
                    e87Var.h0 = 8;
                    if (c(k67Var6, e87Var) != hr1Var) {
                        t04Var6 = t04Var4;
                        gr1Var5 = gr1Var3;
                        r16 = z83Var20;
                        f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                        return mm7Var;
                    }
                    return hr1Var;
                }
                if (pg4Var2 instanceof ng4) {
                    lq5 lq5Var114 = lq5Var6;
                    obj = ((ng4) pg4Var2).a;
                    lq5Var7 = lq5Var114;
                } else {
                    if (pg4Var2 instanceof mg4) {
                        ev2.m();
                        return null;
                    }
                    lq5Var7 = lq5Var6;
                    obj = z83Var20;
                }
                ss5Var7 = ss5Var8;
                t04Var5 = t04Var4;
                z83Var18 = z83Var17;
                r4 = obj;
                r15 = z83Var20;
                if (r4 != 0) {
                    r4.a();
                    f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 5));
                    z83Var18.n(new p95(r4.c));
                    return mm7Var;
                }
                f(gr1Var3, t04Var5, new b87(ss5Var7, r15, 6));
                if (z83Var16 != null) {
                    z83Var16.n(new p95(lq5Var7.c));
                    return mm7Var;
                }
                return mm7Var;
            case 8:
                t04Var6 = (t04) e87Var.Z;
                ss5Var8 = (ss5) e87Var.Y;
                gr1Var5 = (gr1) e87Var.X;
                fy9.e(objI2);
                mm7Var = mm7Var2;
                r16 = 0;
                f(gr1Var5, t04Var6, new b87(ss5Var8, r16, 7));
                return mm7Var;
            default:
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(k67 k67Var, eq5 eq5Var, sp1 sp1Var) {
        g87 g87Var;
        j26 j26Var;
        if (sp1Var instanceof g87) {
            g87Var = (g87) sp1Var;
            int i = g87Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g87Var.Z = i - Integer.MIN_VALUE;
            } else {
                g87Var = new g87(sp1Var);
            }
        } else {
            g87Var = new g87(sp1Var);
        }
        Object obj = g87Var.Y;
        int i2 = g87Var.Z;
        rp1 rp1Var = null;
        try {
            if (i2 == 0) {
                j26 j26VarJ = kq5.j(obj);
                j26VarJ.U = mg4.a;
                long jC = k67Var.k().c();
                n93 vt1Var = new vt1(eq5Var, j26VarJ, rp1Var, 5);
                g87Var.X = j26VarJ;
                g87Var.Z = 1;
                Object objM = k67Var.m(jC, vt1Var, g87Var);
                Object obj2 = hr1.U;
                if (objM == obj2) {
                    return obj2;
                }
                j26Var = j26VarJ;
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j26Var = g87Var.X;
                fy9.e(obj);
            }
            return j26Var.U;
        } catch (fq5 unused) {
            return og4.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd A[LOOP:1: B:23:0x006e->B:44:0x00cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ad -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object i(defpackage.k67 r17, defpackage.eq5 r18, defpackage.u00 r19) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i87.i(k67, eq5, u00):java.lang.Object");
    }
}
