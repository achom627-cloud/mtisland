package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gr implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public gr(u13 u13Var, c82 c82Var, String str) {
        this.U = 7;
        this.V = u13Var;
        this.W = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(zz0 zz0Var, rp1 rp1Var) {
        fr frVar;
        if (rp1Var instanceof fr) {
            frVar = (fr) rp1Var;
            int i = frVar.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                frVar.a0 = i - Integer.MIN_VALUE;
            } else {
                frVar = new fr(this, rp1Var);
            }
        } else {
            frVar = new fr(this, rp1Var);
        }
        Object obj = frVar.Y;
        int i2 = frVar.a0;
        if (i2 == 0) {
            fy9.e(obj);
            frVar.X = zz0Var;
            frVar.a0 = 1;
            Object objB = u99.b(100L, frVar);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zz0Var = frVar.X;
            fy9.e(obj);
        }
        if (zz0Var instanceof xz0) {
            r43.a((r43) this.V);
            bx6 bx6Var = (bx6) this.W;
            if (bx6Var != null) {
                ((sb2) bx6Var).b();
            }
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x027b  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:183:0x0334  */
    /* JADX WARN: Code duplicated, block: B:213:0x03df  */
    /* JADX WARN: Code duplicated, block: B:307:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:382:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        if (r14.b(r12, r0) != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (r12.b(r14, r0) == r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x060e, code lost:
    
        if (r12.b(r13, r14) == r4) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0635, code lost:
    
        if (r12.b(r13, r14) == r4) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d4, code lost:
    
        if (r14.b(r13, r0) == r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e9, code lost:
    
        if (r14.b(r12, r0) == r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f4, code lost:
    
        if (r14.b(r12, r0) == r5) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.content.Context, com.pryshedko.mtisland.service.NotificationService] */
    /* JADX WARN: Type inference failed for: r12v0, types: [gr] */
    /* JADX WARN: Type inference failed for: r12v108 */
    /* JADX WARN: Type inference failed for: r12v109 */
    /* JADX WARN: Type inference failed for: r12v55, types: [gr] */
    /* JADX WARN: Type inference failed for: r12v59 */
    /* JADX WARN: Type inference failed for: r7v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3 */
    @Override // defpackage.u13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r13, defpackage.rp1 r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr.b(java.lang.Object, rp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (defpackage.lj.c(r13, r2, r3, null, null, r6, 12) == r8) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(boolean r12, defpackage.rp1 r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.nd6
            if (r0 == 0) goto L14
            r0 = r13
            nd6 r0 = (defpackage.nd6) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            nd6 r0 = new nd6
            r0.<init>(r11, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.X
            int r0 = r6.Z
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L35
            if (r0 == r2) goto L31
            if (r0 != r1) goto L2a
            defpackage.fy9.e(r13)
            return r13
        L2a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r11)
            r11 = 0
            return r11
        L31:
            defpackage.fy9.e(r13)
            goto L88
        L35:
            defpackage.fy9.e(r13)
            java.lang.Object r13 = r11.V
            lj r13 = (defpackage.lj) r13
            r0 = 0
            hr1 r8 = defpackage.hr1.U
            if (r12 == 0) goto L8b
            r12 = r2
            java.lang.Float r2 = new java.lang.Float
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r3)
            ns1 r4 = defpackage.mn1.a
            java.lang.Object r11 = r11.W
            ey r11 = (defpackage.ey) r11
            r11.getClass()
            long r4 = android.os.SystemClock.uptimeMillis()
            n67 r11 = r11.e
            long r9 = r11.b
            long r4 = r4 - r9
            r9 = 300(0x12c, double:1.48E-321)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 >= 0) goto L64
            float r11 = r11.a
            goto L65
        L64:
            r11 = r0
        L65:
            r4 = -1020657664(0xffffffffc32a0000, float:-170.0)
            float r11 = defpackage.xu9.b(r11, r0, r3)
            float r11 = r11 * r4
            r0 = 1137180672(0x43c80000, float:400.0)
            float r11 = r11 + r0
            int r11 = defpackage.ln4.i(r11)
            r0 = 0
            ns1 r3 = defpackage.mn1.w
            lj7 r3 = defpackage.u2a.f(r11, r0, r3, r1)
            r6.Z = r12
            r4 = 0
            r5 = 0
            r7 = 12
            r1 = r13
            java.lang.Object r11 = defpackage.lj.c(r1, r2, r3, r4, r5, r6, r7)
            if (r11 != r8) goto L88
            goto L98
        L88:
            mm7 r11 = defpackage.mm7.a
            return r11
        L8b:
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r0)
            r6.Z = r1
            java.lang.Object r11 = r13.h(r6, r11)
            if (r11 != r8) goto L99
        L98:
            return r8
        L99:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr.c(boolean, rp1):java.lang.Object");
    }

    public /* synthetic */ gr(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }
}
