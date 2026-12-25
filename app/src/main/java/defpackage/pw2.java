package defpackage;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pw2 extends MediaDataSource {
    public long U;
    public final /* synthetic */ uw2 V;

    public pw2(uw2 uw2Var) {
        this.V = uw2Var;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        uw2 uw2Var = this.V;
        DataInputStream dataInputStream = uw2Var.U;
        if (i2 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.U;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                        uw2Var.h(j);
                        this.U = j;
                    }
                }
                if (i2 > dataInputStream.available()) {
                    i2 = dataInputStream.available();
                }
                int i3 = uw2Var.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.U += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.U = -1L;
            return -1;
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
