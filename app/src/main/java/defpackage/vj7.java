package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vj7 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final gh5 b;
    public volatile int c = 0;

    public vj7(gh5 gh5Var, int i) {
        this.b = gh5Var;
        this.a = i;
    }

    public final int a(int i) {
        hr4 hr4VarB = b();
        int iA = hr4VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) hr4VarB.X;
        int i2 = iA + hr4VarB.U;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final hr4 b() {
        ThreadLocal threadLocal = d;
        hr4 hr4Var = (hr4) threadLocal.get();
        if (hr4Var == null) {
            hr4Var = new hr4();
            threadLocal.set(hr4Var);
        }
        ir4 ir4Var = (ir4) this.b.V;
        int iA = ir4Var.a(6);
        if (iA != 0) {
            int i = iA + ir4Var.U;
            int i2 = (this.a * 4) + ((ByteBuffer) ir4Var.X).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) ir4Var.X).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) ir4Var.X;
            hr4Var.X = byteBuffer;
            if (byteBuffer != null) {
                hr4Var.U = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                hr4Var.V = i4;
                hr4Var.W = ((ByteBuffer) hr4Var.X).getShort(i4);
                return hr4Var;
            }
            hr4Var.U = 0;
            hr4Var.V = 0;
            hr4Var.W = 0;
        }
        return hr4Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        hr4 hr4VarB = b();
        int iA = hr4VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) hr4VarB.X).getInt(iA + hr4VarB.U) : 0));
        sb.append(", codepoints:");
        hr4 hr4VarB2 = b();
        int iA2 = hr4VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + hr4VarB2.U;
            i = ((ByteBuffer) hr4VarB2.X).getInt(((ByteBuffer) hr4VarB2.X).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
