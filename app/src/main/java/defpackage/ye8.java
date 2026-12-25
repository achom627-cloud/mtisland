package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ye8 {
    public String a;
    public String b = "";
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    private ye8() {
    }

    public final void a(String str) {
        if (!str.isEmpty()) {
            if (ze8.i.get(str.charAt(0))) {
                for (int i = 0; i < str.length(); i++) {
                    if (!ze8.j.get(str.charAt(i))) {
                        ev2.o(kq5.l(i, "Invalid character in scheme at index ", new StringBuilder(String.valueOf(i).length() + 37)));
                        return;
                    }
                }
                this.a = str;
                return;
            }
        }
        ev2.o("Scheme must start with an alphabetic char");
    }

    public final void b(String str) {
        String strSubstring;
        int iIndexOf;
        if (str.startsWith("[") && str.endsWith("]") && (iIndexOf = str.indexOf(37)) > 0) {
            ze8.e(str.substring(iIndexOf, str.length() - 1), "scope", ze8.k, null);
        }
        vt8 vt8Var = sz8.a;
        int i = 4;
        if (str.startsWith("[") && str.endsWith("]")) {
            strSubstring = str.substring(1, str.length() - 1);
            i = 16;
        } else {
            strSubstring = str;
        }
        byte[] bArrA = sz8.a(strSubstring, null);
        if (((bArrA == null || bArrA.length != i) ? null : sz8.c(null, bArrA)) == null) {
            ze8.e(str, "host", ze8.l, null);
        }
        this.f = str;
    }

    public final ze8 c() {
        c89.k("Missing required scheme.", this.a != null);
        if (this.f == null) {
            c89.k("Cannot set port without host.", this.g == null);
            c89.k("Cannot set userInfo without host.", this.e == null);
        }
        return new ze8(this);
    }

    public /* synthetic */ ye8(int i) {
    }
}
