package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qs4 {
    public final gu4 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ ic1 e;

    public qs4(ic1 ic1Var, gu4 gu4Var, int i, int i2, int i3) {
        this.e = ic1Var;
        this.a = gu4Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        gu4 gu4Var = this.a;
        gu4 gu4Var2 = gu4.BYTE;
        int i = this.d;
        if (gu4Var != gu4Var2) {
            return i;
        }
        j30 j30Var = (j30) this.e.X;
        jm2 jm2Var = (jm2) j30Var.d;
        String str = (String) j30Var.c;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(jm2Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        gu4 gu4Var = this.a;
        sb.append(gu4Var);
        sb.append('(');
        j30 j30Var = (j30) this.e.X;
        if (gu4Var == gu4.ECI) {
            jm2 jm2Var = (jm2) j30Var.d;
            sb.append(jm2Var.a[this.c].charset().displayName());
        } else {
            String str = (String) j30Var.c;
            int i = this.d;
            int i2 = this.b;
            String strSubstring = str.substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < strSubstring.length(); i3++) {
                if (strSubstring.charAt(i3) < ' ' || strSubstring.charAt(i3) > '~') {
                    sb2.append('.');
                } else {
                    sb2.append(strSubstring.charAt(i3));
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}
