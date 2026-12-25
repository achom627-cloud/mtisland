package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lt8 extends f78 {
    private static final lt8 zzb;

    static {
        lt8 lt8Var = new lt8();
        zzb = lt8Var;
        f78.e(lt8.class, lt8Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new lt8();
        }
        if (i2 == 4) {
            return new bs8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(lt8.class);
    }
}
