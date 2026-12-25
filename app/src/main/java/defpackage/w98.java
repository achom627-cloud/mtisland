package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w98 extends b78 {
    private static final w98 zzt;
    private int zzd;
    private int zze;
    private k98 zzf;
    private v98 zzg;
    private r98 zzh;
    private h98 zzi;
    private g98 zzj;
    private ba8 zzk;
    private z98 zzl;
    private j98 zzm;
    private l98 zzn;
    private n98 zzo;
    private y98 zzp;
    private x98 zzq;
    private z88 zzr;
    private byte zzs = 2;

    static {
        w98 w98Var = new w98();
        zzt = w98Var;
        f78.e(w98.class, w98Var);
    }

    public static w98 o() {
        return zzt;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzs);
        }
        if (i2 == 2) {
            return new y78(zzt, "\u0001\r\u0000\u0002\u0001\"\r\u0000\u0000\t\u0001ဉ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0004\u0007ᐉ\t\nဉ\u0012\u000eᐉ\u0017\u0012ᐉ\u001a\u0014ᐉ\n\u0015ᐉ\u0002\u001aᐉ\u001c\u001cဉ\u001d!ᐉ\u0003\"ဉ ", new Object[]{"zzd", "zze", "zzf", "zzg", "zzj", "zzk", "zzm", "zzn", "zzo", "zzl", "zzh", "zzp", "zzq", "zzi", "zzr"});
        }
        if (i2 == 3) {
            return new w98();
        }
        if (i2 == 4) {
            return new u88(zzt);
        }
        if (i2 == 5) {
            return zzt;
        }
        if (i2 == 6) {
            return f78.c(w98.class);
        }
        this.zzs = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final z88 n() {
        z88 z88Var = this.zzr;
        return z88Var == null ? z88.o() : z88Var;
    }
}
