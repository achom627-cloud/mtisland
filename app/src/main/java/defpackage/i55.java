package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i55 extends e67 implements n93 {
    public final /* synthetic */ j55 Y;
    public final /* synthetic */ File Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ long b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i55(j55 j55Var, File file, long j, long j2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = j55Var;
        this.Z = file;
        this.a0 = j;
        this.b0 = j2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        i55 i55Var = (i55) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        i55Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new i55(this.Y, this.Z, this.a0, this.b0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        fy9.e(obj);
        y45 y45VarN = this.Y.b.n();
        String absolutePath = this.Z.getAbsolutePath();
        long j = this.b0;
        ((Number) f89.g(y45VarN.a, false, true, new z94(9, y45VarN, new r45((String) null, (String) null, absolutePath, this.a0, j, j, 7)))).longValue();
        return mm7.a;
    }
}
