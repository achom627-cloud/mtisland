package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.notes.voice.VoiceNoteService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hg implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ hg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
        this.Z = obj5;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        boolean z = false;
        mm7 mm7Var = mm7.a;
        Object obj = this.Z;
        Object obj2 = this.Y;
        Object obj3 = this.X;
        Object obj4 = this.W;
        Object obj5 = this.V;
        switch (i) {
            case 0:
                ((nr5) obj5).o((x83) obj4, (pr5) obj3, (String) obj2, (d64) obj);
                return mm7Var;
            case 1:
                oy4 oy4Var = (oy4) obj5;
                oy4 oy4Var2 = (oy4) obj4;
                oy4 oy4Var3 = (oy4) obj3;
                qz6 qz6Var = (qz6) obj;
                ps1 ps1Var = (ps1) ((qz6) obj2).getValue();
                if (ps1Var != null && ps1Var.l && ((Boolean) qz6Var.getValue()).booleanValue() && ((Boolean) oy4Var.getValue()).booleanValue() && (oy4Var2.getValue() instanceof xz0) && ((Boolean) oy4Var3.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                an0 an0Var = (an0) obj5;
                return Float.valueOf(f58.e((ed0) obj3, (fi5) obj2, an0Var, (fi5) obj) * ((Number) ((lj) obj4).e()).floatValue() * ((Number) an0Var.e.e()).floatValue());
            case 3:
                qx0 qx0Var = (qx0) obj5;
                qx0Var.v(false);
                Boolean bool = Boolean.FALSE;
                ((oy4) obj4).setValue(bool);
                ((oy4) obj3).setValue(bool);
                ((oy4) obj2).setValue(y11.a);
                ((oy4) obj).setValue(null);
                qx0Var.b(fm0.o);
                qx0Var.b(fm0.f);
                return mm7Var;
            case 4:
                qx0 qx0Var2 = (qx0) obj4;
                ((fi5) obj5).k(1.0f);
                qx0Var2.v(false);
                qx0Var2.b(fm0.o);
                ((oy4) obj3).setValue(null);
                ((oy4) obj2).setValue(Boolean.FALSE);
                ((oy4) obj).setValue(y11.a);
                return mm7Var;
            case 5:
                cv5 cv5Var = (cv5) obj5;
                t7a.e(cv5Var, null, null, new fp4((ez4) obj4, (j26) obj3, (j26) obj2, cv5Var, (j26) obj, null, 0), 3);
                return mm7Var;
            case 6:
                a55 a55Var = (a55) obj3;
                Context context = (Context) obj2;
                cl4 cl4Var = (cl4) obj;
                ((z83) obj5).n(((xc3) obj4).b);
                if (a55Var == a55.VOICE) {
                    tz6 tz6Var = VoiceNoteService.d0;
                    if (!u19.c(context)) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add("android.permission.RECORD_AUDIO");
                        if (Build.VERSION.SDK_INT >= 33) {
                            pd4VarG.add("android.permission.POST_NOTIFICATIONS");
                        }
                        cl4Var.d(qz8.f(pd4VarG).toArray(new String[0]), null);
                    }
                }
                return mm7Var;
            default:
                ((dt7) obj5).d();
                df9.c((gr1) obj3, (sq6) obj2, (x83) obj, new f55(11, (x83) obj4));
                return mm7Var;
        }
    }
}
