package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nk3 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ lj e0;
    public Object f0;
    public final /* synthetic */ Object g0;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk3(h15 h15Var, int i, fi5 fi5Var, q05 q05Var, oy4 oy4Var, n67 n67Var, lj ljVar, lj ljVar2, lj ljVar3, rp1 rp1Var) {
        super(2, rp1Var);
        this.f0 = h15Var;
        this.b0 = i;
        this.g0 = fi5Var;
        this.h0 = q05Var;
        this.i0 = oy4Var;
        this.j0 = n67Var;
        this.c0 = ljVar;
        this.d0 = ljVar2;
        this.e0 = ljVar3;
    }

    public static final void z(f26 f26Var, gr1 gr1Var, lj ljVar, boolean z) {
        if (z == f26Var.U) {
            return;
        }
        f26Var.U = z;
        t7a.e(gr1Var, null, null, new ot2(ljVar, z, (rp1) null, 3), 3);
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((nk3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                nk3 nk3Var = new nk3(this.b0, (List) this.g0, this.c0, this.d0, this.e0, (float[]) this.i0, (lj) this.h0, (float[]) this.j0, rp1Var);
                nk3Var.a0 = obj;
                return nk3Var;
            default:
                nk3 nk3Var2 = new nk3((h15) this.f0, this.b0, (fi5) this.g0, (q05) this.h0, (oy4) this.i0, (n67) this.j0, this.c0, this.d0, this.e0, rp1Var);
                nk3Var2.a0 = obj;
                return nk3Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01a5  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01c4, code lost:
    
        if (r0 == r9) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0205, code lost:
    
        if (r0 == r9) goto L67;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk3.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk3(int i, List list, lj ljVar, lj ljVar2, lj ljVar3, float[] fArr, lj ljVar4, float[] fArr2, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = i;
        this.g0 = list;
        this.c0 = ljVar;
        this.d0 = ljVar2;
        this.e0 = ljVar3;
        this.i0 = fArr;
        this.h0 = ljVar4;
        this.j0 = fArr2;
    }
}
