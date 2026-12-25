package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class la7 extends sv4 {
    public final /* synthetic */ int f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ la7(int i) {
        super(12);
        this.f0 = i;
    }

    @Override // defpackage.sv4
    public final int j(char c, StringBuilder sb) {
        switch (this.f0) {
            case 0:
                if (c == ' ') {
                    sb.append((char) 3);
                } else if (c >= '0' && c <= '9') {
                    sb.append((char) (c - ','));
                } else {
                    if (c < 'a' || c > 'z') {
                        if (c < ' ') {
                            sb.append((char) 0);
                            sb.append(c);
                            return 2;
                        }
                        if (c <= '/') {
                            sb.append((char) 1);
                            sb.append((char) (c - '!'));
                            return 2;
                        }
                        if (c <= '@') {
                            sb.append((char) 1);
                            sb.append((char) (c - '+'));
                            return 2;
                        }
                        if (c >= '[' && c <= '_') {
                            sb.append((char) 1);
                            sb.append((char) (c - 'E'));
                            return 2;
                        }
                        if (c == '`') {
                            sb.append((char) 2);
                            sb.append((char) 0);
                            return 2;
                        }
                        if (c <= 'Z') {
                            sb.append((char) 2);
                            sb.append((char) (c - '@'));
                            return 2;
                        }
                        if (c > 127) {
                            sb.append("\u0001\u001e");
                            return 2 + j((char) (c - 128), sb);
                        }
                        sb.append((char) 2);
                        sb.append((char) (c - '`'));
                        return 2;
                    }
                    sb.append((char) (c - 'S'));
                }
                return 1;
            default:
                if (c == '\r') {
                    sb.append((char) 0);
                } else if (c == ' ') {
                    sb.append((char) 3);
                } else if (c == '*') {
                    sb.append((char) 1);
                } else if (c == '>') {
                    sb.append((char) 2);
                } else if (c >= '0' && c <= '9') {
                    sb.append((char) (c - ','));
                } else {
                    if (c < 'A' || c > 'Z') {
                        l3a.c(c);
                        throw null;
                    }
                    sb.append((char) (c - '3'));
                }
                return 1;
        }
    }

    @Override // defpackage.sv4
    public final int m() {
        switch (this.f0) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }

    @Override // defpackage.sv4, defpackage.tr2
    public void o(xr2 xr2Var) {
        switch (this.f0) {
            case 1:
                StringBuilder sb = new StringBuilder();
                while (xr2Var.b()) {
                    char cA = xr2Var.a();
                    xr2Var.d++;
                    j(cA, sb);
                    if (sb.length() % 3 == 0) {
                        sv4.t(xr2Var, sb);
                        if (l3a.h(xr2Var.a, xr2Var.d, 3) != 3) {
                            xr2Var.e = 0;
                            r(xr2Var, sb);
                            break;
                        }
                    }
                }
                r(xr2Var, sb);
                break;
            default:
                super.o(xr2Var);
                break;
        }
    }

    @Override // defpackage.sv4
    public void r(xr2 xr2Var, StringBuilder sb) {
        switch (this.f0) {
            case 1:
                StringBuilder sb2 = xr2Var.c;
                xr2Var.c(sb2.length());
                int length = xr2Var.f.b - sb2.length();
                xr2Var.d -= sb.length();
                String str = xr2Var.a;
                if ((str.length() - xr2Var.g) - xr2Var.d > 1 || length > 1 || (str.length() - xr2Var.g) - xr2Var.d != length) {
                    xr2Var.d((char) 254);
                }
                if (xr2Var.e < 0) {
                    xr2Var.e = 0;
                }
                break;
            default:
                super.r(xr2Var, sb);
                break;
        }
    }
}
