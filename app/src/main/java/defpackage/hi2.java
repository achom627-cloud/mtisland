package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hi2 {
    public static final float a = 0.125f / 18.0f;

    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[LOOP:0: B:23:0x0065->B:27:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x007d A[EDGE_INSN: B:54:0x007d->B:29:0x007d BREAK  A[LOOP:0: B:23:0x0065->B:27:0x0079], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0058 -> B:22:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object a(defpackage.k67 r12, long r13, defpackage.sp1 r15) {
        /*
            boolean r0 = r15 instanceof defpackage.uh2
            if (r0 == 0) goto L13
            r0 = r15
            uh2 r0 = (defpackage.uh2) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L18
        L13:
            uh2 r0 = new uh2
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.Z
            int r1 = r0.a0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2d
            i26 r12 = r0.Y
            k67 r13 = r0.X
            defpackage.fy9.e(r15)
            r11 = r13
            r13 = r12
            r12 = r11
            goto L5b
        L2d:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r12)
            return r3
        L33:
            defpackage.fy9.e(r15)
            l67 r15 = r12.Z
            dq5 r15 = r15.n0
            boolean r15 = j(r15, r13)
            if (r15 == 0) goto L42
            goto Lc0
        L42:
            i26 r15 = new i26
            r15.<init>()
            r15.U = r13
        L49:
            r0.X = r12
            r0.Y = r15
            r0.a0 = r2
            java.lang.Object r13 = defpackage.k67.e(r12, r0)
            hr1 r14 = defpackage.hr1.U
            if (r13 != r14) goto L58
            return r14
        L58:
            r11 = r15
            r15 = r13
            r13 = r11
        L5b:
            dq5 r15 = (defpackage.dq5) r15
            java.util.List r14 = r15.a
            int r1 = r14.size()
            r4 = 0
            r5 = r4
        L65:
            if (r5 >= r1) goto L7c
            java.lang.Object r6 = r14.get(r5)
            r7 = r6
            lq5 r7 = (defpackage.lq5) r7
            long r7 = r7.a
            long r9 = r13.U
            boolean r7 = defpackage.hg9.c(r7, r9)
            if (r7 == 0) goto L79
            goto L7d
        L79:
            int r5 = r5 + 1
            goto L65
        L7c:
            r6 = r3
        L7d:
            lq5 r6 = (defpackage.lq5) r6
            if (r6 != 0) goto L83
            r6 = r3
            goto Lb7
        L83:
            boolean r14 = defpackage.ag9.e(r6)
            if (r14 == 0) goto Lab
            java.util.List r14 = r15.a
            int r15 = r14.size()
        L8f:
            if (r4 >= r15) goto La0
            java.lang.Object r1 = r14.get(r4)
            r5 = r1
            lq5 r5 = (defpackage.lq5) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L9d
            goto La1
        L9d:
            int r4 = r4 + 1
            goto L8f
        La0:
            r1 = r3
        La1:
            lq5 r1 = (defpackage.lq5) r1
            if (r1 != 0) goto La6
            goto Lb7
        La6:
            long r14 = r1.a
            r13.U = r14
            goto Lc1
        Lab:
            long r14 = defpackage.ag9.i(r6, r2)
            r4 = 0
            boolean r14 = defpackage.p95.c(r14, r4)
            if (r14 != 0) goto Lc1
        Lb7:
            if (r6 == 0) goto Lc0
            boolean r12 = r6.c()
            if (r12 != 0) goto Lc0
            return r6
        Lc0:
            return r3
        Lc1:
            r15 = r13
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.a(k67, long, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cd A[LOOP:0: B:26:0x00b8->B:30:0x00cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6 A[EDGE_INSN: B:68:0x00d6->B:32:0x00d6 BREAK  A[LOOP:0: B:26:0x00b8->B:30:0x00cd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x016a -> B:62:0x0170). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object b(defpackage.k67 r18, long r19, int r21, defpackage.a0 r22, defpackage.u00 r23) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.b(k67, long, int, a0, u00):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb A[LOOP:0: B:26:0x00b6->B:30:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4 A[EDGE_INSN: B:68:0x00d4->B:32:0x00d4 BREAK  A[LOOP:0: B:26:0x00b6->B:30:0x00cb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0168 -> B:62:0x016e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object c(defpackage.k67 r18, long r19, defpackage.nj6 r21, defpackage.u00 r22) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.c(k67, long, nj6, u00):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [j26] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public static final Object d(k67 k67Var, long j, u00 u00Var) {
        xh2 xh2Var;
        Object obj;
        lq5 lq5Var;
        f26 f26Var;
        if (u00Var instanceof xh2) {
            xh2Var = (xh2) u00Var;
            int i = xh2Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xh2Var.b0 = i - Integer.MIN_VALUE;
            } else {
                xh2Var = new xh2(u00Var);
            }
        } else {
            xh2Var = new xh2(u00Var);
        }
        Object obj2 = xh2Var.a0;
        int i2 = xh2Var.b0;
        try {
            if (i2 == 0) {
                fy9.e(obj2);
                if (!j(k67Var.Z.n0, j)) {
                    List list = k67Var.Z.n0.a;
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = list.get(i3);
                        if (hg9.c(((lq5) obj).a, j)) {
                            break;
                        }
                        i3++;
                    }
                    lq5Var = (lq5) obj;
                    if (lq5Var != null) {
                        j26 j26Var = new j26();
                        j26 j26Var2 = new j26();
                        j26Var2.U = lq5Var;
                        long jC = k67Var.k().c();
                        f26 f26Var2 = new f26();
                        n93 yh2Var = new yh2(f26Var2, j26Var2, j26Var, null);
                        xh2Var.X = lq5Var;
                        xh2Var.Y = j26Var;
                        xh2Var.Z = f26Var2;
                        xh2Var.b0 = 1;
                        Object objM = k67Var.m(jC, yh2Var, xh2Var);
                        Object obj3 = hr1.U;
                        if (objM == obj3) {
                            return obj3;
                        }
                        f26Var = f26Var2;
                        j = j26Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f26Var = xh2Var.Z;
            j26 j26Var3 = xh2Var.Y;
            lq5Var = xh2Var.X;
            fy9.e(obj2);
            j = j26Var3;
            if (f26Var.U) {
                lq5 lq5Var2 = (lq5) j.U;
                return lq5Var2 == null ? lq5Var : lq5Var2;
            }
            return null;
        } catch (fq5 unused) {
            lq5 lq5Var3 = (lq5) j.U;
            return lq5Var3 == null ? lq5Var : lq5Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9 A[LOOP:0: B:26:0x00b4->B:30:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2 A[EDGE_INSN: B:68:0x00d2->B:32:0x00d2 BREAK  A[LOOP:0: B:26:0x00b4->B:30:0x00c9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x015d -> B:62:0x0163). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object e(defpackage.k67 r18, long r19, defpackage.aw4 r21, defpackage.u00 r22) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.e(k67, long, aw4, u00):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb A[LOOP:0: B:26:0x00b6->B:30:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4 A[EDGE_INSN: B:68:0x00d4->B:32:0x00d4 BREAK  A[LOOP:0: B:26:0x00b6->B:30:0x00cb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x016b -> B:62:0x0171). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object f(defpackage.k67 r18, long r19, defpackage.fb6 r21, defpackage.u00 r22) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.f(k67, long, fb6, u00):java.lang.Object");
    }

    public static final Object g(pq5 pq5Var, z83 z83Var, x83 x83Var, x83 x83Var2, n93 n93Var, rp1 rp1Var) {
        Object objB = w0a.b(pq5Var, new bi2(z83Var, n93Var, x83Var, x83Var2, (rp1) null, 1), rp1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object h(defpackage.k67 r4, long r5, defpackage.z83 r7, defpackage.u00 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.di2
            if (r0 == 0) goto L13
            r0 = r8
            di2 r0 = (defpackage.di2) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L18
        L13:
            di2 r0 = new di2
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.Z
            int r1 = r0.a0
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            z83 r4 = r0.Y
            k67 r5 = r0.X
            defpackage.fy9.e(r8)
            r7 = r4
            r4 = r5
            goto L44
        L2b:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r4)
            r4 = 0
            return r4
        L32:
            defpackage.fy9.e(r8)
        L35:
            r0.X = r4
            r0.Y = r7
            r0.a0 = r2
            java.lang.Object r8 = a(r4, r5, r0)
            hr1 r5 = defpackage.hr1.U
            if (r8 != r5) goto L44
            return r5
        L44:
            lq5 r8 = (defpackage.lq5) r8
            if (r8 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            boolean r5 = defpackage.ag9.e(r8)
            if (r5 == 0) goto L54
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L54:
            r7.n(r8)
            long r5 = r8.a
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.h(k67, long, z83, u00):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[LOOP:0: B:24:0x0083->B:28:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x009c A[EDGE_INSN: B:72:0x009c->B:30:0x009c BREAK  A[LOOP:0: B:24:0x0083->B:28:0x0097], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0075 -> B:23:0x007a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object i(defpackage.k67 r17, long r18, defpackage.z83 r20, defpackage.u00 r21) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.i(k67, long, z83, u00):java.lang.Object");
    }

    public static final boolean j(dq5 dq5Var, long j) {
        Object obj;
        List list = dq5Var.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (hg9.c(((lq5) obj).a, j)) {
                break;
            }
            i++;
        }
        lq5 lq5Var = (lq5) obj;
        if (lq5Var != null && lq5Var.d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float k(yt7 yt7Var, int i) {
        return i == 2 ? yt7Var.d() * a : yt7Var.d();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0433 -> B:91:0x03e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0471 -> B:163:0x05e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x050a -> B:163:0x05e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x056c -> B:163:0x05e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x05c7 -> B:160:0x05d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:167:0x05fb -> B:164:0x05e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:177:0x0663 -> B:178:0x066c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x024f -> B:31:0x0251). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x02e0 -> B:31:0x0251). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x033a -> B:77:0x03a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x038f -> B:74:0x0396). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18421. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final java.lang.Object l(defpackage.k67 r27, defpackage.lq5 r28, defpackage.gg1 r29, defpackage.g8 r30, defpackage.a0 r31, defpackage.rg4 r32, defpackage.ip1 r33, defpackage.u00 r34) {
        /*
            Method dump skipped, instruction units count: 1842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.l(k67, lq5, gg1, g8, a0, rg4, ip1, u00):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x009a A[LOOP:0: B:24:0x0084->B:28:0x009a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x00a4 A[EDGE_INSN: B:72:0x00a4->B:30:0x00a4 BREAK  A[LOOP:0: B:24:0x0084->B:28:0x009a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:23:0x007b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object m(defpackage.k67 r17, long r18, defpackage.yt0 r20, defpackage.u00 r21) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.m(k67, long, yt0, u00):java.lang.Object");
    }
}
