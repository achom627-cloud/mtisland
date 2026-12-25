package defpackage;

import android.content.Context;
import android.os.VibratorManager;
import com.pryshedko.mtisland.R;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Context V;

    public /* synthetic */ v1(Context context, as5 as5Var) {
        this.U = 7;
        this.V = context;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Context context = this.V;
        switch (i) {
            case 0:
                xq7.L(context);
                return mm7Var;
            case 1:
                i07 i07Var = xq7.a;
                context.getClass();
                String string = context.getString(R.string.email_title_advanced_protection_workaround);
                string.getClass();
                xq7.Z(context, string, xq7.n(context));
                return mm7Var;
            case 2:
                return c3a.d(context);
            case 3:
                return new o86(context);
            case 4:
                xq7.R(context);
                return mm7Var;
            case 5:
                xq7.L(context);
                return mm7Var;
            case 6:
                return l29.a(context);
            case 7:
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat("settings".concat(".preferences_pb")));
            case 8:
                xq7.M(context, "https://play.google.com/store/apps/developer?id=Pryshedko+Apps+s.r.o.");
                return mm7Var;
            case 9:
                i07 i07Var2 = xq7.a;
                context.getClass();
                xq7.M(context, "https://dontkillmyapp.com/");
                return mm7Var;
            case 10:
                i07 i07Var3 = xq7.a;
                context.getClass();
                String string2 = context.getString(R.string.email_title_help_with_translation);
                string2.getClass();
                xq7.Z(context, string2, null);
                return mm7Var;
            case 11:
                i07 i07Var4 = xq7.a;
                context.getClass();
                xq7.M(context, "https://www.notion.so/Privacy-Policy-300e4a4c2f6980a28bf6d2989eab61c8?source=copy_link");
                return mm7Var;
            case 12:
                xq7.L(context);
                return mm7Var;
            case 13:
                xq7.R(context);
                return mm7Var;
            default:
                Object systemService = context.getSystemService("vibrator_manager");
                systemService.getClass();
                return ((VibratorManager) systemService).getDefaultVibrator();
        }
    }

    public /* synthetic */ v1(Context context, int i) {
        this.U = i;
        this.V = context;
    }
}
