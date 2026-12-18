package mx.sopren.memo;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

/** Widget 4x2: versos por repasar, racha y verso del día. */
public class MemoWidget extends AppWidgetProvider {
    static final String PREFS = "memo_widget";
    static final String EXTRA = "memo_action";

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        RemoteViews v = build(context);
        for (int id : ids) manager.updateAppWidget(id, v);
    }

    static void updateAll(Context context) {
        AppWidgetManager m = AppWidgetManager.getInstance(context);
        int[] ids = m.getAppWidgetIds(new ComponentName(context, MemoWidget.class));
        if (ids == null || ids.length == 0) return;
        RemoteViews v = build(context);
        for (int id : ids) m.updateAppWidget(id, v);
    }

    static PendingIntent open(Context c, int code, String action) {
        Intent i = new Intent(c, MainActivity.class);
        i.setAction("mx.sopren.memo.WIDGET_" + code);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        if (action != null) i.putExtra(EXTRA, action);
        return PendingIntent.getActivity(c, code, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    static RemoteViews build(Context c) {
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.memo_widget);
        JSONObject o;
        try {
            o = new JSONObject(c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("data", "{}"));
        } catch (Exception e) {
            o = new JSONObject();
        }
        long now = System.currentTimeMillis();

        int due = 0;
        JSONArray dues = o.optJSONArray("dues");
        if (dues != null) for (int i = 0; i < dues.length(); i++) if (dues.optLong(i, Long.MAX_VALUE) <= now) due++;

        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        f.setTimeZone(TimeZone.getDefault());
        String today = f.format(new Date(now));
        String yesterday = f.format(new Date(now - 86400000L));
        String day = o.optString("day", "");
        int streak = (day.equals(today) || day.equals(yesterday)) ? o.optInt("streak", 0) : 0;

        int songs = o.optInt("n", 0);
        v.setTextViewText(R.id.w_due, String.valueOf(due));
        v.setTextViewText(R.id.w_due_lbl, songs == 0 ? "Agrega tu primera canci\u00f3n"
                : due == 0 ? "Todo al d\u00eda" : (due == 1 ? "verso por repasar" : "versos por repasar"));
        v.setTextViewText(R.id.w_streak, streak == 1 ? "\u2605 1 d\u00eda seguido" : "\u2605 " + streak + " d\u00edas seguidos");
        v.setTextViewText(R.id.w_btn, due > 0 ? "Repasar" : "Jugar");

        String verse = "Pega una letra en Memo y aqu\u00ed ver\u00e1s un verso cada d\u00eda.";
        String song = "";
        String songId = null;
        JSONArray vs = o.optJSONArray("verses");
        if (vs != null && vs.length() > 0) {
            long dayN = (now + TimeZone.getDefault().getOffset(now)) / 86400000L;
            JSONObject x = vs.optJSONObject((int) (dayN % vs.length()));
            if (x != null) {
                verse = x.optString("v", verse);
                song = x.optString("t", "");
                songId = x.optString("id", null);
            }
        }
        v.setTextViewText(R.id.w_verse, verse);
        v.setTextViewText(R.id.w_song, song.isEmpty() ? "" : "\u266a " + song);

        v.setOnClickPendingIntent(R.id.w_root, open(c, 0, null));
        v.setOnClickPendingIntent(R.id.w_btn, open(c, 1, due > 0 ? "review" : null));
        v.setOnClickPendingIntent(R.id.w_verse_box, open(c, 2, songId != null ? "song:" + songId : null));
        return v;
    }
}
