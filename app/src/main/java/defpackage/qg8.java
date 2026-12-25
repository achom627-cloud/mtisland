package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qg8 extends InputStream {
    public final Parcelable U;
    public ByteArrayInputStream V;

    public qg8(Parcelable.Creator creator, Parcelable parcelable) {
        this.U = parcelable;
    }

    @Override // java.io.InputStream
    public final int available() {
        return g().available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ByteArrayInputStream byteArrayInputStream = this.V;
        if (byteArrayInputStream != null) {
            byteArrayInputStream.close();
        }
    }

    public final InputStream g() {
        if (this.V == null) {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeParcelable(this.U, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            this.V = new ByteArrayInputStream(bArrMarshall);
        }
        return this.V;
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        ByteArrayInputStream byteArrayInputStream = this.V;
        if (byteArrayInputStream != null) {
            byteArrayInputStream.mark(i);
        }
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        return g().read();
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        ByteArrayInputStream byteArrayInputStream = this.V;
        if (byteArrayInputStream != null) {
            byteArrayInputStream.reset();
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        if (j <= 0) {
            return 0L;
        }
        return g().skip(j);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.U);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 26);
        sb.append("ParcelableInputStream[V: ");
        sb.append(strValueOf);
        sb.append(']');
        return sb.toString();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        return g().read(bArr, i, i2);
    }
}
