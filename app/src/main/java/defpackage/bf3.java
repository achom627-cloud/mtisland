package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bf3 extends cf3 {
    public static final Object c = new Object();
    public static final bf3 d = new bf3();

    public static AlertDialog e(Activity activity, int i, n38 n38Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(z28.b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i == 1) {
            string = resources.getString(com.pryshedko.mtisland.R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(com.pryshedko.mtisland.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.pryshedko.mtisland.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, n38Var);
        }
        String strC = z28.c(activity, i);
        if (strC != null) {
            builder.setTitle(strC);
        }
        Log.w("GoogleApiAvailability", kq5.n("Creating dialog for Google Play services availability issue. ConnectionResult=", i), new IllegalArgumentException());
        return builder.create();
    }

    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof vn) {
                r73 r73Var = ((g73) ((vn) activity).p0.V).Y;
                c47 c47Var = new c47();
                ni9.f(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                c47Var.a1 = alertDialog;
                if (onCancelListener != null) {
                    c47Var.b1 = onCancelListener;
                }
                c47Var.X0 = false;
                c47Var.Y0 = true;
                r73Var.getClass();
                ry ryVar = new ry(r73Var);
                ryVar.o = true;
                ryVar.e(0, c47Var, str);
                ryVar.d(false);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        st2 st2Var = new st2();
        ni9.f(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        st2Var.U = alertDialog;
        if (onCancelListener != null) {
            st2Var.V = onCancelListener;
        }
        st2Var.show(fragmentManager, str);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogE = e(googleApiActivity, i, new h38(super.b(i, googleApiActivity, "d"), googleApiActivity), googleApiActivity2);
        if (alertDialogE == null) {
            return;
        }
        f(googleApiActivity, alertDialogE, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", j33.m(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new j38(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i == 6 ? z28.e(context, "common_google_play_services_resolution_required_title") : z28.c(context, i);
        if (strE == null) {
            strE = context.getResources().getString(com.pryshedko.mtisland.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i == 6 || i == 19) ? z28.d(context, "common_google_play_services_resolution_required_text", z28.a(context)) : z28.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        ni9.e(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        m75 m75Var = new m75(context, null);
        m75Var.l = true;
        m75Var.q.flags |= 16;
        m75Var.e = m75.b(strE);
        ds1 ds1Var = new ds1(23, false);
        ds1Var.W = m75.b(strD);
        m75Var.c(ds1Var);
        PackageManager packageManager = context.getPackageManager();
        if (cb9.c == null) {
            cb9.c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (cb9.c.booleanValue()) {
            m75Var.q.icon = context.getApplicationInfo().icon;
            m75Var.h = 2;
            if (cb9.b(context)) {
                m75Var.b.add(new l75(2131165338, resources.getString(com.pryshedko.mtisland.R.string.common_open_on_phone), pendingIntent));
            } else {
                m75Var.g = pendingIntent;
            }
        } else {
            m75Var.q.icon = R.drawable.stat_sys_warning;
            m75Var.q.tickerText = m75.b(resources.getString(com.pryshedko.mtisland.R.string.common_google_play_services_notification_ticker));
            m75Var.q.when = System.currentTimeMillis();
            m75Var.g = pendingIntent;
            m75Var.f = m75.b(strD);
        }
        synchronized (c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.pryshedko.mtisland.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        m75Var.o = "com.google.android.gms.availability";
        Notification notificationA = m75Var.a();
        if (i == 1 || i == 2 || i == 3) {
            gf3.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationA);
    }

    public final void h(Activity activity, dc4 dc4Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogE = e(activity, i, new m38(super.b(i, activity, "d"), dc4Var), onCancelListener);
        if (alertDialogE == null) {
            return;
        }
        f(activity, alertDialogE, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
