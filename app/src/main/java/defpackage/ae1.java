package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ae1 extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public ae1(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException, int i2) {
        switch (i2) {
            case 6:
                Locale locale = Locale.US;
                StringBuilder sbS = kq5.s(j, "Pos: ", ", limit: ");
                sbS.append(j2);
                sbS.append(", len: ");
                sbS.append(i);
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbS.toString()), indexOutOfBoundsException);
                break;
            default:
                Locale locale2 = Locale.US;
                StringBuilder sbS2 = kq5.s(j, "Pos: ", ", limit: ");
                sbS2.append(j2);
                sbS2.append(", len: ");
                sbS2.append(i);
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbS2.toString()), indexOutOfBoundsException);
                break;
        }
    }

    public /* synthetic */ ae1(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public ae1(Throwable th) {
        super(th != null ? th.getMessage() : null, th);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ae1(int i, int i2, int i3, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbS = kq5.s(i, "Pos: ", ", limit: ");
        sbS.append(i2);
        sbS.append(", len: ");
        sbS.append(i3);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbS.toString()), indexOutOfBoundsException);
    }
}
