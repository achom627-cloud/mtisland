package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ia0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ lj Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ ja0 c0;
    public final /* synthetic */ qy3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia0(lj ljVar, float f, boolean z, ja0 ja0Var, qy3 qy3Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ljVar;
        this.a0 = f;
        this.b0 = z;
        this.c0 = ja0Var;
        this.d0 = qy3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ia0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ia0(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r9.h(r8, r0) == r5) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        if (defpackage.aq2.a(r9, r4, r1, r8.d0, r8) == r5) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        return r5;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.Y
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L16
            if (r0 == r3) goto L12
            if (r0 != r2) goto Lc
            goto L12
        Lc:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r8)
            return r1
        L12:
            defpackage.fy9.e(r9)
            goto L7e
        L16:
            defpackage.fy9.e(r9)
            lj r9 = r8.Z
            ji5 r0 = r9.e
            java.lang.Object r0 = r0.getValue()
            ch2 r0 = (defpackage.ch2) r0
            float r0 = r0.U
            float r4 = r8.a0
            boolean r0 = defpackage.ch2.b(r0, r4)
            if (r0 != 0) goto L7e
            boolean r0 = r8.b0
            hr1 r5 = defpackage.hr1.U
            if (r0 != 0) goto L41
            ch2 r0 = new ch2
            r0.<init>(r4)
            r8.Y = r3
            java.lang.Object r8 = r9.h(r8, r0)
            if (r8 != r5) goto L7e
            goto L7d
        L41:
            ji5 r0 = r9.e
            java.lang.Object r0 = r0.getValue()
            ch2 r0 = (defpackage.ch2) r0
            float r0 = r0.U
            r3 = 0
            boolean r6 = defpackage.ch2.b(r0, r3)
            if (r6 == 0) goto L5a
            us5 r1 = new us5
            r6 = 0
            r1.<init>(r6)
            goto L73
        L5a:
            r6 = 1065353216(0x3f800000, float:1.0)
            boolean r6 = defpackage.ch2.b(r0, r6)
            if (r6 == 0) goto L68
            ol3 r1 = new ol3
            r1.<init>()
            goto L73
        L68:
            boolean r0 = defpackage.ch2.b(r0, r3)
            if (r0 == 0) goto L73
            c43 r1 = new c43
            r1.<init>()
        L73:
            r8.Y = r2
            qy3 r0 = r8.d0
            java.lang.Object r8 = defpackage.aq2.a(r9, r4, r1, r0, r8)
            if (r8 != r5) goto L7e
        L7d:
            return r5
        L7e:
            mm7 r8 = defpackage.mm7.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia0.x(java.lang.Object):java.lang.Object");
    }
}
