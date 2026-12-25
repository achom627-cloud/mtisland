package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nw3 implements vz5 {
    public final InputStream U;

    public nw3(InputStream inputStream) {
        inputStream.getClass();
        this.U = inputStream;
    }

    @Override // defpackage.vz5
    public final long L(d90 d90Var, long j) {
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            ev2.g(kq5.m(j, "byteCount (", ") < 0"));
            return 0L;
        }
        mg6 mg6VarE = d90Var.E(1);
        byte[] bArr = mg6VarE.a;
        int i = mg6VarE.c;
        long j2 = this.U.read(bArr, i, (int) Math.min(j, bArr.length - i));
        int i2 = j2 == -1 ? 0 : (int) j2;
        if (i2 == 1) {
            mg6VarE.c += i2;
            d90Var.W += (long) i2;
            return j2;
        }
        if (i2 < 0 || i2 > mg6VarE.a()) {
            StringBuilder sbO = hi0.o(i2, "Invalid number of bytes written: ", ". Should be in 0..");
            sbO.append(mg6VarE.a());
            throw new IllegalStateException(sbO.toString().toString());
        }
        if (i2 != 0) {
            mg6VarE.c += i2;
            d90Var.W += (long) i2;
            return j2;
        }
        if (mg6VarE.b() == 0) {
            d90Var.v();
        }
        return j2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.U.close();
    }

    public final String toString() {
        return "RawSource(" + this.U + ')';
    }
}
