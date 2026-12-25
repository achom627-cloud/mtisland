package defpackage;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nh4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ nh4(oy4 oy4Var, oy4 oy4Var2, int i) {
        this.U = i;
        this.V = oy4Var;
        this.W = oy4Var2;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = 0;
        oy4 oy4Var = this.W;
        oy4 oy4Var2 = this.V;
        switch (i) {
            case 0:
                MediaPlayer mediaPlayer = (MediaPlayer) oy4Var2.getValue();
                if (mediaPlayer != null) {
                    try {
                        mediaPlayer.seekTo(0);
                        mediaPlayer.start();
                        oy4Var.setValue(Boolean.FALSE);
                        break;
                    } catch (Throwable unused) {
                    }
                }
                return mm7Var;
            case 1:
                Float f = (Float) oy4Var2.getValue();
                if (f != null) {
                    ((z83) oy4Var.getValue()).n(Float.valueOf(f.floatValue()));
                }
                oy4Var2.setValue(null);
                return mm7Var;
            case 2:
                rs1 rs1Var = (rs1) oy4Var2.getValue();
                return rs1Var == null ? (rs1) ((x83) oy4Var.getValue()).c() : rs1Var;
            default:
                if (oy4Var2.getValue() != null && oy4Var.getValue() != null) {
                    Object value = oy4Var2.getValue();
                    value.getClass();
                    long jC = ((c64) value).c(0L);
                    Object value2 = oy4Var.getValue();
                    value2.getClass();
                    long j = ((p95) value2).a;
                    if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (jC >> 32))) {
                        i2 = Float.intBitsToFloat((int) (j & 4294967295L)) < Float.intBitsToFloat((int) (jC & 4294967295L)) ? 1 : 3;
                    } else {
                        i2 = Float.intBitsToFloat((int) (j & 4294967295L)) < Float.intBitsToFloat((int) (jC & 4294967295L)) ? 2 : 4;
                    }
                }
                return Integer.valueOf(i2);
        }
    }
}
