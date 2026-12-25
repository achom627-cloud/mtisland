package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.ContactsContract;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.service.GlobalActionBarService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xq7 {
    public static final i07 a = new i07(new nk7(11));
    public static final i07 b = new i07(new nk7(14));
    public static final i07 c = new i07(new nk7(15));
    public static final ql1 d = new ql1(new nk7(16));
    public static final i07 e = new i07(new nk7(17));
    public static final i07 f = new i07(new nk7(18));
    public static final i07 g = new i07(new nk7(19));
    public static final i07 h = new i07(new nk7(19));

    public static final Integer A(q05 q05Var) {
        ra6 ra6VarA;
        q05Var.getClass();
        uz4 uz4VarG = q05Var.b.g();
        if (uz4VarG == null || (ra6VarA = uz4VarG.a()) == null) {
            return null;
        }
        return (Integer) ra6VarA.b("COLOR_EXTRA");
    }

    public static final String B(Context context, String str) {
        context.getClass();
        try {
            Cursor cursorQuery = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"data1"}, "contact_id = ?", new String[]{str}, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                String string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data1")) : null;
                cursorQuery.close();
                return string;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ip8.a(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static final Bitmap C(Bitmap bitmap, int i) {
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = width / height;
        if (f2 > 1.0f) {
            i2 = (int) (i / f2);
        } else if (width == height) {
            i2 = i;
        } else {
            i2 = i;
            i = (int) (i * f2);
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmapCreateScaledBitmap.getClass();
        return bitmapCreateScaledBitmap;
    }

    public static final int D(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        WindowInsets windowInsets = ((WindowManager) systemService).getCurrentWindowMetrics().getWindowInsets();
        windowInsets.getClass();
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(1);
        return roundedCorner != null ? roundedCorner.getRadius() : i(context, 16);
    }

    public static final WindowManager.LayoutParams E(GlobalActionBarService globalActionBarService, ed0 ed0Var, zz0 zz0Var, int i, int i2, int i3) {
        bn0 bn0Var;
        zz0Var.getClass();
        if (zz0Var.equals(yz0.a)) {
            bn0Var = ed0Var.m;
        } else {
            if (!zz0Var.equals(wz0.a) && !(zz0Var instanceof xz0)) {
                ev2.m();
                return null;
            }
            bn0Var = ed0Var.g;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2032, 553, -3);
        layoutParams.y = ln4.i(bn0Var.f) - i3;
        layoutParams.x = (ln4.i(bn0Var.e) - i) + ed0Var.d;
        layoutParams.gravity = 8388659;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.height = ln4.i(bn0Var.j + i3 + i2);
        layoutParams.width = ln4.i(bn0Var.i + (i * 2));
        return layoutParams;
    }

    public static final boolean F(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("accessibility");
        systemService.getClass();
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1);
        enabledAccessibilityServiceList.getClass();
        Iterator<AccessibilityServiceInfo> it = enabledAccessibilityServiceList.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().getResolveInfo().serviceInfo;
            serviceInfo.getClass();
            if (serviceInfo.packageName.equals(context.getPackageName()) && serviceInfo.name.equals(GlobalActionBarService.class.getName())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean G(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("power");
        systemService.getClass();
        return ((PowerManager) systemService).isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public static final boolean H(fg1 fg1Var) {
        fg1Var.getClass();
        return ((double) hw4.i(fg1Var.n)) < 0.5d;
    }

    public static final t04 I(cu7 cu7Var, n93 n93Var) {
        cu7Var.getClass();
        zd1 zd1VarB = lv9.b(cu7Var);
        da2 da2Var = af2.a;
        return t7a.e(zd1VarB, o92.W, null, new po0(n93Var, null, 4), 2);
    }

    public static final float J(int i) {
        float fRed = Color.red(i) / 255.0f;
        return ((Color.blue(i) / 255.0f) * 0.114f) + ((Color.green(i) / 255.0f) * 0.587f) + (fRed * 0.299f);
    }

    public static final String K(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return r27.Z(y27.r(lowerCase, " ", "")).toString();
    }

    public static final void L(Context context) {
        context.getClass();
        Intent intent = new Intent("com.samsung.accessibility.installed_service");
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        }
        Bundle bundle = new Bundle();
        String str = context.getPackageName() + "/" + GlobalActionBarService.class.getName();
        bundle.putString(":settings:fragment_args_key", str);
        intent.putExtra(":settings:fragment_args_key", str);
        intent.putExtra(":settings:show_fragment_args", bundle);
        try {
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public static final void M(Context context, String str) {
        context.getClass();
        str.getClass();
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public static final float N(float f2, Context context) {
        context.getClass();
        return f2 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static final float O(Context context, int i) {
        context.getClass();
        return i / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static final int P(ra3 ra3Var) {
        Context context = (Context) ra3Var.j(id.b);
        boolean zF = ra3Var.f(context);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (zF || objO == obj) {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i = 0;
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
                int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (intExtra >= 0 && intExtra2 > 0) {
                    i = (int) ((intExtra * 100.0f) / intExtra2);
                }
            }
            objO = j33.h(i, ra3Var);
        }
        gi5 gi5Var = (gi5) objO;
        boolean zF2 = ra3Var.f(gi5Var) | ra3Var.h(context);
        Object objO2 = ra3Var.O();
        if (zF2 || objO2 == obj) {
            objO2 = new yj7(9, context, gi5Var);
            ra3Var.k0(objO2);
        }
        f79.a(context, (z83) objO2, ra3Var);
        return gi5Var.a();
    }

    public static final m40 Q(Bitmap bitmap, ra3 ra3Var) {
        bitmap.getClass();
        boolean zF = ra3Var.f(bitmap);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new m40(new ye(bitmap));
            ra3Var.k0(objO);
        }
        return (m40) objO;
    }

    public static final void R(Context context) {
        context.getClass();
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        context.startActivity(intent);
    }

    public static final void S(q05 q05Var, String str) {
        q05Var.getClass();
        j05 j05VarH = q05Var.b.h();
        if (oz3.d(j05VarH != null ? (String) j05VarH.V.e : null, str)) {
            return;
        }
        q05Var.b(str, new wa7(19));
    }

    public static final void T(q05 q05Var, String str, boolean z) {
        q05Var.getClass();
        str.getClass();
        j05 j05VarH = q05Var.b.h();
        if (oz3.d(j05VarH != null ? (String) j05VarH.V.e : null, str)) {
            return;
        }
        q05Var.b(str, new jy(z, q05Var, 6));
    }

    public static final void U(q05 q05Var) {
        q05Var.getClass();
        uz4 uz4VarG = q05Var.b.g();
        if (uz4VarG == null || uz4VarG.b0.j.h != sb4.Y) {
            return;
        }
        q05Var.d();
    }

    public static final void V(q05 q05Var) {
        q05Var.getClass();
        uz4 uz4VarG = q05Var.b.g();
        if (uz4VarG == null || uz4VarG.b0.j.h != sb4.Y) {
            return;
        }
        q05Var.d();
    }

    public static void W(Context context, zs1 zs1Var) {
        zs1Var.getClass();
        zs1Var.b();
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(zs1Var, zs1Var.a(), 2);
        } else {
            context.registerReceiver(zs1Var, zs1Var.a());
        }
    }

    public static final void X(WindowManager windowManager, View view) {
        windowManager.getClass();
        if (view == null) {
            return;
        }
        try {
            windowManager.removeView(view);
        } catch (Throwable unused) {
        }
        try {
            if (view instanceof rk1) {
                ((rk1) view).e();
            }
        } catch (Throwable unused2) {
        }
    }

    public static final void Y(Context context, zs1 zs1Var) {
        context.getClass();
        zs1Var.getClass();
        try {
            zs1Var.c();
            context.unregisterReceiver(zs1Var);
        } catch (Exception unused) {
        }
    }

    public static final void Z(Context context, String str, String str2) {
        context.getClass();
        try {
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setType("message/rfc822");
            if (str2 == null) {
                str2 = "";
            }
            intent.setData(Uri.parse(String.format("mailto:%s?subject=%s&body=%s", Arrays.copyOf(new Object[]{"pryshedko.dev@gmail.com", str, str2}, 3))));
            context.startActivity(intent);
        } catch (Exception unused) {
            String string = context.getString(R.string.email_no_app);
            string.getClass();
            Toast.makeText(context, string, 0).show();
        }
    }

    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        ra3Var.c0(859143829);
        int i2 = (ra3Var.f("ISLAND_ACTION_SERVICE_ENABLED") ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) ra3Var.j(id.b);
            boolean zH = ((i2 & 14) == 4) | ((i2 & 112) == 32) | ra3Var.h(context);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new yj7(7, context, x83Var);
                ra3Var.k0(objO);
            }
            f79.b(context, "ISLAND_ACTION_SERVICE_ENABLED", (z83) objO, ra3Var);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 19, x83Var);
        }
    }

    public static final void a0(Context context, String str) {
        context.getClass();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public static final void b(x83 x83Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        ra3Var.c0(-1304163409);
        int i2 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new t1(20, x83Var);
                ra3Var.k0(objO);
            }
            j79.b((n93) objO, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 21, x83Var);
        }
    }

    public static final void b0(float f2, float f3, float f4, float f5, int i, int i2, AccessibilityService accessibilityService) {
        float f6;
        if (i2 <= 0) {
            return;
        }
        float f7 = 0.0f;
        if (i != 2) {
            f6 = i != 3 ? f2 : f2 + f3;
        } else {
            f6 = 0.0f;
        }
        if (i == 0) {
            f7 = f4 + f5;
        } else if (i != 1) {
            f7 = f4;
        }
        Path path = new Path();
        path.moveTo(f2, f4);
        path.lineTo(f6, f7);
        GestureDescription gestureDescriptionBuild = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 200L)).build();
        gestureDescriptionBuild.getClass();
        accessibilityService.dispatchGesture(gestureDescriptionBuild, new uq7(f2, f3, f4, f5, i2, i, accessibilityService), null);
    }

    public static final void c(x83 x83Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        ra3Var.c0(-647192928);
        int i2 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new t1(17, x83Var);
                ra3Var.k0(objO);
            }
            j79.b((n93) objO, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 18, x83Var);
        }
    }

    public static final String c0(long j) {
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        long j4 = (j2 % 3600) / 60;
        long j5 = j2 % 60;
        return j3 > 0 ? String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)}, 3)) : String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5)}, 2));
    }

    public static final void d(x83 x83Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        ra3Var.c0(-1943834891);
        int i2 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new t1(15, x83Var);
                ra3Var.k0(objO);
            }
            j79.b((n93) objO, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 16, x83Var);
        }
    }

    public static final void e(WindowManager windowManager, View view, WindowManager.LayoutParams layoutParams) {
        Object g66Var;
        windowManager.getClass();
        if (view == null) {
            return;
        }
        try {
            windowManager.updateViewLayout(view, layoutParams);
            g66Var = mm7.a;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (g66Var instanceof g66) {
            try {
                windowManager.addView(view, layoutParams);
            } catch (Throwable unused) {
            }
        }
    }

    public static Bitmap f(Bitmap bitmap, int i) {
        bitmap.getClass();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        float width = (i - bitmap.getWidth()) / 2.0f;
        float height = (i - bitmap.getHeight()) / 2.0f;
        float f2 = i;
        canvas.drawRect(0.0f, 0.0f, f2, f2, paint2);
        Matrix matrix = new Matrix();
        matrix.setTranslate(width, height);
        canvas.drawBitmap(bitmap, matrix, new Paint());
        paint.setXfermode(null);
        return bitmapCreateBitmap;
    }

    public static final kr7 g(String str) {
        str.getClass();
        String string = r27.Z(str).toString();
        if (y27.n(string, "true", true) || y27.n(string, "false", true)) {
            return kr7.X;
        }
        if (y27.u(string) != null) {
            return kr7.U;
        }
        if (y27.v(string) != null) {
            return kr7.V;
        }
        return x27.j(string) != null ? kr7.W : kr7.Y;
    }

    public static final int h(float f2, Context context) {
        context.getClass();
        return ln4.i(f2 * context.getResources().getDisplayMetrics().density);
    }

    public static final int i(Context context, int i) {
        context.getClass();
        return ln4.i(i * context.getResources().getDisplayMetrics().density);
    }

    public static final float j(float f2, Context context) {
        context.getClass();
        return f2 * context.getResources().getDisplayMetrics().density;
    }

    public static final float k(Context context, int i) {
        context.getClass();
        return i * context.getResources().getDisplayMetrics().density;
    }

    public static final Bitmap l(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getBounds().isEmpty() ? drawable.getIntrinsicWidth() : drawable.getBounds().width();
        int intrinsicHeight = drawable.getBounds().isEmpty() ? drawable.getIntrinsicHeight() : drawable.getBounds().height();
        int i = intrinsicWidth <= 0 ? 1 : intrinsicWidth;
        if (intrinsicHeight <= 0) {
            intrinsicHeight = 1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        bitmapCreateBitmap.getClass();
        return C(bitmapCreateBitmap, intrinsicWidth);
    }

    public static final fg1 m(Context context, boolean z) {
        context.getClass();
        return z ? sh9.a(context) : sh9.b(context);
    }

    public static final String n(Context context) {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String str2 = Build.DEVICE;
        String string = context.getString(R.string.email_phone_information, str, str2 != null ? str2 : "", Integer.valueOf(Build.VERSION.SDK_INT), 209);
        string.getClass();
        return string;
    }

    public static final void o(vn vnVar) {
        int i = 21;
        h77 h77Var = new h77(0, 0, new ri6(i));
        h77 h77Var2 = new h77(wm2.a, wm2.b, new ri6(i));
        View decorView = vnVar.getWindow().getDecorView();
        decorView.getClass();
        an2 bn2Var = wm2.c;
        if (bn2Var == null) {
            bn2Var = Build.VERSION.SDK_INT >= 35 ? new bn2() : new an2();
            wm2.c = bn2Var;
        }
        an2 an2Var = bn2Var;
        d00 d00Var = new d00(an2Var, h77Var, h77Var2, vnVar, decorView, 1);
        ViewGroup viewGroup = (ViewGroup) decorView;
        int i2 = 0;
        while (i2 < viewGroup.getChildCount()) {
            int i3 = i2 + 1;
            View childAt = viewGroup.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag() instanceof xm2) {
                d00Var.run();
                Window window = vnVar.getWindow();
                window.getClass();
                an2Var.b(window);
                vnVar.getWindow().setNavigationBarContrastEnforced(false);
            }
            i2 = i3;
        }
        vm2 vm2Var = new vm2(d00Var, viewGroup.getContext());
        vm2Var.setTag(an2Var);
        vm2Var.setVisibility(8);
        vm2Var.setWillNotDraw(true);
        viewGroup.addView(vm2Var);
        d00Var.run();
        Window window2 = vnVar.getWindow();
        window2.getClass();
        an2Var.b(window2);
        vnVar.getWindow().setNavigationBarContrastEnforced(false);
    }

    public static final Long p(String str) {
        str.getClass();
        List listR = r27.R(r27.Z(str).toString(), new String[]{":"});
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            Long lV = y27.v((String) it.next());
            if (lV != null) {
                arrayList.add(lV);
            }
        }
        int size = arrayList.size();
        if (size == 2) {
            long jLongValue = ((Number) arrayList.get(0)).longValue();
            long jLongValue2 = ((Number) arrayList.get(1)).longValue();
            if (0 > jLongValue2 || jLongValue2 >= 60) {
                return null;
            }
            return Long.valueOf(((jLongValue * 60) + jLongValue2) * 1000);
        }
        if (size != 3) {
            return null;
        }
        long jLongValue3 = ((Number) arrayList.get(0)).longValue();
        long jLongValue4 = ((Number) arrayList.get(1)).longValue();
        long jLongValue5 = ((Number) arrayList.get(2)).longValue();
        if (0 > jLongValue4 || jLongValue4 >= 60 || 0 > jLongValue5 || jLongValue5 >= 60) {
            return null;
        }
        return Long.valueOf(((jLongValue4 * 60) + (jLongValue3 * 3600) + jLongValue5) * 1000);
    }

    public static final WindowManager.LayoutParams q(GlobalActionBarService globalActionBarService, vd6 vd6Var) {
        vd6Var.getClass();
        long j = (((long) vd6Var.f) << 32) | (((long) vd6Var.g) & 4294967295L);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(vd6Var.h)) << 32) | (((long) Float.floatToRawIntBits(vd6Var.i)) & 4294967295L);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2032, 569, -3);
        float f2 = gn1.a;
        int iH = h(14.0f, globalActionBarService);
        float f3 = iH * 2;
        layoutParams.height = ln4.i(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) + f3);
        layoutParams.width = ln4.i(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) + f3);
        layoutParams.x = ((int) (j >> 32)) - iH;
        layoutParams.y = ((int) (j & 4294967295L)) - iH;
        layoutParams.gravity = 51;
        layoutParams.layoutInDisplayCutoutMode = 3;
        return layoutParams;
    }

    public static final WindowManager.LayoutParams r(GlobalActionBarService globalActionBarService, ed0 ed0Var) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(ed0Var.e, -2, 2032, 56, -3);
        layoutParams.x = ed0Var.d;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static final WindowManager.LayoutParams s(GlobalActionBarService globalActionBarService, vd6 vd6Var) {
        vd6Var.getClass();
        long j = (((long) vd6Var.f) << 32) | (((long) vd6Var.g) & 4294967295L);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(vd6Var.h)) << 32) | (((long) Float.floatToRawIntBits(vd6Var.i)) & 4294967295L);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2032, 553, -3);
        float f2 = gn1.a;
        int iH = h(14.0f, globalActionBarService);
        float f3 = iH * 2;
        layoutParams.height = ln4.i(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) + f3);
        layoutParams.width = ln4.i(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) + f3);
        layoutParams.x = ((int) (j >> 32)) - iH;
        layoutParams.y = ((int) (j & 4294967295L)) - iH;
        layoutParams.gravity = 51;
        layoutParams.layoutInDisplayCutoutMode = 3;
        return layoutParams;
    }

    public static final int t(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("display");
        systemService.getClass();
        Display display = ((DisplayManager) systemService).getDisplay(0);
        if (display != null) {
            return display.getRotation();
        }
        return 0;
    }

    public static final int u(Bitmap bitmap) {
        bitmap.getClass();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 4, 4, false);
        bitmapCreateScaledBitmap.getClass();
        int[] iArr = new int[16];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, 4, 0, 0, 4, 4);
        bitmapCreateScaledBitmap.recycle();
        int i = 1;
        for (int i2 = 0; i2 < 16; i2++) {
            i = (i * 31) + iArr[i2];
        }
        return i;
    }

    public static final Boolean v(q05 q05Var) {
        ra6 ra6VarA;
        q05Var.getClass();
        uz4 uz4VarG = q05Var.b.g();
        if (uz4VarG == null || (ra6VarA = uz4VarG.a()) == null) {
            return null;
        }
        return (Boolean) ra6VarA.b("IS_FOREGROUND");
    }

    public static final i07 w() {
        return c;
    }

    public static final i07 x() {
        return b;
    }

    public static final int y(AudioManager audioManager) {
        audioManager.getClass();
        String str = Build.MANUFACTURER;
        boolean z = true;
        if (!y27.n(str, "Xiaomi", true) && !y27.n(str, "poco", true)) {
            z = false;
        }
        return audioManager.getStreamMaxVolume(z ? 10 : 3);
    }

    public static final int z(Context context) {
        context.getClass();
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
