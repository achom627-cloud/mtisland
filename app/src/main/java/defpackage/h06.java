package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h06 extends OutputStream {
    public final /* synthetic */ int U = 0;
    public final Object V;

    public h06(FileOutputStream fileOutputStream) {
        this.V = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.U) {
            case 0:
                ((i06) this.V).close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                i06 i06Var = (i06) obj;
                if (!i06Var.W) {
                    i06Var.flush();
                }
                break;
            default:
                ((FileOutputStream) obj).flush();
                break;
        }
    }

    public String toString() {
        switch (this.U) {
            case 0:
                return ((i06) this.V) + ".outputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.U;
        Object obj = this.V;
        bArr.getClass();
        switch (i3) {
            case 0:
                i06 i06Var = (i06) obj;
                if (!i06Var.W) {
                    i06Var.V.write(bArr, i, i2);
                    i06Var.g();
                } else {
                    e83.i("closed");
                }
                break;
            default:
                ((FileOutputStream) obj).write(bArr, i, i2);
                break;
        }
    }

    public h06(i06 i06Var) {
        this.V = i06Var;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.U) {
            case 1:
                bArr.getClass();
                ((FileOutputStream) this.V).write(bArr);
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        int i2 = this.U;
        Object obj = this.V;
        switch (i2) {
            case 0:
                i06 i06Var = (i06) obj;
                if (!i06Var.W) {
                    i06Var.V.b0((byte) i);
                    i06Var.g();
                } else {
                    e83.i("closed");
                }
                break;
            default:
                ((FileOutputStream) obj).write(i);
                break;
        }
    }

    private final void g() {
    }
}
