package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.pryshedko.mtisland.AppActivity;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.notes.voice.VoiceNoteService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u19 {
    public static final ij1 a = new ij1(-1977071514, false, new mj1(27));
    public static final ij1 b = new ij1(623608911, false, new mj1(28));

    public static final void a(rb7 rb7Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        lu4 lu4VarC;
        ra3Var.c0(1533506138);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(rb7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        int i4 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.a0(-885604480);
            if (rb7Var.k()) {
                rp1 rp1Var = null;
                lu4VarC = new s97(new lb7(rb7Var, rp1Var, i4)).c(new ea7(rb7Var.x, new of0(rb7Var, rp1Var, i3), new mb7(rb7Var, rp1Var, i4), new gq1(rb7Var, i3)));
            } else {
                lu4VarC = iu4.b;
            }
            gc9.c(lu4VarC, ij1Var, ra3Var, i2 & 112);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ai1(rb7Var, ij1Var, i, i4);
        }
    }

    public static final void b(boolean z, n93 n93Var, ra3 ra3Var, int i) {
        ra3Var.c0(1818896922);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(n93Var) ? 32 : 16);
        if ((i2 & 19) == 18 && ra3Var.D()) {
            ra3Var.U();
        } else {
            ej9.a(z, n93Var, ra3Var, i2 & 126);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new oy(z, n93Var, i, 1);
        }
    }

    public static boolean c(Context context) {
        context.getClass();
        return jz9.a(context, "android.permission.RECORD_AUDIO") == 0;
    }

    public static void d(Context context) {
        context.getClass();
        try {
            context.startService(new Intent(context, (Class<?>) VoiceNoteService.class).setAction("voice_note_stop"));
        } catch (Throwable unused) {
        }
    }

    public static void e(Context context) {
        Object g66Var;
        context.getClass();
        if (VoiceNoteService.d0.getValue() != null) {
            d(context);
            return;
        }
        if (!c(context)) {
            Toast.makeText(c3a.a(context), R.string.voice_note_no_permission, 1).show();
            try {
                tz6 tz6Var = g55.a;
                Intent intentPutExtra = new Intent(context, (Class<?>) AppActivity.class).addFlags(872415232).putExtra("open_capsule_notes", true);
                intentPutExtra.getClass();
                context.startActivity(intentPutExtra);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        try {
            context.startForegroundService(new Intent(context, (Class<?>) VoiceNoteService.class).setAction("voice_note_start"));
            g66Var = mm7.a;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (j66.a(g66Var) != null) {
            Toast.makeText(c3a.a(context), R.string.voice_note_failed, 0).show();
        }
    }
}
