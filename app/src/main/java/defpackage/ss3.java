package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ss3 extends w63 {
    public final ts3[] X;
    public final int Y;
    public final int Z;

    public ss3(us3 us3Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2) {
        super(us3Var);
        this.X = new ts3[]{new rs3(i, byteBuffer), new rs3(byteBuffer2, i), new rs3(byteBuffer3, i)};
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.w63, defpackage.us3
    public final int b() {
        return this.Z;
    }

    @Override // defpackage.w63, defpackage.us3
    public final int c() {
        return this.Y;
    }

    @Override // defpackage.w63, defpackage.us3
    public final ts3[] p() {
        return this.X;
    }
}
