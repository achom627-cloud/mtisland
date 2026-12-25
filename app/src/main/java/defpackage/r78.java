package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r78 extends f78 {
    private static final r78 zzg;
    private int zzb;
    private String zzd = "";
    private int zze;
    private boolean zzf;

    static {
        r78 r78Var = new r78();
        zzg = r78Var;
        f78.e(r78.class, r78Var);
    }

    public r78() {
        int[] iArr = g78.X;
    }

    public static e78 n() {
        return (e78) zzg.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ለ\u0000\u0002᠌\u0001\u0003ဇ\u0002", new Object[]{"zzb", "zzd", "zze", h48.c, "zzf"});
        }
        if (i2 == 3) {
            return new r78();
        }
        if (i2 == 4) {
            return new e78(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(r78.class);
    }

    public final /* synthetic */ void o(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final void p(int i) {
        this.zze = kq5.b(i);
        this.zzb |= 2;
    }

    public final /* synthetic */ void q() {
        this.zzb |= 4;
        this.zzf = false;
    }
}
