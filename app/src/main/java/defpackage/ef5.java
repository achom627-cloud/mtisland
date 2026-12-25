package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ef5 implements y15 {
    public final /* synthetic */ float U;
    public final /* synthetic */ v94 V;
    public final /* synthetic */ fi5 W;
    public final /* synthetic */ oy4 X;

    public ef5(float f, v94 v94Var, fi5 fi5Var, oy4 oy4Var) {
        this.U = f;
        this.V = v94Var;
        this.W = fi5Var;
        this.X = oy4Var;
    }

    @Override // defpackage.y15
    public final long u0(int i, long j) {
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        oy4 oy4Var = this.X;
        float f = this.U;
        fi5 fi5Var = this.W;
        if (fIntBitsToFloat < 0.0f) {
            fi5Var.k(0.0f);
            if (Math.abs(Float.intBitsToFloat(i2)) > f) {
                oy4Var.setValue(Boolean.TRUE);
            }
        }
        v94 v94Var = this.V;
        if (v94Var.h() != 0 || v94Var.i() != 0 || Float.intBitsToFloat(i2) <= 0.0f) {
            return 0L;
        }
        fi5Var.k(Float.intBitsToFloat(i2) + fi5Var.i());
        if (fi5Var.i() <= f) {
            return 0L;
        }
        oy4Var.setValue(Boolean.FALSE);
        fi5Var.k(0.0f);
        return 0L;
    }
}
