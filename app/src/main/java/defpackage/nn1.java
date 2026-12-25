package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nn1 implements tq2 {
    public final /* synthetic */ int U;
    public String V;

    public /* synthetic */ nn1(String str, int i) {
        this.U = i;
        this.V = str;
    }

    public char a(int i) {
        return this.V.charAt(i);
    }

    public int c(int i) {
        return -1;
    }

    public boolean d(int i) {
        return false;
    }

    public int e() {
        return this.V.length();
    }

    public CharSequence f(int i, int i2) {
        return this.V.subSequence(i, i2);
    }

    @Override // defpackage.tq2
    public boolean n(CharSequence charSequence, int i, int i2, vj7 vj7Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.V)) {
            return true;
        }
        vj7Var.c = (vj7Var.c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.U) {
            case 2:
                return this.V;
            case 3:
                return kq5.q(new StringBuilder("Phase('"), this.V, "')");
            case 4:
                return this.V;
            default:
                return super.toString();
        }
    }

    @Override // defpackage.tq2
    public Object b() {
        return this;
    }
}
