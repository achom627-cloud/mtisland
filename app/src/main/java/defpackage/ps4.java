package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ps4 {
    public final gu4 a;
    public final int b;
    public final int c;
    public final int d;
    public final ps4 e;
    public final int f;

    public ps4(j30 j30Var, gu4 gu4Var, int i, int i2, int i3, ps4 ps4Var, us7 us7Var) {
        this.a = gu4Var;
        this.b = i;
        gu4 gu4Var2 = gu4.BYTE;
        int i4 = (gu4Var == gu4Var2 || ps4Var == null) ? i2 : ps4Var.c;
        this.c = i4;
        this.d = i3;
        this.e = ps4Var;
        boolean z = false;
        int iA = ps4Var != null ? ps4Var.f : 0;
        if ((gu4Var == gu4Var2 && ps4Var == null && i4 != 0) || (ps4Var != null && i4 != ps4Var.c)) {
            z = true;
        }
        iA = (ps4Var == null || gu4Var != ps4Var.a || z) ? iA + gu4Var.a(us7Var) + 4 : iA;
        int iOrdinal = gu4Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                iA += i3 != 1 ? 11 : 6;
            } else if (iOrdinal == 4) {
                iA += ((String) j30Var.c).substring(i, i3 + i).getBytes(((jm2) j30Var.d).a[i2].charset()).length * 8;
                if (z) {
                    iA += 12;
                }
            } else if (iOrdinal == 6) {
                iA += 13;
            }
        } else {
            iA += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = iA;
    }
}
