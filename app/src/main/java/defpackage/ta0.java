package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ta0 implements ix6 {
    public final ByteBuffer U;
    public final int V;

    public ta0(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        this.U = byteBufferSlice;
        this.V = byteBufferSlice.capacity();
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) {
        ByteBuffer byteBuffer = this.U;
        int iPosition = byteBuffer.position();
        int i = this.V;
        if (iPosition == i) {
            return -1L;
        }
        int iPosition2 = (int) (((long) byteBuffer.position()) + j);
        if (iPosition2 <= i) {
            i = iPosition2;
        }
        byteBuffer.limit(i);
        return c90Var.write(byteBuffer);
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return cf7.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
