package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.camera.core.internal.compat.quirk.BackportedFixQuirk;
import com.pryshedko.mtisland.App;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e4 implements x83 {
    public final /* synthetic */ int U;

    public /* synthetic */ e4(int i) {
        this.U = i;
    }

    @Override // defpackage.x83
    public final Object c() throws NoSuchAlgorithmException {
        Choreographer choreographer;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = 0;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                return Integer.valueOf(rz5.V.e(2147418112) + ShadeBlockUserService.DISABLE_EXPAND);
            case 1:
                return UUID.randomUUID().toString();
            case 2:
                id.b("LocalConfiguration");
                throw null;
            case 3:
                id.b("LocalContext");
                throw null;
            case 4:
                id.b("LocalImageVectorCache");
                throw null;
            case 5:
                id.b("LocalResourceIdCache");
                throw null;
            case 6:
                id.b("LocalView");
                throw null;
            case 7:
                return UUID.randomUUID();
            case 8:
                return UUID.randomUUID();
            case 9:
                ql1 ql1Var = pg.a;
                return "DEFAULT_TEST_TAG";
            case 10:
                ql1 ql1Var2 = pg.a;
                return Boolean.FALSE;
            case 11:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    da2 da2Var = af2.a;
                    choreographer = (Choreographer) t7a.f(yj4.a, new ai(2, i2, rp1Var));
                }
                di diVar = new di(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return e69.h(diVar, diVar.f0);
            case 12:
                g1 g1Var = ri.x0;
                return mm7Var;
            case 13:
                int i3 = App.d0;
                y95 y95Var = new y95();
                y95Var.c.add(xd0.d);
                return new z95(y95Var);
            case 14:
                ql1 ql1Var3 = nq.a;
                return null;
            case 15:
                return new ex6(hw4.b(1308617531));
            case 16:
                g77 g77Var = BackportedFixQuirk.a;
                return new az();
            case 17:
                List listL = qz8.l("c4p5", "ul3-", "m4t3", "r1al", "-bkp", "§v1");
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                Iterator it = new fm4(listL).iterator();
                while (it.hasNext()) {
                    byte[] bytes = ((String) it.next()).getBytes(fa1.a);
                    bytes.getClass();
                    messageDigest.update(bytes);
                }
                return new SecretKeySpec(messageDigest.digest(), "AES");
            case 18:
                i07 i07Var = h20.a;
                return null;
            case 19:
                return new x26();
            case 20:
                WeakHashMap weakHashMap = ro0.a;
                return mm7Var;
            case 21:
                return a5a.k(Boolean.FALSE);
            case 22:
                w76[] w76VarArrValues = w76.values();
                w76VarArrValues.getClass();
                return new gt2("com.pryshedko.mtisland.service.RippleStyle", w76VarArrValues);
            case 23:
                return Boolean.FALSE;
            case 24:
                return x25.V;
            case 25:
                return new k21(0, null, null, null, null, null, null, -1, -1, -1, 32767);
            case 26:
                g77 g77Var2 = k21.h1;
                return k21.a(v90.a(), 0, x31.Y, 0L, er3.X, er3.o0, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -5, -193, -1, 32767);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                g77 g77Var3 = k21.h1;
                return k21.a(v90.a(), 0, x31.l0, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -5, -8126465, -1, 32767);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new gi5(0);
            default:
                return new gi5(0);
        }
    }
}
