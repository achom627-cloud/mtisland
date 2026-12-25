package defpackage;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wd6 implements yl6 {
    public static final wd6 U = new wd6();
    public static final z9 V = (z9) z9.y().a();

    @Override // defpackage.yl6
    public final void f(Object obj, OutputStream outputStream) {
        ((z9) obj).e(outputStream);
    }

    @Override // defpackage.yl6
    public final Object g() {
        return V;
    }

    @Override // defpackage.yl6
    public final Object i(InputStream inputStream) {
        try {
            return z9.z(inputStream);
        } catch (yz3 unused) {
            return V;
        }
    }
}
