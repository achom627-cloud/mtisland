package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ax3 implements bx3 {
    public final long a;
    public final int b;

    public ax3(int i, long j) {
        this.a = j;
        this.b = i;
    }

    @Override // defpackage.bx3
    public final yw3 toInstant() {
        yw3 yw3Var = yw3.W;
        yw3 yw3Var2 = yw3.W;
        long j = yw3Var2.U;
        long j2 = this.a;
        if (j2 >= j) {
            yw3 yw3Var3 = yw3.X;
            if (j2 <= yw3Var3.U) {
                long j3 = this.b;
                long j4 = j3 / 1000000000;
                if ((j3 ^ 1000000000) < 0 && j4 * 1000000000 != j3) {
                    j4--;
                }
                long j5 = j2 + j4;
                if ((j2 ^ j5) < 0 && (j4 ^ j2) >= 0) {
                    return j2 > 0 ? yw3Var3 : yw3Var2;
                }
                if (j5 >= -31557014167219200L) {
                    if (j5 <= 31556889864403199L) {
                        long j6 = j3 % 1000000000;
                        return new yw3((int) (j6 + ((((j6 ^ 1000000000) & ((-j6) | j6)) >> 63) & 1000000000)), j5);
                    }
                }
            }
        }
        throw new kr3("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')');
    }
}
