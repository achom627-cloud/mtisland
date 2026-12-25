package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class yy8 {
    public static final wy8 c = new wy8("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
    public final ry8 a;
    public final Character b;

    static {
        new wy8("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new yy8("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new yy8("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new ty8(new ry8("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public yy8(ry8 ry8Var, Character ch) {
        this.a = ry8Var;
        boolean z = true;
        if (ch != null && ry8Var.g[61] != -1) {
            z = false;
        }
        c89.h(ch, "Padding character %s was already in alphabet", z);
        this.b = ch;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yy8) {
            yy8 yy8Var = (yy8) obj;
            if (this.a.equals(yy8Var.a) && Objects.equals(this.b, yy8Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) ^ this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        ry8 ry8Var = this.a;
        sb.append(ry8Var);
        if (8 % ry8Var.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public yy8(String str, String str2) {
        this(new ry8(str, str2.toCharArray()), (Character) '=');
    }
}
