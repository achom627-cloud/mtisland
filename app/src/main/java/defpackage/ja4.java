package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ja4 extends p00 {
    public final boolean c;
    public final fa4 d;
    public final n84 e;
    public final ds1 f;
    public final /* synthetic */ ka4 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja4(ka4 ka4Var, boolean z, fa4 fa4Var, n84 n84Var, ds1 ds1Var) {
        super(3);
        this.g = ka4Var;
        this.c = z;
        this.d = fa4Var;
        this.e = n84Var;
        this.f = ds1Var;
    }

    public final qa4 H(int i, long j) {
        int i2;
        long jH;
        fa4 fa4Var = this.d;
        Object objB = fa4Var.b(i);
        Object objD = fa4Var.b.d(i);
        ds1 ds1Var = this.f;
        int[] iArr = (int[]) ds1Var.W;
        int length = iArr.length;
        int i3 = (int) (j >> 32);
        int i4 = length - 1;
        if (i3 <= i4) {
            i4 = i3;
        }
        int i5 = ((int) (j & 4294967295L)) - i3;
        int i6 = length - i4;
        if (i5 > i6) {
            i5 = i6;
        }
        if (i5 == 1) {
            i2 = iArr[i4];
        } else {
            int[] iArr2 = (int[]) ds1Var.V;
            int i7 = (i4 + i5) - 1;
            i2 = (iArr2[i7] + iArr[i7]) - iArr2[i4];
        }
        if (this.c) {
            if (i2 < 0) {
                xv3.a("width must be >= 0");
            }
            jH = jn1.h(i2, i2, 0, Integer.MAX_VALUE);
        } else {
            if (i2 < 0) {
                xv3.a("height must be >= 0");
            }
            jH = jn1.h(0, Integer.MAX_VALUE, i2, i2);
        }
        long j2 = jH;
        List listV = v(this.e, i, j2);
        ka4 ka4Var = this.g;
        return new qa4(i, objB, listV, ka4Var.f, ka4Var.l, i4, i5, ka4Var.j, ka4Var.k, objD, ka4Var.a.t, j2);
    }

    @Override // defpackage.p00
    public final o84 t(int i, int i2, int i3, long j) {
        fa4 fa4Var = this.d;
        Object objB = fa4Var.b(i);
        Object objD = fa4Var.b.d(i);
        List listV = v(this.e, i, j);
        ka4 ka4Var = this.g;
        return new qa4(i, objB, listV, ka4Var.f, ka4Var.l, i2, i3, ka4Var.j, ka4Var.k, objD, ka4Var.a.t, j);
    }
}
