package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d52 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ nv2 b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ boolean e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d52(List list, boolean z, nv2 nv2Var, boolean z2, boolean z3, boolean z4, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = list;
        this.a0 = z;
        this.b0 = nv2Var;
        this.c0 = z2;
        this.d0 = z3;
        this.e0 = z4;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((d52) v((rp1) obj2, (x9) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        d52 d52Var = new d52(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
        d52Var.Y = obj;
        return d52Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        x9 x9Var = (x9) this.Y;
        fy9.e(obj);
        w9 w9Var = (w9) x9Var.r();
        vy3 vy3VarU = x9Var.u();
        vy3VarU.getClass();
        int i = 0;
        for (Object obj2 : vy3VarU) {
            int i2 = i + 1;
            if (i < 0) {
                qz8.q();
                throw null;
            }
            a85 a85Var = (a85) obj2;
            if (this.Z.contains(e58.g(a85Var.z0()))) {
                z75 z75Var = (z75) a85Var.r();
                boolean z = this.a0;
                nv2 nv2Var = this.b0;
                if (z) {
                    long j = nv2Var.g;
                    z75Var.c();
                    a85.A((a85) z75Var.V, j);
                    boolean z2 = nv2Var.k;
                    z75Var.c();
                    a85.E((a85) z75Var.V, z2);
                    long j2 = nv2Var.h;
                    z75Var.c();
                    a85.C((a85) z75Var.V, j2);
                    boolean z3 = nv2Var.l;
                    z75Var.c();
                    a85.G((a85) z75Var.V, z3);
                    long j3 = nv2Var.i;
                    z75Var.c();
                    a85.B((a85) z75Var.V, j3);
                    boolean z4 = nv2Var.m;
                    z75Var.c();
                    a85.F((a85) z75Var.V, z4);
                    long j4 = nv2Var.j;
                    z75Var.c();
                    a85.D((a85) z75Var.V, j4);
                    boolean z5 = nv2Var.n;
                    z75Var.c();
                    a85.H((a85) z75Var.V, z5);
                }
                if (this.c0) {
                    int iOrdinal = nv2Var.s.ordinal();
                    z75Var.c();
                    a85.Q(iOrdinal, (a85) z75Var.V);
                    int iOrdinal2 = nv2Var.t.ordinal();
                    z75Var.c();
                    a85.T(iOrdinal2, (a85) z75Var.V);
                    hr3 hr3VarS = e58.s(nv2Var.c);
                    z75Var.c();
                    a85.M((a85) z75Var.V, hr3VarS);
                    hr3 hr3VarS2 = e58.s(nv2Var.d);
                    z75Var.c();
                    a85.N((a85) z75Var.V, hr3VarS2);
                }
                if (this.d0) {
                    rq3 rq3VarR = e58.r(nv2Var.e);
                    z75Var.c();
                    a85.K((a85) z75Var.V, rq3VarR);
                    rq3 rq3VarR2 = e58.r(nv2Var.f);
                    z75Var.c();
                    a85.L((a85) z75Var.V, rq3VarR2);
                }
                if (this.e0) {
                    yr0 yr0VarN = e58.n(nv2Var.u);
                    z75Var.c();
                    a85.u((a85) z75Var.V, yr0VarN);
                    vr0 vr0VarM = e58.m(nv2Var.v);
                    z75Var.c();
                    a85.z((a85) z75Var.V, vr0VarM);
                    long j5 = nv2Var.w;
                    z75Var.c();
                    a85.v((a85) z75Var.V, j5);
                    boolean z6 = !nv2Var.y;
                    z75Var.c();
                    a85.x((a85) z75Var.V, z6);
                    long j6 = nv2Var.x;
                    z75Var.c();
                    a85.w((a85) z75Var.V, j6);
                    boolean z7 = !nv2Var.z;
                    z75Var.c();
                    a85.y((a85) z75Var.V, z7);
                }
                w9Var.g(i, (a85) z75Var.a());
            }
            i = i2;
        }
        return w9Var.a();
    }
}
