package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ad1 extends e67 implements n93 {
    public long Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ fi5 b0;
    public final /* synthetic */ long c0;
    public final /* synthetic */ boolean d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad1(boolean z, fi5 fi5Var, long j, boolean z2, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = z;
        this.b0 = fi5Var;
        this.c0 = j;
        this.d0 = z2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ad1) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ad1(this.a0, this.b0, this.c0, this.d0, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e A[PHI: r7
      0x004e: PHI (r7v1 long) = (r7v2 long), (r7v4 long) binds: [B:18:0x004b, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (defpackage.op8.d(r12, r11) == r6) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005c -> B:23:0x005f). Please report as a decompilation issue!!! */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            r11 = this;
            int r0 = r11.Z
            long r1 = r11.c0
            r3 = 2
            r4 = 1
            fi5 r5 = r11.b0
            hr1 r6 = defpackage.hr1.U
            if (r0 == 0) goto L23
            if (r0 == r4) goto L1d
            if (r0 != r3) goto L16
            long r7 = r11.Y
            defpackage.fy9.e(r12)
            goto L5f
        L16:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r11)
            r11 = 0
            return r11
        L1d:
            long r7 = r11.Y
            defpackage.fy9.e(r12)
            goto L4e
        L23:
            defpackage.fy9.e(r12)
            boolean r12 = r11.a0
            mm7 r0 = defpackage.mm7.a
            if (r12 != 0) goto L31
            r11 = 0
            r5.k(r11)
            return r0
        L31:
            long r7 = android.os.SystemClock.elapsedRealtime()
            float r12 = defpackage.ro8.d(r1)
            r5.k(r12)
            boolean r12 = r11.d0
            if (r12 != 0) goto L41
            return r0
        L41:
            r11.Y = r7
            r11.Z = r4
            r9 = 200(0xc8, double:9.9E-322)
            java.lang.Object r12 = defpackage.u99.b(r9, r11)
            if (r12 != r6) goto L4e
            goto L5e
        L4e:
            ib4 r12 = new ib4
            r0 = 5
            r12.<init>(r0)
            r11.Y = r7
            r11.Z = r3
            java.lang.Object r12 = defpackage.op8.d(r12, r11)
            if (r12 != r6) goto L5f
        L5e:
            return r6
        L5f:
            long r9 = android.os.SystemClock.elapsedRealtime()
            long r9 = r9 - r7
            long r9 = r9 + r1
            float r12 = defpackage.ro8.d(r9)
            r5.k(r12)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad1.x(java.lang.Object):java.lang.Object");
    }
}
