package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ld3 implements yl6 {
    public static final ld3 U = new ld3();
    public static final v9 V;

    static {
        u9 u9VarX = v9.x();
        List listL = qz8.l(e58.o(new xc3(true, j21.V, 20, null, null, null, null, 67108856)), e58.o(new xc3(false, j21.W, 0, null, null, null, null, 67108861)), e58.o(new xc3(false, j21.Y, 0, null, null, null, null, 67108861)), e58.o(new xc3(false, j21.Z, 0, null, null, null, null, 67108861)), e58.o(new xc3(true, j21.U, 0, null, null, null, null, 67108860)));
        u9VarX.c();
        v9.s((v9) u9VarX.V, listL);
        V = (v9) u9VarX.a();
    }

    @Override // defpackage.yl6
    public final void f(Object obj, OutputStream outputStream) {
        ((v9) obj).e(outputStream);
    }

    @Override // defpackage.yl6
    public final Object g() {
        return V;
    }

    @Override // defpackage.yl6
    public final Object i(InputStream inputStream) {
        try {
            v9 v9VarY = v9.y(inputStream);
            vy3 vy3VarW = v9VarY.w();
            vy3VarW.getClass();
            boolean zIsEmpty = vy3VarW.isEmpty();
            j21 j21Var = j21.U;
            if (!zIsEmpty) {
                Iterator<E> it = vy3VarW.iterator();
                while (it.hasNext()) {
                    if (((vc3) it.next()).m0() == e58.p(j21Var)) {
                        return v9VarY;
                    }
                }
            }
            u9 u9Var = (u9) v9VarY.r();
            vc3 vc3VarO = e58.o(new xc3(false, j21Var, 0, null, null, null, null, 67108861));
            u9Var.c();
            v9.t((v9) u9Var.V, vc3VarO);
            return (v9) u9Var.a();
        } catch (yz3 unused) {
            return V;
        }
    }
}
