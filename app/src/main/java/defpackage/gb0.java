package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gb0 extends InputStream {
    public final /* synthetic */ int U = 1;
    public Object V;
    public Object W;

    public gb0(ob0 ob0Var, t04 t04Var) {
        ob0Var.getClass();
        this.V = ob0Var;
        this.W = t04Var == null ? gr2.U : t04Var;
    }

    @Override // java.io.InputStream
    public int available() {
        switch (this.U) {
            case 1:
                h68 h68Var = (h68) this.V;
                if (h68Var != null) {
                    return ((f78) h68Var).b(null);
                }
                ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) this.W;
                if (byteArrayInputStream != null) {
                    return byteArrayInputStream.available();
                }
                return 0;
            default:
                return super.available();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.U) {
            case 0:
                y7a.a((ob0) this.V);
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws Throwable {
        rp1 rp1Var = null;
        switch (this.U) {
            case 0:
                bArr.getClass();
                ob0 ob0Var = (ob0) this.V;
                if (ob0Var.g()) {
                    return -1;
                }
                if (ob0Var.e().J()) {
                    t7a.f((xq1) this.W, new r3(this, rp1Var, 8));
                }
                d90 d90VarE = ob0Var.e();
                d90VarE.getClass();
                int iH = ob0Var.e().h(bArr, i, Math.min((int) d90VarE.W, i2) + i);
                if (iH >= 0) {
                    return iH;
                }
                return ob0Var.g() ? -1 : 0;
            default:
                h68 h68Var = (h68) this.V;
                if (h68Var != null) {
                    int iB = ((f78) h68Var).b(null);
                    if (iB == 0) {
                        this.V = null;
                        this.W = null;
                        return -1;
                    }
                    if (i2 >= iB) {
                        vp vpVar = new vp(bArr, i, iB);
                        ((f78) ((h68) this.V)).g(vpVar);
                        vpVar.q();
                        this.V = null;
                        this.W = null;
                        return iB;
                    }
                    this.W = new ByteArrayInputStream(((h68) this.V).a());
                    this.V = null;
                }
                ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) this.W;
                if (byteArrayInputStream != null) {
                    return byteArrayInputStream.read(bArr, i, i2);
                }
                return -1;
        }
    }

    public /* synthetic */ gb0() {
    }

    @Override // java.io.InputStream
    public final int read() throws Throwable {
        rp1 rp1Var = null;
        switch (this.U) {
            case 0:
                ob0 ob0Var = (ob0) this.V;
                if (ob0Var.g()) {
                    return -1;
                }
                if (ob0Var.e().J()) {
                    t7a.f((xq1) this.W, new r3(this, rp1Var, 8));
                }
                if (ob0Var.g()) {
                    return -1;
                }
                return ob0Var.e().readByte() & 255;
            default:
                h68 h68Var = (h68) this.V;
                if (h68Var != null) {
                    this.W = new ByteArrayInputStream(h68Var.a());
                    this.V = null;
                }
                ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) this.W;
                if (byteArrayInputStream != null) {
                    return byteArrayInputStream.read();
                }
                return -1;
        }
    }
}
