package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.EOFException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f5a {
    public static final /* synthetic */ int a = 0;

    public static final zg5 a(lr3 lr3Var, Context context, int i) {
        if (lr3Var instanceof j40) {
            return b6a.a(new ye(((j40) lr3Var).a), i);
        }
        if (!(lr3Var instanceof rj2)) {
            return new ps3(lr3Var);
        }
        Drawable drawableMutate = j5a.d(lr3Var, context.getResources()).mutate();
        drawableMutate.setFilterBitmap(true ^ (i == 0));
        return new sj2(drawableMutate);
    }

    public static final String b(d90 d90Var, long j, Charset charset) throws EOFException {
        int i;
        String str;
        if (j < 0 || j > 2147483647L) {
            ev2.g(kq5.m(j, "byteCount (", ") is not within the range [0..2147483647)"));
            return null;
        }
        if (d90Var.W < j) {
            StringBuilder sbS = kq5.s(j, "Buffer contains less bytes then required (byteCount: ", ", size: ");
            sbS.append(d90Var.W);
            sbS.append(')');
            throw new EOFException(sbS.toString());
        }
        if (j == 0) {
            return "";
        }
        if (d90Var.J()) {
            ev2.o("Buffer is empty");
            return null;
        }
        mg6 mg6Var = d90Var.U;
        mg6Var.getClass();
        byte[] bArr = mg6Var.a;
        int i2 = mg6Var.b;
        if (mg6Var.c - i2 >= j) {
            i = (int) j;
            str = new String(bArr, i2, i, charset);
        } else {
            i = 0;
            str = null;
        }
        if (i != 0) {
            if (i < 0) {
                ev2.r("Returned negative read bytes count");
                return null;
            }
            if (i > mg6Var.b()) {
                ev2.r("Returned too many bytes");
                return null;
            }
            d90Var.skip(i);
        }
        return str == null ? new String(g5a.c(d90Var, (int) j), charset) : str;
    }
}
