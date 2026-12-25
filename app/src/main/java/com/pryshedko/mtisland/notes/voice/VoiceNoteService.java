package com.pryshedko.mtisland.notes.voice;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.LruCache;
import android.widget.Toast;
import com.pryshedko.mtisland.R;
import defpackage.ab3;
import defpackage.af2;
import defpackage.bm6;
import defpackage.c3a;
import defpackage.df1;
import defpackage.dz6;
import defpackage.e69;
import defpackage.e7a;
import defpackage.g06;
import defpackage.g66;
import defpackage.i55;
import defpackage.j55;
import defpackage.jv7;
import defpackage.kq5;
import defpackage.kr2;
import defpackage.kv7;
import defpackage.l69;
import defpackage.l75;
import defpackage.lc0;
import defpackage.lv7;
import defpackage.m75;
import defpackage.mm7;
import defpackage.oz3;
import defpackage.pz9;
import defpackage.rq;
import defpackage.sv7;
import defpackage.t7a;
import defpackage.tz6;
import defpackage.ws9;
import defpackage.wu1;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class VoiceNoteService extends Service implements ab3 {
    public static final tz6 d0;
    public static final g06 e0;
    public volatile bm6 U;
    public j55 X;
    public MediaRecorder Z;
    public File a0;
    public dz6 b0;
    public final Object V = new Object();
    public boolean W = false;
    public final lc0 Y = l69.a(e69.h(e7a.a(), af2.a));
    public final ArrayList c0 = new ArrayList();

    static {
        tz6 tz6VarA = ws9.a(null);
        d0 = tz6VarA;
        e0 = pz9.b(tz6VarA);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    public final void a(boolean z) {
        Object g66Var;
        boolean z2;
        float[] fArrK0;
        MediaRecorder mediaRecorder = this.Z;
        File file = this.a0;
        tz6 tz6Var = d0;
        lv7 lv7Var = (lv7) tz6Var.getValue();
        long jA = lv7Var != null ? lv7.a(lv7Var) : 0L;
        dz6 dz6Var = this.b0;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.Z = null;
        this.a0 = null;
        tz6Var.k(null);
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
                g66Var = mm7.a;
            } catch (Throwable th) {
                g66Var = new g66(th);
            }
            if (g66Var instanceof g66) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
        if (file != null) {
            if (z && z2 && jA >= 700) {
                LruCache lruCache = sv7.a;
                synchronized (this.c0) {
                    fArrK0 = df1.k0(this.c0);
                }
                sv7.b(file, fArrK0);
                j55 j55Var = this.X;
                if (j55Var == null) {
                    oz3.i("notes");
                    throw null;
                }
                t7a.e(j55Var.c, null, null, new i55(j55Var, file, jA, System.currentTimeMillis(), null), 3);
            } else {
                file.delete();
            }
        }
        stopForeground(1);
        stopSelf();
    }

    public final Notification b() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        rq rqVarA = c3a.a(this);
        if (notificationManager.getNotificationChannel("capsule_voice_notes_min") == null) {
            notificationManager.deleteNotificationChannel("capsule_voice_notes");
            NotificationChannel notificationChannel = new NotificationChannel("capsule_voice_notes_min", rqVarA.getString(R.string.voice_note_card_title), 1);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        PendingIntent service = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) VoiceNoteService.class).setAction("voice_note_stop"), 201326592);
        m75 m75Var = new m75(this, "capsule_voice_notes_min");
        Notification notification = m75Var.q;
        notification.icon = R.drawable.ic_note_voice;
        m75Var.e = m75.b(rqVarA.getString(R.string.voice_note_recording));
        notification.flags |= 2;
        m75Var.h = -2;
        m75Var.r = true;
        m75Var.j = true;
        notification.when = System.currentTimeMillis();
        m75Var.m = "service";
        m75Var.b.add(new l75(0, rqVarA.getString(R.string.voice_note_stop), service));
        Notification notificationA = m75Var.a();
        notificationA.getClass();
        return notificationA;
    }

    @Override // defpackage.ab3
    public final Object d() {
        if (this.U == null) {
            synchronized (this.V) {
                try {
                    if (this.U == null) {
                        this.U = new bm6(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.U.d();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.W) {
            this.W = true;
            this.X = (j55) ((wu1) ((kv7) d())).h.B.get();
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        if (this.Z != null) {
            a(true);
        }
        l69.c(this.Y, null);
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object g66Var;
        Object g66Var2;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -2050159654) {
                if (iHashCode != -189351166) {
                    if (iHashCode == -144655006 && action.equals("voice_note_stop")) {
                        a(true);
                        return 2;
                    }
                } else if (action.equals("voice_note_start")) {
                    if (this.Z == null) {
                        try {
                            Notification notificationB = b();
                            if (Build.VERSION.SDK_INT >= 34) {
                                startForeground(4107, notificationB, 128);
                            } else {
                                startForeground(4107, notificationB, 128);
                            }
                            g66Var = mm7.a;
                        } catch (Throwable th) {
                            g66Var = new g66(th);
                        }
                        if (g66Var instanceof g66) {
                            d0.k(null);
                            Toast.makeText(c3a.a(this), R.string.voice_note_failed, 0).show();
                            stopForeground(1);
                            stopSelf();
                        } else {
                            j55 j55Var = this.X;
                            if (j55Var == null) {
                                oz3.i("notes");
                                throw null;
                            }
                            File file = new File(j55Var.a.getFilesDir(), "voice_notes");
                            file.mkdirs();
                            File file2 = new File(file, kq5.m(System.currentTimeMillis(), "voice_", ".m4a"));
                            try {
                                MediaRecorder mediaRecorder = new MediaRecorder(this);
                                mediaRecorder.setAudioSource(1);
                                mediaRecorder.setOutputFormat(2);
                                mediaRecorder.setAudioEncoder(3);
                                mediaRecorder.setAudioSamplingRate(44100);
                                mediaRecorder.setAudioEncodingBitRate(96000);
                                mediaRecorder.setOutputFile(file2.getAbsolutePath());
                                mediaRecorder.prepare();
                                mediaRecorder.start();
                                g66Var2 = mediaRecorder;
                            } catch (Throwable th2) {
                                g66Var2 = new g66(th2);
                            }
                            boolean z = g66Var2 instanceof g66;
                            Object obj = g66Var2;
                            if (z) {
                                obj = null;
                            }
                            MediaRecorder mediaRecorder2 = (MediaRecorder) obj;
                            if (mediaRecorder2 == null) {
                                file2.delete();
                                d0.k(null);
                                Toast.makeText(c3a.a(this), R.string.voice_note_failed, 0).show();
                                stopForeground(1);
                                stopSelf();
                            } else {
                                this.Z = mediaRecorder2;
                                this.a0 = file2;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                tz6 tz6Var = d0;
                                lv7 lv7Var = new lv7(jElapsedRealtime, kr2.U, 0);
                                tz6Var.getClass();
                                tz6Var.l(null, lv7Var);
                                synchronized (this.c0) {
                                    this.c0.clear();
                                }
                                this.b0 = t7a.e(this.Y, null, null, new jv7(jElapsedRealtime, this, null), 3);
                            }
                        }
                    }
                }
            } else if (action.equals("voice_note_cancel")) {
                a(false);
                return 2;
            }
            if (this.Z == null) {
                stopSelf();
            }
        } else if (this.Z == null) {
            stopSelf();
        }
        return 2;
    }
}
