package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yg4 implements dc2 {
    public boolean U;
    public long V = 9223372034707292159L;
    public long W = 0;
    public final /* synthetic */ ah4 X;

    public yg4(ah4 ah4Var) {
        this.X = ah4Var;
    }

    public final void a(gl3 gl3Var, float f) {
        ah4 ah4Var = this.X;
        xn xnVar = ah4Var.k0;
        if (xnVar == null) {
            xnVar = new xn();
            ah4Var.k0 = xnVar;
        }
        int iC = bt.C((gl3[]) xnVar.b, gl3Var);
        if (iC >= 0) {
            float[] fArr = (float[]) xnVar.c;
            if (fArr[iC] != f) {
                fArr[iC] = f;
                ((byte[]) xnVar.d)[iC] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) xnVar.d;
                if (bArr[iC] == 2) {
                    bArr[iC] = 0;
                    return;
                }
                return;
            }
        }
        int i = xnVar.a;
        gl3[] gl3VarArr = (gl3[]) xnVar.b;
        if (i == gl3VarArr.length) {
            int i2 = i * 2;
            xnVar.b = (gl3[]) Arrays.copyOf(gl3VarArr, i2);
            xnVar.c = Arrays.copyOf((float[]) xnVar.c, i2);
            xnVar.d = Arrays.copyOf((byte[]) xnVar.d, i2);
        }
        ((gl3[]) xnVar.b)[i] = gl3Var;
        ((byte[]) xnVar.d)[i] = 3;
        ((float[]) xnVar.c)[i] = f;
        xnVar.a++;
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.X.b();
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.X.o();
    }
}
