package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h47 implements l96 {
    public final n83 U;

    public h47(n83 n83Var) {
        n83Var.getClass();
        this.U = n83Var;
    }

    @Override // defpackage.l96
    public final boolean M() {
        return this.U.M();
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.U.close();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.l96
    public final s96 r0(String str) {
        l47 l47Var;
        int i;
        str.getClass();
        n83 n83Var = this.U;
        tm9 tm9Var = null;
        if (!n83Var.isOpen()) {
            dz9.d("connection is closed", 21);
            throw null;
        }
        String upperCase = r27.Z(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iD = 0;
            loop0: while (iD < length) {
                char cCharAt = upperCase.charAt(iD);
                if (oz3.e(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iD2 = iD + 1;
                            if (upperCase.charAt(iD2) == '*') {
                                do {
                                    iD2 = r27.D(upperCase, '*', iD2 + 1, 4);
                                    if (iD2 < 0) {
                                        break loop0;
                                    }
                                    i = iD2 + 1;
                                    if (i >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iD = iD2 + 2;
                            }
                        }
                        i2 = iD;
                        break;
                    }
                    if (upperCase.charAt(iD + 1) != '-') {
                        i2 = iD;
                        break;
                    }
                    iD = r27.D(upperCase, '\n', iD + 2, 4);
                    if (iD < 0) {
                        break;
                    }
                }
                iD++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new m47(n83Var, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    l47Var = null;
                } else if (!r27.w(upperCase, "EXCLUSIVE", false)) {
                    l47Var = !r27.w(upperCase, "IMMEDIATE", false) ? l47.Y : l47.X;
                } else {
                    l47Var = l47.W;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    l47Var = null;
                } else {
                    l47Var = l47.U;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    l47Var = null;
                } else {
                    l47Var = l47.U;
                }
                break;
            case 81327:
                l47Var = (!strSubstring.equals("ROL") || r27.w(upperCase, " TO ", false)) ? null : l47.V;
                break;
            default:
                l47Var = null;
                break;
        }
        if (l47Var != null) {
            return new m47(n83Var, str, l47Var);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (r27.w(r27.T(lowerCase, "journal_mode", ""), "=", false)) {
                tm9Var = tm9.c0;
            }
        }
        if (tm9Var != null) {
            return new m47(n83Var, str, new n47(n83Var, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new m47(n83Var, str) : new n47(n83Var, str);
    }
}
