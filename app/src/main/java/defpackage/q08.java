package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q08 extends rz5 implements Serializable {
    public int W;
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public int b0;

    public q08(int i, int i2) {
        int i3 = ~i;
        this.W = i;
        this.X = i2;
        this.Y = 0;
        this.Z = 0;
        this.a0 = i3;
        this.b0 = (i << 10) ^ (i2 >>> 4);
        if ((i | i2 | i3) == 0) {
            ev2.o("Initial state must have at least one non-zero element.");
            throw null;
        }
        for (int i4 = 0; i4 < 64; i4++) {
            d();
        }
    }

    @Override // defpackage.rz5
    public final int a(int i) {
        return (d() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.rz5
    public final int d() {
        int i = this.W;
        int i2 = i ^ (i >>> 2);
        this.W = this.X;
        this.X = this.Y;
        this.Y = this.Z;
        int i3 = this.a0;
        this.Z = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.a0 = i4;
        int i5 = this.b0 + 362437;
        this.b0 = i5;
        return i4 + i5;
    }
}
