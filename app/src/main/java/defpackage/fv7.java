package defpackage;

import android.content.Context;
import android.content.Intent;
import com.pryshedko.mtisland.notes.voice.VoiceNoteService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fv7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ qx0 W;

    public /* synthetic */ fv7(qx0 qx0Var, Context context) {
        this.U = 2;
        this.W = qx0Var;
        this.V = context;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Context context = this.V;
        qx0 qx0Var = this.W;
        switch (i) {
            case 0:
                tz6 tz6Var = VoiceNoteService.d0;
                u19.d(context);
                qx0Var.o();
                break;
            case 1:
                tz6 tz6Var2 = VoiceNoteService.d0;
                context.getClass();
                try {
                    context.startService(new Intent(context, (Class<?>) VoiceNoteService.class).setAction("voice_note_cancel"));
                    break;
                } catch (Throwable unused) {
                }
                qx0Var.o();
                break;
            default:
                qx0Var.b(fm0.e);
                String packageName = context.getPackageName();
                packageName.getClass();
                qx0Var.b(new im0(packageName));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ fv7(Context context, qx0 qx0Var, int i) {
        this.U = i;
        this.V = context;
        this.W = qx0Var;
    }
}
