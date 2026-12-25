package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ui6 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ boolean[] a0;
    public final /* synthetic */ uj6 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ v94 e0;
    public final /* synthetic */ int f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui6(long j, boolean[] zArr, uj6 uj6Var, int i, int i2, v94 v94Var, int i3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = j;
        this.a0 = zArr;
        this.b0 = uj6Var;
        this.c0 = i;
        this.d0 = i2;
        this.e0 = v94Var;
        this.f0 = i3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ui6) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ui6(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        if (r0.f(r12, r7, r11) == r8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008b, code lost:
    
        if (r0.l(r12, r7, r11) == r8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008d, code lost:
    
        return r8;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            r11 = this;
            int r0 = r11.Y
            mm7 r1 = defpackage.mm7.a
            r2 = 2
            boolean[] r3 = r11.a0
            r4 = 1
            r5 = 0
            r6 = 0
            if (r0 == 0) goto L1c
            if (r0 == r4) goto L17
            if (r0 != r2) goto L11
            goto L17
        L11:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r11)
            return r5
        L17:
            defpackage.fy9.e(r12)
            goto L8e
        L1c:
            defpackage.fy9.e(r12)
            long r7 = android.os.SystemClock.uptimeMillis()
            long r9 = r11.Z
            long r7 = r7 - r9
            r9 = 600(0x258, double:2.964E-321)
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 >= 0) goto L2e
            r3[r6] = r6
        L2e:
            uj6 r12 = r11.b0
            uj6 r0 = defpackage.uj6.V
            if (r12 != r0) goto L90
            int r12 = r11.c0
            if (r12 < 0) goto L90
            int r0 = r11.d0
            if (r12 >= r0) goto L90
            v94 r0 = r11.e0
            o94 r7 = r0.j()
            java.util.List r8 = r7.l
            java.util.Iterator r8 = r8.iterator()
        L48:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L5a
            java.lang.Object r9 = r8.next()
            r10 = r9
            p94 r10 = (defpackage.p94) r10
            int r10 = r10.a
            if (r10 != r12) goto L48
            r5 = r9
        L5a:
            p94 r5 = (defpackage.p94) r5
            if (r5 == 0) goto L6c
            int r8 = r5.o
            int r9 = r7.m
            if (r8 < r9) goto L6c
            int r5 = r5.p
            int r8 = r8 + r5
            int r5 = r7.n
            if (r8 > r5) goto L6c
            goto L8e
        L6c:
            ha2 r5 = r0.j
            boolean r5 = r5.b()
            if (r5 != 0) goto L8e
            boolean r5 = r3[r6]
            int r7 = r11.f0
            hr1 r8 = defpackage.hr1.U
            if (r5 == 0) goto L85
            r11.Y = r4
            java.lang.Object r11 = r0.f(r12, r7, r11)
            if (r11 != r8) goto L8e
            goto L8d
        L85:
            r11.Y = r2
            java.lang.Object r11 = r0.l(r12, r7, r11)
            if (r11 != r8) goto L8e
        L8d:
            return r8
        L8e:
            r3[r6] = r4
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui6.x(java.lang.Object):java.lang.Object");
    }
}
