package defpackage;

import android.content.res.Resources;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d59 {
    public static final ij1 a = new ij1(1177187574, false, new wj1(0));
    public static final ij1 b = new ij1(1104556472, false, new wj1(1));

    public static final float a(long j, long j2) {
        return Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static final String b(r45 r45Var, Resources resources) {
        r45Var.getClass();
        resources.getClass();
        String str = r45Var.b;
        if (!r27.G(str)) {
            return str;
        }
        String string = resources.getString(r45Var.a() ? R.string.note_voice_title : R.string.notes_text_note);
        string.getClass();
        return string;
    }

    public static int c(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        ev2.o(kq5.n("type needs to be >= FIRST and <= LAST, type=", i));
        return 0;
    }
}
