package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ox6 implements AutoCloseable {
    public final s90 U;

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.U.close();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ox6) {
            return this.U.equals(((ox6) obj).U);
        }
        return false;
    }

    public final int hashCode() {
        return this.U.hashCode();
    }

    public final String toString() {
        return "SourceResponseBody(source=" + this.U + ")";
    }
}
