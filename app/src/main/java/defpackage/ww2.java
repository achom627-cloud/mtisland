package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ww2 extends InputStream {
    public final InputStream U;
    public int V = 1073741824;

    public ww2(InputStream inputStream) {
        this.U = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.V;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.U.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.U.read();
        if (i == -1) {
            this.V = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.U.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.U.read(bArr);
        if (i == -1) {
            this.V = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.U.read(bArr, i, i2);
        if (i3 == -1) {
            this.V = 0;
        }
        return i3;
    }
}
