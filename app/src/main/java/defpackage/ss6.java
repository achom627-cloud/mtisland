package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ss6 extends ku4 implements m64, qk6 {
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public float n0;
    public float o0;
    public long p0;
    public mo6 q0;
    public boolean r0;
    public p00 s0;
    public long t0;
    public long u0;
    public int v0;
    public int w0;
    public x54 x0;
    public wv5 y0;

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new qp5(14, tl5VarE, this));
    }

    @Override // defpackage.qk6
    public final boolean j() {
        return false;
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        if (this.r0) {
            xk6.l(zk6Var, this.q0);
        }
    }

    public final String toString() {
        float f = this.i0;
        float f2 = this.j0;
        float f3 = this.k0;
        float f4 = this.l0;
        float f5 = this.m0;
        float f6 = this.n0;
        float f7 = this.o0;
        String strB = qh7.b(this.p0);
        mo6 mo6Var = this.q0;
        boolean z = this.r0;
        p00 p00Var = this.s0;
        String strJ = ef1.j(this.t0);
        String strJ2 = ef1.j(this.u0);
        String strM = j33.m(this.v0, "CompositingStrategy(value=", ")");
        String strC = d6a.c(this.w0);
        x54 x54Var = this.x0;
        StringBuilder sbP = hi0.p("SimpleGraphicsLayerModifier(scaleX=", f, ", scaleY=", f2, ", alpha = ");
        hi0.v(sbP, f3, ", translationX=", f4, ", translationY=0.0, shadowElevation=");
        hi0.v(sbP, f5, ", rotationX=0.0, rotationY=0.0, rotationZ=", f6, ", cameraDistance=");
        sbP.append(f7);
        sbP.append(", transformOrigin=");
        sbP.append(strB);
        sbP.append(", shape=");
        sbP.append(mo6Var);
        sbP.append(", clip=");
        sbP.append(z);
        sbP.append(", renderEffect=");
        sbP.append(p00Var);
        sbP.append(", ambientShadowColor=");
        sbP.append(strJ);
        sbP.append(", spotShadowColor=");
        hi0.w(sbP, strJ2, ", compositingStrategy=", strM, ", blendMode=");
        sbP.append(strC);
        sbP.append(", colorFilter=nulloutsets=");
        sbP.append(x54Var);
        sbP.append(")");
        return sbP.toString();
    }
}
