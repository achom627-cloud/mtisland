package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h55 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public final /* synthetic */ j55 Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h55(j55 j55Var, long j, String str, String str2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = j55Var;
        this.a0 = j;
        this.b0 = str;
        this.c0 = str2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((h55) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((h55) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new h55(this.Z, this.b0, this.c0, this.a0, rp1Var);
            default:
                return new h55(this.Z, this.a0, this.b0, this.c0, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        String str = this.c0;
        String str2 = this.b0;
        j55 j55Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                y45 y45VarN = j55Var.b.n();
                String string = r27.Z(str2).toString();
                String string2 = r27.Z(str).toString();
                long j = this.a0;
                ((Number) f89.g(y45VarN.a, false, true, new z94(9, y45VarN, new r45(string, string2, (String) null, 0L, j, j, 25)))).longValue();
                break;
            default:
                fy9.e(obj);
                y45 y45VarN2 = j55Var.b.n();
                String string3 = r27.Z(str2).toString();
                String string4 = r27.Z(str).toString();
                long jCurrentTimeMillis = System.currentTimeMillis();
                y45VarN2.getClass();
                string3.getClass();
                string4.getClass();
                f89.g(y45VarN2.a, false, true, new r50(string3, string4, jCurrentTimeMillis, this.a0));
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h55(j55 j55Var, String str, String str2, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = j55Var;
        this.b0 = str;
        this.c0 = str2;
        this.a0 = j;
    }
}
