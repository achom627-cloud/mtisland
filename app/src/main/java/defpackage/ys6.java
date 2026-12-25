package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ys6 {
    public final ez4 a = new ez4();
    public final i36 b = new i36(9);
    public final tw0 c = new tw0(9, new ai(2, 5, null));

    public ys6(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.V).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ys6] */
    /* JADX WARN: Type inference failed for: r6v1, types: [cz4] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [cz4] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.z83 r7, defpackage.sp1 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.ws6
            if (r0 == 0) goto L13
            r0 = r8
            ws6 r0 = (defpackage.ws6) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            ws6 r0 = new ws6
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.Z
            int r1 = r0.b0
            r2 = 2
            r3 = 1
            r4 = 0
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.X
            cz4 r6 = (defpackage.cz4) r6
            defpackage.fy9.e(r8)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r4
        L37:
            ez4 r6 = r0.Y
            java.lang.Object r7 = r0.X
            z83 r7 = (defpackage.z83) r7
            defpackage.fy9.e(r8)
            goto L53
        L41:
            defpackage.fy9.e(r8)
            r0.X = r7
            ez4 r6 = r6.a
            r0.Y = r6
            r0.b0 = r3
            java.lang.Object r8 = r6.h(r0)
            if (r8 != r5) goto L53
            goto L5f
        L53:
            r0.X = r6     // Catch: java.lang.Throwable -> L2f
            r0.Y = r4     // Catch: java.lang.Throwable -> L2f
            r0.b0 = r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.n(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r5) goto L60
        L5f:
            return r5
        L60:
            r6.g(r4)
            return r8
        L64:
            r6.g(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys6.b(z83, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(n93 n93Var, sp1 sp1Var) throws Throwable {
        xs6 xs6Var;
        ez4 ez4Var;
        boolean z;
        Throwable th;
        if (sp1Var instanceof xs6) {
            xs6Var = (xs6) sp1Var;
            int i = xs6Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xs6Var.b0 = i - Integer.MIN_VALUE;
            } else {
                xs6Var = new xs6(this, sp1Var);
            }
        } else {
            xs6Var = new xs6(this, sp1Var);
        }
        Object obj = xs6Var.Z;
        int i2 = xs6Var.b0;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = xs6Var.Y;
            ez4Var = xs6Var.X;
            try {
                fy9.e(obj);
                if (z) {
                    ez4Var.g(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    ez4Var.g(null);
                }
                throw th;
            }
        }
        fy9.e(obj);
        ez4 ez4Var2 = this.a;
        boolean zF = ez4Var2.f();
        try {
            Object objValueOf = Boolean.valueOf(zF);
            xs6Var.X = ez4Var2;
            xs6Var.Y = zF;
            xs6Var.b0 = 1;
            Object objK = n93Var.k(objValueOf, xs6Var);
            Object obj2 = hr1.U;
            if (objK == obj2) {
                return obj2;
            }
            ez4Var = ez4Var2;
            z = zF;
            obj = objK;
            if (z) {
                ez4Var.g(null);
            }
            return obj;
        } catch (Throwable th3) {
            ez4Var = ez4Var2;
            z = zF;
            th = th3;
            if (z) {
                ez4Var.g(null);
            }
            throw th;
        }
    }
}
