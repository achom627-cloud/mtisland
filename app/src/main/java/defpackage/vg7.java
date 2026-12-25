package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vg7 implements or5 {
    public final int U;
    public final long V;

    public vg7(int i, long j) {
        this.U = i;
        this.V = j;
    }

    @Override // defpackage.or5
    public final long b(px3 px3Var, long j, d64 d64Var, long j2) {
        int i = px3Var.a;
        int i2 = (int) (j2 >> 32);
        int i3 = (((px3Var.c - i) - i2) / 2) + i;
        long j3 = this.V;
        int iC = xu9.c(i3, 0, Math.max(0, ((int) (j3 >> 32)) - i2));
        int i4 = (int) (j2 & 4294967295L);
        int i5 = px3Var.b - i4;
        int i6 = this.U;
        int i7 = i5 - i6;
        if (i7 < 0) {
            i7 = px3Var.d + i6;
        }
        return (((long) iC) << 32) | (((long) xu9.c(i7, 0, Math.max(0, ((int) (j3 & 4294967295L)) - i4))) & 4294967295L);
    }
}
