package defpackage;

import android.os.LocaleList;
import android.view.WindowManager;
import com.pryshedko.mtisland.service.GlobalActionBarService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ae3 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ GlobalActionBarService V;

    public /* synthetic */ ae3(GlobalActionBarService globalActionBarService, int i) {
        this.U = i;
        this.V = globalActionBarService;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        GlobalActionBarService globalActionBarService = this.V;
        switch (i) {
            case 0:
                LocaleList localeList = globalActionBarService.t0;
                if (localeList != null) {
                    return localeList;
                }
                LocaleList localeListD = c3a.d(globalActionBarService);
                globalActionBarService.t0 = localeListD;
                return localeListD;
            case 1:
                int i2 = GlobalActionBarService.C0;
                xq7.X(globalActionBarService.g(), globalActionBarService.n0);
                globalActionBarService.n0 = null;
                return mm7Var;
            case 2:
                int i3 = GlobalActionBarService.C0;
                xq7.X(globalActionBarService.g(), globalActionBarService.m0);
                return mm7Var;
            case 3:
                int i4 = GlobalActionBarService.C0;
                i07 i07Var = xq7.a;
                Object systemService = globalActionBarService.getSystemService("window");
                systemService.getClass();
                return (WindowManager) systemService;
            case 4:
                int i5 = GlobalActionBarService.C0;
                return new rq(globalActionBarService, new ae3(globalActionBarService, 0));
            case 5:
                int i6 = GlobalActionBarService.C0;
                return Boolean.valueOf(globalActionBarService.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle"));
            default:
                int i7 = GlobalActionBarService.C0;
                i07 i07Var2 = xq7.a;
                try {
                    globalActionBarService.performGlobalAction(15);
                    break;
                } catch (Exception unused) {
                }
                return mm7Var;
        }
    }
}
