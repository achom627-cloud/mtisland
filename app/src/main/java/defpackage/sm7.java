package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sm7 extends pm7 {
    public final x83 c;
    public final String d;
    public final Integer e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm7(int i, int i2, x83 x83Var, String str, Integer num, String str2, int i3) {
        super(i, i2);
        str = (i3 & 8) != 0 ? null : str;
        num = (i3 & 16) != 0 ? null : num;
        str2 = (i3 & 32) != 0 ? null : str2;
        x83Var.getClass();
        this.c = x83Var;
        this.d = str;
        this.e = num;
        this.f = str2;
    }

    @Override // defpackage.pm7
    public final boolean a() {
        return true;
    }
}
