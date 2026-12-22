package com.mmm.moneymanager;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

public class TasksWidget extends AppWidgetProvider {
  @Override
  public void onUpdate(Context context, AppWidgetManager mgr, int[] ids) {
    SharedPreferences prefs = context.getSharedPreferences("MMMWidgetPrefs", Context.MODE_PRIVATE);
    String title = prefs.getString("tasksTitle", "Open Tasks");
    String body = prefs.getString("tasksBody", "Tap to view & check off");
    for (int id : ids) {
      RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_tasks);
      views.setTextViewText(R.id.widget_tasks_val, title);
      views.setTextViewText(R.id.widget_tasks_list, body);
      Intent intent = new Intent(context, MainActivity.class);
      intent.putExtra("openTab", "tasks");
      PendingIntent pi = PendingIntent.getActivity(context, 2, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
      views.setOnClickPendingIntent(R.id.widget_root, pi);
      mgr.updateAppWidget(id, views);
    }
  }
}
