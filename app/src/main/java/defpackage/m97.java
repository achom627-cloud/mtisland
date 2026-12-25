package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m97 extends ae5 {
    public final String a;
    public final gp1 b;
    public final byte[] c;

    public m97(String str, gp1 gp1Var) {
        str.getClass();
        gp1Var.getClass();
        this.a = str;
        this.b = gp1Var;
        Charset charsetA = jp1.a(gp1Var);
        this.c = u6a.i(str, charsetA == null ? fa1.a : charsetA);
    }

    @Override // defpackage.be5
    public final Long a() {
        return Long.valueOf(this.c.length);
    }

    @Override // defpackage.be5
    public final gp1 b() {
        return this.b;
    }

    @Override // defpackage.ae5
    public final byte[] d() {
        return this.c;
    }

    public final String toString() {
        return "TextContent[" + this.b + "] \"" + r27.Y(this.a, 30) + '\"';
    }
}
