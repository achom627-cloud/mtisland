package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b25 {
    public f25 a;
    public f25 b;
    public x83 c = new nz2(25, this);
    public gr1 d;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r8, long r10, defpackage.sp1 r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof defpackage.z15
            if (r0 == 0) goto L14
            r0 = r12
            z15 r0 = (defpackage.z15) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Z = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            z15 r0 = new z15
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.X
            int r1 = r12.Z
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.fy9.e(r0)
            goto L6e
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            return r2
        L31:
            defpackage.fy9.e(r0)
            goto L55
        L35:
            defpackage.fy9.e(r0)
            f25 r0 = r7.a
            if (r0 == 0) goto L41
            f25 r0 = r0.Y0()
            goto L42
        L41:
            r0 = r2
        L42:
            r5 = 0
            hr1 r1 = defpackage.hr1.U
            if (r0 != 0) goto L5a
            f25 r7 = r7.b
            if (r7 == 0) goto L72
            r12.Z = r4
            java.lang.Object r0 = r7.l0(r8, r10, r12)
            if (r0 != r1) goto L55
            goto L6d
        L55:
            ns7 r0 = (defpackage.ns7) r0
            long r5 = r0.a
            goto L72
        L5a:
            f25 r7 = r7.a
            if (r7 == 0) goto L62
            f25 r2 = r7.Y0()
        L62:
            r7 = r2
            if (r7 == 0) goto L72
            r12.Z = r3
            java.lang.Object r0 = r7.l0(r8, r10, r12)
            if (r0 != r1) goto L6e
        L6d:
            return r1
        L6e:
            ns7 r0 = (defpackage.ns7) r0
            long r5 = r0.a
        L72:
            ns7 r7 = new ns7
            r7.<init>(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b25.a(long, long, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, sp1 sp1Var) {
        a25 a25Var;
        long j2;
        if (sp1Var instanceof a25) {
            a25Var = (a25) sp1Var;
            int i = a25Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a25Var.Z = i - Integer.MIN_VALUE;
            } else {
                a25Var = new a25(this, sp1Var);
            }
        } else {
            a25Var = new a25(this, sp1Var);
        }
        Object objJ0 = a25Var.X;
        int i2 = a25Var.Z;
        if (i2 == 0) {
            fy9.e(objJ0);
            f25 f25Var = this.a;
            f25 f25VarY0 = f25Var != null ? f25Var.Y0() : null;
            if (f25VarY0 != null) {
                a25Var.Z = 1;
                objJ0 = f25VarY0.j0(j, a25Var);
                hr1 hr1Var = hr1.U;
                if (objJ0 == hr1Var) {
                    return hr1Var;
                }
            } else {
                j2 = 0;
            }
            return new ns7(j2);
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(objJ0);
        j2 = ((ns7) objJ0).a;
        return new ns7(j2);
    }

    public final gr1 c() {
        gr1 gr1Var = (gr1) this.c.c();
        if (gr1Var != null) {
            return gr1Var;
        }
        ev2.r("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }
}
