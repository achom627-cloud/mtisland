package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uw2 extends qw2 {
    public uw2(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.U.mark(Integer.MAX_VALUE);
        } else {
            ev2.o("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void h(long j) throws IOException {
        int i = this.V;
        if (i > j) {
            this.V = 0;
            this.U.reset();
        } else {
            j -= (long) i;
        }
        g((int) j);
    }

    public uw2(byte[] bArr) {
        super(bArr);
        this.U.mark(Integer.MAX_VALUE);
    }
}
